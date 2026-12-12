<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page import="java.util.*"%>
<%@ page import="cm.*"%>
<%@ page contentType="text/html; charset=gb2312" %>
<%String report_permiss_function_id="";%>

<jsp:useBean id="report_bean" class="cm.ebms.cmc.report.Report09" scope="page" />
<%
	String from_date = request.getParameter("report_day");
	String to_date = request.getParameter("to_date");
	/*String store_id = request.getParameter("store_id");
	if(store_id == null)store_id = "";
	
	String product_name = request.getParameter("product_name");
	if(product_name== null)product_name = "";
	String supply_id = request.getParameter("supply_id");
	if(supply_id== null)supply_id = "";
	*/

	Resultobj result = new Resultobj();
	int count = 0;
	//result = report_bean.createReport(from_date,to_date,store_id,product_name,supply_id);
	if(result.getStatus()==0){
		count = result.getRows()-1;
	}
	
%>

<html>
<head>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../ebms.css" type="text/css">

</head>

<body bgcolor="#FFFFFF" text="#000000">
<center>
<table width=100% id=Table1 border=1 cellpadding=4 cellspacing=0 bordercolorlight=#006830 bordercolordark=#FFFFFF class="pt9">
  <tr> 
    <td rowspan="2" width="9%"> 
      <div align="center">品名</div>
    </td>
    <td rowspan="2" width="8%"> 
      <div align="center">&nbsp;</div>
    </td>
    <td colspan="2"> 
      <div align="center">期初库存</div>
    </td>
    <td colspan="2"> 
      <div align="center">本期入库</div>
    </td>
    <td colspan="2"> 
      <div align="center">本期出库</div>
    </td>
    <td colspan="2"> 
      <div align="center">本期销售</div>
    </td>
    <td colspan="2"> 
      <div align="center">期末库存</div>
    </td>
    <td colspan="2"> 
      <div align="center">期末在途</div>
    </td>
  </tr>
  <tr> 
    <td width="7%"> 
      <div align="center">数量</div>
    </td>
    <td width="8%"> 
      <div align="center">金额</div>
    </td>
    <td width="8%"> 
      <div align="center">数量</div>
    </td>
    <td width="8%"> 
      <div align="center">金额</div>
    </td>
    <td width="9%"> 
      <div align="center">数量</div>
    </td>
    <td width="8%"> 
      <div align="center">金额</div>
    </td>
    <td width="8%"> 
      <div align="center">数量</div>
    </td>
    <td width="9%"> 
      <div align="center">金额</div>
    </td>
    <td width="7%"> 
      <div align="center">数量</div>
    </td>
    <td width="6%"> 
      <div align="center">金额</div>
    </td>
    <td width="7%"> 
      <div align="center">数量</div>
    </td>
    <td width="6%"> 
      <div align="center">金额</div>
    </td>
  </tr>
  <%
  		for(int i = 1 ;i<=count ;i++){
  %>
  			<tr> 
			    <td width="9%"><%=result.getCell(0,i)%>&nbsp;</td>
			    <td width="8%"><%=result.getCell(1,i)%>&nbsp;</td>
			    <td><%=result.getCell(2,i)%>&nbsp;</td>
			    <td><%=result.getCell(3,i)%>&nbsp;</td>
			    <td width="8%"><%=result.getCell(4,i)%>&nbsp;</td>
			    <td width="8%"><%=result.getCell(5,i)%>&nbsp;</td>
			    <td width="9%"><%=result.getCell(6,i)%>&nbsp;</td>
			    <td width="8%"><%=result.getCell(7,i)%>&nbsp;</td>
			    <td width="13%"><%=result.getCell(8,i)%>&nbsp;</td>
			    <td width="9%"><%=result.getCell(9,i)%>&nbsp;</td>
			    <td width="7%"><%=result.getCell(10,i)%>&nbsp;</td>
			    <td width="6%"><%=result.getCell(11,i)%>&nbsp;</td>
			  </tr>
  			
  <%
  		}
  %>
  
  
</table>

<table width=100% border=0>
  <tr>
    <td align="right">制表人 </td>
    <td></td>
  </tr>
</table>
	 <input type="button" name="back_button" value = "返回" style="background-color: #fafafa; border: 1 solid a0a0a0; color:black" onclick= "history.back();">
	 <input type="button" name="print_button" value = "打印" style="background-color: #fafafa; border: 1 solid a0a0a0; color:black" onclick= "print();">
</center>

</body>
</html>
