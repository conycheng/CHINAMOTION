<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>设备撤消申请单录入1</title>
</head>

<body>

<h2 align="center">设备撤消申请单录入（一）</h2>

<form action="equip_repeal_step2.asp" method="post">
  <div align="center"><center><table cellspacing=0 border="1" width="25%">
    <tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备编号*</font></td>
    </tr>
<%for i=1 to 12%>
    <tr>
      <td align="center"><%=i%>.<input type="text" name="DEquip<%=i%>" size="11"></td>
    </tr>
<%next%>
  </table>
  </center></div><div align="center"><center><p><input type="submit" value="确定"
  name="B1">&nbsp;&nbsp;&nbsp;&nbsp; <input type="reset" value="重选" name="B2"> </p>
  </center></div>
</form>

<!--#include file="page_tailer.inc" -->
</body>
</html>
