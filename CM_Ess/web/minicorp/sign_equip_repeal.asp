<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("userlevel")="1" or Session("userlevel")="3" or Session("userlevel")="4" then
	Response.Redirect "no_sign.asp"
end if

set RS=conn.execute("select * from ess.repeal where companyid='"&session("company")&"' and incharge is null and cancelflag is null order by billno desc")
set RScount=conn.execute("select count(billno) from ess.repeal where companyid='"&session("company")&"' and incharge is null and cancelflag is null")
number=RScount(0)
if number<>"0" then
signdetail=Request.Form("R1")
if signdetail <> "" then
         session("signdetail")=signdetail
         Response.Redirect "sign_equip_repeal_step2.asp"
end if

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>设备撤消申请单签名1</title>
</head>

<body>
<%else%>

<p><script Language="JavaScript"><!--
alert("没有需要签名的设备撤消申请单，请返回主页面!");
location.replace("introduce.asp");
//--></script> </p>
<%end if%>

<form method="POST" align="center" action="sign_equip_repeal.asp">
  <div align="center"><center><p><font size="4" color="#008000">分公司设备撤消申请单签名（一）</font></p>
  </center></div><div align="center"><center><p><a href="introduce.asp">返回主页面</a></p>
  </center></div><div align="center"><center><table cellspacing=0 border="1" width="87%"
  bordercolor="#808080" height="51">
    <tr>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">申请单编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">信息部编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司名称</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">基站名称</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">填表日期</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司工程部签名</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">基站或设备撤消原因及去向</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">签名</font></td>
    </tr>
<% Do While Not RS.EOF %>
    <tr align="center">
      <td align="center"><%=RS("billno")%></td>
      <td align="center"><%=RS("infodeptno")%></td>
      <td align="center"><%=session("companyname")%></td>
      <td align="center"><%=FUT_GetEquipDetailFromID(RS("stationid"),"station")%></td>
      <td align="center"><%=RS("dealdate")%></td>
      <td align="center">&nbsp;</td>
      <td align="center"><%=RS("reason")%></td>
      <td align="center"><input type="radio" value="<%=RS("billno")%>" name="R1"></td>
    </tr>
<% 
 RS.MoveNext 
 Loop 
 RS.Close
%>
    <tr align="center">
      <td colspan="8" align="center" height="1"><div align="center"><center><p><input
      type="submit" value="选定" name="B1"></td>
    </tr>
  </table>
  </center></div>
</form>

<!--#include file="page_tailer.inc" -->
</body>
</html>
