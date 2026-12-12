<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html;charset=gb2312" %>
<%@ taglib uri="/WEB-INF/tld/waftags.tld" prefix="waf" %>
<jsp:useBean id="browseSession" class="cm.util.BrowseSession" scope="session"></jsp:useBean>
<html>
<body bgcolor="#FFFFFF" text="#000000" topmargin="0" leftmargin="0">
<table width="100%" border="0" cellspacing="0" cellpadding="0" height="100%">
  <tr>
    <td align="center" valign="top" nowrap> 
      <form name="form1" method="post" action="">
        <p><span class="pt12green"> 修 改 角 色</span></p>
        <table border="0" cellspacing="1" cellpadding="0" class="bluetable" bgcolor="#FFFFFF">
          <tr> 
            <td align="right" width="75" height="29" bgcolor="#FCF9EB" nowrap>角 
              色 名</td>
            <td width="341" height="29" bgcolor="#FFFFFF" nowrap> 
              <input type="text" name="role_name" value="<%= browseSession.getAttribute("role_name") %>" mbss_title='角色名' mbss_check='notnull' size="48">
            </td>
          </tr>
        </table>
		<hr>
        <table border="0" cellspacing="1" cellpadding="0" class="bluetable" bgcolor="#FFFFFF" dwcopytype="CopyTableCell" width="419">
          <tr> 
            <td align="right" width="77" height="29" bgcolor="#FCF9EB" nowrap>基本权限</td>
            <td width="124" height="29" bgcolor="#FFFFFF" nowrap> 
              <input type="checkbox" name="checkbox" value="checkbox">
              增加</td>
            <td width="85" height="29" bgcolor="#FFFFFF" nowrap> 
              <input type="checkbox" name="checkbox2" value="checkbox">
              修改</td>
            <td width="128" height="29" bgcolor="#FFFFFF" nowrap> 
              <input type="checkbox" name="checkbox3" value="checkbox">
              删除</td>
          </tr>
        </table>
		<table border="0" cellspacing="1" cellpadding="0" class="bluetable" bgcolor="#FFFFFF">
          <tr> 
            <td align="right" width="75" height="29" bgcolor="#FCF9EB" nowrap>业务权限</td>
            <td width="341" height="29" bgcolor="#FFFFFF" nowrap>&nbsp; </td>
          </tr>
        </table>
		<table border="0" cellspacing="1" cellpadding="0" class="bluetable" bgcolor="#FFFFFF" height="126" width="419">
          <tr> 
            <td width="162" height="161" bgcolor="#FFFFFF" nowrap> 
              <select name="select" size="15" multiple>
                <option value="kf">开户</option>
                <option value="yd">业务更改（异动）</option>
                <option value="zt">携号转台</option>
                <option value="tw">退网销号</option>
                <option value="dy">票据打印</option>
                <option value="fy">费用处理</option>
                <option value="sc">作废删除</option>
                <option value="xs">销售</option>
                <option value="sh">售后服务</option>
                <option value="zj">租机</option>
                <option value="hm">号码资源管理</option>
                <option value="kl">SIM卡管理</option>
                <option value="zl">其他资料维护</option>
                <option value="xt">系统参数维护</option>
                <option value="qx">权限管理</option>
                <option value="ry">人员、角色、组织</option>
                <option value="zw">销帐管理</option>
                <option value="qf">欠费管理</option>
                <option value="zd">账单管理</option>
                <option value="hs">帐务核算</option>
                <option value="js">帐务结算</option>
                <option value="sr">收入核算</option>
              </select>
            </td>
            <td width="82" height="161" bgcolor="#FFFFFF" nowrap> 
              <input type="button" name="Button" value="---&gt;">
              <input type="button" name="Submit2" value="&lt;---">
            </td>
            <td width="171" height="161" bgcolor="#FFFFFF" nowrap>
              <select name="select2" size="15" multiple>
                <option value="          ">已选择的业务功能</option>
              </select>
            </td>
          </tr>
        </table>
		<table border="0" cellspacing="1" cellpadding="0" class="bluetable" bgcolor="#FFFFFF" dwcopytype="CopyTableColumn">
          <tr> 
            <td width="366" height="29" bgcolor="#FFFFFF" nowrap>&nbsp; </td>
            <td width="50" height="29" bgcolor="#FFFFFF" nowrap> 
              <input type="submit" name="Submit" value="确定">
            </td>
          </tr>
        </table>
		</form>
    </td>
  </tr>
</table>
</body>
</html>


