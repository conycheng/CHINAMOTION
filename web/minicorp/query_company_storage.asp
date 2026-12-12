<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
set RSequip=conn.execute("select id,name from ess.equipname where type='0'")
set RSstationname=conn.execute("select id,name from ess.station where companyid='"&session("company")&"' order by id")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>查询分公司主要设备情况1</title>
</head>

<body background="backgd.jpg">

<p><img src="logo1.gif" alt="logo1.gif (100509 bytes)" WIDTH="68" HEIGHT="43"></p>

<h2 align="center"><%=session("companyname")%>公司主要设备情况查询</h2>

<p>　</p>

<form method="POST" action="query_company_storage_step3.asp">
  <div align="center"><center><table cellspacing=0 border="0" cellspacing="3" cellpadding="3">
    <tr>
      <td width=200><p><input type="radio" value="1" name="R1"><font color="#0000FF">按公司查询</font>
      <font color="#008000"><%=session("companyname")%>公司</font></td>
      <td><p><input type="radio" name="R1" value="2" checked><font color="#0000FF">按基站查询</font>
      <select name="D1" size="1">
<%Do while not RSstationname.EOF %>        <option value="<%=RSstationname("id")%>"><%=RSStationname("id")&". "&RSstationname("name")%> </option>
<%RSstationname.movenext
loop
RSstationname.Close%>      </select></td>
    </tr>
    <tr>
      <td><p><input type="radio" name="R2" value="1"><font color="#0000FF">查询所有设备</font></td>
      <td><p><input type="radio" name="R2" value="2" checked><font color="#0000FF">按设备名查询</font>
      <select name="D2" size="1">
<%Do while not RSequip.EOF %>        <option value="<%=RSequip("id")%>"><%=RSequip("name")%> </option>
<%RSequip.movenext
loop
RSequip.Close%>      </select></td>
    </tr>
<tr><td colspan="2"><input type="checkbox" name="C1" value="1"><font color="#0000FF">设备频率 </font>
<select name="D3" size=1>
<option></option>
<%set RSequipfreq=conn.execute("select id,freq from ess.equipfreq order by id")
Do while not RSequipfreq.EOF%>        <option value="<%=RSequipfreq("id")%>"><%=RSequipfreq("freq")%></option>
<%RSequipfreq.movenext
loop
RSequipfreq.Close%>      </select></td>
</tr>
<tr><td colspan="2"><input type="checkbox" name="C2" value="1"><font color="#0000FF">设备出厂编号 </font>
<input type="text" size=20 name="DC2"></td></tr>
<tr><td colspan="2"><input type="checkbox" name="C3" value="1"><font color="#0000FF">设备机身序列号 </font>
<input type="text" size=20 name="DC3"></td></tr>
<tr><td colspan="2"><input type="checkbox" name="C4" value="1"><font color="#0000FF">设备编号 </font>
<input type="text" size=11 name="DC4"></td></tr>
<tr><td colspan="2"><input type="checkbox" name="C5" value="1"><font color="#0000FF">设备状态 </font>
<select name="DC5" size=1>
<%set RSequipstatus=conn.Execute("select id,name from ess.equipstatus order by id")
do while not RSequipstatus.eof%>
<option value="<%=RSequipstatus("id")%>"><%=RSequipstatus("name")%></option>
<%RSequipstatus.movenext
loop
RSequipstatus.Close%></select></td></tr>
  </table>
  </center></div><div align="center"><center><p><input type="submit" value="确定" name="B1"></p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
