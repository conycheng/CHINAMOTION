<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page language="java" contentType="text/html; charset=gb2312" %>

<%@ 
		page import="
						java.io.*,
						javax.servlet.*,
						java.util.*,
						javax.servlet.http.*,
						client.cm.ebms.cmc.share.*,
						cm.*
						"	
%>
<%
 if (!LoginCheck.isTruely(request,response))  return;
%>

<%
	String report_permiss_function_id="bb00103";

%>
<%@ include file="permiss.jsp"%>
<html>
<head>
<title>库存查询报表</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css">
</head>
<script language="javascript" src="../../enter.js"></script>

<body>
<h2 align=center>库存查询报表</h2>
<%
		String SSupplyID = (String)request.getParameter("supply");
		if (SSupplyID==null) SSupplyID = "";

		String SStorType = (String)request.getParameter("stock");
		if (SStorType==null) SStorType = "";		
%>

<%
		server.cm.ebms.cmc.share.RptStock st = new server.cm.ebms.cmc.share.RptStock();		
		server.cm.ebms.cmc.share.ctRptStock result = st.qryStoreBySupply(SSupplyID, SStorType);
//		server.cm.ebms.cmc.share.ctRptStock result = st.qryStoreBySupply("048", "Z");
		
		if (result.i_result<0) {
%>
		<script language="javascript">
			alert("<%=result.ST_ErrorMsg%>");
			window.location.href = "0101.jsp";
		</script>	
<%			
		}
		
		Vector header = result.VHeader;
		Vector VSupplyName = result.VOthers;
		if (VSupplyName==null || VSupplyName.size()<=0) {
%>
		<script language="javascript">
			alert("你输入的供应商号码不存在。");
			window.location.href = "0101.jsp";
		</script>	
<%			
				return;				
		}
				
		RptDisplay disp = new RptDisplay(request, response);

		for (int i=0; i<header.size(); i++) {
			String s=(String)header.elementAt(i);
			disp.AddColHeader(s);
		}
		
		String[][] data = result.arrData;
		if (data==null || data.length<=0) {
%>
		<script language="javascript">
			alert("没有查询结果。");
			window.location.href = "0101.jsp";
		</script>	
<%			
				return;
			}
	
			Hashtable ht = InvertFun.ArrayToHash(data);
			disp.setRecords(ht);
			disp.setTableWidth(0);
%>
			<h4 align=center><%=(String)VSupplyName.elementAt(0)%></h4>
<%
			disp.FirstSection();
%>
<form name="form1" method="post" action="">
  <div align="center">
    <input type="button" name="Button" class="pt11" value="后退" onclick=href("0101.jsp")>
    <input type="button" name="Submit2" class="pt11" value="打印" onclick=print()>
  </div>
</form>

</body>
</html>

</body>
</html>