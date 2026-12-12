<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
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
      <!--<tr>
        <td width="100" align="right" bgcolor="#EDEEFE">查询日期:从</td>
        <td width="300"> 
          <input type="text" name="report_day" onclick="next(this);" class="pt11" size="10" maxlength=10>
          到<input type="text" name="to_date" onclick="next(this);" class="pt11" size="10" maxlength=10>
          (格式:2001-01-02) </td>
  		</tr>-->
  		<input type="hidden" name="report_day">
  		<input type="hidden" name="to_date">
  		<tr>
        <td width="100" align="right" bgcolor="#EDEEFE">调拨地点:从</td>
        <td width="300"> 
          <input type="text" name="stor_id" onclick="next(this);" class="pt11" size="10" maxlength=10>
          到<input type="text" name="stor_in_id" onclick="next(this);" class="pt11" size="10" maxlength=10>
          </td>
  		</tr>
  		<tr>
        <td width="100" align="right" bgcolor="#EDEEFE">调拨商品名称:从</td>
        <td width="300"> 
          <input type="text" name="product_name" onclick="next(this);" class="pt11" size="10" maxlength=30>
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
		/*if(this.form1.report_day.value==""){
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
		*/
		obj.action="100101.jsp";
		obj.submit();
		obj.action="";
	}
</script>
</body></html>           

