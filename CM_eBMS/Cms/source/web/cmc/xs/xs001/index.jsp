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

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>
<script LANGUAGE="JavaScript">
function OpenAnotherWin(szhref){
        AnotherWin = window.open(szhref,"AnotherWin",
        "status=no,scrollbars=yes,edgeStyle=raised,borderSize=thin,resizeable=0,height=550,width=620,top=0,left=0,toolbar=no,menubar=no,minimize=0");
}
</script>

<%@
page	import="
			java.io.*,
			javax.servlet.*,
			javax.servlet.http.*,
			client.cm.ebms.cmc.share.*
			"
%>

<html>
<%@ page contentType="text/html; charset=gb2312" %>
<head>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<%
 if (!LoginCheck.isTruely(request,response))  return;
%>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF"  class="bgpicture" marginwidth="0" marginheight="0" onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
    <td valign="middle">
      <p>&nbsp;</p>
      <p align="center"><font color="#0033FF"><b><span class="pt11blue">营业点商品销售</span><br>
        </b></font> </p>
      <form method="post" action="" name="form1">
        <p align="center">&nbsp;</p>
        <p align="center"><font color="#0033FF"><b> <span class="pt9">
          <input type="button" name="goods_sales_main" value="营业点普通商品销售" onclick=href("0101.jsp") onfocus= clickbutton(this) >
          </span><font color="#0033FF">
          <input type="button" name="goods_cust_sales" value="营业点会员商品销售" onClick=href("0301.jsp") onfocus= clickbutton(this) disabled= true >
          </font></b></font></p>
        <p class="pt9" align="center"><b><font color="#0033FF">
          <input type="button" name="goods_sales_ready" value="中心店普通商品销售" onClick=href("0800.jsp") onfocus= clickbutton(this) disabled= true >
          <b><font color="#0033FF">
          <input type="button" name="goods_cust_sales2" value="中心店会员商品销售" onClick=href("0301.jsp") onfocus= clickbutton(this) disabled= true >
          </font></b></font></b></p>
        <p class="pt9" align="center"><b><font color="#0033FF">
          <input type="button" name="goods_sales_pay" value="中心店商品收银处理" onClick=href("0900.jsp") onfocus= clickbutton(this) disabled = true >
          </font></b></p>
        <p class="pt9" align="center"><b><font color="#0033FF">
          <input type="button" name="cancel_sales" value="交  易 红 单 处 理" onclick=href("0501.jsp") onfocus= clickbutton(this) >
          </font></b></p>
        <p class="pt9" align="center"><b><font color="#0033FF">
          <input type="button" name="tran_query" value="营业点商品交易查询" onClick=href("0401.jsp") onfocus= clickbutton(this) >
          </font></b></p>
        <p class="pt9" align="center"><b><font color="#0033FF">
          <input type="button" name="tran_query_old" value="商品质量仓入库交易" onClick=href("0901.jsp") onFocus= clickbutton(this) >
          </font></b></p>
        <p class="pt9" align="center"><span class="pt9"><b><font color="#0033FF">
          <input type="button" name="return_main" value="返 回 系统 主 菜 单" onClick=parenthref("../../../second.jsp") onfocus= clickbutton(this) >
          </font></b></span><font color="#0033FF"><br>
          <br>
          <br>
          </font> </p>
      </form>
      <div align="center"><font color="#0033FF"><b><br>
        </b></font></div>
    </td>
  </tr>
</table>

<div align="center"></div>
<div align="center"></div>
</body></html>