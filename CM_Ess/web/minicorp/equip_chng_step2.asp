<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
response.write("asdfgasdgasdfasdfasdgsdfgsdfgsdfgdfgsdf"&"<BR>")
stationid=Request.Form("D1")
if stationid <> "" then
	equipfreq=Request.Form("D2")
	dealtype=Request.Form("D3")
	chngdate=Request.form("T1")
	equipno=Request.form("T2")
	preequipno=Request.form("T3")
	producer=Request.form("T5")
	reason=Request.form("T6")
	remark=Request.form("T7")
	manager=Request.Form("T8")
	appendix=Request.form("T10")
	target=Request.form("T11")
end if
Set RStrueflag=Conn.Execute("select count(equipname) from ess.equipment where id='"&equipno&"' ")
Set RStrueflagpre=Conn.Execute("select count(equipname) from ess.equipment where id='"&preequipno&"' ")
response.write("select count(equipname) from ess.equipment where id='"&equipno&"' "&"<BR>")
response.write("select count(equipname) from ess.equipment where id='"&preequipno&"' "&"<BR>")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>设备变更登记表录入2 </title>
</head>

<body>

<%if RStrueflag(0)=1 then
		sqlstr="insert into ess.equipchng(billno,infodeptno,companyid,stationid,chngdate,workdate,equipno,preequipno,dealtype,producer,reason,remark,dealwith,appendix,target,equipfreq,manager)"
		sqlstr=sqlstr&"values('"&session("billno")&"','"&infodeptno_chng&"','"&session("company")&"','"&stationid&"','"&chngdate&"','"&session("today")&"','"&equipno&"','"&preequipno&"','"&dealtype&"','"&producer&"','"&reason&"','"&remark&"','"&session("username")&"','"&appendix&"','"&target&"','"&equipfreq&"','"&manager&"')"
		conn.execute(sqlstr)
%>
<script Language="JavaScript"><!--
alert("成功填完设备变更登记表<%=session("billno")%>，返回主页面!");
location.replace("introduce.asp");
//--></script>
<script Language="JavaScript"><!--
alert("新设备编号<%=equipno%>不正确!");
history.go(-1);
//--></script>
<%end if%>
<!--#include file="page_tailer.inc" -->
</body>
</html>
