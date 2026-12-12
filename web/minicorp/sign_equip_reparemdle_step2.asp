<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
    conn.execute("update ess.ModlChng set sincharge='"&session("username")&"' where billno='"&session("signdetail")&"'")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>模块报修单签名2</title>
</head>

<body>

<p><script Language="JavaScript"><!--
alert("签名成功模块报修单<%=session("signdetail")%>!");
location.replace("sign_equip_reparemdle.asp");
//--></script> </p>
<!--#include file="page_tailer.inc" -->
</body>
</html>
