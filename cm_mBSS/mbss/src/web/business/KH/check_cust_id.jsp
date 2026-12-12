<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<form name="form1" method="post" action="">
  <p><span class="pt12green">前台开户功能: 身份检查</span></p>
  <table width="48%" border="0" cellspacing="1" cellpadding="3" align="center" class="bluetable" bgcolor="#FFFFFF">
    <tr bgcolor="#FFFFFF"> 
      <td width="40%" align="right" nowrap>证件类型： </td>
      <td nowrap> 
        <select name="select">
          <option value="0">身份证 </option>
          <option value="1">军人证 </option>
        </select>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="40%" align="right" nowrap>证件号码： </td>
      <td class="px14" nowrap> 
        <input type="text" name="textfield">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td height="28" align="center" colspan="2" nowrap> 
        <input type="button" name="button" value="确定(F2)" class="button" onClick="window.location.href='KH.list_before_cust_info.screen'">
        <input type="reset" name="button3" value="重填(Alt+R)" class="button">
        <input type="button" name="button2" value="返回(F6)" class="button" onClick="Javascript:history.back()">
      </td>
    </tr>
  </table>
  </form>
      
