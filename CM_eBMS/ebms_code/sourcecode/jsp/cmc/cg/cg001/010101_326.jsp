<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="../../../commom.inc"%>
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
<html>

<head>

<title>采购定单</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="../../../ebms.css">

</head>

<script language="javascript" src="../../../quickey.js"></script>

<script language="javascript" src="../../../enter.js"></script>

<script language="javascript">
function href()
{
//window.location.href="0100.jsp"
form1.action="0100.jsp";
form1.submit();
}
</script>
<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td class="pt11blue" height="23">采购定单<br>

      <form method="post" action="010102.jsp" name="form1">
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9">
          <tr bgcolor="#FFFFFF"> 
            <td align="left">制单人: </td>
            <td align="left"> 单号: </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left">到货仓库:</td>
            <td align="left">供货商: </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left">到货日期:</td>
            <td align="left">其他说明: </td>
          </tr>
        </table>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" bgcolor="#003399">
          <tr> 
            <td>
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9">品类名称</td>
                  <td class="pt9">数量</td>
                  <td class="pt9">单价</td>
                  <td class="pt9">赠品</td>
                  <td class="pt9">总金额</td>
                  <td class="pt9">价格保护</td>
                  <td class="pt9">帐期</td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp;</td>
                  <td class="pt9">&nbsp;</td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp;</td>
                  <td class="pt9">&nbsp;</td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp;</td>
                  <td class="pt9">&nbsp;</td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp;</td>
                  <td class="pt9">&nbsp;</td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp; </td>
                  <td class="pt9">&nbsp;</td>
                  <td class="pt9">&nbsp;</td>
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
            <td align="center">
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" class="pt11"  onClick="submit()">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick="href()">
            </td>
          </tr>
          <tr align="center"> 
            <td align="center"> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
          </tr>
        </table>

      </form>

    </td>

  </tr>

</table>

</body>

</html>

