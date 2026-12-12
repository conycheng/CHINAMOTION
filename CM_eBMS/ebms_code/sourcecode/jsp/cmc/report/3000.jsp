<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page import="java.util.*"%>
<%@ page import="cm.*"%>
<%@ page contentType="text/html; charset=gb2312" %>
<%String report_permiss_function_id="";%>
<jsp:useBean id="report_bean" class="cm.ebms.cmc.report.Rpt_Zhangling" scope="page" />
<%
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
      <div align="center"><font style="text-decoration: underline">填写商品帐龄报表查询条件</font></div>
    </td>
  </tr>
</table>
<br>
<form name="form1" action="3001.jsp" method="post">
  <table width=100% id=Table1 border=1 cellpadding=4 cellspacing=0 bordercolorlight=#006830 bordercolordark=#FFFFFF class="pt9">
    <tr> 
      <td width="15%"> 
        <div align="center">库存周期设置</div>
      </td>
      <td width="16%"> 
        <div align="center"><input type="text" name="zq" readonly value="{30,90,180,360}" size=14></div>
      </td>
      <td width="10%"> 
        <div align="center">商品</div>
      </td>
      <td width="16%" align="center"> 
        <div align="center"><input type="text" name="lb" size=14></div>
      </td>
    </tr>
    <tr> 
      <td width="15%" colspan=4 align="center"> 
        <input type="submit" name="submit" value="查询">
      </td>
    </tr>
  </table>
  </form>
  <div align="center">
  		帮助说明：<br>
  			您可以输入具体的商品名称或编码，来查询特定商品的库存周期。如商品一栏为空，则系统会显示所有商品的信息。
  			库存周期设置暂不可用，系统缺省设置为30天，90天，180天，和360天。
  			
  </div>
</center>
</body>
</html>
