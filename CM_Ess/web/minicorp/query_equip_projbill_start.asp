<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
set RSstationname=conn.execute("select id,name from ess.station where companyid='"&session("company")&"' order by id")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>查询完工清单1</title>
</head>

<body background="backgd.jpg">

<p><img src="logo1.gif" alt="logo1.gif (100509 bytes)" WIDTH="68" HEIGHT="43"></p>

<h2 align="center"><%=session("companyname")%>公司完工清单查询</h2>

<p>　</p>
<form method="POST" action="query_equip_projbill_temp.asp" >
  <div align="center"><center><table cellspacing=0 border="0" cellspacing="3" cellpadding="3">
    <tr>
      <td><font color="#0000FF">按基站查询:</font>
      <select name="D1" size="1">
        <option value="">全部基站</option>
         <%Do while not RSstationname.EOF %> 
         <option value="<%=RSstationname("id")%>"><%=RSstationname("name")%> </option>
         <%RSstationname.movenext
         loop
        RSstationname.Close%>      </select></td>
    </tr>
    <tr>
      <td width=200><font color="#0000FF">审核日期从:</font>
       <input type="text" size=11 name="DC1"></td>
    </tr>
    <tr>
      <td><font color="#0000FF">审核日期到:</font>
       <input type="text" size=11 name="DC2">
      </td>
    </tr>
    <tr>
      <td width=200><font color="#0000FF">完工单编号:</font>
       <input type="text" size=11 name="DC3"></td>
    </tr>
    <tr>
      <td width=200><font color="#0000FF">项目编号:</font>
       <input type="text" size=11 name="DC4"></td>
    </tr>
  </table>
  </center></div><div align="center"><center><p><input type="submit" value="确定" name="B1"></p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
