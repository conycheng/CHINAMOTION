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
	String report_permiss_function_id="bb00102";

%>
<%@ include file="permiss.jsp"%>

<html>
<head>
<title></title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css">
</head>
<script language="javascript" src="../../enter.js"></script>

<body>
<%
		String SStoreID = (String)request.getParameter("stock");
		if (SStoreID==null) SStoreID = "";
%>

<%
		business.Test st = new business.Test();		
		server.cm.ebms.cmc.share.ctRptStock result = st.testwh();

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
				Vector VModelName = result.VOthers;
				
				RptDisplay disp = new RptDisplay(request, response);

				for (int i=0; i<header.size(); i++) {
					String s=(String)header.elementAt(i);
					disp.AddColHeader(s);
				}
		
				Hashtable ht = result.HData;
				if (ht==null || ht.size()<=0) {
%>
		<script language="javascript">
			alert("没有查询结果。");
			window.location.href = "0101.jsp";
		</script>	
<%			
					return;
				}
		
				else {
					disp.setRecords(ht);
					disp.setTableWidth(0);
					disp.setRowPerPage(200);	// 最多显示2000行
					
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