<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
sqlstr="insert into ess.equipchng(billno,infodeptno,companyid,stationid,chngdate,workdate,equipno,preequipno,dealtype,producer,reason,remark,dealwith,appendix,target)"
sqlstr=sqlstr&"values('"&session("billno")&"','"&session("infodeptno_chng")&"','"&session("company")&"','"&session("stationid")&"','"&session("chngdate")&"','"&session("today")&"','"&session("equipno")&"','"&session("preequipno")&"','"&session("dealtype")&"','"&session("producer")&"','"&session("reason")&"','"&session("remark")&"','"&session("username")&"','"&session("appendix")&"','"&session("target")&"')"
conn.execute(sqlstr) 
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>设备变更登记表录入3</title>
</head>

<body>

<p align="center"><script Language="JavaScript"><!--
alert("成功填完设备变更登记表<%=session("billno")%>，返回主页面!");
location.replace("introduce.asp");
//--></script> </p>
<!--#include file="page_tailer.inc" -->
</body>
</html>
