<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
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
<html>

<head>

<title>Untitled Document</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css">

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>

<script language="javascript" src="/cms/js/enter.js"></script>

<script languge="javascript">

function href1()

{

window.location.href="0101.htm"

}

</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td class="pt11blue">标题<br>

      <form method="post" action="" name="form1">

        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">

        <tr>

            <td>说明以及一些表格之外的内容。</td>

        </tr>

      </table>

      <br>

      <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#330099">

        <tr>

          <td>&nbsp;</td>

        </tr>

      </table>

      <br>

      <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#330099">

        <tr> 

          <td>&nbsp;</td>

        </tr>

      </table>

      <br>

      <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#330099">

        <tr> 

          <td>&nbsp;</td>

        </tr>

      </table> 

        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">

          <tr align="center"> 

            <td> 

              <input type="button" onfocus=clickbutton(this) name="Button" value="提交(F2)" onclick="submit()" onfocus="next(this)">

              <input type="button" onfocus=clickbutton(this) name="Submit2" value="增加(F7)" onclick="href1()" onfocus="next(this)">

              <input type="button" onfocus=clickbutton(this) name="Submit3" value="Button">

              <input type="button" onfocus=clickbutton(this) name="Submit4" value="Button">

              <input type="button" onfocus=clickbutton(this) name="Submit5" value="Button">

              <input type="button" onfocus=clickbutton(this) name="Submit6" value="Button">

            </td>

          </tr>

        </table>

      </form>

    </td>

  </tr>

</table>

</body>

</html>

