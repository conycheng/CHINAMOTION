<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<%@ page contentType="text/html; charset=gb2312" %>
<%@page import="cm.*"%>
<jsp:useBean id="report_bean" class="cm.ebms.cmc.report.ReportComm" scope="page" />
<%
	cm.Resultobj result = new cm.Resultobj();
	int count = 0;
	result = report_bean.getSupplyInfo("0");
	if(result.getStatus()==0){
		count = result.getRows()-1;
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
<form name="form1">
    <table width=450 id=Table1 border=1 cellpadding=4 cellspacing=0 bordercolorlight=#006830 bordercolordark=#FFFFFF class="pt11">
      <tr>
        <td width="150" align="right" bgcolor="#F7E1EF">开始日期:</td>
        <td width="300"> 
          <input type="text" name="start_year" size=4 maxlength=4>年
      <input type="text" name="start_month" size=2 maxlength=2>月
      <input type="text" name="start_day" size=2 maxlength=2>
          日 </td>
  </tr>
  <tr>
        <td bgcolor="#F7E1EF" align="right">终止日期:</td>
        <td> 
          <input type="text" name="end_year"  size=4  maxlength=4>年
      <input type="text" name="end_month" size=2 maxlength=2>月
      <input type="text" name="end_day"  size=2 maxlength=2>日
    </td>
  </tr>
  <tr>
        <td bgcolor="#F7E1EF" align="right">供应商编号:</td>
        <td> 
          <!--<input type="text" name="supply_id" >-->
          <select name="supply_id">
          	<%for(int i=1;i<=count;i++){ %>
          		<option value="<%=result.getCell("supply_id",i)%>"><%=result.getCell("supply_id",i)+"-" +result.getCell("supply_name",i)%></option>
          	<%}%>
          </select>
    </td>
  </tr>
  
  <tr>
        <td bgcolor="#F7E1EF" align="right">报表类型:</td>
        <td> 
          <input type="radio" name="report_type" value="06" checked >收入
      <input type="radio" name="report_type" value="02">支出
    </td>
  </tr>
  
</table>
    <input type="button" name="b_submit" value=" 提交(F2)" onclick="dataCheck(form1);">
    <input type="button" name="Button11" value=" 关闭(Alt+F4)"  onclick="window.close();">
</form>
</center>
<script language="javascript" src = "../../CheckAll.js">
</script>
<script language="javascript">
	function dataCheck(obj){
		for(i=0;i<obj.elements.length;i++){
			if(obj.elements[i].type=="text" && obj.elements[i].value==""){
				alert(" 请输入相应的值 ");
				obj.elements[i].focus();
				return ;
				
			}
		}
		var start_date = obj.start_year.value + "-" + obj.start_month.value + "-" + obj.start_day.value;
		var end_date = obj.end_year.value + "-" + obj.end_month.value + "-" + obj.end_day.value;
		if(!DateCheck(start_date)){
			alert(" 日期格式不对 ,应为：2001-5-19 ");
			return;
		}
		if(!DateCheck(end_date))
		{
			alert(" 日期格式不对 ,应为：2001-5-19 ");
			return;
		}
		obj.action="0602.jsp";
		obj.submit();
		obj.action="";
	}
</script>
</body>
</html>
