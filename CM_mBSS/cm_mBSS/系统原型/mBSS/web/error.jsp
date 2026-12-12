<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

Error <br>
Cause : <br><font color=red>
	<%
	String csContent = (String)session.getAttribute("CM_ERROR_STR");
	csContent = new String(csContent.getBytes(),"gb2312");
	out.println(csContent);
	%>
</font>
