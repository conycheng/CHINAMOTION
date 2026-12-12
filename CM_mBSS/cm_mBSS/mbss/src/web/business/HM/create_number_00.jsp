<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<link rel="stylesheet" href="/ebssb.css" type="text/css">
<script language="javascript">
function href_choose_type()
{
	
	
	if(form1.rdb_type[0].checked){
		document.form1.action="HM.create_number_05.screen"
		document.form1.submit();
	}
	else if(form1.rdb_type[1].checked)
	{
		document.form1.action="HM.create_number_03.screen";
		document.form1.submit();
	}
	else if(form1.rdb_type[2].checked)
	{
		document.form1.action="HM.create_number_01.screen";
		document.form1.submit();
	}
}
</script>

<form name="form1" method="post">
<p><span class="pt12green">请选择生成方式</span>
</p><table width="300" border="0" cellspacing="1" cellpadding="1" class="bluetable" >
  <tr bgcolor="#FFFFFF" align="center">
	<td width="46" valign="baseline">
	  <p align="left">&nbsp; </p>
	  <p><font size="7"> <font size="-5"> <font size="+3"> </font> </font>
		</font> </p>
	</td>
	<td width="247" valign="baseline">
	  <p align="left">
		<input type="radio" name="rdb_type" value="rdb_import_file" checked>
		导入文件</p>
	  <p align="left">
		<input type="radio" name="rdb_type" value="rdb_manual_input">
		手工录入 </p>
	  <p align="left">
		<input type="radio" name="rdb_type" value="rdb_system_create">
		系统生成</p>
	  </td>
  </tr>
  <tr bgcolor="#FFFFFF" align="center">
	<td colspan="2" valign="baseline"><font size="7"><font size="-5"><font size="+3">
	  <input type="submit" name="b_next" value="下一步(F4)" onClick="href_choose_type()">
	  <input type="reset" name="b_reset" value="重填(Alt+R)">
	  </font></font></font></td>
  </tr>
</table>
<p class="pt12green"><br>
</p>
</form>