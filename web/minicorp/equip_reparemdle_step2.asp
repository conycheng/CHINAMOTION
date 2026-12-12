<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
num=0
for i=1 to 10
	if Request.Form("T"&CStr(i))<>"" then
		num=num+1
		session("equipname"&CStr(num))=Request.form("T"&CStr(num))
	end if
next
if num=0 then
	Response.Redirect "equip_reparemdle.asp"
end if
set RSno=conn.execute("select lpad(max(billno)+1,8,'0') from ess.ModlChng")
set RSnocount=conn.execute("select count(billno) from ess.ModlChng")
bool_val = RSnocount(0)
if Clng(bool_val)=0 then
	billnum="00000001"
else
	billnum=RSno(0)
end if
session("billno")=billnum
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>模块报修单录入2</title>
</head>

<body>

<h2 align="center">模块报修单录入（二）</h2>

<form method="POST" action="equip_reparemdle_step3.asp">
<center><table cellspacing=0 border="1" width="750">
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>" colspan="2"><font size="2">模块报修单编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">送修公司</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">工程部负责人</font></td>
    </tr><tr>
      <td colspan="2"><div align="center"><center><p><font size="2"><%=billnum%></font></td>
      <td align="center"><font size="2"><%=session("companyname")%></font></td>
      <td align="center"><font size="2"><%=session("username")%></font></td>
      <td align="center"><font size="2"><%=session("today")%></font></td>
      <td align="center"><%if session("userlevel")="2" then%>
<p><input type="text" name="T7" size="8" maxlength="8" value="<%=session("username")%>"><%else%>&nbsp;<%end if%></td>
    </tr><tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">模块名称</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">规格型号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">频率</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">频段</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">产品序列号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">故障简述</font></td>
    </tr>
<%
set RSequipfreq=conn.execute("select id,freq from ess.equipfreq order by id")
for i=1 to num
	Set RSequipname = Conn.Execute("select name from ess.equipname where id='"&session("equipname"&CStr(i))&"'")
%>
	<tr>
      <td align="center"><font size="2"><%=RSequipname(0)%></font></td>
      <td><select name="Spec<%=i%>" size=1>
<%
	Set RSequipspec = Conn.Execute("select name,id from ess.equipspec where nameid='"&session("equipname"&CStr(i))&"' order by id")
	Do while not RSequipspec.eof
		%><option value="<%=RSequipspec("id")%>"><%=RSequipspec("name")%></option>
<%
		RSequipspec.MoveNext
	Loop
	RSequipSpec.Close%></td>
      <td><select name="Freq<%=i%>" size="1"><option value=""></option>
<%
	RSequipfreq.MoveFirst
	Do while not RSequipfreq.EOF%><option value="<%=RSequipfreq("id")%>"><%=RSequipfreq("freq")%> </option>
<%		RSequipfreq.movenext
	loop%>      </select></td>
      <td><select name="Seg<%=i%>" size="1"><option value=""></option>
<%
	set RSfreqseg=conn.execute("select id,name from ess.freqseg where equipname='"&session("equipname"&CStr(i))&"' order by id")
	Do while not RSfreqseg.EOF
		%><option value="<%=RSfreqseg("id")%>"><%=RSfreqseg("name")%> </option>
<%		RSfreqseg.movenext
	loop
	RSfreqseg.Close%></select></td>
      <td><input type="text" size=10 maxlength=20 name="Serial<%=i%>"></td>
      <td><input type="text" name="T6" size="30" maxlength="200"></td>
    </tr>
<%next%>
  </table></center>
<div align="center"><center><p><input type="submit" value="确定"
  name="B1">&nbsp; <input type="reset" value="重填" name="B2"> </p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
