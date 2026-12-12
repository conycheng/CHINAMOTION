<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>设备报修单录入1</title>
</head>

<body>

<h2 align="center">设备报修单录入（一）</h2>
<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{

  if (theForm.T1.value == "")
  {
    alert("请输入报修设备编号!");
    theForm.T1.focus();
    return (false);
  }
  return (true);
}
// --></script>


<p>　</p>

<p align="center">　</p>

<form method="POST" action="equip_repare_step2.asp" onsubmit="return(FrontPage_Form1_Validator(this))" name="Form1">
  <div align="center"><center><p><font color="#0000FF">请输入报修设备编号：*</font><input type="text" name="T1" size="15"></p>
  </center></div><div align="center"><center><p><input type="submit" value="确定" name="B1"></p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
