<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %><%@page import="cm.*"%>
<jsp:useBean id="query_bean" class="cm.ebms.cmc.report.ReportComm" scope="page" />
<%
	cm.Resultobj store_res = new cm.Resultobj();
	store_res = query_bean.getStoreInfo("0");
	int store_count = 0;
	if(store_res.getStatus()==0){
		store_count = store_res.getRows()-1;
	}
	
	cm.Resultobj supply_res = new cm.Resultobj();
	supply_res = query_bean.getSupplyInfo("0");
	int supply_count = 0;
	if(supply_res.getStatus()==0){
		supply_count = supply_res.getRows()-1;
	}
	
%>
<script language="javascript" src="../../quickey.js"></script>

<script language="javascript" src="../../enter.js"></script>

<html>

<head>

<title>Untitled Document</title>

<link rel="stylesheet" href="../../ebms.css" type="text/css">
</head>



<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0">
<br><br> 
<center>
	<form name="form1" method="post">
	<table width=400 id=Table1 border=1 cellpadding=4 cellspacing=0 bordercolorlight=#006830 bordercolordark=#FFFFFF class="pt11">
      <tr>
        <td width="100" align="right" bgcolor="#EDEEFE">店面编号</td>
        <td width="300"> 
          <!--<input type="text" name="store_id" onclick="next(this);" class="pt11" size="19">-->
          <select name="store_id">
          <%for(int i=1;i<=store_count;i++){%>
          		<option value="<%=store_res.getCell("stor_id",i)%>"><%=store_res.getCell("stor_id",i) + "-" + store_res.getCell("stor_name",i) %></option>
          	<%}%>
          </select>
        </td>
  		</tr>
			<tr>
        <td width="100" align="right" bgcolor="#EDEEFE">商品名称</td>
        <td width="300"> 
          <input type="text" name="product_name" onclick="next(this);" class="pt11" size="19">
        </td>
  		</tr>
<!--  		<tr>
        <td width="100" align="right" bgcolor="#EDEEFE">供应商</td>
        <td width="300"> 
          <select name="supply_id">
          	<option value = ""> 全部</option>
          	<%for(int i=1;i<=supply_count;i++){%>
          		<option value="<%=supply_res.getCell("supply_id",i)%>"><%=supply_res.getCell("supply_id",i) + "-" + supply_res.getCell("supply_name",i) %></option>
          	<%}%>
          </select>
        </td>
  		</tr>-->
  		<input type="hidden" name="supply_id" value="">
  		<tr>
        <td width="100" align="right" bgcolor="#EDEEFE">查询日期：从</td>
        <td width="300"> 
          <input type="text" name="from_date" onclick="next(this);" class="pt11" size="19">
          到<input type="text" name="to_date" onclick="next(this);" class="pt11" size="19">
        </td>
  		</tr>
	</table>
		
    <br>
    <input type="button" name="b_submit" value="提交(F2)" onclick="dataCheck(form1);" class="pt11">
		
    <input type="button" name="Button1" value="关闭(Alt+F4)"  onclick="window.close();" class="pt11">

	</form>
</center>	

<script language="javascript" src = "../../CheckAll.js">
</script>
<script language="javascript">
	function dataCheck(obj){
		if(this.form1.store_id.value==""){
			this.form1.store_id.focus();
			alert("请输入店面编号！！！");
			return ;
		}
		if(this.form1.product_name.value==""){
			this.form1.product_name.focus();
			alert("请输入商品名！！！");
			return ;
		}		
		if(this.form1.from_date.value!=""&&!DateCheck(this.form1.from_date.value)){
			this.form1.from_date.focus();
			alert("请输入正确日期格式：如,2001-01-01");
			return ;
		}
		if(this.form1.to_date.value!=""&&!DateCheck(this.form1.to_date.value)){
			this.form1.to_date.focus();
			alert("请输入正确日期格式：如,2001-01-01");
			return ;
		}
		obj.action="050101.jsp";
		obj.submit();
		obj.action="";
	}
	</script>
</body></html>           

