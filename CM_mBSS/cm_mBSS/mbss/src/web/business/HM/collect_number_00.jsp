<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<link rel="stylesheet" href="/ebssb.css" type="text/css">
<form name="form1" method="post" >
<p><span class="pt12green">请选择要回收的号源</span></p>
<table width="300" border="0" cellspacing="1" cellpadding="1" class="bluetable" >
  <tr bgcolor="#FFFFFF" align="center"> 
	<td rowspan="2" valign="baseline" height="25" align="left" width="34"> 
	  <input type="radio" name="radiobutton" value="radiobutton" checked>
	</td>
	<td width="115" valign="baseline" height="25" align="left">起始号码</td>
	<td valign="baseline" width="155" align="left" nowrap height="25"><font size="6"><font size="+7"><font size="+1"> 
	  <input type="text" name="txt_start_number">
	  </font></font></font> </td>
  </tr>
  <tr bgcolor="#FFFFFF" align="center"> 
	<td width="115" valign="baseline" align="left">结束号码</td>
	<td valign="baseline" width="155" align="left" nowrap><font size="6"><font size="+7"><font size="+1"> 
	  <input type="text" name="txt_end_number">
	  </font></font></font></td>
  </tr>
  <tr bgcolor="#FFFFFF" align="center"> 
	<td width="34" valign="baseline" align="left" height="45"> 
	  <input type="radio" name="radiobutton" value="radiobutton">
	</td>
	<td width="115" valign="baseline" align="left" height="45">单个号码</td>
	<td valign="baseline" width="155" align="left" nowrap height="45"><font size="+1"> 
	  <input type="text" name="txt_single_number">
	  </font></td>
  </tr>
  <tr bgcolor="#FFFFFF" align="center"> 
	<td colspan="3" valign="baseline" height="40"><font size="7"><font size="-5"><font size="+3"> 
	  <input type="button" name="b_next" value="下一步(F4)" onClick="window.location.href='HM.collect_number_01.screen'">
	  <input type="reset" name="b_reset" value="重填(Alt+R)">
	  </font></font></font></td>
  </tr>
</table>
<p class="pt12green"><br>
</p>
</form>


