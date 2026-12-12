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
<script languge="javascript">
function href0()
{
parent.location.href="../../../second.jsp"
}
function href1()
{
window.location.href=""
}
function href2()
{
window.location.href="010401.jsp"
}
function href3()
{
window.location.href=""
}
</script>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="../../../ebms.css">
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">
  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
      
    <td class="pt11"> 
      <p class="pt11"><b class="pt11"><span style="mso-bidi-font-size: 10.0pt; font-family: 宋体; mso-ascii-font-family: Times New Roman; mso-hansi-font-family: Times New Roman; mso-bidi-font-family: Times New Roman; mso-font-kerning: 1.0pt; mso-ansi-language: EN-US; mso-fareast-language: ZH-CN; mso-bidi-language: AR-SA"><font color="#0000FF">采购订单查询</font></span></b></p>    
        <form name="form1" method="post" action="">
        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="512">订单日期：
                    <input type="text" name="T1" size="10" onfocus="next(this)" >
                    到
                    <input type="text" name="T2" size="10" onfocus="next(this)" >
                  </td>
                </tr>
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="512">采购定单编号: 
                    <input type="text" name="textfield" size="20" onfocus="next(this)" >
                  </td>
                </tr>
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="512"> 
                    <p align="center"> 
                      <input type="hidden" name="b_submit" value="提交(F2)"  onClick="submit()" class="pt11">
                      <input type="hidden" name="b_previous" value="上一步(F6)"  onClick="href1()" class="pt11">
                      <input type="button" onfocus=clickbutton(this) name="b_next" value="下一步(F4)"  onClick="href2()" class="pt9">
                      <input type="hidden" name="b_print" value="打印(Alt+P)"  onClick="href3()" class="pt11">
                      <input type="button" onfocus=clickbutton(this) name="b_exit" value="退出(F12)"    onClick="href0()" class="pt9">
                    </p>
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
      </form> 
         </table> 
</body></html> 
