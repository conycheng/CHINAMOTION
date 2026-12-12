<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("userlevel")="1" or Session("userlevel")="3" or Session("userlevel")="4" then
	Response.Redirect "no_sign.asp"
end if

set RS=conn.execute("select * from ess.allot where companyid='"&session("company")&"' and incharge is null and cancelflag is null order by billno desc")
set RScount=conn.execute("select count(billno) from ess.allot where companyid='"&session("company")&"' and incharge is null and cancelflag is null")
number=RScount(0)
if number<>"0" then
signdetail=Request.Form("R1")
if signdetail <> "" then
         session("signdetail")=signdetail
         Response.Redirect "sign_equip_allot_step2.asp"
end if

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>工程物资调拨单签名1</title>
</head>

<body>
<%else%>

<p><script Language="JavaScript"><!--
alert("没有需要签名的工程物资调拨单，请返回主页面!");
location.replace("introduce.asp");
//--></script> </p>
<%end if%>

<p align="center"><font size="4" color="#008000">分公司工程物资调拨单签名（一）</font></p>

<p align="center"><a href="introduce.asp">回到主页面</a></p>

<form method="POST" action="sign_equip_allot.asp" align="center">
  <div align="center"><center><table cellspacing=0 border="1" width="84%">
    <tr>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">申领表编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">信息部编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">日期</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">原规划安装地点</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">现规划安装地点</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">基站或设备撤消原因及去向</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司工程部负责人</font></td>
    </tr>
<% Do While Not RS.EOF%>
    <tr>
      <td align="center"><font size="2" color="#008040"><%=RS("billno")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=RS("infodeptno")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=session("companyname")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=RS("fixdate")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=FUT_GetEquipDetailFromID(RS("prestationid"),"station")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=FUT_GetEquipDetailFromID(RS("plnstationid"),"station")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=FUT_NullToSpace(RS("reason"))%> </font></td>
      <td align="center"><input type="radio" value="<%=RS("billno")%>" name="R1"></td>
    </tr>
<% 
 RS.MoveNext 
 Loop 
 RS.Close
%>
  </table>
  </center></div><div align="center"><center><p><input type="submit" value="选定"
  name="B1"></p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
