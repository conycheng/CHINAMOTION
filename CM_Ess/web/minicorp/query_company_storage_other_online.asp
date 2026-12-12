<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
set RSequip=conn.execute("select id,name from ess.equipname where type='1'")
set RSstationname=conn.execute("select id,name from ess.station where companyid='"&session("company")&"' order by id")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>查询分公司辅材低耗数量1</title>
</head>

<body background="backgd.jpg">

<p><img src="logo1.gif" alt="logo1.gif (100509 bytes)" WIDTH="68" HEIGHT="43"></p>

<p>　</p>

<p align="center"><strong><big><font color="#008000"><%=session("companyname")%>公司辅材低耗数量查询</font></big></strong></p>

<p>　</p>

<form method="POST" action="query_storage_step2.asp">
<input type="hidden" name="queryname" value="<%=session("companyname")%>公司辅材低耗数量">
<input type="hidden" name="rang" value="reserve_other_online">
  <div align="center"><center><table cellspacing=0 border="0" width="100%" cellspacing="3" cellpadding="3">
    <tr>
      <td><div align="right"><p><input type="radio" value="1" name="R1"><font color="#0000FF">按公司查询</font></td>
      <td><font color="#008000"><%=session("companyname")%>公司</font></td>
    </tr>
    <tr>
      <td><div align="right"><p><input type="radio" name="R1" value="2" checked><font color="#0000FF">按基站查询</font></td>
      <td><select name="D0" size="1" style="color: rgb(0,128,0)">
<%Do while not RSstationname.EOF %>        <option value="<%=RSstationname("id")%>"><%=RSStationname("id")&". "&RSstationname("name")%> </option>
<%RSstationname.movenext%><%loop%>      </select></td>
    </tr>
    <tr>
      <td><div align="right"><p><font color="#0000FF">设备名称</font></td>
      <td><select name="D1" size="1" style="color: rgb(0,128,0)">
<%Do while not RSequip.EOF %>        <option value="<%=RSequip("id")%>"><%=RSequip("name")%> </option>
<%RSequip.movenext%><%loop%>      </select></td>
    </tr>
  </table>
  </center></div><div align="center"><center><p><input type="submit" value="确定" name="B1"></p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
