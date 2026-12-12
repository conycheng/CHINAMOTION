<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="/inc/myinc.inc"%><form name="form1" method="post" action="">
  <p><span class="pt12green">补换卡功能:  GSM服务信息</span></p>
  <table width="66%" border="0" cellspacing="1" cellpadding="3" align="center" class="bluetable" bgcolor="#FFFFFF">
    <tr bgcolor="#FFFFFF"> 
      <td width="17%" align="right" nowrap>客户姓名</td>
      <td width="30%" nowrap>&nbsp;</td>
      <td width="15%" align="right" nowrap>服务号码</td>
      <td width="30%" nowrap>&nbsp;</td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="17%" align="right" nowrap>原SIM卡号</td>
      <td width="30%" nowrap>&nbsp;</td>
      <td width="15%" align="right" nowrap>新SIM卡号</td>
      <td width="30%" nowrap><font color="E68F00"> 
        <input type="text" name="textfield26" size="25">
        </font></td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td height="28" align="center" colspan="4" nowrap> 
        <input type="button" name="b_submit" value="确定(F2)" class="button" onClick=CheckAllValid("ggjbzl.do")>
        <input type="reset" name="Reset" value="重填(Alt+R)" class="button">
        <input type="button" name="Submit2" value="返回(F6)" class="button" onClick="Javascript:history.back()">
      </td>
    </tr>
  </table>
  <br>
  <br>
</form>

