<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript">
function href1(){
window.location.href="0101.jsp"
}
function href2(){
window.location.href="0201.jsp"
}
function href3(){
window.location.href="0301.jsp"
}
function href4(){
window.location.href="0401.jsp"
}
</script>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<style type="text/css">
<!--
.pt9 {  font-family: "宋体"; font-size: 9pt; text-decoration: none}
.pt11 {  font-family: "宋体"; font-size: 11pt; text-decoration: none}
a:link {  text-decoration: underline}
a:hover {  text-decoration: underline; color: #FF0000}
input{font-size:9pt}
table {  }
a:active {  color: #00CC00; text-decoration: none}
a:visited {  color: #000000; text-decoration: none}
.pt9Copy { font-family: "宋体"; font-size: 9pt; text-decoration: none ; line-height: 15pt}

-->
</style>
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">

  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
    <td><font color="#0033FF"><b>盘　点<br>
      </b></font>
      <form method="post" action="" name="form1">
        <font color="#0033FF"><b> 
        <input type="button" name="Button" value="盘点表空表打印" OnFocus=clickbutton(this) OnClick="href1()" class="pt11" onfocus="next(0)">
        <br>
        <br>
        <input type="button" name="Submit2" value=" 盘点数据录入 " OnFocus=clickbutton(this) OnClick="href2()" class="pt11">
        <br>
        <br>
        <input type="button" name="Submit3" value="盘点表结果打印" OnFocus=clickbutton(this) OnClick="href3()" class="pt11">
        <br>
        <br>
        <input type="button" name="Submit4" value="盘点表数据修改" OnFocus=clickbutton(this) OnClick="href4()" class="pt11">
        <br>
        <br>
        <input type="button" name="Submit422" value="  回 主 菜 单 " OnFocus=clickbutton(this) OnClick=parenthref("../../../second.jsp") class="pt11">
        </b></font> 
      </form>
      
    </td>   
      </tr>   
  </table>   
   
<div align="center"></div>   
<div align="center"></div>   
</body></html>   
