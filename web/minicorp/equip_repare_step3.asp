<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
usedate=Request.form("T1")
baddate=Request.form("T2")
describe=Request.form("T6")
sincharge=Request.form("T7")
sqlstr="insert into ess.maintain(billno,companyid,reporter,repdate,equipno,equipname,equipspec,freqseg,fo,sn,usedate,baddate,badaddr,describe,sincharge,equipfreq)"
sqlstr=sqlstr&" values('"&session("billno")&"','"&session("company")&"','"&session("username")&"','"&session("today")&"','"&session("equipno")&"','"&session("equipname")&"','"&session("equipspec")&"','"&session("freqseg")&"','"&session("outNo")&"','"&session("SeriesNo")&"','"&usedate&"','"&baddate&"','"&session("stationid")&"','"&describe&"','"&sincharge&"','"&session("equipfreq")&"')"
conn.execute(sqlstr)
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>设备报修单录入3</title>
</head>

<body>

<p><script Language="JavaScript"><!--
alert("成功填完设备报修单<%=session("billno")%>返回主页面!");
location.replace("introduce.asp");
//--></script> </p>
<!--#include file="page_tailer.inc" -->
</body>
</html>
