<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<form name="form1" method="post" action="">
  <p><span class="pt12green">前台开户功能: 请选择开户类型 </span></p>
  <table width="33%" border="0" cellspacing="1" cellpadding="3" align="center" class="bluetable" bgcolor="#FFFFFF">
    <tr> 
      <td width="76%" bgcolor="#FFFFFF" align="center" nowrap>开户类型
        <select name="select">
          <option value="1"> 新客户开户 </option>
          <option value="2"> 老客户开户 </option>
          <option value="2"> 预约客户开户 </option>
        </select>
      </td>
    </tr>
    <tr> 
      <td height="28" bgcolor="#FFFFFF" align="center" nowrap> 
        <input type="button" name="button" value="确定(F2)" class="button" onClick="window.location.href='KH.check_cust_id.screen'">
        <input type="reset" name="button3" value="重填(Alt+R)" class="button">
        <input type="button" name="button2" value="返回(F6)" class="button" onClick="Javascript:history.back()">
      </td>
    </tr>
  </table>
</form>

