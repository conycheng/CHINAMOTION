<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<%@ page contentType="text/html; charset=gb2312" %>
<jsp:useBean id="com_bean" class="cm.ebms.cmc.report.ReportComm" scope="page" />
<%
	/*cm.Resultobj store_result = com_bean.getStoreInfo("");
	cm.Resultobj supply_result = com_bean.getSupplyInfo("");
	int store_count = 0;
	if(store_result.getStatus()==0){
	   store_count = store_result.getRows()-1;
	}
	
	int supply_count = 0;
	if(supply_result.getStatus()==0){
	   supply_count = supply_result.getRows()-1;
	}*/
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
<table width=67% id=Table1 border=1 cellpadding=4 cellspacing=0 bordercolorlight=#006830 bordercolordark=#FFFFFF class="pt9">
  <tr> 
    <td width="27%"> 
      <div align="right">查询时间</div>
    </td>
    <td width="73%"> 
      <div align="center">从 
        <input type="text" name="report_day">
        到 
        <input type="text" name="to_date">
      </div>
    </td>
  </tr>
</table>
<table width=67% id=Table1 border=0 cellpadding=4 cellspacing=0 bordercolorlight=#006830 bordercolordark=#FFFFFF class="pt9">
  <tr> 
    <td height="38"> 
      <div align="center"> 
        <input type="button" name="Submit" value="提交" onclick="dataCheck(form1);" >
        <input type="reset" name="Submit2" value="重设">
      </div>
    </td>
  </tr>
</table>
<p>&nbsp;</p>
<p>&nbsp;</p>
</form>
</center>
<script language="javascript" src = "../../CheckAll.js">
</script>
<script language="javascript">
	function dataCheck(obj){
		if(this.form1.report_day.value==""){
			this.form1.report_day.focus();
			alert("请输入日期！！！");
			return ;
		}
		if(this.form1.to_date.value==""){
			this.form1.to_date.focus();
			alert("请输入日期！！！");
			return ;
		}
		if(!DateCheck(this.form1.report_day.value)){
		this.form1.report_day.focus();
			alert(" 日期格式不对 ,应为：2001-01-01 ");
			return;
		}
		if(!DateCheck(this.form1.to_date.value)){
		this.form1.to_date.focus();
			alert(" 日期格式不对 ,应为：2001-01-01 ");
			return;
		}
		
		obj.action="090101.jsp";
		obj.submit();
		obj.action="";
	}
</script>
</body>
</html>
