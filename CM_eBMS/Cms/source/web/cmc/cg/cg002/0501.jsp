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

<title>价格查询</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css">

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>

<script language="javascript" src="/cms/js/enter.js"></script>

<script language="javascript">
function pricesearch()
{
//	window.location.href="020201.jsp"
form1.action="020201.jsp";
form1.submit();
}
function historypricesearch()
{
//	window.location.href="020202.jsp"
form1.action="020202.jsp";
form1.submit();
}
function href()
{
//window.location.href="0200.jsp"
form1.action="0200.jsp";
form1.submit();
}
</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td class="pt11blue" align="center">价格查询<br>

      <form method="post" action="" name="form1">
        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#003399">
          <tr> 
            <td class="pt9"> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="right">销售计划:</td>
                  <td class="pt11" width="171"> 
                    <input type="text" name="textfield" size="20" class="pt11">
                  </td>
                  <td class="pt11" width="70">所有计划:</td>
                  <td class="pt11" width="187"> 
                    <input type="checkbox" name="checkbox1" value="checkbox" class="pt11">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="right" width="79">店面地点:</td>
                  <td class="pt11" width="171"> 
                    <input type="text" name="textfield2" size="20" class="pt11">
                  </td>
                  <td class="pt11" width="70">所有店面:</td>
                  <td class="pt11" width="187"> 
                    <input type="checkbox" name="checkbox2" value="checkbox" class="pt11">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="right" width="79">品类编号:</td>
                  <td class="pt11" width="171"> 
                    <input type="text" name="textfield3" size="20" class="pt11">
                  </td>
                  <td class="pt11" width="70">所有品类:</td>
                  <td class="pt11" width="187"> 
                    <input type="checkbox" name="checkbox3" value="checkbox" class="pt11">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="right" width="79">&nbsp;</td>
                  <td class="pt11" width="171">&nbsp;</td>
                  <td class="pt11" width="70">&nbsp;</td>
                  <td class="pt11" width="187">&nbsp;</td>
                </tr>
              </table>
            </td>
          </tr>
        </table>

        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr align="center"> 
            <td align="right"> 
              <input type="button" onfocus=clickbutton(this) name="b_pricesearch" value="现行价格(Alt+P)" class="pt11"  onClick="pricesearch()">
            </td>
            <td align="left"> 
              <input type="button" onfocus=clickbutton(this) name="b_historypricesearch" value="历史价格(Alt+H)" class="pt11" onClick="historypricesearch()">
            </td>
          </tr>
          <tr align="center"> 
            <td colspan="2" height="5"></td>
          </tr>
          <tr align="center"> 
            <td align="right"> 
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt11"  onClick="reset()">
            </td>
            <td align="left"> 
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11"  onClick="href()">
            </td>
          </tr>
        </table>

      </form>

    </td>

  </tr>

</table>

</body>

</html>

