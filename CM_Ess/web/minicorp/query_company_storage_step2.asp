<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%set RS=conn.execute(session("sqlstr")&" order by equipname,equipspec,equipfreq,freqseg")%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>查询分公司设备情况2</title>
</head>

<body>

<p><img src="logo1.gif" alt="logo1.gif (100509 bytes)" WIDTH="68" HEIGHT="43"></p>

<h3 align="center"><%=session("companyname")%>公司设备情况查询结果</h3>

<p align="center"><a href="query_company_storage.asp"><strong>选择查询条件</strong></a></p>

<p align="center"><a href="introduce.asp"><strong>返回主页面</strong></a></p>

<table cellspacing=0 border="1" width="100%">
  <tr>
    <td align="center"><font size="2">设备编号</font></td>
    <td align="center"><font size="2">设备名称</font></td>
    <td align="center"><font size="2">规格型号</font></td>
    <td align="center"><font size="2">频率</font></td>
    <td align="center"><font size="2">频段</font></td>
    <td align="center"><font size="2">出厂编号</font></td>
    <td align="center"><font size="2">机身序列号</font></td>
    <td align="center"><font size="2">安装基站</font></td>
    <td align="center"><font size="2">设备状态</font></td>
    <td align="center"><font size="2">是否备用</font></td>
    <td align="center"><font size="2">所属公司</font></td>
  </tr>

<% cnt=0
Response.Flush
Do While Not RS.EOF 
Set RSstatus = Conn.Execute("select name from ess.equipstatus where id='"&RS("status")&"'")
set RSsign=conn.execute("select name from ess.sign where id='"&RS("sign")&"'")
%>
  <tr>
    <td align="center"><font size="2" color="#008000"><%=RS("id")%></font></td>
    <td align="center"><font size="2" color="#008000"><%=FUT_GetEquipDetailFromID(RS("equipname"),"equipname")%></font></td>
    <td align="center"><font size="2" color="#008000"><%=FUT_GetEquipDetailFromID(RS("equipspec"),"equipspec")%></font></td>
    <td align="center"><font size="2" color="#008000"><%=FUT_GetEquipDetailFromID(RS("equipfreq"),"freq")%></font></td>
    <td align="center"><font size="2" color="#008000"><%=FUT_GetEquipDetailFromID(RS("freqseg"),"freqseg")%></font></td>
    <td align="center"><font size="2" color="#008000"><%=FUT_NullToSpace(RS("outno"))%></font></td>
    <td align="center"><font size="2" color="#008000"><%=FUT_NullToSpace(RS("seriesno"))%></font></td>
    <td align="center"><font size="2" color="#008000"><%=FUT_GetEquipDetailFromID(RS("stationid"),"station")%></font></td>
    <td align="center"><font size="2" color="#008000">
<%if not RSstatus.EOF then
	Response.Write(RSstatus(0))
else
	Response.Write("&nbsp;")
end if%></font></td>
    <td align="center"><font size="2" color="#008000">
<%if RS("memo")="1" then
		Response.Write("是")
	elseif RS("memo")="2" then
		Response.Write("否")
	elseif RS("memo")="3" then
		Response.Write("工具")
	else
		Response.Write("&nbsp;")
	end if
%></font></td>
    <td align="center"><font size="2" color="#008000"><%if not RSsign.EOF then%><%=RSsign(0)%><%else%>&nbsp;<%end if%></font></td>
  </tr>
<%
	RS.MoveNext 
	cnt=cnt+1
   Loop 
   RS.Close
%>
</table>
========== <small>以上总共查询得到<%=cnt%>台设备</small> ==========
<!--#include file="page_tailer.inc" -->
</body>
</html>
