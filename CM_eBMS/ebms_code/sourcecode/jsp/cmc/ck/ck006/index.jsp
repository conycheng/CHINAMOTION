<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		周浩靓
Updated：		
Date：			2001-03-28
-->
<%@ page contentType="text/html;charset=gb2312" %>
<%@
page import="
        java.io.*,
				javax.servlet.*,
				java.util.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				"
%>
<%
if (!LoginCheck.isTruely(request,response))  return;
%>


<script langugage="javascript" src="../../../quickey.js">

</script>

<script langugage="javascript" src="../../../enter.js">

</script>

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

function href5(){

window.location.href="2001.jsp"

}



</script>



<html>

<head>

<title>Untitled Document</title>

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



<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">



  

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center" valign="middle"> 

    <td class="pt11"> 

      <p><font color="#0033FF"><b>序列号商品管理<br>

        </b></font></p>

      <form method="post" action="" name="form1">

        <p><font color="#0033FF"><b>

          <input type="button" name="Submit4" value="序列号商品修改" onClick="href4()" class="pt11" onfocus="next(this)">

          </b></font></p>

        <p><font color="#0033FF"><b> 

          <input type="button" name="Submit42" value=" 商品库存查询"  onfocus="next(this)" onClick="href5()" class="pt11"> 

          <br>

          <br>

          <input type="button" name="Submit422" value="回　主　菜　单" onClick=parenthref("../../../second.jsp") class="pt11">

          </b></font></p>

      </form>

      <p><font color="#0033FF"><b><br>

        </b></font></p>

      </td>    

      </tr>    

  </table>    

    

<div align="center"></div>    

<div align="center"></div>    

</body></html>    

