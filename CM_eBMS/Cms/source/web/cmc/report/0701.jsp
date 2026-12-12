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
      <tr>
        <td width="100" align="right" bgcolor="#EDEEFE">请输入手机机身码</td>
        <td width="300"> 
          <input type="text" name="goods_sn" onclick="next(this);" class="pt11" size="19">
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
		if(this.form1.goods_sn.value==""){
			this.form1.goods_sn.focus();
			alert("请输机身码！！！");
			return ;
		}
		
		obj.action="070101.jsp";
		obj.submit();
		obj.action="";
	}
	</script>
</body></html>           

