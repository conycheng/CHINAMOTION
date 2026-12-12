<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("userlevel")="1" or Session("userlevel")="3" or Session("userlevel")="4"then
Response.Redirect " no_sign.asp"
end if

Set RS=Conn.Execute("select * from ess.maintain where companyid='"&session("company")&"' and sincharge is null and cancelflag is null order by billno desc")
set RScount=conn.execute("select count(billno) from ess.maintain where companyid='"&session("company")&"' and sincharge is null and cancelflag is null")
number=RScount(0)
if number<>"0" then
signdetail=Request.Form("R1")
if signdetail <> "" then
         session("signdetail")=signdetail
         Response.Redirect "sign_equip_repare_step2.asp"
end if

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>设备报修单签名1</title>
</head>

<body>
<%else%>
<script Language="JavaScript"><!--
alert("没有需要签名的设备报修单，请返回主页面!");
location.replace("introduce.asp");
//--></script>
<%end if%>


<p align="center"><font size="4" color="#008000">设备报修单签名</font></p>

<p align="center"><a href="introduce.asp">回到主页面</a></p>

<form method="POST" action="sign_equip_repare.asp">
<% Do While Not RS.EOF%>
  <table cellspacing=0 border="1" width="100%">
    <tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修单编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">规格型号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">送修公司</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修日期</font></td>
      <td align="center" bgcolor="#FFFF00" rowspan=2><div align="center"><center><p><font
      size="2">工程部负责人签名</font></td>
    </tr>
    <tr align="center">
      <td align="center"><font size="2" color="#008000"><%=RS("billno")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=RS("equipno")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=FUT_GetEquipDetailFromID(RS("equipname"), "equipname")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=FUT_GetEquipDetailFromID(RS("equipspec"),"equipspec")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=session("companyname")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=RS("reporter")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=RS("repdate")%></font></td>
    </tr>

    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">故障地点</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">故障日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">使用日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备频率</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备频段</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">出厂编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备序列号</font></td>
      <td rowspan=3><div align="center"><center><p><input type="radio"
      value="<%=RS("billno")%>" name="R1"> </td>
    </tr>
    <tr align="center">
      <td align="center"><font size="2" color="#008000"><%=FUT_GetEquipDetailFromID(RS("badaddr"),"station")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=RS("baddate")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=FUT_NullToSpace(RS("usedate"))%></font></td>
      <td align="center"><font size="2" color="#008000"><%=FUT_GetEquipDetailFromID(RS("equipfreq"),"freq")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=FUT_GetEquipDetailFromID(RS("freqseg"),"freqseg")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=FUT_NullToSpace(RS("fo"))%></font></td>
      <td align="center"><font size="2" color="#008000"><%=FUT_NullToSpace(RS("sn"))%></font></td>
    </tr>

    <tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><div align="center"><center><p><font
      size="2">故障简述</font></td>
      <td colspan="6"><font size="2" color="#008000"><%=FUT_NullToSpace(RS("describe"))%> </font></td>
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
