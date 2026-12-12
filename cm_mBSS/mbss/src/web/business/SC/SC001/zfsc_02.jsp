<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="/inc/myinc.inc"%>
<form name="form1" method="post">
  <p><span class="pt12green">作废交易功能：确认作废交易</span></p>
  <table width="70%" border="0" cellspacing="1" cellpadding="3" align="center" class="bluetable">
    <tr bgcolor="E68F00"> 
      <td width="20%" align="center" class="px14"><font color="#FFFFFF">字段名</font></td>
      <td width="40%" align="center" class="px14"><font color="#FFFFFF">新值</font></td>
      <td width="40%" align="center" class="px14"><font color="#FFFFFF">旧值</font></td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="19%" nowrap align="center"><%= browseSession.getAttribute("mobile_no") %></td>
      <td width="33%" nowrap align="center"><%= browseSession.getAttribute("mobile_no") %></td>
      <td width="48%" nowrap align="center"><%= browseSession.getAttribute("mobile_no") %></td>
    </tr>
    <tr bgcolor="#FFFFFF" >
      <td nowrap align="center" colspan="3"> 
        <input type="button" name="Submit" value="确定(F2)" class="button" onClick=CheckAllValid("SC001.zfsc.do")>
        <input type="button" name="Submit2" value="返回(F6)" class="button" onClick="Javascript:history.back()">
      </td>
 	</tr>
  </table>
  </form>
