<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html;charset=gb2312"%>
<%@page import="cm.*"%>
<jsp:useBean id="report_bean" class="cm.ebms.cmc.report.StoreReport" scope="page" />
<%
	String model_code = request.getParameter("model_code");
	if(model_code==null)model_code="";
	//String model_code="OTHPRE111000000";
	Resultobj result = new Resultobj();
	int count = 0;
	result = report_bean.qryProduct(model_code);
	if(result.getStatus()==0){
		count = result.getRows()-1;
	}
	
%>


<html>
<head>
<title>无标题文档</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../ebms.css" type="text/css">
</head>

<body bgcolor="#FFFFFF" text="#000000">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr> 
    <td class="pt11blue" align="center"> 产品查询结果<br>
      <form name="form1" method="post" action="">
        <table width="480" border="0" cellspacing="1" cellpadding="1" align="center" bgcolor="#003399" class="pt11">
          <tr bgcolor="#F4E2A6" align="center"> 
            <td>商品名</td>
            
            <td>店面名称</td>
          </tr>
          
          <%
          int allCount = 0;
          	for(int i = 1;i<=count;i++){
          	   allCount ++;
          %>
          <tr bgcolor="#FFFFFF">
          	<td><%=result.getCell("model_name",i)%></td>
            
            
            <td><%=result.getCell("stor_name",i)%></td>
          </tr>
          <%}%>
        </table>
        <table width="480" border="0" cellspacing="1" cellpadding="1" align="center"  class="pt11">
        	<tr>
        			<td align="right">合计: <%=allCount%></td>
        	</tr>
        </table>
        <br>
      </form>
      <br>
    </td>
  </tr>
</table>
<center> <input type="button" name="button1" value = "返回" onclick="history.back();"></center>
</body>
</html>
