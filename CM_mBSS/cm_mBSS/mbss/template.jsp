<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html;charset=gb2312" %>
<%@ taglib uri="/WEB-INF/tld/template.tld" prefix="template" %>


<html>

<head>
<style type="text/css">
.petstore {
  font-family: Helvetica, Arial, sans-serif;
  font-size: small;
}

.petstore_title {
  font-family: Helvetica, Arial, sans-serif;
  font-weight: bold;
}

.petstore_footer {
  font-family: Helvetica, Arial, sans-serif;
  font-size: x-small;
}

.petstore_listing {
  font-family: Helvetica, Arial, sans-serif;
  font-size: x-small;
}

.petstore_form {
  font-family: Helvetica, Arial, sans-serif;
  font-size: x-small;
}
td, th {
	font-family: ²Ó©úÅé,Verdana, Arial, Helvetica, sans-serif;
	font-size: 12px;
	line-height: 24px;
	
	
}
table {
	bordercolorlight:#006830;
	bordercolordark:#FFFFFF;
}

</style>
<title><template:insert parameter="title" /></title>

</head>

<body text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<table width="100%" border="0" cellpadding="0" cellspacing="0">
<tr>
<td colspan="3"><template:insert parameter="banner" /></td>

</tr>
<tr>
<td colspan="3"><hr size=1></td>
</tr>
<tr>
<td width="80%" colspan=3 valign="center" align="center">
<template:insert parameter="body" /></td>
</tr>
<tr>
<td colspan="3" align="center"><template:insert parameter="footer" /></td>
</tr>
</table>
</body>

</html>
