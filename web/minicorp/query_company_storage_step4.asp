<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Request.Form("C2")=1 then
	seg = Request.Form("D3")
	if seg<>"" then
		session("sqlstr")=session("sqlstr")&" and freqseg='"&seg&"'"
	else
		session("sqlstr")=session("sqlstr")&" and freqseg is NULL"
	end if
end if
selectflag_3=Request.form("R3")
if selectflag_3=2 then
         spec=Request.form("D1")
         session("sqlstr")=session("sqlstr")&"and equipspec='"&spec&"'"
end if
Response.Redirect "query_company_storage_step2.asp"
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>查询分公司设备情况4</title>
</head>

<body>
<!--#include file="page_tailer.inc" -->
</body>
</html>
