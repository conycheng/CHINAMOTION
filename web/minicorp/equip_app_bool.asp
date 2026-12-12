<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>工程预算清单录入1</title>
</head>

<body>

<h2 align="center"><%=session("companyname")%>分公司设备申领表录入（一）</h2>

<p align="center"><a href="introduce.asp">返回主页面</a></p>

<form action="equip_app.asp" method="post">
  <div align="center"><center><p><font color="#008000">请选择设备类型</font></p>
    <tr align="center">
    <p align="center"><input type="radio" checked name="D0" value="0">主要材料</p>
    <p align="center"><input type="radio" name="D0" value="1">辅助材料</p>
    </tr>
  <table cellspacing=0 border=0 width=200>
    <tr>
      <td align="center"><input type="submit" value="确定" name="B1"></td>
      <td align="center"><input type="reset" value="重选" name="B2"></td>
    </tr>
  </table>
</form>

</center></div>
<!--#include file="page_tailer.inc" -->
</body>
</html>
