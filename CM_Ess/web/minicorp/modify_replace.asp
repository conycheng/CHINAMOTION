<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("userlevel")<>"2" then
	Response.Redirect "introduce.asp"
else

set RS=conn.execute("Select logname,code,name from ess.company_user where userlevel='0' and company='"&session("company")&"'")
   
if not RS.EOF then
	re_userlog=Request.Form("T1")
	re_username=Request.Form("T2")
	re_passwd=Request.Form("T3")
	pre_userlog=RS("logname")
	pre_passwd=RS("code")
	pre_username=RS("name")

	if re_userlog <> "" and re_username <> "" and re_passwd <> "" then
		sqlstr="Update ess.company_user set code='"&re_passwd&"',logname='"&re_userlog&"',name='"&re_username&"' where userlevel='"&0&"' and company='"&session("company")&"'"
		Conn.Execute(sqlstr)
		replace_flag=1
	end if
else
	Conn.Execute("insert into ess.company_user(userlevel,company,code,logname,name) values('0','"&session("company")&"','1234','replace','代')")
end if
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>工程部负责人指定代签人</title>
</head>

<body background="backgd.jpg">

<p align="left"><img src="logo1.gif" alt="logo1.gif (100509 bytes)" WIDTH="68" HEIGHT="43"><font size="4" color="#008000">&nbsp; <img src="logo2.gif" alt="logo2.gif (84334 bytes)" WIDTH="179" HEIGHT="41"></font></p>

<h2 align="center">工程部负责人指定代签名人</h2>

<p>　</p>
<%if replace_flag="1" then%>
<script Language="JavaScript"><!--
alert("密码修改成功，代你签名的是<%=re_username%>!");
location.replace("introduce.asp");
//--></script>
<%end if%>


<form method="POST" action="modify_replace.asp" align="center">
  <div align="center"><center><table cellspacing=0 border="0" width="43%" cellspacing="0" cellpadding="0">
    <tr>
      <td width="50%"><div align="right"><p><font color="#008080">公司名：</font></td>
      <td width="50%" align="center"><div align="center"><center><p><%=session("companyname")%></td>
    </tr>
    <tr align="center">
      <td width="50%"><div align="right"><p><font color="#008080">指定工号：</font></td>
      <td width="50%" align="center"><div align="center"><center><p><input type="text" name="T1" size="10" value="<%=pre_userlog%>" style="color: rgb(0,0,255)" maxlength="20"></td>
    </tr>
    <tr align="center">
      <td width="50%"><div align="right"><p><font color="#008080">代签人中文名字：</font></td>
      <td width="50%" align="center"><div align="center"><center><p><input type="text" name="T2" size="10" value="<%=pre_username%>" style="color: rgb(0,0,255)" maxlength="20"></td>
    </tr>
    <tr align="center">
      <td width="50%"><div align="right"><p><font color="#008080">设定密码：</font></td>
      <td width="50%" align="center"><input type="password" name="T3" size="10" value="<%=pre_passwd%>" maxlength="8" style="color: rgb(0,0,255)"></td>
    </tr>
  </table>
  </center></div><div align="center"><center><p><input type="submit" value="确定" name="B1">&nbsp; <input type="reset" value="重设" name="B2"></p>
  </center></div>
</form>

<p align="center">　</p>
<div align="center"><center>

<table cellspacing=0 border="0" width="65%" cellspacing="0" cellpadding="0">
  <tr>
    <td width="100%">1.被指定的代签名人可以行使分公司工程部负责人的签名权。</td>
  </tr>
  <tr>
    <td width="100%">2.请在代签人中文名字后加上“代”字。</td>
  </tr>
  <tr>
    <td width="100%">3.若工程部负责人收回代签名人的签名权，请及时修改密码和工号。</td>
  </tr>
  <tr>
    <td width="100%">4.密码不超过8位。</td>
  </tr>
</table>
</center></div>
<%end if%>
<!--#include file="page_tailer.inc" -->
</body>
</html>
