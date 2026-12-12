<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="/inc/myinc.inc"%>
<form name="form1" method="post" >
  <p><span class="pt12green"> 托收资料更改</span></p>
  <table width="50%" border="0" cellspacing="1" cellpadding="3" class="bluetable" bgcolor="#FFFFFF">
    <tr bgcolor="#FFFFFF">
      <td height="26" width="15%" align="right" nowrap> 托收户名 </td>
      <td height="26" width="26%" nowrap>
        <input type="text" name="user_name" size="20" maxlength="14" value="<%= browseSession.getAttribute("user_name") %>" mbss_title='姓名' mbss_check='notnul'>
      </td>
      <td height="26" width="16%" align="right" nowrap>托收银行 </td>
      <td height="26" width="43%" nowrap>
        <select name="select">
        </select>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF">
      <td width="15%" height="26" align="right" nowrap >银行帐号 </td>
      <td colspan="3" height="26" nowrap>
        <input type="text" name="bank_no" size="20" maxlength="20" value="<%= browseSession.getAttribute("bank_no") %>" mbss_title='银行帐号' mbss_check='notnullint'>
      </td>
    </tr>
    <tr>
      <td align="center" bgcolor="#FFFFFF" colspan="4"> 
        <p> 
          <input type="button" name="b_submit" value="确定(F2)" class="button" onClick=CheckAllValid("YD003.ggtszl.do")>
          <input type="reset" name="Reset2" value="重填(Alt+R)" class="button">
          <input type="button" name="Submit2" value="返回(F6)" class="button" onClick="Javascript:history.back()">
        </p>
      </td>
    </tr>
  </table>
</form>


