<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page import="java.util.*"%>
<%@ page import="cm.*"%>
<%@ page contentType="text/html; charset=gb2312" %>
<%@ include file="../../../commom.inc"%>
<%String report_permiss_function_id="";%>
<jsp:useBean id="report_bean" class="cm.ebms.cmc.report.Rpt_Zhangling" scope="page" />
<%
	
	String days_str = request.getParameter("zq");
	
	int []days = {30,90,180,360};
	String model_get= request.getParameter("lb");
	Hashtable result = report_bean.createRpt(model_get,days);
	java.util.Enumeration model_code_arr = result.keys();
	Float [] f_ch= new Float[days.length];
	Long [] l_quantity= new Long[days.length];
	
%>
<html>
<head>
<title>商品帐龄报表</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../ebms.css" type="text/css">

</head>

<body bgcolor="#FFFFFF" text="#000000">
<center>
<table width=100% border=0>
  <tr>
    <td>
      <div align="center"><font style="text-decoration: underline">商品帐龄报表</font></div>
    </td>
  </tr>
</table>
<br>
<table width=100% border=0>
  
  <tr> 
    <td> 
      <div align="left">查询日期：</div>
    </td>
    <td> 
      <div align="right">制表日期：</div>
    </td>
    
  </tr>
</table>
  <table width=100% id=Table1 border=1 cellpadding=4 cellspacing=0 bordercolorlight=#006830 bordercolordark=#FFFFFF class="pt9">
    <tr> 
      <td width="15%" rowspan="2"> 
        <div align="center">商品名称</div>
      </td>
      <%for(int i=0;i<days.length;i++){%>
      <td colspan="2"> 
        <div align="center"><%=days[i]%>天</div>
      </td>
      
      <%}%>
    </tr>
    
    <tr> 
		<%for(int i=0;i<days.length;i++){%>    
      <td width="10%"> 
        <div align="center">数量</div>
      </td>
      <td width="11%"> 
        <div align="center">成本金额</div>
      </td>
      <%}%>
      
    </tr>
    <%
    	int i = 0;
    	while(model_code_arr.hasMoreElements()){
    		i++;
    		
    		
    		String[] unit_data = (String[]) result.get(new Integer(i));
    		
    		int col_count = unit_data.length;
    		int k=0;
    		String model_code = unit_data[k];
    %>
    <tr> 
      <td width="15%" height="31"> 
        <div align="center"><a href="3002.jsp?model_code=<%=model_code%>"><%=unit_data[k+1]%></a></div>
      </td>
      <%for(k=0;k<col_count-2;k=k+2){%>
      <td height="31"> 
        <div align="center"><%=unit_data[k+2]%></div>
      </td>
      <td height="31"> 
        <div align="center"><%=unit_data[k+3]%></div>
      </td>
      <%}%>
      
    </tr>
    
    <%}%>
    
    <tr> 
      <td width="15%" height="31"> 
        <div align="center">合计：</div>
      </td>
      <%for(int k=0;k<days.length;k++){%>
      <td height="31"> 
        <div align="center"></div>
      </td>
      <td height="31"> 
        <div align="center"></div>
      </td>
      <%}%>
    </tr>
    
  </table>
</center>
</body>
</html>