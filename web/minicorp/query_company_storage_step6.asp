<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
flag=0
sqlstr1=""
for i=1 to session("num")
equip=Request.form("C"&i)

if equip<>"" then
	if flag=0 then
		sqlstr1 = sqlstr1&" and (equipname='"&equip&"'"
		flag=1
	elseif flag=1 then
		sqlstr1 = sqlstr1&" or equipname='"&equip&"'"
	end if
end if

next

if flag=1 then
	session("sqlstr")=session("sqlstr")&sqlstr1&")"
end if
Response.Redirect "query_company_storage_step2.asp"
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>查询分公司设备情况6</title>
</head>

<body>
<!--#include file="page_tailer.inc" -->
</body>
</html>
