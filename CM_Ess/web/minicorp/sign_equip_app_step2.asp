<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("signdetail")="" then
	Response.Redirect "sign_equip_app.asp"
end if

set RS=conn.execute("select * from ess.equipapp where appealno='"&session("signdetail")&"'")
Set RSitem = Conn.Execute("select * from ess.equipappitem where appealno='"&session("signdetail")&"' and stockform='1'")
Set RSitem2 = Conn.Execute("select * from ess.equipappitem where appealno='"&session("signdetail")&"' and stockform='2'")

sign=Request.Form("T1")
if sign <> "" then
        conn.execute("update ess.equipapp set subssign='"&session("username")&"' where appealno='"&session("signdetail")&"'")
        succeedflag=1
end if

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>设备申领表签名2</title>
</head>

<body>
<%if succeedflag=1 then%>
<script Language="JavaScript"><!--
alert("成功签名设备申领表<%=session("signdetail")%>!");
location.replace("sign_equip_app.asp");
//--></script>
<%end if%>


<form method="POST" align="center" action="sign_equip_app_step2.asp">
  <div align="center"><center><h2>分公司设备申领表签名（二）</h2>
<p align="center"><a href="sign_equip_app.asp">返回申领表签名</a></p>
<p align="center"><a href="introduce.asp">返回主页面</a></p>
  <table cellspacing=0 border="1" width="100%" height="1">
    <tr>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">申领表编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">信息部编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">申领日期</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司名称</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">项目号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">是否备机</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">是否换机</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">填报人</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司工程部负责人</font></td>
    </tr>
    <tr align="center">
      <td align="center"><%=RS("appealno")%></td>
      <td align="center"><%=RS("infodeptno")%></td>
      <td align="center"><%=RS("appdate")%></td>
      <td align="center"><%=session("companyname")%></td>
      <td align="center"><%=RS("itemno")%></td>
      <td align="center"><%if RS("memo")="1" then%><%="是"%><%elseif RS("memo")="3" then%>借用<%else%><%="否"%><%end if%></td>
      <td align="center"><%if RS("instead")="1" then%><%="是"%><%else%><%="否"%><%end if%></td>
      <td align="center"><%=RS("reporter")%></td>
      <td align="center"><input type="text" name="T1" size="8" value="<%=session("username")%>"></td>
    </tr>
    <tr align="center">
      <td colspan="9" align="center" height="1"><input type="submit"
      value="确定签名" name="B1"></td>
    </tr>
  </table>
  </center></div>
</form>

<p align="center">申领设备</p>
<div align="center"><center>

<table cellspacing=0 border="1" width="100%">
  <tr>
    <td bgcolor="<%=Default_TitleBGColor%>"><p align="center"><font size="2">基站名</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><p align="center"><font size="2">设备名称</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><p align="center"><font size="2">设备规格</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><p align="center"><font size="2">设备频率</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><p align="center"><font size="2">设备频段</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><p align="center"><font size="2">单位</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><p align="center"><font size="2">数量</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><p align="center"><font size="2">费用类别</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><p align="center"><font size="2">备注</font></td>
  </tr>
<%Do while not RSitem.EOF	 %>
  <tr>
    <td><%=FUT_GetEquipDetailFromID(RSitem("stationid"),"station")%></td>
    <td><%=FUT_GetEquipDetailFromID(RSitem("equipname"),"equipname")%></td>
    <td><%=FUT_GetEquipDetailFromID(RSitem("equipspec"),"equipspec")%></td>
    <td><%=FUT_GetEquipDetailFromID(RSitem("equipfreq"),"freq")%></td>
    <td><%=FUT_GetEquipDetailFromID(RSitem("freqseg"),"freqseg")%></td>
    <td><%=FUT_NullToSpace(RSitem("unit"))%></td>
    <td><%=FUT_NullToSpace(RSitem("amount"))%></td>
    <td><%=FUT_NullToSpace(RSitem("coststyle"))%></td>
    <td><%=FUT_NullToSpace(RSitem("remarks"))%></td>
  </tr>
<%RSitem.movenext
loop
RSitem.close%>
</table>
</center></div>

<p align="center">自购设备</p>
<div align="center"><center>

<table cellspacing=0 border="1" width="100%">
  <tr>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">基站名</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备名称</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备规格</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">数量</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">单价</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">金额</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">备注</font></td>
  </tr>
<%Do while not RSitem2.EOF%>
  <tr>
    <td><%=FUT_GetEquipDetailFromID(RSitem2("stationid"),"station")%></td>
    <td><%=FUT_GetEquipDetailFromID(RSitem2("equipname"),"equipname")%></td>
    <td><%=FUT_GetEquipDetailFromID(RSitem2("equipspec"),"equipspec")%></td>
    <td><%=FUT_NullToSpace(RSitem2("amount"))%></td>
    <td><%=FUT_NullToSpace(RSitem2("price"))%></td>
    <td><%=FUT_NullToSpace(RSitem2("sum"))%></td>
    <td><%=FUT_NullToSpace(RSitem2("remarks"))%></td>
  </tr>
<%RSitem2.movenext
loop
RSitem2.close%>
</table>
</center></div>
<!--#include file="page_tailer.inc" -->
</body>
</html>
