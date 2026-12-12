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
			java.util.*,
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

<script language="JavaScript">

function href_exit()
{
	<%
	SplitDisplay SplitDisplay_Temp=new SplitDisplay(request,response);
	SplitDisplay_Temp.ClearSession();
	%>
	window.location.href="0901.jsp";
}

function CheckAll(a)
{
	if (form1.query_value.value=="")
		{
		alert("查询条件项非空!");
		form1.query_value.focus();
		return;
		}
		submitform(a);
	}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">

<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt11blue" valign="top">
      <p align="center">&nbsp;</p>
      <p align="center">商品销售售后管理</p>
      <p align="center">客户投诉单查询<br>
      </p>
      <form method="post" action="" name="form1">
        <p align="center">&nbsp;</p>
        <div align="center">
          <table width="480" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
            <tr align="center" valign="middle">
              <td bgcolor="#FFFFFF" width="162" class="pt9" height="29">
                <div align="center">查询类型</div>
              </td>
              <td bgcolor="#FFFFFF" width="87" class="pt9" height="29">
                <div align="center">逻辑关系</div>
              </td>
              <td bgcolor="#FFFFFF" width="219" class="pt9" height="29">
                <div align="center">查询条件</div>
              </td>
            </tr>
            <tr align="center" valign="middle">
              <td bgcolor="#FFFFFF" width="162" height="36">
                <div align="center"> <font face="宋体" size="4" class="pt9">
                  <select name="query_name" onFocus="next(this)" >
                    <option value="2" selected>客户投诉单姓名</option>
                    <option value="1">客户投诉单编号</option>
                  </select>
                  </font> </div>
              </td>
              <td bgcolor="#FFFFFF" width="87" height="36">
                <div align="center"> <font face="宋体" size="4" class="pt9">
                  <select name="query_condi" onFocus="next(this)" >
                    <option value="=" selected>等 于</option>
                    <option value=">=">大于等于</option>
                    <option value="<=">小于等于</option>
                  </select>
                  </font></div>
              </td>
              <td bgcolor="#FFFFFF" width="219" height="36">
                <div align="center"><font face="宋体" size="4" class="pt9">
                  <input type="text" name="query_value" maxlength="30" onFocus="next(this)" size="30" >
                  </font></div>
              </td>
            </tr>
          </table>
        <p>&nbsp;</p></div>
        <p align="center"><font face="宋体" size="4" class="pt9">
          <input type="button" name="b_submit" value="提交(F2)" onClick=CheckAll("090302.jsp") onfocus= clickbutton(this) >
          <input type="button" name="b_reset" value="取消(Alt+F3)" onClick="reset()" onfocus= clickbutton(this) >
          <input type="button" name="b_back" value="返回(Alt+R)"onClick="href_exit()" onfocus= clickbutton(this) >
          </font></p>
        <p>&nbsp; </p>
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