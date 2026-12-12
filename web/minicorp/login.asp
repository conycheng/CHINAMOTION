<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
corpname=Request.Form("selectcorpname")
userid=Request.Form("userid")
passwdinput=Request.Form("passwdinput")

if userid <> ""	then
	set RS=conn.execute("Select company,logname,code,userlevel,name from ess.company_user where logname='"&userid&"' and company='"&corpname&"'")
	set RSdate=conn.execute("select to_char(sysdate,'yyyymmdd') from dual")  
	if not RS.EOF	then
		if RS("code")=passwdinput then
			Session("company")=corpname   
			Session("userid")=userid
			Session("username")=RS("name")
			Session("usercode")=RS("code")
			Session("userlevel")=RS("userlevel")
			Session("today")=RSdate(0)
			application("today")=RSdate(0)
			Session("companyname")=FUT_GetEquipDetailFromID(corpname, "company")
%>
<script language="javascript">
location.replace("introduce.asp");
</script>
<%
'			Response.Redirect "introduce.asp"
		else
			wrongflag=1
		end if
	else
		wrongflag=2
	end if
end if
%>

<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312">
<meta name="GENERATOR" content="Microsoft FrontPage 3.0">
<title>分公司登录窗</title>
</head>

<body bgcolor="#FFFFFF" background="backgd.jpg">

<p align="center"><script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{

  if (theForm.userid.value == "")
  {
    alert("请输入用户号!");
    theForm.userid.focus();
    return (false);
  }
  if (theForm.passwdinput.value == "")
  {
    alert("请输入密码!");
    theForm.passwdinput.focus();
    return (false);
  }

  return (true);
}
// --></script> </p>
<font face="宋体"><%if wrongflag=1 then%>


<p><script Language="JavaScript"><!--
alert("密码不正确，请输入正确密码!");
//--></script> <%end if%> <%if wrongflag=2 then%> <script Language="JavaScript"><!--
alert("此公司无此用户，请重新输入公司名与用户名!");
//--></script> <%end if%> <img
src="logo1.gif" alt="logo1.gif (100509 bytes)" WIDTH="68" HEIGHT="43">&nbsp; <img
src="logo2.gif" alt="logo2.gif (84334 bytes)" WIDTH="179" HEIGHT="41">&nbsp; </p>

<h1 align="center"><font color="#b650cf">Internet Engineering </font></h1>

<h1 align="center"><font color="#b650cf">Services </font></h1>

<p>　</p>

<form action="login.asp" method="post" onsubmit="return FrontPage_Form1_Validator(this)"
name="FrontPage_Form1">
  <div align="center"><div align="center"><center><table cellspacing=0 border="0" width="43%"
  cellpadding="0" cellspacing="0" height="73">
    <tr>
      <td width="100%" valign="middle" align="left" colspan="2" height="1"><div align="center"><center><p><%=msg%></td>
    </tr>
    <tr align="center">
      <td width="50%" valign="middle" align="left" height="24"><div align="right"><p><strong><font
      color="#FF8000">公司名</font>：</strong></td>
      <td width="50%" valign="top" height="24"><select name="selectcorpname" size="1">
<%=FUT_ListEquipDetail("", "company")%>
      </select></td>
    </tr>
    <tr align="center">
      <td width="50%" valign="middle" align="left" height="25"><div align="right"><p><strong><font
      color="#FF8000">用户名</font>：</strong></td>
      <td width="50%" valign="top" height="25"><input type="text" name="userid" size="13"
      maxlength="20" style="color: rgb(0,0,255)"></td>
    </tr>
    <tr align="center">
      <td width="50%" valign="top" align="right" height="30"><div align="right"><p><strong><font
      color="#FF8000">密码</font>:</strong>&nbsp; </td>
      <td width="50%" valign="top" height="30"><input type="password" name="passwdinput"
      size="13" maxlength="8" style="color: rgb(0,0,255)"></td>
    </tr>
  </table>
  </center></div><div align="center"><center><p><input type="submit" value="确 认"
  name="B1"> </p>
  </center></div></div>
</form>

<p align="center"><!--润迅通讯发展公司开发部--> </p>
</font>

<p align="center">　</p>

<p align="center"><em><font face="宋体" size="2" color="#0000FF">authorityright by China 
Motion Corporate</font></em></p>

<p align="center"><em><font face="宋体" size="2" color="#0000FF">深圳润迅通信发展公司制作</font></em><font
color="#0000FF" face="宋体">.</font></p>
<!--#include file="page_tailer.inc" -->
</body>
</html>
