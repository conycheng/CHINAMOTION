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
</form>
<%
if ("POST".equals(request.getMethod())){
  String ST_order_type=(String)request.getParameter("radio2");
  String ST_b_date=(String)request.getParameter("textfield");  
  String ST_e_date=(String)request.getParameter("textfield2");  

	server.cm.ebms.cmc.share.CaiGouDinDan CaiGouDinDan_Tmp = new server.cm.ebms.cmc.share.CaiGouDinDan();
	server.cm.ebms.cmc.share.CtReportResult CtReportResult_Tmp = CaiGouDinDan_Tmp.qry(ST_b_date,ST_e_date,ST_order_type);
	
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
		Hashtable Hashtable_Tmp=new Hashtable();
		Hashtable_Tmp=CtReportResult_Tmp.getData();
		SplitDisplay SplitDisplay_temp=new SplitDisplay(request,response,out);
		SplitDisplay_temp.setHashtable(Hashtable_Tmp);
	}
}
%>
	<script language="javascript">
		turnto("0171.jsp");
	</script>


