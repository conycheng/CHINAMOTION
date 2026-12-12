<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
dim equipmdle(100)
for i=1 to session("mdlesum")
equipmdle(i)=Request.form("C"&i)
next

describe=Request.form("T6")
sincharge=Request.form("T7")
     sqlstr="insert into ess.modlchng(billno,companyid,reporter,repdate,equipno,equipname,equipspec,describe,SeriesNo,sincharge)"
     sqlstr=sqlstr&"values('"&session("billno")&"','"&session("company")&"','"&session("username")&"','"&session("today")&"','"&session("equipno")&"','"&session("equipname")&"','"&session("equipspec")&"','"&describe&"','"&session("SeriesNo")&"','"&sincharge&"')"
conn.execute(sqlstr)
for i=1 to session("mdlesum")
if equipmdle(i)<>"" then
conn.execute("insert into ess.ModlChngItem(billno,EquipName,EquipSpec,ModlNo) values('"&session("billno")&"','"&session("equipname")&"','"&session("equipspec")&"','"&equipmdle(i)&"')")
end if
next
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>模块报修单录入3</title>
</head>

<body>

<p><script Language="JavaScript"><!--
alert("成功填完模块报修单<%=session("billno")%>返回主页面!");
location.replace("introduce.asp");
//--></script> </p>
<!--#include file="page_tailer.inc" -->
</body>
</html>
