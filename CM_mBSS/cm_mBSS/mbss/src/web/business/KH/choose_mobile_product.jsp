<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<form name="form1" method="post" action="">
 <p><span class="pt12green">购机</span></p>
  <table width="65%" border="0" cellspacing="1" cellpadding="3" align="center" class="bluetable" bgcolor="#FFFFFF">
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>手机型号</td>
      <td colspan="3" nowrap> 
        <input type="radio" name="radiobutton" value="radiobutton">
        <b></b> </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right"  nowrap>手机类型<br>
      </td>
      <td  width="24%" nowrap> 
        <select name="select2">
        </select>
      </td>
      <td width="16%" align="right" nowrap >手机名称</td>
      <td width="45%" nowrap > 
        <input type="text" name="textfield2">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" height="11" nowrap>手机费用</td>
      <td colspan="3" height="11" nowrap> 
        <input type="text" name="textfield3">
        <b></b> </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="center" colspan="4" nowrap> 
        <input type="button" name="button" value="确定(F2)" class="button" onClick="window.location.href='KH.input_cust_info.screen'">
        <input type="reset" name="button3" value="重填(Alt+R)" class="button">
        <input type="button" name="button2" value="返回(F6)" class="button" onClick="Javascript:history.back()">
      </td>
    </tr>
  </table>
  </form>

