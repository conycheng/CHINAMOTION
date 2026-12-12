<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!--
Function：
Designed：	深圳润迅信息技术有限公司eBMS项目组
Descript：
Parameter：
Author：		陈玮
Updated：
Date：			2001-03-20
-->

<%
	//no cache cotroll  inc page
    response.setHeader("Pragma", "No-cache");
    response.setHeader("Cache-Control", "no-cache");
    response.setDateHeader("Expires", 0);
%>

<html>
<head>
<%@ page contentType="text/html;charset=gb2312" import ="client.cm.ebms.cmc.share.*"%>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">

<%@
page	import="
			java.io.*,
			javax.servlet.*,
			javax.servlet.http.*,
			client.cm.ebms.cmc.share.*
			"
%>

<%
 if (!LoginCheck.isTruely(request,response))  return;
%>

</head>

<script language="javascript">
function href_next()
{
	var inputStr
	inputStr = document.form1.cm_id.value
	if (inputStr == null || inputStr == "")
	{
	alert("输入的项目为空!请重新输入!");
	document.form1.cm_id.focus()
	}
	else
	{
	document.form1.b_next.focus()
	form1.action="0101.jsp";
	form1.submit();
	}
}

function href_exit()
{
	window.location.href="index.jsp"
}

</script>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<body bgcolor="#FFFFFF"  class="bgpicture" topmargin="0" onload="foc()">
<script language="JavaScript">
	if (document.all)	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
    <td>
      <p>&nbsp;</p>
      <p><b class="pt11"><font color="#0000FF">普通营业点商品销售</font></b></p>
      <form name="form1" method="post" action="">
        <table width="300" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr>
            <td>
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr>
                  <td bgcolor="#FFFFFF" class="pt9" align="right" height="35">营业员CM号:</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" valign="middle">
                    <input type="text" name="cm_id" size="20" onFocus="next(this)" class="pt9" maxlength="20">
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" name="b_next" value="下一步(F4)" onClick = "href_next()" onfocus= clickbutton(this) >
        <input type="button" name="b_reset" value="重填(Alt+F3)" onClick = "resetform()" onfocus= clickbutton(this) >
        <input type="button" name="b_exit" value="退  出(F12)" onClick = "href_exit()" onfocus= clickbutton(this) >
        <br>
        <br>
      </form>
    </td>
  </tr>
</table>
</body>
</html>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>