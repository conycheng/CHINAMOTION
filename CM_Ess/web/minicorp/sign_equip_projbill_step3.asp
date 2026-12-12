<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
sign1=Request.Form("T1")
sign2=Request.Form("T2")
if sign1 <> "" then    
    conn.execute("update ess.projbill set smanager='"&session("username")&"' where billno='"&session("signdetail")&"'") 
end if
if sign2 <> "" then
    conn.execute("update ess.projbill set sfinances='"&session("username")&"' where billno='"&session("signdetail")&"'") 
end if
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>完工清单签名3 </title>
</head>

<body>
<script Language="JavaScript"><!--
alert("成功签名设备完工清单<%=session("signdetail")%>!");
location.replace("sign_equip_projbill.asp");
//--></script>

<!--#include file="page_tailer.inc" -->
</body>
</html>
