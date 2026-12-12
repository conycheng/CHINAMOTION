<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
set RSstation=conn.execute("select id,name from ess.station where companyid='"&session("company")&"'")

    session("stationname")=Request.Form("selectstationname")
    if session("stationname")<>"" then
        session("stationallflag")=Request.Form("selectall")
        Response.Redirect "query_equip_repeal_step2.asp"
    end if
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>查询及删除设备撤消申请单1</title>
</head>

<body>

<h2 align="center">查询及删除设备撤消申请单（一）</h2>

<p align="center"><a href="introduce.asp">回到主页面</a></p>

<form action="query_equip_repeal.asp" method="post" name="FrontPage_Form1">
  <div align="center"><center><table cellspacing=0 border="0" width="340" cellspacing="5" cellpadding="0">
    <tr>
      <td width="121"><div align="center"><center><p>查询公司：</td>
      <td width="253" align="center"><div align="center"><center><p><%=session("companyname")%>公司</td>
    </tr>
    <tr align="center">
      <td width="121"></td>
    </tr>
    <tr align="center">
      <td width="121"><div align="center"><center><p>查询基站：</td>
      <td width="253" align="center"><select name="selectstationname" size="1">
<%Do while not RSstation.EOF%>        <option value="<%=RSstation(0)%>"><%=RSstation(1)%> </option>
<%RSstation.movenext%><%loop%>      </select></td>
    </tr>
    <tr align="center">
      <td width="121"></td>
      <td width="253"><div align="center"><center><p><input type="checkbox" name="selectall"
      value="ON">查询全部基站</td>
    </tr>
    <tr align="center">
      <td width="374" colspan="2">　<div align="center"><center><p><input type="submit"
      value="确定" name="B1"></td>
    </tr>
  </table>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
