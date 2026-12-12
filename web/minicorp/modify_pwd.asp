<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
corpname=Request.Form("selectcorpname")
userid=Request.Form("userid")
passwdinput=Request.Form("passwdinput")
new_passwd=Request.Form("new_passwd")
set RS2=conn.execute("select id,name from ess.company")

if new_passwd<>"" then
	Set RS=conn.Execute("Select company,logname,code from ess.company_user where logname='"&userid&"' and company='"&corpname&"' ")
	if not RS.EOF then
		code=RS("code")
		if code=passwdinput then
			sqlstr="Update ess.company_user set code='"&new_passwd&"' where logname='"&userid&"' and company='"&corpname&"' "
			Conn.Execute(sqlstr)
			sqllogid="select sysdate from dual"
			Set RSLOGID=Conn.Execute(sqllogid)
			modifyflag=1
		else 
			modifyflag=2 
		end if 
	else 
		modifyflag=3 
	end if 
end if %>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<meta name="GENERATOR" content="Microsoft FrontPage 3.0">
<title>分公司登录系统：用户更改密码</title>
</head>

<body background="backgd.jpg">

<p><img src="logo1.gif" alt="logo1.gif (100509 bytes)" WIDTH="68" HEIGHT="43">&nbsp; <img
src="logo2.gif" alt="logo2.gif (84334 bytes)" WIDTH="179" HEIGHT="41"> <%if modifyflag=1 then%> </p>

<p><script Language="JavaScript"><!--
alert("密码修改成功!");
--></script> </p>
<%end if%>
<%if modifyflag=2 then%>

<p><script Language="JavaScript"><!--
alert("用户密码不正确!");
--></script> </p>
<% end if%>
<%if modifyflag=3 then%>

<p><script Language="JavaScript"><!--
alert("此公司无此用户!");
--></script> </p>
<%
end if
%>
<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{

    if (theForm.selectcorpname.value == "")
  {
    alert("请选择公司名");
    theForm.selectcorpname.focus();
    return (false);
  }

  if (theForm.userid.value == "")
  {
    alert("请输入用户号");
    theForm.userid.focus();
    return (false);
  }

  if (theForm.passwdinput.value == "")
  { 
    alert("请输入密码");
    theForm.passwdinput.focus();
    return (false);
  }

  if (theForm.new_passwd.value == "" )
  {
    alert("请输入新密码");
    theForm.new_passwd.focus();
    return (false);
  }

  if (theForm.new_passwd1.value == "")
  {
    alert("请再输入新密码");
    theForm.new_passwd1.focus();
    return (false);
  }
   if (theForm.new_passwd1.value != theForm.new_passwd.value )
  {
    alert("两次输入的新密码不一致,请重输!");
    theForm.new_passwd.focus();
    return (false);
  }
  


  return (true);
}
//--></script>


<p align="center">　</p>
<font face="'宋体">

<form action="modify_pwd.asp" method="POST"
onsubmit="return FrontPage_Form1_Validator(this)" name="FrontPage_Form1">
  <table cellspacing=0 width="731">
    <tr>
      <td width="727" align="center"><div align="center"><center><table cellspacing=0 border="0" width="100%">
        <tr>
          <td width="100%" valign="middle" align="right" colspan="2"><div align="center"><center><p></font><font
          face="'宋体" size="5" color="#0000FF"><strong>用户修改密码</strong></font><font
          face="'宋体"></p>
          </center></div><div align="center"><center><p></font><font face="'宋体" size="3"
          color="#0000FF">（密码必须为8位数以下，建议使用大小写字母及数字）</font></td>
        </tr>
        <tr align="center">
          <td width="50%" valign="middle" align="right"><strong><font color="#F8AD7C">公司名:</font></strong></td>
          <td width="52%" valign="middle" align="left"><select name="selectcorpname" size="1">
<%Do while not RS2.EOF	 %>            <option selected value="<%=RS2("id")%>"><%=RS2("name")%></option>
<%RS2.movenext%><%loop%>          </select></td>
        </tr>
        <tr align="center">
          <td width="50%" valign="middle" align="right"><strong><font color="#F8AD7C">用户名:</font></strong></td>
          <td width="52%" valign="middle" align="left"><input type="text" name="userid" size="13"
          maxlength="8"> </td>
        </tr>
        <tr align="center">
          <td width="50%" valign="middle" align="right"><strong><font color="#F8AD7C">密码:</font></strong></td>
          <td width="52%" valign="middle" align="left"><input type="password" name="passwdinput"
          size="13" maxlength="8"> </td>
        </tr>
        <tr align="center">
          <td width="50%" valign="middle" align="right"><strong><font color="#F8AD7C">输入新密码:</font></strong></td>
          <td width="52%" valign="middle" align="left"><input type="password" name="new_passwd"
          size="13" maxlength="8">&nbsp; </td>
        </tr>
        <tr align="center">
          <td width="50%" valign="middle" align="right"><strong><font color="#F8AD7C">再输入新密码:</font></strong></td>
          <td width="52%" valign="middle" align="left"><input type="password" name="new_passwd1"
          size="13" maxlength="8"></td>
        </tr>
      </table>
      </center></div></td>
    </tr>
    <tr align="center">
      <td width="727"><div align="center"><center><p><input type="submit" value="确  认"
      name="B1"> </td>
    </tr>
  </table>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
