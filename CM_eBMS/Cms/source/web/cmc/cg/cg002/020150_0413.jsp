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

<title>计划管理</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css">

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>

<script language="javascript" src="/cms/js/enter.js"></script>

<script language="javascript">
function href()
{
//window.location.href="0200.jsp"
form1.action="0200.jsp";
form1.submit();
}
function choose020111()
{
//window.location.href="020111.jsp"
form1.action="020111.jsp";
form1.submit();
}
function choose020112()
{
//window.location.href="020112.jsp"
form1.action="020112.jsp";
form1.submit();
}
function choose020113()
{
//window.location.href="020113.jsp"
form1.action="020113.jsp";
form1.submit();
}
</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td class="pt11blue">打包销售计划管理<br>

      <form method="post" action="020154.jsp" name="form1">

        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr> 
            <td class="pt9">&nbsp;</td>
          </tr>
        </table>

      <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#FFFFFF" bordercolor="#CCCCCC">
          <tr> 
            <td class="pt9" bgcolor="#003399"> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="right">销售计划:</td>
                  <td class="pt11"> 
                    <input type="text" name="textfield" size="20" class="pt11">
                  </td>
                  <td class="pt11">&nbsp;</td>
                  <td class="pt11">&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="right" height="14">所有店面:</td>
                  <td class="pt11" height="14"> 
                    <input type="checkbox" name="checkbox2" value="checkbox" class="pt11">
                  </td>
                  <td class="pt11" height="14">店面选择:</td>
                  <td class="pt11" height="14"> 
                    <input type="button" onfocus=clickbutton(this) name="b_choosedm" value="选择(Alt+D)" class="pt11" onClick="choose020112()">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="right">所有角色:</td>
                  <td class="pt11"> 
                    <input type="checkbox" name="checkbox4" value="checkbox" class="pt11">
                  </td>
                  <td class="pt11">角色选择:</td>
                  <td class="pt11"> 
                    <input type="button" onfocus=clickbutton(this) name="b_choosejs" value="选择(Alt+J)" class="pt11" onClick="choose020111()">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="right">售价:</td>
                  <td class="pt11"> 
                    <input type="text" name="textfield5" size="20" class="pt11">
                  </td>
                  <td class="pt11">开始时间:</td>
                  <td class="pt11"> 
                    <input type="text" name="textfield52" size="20" class="pt11">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="right">最低下限:</td>
                  <td class="pt11"> 
                    <input type="text" name="textfield6" size="20" class="pt11">
                  </td>
                  <td class="pt11">结束时间:</td>
                  <td class="pt11"> 
                    <input type="text" name="textfield53" size="20" class="pt11">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="right">最高上限:</td>
                  <td class="pt11"> 
                    <input type="text" name="textfield7" size="20" class="pt11">
                  </td>
                  <td class="pt11" rowspan="5">备注:</td>
                  <td class="pt11" rowspan="5"> 
                    <textarea name="textfield522" cols="20" class="pt11" rows="5"></textarea>
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="right">结算价:</td>
                  <td class="pt11"> 
                    <input type="text" name="textfield72" size="20" class="pt11">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="right">折扣金额:</td>
                  <td class="pt11"> 
                    <input type="text" name="textfield8" size="20" class="pt11">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="right">折扣率:</td>
                  <td class="pt11"> 
                    <input type="text" name="textfield9" size="20" class="pt11">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="right">最高折扣:</td>
                  <td class="pt11"> 
                    <input type="text" name="textfield92" size="20" class="pt11">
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
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" onClick="submit()" class="pt11">
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt11"  onClick="reset()">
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

