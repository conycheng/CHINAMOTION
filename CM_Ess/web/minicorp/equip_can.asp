<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
Session("help_bool")=request.form("D0")
if Session("help_bool") ="1" then
   Response.Redirect "equip_canhelp.asp"
end if
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>退库申请单录入1</title>
</head>

<body>
<h2 align="center">退库申请单录入单（一）<br><br></h2>
<p align="center"><a href="introduce.asp">返回主页面</a></p>
<form action="equip_can_step2.asp" method="post">
    <tr align="center">
    <p align="center"><input type="radio" name="D1" value="0">设备编号</p>
    <p align="center"><input type="radio" checked name="D1" value="1">机身序列号</p>
    </tr>
<div align="center"><center><table cellspacing=0 border="1" width=250>
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>">请输入编号*</td>
    </tr>
<%for i=1 to 12%>
    <tr>
      <td align="center"><%=i%>.<input type="text" name="DEquip<%=i%>" size="11" maxlength="11"></td>
    </tr>
<%next%>  </table>
<br><table cellspacing=0>
    <tr>
      <td width="50%"><div align="center"><center><p><input type="submit" value="确定"
      name="B1"> </td>
      <td width="50%" align="center"><div align="center"><center><p>　<input type="reset"
      value="重选" name="B2"></td>
    </tr>
  </table>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
