<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
select case Request.QueryString("rang")
	case "main"
		equiptype="0"
		resultfile="query_storage_step2.asp"
		queryname="总公司主要设备库存"
	case "reserve_other"
		equiptype="1"
		resultfile="query_storage_step2.asp"
		queryname="总公司辅材低耗库存"
end select

set RS=conn.execute("select id,name from ess.equipname where type='"&equiptype&"'")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>查询<%=queryname%></title>
</head>

<body background="backgd.jpg">

<p><img src="logo1.gif" alt="logo1.gif (100509 bytes)" WIDTH="68" HEIGHT="43">&nbsp; <img
src="logo2.gif" alt="logo2.gif (84334 bytes)" WIDTH="179" HEIGHT="41"></p>

<p>　</p>
<h1 align="center">查询<%=queryname%></h1>
<p>　</p>

<form method="POST" action="<%=resultfile%>" align="center">
<input type="hidden" name="queryname" value="<%=queryname%>">
<input type="hidden" name="rang" value="<%=Request.QueryString("rang")%>">
  <div align="center"><center><table cellspacing=0 border="0" width="50%" cellspacing="0" cellpadding="0">
    <tr>
      <td width="50%"><div align="right"><p><font color="#0000FF"><strong>请选择查询设备名称：</strong></font></td>
      <td width="50%"><div align="left"><p>　<select name="D1" size="1"
      style="color: rgb(0,128,0)">
<%Do while not RS.EOF	 %>        <option value="<%=RS("id")%>"><%=RS("name")%> </option>
<%RS.movenext%><%loop%>      </select></td>
    </tr>
  </table>
  </center></div><div align="center"><center><p><input type="submit" value="确定"
  name="B1"></p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
