<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="store_id.jsp"%>
<%@page import="cm.*"%>
<jsp:useBean id="report_bean" class="cm.ebms.cmc.report.StoreReport" scope="page" />
<%
	int [] count = report_bean.qryAllStoreCount(login_share_obj_store_id);
	
	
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
    <td class="pt11blue" align="center"> 店面库存查询>> 你的店面编号：<%=login_share_obj_store_id%><br>
      <form name="form1" method="post" action="">
        <table width="480" border="0" cellspacing="1" cellpadding="1" align="center" bgcolor="#003399" class="pt11">
          <tr bgcolor="#F4E2A6" align="center"> 
            <td width="240">商品类别</td>
            <td width="240">数量</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td><a href='store_report01.jsp'>一类商品(如手机)</a></td>
            <td><%=count[0]%></td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td><a href='store_report02.jsp'>二类商品(如电池)</a></td>
            <td><%=count[1]%></td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td><a href='store_report03.jsp'>三类商品(如配件)</a></td>
            <td><%=count[2]%></td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td><a href='store_report04.jsp'>四类商品编码</a></td>
            <td></td>
          </tr>
        </table>
        <br>
      </form>
      <br>
    </td>
  </tr>
</table>
<center> <input type="button" name="button1" value = "返回" onclick="javascript:window.close()"></center>
</body>
</html>
