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
  String ST_b_date=(String)request.getParameter("textfield");  
  String ST_e_date=(String)request.getParameter("textfield2");  

	server.cm.ebms.cmc.share.IncomeGather IncomeGather_Tmp = new server.cm.ebms.cmc.share.IncomeGather();
	server.cm.ebms.cmc.share.CtIncomeGather CtIncomeGather_Tmp = IncomeGather_Tmp.qry(ST_b_date,ST_e_date);
	
	int i_ErrorNo=CtIncomeGather_Tmp.getReturnNo();
	if (i_ErrorNo!=0){
%>
	<script language="javascript">
		alert("<%=CtIncomeGather_Tmp.getErrMsg()%>");
		javascript:history.back();
	</script>
<%
	}
	else{
		String[][] ST_Data=CtIncomeGather_Tmp.getArrData();
System.out.println("ST_data is "+ST_Data.length);
System.out.println("ST_data is "+ST_Data[0].length);
		Vector Vector_Head=new Vector();
		Vector_Head=CtIncomeGather_Tmp.getHead();
System.out.println("Head is "+Vector_Head.size());
		session.setAttribute("cm.ebms.cmc.bb.incomegather.head",Vector_Head);
System.out.println("1=================");
		SplitDisplay SplitDisplay_temp=new SplitDisplay(request,response,out);
System.out.println("2=================");
		SplitDisplay_temp.setHashtable(ST_Data);
System.out.println("3=================");
	}
}
%>
	<script language="javascript">
		turnto("0121.jsp");
	</script>


