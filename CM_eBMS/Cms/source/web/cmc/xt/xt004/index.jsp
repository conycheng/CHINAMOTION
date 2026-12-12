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

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css">

</head>



<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center" valign="middle"> 

    <td><font color="#0033FF"><b>角 色 权 限 管 理</b></font><font color="#0033FF"><b></b></font><font color="#0033FF"><b><br>

      </b></font>

      <form name="form1" method="post" action="">

        <table width="520" border="0" cellspacing="1" cellpadding="1">

          <tr> 

            <td height="35" align="center"><font color="#0033FF"><b> 

              <input type="button" name="Button" value=" 角 色 权 限 管 理 " onfocus=clickbutton(this) Onclick="href1()">

              </b></font></td>

          </tr>

          <tr> 

            <td height="35" align="center"><font color="#0033FF"><b> 

              <input type="button" name="Submit4222" value="   回　主　菜  单  " onfocus=clickbutton(this) Onclick=parenthref("../../../second.jsp")>

              </b></font></td>

          </tr>

        </table>

      </form>

      

    </td>

      </tr>

  </table>

</body></html>

