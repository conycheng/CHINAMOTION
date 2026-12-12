<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%set RS=conn.execute("select name,id from ess.equipname order by id")%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>查询分公司设备情况5</title>
</head>

<body>

<p><img src="logo1.gif" alt="logo1.gif (100509 bytes)" WIDTH="68" HEIGHT="43"></p>

<h3 align="center"><%=session("companyname")%>公司所有设备列表</h3>

<p align="center"><a href="query_company_storage.asp">选择查询条件</a></p>

<p align="center"><a href="introduce.asp">返回主页面</a></p>

<form method="POST" action="query_company_storage_step6.asp">
  <center><table cellspacing=0 border="0" width="60%" cellpadding="0">
    <tr>
      <td align="right">查询详细资料</td>
      <td align="center">设备名称</td>
      <td>总数量</td>
    </tr>
<%
sum=0
Do While Not RS.EOF 
	set RScount=conn.execute(replace(session("sqlstr"), "*", "count(id)")&" and equipname='"&RS(1)&"'")
	if RScount(0)>0 then
		sum=sum+1
%>
    <tr>
      <td align="right"><input type="checkbox" name="C<%=sum%>" value="<%=RS(1)%>"></td>
      <td><%=RS(0)%></td>
      <td><%=RScount(0)%></td>
    </tr>
<%
	end if
	RScount.Close
	Set RScount=Nothing
	RS.MoveNext 
Loop 
RS.Close
Set RS=Nothing
session("num")=sum
%>
  </table>
  <p><input type="submit" value="确定" name="B1"></p>
  </center>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
