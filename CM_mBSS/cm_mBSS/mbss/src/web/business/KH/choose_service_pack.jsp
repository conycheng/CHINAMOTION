<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<form name="form1" method="post" action="">
  <p><span class="pt12green">前台开户功能:  服务包的选择</span></p>
  <table width="50%" border="0" cellspacing="1" cellpadding="3" align="center" class="bluetable" bgcolor="#FFFFFF">
    <tr bgcolor="#FFFFFF"> 
      <td width="25%" align="right" nowrap>产品类型</td>
      <td width="75%" nowrap> 
        <select name="select">
          <option value="0">广东GSM服务 </option>
          <option value="0">广东CDMA服务 </option>
          <option value="0">香港双飞卡服务 </option>
          <option value="1">闽港通 </option>
        </select>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="25%" align="right" nowrap>产品描述</td>
      <td width="75%" nowrap>广东GSM服务既是提供单独的GSM服务 </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td height="28" align="center" colspan="2" nowrap> 
        <input type="button" name="button" value="确定(F2)" class="button" onClick="window.location.href='KH.input_cust_info.screen'">
        <input type="reset" name="button3" value="重填(Alt+R)" class="button">
        <input type="button" name="button2" value="返回(F6)" class="button" onClick="Javascript:history.back()">
      </td>
    </tr>
  </table>
</form>
