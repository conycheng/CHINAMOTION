<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("userlevel")="1" then
	Response.Redirect "no_sign.asp"
end if

set RS=conn.execute("select * from ess.projbill where (smanager is null or sfinances is null) and companyid='"&session("company")&"'  and cancelflag is null order by billno desc" )
set RScount=conn.execute("select count(billno) from ess.projbill where (smanager is null or sfinances is null) and companyid='"&session("company")&"' and cancelflag is null")
number=RScount(0)
if number<>"0" then
signdetail=Request.Form("R1")
if signdetail <> "" then
         session("signdetail")=signdetail
         Response.Redirect "sign_equip_projbill_step2.asp"
end if

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>完工清单签名1 </title>
</head>

<body>
<%else%>
<script Language="JavaScript"><!--
alert("没有需要签名的完工清单，请返回主页面!");
location.replace("introduce.asp");
//--></script>
<%end if%>


<h3 align="center">完工清单签名（一）</h3>

<p align="center"><a href="introduce.asp">返回主页面</a></p>

<form method="POST" action="sign_equip_projbill.asp">
  <table cellspacing=0 border="1" width="100%">
<% Do While Not RS.EOF%>
    <tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">完工单编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">信息部编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">分公司</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">基站</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">完工日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填表日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">安装材料费用</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">低值耗品费用</font></td>
      <td align="center" bgcolor="#FFFF00"><font size="2">签名完工清单</font></td>
    </tr>
    <tr>
      <td align="center"><%=RS("billno")%></td>
      <td align="center"><%=RS("infodeptno")%></td>
      <td align="center"><%=session("companyname")%></td>
      <td align="center"><%=FUT_GetEquipDetailFromID(RS("stationid"),"station")%></td>
      <td align="center"><%=RS("overdate")%></td>
      <td align="center"><%=RS("filldate")%></td>
      <td align="center"><%=FUT_NullToSpace(RS("stuffcost"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("lwvalecost"))%></td>
      <td align="center" rowspan=3><input type="radio" name="R1" value="<% = RS("billno") %>"></td>
    </tr>
    <tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>" colspan="2"><font size="2">详细地址</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">经度</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">纬度</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填表人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">项目编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">工程部负责人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">财务部负责人</font></td>
    </tr>
    <tr>
      <td align="center" colspan="2"><%=FUT_NullToSpace(RS("address"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("longitude"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("latitude"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("dealwith"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("itemno"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("smanager"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("sfinances"))%></td>
    </tr>
<%	RS.MoveNext 
	Loop 
RS.Close%>
  </table>
<p align="center"><input type="submit" value="选定"></p>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
