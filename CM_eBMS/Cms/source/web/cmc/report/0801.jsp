<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %><jsp:useBean id="query_bean" class="cm.ebms.cmc.report.ReportComm" scope="page" />
<%String report_permiss_function_id="bb00801";%>
<%@ include file="permiss.jsp"%>

<%

	cm.Resultobj store_res = new cm.Resultobj();

	store_res = query_bean.getStoreInfo("0");
	int store_count = 0;

	if(store_res.getStatus()==0){

		store_count = store_res.getRows()-1;

	}
	boolean isAdmin = false;
	if(login_share_obj_store_id == null || login_share_obj_store_id.equals("")||login_share_obj_store_id.equals("0")){
		isAdmin = true;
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
        <td width="100" align="right" bgcolor="#EDEEFE">查询日期:从</td>
        <td width="300"> 
          <input type="text" name="report_day" onclick="next(this);" class="pt11" size="10" maxlength=10>
          到<input type="text" name="to_date" onclick="next(this);" class="pt11" size="10" maxlength=10>
          (格式:2001-01-02) </td>
          
  </tr>
  <tr>
        <td width="100" align="right" bgcolor="#EDEEFE">营业点</td>
        <td width="300"> 
       <select name="store_id">
				<option value ="">请选择营业点 </option>
				<option value ="0">所有营业点 </option>
				
				
				<%for(int i=1;i<=store_count;i++){
					if(store_res.getCell("stor_id",i).equals("0"))
						continue;
					
				%>
				
					<option value="<%=store_res.getCell("stor_id",i)%>"><%=store_res.getCell("stor_id",i) + "-" + store_res.getCell("stor_name",i) %></option>

          	<%}%> 	
       </select>
        </td>
          
  </tr>
 <!-- <tr>
    <td width="30%"></td>
    <td width="70%">
      <input type="text" name="end_year"  size=6 style="background-color: #fafafa; border: 1 solid a0a0a0; color:black">年
      <input type="text" name="end_month" size=4 style="background-color: #fafafa; border: 1 solid a0a0a0; color:black">月
      <input type="text" name="end_day"  size=4 style="border: 1 solid a0a0a0; color:black">日
    </td>
  </tr>-->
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
		this.form1.b_submit.disabled = true;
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
		
		obj.action="080101.jsp";
		obj.submit();
		obj.action="";
	}
	function init_page(){
		<%if(isAdmin){%>
			this.form1.store_id.style.readOnly = false;
		<%}else {%>
			this.form1.store_id.value = "<%=login_share_obj_store_id%>"
			this.form1.store_id.style.readOnly = true;
		<%}%>
	}
	init_page();
</script>
</body></html>           

