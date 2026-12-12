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
	String report_permiss_function_id="bb00101";

%>
<%@ include file="permiss.jsp"%>
<html>
<head>
<title>商品库存结构报表</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../ebms.css">
</head>
<script language="javascript" src="../../enter.js"></script>
<body>
<h2 align=center>商品库存结构报表</h2>
<%
		java.util.Calendar rightnow = java.util.Calendar.getInstance();
		String sToday =  new String();
		String SModelType = charType.UnicodeToGB((String)request.getParameter("model"));
		if (SModelType==null) SModelType = "";
		if (SModelType.equals("0")) SModelType = "";
		
		String SStorType = charType.UnicodeToGB((String)request.getParameter("stock"));
		if (SStorType==null) SStorType = "";
		if (SStorType.equals("0")) SStorType = "";
		
		String SBrand = charType.UnicodeToGB((String)request.getParameter("brand"));
		if (SBrand==null) SBrand = "";
		if (SBrand.equals("0")) SBrand = "";

		sToday = (new Integer(rightnow.get(Calendar.YEAR))).toString();
		sToday += "-" ;
		sToday += (new Integer(rightnow.get(Calendar.MONTH))).toString();
		sToday += "-" ;
		sToday += (new Integer(rightnow.get(Calendar.DAY_OF_WEEK))).toString();
%>
<h5>制表时间：<%=sToday%></h5>
<%
		server.cm.ebms.cmc.share.RptStock st = new server.cm.ebms.cmc.share.RptStock();
//		server.cm.ebms.cmc.share.ctRptStock result = st.qryStore(SStorType, SModelType);
//		server.cm.ebms.cmc.share.ctRptStock result = st.qryStockStruc("C", "手机", "MOTOROLA");
//		server.cm.ebms.cmc.share.ctRptStock result = st.qryStockStruc("C", "", "爱立信");

		server.cm.ebms.cmc.share.ctRptStock result = st.qryStockStruc(SStorType, SModelType, SBrand);
		if (result.i_result<0) {
%>

		<script language="javascript">
			alert("<%=result.ST_ErrorMsg%>");
			window.location.href = "0101.jsp";
		</script>	
<%			
		}
		
		else 
		{	
				Vector header = result.VHeader;
				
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
		
				else {
					Hashtable ht = InvertFun.ArrayToHash(data);
					disp.setRecords(ht);
					disp.setTableWidth(0);
					disp.FirstSection();
				}	
		}		
%>
<form name="form1" method="post" action="">
  <div align="center">
    <input type="button" name="Button" class="pt11" value="后退" onfocus=clickbutton(this) onclick=href("0101.jsp")>
    <input type="button" name="Submit2" class="pt11" value="打印" onfocus=clickbutton(this) onclick=print()>
  </div>
</form>
</body>
</html>