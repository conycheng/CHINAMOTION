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
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script languge="javascript">
function href0()
{
parent.location.href="indexout.jsp"
}
function href1()
{
window.location.href=""
}
function href2()
{
window.location.href="020301.jsp"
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
      <td>
      <p><b class="pt11"><font color="#0000FF">询 价 资 料 查 询 统 计</font></b></p>
         <form method="post" action="0102.jsp">
        <table width="100%" border="0" cellspacing="1" cellpadding="1">
          <tr> 
            <td class="pt11" align="right">营业点编号</td>
            <td align="left"> 
              <input type="text" name="textfield34" size="20" onFocus=next(1)" class="pt11">
            </td>
          </tr>
          <tr> 
            <td class="pt11" align="right">销售计划</td>
            <td align="left"> 
              <input type="text" name="textfield35" size="20" onFocus=next(1)" class="pt11">
            </td>
          </tr>
          <tr> 
            <td class="pt11" align="right">品类</td>
            <td align="left"> 
              <input type="text" name="textfield36" size="20" onFocus=next(1)" class="pt11">
            </td>
          </tr>
        </table>
        <p>&nbsp;</p>
        <table width="100%" border="0" cellspacing="1" cellpadding="1">
          <tr>
            <td align="center"> 
              <input type="hidden" name="b_submit" value="提交(F2)"  onClick="submit()" class="pt11">
              <input type="hidden" name="b_previous" value="上一步(F6)"  onClick="href1()" class="pt11">
              <input type="button" onfocus=clickbutton(this) name="b_next" value="下一步(F4)"  onClick="href2()" class="pt9">
              <input type="hidden" name="b_print" value="打印(Alt+P)"  onClick="href3()" class="pt11">
              <input type="button" onfocus=clickbutton(this) name="b_exit" value="退出(F12)"    onClick="href0()" class="pt9">
            </td>
          </tr>
        </table>
        <p>&nbsp; </p>
        </form> 
  </table>   
</body></html>  
