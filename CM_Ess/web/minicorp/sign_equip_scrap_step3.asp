<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
sign1=Request.Form("T1")
sign2=Request.Form("T2")
if sign1 <> "" then    
    conn.execute("update ess.scrap set smanager='"&session("username")&"' where billno='"&session("signdetail")&"'") 
end if
if sign2 <> "" then
    conn.execute("update ess.scrap set sgrlmang='"&session("username")&"' where billno='"&session("signdetail")&"'") 
end if
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>设备报损申请表签名3</title>
</head>

<body>
<script Language="JavaScript"><!--
alert("成功签名设备抱损申请表<%=session("signdetail")%>!");
location.replace("sign_equip_scrap.asp");
//--></script>

<!--#include file="page_tailer.inc" -->
</body>
</html>
