<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	JDK1.3,weblogic5.1
Author：		钟学明
Updated：		
Date：			2001-5-29
-->
<%@ page language="java" contentType="text/html; charset=gb2312" %>

<%@ 
page import="
        java.io.*,
				javax.servlet.*,
				java.util.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				"
%>

<script language="javascript">
function turnto(a){
	form1.action=a;
	form1.submit();
}
</script>
<form name="form1" method="post" action="">
  <input type="hidden" name="b_date" value="<%=(String)request.getParameter("textfield")%>">
  <input type="hidden" name="e_date" value="<%=(String)request.getParameter("textfield2")%>">
  <input type="hidden" name="user_id" value="<%=(String)request.getParameter("user_id")%>">
</form>
<%
if ("POST".equals(request.getMethod())){
  String ST_b_date=(String)request.getParameter("textfield");  
  String ST_e_date=(String)request.getParameter("textfield2");
  String ST_user_id=(String)request.getParameter("user_id");

	server.cm.ebms.cmc.share.GsmAgent GsmAgent_Tmp = new server.cm.ebms.cmc.share.GsmAgent();
	server.cm.ebms.cmc.share.CtReportResult CtReportResult_Tmp = GsmAgent_Tmp.qry(ST_b_date,ST_e_date,ST_user_id);
	
	int i_ErrorNo=CtReportResult_Tmp.getReturnNo();
	if (i_ErrorNo!=0){
%>
	<script language="javascript">
		alert("<%=CtReportResult_Tmp.getErrMsg()%>");
		javascript:history.back();
	</script>
<%
	}
	else{
		String[][] ST_Data=CtReportResult_Tmp.getArrData();
		Vector Vector_Head=new Vector();
		Vector_Head=CtReportResult_Tmp.getHead();
		session.setAttribute("cm.ebms.cmc.bb.yingshou.head",Vector_Head);
		SplitDisplay SplitDisplay_temp=new SplitDisplay(request,response,out);
		session.removeAttribute("cm.ebms.cmc.Hashtable_save");
		SplitDisplay_temp.setHashtable(ST_Data);
	}
}
%>
	<script language="javascript">
		turnto("0211.jsp");
	</script>


