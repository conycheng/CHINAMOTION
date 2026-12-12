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

<%@ page contentType="text/html;charset=gb2312"%>

<%@
page import="
        java.io.*,
				java.util.*,
				javax.servlet.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				"
%>

<%
// if (!LoginCheck.isTruely(request,response))  return;
%>

<html>
<head>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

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
 //if (!LoginCheck.isTruely(request,response))  return;
%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script languge="javascript">

function href_exit()
	{
		window.location.href="index.jsp"
	}

function href_next()
	{
		form1.action="0301_pre.jsp";
		form1.submit();
	}
</script>

<body bgcolor="#FFFFFF"  class="bgpicture"  topmargin="0" onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center" height="450">
  <tr align="center">
    <td class="pt11blue" valign="top"></td>
  </tr>
  <tr align="center">
    <td class="pt11blue" valign="top">
      <p>&nbsp;</p>
      <p>营业点商品会员销售</p>
      <p>会员资料登记</p>
      <form method="post" action="" name="form1">
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr>
            <td align="center" valign="top">
              <p>&nbsp;</p>
              <table width="320" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399" class="pt9">
                <tr bgcolor="#FFFFFF" align="center" valign="middle">
                  <td class="pt9">
                    <div align="center"><font face="宋体">营业员CM号：</font></div>
                  </td>
                  <td class="pt9">
                    <p align="center"><font face="宋体">
                      <input type="text" name="cm_id" maxlength="20" onFocus="next(this)" CM_EBMS_CMC_Title="营业员CM号"  CM_EBMS_CMC_Check="notnull" >
                      </font></p>
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center" valign="middle">
                  <td class="pt9">
                    <div align="center"><font face="宋体">会员 编号：</font></div>
                  </td>
                  <td class="pt9">
                    <div align="center"><font face="宋体">
                      <input type="text" name="cust_id" maxlength="20" onFocus="next(this)" CM_EBMS_CMC_Title="会员编号"  CM_EBMS_CMC_Check="notnull" >
                      </font></div>
                  </td>
                </tr>
              </table>
              <p>
                <input type="button" name="b_preview" value="预览客户资料(F9)" onClick="CheckAllValid('0302.jsp')" onfocus= clickbutton(this) >
                <input type="button" name="b_reset" value="重置(Alt+F3)" onClick="resetform()" onfocus= clickbutton(this) >
                <input type="button" name="b_exit" value="退出(F12)" onClick="href_exit()" onfocus= clickbutton(this) >
              </p>
              <p>&nbsp;</p>
            </td>
          </tr>
        </table>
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