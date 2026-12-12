<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<link rel="stylesheet" href="/ebssb.css" type="text/css">
<form name="form1" method="post" >
<p><span class="pt12green">请选择要分配的号源</span></p>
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
	<td width="34" valign="baseline" align="left" height="33"> 
	  <input type="radio" name="radiobutton" value="radiobutton">
	</td>
	<td width="115" valign="baseline" align="left" height="33">匹配号段</td>
	<td valign="baseline" width="155" align="left" nowrap height="33"><font size="+1"> 
	  <input type="text" name="txt_like_number">
	  </font></td>
  </tr>
  <tr bgcolor="#FFFFFF" align="left"> 
	<td valign="baseline" height="42">&nbsp; </td>
	<td valign="baseline" height="42">营业点</td>
	<td valign="baseline" height="42"> 
	  <select name="slt_location" size="1">
	  </select>
	</td>
  </tr>
  <tr bgcolor="#FFFFFF" align="left"> 
	<td colspan="3" valign="baseline" height="160">
	  <p><font size="-1" color="#996600">[说明］</font> </p>
	  <p><font size="-1" color="#996600">　　匹配号段用于搜索具有一定特征的号码，可以使用统配符'*'和'?'。'*'表示任意个数的任意号码；'?'表示一位任意号码。</font></p>
	  <p><font size="-1" color="#996600">　　例如：输入“138098*”会搜索以138098开头的所有号码；输入“*88988*”会搜索包含88988的所有号码；输入“13809869??8”会搜索倒数2,3位未定，其它号码已知的所有号码。</font></p>
	</td>
  </tr>
  <tr bgcolor="#FFFFFF" align="center"> 
	<td colspan="3" valign="baseline" height="40"><font size="7"><font size="-5"><font size="+3"> 
	  <input type="button" name="b_next" value="下一步(F4)" onClick="window.location.href='HM.assign_number_01.screen'">
	  <input type="reset" name="b_reset" value="重填(Alt+R)">
	  </font></font></font></td>
  </tr>
</table>
<p class="pt12green"><br>
</p>
</form>



