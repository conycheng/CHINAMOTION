<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("signdetail")="" then
Response.Redirect " sign_equip_projbill.asp"
end if

set RS=conn.execute("select * from ess.projbill where billno='"&session("signdetail")&"'")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>完工清单签名2</title>
</head>

<body>

<h3 align="center">完工清单签名（二）</h3>

<p align="center"><a href="sign_equip_projbill.asp">返回完工清单签名</a></p>

<p align="center"><a href="introduce.asp">返回主页面</a></p>

<form method="POST" action="sign_equip_projbill_step3.asp">
  <div align="center"><center><table cellspacing=0 border="1" width="100%">
    <tr>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">完工单编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">填表人</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司工程部负责人</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司财务部负责人</font></td>
    </tr>
    <tr>
      <td align="center"><%=session("signdetail")%></td>
      <td align="center"><%=RS("dealwith")%></td>
<%if Session("userlevel")="2" or Session("userlevel")="0" then%>
      <td align="center"><div align="center"><center><p><input type="text" name="T1" size="10"
      value="<%=session("username")%>"></td>
<%else%>
	<td align="center">&nbsp;
<%end if%>
<%if Session("userlevel")="3" then%>
</td>
      <td align="center"><input type="text" name="T2" size="10" value="<%=session("username")%>"></td>
<%else%>
	<td align="center">&nbsp;</td>
<%end if%>
    </tr>
  </table>
  </center></div><div align="center"><center><p><input type="submit" value="确定签名"
  name="B1"></p>
  </center></div>
</form>
<div align="center"><center>

<table cellspacing=0 border="1" width="100%" bordercolor="#808080">
  <tr>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">完工单编号</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备规格</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备编号</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">出库单号</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">安装频率</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">其他指标</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">单价</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">金额</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">备注</font></td>
  </tr>
<%Set RSdetail = Conn.Execute("select * from ess.projbillitem where billno='"&session("signdetail")&"'")
Do While Not RSdetail.EOF%>
  <tr>
    <td align="center"><%=RSdetail("billno")%></td>
    <td align="center"><%=FUT_GetEquipDetail(RSdetail("equipno"),"equipname")%></td>
    <td align="center"><%=FUT_GetEquipDetail(RSdetail("equipno"),"equipspec")%></td>
    <td align="center"><%=FUT_NullToSpace(RSdetail("equipno"))%></td>
    <td align="center"><%=FUT_NullToSpace(RSdetail("outbillno"))%></td>
    <td align="center"><%=FUT_GetEquipDetailFromID(RSdetail("frequency"),"freq")%></td>
    <td align="center"><%=FUT_NullToSpace(RSdetail("otherindex"))%></td>
    <td align="center"><%=FUT_NullToSpace(RSdetail("price"))%></td>
    <td align="center"><%=FUT_NullToSpace(RSdetail("amntmoney"))%></td>
    <td align="center"><%=FUT_NullToSpace(RSdetail("remarks"))%></td>
  </tr>
<% 
 RSdetail.MoveNext 
 Loop 
 RSdetail.Close
%>
</table>
</center></div>
<!--#include file="page_tailer.inc" -->
</body>
</html>
