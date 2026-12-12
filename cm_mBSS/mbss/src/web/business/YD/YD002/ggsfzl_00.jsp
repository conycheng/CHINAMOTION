<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="/inc/myinc.inc"%>
<form name="form1" method="post" action="">
<p class="pt12green"><span class="pt12green">更改客户身份资料: 请输入服务号码和服务密码</span></p>
    <table width="30%" border="0" cellspacing="1" cellpadding="0" align="center" bgcolor="#FFFFFF">
      <tr>
        <td height="80" bgcolor="#FFFFFF" nowrap>
          <table width="100%" border="0" cellspacing="1" cellpadding="3" align="center"  class="bluetable" bgcolor="#FFFFFF">
            <tr bgcolor="#FFFFFF">
              <td width="40%" align="right" nowrap>服务号码 </td>
              <td nowrap>
                <input type="text" name="mobile_no" size="20" maxlength="11" value="<%= browseSession.getAttribute("mobile_no") %>" mbss_Title='服务号码' mbss_Check='notnullint'>
              </td>
            </tr>
            <tr bgcolor="#FFFFFF">
              <td width="40%" align="right" nowrap>服务密码 </td>
              <td nowrap>
                <input type="password" name="passwd" size="20" maxlength="8" mbss_Title='服务密码' mbss_Check='notnullint' value="<%= browseSession.getAttribute("passwd") %>">
              </td>
            </tr>
            <tr bgcolor="#FFFFFF">
              <td height="28" align="center" colspan="2" nowrap>
                <input type="button" name="b_submit" value="确定(F2)" class="button" onClick=CheckAllValid("YD002.ggsfzl_01.screen")>
          			<input type="reset" name="reset" value="重填(Alt+R)" class="button">
              </td>
            </tr>
          </table>
        </td>
      </tr>
  </table>
</form> 