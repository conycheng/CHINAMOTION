<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="../../../commom.inc"%>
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
<script language="javascript" src="../../../quickey.js"></script>

<script language="javascript" src="../../../enter.js"></script>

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

<link rel="stylesheet" href="../../../ebms.css">

</head>



<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">



  

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center" valign="middle"> 

    <td valign="top"><font color="#0033FF"><b> 基 本 资 料 管 理<br>

      </b></font> 

      <form method="post" action="" name="form1">

               

        <table width="520" border="0" cellspacing="1" cellpadding="1">
          <tr> 
            <td height="35" align="center"><font color="#0033FF"><b> 
              <input type="button" name="Button" value="  仓库资料管理  " onfocus=clickbutton(this) Onclick=href("0101.jsp")>
              </b></font></td>
          </tr>
          <tr> 
            <td height="35" align="center"><font color="#0033FF"><b> 
              <input type="button" name="Submit2" value="  门店资料管理  " onfocus=clickbutton(this) Onclick=href("0201.jsp")>
              </b></font></td>
          </tr>
          <tr> 
            <td height="35" align="center"><font color="#0033FF"><b> 
              <input type="button" name="Submit3" value="  专柜资料管理  " onfocus=clickbutton(this) Onclick=href("0301.jsp")>
              </b></font></td>
          </tr>
          <tr> 
            <td height="35" align="center"><font color="#0033FF"><b> 
              <input type="button" name="Submit4" value=" 供货商资料管理 " onfocus=clickbutton(this) Onclick=href("0401.jsp")>
              </b></font></td>
          </tr>
          <tr> 
            <td height="35" align="center"><font color="#0033FF"><b> 
              <input type="button" name="Submit42" value=" 分销商资料管理 " onfocus=clickbutton(this) Onclick=href("0501.jsp")>
              </b></font></td>
          </tr>
          <tr> 
            <td height="35" align="center"><font color="#0033FF"><b> 
              <input type="button" name="Submit44" value="  人员资料管理  " onfocus=clickbutton(this) Onclick=href("0701.jsp")>
              </b></font></td>
          </tr>
          <tr> 
            <td height="35" align="center"><font color="#0033FF"><b> 
              <input type="button" name="Button2" value="  人员更改密码  "  onfocus=clickbutton(this) Onclick=href("0110.jsp")>
              </b></font></td>
          </tr>
          <tr> 
            <td height="35" align="center"><font color="#0033FF"><b>
              <input type="button" name="Submit45" value="  客户资料管理  " onfocus=clickbutton(this) Onclick=href("0801.jsp")>
              </b></font></td>
          </tr>
          <tr>
            <td height="35" align="center"><font color="#0033FF"><b>
              <input type="button" name="Submit452" value="  会员资料管理  " onfocus=clickbutton(this) Onclick=href("0901.jsp")>
              </b></font> </td>
          </tr>
          <tr> 
            <td height="35" align="center"><font color="#0033FF"><b> 
              <input type="button" name="Submit422" value=" 回　主　菜　单 " onfocus=clickbutton(this) Onclick=parenthref("../../../second.jsp")>
              </b></font></td>
          </tr>
        </table>

        </form>

      <font color="#0033FF"><b><br>

      </b></font></td>

  </tr>

</table>



<div align="center"></div>

<div align="center"></div>

</body></html>

