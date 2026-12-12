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
<%
/*
if (!LoginCheck.isTruely(request,response))  return;
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
*/
%>

<script language="javascript">
function turnto(a){
	form1.action=a;
	form1.submit();
}
</script>
<html>
<body>
<form name="form1" method="post" action="">
  <input type="hidden" name="b_date" value="<%=(String)request.getParameter("textfield")%>">
  <input type="hidden" name="e_date" value="<%=(String)request.getParameter("textfield2")%>">
  <input type="hidden" name="tran_site" value="<%=(String)request.getParameter("textfield3")%>">
  <input type="hidden" name="user_id" value="<%=(String)request.getParameter("textfield32")%>">
</form>

<%
if ("POST".equals(request.getMethod())){
  String ST_radio=(String)request.getParameter("radio1");
  String ST_order_type=(String)request.getParameter("radio2");
  String ST_b_date=(String)request.getParameter("textfield");  
  String ST_e_date=(String)request.getParameter("textfield2"); 
	 String ST_user_id=new String("");
	 String ST_tran_site=new String("");
   if ("0".equals(ST_radio)){
      ST_tran_site=(String)request.getParameter("textfield3");  
      ST_user_id="";
    }
    else{
      ST_tran_site="";
      ST_user_id=(String)request.getParameter("textfield32"); 
   }

	server.cm.ebms.cmc.share.FinancialDailyReport FinancialDailyReport_Tmp = new server.cm.ebms.cmc.share.FinancialDailyReport();
	server.cm.ebms.cmc.share.CtDailyReport CtDailyReport_Tmp = FinancialDailyReport_Tmp.qry(ST_b_date,ST_e_date,ST_tran_site,ST_user_id,ST_order_type);
	int i_ErrorNo=CtDailyReport_Tmp.getReturnNo();
	if (i_ErrorNo!=0){
%>
	<script language="javascript">
		alert("<%=CtDailyReport_Tmp.getErrMsg()%>");
		javascript:history.back();
	</script>
<%
	} 
	else{
		Hashtable Hashtable_Tmp=new Hashtable();
		Hashtable_Tmp=CtDailyReport_Tmp.getData();
		SplitDisplay SplitDisplay_temp=new SplitDisplay(request,response,out);
		SplitDisplay_temp.setHashtable(Hashtable_Tmp);
	}
}
/*
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
*/
%>
	<script language="javascript">
		turnto("0131.jsp");
	</script>
</body>
</html>
