<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("signdetail")="" then
Response.Redirect " sign_equip_repeal.asp"
end if

set RS=conn.execute("select * from ess.repeal where billno='"&session("signdetail")&"'")
Set RSstation = Conn.Execute("select name from ess.station where id='"&RS("stationid")&"'")
Set RSitem = Conn.Execute("select * from ess.repealitem where billno='"&session("signdetail")&"'")

sign=Request.Form("T1")
if sign <> "" then
        conn.execute("update ess.repeal set incharge='"&sign&"' where billno='"&session("signdetail")&"'")
        succeedflag=1
end if

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>设备撤消申请单签名2</title>
</head>

<body>
<%if succeedflag=1 then%>
<script Language="JavaScript"><!--
alert("成功签名设备撤消申请单<%=session("signdetail")%>!");
location.replace("sign_equip_repeal.asp");
//--></script>
<%end if%>


<form method="POST" align="center" action="sign_equip_repeal_step2.asp"
name="FrontPage_Form2">
  <div align="center"><center><h3>分公司设备撤消申请单签名（二）</h3>
  <p><a href="sign_equip_repeal.asp">返回撤消申请单签名</a></p>
  <p><a href="introduce.asp">返回主页面</a></p>
  <table cellspacing=0 border="1" width="87%">
    <tr>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">单据编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">信息部编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司名称</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">基站名称</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">申领日期</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">基站或设备撤消原因及去向 </font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">工程部负责人签名</font></td>
    </tr>
    <tr align="center">
      <td align="center"><%=RS("billno")%></td>
      <td align="center"><%=RS("infodeptno")%></td>
      <td align="center"><%=session("companyname")%></td>
      <td align="center"><%=RSstation(0)%></td>
      <td align="center"><%=RS("dealdate")%></td>
      <td align="center"><%=RS("reason")%></td>
      <td align="center"><input type="text" name="T1" size="8" value="<%=session("username")%>"></td>
    </tr>
    <tr align="center">
      <td width="100%" colspan="8" align="center"><input type="submit" value="确定"
      name="B1"></td>
    </tr>
  </table>
  </center></div>
</form>

<p align="center">　</p>
<div align="center"><center>

<table cellspacing=0 border="1" width="87%" bordercolor="#808080">
  <tr>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">单据编号</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备编号</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备名称</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">规格型号</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">频率</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">频段</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">备注</font></td>
  </tr>
<%Do while not RSitem.EOF%>
  <tr>
    <td><%=RS("billno")%></td>
    <td><%=RSitem("equipno")%></td>
    <td><%=FUT_GetEquipDetail(RSitem("equipno"),"equipname")%></td>
    <td><%=FUT_GetEquipDetail(RSitem("equipno"),"equipspec")%></td>
    <td><%=FUT_GetEquipDetail(RSitem("equipno"),"freq")%></td>
    <td><%=FUT_GetEquipDetail(RSitem("equipno"),"freqseg")%></td>
    <td><%=FUT_NullToSpace(RSitem("remarks"))%></td>
  </tr>
<%RSitem.movenext
loop
RSitem.close%>
</table>
</center></div>

<!--#include file="page_tailer.inc" -->
</body>
</html>
