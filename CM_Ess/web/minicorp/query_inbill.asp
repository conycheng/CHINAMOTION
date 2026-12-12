<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
set RSinclass=conn.execute("select id,name from ess.inclass")
set RSstationname=conn.execute("select id,name from ess.station where companyid='"&session("company")&"' order by id")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>查询入库单1</title>
</head>

<body background="backgd.jpg">

<p><img src="logo1.gif" alt="logo1.gif (100509 bytes)" WIDTH="68" HEIGHT="43"></p>

<h2 align="center"><%=session("companyname")%>公司入库单查询</h2>

<p>　</p>

<form method="POST" action="query_inbill_temp.asp">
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
      <td width=200><font color="#0000FF">入库日期从:</font>
       <input type="text" size=11 name="DC1"></td>
    </tr>
    <tr>
      <td><font color="#0000FF">入库日期到:</font>
       <input type="text" size=11 name="DC2">
      </td>
    </tr>
    <tr>
      <td width=200><font color="#0000FF">入库单号:</font>
       <input type="text" size=11 name="DC3"></td>
    </tr>
    <tr>
      <td><font color="#0000FF">入库类型:</font>
      <select name="DC4" size="1">
        <option value="">全部类型</option>
       <%Do while not RSinclass.EOF %>  
          <option value="<%=RSinclass("id")%>"><%=RSinclass("name")%> </option>
        <%RSinclass.movenext
         loop
        RSinclass.Close%>   
     </select></td>
    </tr>
  </table>
  </center></div>
  <div align="center"><center><p><input type="submit" value="确定" name="B1">&nbsp;&nbsp;&nbsp; <input type="reset" value="取消" name="B2"></p>
  </center>
  </div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
