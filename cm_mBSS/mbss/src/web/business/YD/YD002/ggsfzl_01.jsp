<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="/inc/myinc.inc"%>
<form name="form1" method="post" >
	<span class="pt12green">更改身份资料</span><br>
  <table width="50%" border="0" cellspacing="1" cellpadding="3" class="bluetable" bgcolor="#FFFFFF">
    <tr bgcolor="#FFFFFF">
      <td width="15%" align="right" nowrap>姓   名</td>
      <td width="35%" nowrap> 
        <input type="text" name="user_name" size="20" maxlength="14" value="<%= browseSession.getAttribute("user_name") %>" mbss_title='姓 名' mbss_check='notnul'>
      </td>
      <td  width="15%" align="right" nowrap>服务号码</td>
      <td  width="35%" nowrap>
        <input type="text" name="mobile_no" size="20" readonly maxlength="11" value="<%= browseSession.getAttribute("mobile_no") %>" mbss_title='服务号码' mbss_check='notnullint'>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF">
      <td width="15%" height="32" align="right" nowrap>证件类型</td>
      <td width="35%" height="32" nowrap> 
        <select name="select">
        </select>
      </td>
      <td width="15%" height="32" align="right" nowrap>证件号码</td>
      <td width="35%" height="32" nowrap>
        <input type="text" name="cert_no" size="20" maxlength="11" value="<%= browseSession.getAttribute("cert_no") %>" mbss_title='证件号码' mbss_check='notnullint'>
      </td>
    </tr>
    <tr align="center" bgcolor="#FFFFFF">
      <td colspan="4" height="52" nowrap>
        <input type="button" name="b_submit" value="确定(F2)" class="button" onClick=CheckAllValid("YD002.ggsfzl.do")>
        <input type="reset" name="Reset2" value="重填(Alt+R)" class="button">
        <input type="button" name="Submit2" value="返回(F6)" class="button" onClick="Javascript:history.back()">
      </td>
    </tr>
  </table>
  <br>
</form>
