<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page import="java.util.*"%>
<%@ page import="cm.*"%>
<%@ page contentType="text/html; charset=gb2312" %>
<%String report_permiss_function_id="";%>

<jsp:useBean id="report_bean" class="cm.ebms.cmc.report.Report06" scope="page" />
<%
	String start_year = request.getParameter("start_year");
	String start_month = request.getParameter("start_month");
	String start_day = request.getParameter("start_day");
	String end_year = request.getParameter("end_year");
	String end_month = request.getParameter("end_month");
	String end_day = request.getParameter("end_day");
	String supply_id = request.getParameter("supply_id");
	String start_date = start_year + "-" + start_month + "-" +start_day;
	String end_date = end_year + "-" + end_month + "-" +end_day;
		
	String report_type = request.getParameter("report_type");
	if(report_type==null)report_type="02";
	if(report_type.equals("02")){
		report_permiss_function_id="bb00202";
	}else if(report_type.equals("06")){
		report_permiss_function_id="bb00206";
	}
%>
<%@ include file="permiss.jsp"%>
<%	
	Resultobj result = new Resultobj();
	result = report_bean.qrySupplierInfo(supply_id);
	String supply_name  = "";
	String supply_address  = "";
	if(result.getStatus()==0){
		 if(result.getRows()>1){
		 	supply_name  = result.getCell("supply_name",1);
			supply_address  = result.getCell("supply_address",1);
		 }else{
		 	%>
		 		<script language="javascript">
		 			alert("没有该供应商编号！");
		 			//window.location.href="0601.jsp";
		 			history.back();
		 		</script>
		 	<%
		 	return;
		 }
	}
	
	java.text.SimpleDateFormat date_formater = new java.text.SimpleDateFormat("yyyy/MM/dd");
	String report_const_date = date_formater.format(new java.util.Date());
	
	
	Hashtable total_Value = report_bean.constructStoreReport(supply_id,start_date,end_date,report_type);
	
	
	String[] all_column = (String[])total_Value.get("COLUMN_COLLECTION");
	int column_size = all_column.length;
	if(column_size<=0){
		
		%>
		 		<script language="javascript">
		 			alert("暂时没有数据!!!");
		 			//window.location.href="0601.jsp";
		 			history.back();
		 		</script>
		 	<%
		 	return;
	}
//		System.out.println(column_size);	
	double [] unit_all_account = new double[column_size];
	
	int [] column_count_sum = new int[column_size];
	
	int row_size = total_Value.size()-1;
	
	Enumeration row_key = total_Value.keys();
	int column_width = 0;
	if(column_size==0){
		column_width = 0;
	}else {
		column_width= 65/column_size;
	}
	
	
	int all_quantity= 0;
	double all_account = 0.00;
	String report_title = "";
	String price_title = "";
	if(report_type.equals("02")){
		report_title += " 代销<b> " + supply_name + "</b> 产品支出 ";
		price_title = "成本价";
	}if(report_type.equals("06")){
		report_title += " 代销<b> " + supply_name + "</b> 产品收入 ";
		//price_title = "销售价";
		price_title = "成本价";
	}
%>

<html>
<head>
<title>产品支出/收入报表</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../ebms.css" type="text/css">

</head>

<body bgcolor="#FFFFFF" text="#000000">
<center>
<table width=100% border=0>
  <tr>
    <td>
      <div align="center"><font style="text-decoration: underline"><%=report_title%></font></div>
    </td>
  </tr>
</table>
<br>
<table width=100% border=0>
  <!--<tr>
    <td>
      <div align="right">地址：<%=supply_address%></div>
    </td>
  </tr>-->
  <tr> 
    <td> 
      <div align="left">查询日期：<%=start_year%>年<%=start_month%>月<%=start_day%>日-- <%=end_year%>年<%=end_month%>月<%=end_day%>日</div>
    </td>
    <td> 
      <div align="right">制表日期：<%=report_const_date%></div>
    </td>
    
  </tr>
</table>
<!--<hr size=1 width="100%" color="#006830">-->

<table width=100% id=Table1 border=1 cellpadding=4 cellspacing=0 bordercolorlight=#006830 bordercolordark=#FFFFFF class="pt9">
  <tr> 
    <td width="20%" rowspan="2"> 
      <div align="center">商品名称</div>
    </td>
    <td width="10%" colspan="2"> 
      <div align="center">合计</div>
    </td>
    <td width="5%" rowspan="2"> 
      <div align="center"><%=price_title%></div>
    </td>
    <%for(int i =0;i<column_size;i++){
   		 		
    %>
    		
    <td width="<%=column_width%>%" rowspan="2"> 
      <div align="center"><%=all_column[i]%></div>
    </td>
    <%}%>
  </tr>
  <tr> 
    <td width="5%"> 
      <div align="center">数量</div>
    </td>
    <td width="5%"> 
      <div align="center">金额</div>
    </td>
  </tr>
  <%while(row_key.hasMoreElements()){
  		String row_name = (String)row_key.nextElement();
  		if(row_name.equals("COLUMN_COLLECTION")){
  			continue;
  		}

  		Hashtable row_value = (Hashtable)total_Value.get(row_name);

  		Integer temp = (Integer)row_value.get("Quantity");
  		//if(temp ==null)temp = "0";

  		int unit_quantity = temp.intValue();
  		
  		Double temp1 = (Double)row_value.get("Account");
  		//if(temp ==null)temp = "0.00";
  		double unit_account = temp1.doubleValue();
  		all_quantity += unit_quantity;
  		all_account += unit_account;
  		double unit_price = 0.00;
  		String unit_price_temp = (String)row_value.get("UNIT_PRICE");
  		if(unit_price_temp==null)unit_price_temp="0.00";
  		unit_price = Double.parseDouble(unit_price_temp);
  %>
  
  <tr> 
    <td width="20%" align="center"><%=row_name%></td>
    <td width="5%" align="center"><%=unit_quantity%></td>
    <td width="5%" align="center"><%=unit_account%></td>
    <td width="5%" align="center"><%=unit_price%></td>
    <%
    	
    	for(int i =0;i<column_size;i++){
    	
	    	String unit_row_value = (String)row_value.get(all_column[i]);
	    	if(unit_row_value==null||unit_row_value.equals("")){
	    		unit_row_value = "0";
	    	}
		int unit_row_int = Integer.parseInt(unit_row_value);
		if(unit_row_int<0){
    			
			if(report_type.equals("02")){
				unit_all_account[i] += unit_price * unit_row_int;
				column_count_sum[i] += unit_row_int;
			}else{
				//unit_row_value="0";
				unit_all_account[i] += unit_price * unit_row_int;
				column_count_sum[i] += unit_row_int;
			}
			
		}else {
			unit_all_account[i] += unit_price * unit_row_int;
			column_count_sum[i] += unit_row_int;
		}
    		
    		
    		
    	
	    	
	    	
    %>
    
    <td width="<%=column_width%>%" align="center"><%=unit_row_value%></td>
    <%}%>
    
  </tr>
  
  <%
  	}
  %>
  
  <tr> 
    <td width="20%" align="center">合计</td>
    <td width="5%" align="center"><%=all_quantity%></td>
    <td width="5%" align="center">&nbsp;</td>
    <td width="5">&nbsp;</td>
    <%for(int i = 0 ;i<column_count_sum.length;i++){
    %>
    	<td width="<%=column_width%>%" align="center"><%=column_count_sum[i]%></td>
    <%
    }
    %>
    
    
  </tr>
  
  <tr> 
    <td width="20%" align="center">金额</td>
    <td width="5%" align="center">&nbsp;</td>
    <td width="5%" align="center"><%=all_account%></td>
    <td width="5">&nbsp;</td>
    <%for(int i = 0 ;i<unit_all_account.length;i++){
    %>
    	<td width="<%=column_width%>%" align="center"><%=unit_all_account[i]%></td>
    <%
    }
    %>
    
    
  </tr>
</table>
<table width=100% border=0>
  <tr>
    <td align="right">制表人 </td>
    <td><%=login_share_obj_user_name%></td>
  </tr>
</table>
	 <input type="button" name="back_button" value = "返回" style="background-color: #fafafa; border: 1 solid a0a0a0; color:black" onclick= "history.back();">
	 <input type="button" name="print_button" value = "打印" style="background-color: #fafafa; border: 1 solid a0a0a0; color:black" onclick= "print();">
</center>
<p>&nbsp;</p>
</body>
</html>
