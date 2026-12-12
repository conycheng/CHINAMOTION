<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="/inc/myinc.inc"%><form name="form1" method="post" action="">
  <p><span class="pt12green">更改客户一般业务功能: 客户业务功能修改</span><br></p>
  <table width="60%" border="0" cellspacing="1" cellpadding="3" align="center" class="bluetable" bgcolor="#FFFFFF">
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>产品名称</td>
      <td width="25%" nowrap>&nbsp;</td>
      <td width="15%" align="right" nowrap>服务号码</td>
      <td width="25%" nowrap>&nbsp;</td>
    </tr>
    <tr align="center" class="pt9color" bgcolor="#FFFFFF"> 
      <td colspan="4" align="center"> 
        <table width="90%" border="0" cellspacing="1" cellpadding="3" class="bluetable" bgcolor="#FFFFFF">
          <tr> 
            <td width="25%" bgcolor="#FFFFFF"><font color="E68F00"> 
              <input type="checkbox" name="checkbox3" value="checkbox">
              </font>来电显示功能</td>
            <td width="25%"><font color="E68F00"> 
              <input type="checkbox" name="checkbox22" value="checkbox">
              </font>呼叫转移功能</td>
          </tr>
        </table>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td height="28" align="center" colspan="4" nowrap> 
        <input type="button" name="b_submit" value="确定(F2)" class="button" onClick=CheckAllValid("ggjbzl.do")>
        <input type="button" name="button32" value="重填(Alt+R)" class="button">
        <input type="button" name="Submit2" value="返回(F6)" class="button" onClick="Javascript:history.back()">
      </td>
    </tr>
  </table>
  </form>

