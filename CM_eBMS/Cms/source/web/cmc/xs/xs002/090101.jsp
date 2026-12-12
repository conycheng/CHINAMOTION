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

<script languge="javascript">
function href_next()
{
	var inputStr
	inputStr = document.form1.querytext.value
	if (inputStr == null || inputStr == "")
	{
		alert("输入的项目为空!请重新输入!");
		document.form1.querytext.focus()
	}
	else
	{
		document.form1.b_submit.focus()
		form1.action="090102.jsp";
		form1.submit();
	}
}

function href_parent()
{
	window.location.href="0901.jsp"
}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt11blue" valign="middle">
      <p align="center">&nbsp;</p>
      <p align="center">商品销售售后管理</p>
      <p align="center">客户投诉登记表</p>
      <form method="post" action="" name="form1">
        <div align="center">
          <table width="480" border="0" cellspacing="0" cellpadding="0" class="pt9">
            <tr>
              <td align="center" valign="middle">
                <div align="left">
                  <p align="center">&nbsp;</p>
                  <table width="480" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399" align="center">
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="28%" valign="middle" height="26" class="pt9">
                        <div align="center">查询类型</div>
                      </td>
                      <td width="18%" valign="middle" height="26" class="pt9">
                        <div align="center">查询逻辑</div>
                      </td>
                      <td width="54%" valign="middle" height="26" class="pt9">
                        <div align="center">查询条件</div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="28%" valign="middle" height="32">
                        <div align="center"><font face="宋体" size="4" class="pt9">
                          <select name="queryname" onfocus="next(this)">
                            <option value="1" selected>客 户 编 号</option>
                            <option value="2">客户投诉单姓名</option>
                          </select>
                          </font><font face="宋体" size="4" class="pt9"> </font></div>
                      </td>
                      <td width="18%" valign="middle" height="32">
                        <div align="center"><font face="宋体" size="4" class="pt9">
                          <select name="querycondi" onfocus="next(this)">
                            <option value="=" selected>等 于</option>
                            <option value="&gt;=">大于等于</option>
                            <option value="&lt;=">小于等于</option>
                          </select>
                          </font></div>
                      </td>
                      <td width="54%" valign="middle" height="32">
                        <div align="center"><font face="宋体" size="4" class="pt9">
                          <input type="text" name="querytext" maxlength="30" onFocus="next(this)" size="30">
                          </font></div>
                      </td>
                    </tr>
                  </table>
                  <p align="center"><font face="宋体" size="4" class="pt9">
                    <input type="button" name="b_submit" value="确认输入(F2)" onClick="href_next()" onfocus= clickbutton(this) >
                    <input type="button" name="b_cancel" value="取消输入(Alt+F3)" onClick="reset()"  onfocus= clickbutton(this) >
                    <input type="button" name="b_back" value="返回(Alt+R)" onClick="href_parent()"  onfocus= clickbutton(this) >
                    </font></p>
                </div>
              </td>
            </tr>
          </table>
        </div>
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