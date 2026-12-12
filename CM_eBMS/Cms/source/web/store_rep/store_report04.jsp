<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<%@ page contentType="text/html;charset=gb2312"%>
<%@ include file="store_id.jsp"%>
<%@page import="cm.*"%>
<jsp:useBean id="report_bean" class="cm.ebms.cmc.report.StoreReport" scope="page" />
<%
	
	String product_name = request.getParameter("product_name");
	if(product_name==null)
		product_name="";
	product_name= client.cm.ebms.cmc.share.charType.UnicodeToGB(product_name);	
	Resultobj result = new Resultobj();
	result = report_bean.qryGoodsFour(product_name);
	int count = 0;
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
      <form name="form1" method="post" action="">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr> 
    <td class="pt11blue" align="center"> 
    <td class="pt11blue" align="center">  店面库存查询>> 你的店面编号：<%=login_share_obj_store_id%><br>

      
       <table width="480" border="0" cellspacing="1" cellpadding="1" align="center" bgcolor="#003399" class="pt11">
       <tr bgcolor="#F4E2A6" align="center"> 
            <td>输入您想要查询的商品名：</td>
        <td><input type="text" name="product_name" value="<%=product_name%>">
        <input type="submit" name="submit1" value="查询"> 
        </td>
            
          </tr>
       </table>
        <table width="480" border="0" cellspacing="1" cellpadding="1" align="center" bgcolor="#003399" class="pt11">
          <tr bgcolor="#F4E2A6" align="center"> 
            <td>品类名</td>
            <td>编码</td>
            
          </tr>
          
          <%
          
          	for(int i = 1;i<=count;i++){
          	String model_code = result.getCell("model_code",i);
          	if(model_code.length()>10){
          		model_code = model_code.substring(0,12);
          	}
          	
          %>
          <tr bgcolor="#FFFFFF">
          	<td><%=result.getCell("model_name",i)%></td>
            <td><%=model_code%></td>
            
          
          </tr>
          <%}%>
        </table>
                <br>
      
      <br>
    </td>
  </tr>
</table>
<center><input type="button" name="button1" value = "返回" onclick="history.back();"></center>
</form>
</body>
</html>
