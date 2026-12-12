<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="/inc/myinc.inc"%>
<form name="form1" method="post">
  <p><span class="pt12green">作废交易功能：请输入需要作废交易的服务号码</span></p>
  <table width="30%" border="0" cellspacing="1" cellpadding="3" align="center" class="bluetable" bgcolor="#FFFFFF">
    <tr bgcolor="#FFFFFF"> 
      <td width="40%" align="right" nowrap>服务号码</td>
      <td nowrap> 
        <input type="text" name="mobile_no" size="20" maxlength="11" value="<%= browseSession.getAttribute("mobile_no") %>" mbss_title='服务号码' mbss_check='notnullint'>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td height="28" align="center" colspan="2" nowrap> 
        <input type="button" name="b_submit" value="确定(F2)" class="button" onClick=CheckAllValid("cancelTrade.do")>
        <input type="reset" name="reset" value="重填(Alt+R)" class="button">
      </td>
    </tr>
  </table>
</form>
