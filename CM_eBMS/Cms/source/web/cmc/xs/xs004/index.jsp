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
</head>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>

<script languge="javascript">

function href7()
{
parent.location.href="cms/second.jsp"
}
function href1()
{
window.location.href="0101.jsp"
}
function href2()
{
window.location.href="0201.jsp"
}
function href3()
{
window.location.href="0301.jsp"
}

</script>
<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center" height="450">
  <tr align="center">
    <td class="pt11blue" valign="top">询 价 管 理<br>
      <form method="post" action="" name="form1" enctype="multipart/form-data">
        <input type="button" name="b_add" value="询价登记(F7)"  onClick=href("0101.jsp") disabled= true >
        <br>
        <br>
        <input type="button" name="b_delete" value="询价修改(F8)" onClick=href("0201.jsp") disabled= true >
        <br>
        <br>
        <input type="button" name="b_preview" value="询价查询(F9)"  onClick=href("0301.jsp") disabled= true >
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr align="center">
            <td> <br>
              <input type="button" name="Submit422" value="  回主菜单  " onClick=parenthref("../../../second.jsp")>
            </td>
          </tr>
        </table>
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