<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<%@ page contentType="text/html; charset=gb2312" %>
<%@page import="cm.*"%>
<%
java.text.SimpleDateFormat date_formater = new java.text.SimpleDateFormat("yyyy-MM-dd");
String report_const_date = date_formater.format(new java.util.Date());
%>
<jsp:useBean id="report_bean" class="cm.ebms.cmc.report.ReportComm" scope="page" />
<%
	String sql = "select MODEL_CODE_BIG,MODEL_CODE_BIG_DESC from model_code_desc ";
	Resultobj model_list = report_bean.executeQrySQL(sql);
	int model_list_count = 0;
	if(model_list.getStatus()==0){
		model_list_count = model_list.getRows()-1;	
	}
	
	sql = "  select comp_id,comp_name from company ";
	Resultobj comp_list = report_bean.executeQrySQL(sql);
	int comp_list_count = 0;
	if(comp_list.getStatus()==0){
		comp_list_count = comp_list.getRows()-1;	
	}
	
%>
<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../ebms.css" type="text/css">
</head>
<script language="javascript" src="enter.js"></script>
<body bgcolor="#FFFFFF" text="#000000">
<center>
  商品采购分析统计报表
<form name="form1">
    <table width=484 id=Table1 border=1 cellpadding=4 cellspacing=0 bordercolorlight=#006830 bordercolordark=#FFFFFF class="pt11">
      <tr>
        <td width="138" align="right" bgcolor="#F7E1EF">开始日期:</td>
        <td width="324"> 
          <input type="text" name="bdate" value="<%=report_const_date%>">
          (格式：2001-01-01) </td>
      
  </tr>
  <tr>
        <td bgcolor="#F7E1EF" align="right" width="138" >终止日期:</td>
        <td width="324"> 
          <input type="text" name="edate" value="<%=report_const_date%>">
          (格式：2001-01-01) </td>
  </tr>
  
  <tr>
        <td bgcolor="#F7E1EF" align="right" width="138">商品类别:</td>
        <td width="324"><select name="model_name">
        	
			<option value=""> 全部</option>
			
			<%
				for(int i=1;i<=model_list_count;i++){
			%>
				<option value="<%=model_list.getCell(0,i)%>"><%=model_list.getCell(1,i)%> </option>
			<%
				}
				
			%>
			
			
			
		</select></td>
  </tr>
<tr>
        <td bgcolor="#F7E1EF" align="right" width="138">所属地区:</td>
        <td width="324"><select name="store">
			<option value=""> 所有地区</option>
			<%
				for(int i=1;i<=comp_list_count;i++){
			%>
				<option value="<%=comp_list.getCell(0,i)%>"><%=comp_list.getCell(1,i)%> </option>
			<%
				}
				
			%>
			
			
		</select></td>
</tr>
</table>
    <br><input type="button" name="b_submit" value=" 提交(F2)" onclick="dataCheck(form1);">
    <input type="button" name="Button11" value=" 关闭(Alt+F4)"  onclick="window.close();">
</form>
  <table width=537 id=Table1 border=1 cellpadding=4 cellspacing=0 bordercolorlight=#006830 bordercolordark=#FFFFFF class="pt11" dwcopytype="CopyTableColumn">
    <tr> 
      <td width="504" align="right"> 
        <div align="center"><font color="#FF0000">报表说明：由于该报表涉及数据较多，可能需要较长的时间运行，请耐心等待。</font></div>
      </td>
    </tr>
  </table>
</center>
<script language="javascript" src = "../../CheckAll.js">
</script>
<script language="javascript">
	function dataCheck(obj){

		
		obj.action="4002.jsp";
		obj.submit();
		obj.action="";
	}
</script>
</body>
</html>
