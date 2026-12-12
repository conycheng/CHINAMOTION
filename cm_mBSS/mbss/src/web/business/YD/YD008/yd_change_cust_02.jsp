<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="/inc/myinc.inc"%><form name="form1" method="post" action="">
  <p><span class="pt12green">过户功能:  请输入过户目的客户的服务号码和密码</span></p>
  <table width="60%" border="0" cellspacing="1" cellpadding="3" align="center" class="bluetable" bgcolor="#FFFFFF">
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap><span class="px14">过户</span>客户姓名</td>
      <td width="25%" nowrap>&nbsp;</td>
      <td width="15%" align="right" nowrap><span class="px14">过户</span>服务号码</td>
      <td width="25%" nowrap>&nbsp;</td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>目的服务号码</td>
      <td width="25%" nowrap>
        <input type="text" name="textfield2">
      </td>
      <td width="15%" align="right" nowrap>目的服务密码</td>
      <td width="25%" nowrap><font color="E68F00"> 
        <input type="text" name="textfield26">
        </font></td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td height="28" align="center" colspan="4" nowrap> 
        <input type="button" name="b_submit" value="确定(F2)" class="button" onClick=CheckAllValid("ggjbzl.do")>
        <input type="reset" name="button32" value="重填(Alt+R)" class="button">
        <input type="button" name="Submit2" value="返回(F6)" class="button" onClick="Javascript:history.back()">
      </td>
    </tr>
  </table>
  </form>
