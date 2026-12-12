<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html;charset=gb2312" %>
<%@ taglib uri="/WEB-INF/tld/template.tld" prefix="template" %>
<html>
<head>
<title>MBSS</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="js_css/ebss.css" type="text/css">
</head>

<body bgcolor="#FFFFFF" text="#000000" topmargin="0" leftmargin="0">
  <%@ include file="/banner.jsp"%>
<table width="778" border="0" cellspacing="0" cellpadding="0" height="60">
  <tr> 
    <td align="left" valign="top"> 
      <%@ include file="/inc/menu.inc"%>
    </td>
    <td width="1" bgcolor="#003399"></td>
    <td width="657" valign="top" align="center"><br>
      <br>
      <template:insert parameter="body"/></td>
  </tr>
</table>
  <%@ include file="/footer.jsp"%>
</body>
</html>
