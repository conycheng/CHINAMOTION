<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("signdetail")="" then
	Response.Redirect "sign_equip_can.asp"
end if

set RS=conn.execute("select * from ess.equipcan where billno='"&session("signdetail")&"'")
Set RSitem = Conn.Execute("select * from ess.equipcanitem where billno='"&session("signdetail")&"'")

sign=Request.Form("T1")
if sign <> "" then
        conn.execute("update ess.equipcan set subssign='"&session("username")&"' where billno='"&session("signdetail")&"'")
        succeedflag=1
end if

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>退库申请单签名2</title>
</head>

<body>
<%if succeedflag=1 then%>
<script Language="JavaScript"><!--
alert("成功签名退库申请单<%=session("signdetail")%>!");
location.replace("sign_equip_can.asp");
//--></script>
<%end if%>


<form method="POST" align="center" action="sign_equip_can_step2.asp">
  <div align="center"><center><h2>分公司退库申请单签名（二）</h2>
<p align="center"><a href="sign_equip_can.asp">返回申领表签名</a></p>
<p align="center"><a href="introduce.asp">返回主页面</a></p>
  <table cellspacing=0 border="1" width="100%" height="1">
    <tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">退库单编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">分公司</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">退库类型</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">申请日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">退库日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">填报人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">分公司工程部签名</font></td>
    </tr>
    <tr align="center">
      <td align="center"><%=FUT_NullToSpace(RS("billno"))%></td>
      <td align="center"><%=session("companyname")%></td>
      <td align="center"><%if RS("inclass")="2" then%>分公司好设备退库<%elseif RS("inclass")="4" then%>分公司待维修设备退库<%else%>分公司报废设备退库<%end if%></td>
      <td align="center"><%=FUT_NullToSpace(RS("candate"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("indate"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("reporter"))%></td>
      <td align="center"><input type="text" name="T1" size="8" value="<%=session("username")%>"></td>
    </tr>
    <tr align="center">
      <td colspan="9" align="center" height="1"><input type="submit"
      value="确定签名" name="B1"></td>
    </tr>
  </table>
  </center></div>
</form>

<p align="center">退库设备</p>
<div align="center"><center>

<table cellspacing=0 border="1" width="100%">
  <tr>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">报修单号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">基站名称</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备名称</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">规格型号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备频段</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备频率</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">单位</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">数量</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备编号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">出厂编号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">机身序列号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">备注</font></td>
  </tr>
<% Do While Not RSitem.EOF %>
  <tr>
    <td align="center"><% = FUT_NullToSpace(RSdetail(0)) %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSitem("stationid"),"station")%></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("equipname"),"equipname") %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSitem("equipspec"),"equipspec") %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSitem("equipfreq"),"freq") %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSitem("freqseg"),"freqseg") %></td>
    <td align="center"><% = FUT_NullToSpace(RSitem(6)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSitem(7)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSitem(8)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSitem(9)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSitem(10)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSitem(11)) %></td>
  </tr>
<%RSitem.movenext
loop
RSitem.close%>
</table>
</center></div>
<!--#include file="page_tailer.inc" -->
</body>
</html>
