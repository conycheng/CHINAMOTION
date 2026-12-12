<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
sqlstr="select * from ess.equipment where companyid='"&session("company")&"' "
selectflag_1=Request.form("R1")
selectflag_2=Request.form("R2")
if selectflag_1=2 then
	station=Request.form("D1")
	sqlstr=sqlstr&" and stationid='"&station&"'"
end if

'设备频率
if Request.form("C1")=1 then
	freq = Request.Form("D3")
	if freq<>"" then
		sqlstr=sqlstr&" and equipfreq='"&freq&"'"
	else
		sqlstr=sqlstr&" and equipfreq is NULL"
	end if
end if

'设备出厂编号
if Request.Form("C2")=1 then
	if Request.Form("DC2")<>"" then
		sqlstr=sqlstr&" and outno='"&Request.Form("DC2")&"'"
	else
		sqlstr=sqlstr&" and outno is NULL"
	end if
end if

'设备机身序列号
if Request.Form("C3")=1 then
	if Request.Form("DC3")<>"" then
		sqlstr=sqlstr&" and seriesno='"&Request.Form("DC3")&"'"
	else
		sqlstr=sqlstr&" and seriesno is NULL"
	end if
end if

'设备编号
if Request.Form("C4")=1 then
	if Request.Form("DC4")<>"" then sqlstr=sqlstr&" and id='"&Request.Form("DC4")&"'"
end if

'设备状态
if Request.Form("C5")=1 then
	if Request.Form("DC5")<>"" then
		sqlstr=sqlstr&" and status='"&Request.Form("DC5")&"'"
	else
		sqlstr=sqlstr&" and status is NULL"
	end if
end if

session("sqlstr")=sqlstr
if selectflag_1=2 and selectflag_2=1 then		'按基站查询所有设备
	Response.Redirect "query_company_storage_step2.asp"
elseif selectflag_1=1 and selectflag_2=1 then		'按公司查询所有设备
	Response.Redirect "query_company_storage_step5.asp"
end if
equip=Request.form("D2")
session("sqlstr")=session("sqlstr")&"and equipname='"&equip&"'"
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>查询分公司设备情况3</title>
</head>

<body background="backgd.jpg">

<p><img src="logo1.gif" alt="logo1.gif (100509 bytes)" WIDTH="68" HEIGHT="43"></p>

<p>　</p>

<p align="center"><strong><font color="#008000">选择查询条件</font></strong></p>

<p align="center">　</p>

<form method="POST" action="query_company_storage_step4.asp">
  <div align="center"><center><table cellspacing=0 border="0" width="50%">
    <tr>
      <td><p><input type="radio" value="1" checked
      name="R3"><font color="#0000FF">查询所有规格型号</font></td>
      <td></td>
    </tr>
    <tr>
      <td><p><input type="radio" name="R3" value="2"><font
      color="#0000FF">按照规格型号查询</font></td>
      <td><select name="D1" size="1">
	<%=FUT_ListEquipDetail(equip,"equipspec")%>
      </select></td>
    </tr>
<tr><td colspan=2><input type="checkbox" name="C2" value="1"><font color="#0000FF">设备频段 </font><select name="D3" size=1>
	<option></option>
	<%=FUT_ListEquipDetail(equip,"freqseg")%>
      </select></td>
<td></td>
</tr>
  </table>
  <p><input type="submit" value="确定" name="B1"></p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
