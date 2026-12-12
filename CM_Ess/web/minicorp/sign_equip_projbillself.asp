<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("userlevel")="1" then
Response.Redirect " no_sign.asp"
end if

set RS=conn.execute("select * from ess.projbillself where (smanager is null or sfinances is null) and companyid='"&session("company")&"'  and cancelflag is null order by billno desc" )
set RScount=conn.execute("select count(billno) from ess.projbillself where (smanager is null or sfinances is null) and companyid='"&session("company")&"' and cancelflag is null")
number=RScount(0)
if number<>"0" then
signdetail=Request.Form("R1")

if signdetail <>"" then
         session("signdetail")=signdetail
         Response.Redirect "sign_equip_projbillself_step2.asp"
end if
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>自购设备完工清单签名1</title>
</head>

<body>
<%else%>
<script Language="JavaScript"><!--
alert("没有需要签名的完工清单，请返回主页面!");
location.replace("introduce.asp");
//--></script>
<%end if%>
<font color="#008000" size="4">

<p align="center">自购设备完工清单签名(一)</font></p>

<p align="center"><a href="introduce.asp">返回主页面</a></p>
<% Do While Not RS.EOF 
Set RSstationname = Conn.Execute("select name from ess.station where id='"&RS("stationid")&"'")
%>
<form method="POST" action="sign_equip_projbillself.asp" align="center">
  <table cellspacing=0 border="1" width="100%" bordercolor="#808080">
    <tr>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">单据编号</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">项目号</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">公司</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">基站名</font></td>
      <td width="13%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">完工日期</font></td>
      <td width="13%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填表日期</font></td>
      <td width="13%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备频率</font></td>
      <td width="13%" align="center" bgcolor="#FFFF00"><font size="2">签名完工单</font></td>
    </tr>
    <tr>
      <td width="12%" align="center"><font size="2" color="#008040"><%=RS("billno")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008040"><%=RS("itemno")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008040"><%=session("companyname")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008040"><%=RSstationname(0)%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RS("overdate")%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RS("filldate")%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RS("frequency")%></font></td>
      <td width="13%" align="center"><input type="radio" name="R1" value="<% = RS("billno") %>"></td>
    </tr>
    <tr align="center">
      <td width="24%" align="center" bgcolor="<%=Default_TitleBGColor%>" colspan="2"><font size="2">安装地址</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">项目负责人</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填表人</font></td>
      <td width="13%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">工程部负责人</font></td>
      <td width="13%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">财务部负责人</font></td>
      <td width="26%" align="center" bgcolor="<%=Default_TitleBGColor%>" colspan="2"><font size="2">验收结论</font></td>
    </tr>
    <tr align="center">
      <td width="24%" align="center" colspan="2"><font size="2" color="#008040"><%=RS("address")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008040"><%=RS("incharge")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008040"><%=RS("dealwith")%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RS("smanager")%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RS("sfinances")%></font></td>
      <td width="26%" align="center" colspan="2"><font size="2" color="#008040"><%=RS("conclusion")%>　</font></td>
    </tr>
    <tr align="center">
      <td width="36%" colspan="3" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">技术鉴定记录</font></td>
      <td width="13%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核日期</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核结果</font></td>
    </tr>
    <tr align="center">
      <td width="36%" colspan="3" align="center"><font size="2" color="#008040"><%=RS("judge")%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RS("verfydate")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008040"><%=RS("verfyflg")%></font></td>
    </tr>
  </table>
<%
  RS.MoveNext 
   Loop 
   RS.Close
%>
  <div align="center"><center><p><input type="submit" value="选定" name="B1"> </p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
