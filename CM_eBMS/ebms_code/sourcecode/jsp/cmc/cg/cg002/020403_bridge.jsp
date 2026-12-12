<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>

<%@
page import="
        java.io.*,
				javax.servlet.*,
				java.util.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				"
%>
<%
 if (!LoginCheck.isTruely(request,response))  return;
%>
<%
	AprilDisplay AprilDisplay_020403bridge = new AprilDisplay();
	AprilDisplay_020403bridge.Show_Turnto(response, out);
%>
<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	String St_ReviewPage=new String("");
	St_ReviewPage = XiTong_Value.getPageName();

	Vector Vector_overall=(Vector)session.getAttribute("overall");
	if (Vector_overall!=null){
	    session.removeAttribute("overall"); 
	}
%>	
<form name="form1" method="post">
</form>
<script language="javascript">
	turnto("020403.jsp");
</script>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>