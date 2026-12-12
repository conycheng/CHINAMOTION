<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="/inc/myinc.inc"%>
<form name="form1" method="post">
  <p><span class="pt12green">作废交易功能：请选择作废交易项</span></p>
  <table width="63%" border="0" cellspacing="1" cellpadding="0" class="bluetable" bgcolor="#FFFFFF">
    <tr bgcolor="#FFFFFF">
      <td width="15%" height="26" align="right" nowrap>姓　　名</td>
      <td width="35%" height="26" align="left"  nowrap><%= browseSession.getAttribute("user_name") %></td>
      <td width="15%" height="26" align="right" nowrap>服务号码</td>
      <td width="35%" height="26" align="left"  nowrap><%= browseSession.getAttribute("mobile_no") %></td>
    </tr>
    <tr bgcolor="#FFFFFF">
      <td width="15%" height="26" align="right" nowrap>证件类型</td>
      <td width="35%" height="26" align="left"  nowrap><%= browseSession.getAttribute("cert_type") %></td>
      <td width="15%" height="26" align="right" nowrap>证件号码</td>
      <td width="35%" height="26" align="left"  nowrap><%= browseSession.getAttribute("cert_no") %></td>
    </tr>
  </table>
  <hr>
  <table width="90%" border="0" cellspacing="1" cellpadding="0" align="center" class="bluetable" bgcolor="#FFFFFF">
    <tr>
      <td align="center" bgcolor="#FFFFFF" valign="top">
        <table width="100%" border="0" cellspacing="1" cellpadding="3"  class="bluetable">
          <tr bgcolor="E68F00"> 
            <td width="5%" align="center"><font color="#FFFFFF"></font></td>
            <td width="10%" align="center" ><b><font color="#FFFFFF">交易类型 </font></b></td>
            <td width="10%" align="center"><b><font color="#FFFFFF">操作员ID </font></b></td>
            <td width="10%" align="center" ><b><font color="#FFFFFF">公司编号 </font></b></td>
            <td width="10%" align="center" ><b><font color="#FFFFFF">店面编号 </font></b></td>
            <td width="9%" align="center" ><b><font color="#FFFFFF">交易时间 </font></b></td>
            <td width="9%" align="center"><b><font color="#FFFFFF">状态 </font></b></td>
            <td width="17%" align="center"><b><font color="#FFFFFF">备注 </font></b></td>
          </tr>
          <tr bgcolor="#FCF9EB"> 
            <td width="5%"> 
              <input type="radio" name="radiobutton" value="radiobutton">
            </td>
            <td width="10%"><%= browseSession.getAttribute("mobile_no") %></td>
            <td width="10%"><%= browseSession.getAttribute("mobile_no") %></td>
            <td width="10%"><%= browseSession.getAttribute("mobile_no") %></td>
            <td width="10%"><%= browseSession.getAttribute("mobile_no") %></td>
            <td width="10%"><%= browseSession.getAttribute("mobile_no") %></td>
            <td width="9%"><%= browseSession.getAttribute("mobile_no") %></td>
            <td width="17%"><%= browseSession.getAttribute("mobile_no") %></td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="8"  align="center"> 
              <input type="button" name="b_submit" value="确定(F2)" class="button" onClick=CheckAllValid("SC001.zfsc_02.screen")>
                <input type="button" name="Submit2" value="返回(F6)" class="button" onClick="Javascript:history.back()">
            </td>            
          </tr>
        </table>        
      </td>
    </tr>
  </table>
  <br>
</form>
