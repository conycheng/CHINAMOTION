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
window.location.href=""
}
function href3()
{
window.location.href="010301.jsp"
}
</script>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="../../../ebms.css">
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td class="pt11blue">采购订单打印<br>

      <form method="post" action="010301.jsp" name="form1">
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt11">
          <tr bgcolor="#FFFFFF"> 
            <td align="left">制单人: </td>
            <td align="left">&nbsp; </td>
            <td align="left">单号:</td>
            <td align="left">&nbsp; </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left">供货商: </td>
            <td align="left">&nbsp; </td>
            <td align="left">到货日期:</td>
            <td align="left">&nbsp; </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left">帐期: </td>
            <td align="left">&nbsp; </td>
            <td align="left">价格保护:</td>
            <td align="left">&nbsp; </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left">其他说明: </td>
            <td align="left">&nbsp; </td>
            <td align="left">&nbsp;</td>
            <td>&nbsp;</td>
          </tr>
        </table>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" bgcolor="#003399">
          <tr> 
            <td>
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9">品类号</td>
                  <td class="pt9">名称</td>
                  <td class="pt9">型号规格</td>
                  <td class="pt9">数据</td>
                  <td class="pt9">单价</td>
                  <td class="pt9">金额</td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>  <br>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">

          <tr align="center"> 

            <td> 
                    <input type="hidden" name="b_submit" value="作废(F2)"  onClick="submit()" class="pt11">
                    <input type="hidden" name="b_previous" value="上一步(F6)"  onClick="href1()" class="pt11">
                    <input type="hidden" name="b_next" value="下一步(F4)"  onClick="href2()" class="pt11">
                    
              <input type="button" onfocus=clickbutton(this) name="b_print" value="打印(Alt+P)"  onClick="href3()" class="pt9">
              <input type="button" onfocus=clickbutton(this) name="b_exit" value="退出(F12)"    onClick="href0()" class="pt9">
            </td>        
          </tr>

        </table>

      </form>

    </td>

  </tr>

</table>

</body>

</html>

