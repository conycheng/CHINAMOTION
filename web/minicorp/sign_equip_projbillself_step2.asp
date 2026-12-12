<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("signdetail")="" then
Response.Redirect " sign_equip_projbill.asp"
end if

set RS=conn.execute("select * from ess.projbillself where billno='"&session("signdetail")&"'")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>自购设备完工清单签名2</title>
</head>

<body>
<font color="#008000" size="4">

<p align="center">自购设备完工清单签名(二)</font></p>

<p align="center"><a href="sign_equip_projbillself.asp">返回自购设备完工单签名</a></p>

<p align="center"><a href="introduce.asp">回到主页面</a></p>

<p>　</p>

<form method="POST" action="sign_equip_projbillself_step3.asp">
  <div align="center"><center><table cellspacing=0 border="1" width="80%">
    <tr>
      <td width="20%" align="center" bgcolor="<%=Default_TitleBGColor%>" bordercolor="#808080"><font size="2">单据编号</font></td>
      <td width="20%" align="center" bgcolor="<%=Default_TitleBGColor%>" bordercolor="#808080"><font size="2">填表人</font></td>
      <td width="20%" align="center" bgcolor="<%=Default_TitleBGColor%>" bordercolor="#808080"><font size="2">分公司工程经理</font></td>
      <td width="20%" align="center" bgcolor="<%=Default_TitleBGColor%>" bordercolor="#808080"><font size="2">分公司财务经理</font></td>
    </tr>
    <tr>
      <td width="20%" align="center"><font size="2" color="#008040"><%=session("signdetail")%></font></td>
      <td width="20%" align="center"><font size="2" color="#008040"><%=RS("dealwith")%></font></td>
<%if Session("userlevel")="2" or Session("userlevel")="0" then%>
      <td width="20%"><div align="center"><center><p><input type="text" name="T1" size="10" value="<%=session("username")%>"></td>
<%else%>
      <td width="20%" align="center"><%end if%>
<%if Session("userlevel")="3" then%>
</td>
      <td width="20%" align="center"><div align="center"><center><p><input type="text" name="T2" size="10" value="<%=session("username")%>"></td>
<%end if%>
    </tr>
  </table>
  </center></div><div align="center"><center><p>　</p>
  </center></div><div align="center"><center><table cellspacing=0 border="1" width="100%" bordercolor="#808080">
    <tr>
      <td width="12%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">单据编号</font></td>
      <td width="12%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备名称</font></td>
      <td width="12%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备规格</font></td>
      <td width="12%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">数量</font></td>
      <td width="13%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">单价</font></td>
      <td width="13%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">金额</font></td>
      <td width="13%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">出厂编号</font></td>
      <td width="13%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">机身序列号</font></td>
    </tr>
<%Set RSdetail = Conn.Execute("select * from ess.projbillselfitem where billno='"&session("signdetail")&"'")
Do While Not RSdetail.EOF 
Set RSequipname = Conn.Execute("select name from ess.equipname where id='"&RSdetail("equipname")&"'")
Set RSequipspec = Conn.Execute("select name from ess.equipspec where id='"&RSdetail("equipspec")&"'")
%>    <tr>
      <td width="12%" align="center"><font size="2" color="#008040"><%=session("signdetail")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008040"><%=RSequipname(0)%></font></td>
      <td width="12%" align="center"><font size="2" color="#008040"><%=RSequipspec(0)%></font></td>
      <td width="12%" align="center"><font size="2" color="#008040"><%=RSdetail("amount")%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RSdetail("price")%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RSdetail("sum")%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RSdetail("outno")%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RSdetail("seriesno")%></font></td>
    </tr>
<% 
 RSdetail.MoveNext 
 Loop 
 RSdetail.Close
%>
  </table>
  <p><input type="submit" value="确定签名" name="B1"> </p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
