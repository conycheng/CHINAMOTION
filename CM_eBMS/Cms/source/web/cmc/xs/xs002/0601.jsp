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
			client.cm.ebms.cmc.share.ClientTranslate,
			client.cm.ebms.cmc.share.XmlStrRepl,
			client.cm.ebms.cmc.share.charType
			"
%>

<%
 if (!LoginCheck.isTruely(request,response))  return;
%>

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script languge="javascript">
function href1()
{
window.location.href="060101.jsp"
}
function href2()
{
window.location.href="0602.jsp"
}
function href3()
{
window.location.href="0603.jsp"
}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt11blue" valign="middle">
      <p>&nbsp;</p>
      <p align="center">商品销售售后管理</p>
      <p align="center">备机借用管理<br>
      </p>
      <form method="post" action="" name="form1" enctype="multipart/form-data">
        <p align="center">
          <input type="button" name="b_add" value="备机借用增加(F7)"  onClick=href("060101.jsp")  onfocus= clickbutton(this) >
          <br>
          <br>
          <input type="button" name="b_delete" value="备机借用还机(F8)"  onClick=href("0602.jsp")  onfocus= clickbutton(this) >
          <br>
          <br>
          <input type="button" name="b_preview" value="备机借用查询(F9)"  onClick=href("0603.jsp")  onfocus= clickbutton(this) >
          <br>
          <br>
          <input type="button" name="b_back" value="返回(Alt+R)" onClick=href("index.jsp")  onfocus= clickbutton(this) >
          <br>
        </p>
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