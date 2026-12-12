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

<title>定价管理</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css">

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>

<script language="javascript" src="/cms/js/enter.js"></script>

<script language="javascript">
function salesplan()
{
//	window.location.href="020101.jsp"
form1.action="020101.jsp";
form1.submit();
}
</script>
<script language="javascript">
function salesrole()
{
//	window.location.href="020102.jsp"
form1.action="020102.jsp";
form1.submit();
}
</script>
<script language="javascript">
function salespackage()
{
//	window.location.href="020104.jsp"
form1.action="020104.jsp";
form1.submit();
}
</script>
<script language="javascript">
function href()
{
parent.location.href="../../../second.jsp"
}
function href2()
{
//window.location.href="020301.jsp"
form1.action="020301.jsp";
form1.submit();
}
</script>

<script languge="javascript">

function href1()

{

window.location.href="0101.htm"

}

</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td class="pt11blue">定价管理<br>

      <form method="post" action="" name="form1">

        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr> 
            <td class="pt9">&nbsp;</td>
          </tr>
        </table>

      <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#FFFFFF" bordercolor="#CCCCCC">
          <tr> 
            <td class="pt9"> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr> 
                  <td class="pt11" width="85" align="right">店面地点</td>
                  <td class="pt11" width="170"> 
                    <input type="text" name="textfield" size="20" class="pt11">
                  </td>
                  <td class="pt11" width="116" align="right">所有店面</td>
                  <td class="pt11" width="136"> 
                    <input type="checkbox" name="checkbox42" value="checkbox" class="pt11">
                  </td>
                </tr>
                <tr> 
                  <td class="pt11" align="right" width="85">销售计划</td>
                  <td class="pt11" width="170"> 
                    <input type="text" name="textfield2" size="20" class="pt11">
                  </td>
                  <td class="pt11" width="116" align="right">所有计划</td>
                  <td class="pt11" width="136"> 
                    <input type="checkbox" name="checkbox2" value="checkbox" class="pt11">
                  </td>
                </tr>
                <tr> 
                  <td class="pt11" align="right" height="26" width="85">品类编号</td>
                  <td class="pt11" height="26" width="170"> 
                    <input type="text" name="textfield3" size="20" class="pt11">
                  </td>
                  <td class="pt11" height="26" width="116" align="right">所有品类</td>
                  <td class="pt11" height="26" width="136"> 
                    <input type="checkbox" name="checkbox3" value="checkbox" class="pt11">
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>

      <br>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">

          <tr align="center"> 

            <td> 
              <input type="button" onfocus=clickbutton(this) name="b_next" value="下一步(F4)"  onClick="href2()" class="pt9">
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt9"  onClick="reset()">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt9"  onClick="href()">
            </td>

          </tr>

        </table>

      </form>

    </td>

  </tr>

</table>

</body>

</html>

