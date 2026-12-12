<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html;charset=gb2312"%>
<%@ include file="store_id.jsp"%>
<%@page import="cm.*"%>
<jsp:useBean id="report_bean" class="cm.ebms.cmc.report.StoreReport" scope="page" />
<%
	String mode_code = request.getParameter("mode_code");
	Resultobj result = new Resultobj();
	result = report_bean.qryFirstDetail(mode_code,login_share_obj_store_id);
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
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr> 
    <td class="pt11blue" align="center">  店面库存查询>> 你的店面编号：<%=login_share_obj_store_id%><br>
      <form name="form1" method="post" action="">
        <table width="480" border="0" cellspacing="1" cellpadding="1" align="center" bgcolor="#003399" class="pt11">
          <tr bgcolor="#F4E2A6" align="center"> 
            <td width="240">商品名称</td>
            <td width="240">机身码</td>
          </tr>
          
          <%
          	for(int i = 1;i<=count;i++){
          	
          %>
          <tr bgcolor="#FFFFFF">
          	<td>
          	 <%=result.getCell("model_name",i)%>
          	 
          	 </td>
            <td><%=result.getCell("goods_sn",i)%></td>
          </tr>
          <%}%>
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
