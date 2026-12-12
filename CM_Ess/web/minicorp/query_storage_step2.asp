<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
equipname=Request.Form("D1")
remain="remain"
select case Request.Form("rang")
	case "main"
		sql="select * from ess.reserve where equipname='"&equipname&"' order by equipspec,freqseg,equipfreq"
	case "reserve_other"
		sql="select * from ess.reserve_other where equipname='"&equipname&"'"
	case "reserve_other_online"
		sql="select * from ess.reserve_other_online where equipname='"&equipname&"' and companyid='"&Session("company")&"'"
		if Request.Form("R1")="2" then sql=sql&" and stationid='"&Request.Form("D0")&"'"
'		sql="select * from ess.reserve_other_online where equipname='"&equipname&"'"
		remain="qty"
end select

      set RS=conn.execute(sql)
      set RSname=conn.execute("select name from ess.equipname where id='"&equipname&"'")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>查询<%=Request.Form("queryname")%></title>
</head>

<body>

<p align="left"><a href="introduce.asp"><img src="logo1.gif" alt="返回" border="0" WIDTH="68" HEIGHT="43"></a></p>

<h2 align="center">查询<%=Request.Form("queryname")%></h2>

<p align="center"><a href="query_storage.asp?rang=<%=Request.Form("rang")%>"><strong>选择设备名称</strong></a></p>

<p align="center"><a href="introduce.asp"><strong>返回主页面</strong></a></p>
<div align="center"><center>

<p><strong>设备名称：</strong><%if not RSname.EOF then Response.write RSname(0)%></p>
<table cellspacing=0 border="0" width="70%">
  <tr>
<% if Request.Form("rang")="reserve_other_online" then %>
    <td align="center">基站</td>
    <td align="center">设备规格</td>
    <td align="center">设备状态</td>
<% else %>
    <td align="center">设备规格</td>
<%	if Request.Form("rang")="main" then%>
	<td align="center">设备频段</td>
	<td align="center">设备频率</td>
<%	end if
End if %>
    <td align="center">单位</td>
    <td align="center">数量</td>
  </tr>
<% Do While Not RS.EOF %>
  <tr>
<% if Request.Form("rang")="reserve_other_online" then 
	set RSStatus=Conn.Execute("select name from ess.equipstatus where id='"&RS("status")&"'")
%>
    <td align="center"><%=FUT_GetEquipDetailFromID(RS("station"),"station")%></td>
    <td align="center"><%=FUT_GetEquipDetailFromID(RS("equipspec"),"equipspec")%></td>
    <td align="center"><%=RSStatus(0)%></td>
<% else %>
    <td align="center"><%=FUT_GetEquipDetailFromID(RS("equipspec"),"equipspec")%></td>
<%	if Request.Form("rang")="main" then%>
	<td align="center"><%=FUT_GetEquipDetailFromID(RS("freqseg"),"freqseg")%></td>
	<td align="center"><%=FUT_GetEquipDetailFromID(RS("equipfreq"),"freq")%></td>
<%	end if
End if %>
    <td align="center"><%=RS("unit")%></td>
    <td align="center"><%=RS(remain)%></td>
  </tr>
<%
  RS.MoveNext 
   Loop 
   RS.Close
%>
</table>
</center></div>
<!--#include file="page_tailer.inc" -->
</body>
</html>
