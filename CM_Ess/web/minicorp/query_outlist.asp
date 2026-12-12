<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
set RSinclass=conn.execute("select id,name from ess.outclass")
set RSstationname=conn.execute("select id,name from ess.station where companyid='"&session("company")&"' order by id")
set RSequipname=conn.execute("select id,name from ess.equipname order by id")
set RSequipspec=conn.execute("select id,name from ess.equipspec order by id")
set RSequipfreq=conn.execute("select id,FREQ name from ess.equipfreq order by id")
set RSfreqseg=conn.execute("select id,name from ess.freqseg order by id")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>查询出库单明细1</title>
</head>

<body background="backgd.jpg">

<p><img src="logo1.gif" alt="logo1.gif (100509 bytes)" WIDTH="68" HEIGHT="13"></p>

<h2 align="center"><%=session("companyname")%>公司出库单明细查询</h2>

<p>　</p>

<form method="POST" action="query_outlist_temp.asp">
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
      <td width=200><font color="#0000FF">出库日期从:</font>
       <input type="text" size=11 name="DC1"></td>
    </tr>
    <tr>
      <td><font color="#0000FF">出库日期到:</font>
       <input type="text" size=11 name="DC2">
      </td>
    </tr>
    <tr>
      <td width=200><font color="#0000FF">出库单号:</font>
       <input type="text" size=11 name="DC3"></td>
    </tr>
    <tr>
      <td><font color="#0000FF">出库类型:</font>
      <select name="DC4" size="1">
        <option value="">全部类型</option>
       <%Do while not RSinclass.EOF %>  
          <option value="<%=RSinclass("id")%>"><%=RSinclass("name")%> </option>
        <%RSinclass.movenext
         loop
        RSinclass.Close%>   
     </select></td>
    </tr>
    <tr>
      <td width=200><font color="#0000FF">设备编号:</font>
       <input type="text" size=11 name="DL1"></td>
    </tr>
    <tr>
      <td><font color="#0000FF">按设备名称:</font>
      <select name="DL2" size="1">
        <option value="">全部设备</option>
         <%Do while not RSequipname.EOF %> 
         <option value="<%=RSequipname("id")%>"><%=RSequipname("name")%> </option>
         <%RSequipname.movenext
         loop
        RSequipname.Close%>      </select></td>
    </tr>

    <tr>
      <td><font color="#0000FF">按设备规格:</font>
      <select name="DL3" size="1">
        <option value="">全部规格</option>
         <%Do while not RSequipspec.EOF %> 
         <option value="<%=RSequipspec("id")%>"><%=RSequipspec("name")%> </option>
         <%RSequipspec.movenext
         loop
        RSequipspec.Close%>      </select></td>
    </tr>

    <tr>
      <td><font color="#0000FF">按设备频率:</font>
      <select name="DL4" size="1">
        <option value="">全部频率</option>
         <%Do while not RSequipfreq.EOF %> 
         <option value="<%=RSequipfreq("id")%>"><%=RSequipfreq("name")%> </option>
         <%RSequipfreq.movenext
         loop
        RSequipfreq.Close%>      </select></td>
    </tr>
    <tr>
      <td><font color="#0000FF">按设备频段:</font>
      <select name="DL5" size="1">
        <option value="">全部频段</option>
         <%Do while not RSfreqseg.EOF %> 
         <option value="<%=RSfreqseg("id")%>"><%=RSfreqseg("name")%> </option>
         <%RSfreqseg.movenext
         loop
        RSfreqseg.Close%>      </select></td>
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
