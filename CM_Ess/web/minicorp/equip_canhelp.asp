<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>退库申请单录入1</title>
</head>

<body>

<h2 align="center"><%=session("companyname")%>分公司退库申请单录入（一）</h2>

<p align="center"><a href="introduce.asp">返回主页面</a></p>

<form action="equip_canhelp_step2.asp" method="post">
  <div align="center">
  <table cellspacing=0 border="1">
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">基站名</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称*</font></td>
    </tr>
<%
strStation=FUT_ListEquipDetail(session("company"),"station")
strRS1=FUT_ListEquipDetail("1","equipname")
for i=1 to 18
%>
    <tr align="center">
      <td><%=i%>.<select name="DStation<%=i%>" size="1">
        <option></option>
	<%=strStation%>
      </select></td>
      <td><select name="DEquip<%=i%>" size="1">
        <option></option>
	<%=strRS1%>
      </select></td>
    </tr>
<%next%>
  </table>
  <p>　</p>
  <table cellspacing=0 border=0 width=200>
    <tr>
      <td align="center"><input type="submit" value="确定" name="B1"></td>
      <td align="center"><input type="reset" value="重选" name="B2"></td>
    </tr>
  </table>
  </center></div>
<!--#include file="page_tailer.inc" -->
</body>
</html>
