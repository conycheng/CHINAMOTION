<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<link rel="stylesheet" href="/ebssb.css" type="text/css">
<form name="form1" method="post" >
<p><span class="pt12green">手工录入号源信息</span> </p>
<table width="300" border="0" cellspacing="1" cellpadding="1" class="bluetable" >
  <tr bgcolor="#FFFFFF" align="center"> 
	<td width="77" valign="baseline" height="25" align="left"> 手机号码</td>
	<td valign="baseline" width="216" align="left" nowrap height="25"><font size="6"><font size="+7"><font size="+1"> 
	  <input type="text" name="txt_number">
	  <font color="#FF0000">*</font></font></font></font> </td>
  </tr>
  <tr bgcolor="#FFFFFF" align="center"> 
	<td width="77" valign="baseline" align="left">城市编号</td>
	<td valign="baseline" width="216" align="left" nowrap><font size="6"><font size="+7"><font size="+1"> 
	  <input type="text" name="txt_city">
	  </font><font size="6"><font size="+7"><font size="+1"> <font color="#FF0000">*</font></font></font></font> 
	  </font></font></td>
  </tr>
  <tr bgcolor="#FFFFFF" align="center"> 
	<td width="77" valign="baseline" align="left">品类码</td>
	<td valign="baseline" width="216" align="left" nowrap><font size="+1"> 
	  <input type="text" name="txt_supplier">
	  </font><font size="6"><font size="+7"><font size="+1"> <font color="#FF0000">*</font></font></font></font> 
	</td>
  </tr>
  <tr bgcolor="#FFFFFF" align="center"> 
	<td width="77" valign="baseline" align="left">状态</td>
	<td valign="baseline" width="216" align="left" nowrap><font size="+1"> 
	  </font><font size="6"><font size="+7"><font size="+1">
	  <select name="select" size="1">
	  </select>
	  </font></font></font><font size="6"><font size="+7"><font size="+1"> 
	  <font color="#FF0000">*</font></font></font></font> <font size="+1"> 
	  </font></td>
  </tr>
  <tr bgcolor="#FFFFFF" align="center"> 
	<td width="77" valign="baseline" align="left">级别</td>
	<td valign="baseline" width="216" align="left" nowrap><font size="+1"> 
	  <input type="text" name="txt_memo">
	  </font></td>
  </tr>
  <tr bgcolor="#FFFFFF" align="center"> 
	<td width="77" valign="baseline" align="left" height="34">选号费</td>
	<td valign="baseline" width="216" align="left" nowrap height="34"><font size="6"><font size="+7"><font size="+1"> 
	  <input type="text" name="txt_shared_segment">
	  </font></font></font></td>
  </tr>
  <tr bgcolor="#FFFFFF" align="center"> 
	<td width="77" valign="baseline" align="left">供应商</td>
	<td valign="baseline" width="216" align="left" nowrap><font size="6"><font size="+7"><font size="+1"> 
	  <input type="text" name="txt_end_id">
	  </font><font size="6"><font size="+7"><font size="+1"> </font></font></font></font></font></td>
  </tr>
  <tr bgcolor="#FFFFFF" align="center"> 
	<td width="77" valign="baseline" align="left" height="85">备注</td>
	<td valign="baseline" width="216" align="left" nowrap height="85"><font size="6"><font size="+7"><font size="+1"> 
	  <textarea name="txt_memo"></textarea>
	  </font></font></font></td>
  </tr>
  <tr bgcolor="#FFFFFF" align="center"> 
	<td colspan="2" valign="baseline"> 
	  <p><font size="7"><font size="-5"><font size="7"><font size="-5"><font size="+3">
		<input type="button" name="b_previous" value="上一步(F6)" onClick="window.location.href='HM.create_number_00.screen'">
		</font></font></font><font size="+3"> 
		<input type="button" name="b_next" value="下一步(F4)" onClick="window.location.href='HM.create_number_04.screen'">
		<input type="reset" name="b_reset" value="重填(Alt+R)">
		</font></font></font></p>
	  </td>
  </tr>
</table>
<p class="pt12green"><br>
</p>
</form>