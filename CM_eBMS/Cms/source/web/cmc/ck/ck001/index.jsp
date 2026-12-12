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



<script language="javascript" src="/cms/js/quickey.js"></script> 
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js">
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

window.location.href="0801.jsp"

}

</script>



<html>

<head>

<title>Untitled Document</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css">

</head>



<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">



  

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center" valign="middle"> 

    <td><font color="#0033FF"><b> 商 品 入 库 <br>

      </b></font>

      <form method="post" action="" name="form1">

        <p><font color="#0033FF"><b> 

          <input type="button" name="Button" value=" 入 库 单 录 入 " onclick="href1()" onfocus="next(this)">

          <br>

          <br>

          <input type="button" name="Submit2" value=" 入 库 单 打 印 " onclick="href2()">

          <br>

          <br>

          <input type="button" name="Submit3" value=" 入 库 单 作 废 " onclick="href3()">

          <br>

          <br>

<!--           <input type="button" name="Submit4" value=" 入 库 单 修 改 " onclick="href4()"> -->
			<input type="button" name="Submit4" value=" 质 量 机 入 库 " onclick="href4()"> 

          </b></font></p>

        <p><font color="#0033FF"><b>

          <input type="button" name="Submit42" value="   回 主 菜 单  " onClick=parenthref("../../../second.jsp")>

          <br>

          <input type="hidden" name="hiddenField">

          </b></font> </p>

      </form>

      <font color="#0033FF"><b><br>

      </b></font></td>

      </tr>

  </table>



<div align="center"></div>

<div align="center"></div>

</body></html>

