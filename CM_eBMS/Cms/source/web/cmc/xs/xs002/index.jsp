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

<%@ page contentType="text/html;charset=gb2312" import ="client.cm.ebms.cmc.share.*"%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<html>
<head>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" class="bgpicture"  marginwidth="0" marginheight="0" onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="500" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
    <td>
      <p>&nbsp;</p>
      <p><font color="#0033FF"><b><span class="pt11blue">商品销售售后管理</span><br>
        </b></font> </p>
      <form method="post" action="" name="form1">
        <p align="center"><font color="#0033FF"><b> <span class="pt9">
          <input type="button" name="Button" value="    退货    " onclick=href("0100.jsp") onfocus= clickbutton(this) >
          <br>
          <br>
          <input type="button" name="Submit2" value="    换货    " onclick=href("0201.jsp") onfocus= clickbutton(this) >
          <br>
          <br>
          <input type="button" name="Submit3" value="  维修养护  " onclick=href("0301.jsp") onfocus= clickbutton(this) >
          <br>
          </span></b></font><span class="pt9"><font color="#0033FF"><b> <br>
          <input type="button" name="Submit32" value="客户资料登记" onClick=href("0501.jsp")  onfocus= clickbutton(this) >
          <br>
          <br>
          <input type="button" name="Submit33" value="  备机借用  " onClick=href("0601.jsp") onfocus= clickbutton(this) >
          <br>
          <br>
          <input type="button" name="Submit34" value="  备机管理  " onClick=href("0801.jsp") onfocus= clickbutton(this) >
          <br>
          <br>
          <input type="button" name="Submit35" value="  客户投诉  " onClick=href("0901.jsp")  onfocus= clickbutton(this) >
          <br>
          <br>
          <input type="button" name="Submit422" value="  回主菜单  " onClick=parenthref("../../../second.jsp") onfocus= clickbutton(this) >
          <br>
          <br>
          <br>
          </b></font> </span></p>
      </form>
      <div align="center"><span class="pt9"><font color="#0033FF"><b></b></font></span><font color="#0033FF"><b><br>
        </b></font></div>
    </td>
  </tr>
</table>

<div align="center"></div>
<div align="center"></div>
</body></html>

<%
	//SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	//SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	//SystemOprate_Tmp1.ResetSystemParameter();
%>
