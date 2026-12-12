<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html;charset=gb2312" %>

出错了！！<br>
出错原因：<br><font color=red>
	<%
	String csContent = (String)session.getAttribute("CM_ERROR_STR");
	csContent = new String(csContent.getBytes(),"gb2312");
	out.println(csContent);
	%>
</font>
