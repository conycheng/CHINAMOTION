<%--
 * @(#)logon_demo_2.jsp 0.01 2002/09/28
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

<div align="center">
用户登录成功！
用户名: <%= browseSession.getAttribute("userName") %>
密码: <%= browseSession.getAttribute("passwd") %>
用户ID: <%= browseSession.getAttribute("userId") %>
<a href="main.screen">上一步</a> 
</div>


