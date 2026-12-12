<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>工程物资调拨单录入1</title>
</head>

<body>
<form action="equip_allot_step2.asp" method="post">
<br><h2 align="center">工程物资调拨单录入单（一）<br><br></h2>
<div align="center"><center><table cellspacing=0 border="1" width=250>
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>">请输入设备编号*</td>
    </tr>
<%for i=1 to 12%>
    <tr>
      <td align="center"><%=i%>.<input type="text" name="D<%=i%>" size="11" maxlength="11"></td>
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
