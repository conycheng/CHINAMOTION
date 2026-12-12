<%--
 * @(#)logon_demo_1.jsp 0.01 2002/09/28
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * 
 * This software is the proprietary information of China Motion Telecom, Inc.  
 * Use is subject to license terms.
 *
--%>

<%@ page contentType="text/html;charset=gb2312" %>
<%@ taglib uri="/WEB-INF/tld/waftags.tld" prefix="waf" %>
<jsp:useBean id="browseSession" class="cm.util.BrowseSession" scope="session"></jsp:useBean>

<SCRIPT language="JavaScript">

function checkForm(form) {
	if (form.userName.value.length ==0)
	{
		alert("没有用户名称！");
		form.userName.focus();
		return (false);
	}
	if (form.passwd.value.length ==0)
	{
		alert("没有登录密码！");
		form.passwd.focus();
		return (false);
	}  
}

</SCRIPT>

<div align="center">
请从该页面登录
<form name="logonForm" action="logon.do" method="post" onsubmit="return checkForm(this);">
<table border =0>

<tr><td width="30%">用户名: </td>
<td width="70%">
<input type="text" name="userName" value="<%= browseSession.getAttribute("userName") %>"></td>
</tr><tr>
<tr><td width="30%">密码:</td>
<td width="70%">
<input type="password" name="passwd" value="<%= browseSession.getAttribute("passwd") %>"></td>
</tr>
<tr><td width="30%">用户ID:</td>
<td width="70%">
<input type="text" name="userId" value="<%= browseSession.getAttribute("userId") %>"></td>
</tr>
 <tr>
 <td colspan="2" align="center">
<input type="submit" name="logonButton" value = " 登录"></td></tr>

</table>
</form>
</div>


