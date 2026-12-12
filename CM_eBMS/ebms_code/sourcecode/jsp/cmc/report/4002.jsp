<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page import="java.util.*"%>
<%@ page import="cm.*"%>
<%@ page contentType="text/html; charset=gb2312" %>
<%String report_permiss_function_id="";%>
<jsp:useBean id="report_bean" class="cm.ebms.cmc.report.Report4002" scope="page" />

<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
</head>

<body bgcolor="#FFFFFF" text="#000000">
<div id=dd> 
  <table border="0" cellspacing="0" cellpadding="10" align="center">
    <tr>
      <td><span class="st14"><font color="#7E2A00">正按您的条件进行查询,稍等一下</font></span><img src="images/wait.gif" align="absmiddle" hspace="5"></td>
    </tr>
  </table>
</div>




<%
	String bdate = (String)request.getParameter("bdate");
	String edate = (String)request.getParameter("edate");
	String product = (String)request.getParameter("model_name");
	String store = (String)request.getParameter("store");
	
	product = client.cm.ebms.cmc.share.charType.UnicodeToGB(product);
	store = client.cm.ebms.cmc.share.charType.UnicodeToGB(store);
	
	Hashtable total_Value = report_bean.constructStoreReport(bdate,edate,product,store);
	System.out.println("product :"+ product);
	String[] table_title = (String[])total_Value.get("COLUMN_COLLECTION");
	int column_count = table_title.length;
	if(column_count==0){
		
			
		%>
		
			<script language="javascript">
				alert("没有数据！");
				window.history.back();
			</script>
		<%
		return;
	}
	
	float column_width = 80/column_count;
	float unit_column_width = 80/(column_count*4);
	int row_count = total_Value.size();
	Enumeration row_iter = total_Value.keys();
%>
<script>
   dd.style.display='none';
</script>
<div align="center">商品采购分析统计报表<br>

<hr size=1></div>
<div align="center">商品销售时间段为：从：<%=bdate%> 到： <%=edate%></div>

<br>

<table width="100%" id=Table1 border=1 cellpadding=4 cellspacing=0 bordercolorlight=#006830 bordercolordark=#FFFFFF>
  <!--处理表头-->
  <tr> 
  	<td width="10%">&nbsp;</td>
  	<td colspan="4"width="10%"> 
      <div align="center">合计</div>
    </td>
    
    <%
    	for(int i=0;i<column_count;i++){
    		String store_name = table_title[i];
    	%>
    <td colspan="4" align="center" width="<%=column_width%>%"> 
      <%=store_name%>
    </td>
    <%
    	}
    %>
    
  </tr>
  
  
  <tr> 
    <td width="10%">商品名称</td>
    <td width="2%">销售量</td>
    <td width="2%">库存数</td>
    <td width="3%">实物库存</td>
    <td width="3%">在途库存</td>
	<%
    	for(int i=0;i<column_count;i++){
    	//System.out.println("kkkkkkkkk");
    %>    
    <td width="1%">销售量</td>
    <td width="1%">库存数</td>
    <td width="1%">实物库存</td>
    <td width="1%">在途库存 </td>
    <%
    	}
    %>
    
  </tr>
  <!-- end of table head  -->
  
  <!-- begin of table business data -->
  <% 
  	
  	while(row_iter.hasMoreElements()){
  		String model_name = (String) row_iter.nextElement();
  		
  		if(model_name==null||model_name.equals("")||model_name.equals("COLUMN_COLLECTION")){
  			continue;
  		}
  		Hashtable aRow_data = (Hashtable)total_Value.get(model_name);
  		String[] unit_amount = (String[]) aRow_data.get("UNIT_SUM");
  		
  		
  		
  %>
	  <tr> 
	    <td width="10%"><%=model_name%></td>
	    <td width="2%"><%=unit_amount[0]%></td>
	    <td width="2%"><%=unit_amount[1]%></td>
	    <td width="2%"><%=unit_amount[2]%></td>
	    <td width="2%"><%=unit_amount[3]%></td>
	    
	    <!-- 各店面数据-->
	    <%
	    	for(int i=0;i<column_count;i++){
	    		//System.out.println("table_title[i] " + table_title[i]);
	    		String[] unit_data = (String[])aRow_data.get(table_title[i]);
	    		String sale_num = "";
	    		String all_store_sum = "";
	    		String store_sum = "";
	    		String onroad_sum = "";
	    		if(unit_data!=null){
	    			sale_num = unit_data[0];
	    			all_store_sum = unit_data[1];
	    			store_sum = unit_data[2];
	    			onroad_sum = unit_data[3];
	    		}
	    		if(sale_num.equals(""))sale_num= "0";
	    		if(all_store_sum.equals(""))all_store_sum= "0";
	    		if(store_sum.equals(""))store_sum= "0";
	    		if(onroad_sum.equals(""))onroad_sum= "0";
	    		
	    		
	    %>
	    <td width="1%"><%=sale_num%></td>
	    <td width="1%"><%=all_store_sum%></td>
	    <td width="1%"><%=store_sum%></td>
	    <td width="1%"><%=onroad_sum%></td>
	    <%
	    	}
	    %>
	    
	  </tr>
  <%}
  System.out.println("end .... ");%>
  	
</table>
<div align="center"><input type="button" name="btnBack" onclick="window.history.back();" value="返回"></div>
</body>
</html>
