<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>模块报修单录入1</title>
</head>

<body>

<h2 align="center">模块报修单录入（一）</h2>

<form method="POST" action="equip_reparemdle_step2.asp">
  <div align="center"><center><p><font color="#0000FF">请输入报修模块名称：</font><p>
<%
selectstr="<option>&nbsp;</option>"&Chr(10)&FUT_ListEquipDetail("0", "equipname")
for i=1 to 10%>
<select name="T<%=i%>" size=1>
  <%=selectstr%>
</select><br>
<%next%>
</p>
  <p><input type="submit" value="确定" name="B1"></p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
