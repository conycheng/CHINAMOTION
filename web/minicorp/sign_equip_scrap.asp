<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("userid")="null" or Session("userid")="" then
Response.Redirect " login.asp"
end if
if Session("userlevel")="1" then
Response.Redirect " no_sign.asp"
end if

set RS=conn.execute("select * from ess.scrap where (smanager is null or sgrlmang is null) and companyid='"&session("company")&"'  and cancelflag is null  order by billno desc" )
set RScount=conn.execute("select count(billno) from ess.scrap where companyid='"&session("company")&"' and (smanager is null or sgrlmang is null) and cancelflag is null")
number=RScount(0)
if number<>"0" then
signdetail=Request.Form("R1")
if signdetail <> "" then
         session("signdetail")=signdetail
         Response.Redirect "sign_equip_scrap_step2.asp"
end if

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>设备报损申请表签名1</title>
</head>

<body>
<%else%>
<script Language="JavaScript"><!--
alert("没有需要签名的设备申领单，请返回主页面!");
location.replace("introduce.asp");
//--></script>
<%end if%>


<h2 align="center">设备报损申请表签名（一）</h2>

<p align="center"><a href="introduce.asp">返回主页面</a></p>

<form method="POST" action="sign_equip_scrap.asp">
  <div align="center"><center>
<% Do While Not RS.EOF %>
<table cellspacing=0 border="1" width="95%">
    <tr>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">单据编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">信息部编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">申报单位</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">填报日期</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">资产原值</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">累计折旧</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">资产净值</font></td>
      <td bgcolor="#FFFF00"><font size="2">签名报损表</font></td>
    </tr>
    <tr align="center">
      <td><font size="2" color="#008040"><%=RS("billno")%></font></td>
      <td><font size="2" color="#008040"><%=RS("infodeptno")%></font></td>
      <td><font size="2" color="#008040"><%=session("companyname")%></font></td>
      <td><font size="2" color="#008040"><%=RS("repdate")%></font></td>
      <td><font size="2" color="#008040"><%=RS("equipno")%></font></td>
      <td><font size="2" color="#008040"><%=RS("equipvalue")%></font></td>
      <td><font size="2" color="#008040"><%=RS("depreciation")%></font></td>
      <td><font size="2" color="#008040"><%=RS("netvalue")%></font></td>
      <td><font size="2">　 <input type="radio"
      value="<%=RS("billno")%>" name="R1"></font></td>
    </tr>
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">制造厂家</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">已使用年限</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">出厂年月</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">估计处理价格</font></td>
      <td colspan="2" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">描述（资产现状及处理原因）</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">经手人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">工程部负责人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">分公司总经理</font></td>
    </tr>
    <tr align="center">
      <td><font size="2" color="#008040"><%=RS("producer")%> </font></td>
      <td><font size="2" color="#008040"><%=RS("usedyear")%></font></td>
      <td><font size="2" color="#008040"><%=RS("outdate")%></font></td>
      <td><font size="2" color="#008040"><%=RS("estivalue")%></font></td>
      <td colspan="2"><font size="2" color="#008040"><%=RS("describe")%></font></td>
      <td><font size="2" color="#008040"><%=RS("handle")%></font></td>
      <td><font size="2" color="#008040"><%=RS("smanager")%></font></td>
      <td><font size="2" color="#008040"><%=RS("sgrlmang")%></font></td>
    </tr>
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">技术鉴定及处理意见</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核人1</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核人2</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核结果</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核日期</font></td>
      <td align="center" colspan="4" bgcolor="<%=Default_TitleBGColor%>"><font size="2">备注</font></td>
    </tr>
    <tr align="center">
      <td><font size="2" color="#008040"><%=RS("dealview")%></font></td>
      <td><font size="2" color="#008040"><%=RS("hmanager")%></font></td>
      <td><font size="2" color="#008040"><%=RS("manmang")%></font></td>
      <td><font size="2" color="#008040"><%=RS("finances")%></font></td>
      <td><font size="2" color="#008040"><%=RS("generalman")%></font></td>
      <td colspan=4><font size="2" color="#008040"><%=RS("remarks")%></font></td>
    </tr>
  </table>
<% 
 RS.MoveNext 
 Loop 
 RS.Close
%>
  <p><input type="submit" value="选定" name="B1"> </p>
  </center></div>
</form>

<!--#include file="page_tailer.inc" -->
</body>
</html>
