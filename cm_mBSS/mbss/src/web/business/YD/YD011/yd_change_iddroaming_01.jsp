<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="/inc/myinc.inc"%><form name="form1" method="post" action="">
   <p><span class="pt12green">更改客户长途及漫游级别功能: 请输入服务号码以及密码</span></p>
  <table width="30%" border="0" cellspacing="1" cellpadding="3" align="center" class="bluetable" bgcolor="#FFFFFF">
    <tr bgcolor="#FFFFFF"> 
      <td width="40%" nowrap align="right">服务号码</td>
      <td nowrap class="px14"> 
        <input type="text" name="textfield">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="40%" nowrap align="right">服务密码</td>
      <td nowrap class="px14"> 
        <input type="password" name="textfield2">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td height="28" nowrap align="center" colspan="2"> 
        <input type="button" name="b_submit" value="确定(F2)" class="button" onClick=CheckAllValid("ggjbzl.do")>
        <input type="reset" name="Reset" value="重填(Alt+R)" class="button">
      </td>
    </tr>
  </table>
</form>
      
