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

<title>商品打包</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css">

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>

<script language="javascript" src="/cms/js/enter.js"></script>


<script language="javascript">
function href()
{
//window.location.href="020152.jsp"
form1.action="020152.jsp";
form1.submit();
}

function href4()
{
//window.location.href="020153.jsp"
form1.action="020153.jsp";
form1.submit();
}
function href6()
{
//window.location.href="020153.jsp"
form1.action="020153.jsp";
form1.submit();
}
</script>
<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td><font color="#0000FF"><b>定价管理</b></font><br>

      <form method="post" action="0101.jsp" name="form1">
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr> 
            <td class="pt9">&nbsp;</td>
          </tr>
        </table>

        <br>
        <br>
        <table width="520" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9">品类</td>
            <td class="pt9" align="center">商品描述</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp; </td>
            <td class="pt9" align="center">&nbsp; </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp; </td>
            <td class="pt9" align="center">&nbsp; </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp; </td>
            <td class="pt9" align="center">&nbsp; </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp; </td>
            <td class="pt9" align="center">&nbsp; </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp; </td>
            <td class="pt9" align="center">&nbsp; </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp; </td>
            <td class="pt9" align="center">&nbsp; </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp; </td>
            <td class="pt9" align="center">&nbsp; </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp; </td>
            <td class="pt9" align="center">&nbsp; </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp; </td>
            <td class="pt9" align="center">&nbsp; </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp; </td>
            <td class="pt9" align="center">&nbsp; </td>
          </tr>
        </table>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">

          <tr align="center"> 

            <td> 
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" class="pt11" onClick="submit()">
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt11" onClick="reset()">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick="href()">
            </td>

          </tr>

        </table>

        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr> 
            <td align="center" height="40">
              <input type="button" onfocus=clickbutton(this) name="b_previous" value="上页(F4)" class="pt11"  onClick="href4()">
              <input type="button" onfocus=clickbutton(this) name="b_next" value="下页(F6)" class="pt11" onClick="href6()">
            </td>
          </tr>
        </table>
      </form>

    </td>

  </tr>

</table>

</body>

</html>

