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
        <p><span class="pt12green"> 删 除 角 色</span></p>
        <table border="0" cellspacing="1" cellpadding="0" class="bluetable" bgcolor="#FFFFFF" height="164">
          <tr> 
            <td align="right" width="75" height="69" bgcolor="#FCF9EB" nowrap>角 
              色 名</td>
            <td width="71" height="69" bgcolor="#FFFFFF" nowrap>&nbsp; </td>
            <td width="269" height="69" bgcolor="#FFFFFF" nowrap>
              <select name="select2" size="15" multiple>
                <option value="          ">营业前台操作员</option>
                <option>系统管理员</option>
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


