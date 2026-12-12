<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="../../../commom.inc"%>
<%@ page import="java.util.*"%>
<%@ page import="cm.*"%>
<%@ page contentType="text/html; charset=gb2312" %>
<%String report_permiss_function_id="";%>
<jsp:useBean id="report_bean" class="cm.ebms.cmc.report.Rpt_Zhangling" scope="page" />
<%
	
	String model_code = request.getParameter("model_code");
	Resultobj result = new Resultobj();
	result = report_bean.qryByModelCode(model_code);
	int count = 0;
	if(result.getStatus()==0){
		count = result.getRows()-1;
	}
	
	
	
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
      <td width="15%"> 
        <div align="center">商品名称</div>
      </td>
      <td width="16%"> 
        <div align="center">库存周期（天）</div>
      </td>
      <td width="10%"> 
        <div align="center">入库时间</div>
      </td>
      <td width="16%"> 
        <div align="center">入库成本价</div>
      </td>
      <td width="15%"> 
        <div align="center">数量</div>
      </td>
      <td width="12%"> 
        <div align="center">供应商</div>
      </td>
      <td width="16%"> 
        <div align="center">采购类型</div>
      </td>
   
    </tr>
    <%for(int i=1;i<=count;i++){
    %>
    <tr> 
      <td width="15%"> 
        <div align="center"><%=result.getCell(0,i)%></div>
      </td>
      <td width="16%"><div align="center">
      <%=result.getCell(6,i)%>&nbsp;
      </div></td>
      <td width="16%"><div align="center"><%=result.getCell(1,i)%>&nbsp;</div></td>
      <td width="16%"><div align="center"><%=result.getCell(2,i)%>&nbsp;</div></td>
      <td width="16%"><div align="center"><%=result.getCell(3,i)%>&nbsp;</div></td>
      <td width="16%"><div align="center"><%=result.getCell(4,i)%>&nbsp;</div></td>
      <td width="16%"><div align="center"><%=getStock_Type(result.getCell(5,i))%>&nbsp;</div></td>
      
    </tr>
    <%}%>
    
  </table>
</center>
</body>
</html>
<%!
	public String getStock_Type(String status){
		if(status==null) status = "";
		status = status.trim();
		if(status.equals("")){
			return "";
		}
		if(Integer.parseInt(status)==0){
			return "代销";
		}else if(Integer.parseInt(status)==1){
			return "购销";
		}else {
			return "";
		}
	}
%>