<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("signdetail")="" then
Response.Redirect " sign_equip_scrap.asp"
end if

set RS=conn.execute("select * from ess.scrap where billno='"&session("signdetail")&"'")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>设备报损申请表签名2 </title>
</head>

<body>

<h3 align="center">设备报损申请表签名（二）</h3>

<p align="center"><a href="sign_equip_scrap.asp">返回报损申领表签名</a></p>

<form method="POST" action="sign_equip_scrap_step3.asp" name="FrontPage_Form2">
  <div align="center"><center><table cellspacing=0 border="1" width="66%" bordercolor="#808080">
    <tr>
      <td width="25%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">单据编号</font></td>
      <td width="25%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">经手人</font></td>
      <td width="25%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">工程部负责人</font></td>
      <td width="25%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司总经理</font></td>
    </tr>
    <tr>
      <td width="25%"><font size="2" color="#008040"><%=session("signdetail")%></font></td>
      <td width="25%"><font size="2" color="#008040"><%=RS("handle")%></font></td>
<%if Session("userlevel")="2" or Session("userlevel")="0" then%>
      <td width="25%"><div align="center"><center><p><input type="text" name="T1" size="10"
      value="<%=session("username")%>"></td>
<%else%>
      <td width="25%" align="center"><div align="center"><%end if%>
<%if Session("userlevel")="4" then%>
</div></td>
      <td width="25%" align="center"><div align="center"><center><p><input type="text" name="T2"
      size="10" value="<%=session("username")%>"></td>
<%end if%>
    </tr>
  </table>
<p><input type="submit" value="确定签名" name="B1" onsubmit="hahaha=1"></p>
      </center></div>
  </dl>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
