<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("userlevel")="1" or Session("userlevel")="3" or Session("userlevel")="4"then
	Response.Redirect "no_sign.asp"
end if

set RS=conn.execute("select * from ess.equipapp where companyid='"&session("company")&"' and subssign is null and cancelflag is null  order by appealno desc")
set RScount=conn.execute("select count(appealno) from ess.equipapp where companyid='"&session("company")&"' and subssign is null and cancelflag is null")
number=RScount(0)
if number<>"0" then
signdetail=Request.Form("R1")
if signdetail <> "" then
         session("signdetail")=signdetail
         Response.Redirect "sign_equip_app_step2.asp"
end if

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>设备申领表签名1</title>
</head>

<body>
<%else%>

<p><script Language="JavaScript"><!--
alert("没有需要签名的设备申领表，请返回主页面!");
location.replace("introduce.asp");
//--></script> </p>
<%end if%>

<form method="POST" align="center" action="sign_equip_app.asp">
  <div align="center"><center><h2><%=session("companyname")%>分公司设备申领表签名（一）</h2>
  <p><a href="introduce.asp">返回主页面</a></p>
  <table cellspacing=0 border="1" width="100%" height="51">
    <tr>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">申领表编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">信息部编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">申领日期</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司名称</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">项目号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">填报人</font></td>
      <td bgcolor="#FFFF00" align="center"><font size="2">分公司工程部负责人签名</font></td>
    </tr>
<% Do While Not RS.EOF %>
    <tr align="center">
      <td align="center"><%=FUT_NullToSpace(RS("appealno"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("infodeptno"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("appdate"))%></td>
      <td align="center"><%=session("companyname")%></td>
      <td align="center"><%=FUT_NullToSpace(RS("itemno"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("reporter"))%></td>
      <td align="center"><input type="radio" value="<%=RS("appealno")%>" name="R1"></td>
    </tr>
<% 
 RS.MoveNext 
 Loop 
 RS.Close
%>
    <tr>
      <td width="100%" colspan="7" align="center" height="1"><input type="submit" value="选定" name="B1"></td>
    </tr>
  </table>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
