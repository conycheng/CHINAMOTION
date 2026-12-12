<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("userlevel")="1" or Session("userlevel")="3" or Session("userlevel")="4"then
Response.Redirect " no_sign.asp"
end if

signdetail=Request.Form("R1")

Set RS=Conn.Execute("select * from ess.ModlChng where companyid='"&session("company")&"' and sincharge is null and cancelflag is null order by billno desc")
set RScount=conn.execute("select count(billno) from ess.ModlChng where companyid='"&session("company")&"' and sincharge is null and cancelflag is null")
number=RScount(0)
if number<>"0" then
if signdetail <> "" then
         session("signdetail")=signdetail
         Response.Redirect "sign_equip_reparemdle_step2.asp"
end if
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>模块报修单签名1</title>
</head>

<body>
<%else%>
<script Language="JavaScript"><!--
alert("没有需要签名的设备报修单，请返回主页面!");
location.replace("introduce.asp");
//--></script>
<%end if%>


<h3 align="center">模块报修单签名</h3>

<p align="center"><a href="introduce.asp">回到主页面</a></p>

<form method="POST" action="sign_equip_reparemdle.asp">
<% Do While Not RS.EOF 
Set RSequipname = Conn.Execute("select name from ess.equipname where id='"&RS("equipname")&"'")
Set RSequipspec = Conn.Execute("select name from ess.equipspec where id='"&RS("equipspec")&"'")
Set RSmdle=Conn.Execute("select ModlNo from ess.ModlChngItem where BillNo='"&RS("billno")&"'")
%>
  <table cellspacing=0 border="1" width="100%">
    <tr>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修单编号</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备编号</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">规格型号</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">送修公司</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修人</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修日期</font></td>
      <td width="12%" align="center" bgcolor="#FFFF00"><div align="center"><center><p><font
      size="2">工程部负责人</font></td>
    </tr>
    <tr align="center">
      <td width="12%" align="center"><font size="2" color="#008000"><%=RS("billno")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008000"><%=RS("equipno")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008000"><%=RSequipname(0)%></font></td>
      <td width="12%" align="center"><font size="2" color="#008000"><%=RSequipspec(0)%></font></td>
      <td width="12%" align="center"><font size="2" color="#008000"><%=session("companyname")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008000"><%=RS("reporter")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008000"><%=RS("repdate")%></font></td>
      <td width="12%"><input type="radio" value="<%=RS("billno")%>" name="R1"> </td>
    </tr>
    <tr align="center">
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">产品序列号</font></td>
      <td width="84%" align="center" bgcolor="<%=Default_TitleBGColor%>" colspan="7"><font size="2">故障简述</font></td>
    </tr>
    <tr align="center">
      <td width="12%" align="center"><font size="2" color="#008000"><%=RS("seriesno")%></font></td>
      <td width="84%" align="center" colspan="7"><font size="2" color="#008000"><%=RS("describe")%></font></td>
    </tr>
    <tr align="center">
      <td width="12%" bgcolor="<%=Default_TitleBGColor%>"><div align="center"><center><p><font size="2">故障模块</font></td>
<% Do While Not RSmdle.EOF%>
      <td width="12%" align="center"><font size="2" color="#008000"><%=RSmdle(0)%> </font></td>
<% 
 RSmdle.MoveNext 
 Loop 
 RSmdle.Close
%>
    </tr>
  </table>
  <hr color="#0000FF" align="center">
<% 
 RS.MoveNext 
 Loop 
 RS.Close
%>
  <div align="center"><center><p><input type="submit" value="确定签名" name="B1"></p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
