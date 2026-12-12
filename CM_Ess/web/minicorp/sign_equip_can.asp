<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("userlevel")="1" or Session("userlevel")="3" or Session("userlevel")="4"then
	Response.Redirect "no_sign.asp"
end if

set RS=conn.execute("select * from ess.equipcan where companyid='"&session("company")&"' and subssign is null and cancelflag is null  order by billno desc")
set RScount=conn.execute("select count(billno) from ess.equipcan where companyid='"&session("company")&"' and subssign is null and cancelflag is null")
number=RScount(0)
if number<>"0" then
signdetail=Request.Form("R1")
if signdetail <> "" then
         session("signdetail")=signdetail
         Response.Redirect "sign_equip_can_step2.asp"
end if

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>退库申请单签名1</title>
</head>

<body>
<%else%>

<p><script Language="JavaScript"><!--
alert("没有需要签名的退库申请单，请返回主页面!");
location.replace("introduce.asp");
//--></script> </p>
<%end if%>

<form method="POST" align="center" action="sign_equip_can.asp">
  <div align="center"><center><h2><%=session("companyname")%>分公司退库申请单签名（一）</h2>
  <p><a href="introduce.asp">返回主页面</a></p>
  <table cellspacing=0 border="1" width="100%" height="51">
    <tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">退库单编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">分公司</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">退库类型</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">申请日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">退库日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">填报人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">分公司工程部签名</font></td>
    </tr>
<% Do While Not RS.EOF %>
    <tr align="center">
      <td align="center"><%=FUT_NullToSpace(RS("billno"))%></td>
      <td align="center"><%=session("companyname")%></td>
      <td align="center"><%if RS("inclass")=2 then%>分公司好设备退库<%elseif RS("inclass")=3 then%>分公司维修好设备退库<%elseif RS("inclass")=4 then%>分公司待维修设备退库<%elseif RS("inclass")=5 then%>分公司报废设备退库<%end if%></td>
      <td align="center"><%=FUT_NullToSpace(RS("candate"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("indate"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("reporter"))%></td>
      <td align="center"><input type="radio" name="R1"value="<% = RS(0) %>"></td>
      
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
