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
<link rel="stylesheet" href="../../../ebms.css">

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
	document.form1.b_next.focus()
	form1.action="0802.jsp";
	form1.submit();
}

function href_exit()
{
	window.location.href="index.jsp"
}

</script>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript" src="../../../buttonshare.js"></script>
<script language="javascript" src="../../../CheckAll.js"></script>

<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<script language="JavaScript">
	if (document.all)	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>
<form method="POST" action="--WEBBOT-SELF--">
  <!--webbot bot="SaveResults" startspan U-File="_private/form_results.txt"
  S-Format="TEXT/CSV" S-Label-Fields="TRUE" --><!--webbot bot="SaveResults" endspan -->
  <table width="100%" bordercolordark="#FFFFFF" border="1" bordercolor="330099" class="pt9Copy" cellspacing="0" cellpadding="0">
    <tr> 
      <td> 
        <div align="center">号码状态查询<br>
          <br>
        </div>
      </td>
    </tr>
    <tr> 
      <td> 
        <div align="center">输入号码段： 
          <input
  type="text" name="T1" size="20">
          &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
          <input
  type="button" value="查询" name="B1"
  onClick="window.location.href='0302.jsp';">
        </div>
      </td>
    </tr>
  </table>
</form>
</body>
</html>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>