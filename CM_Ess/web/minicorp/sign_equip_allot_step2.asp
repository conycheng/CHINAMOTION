<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("signdetail")="" then
Response.Redirect "sign_equip_allot.asp"
end if

set RS=conn.execute("select * from ess.allot where billno='"&session("signdetail")&"'")
Set RSitem = Conn.Execute("select * from ess.allotitem where billno='"&session("signdetail")&"'")

sign=Request.Form("T1")
if sign <> "" then
        conn.execute("update ess.allot set incharge='"&session("username")&"' where billno='"&session("signdetail")&"'")
        succeedflag=1
end if

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>工程物资调拨单签名2</title>
</head>

<body>
<%if succeedflag=1 then%>
<script Language="JavaScript"><!--
alert("成功签名工程预算清单<%=session("signdetail")%>!");
location.replace("sign_equip_allot.asp");
//--></script>
<%end if%>


<p align="center"><font size="4" color="#008000">分公司工程物资调拨单签名（二）</font></p>

<p align="center"><a href="sign_equip_allot.asp">返回调拨单签名</a></p>

<p align="center"><a href="introduce.asp">返回主页面</a></p>

<form method="POST" action="sign_equip_allot_step2.asp" align="center">
  <div align="center"><center><table cellspacing=0 border="1" width="84%">
    <tr>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">调拨单编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">信息部编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">日期</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">原规划安装地点</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">现规划安装地点</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">基站或设备撤消原因及去向</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司工程部负责人</font></td>
    </tr>
    <tr>
      <td align="center"><font size="2" color="#008040"><%=RS("billno")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=RS("infodeptno")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=session("companyname")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=RS("fixdate")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=FUT_GetEquipDetailFromID(RS("prestationid"),"station")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=FUT_GetEquipDetailFromID(RS("plnstationid"),"station")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=FUT_NullToSpace(RS("reason"))%> </font></td>
      <td align="center"><input type="text" name="T1" size="10"
      value="<%=session("username")%>"></td>
    </tr>
  </table>
  </center></div><div align="center"><center><p><input type="submit" value="确定签名"
  name="B1"></p>
  </center></div>
</form>
<div align="center"><center>

<table cellspacing=0 border="1" width="83%">
  <tr>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">调拨单编号</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备编号</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备名称</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备规格型号</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">备注</font></td>
  </tr>
<%Do while not RSitem.EOF	 
Set RSequipname = Conn.Execute("select name from ess.equipname where id='"&RSitem("equipname")&"'")
Set RSequipspec = Conn.Execute("select name from ess.equipspec where id='"&RSitem("equipspec")&"'")
%>
  <tr>
    <td align="center"><font size="2" color="#008040"><%=session("signdetail")%></font></td>
    <td align="center"><font size="2" color="#008040"><%=RSitem("equipno")%></font></td>
    <td align="center"><font size="2" color="#008040"><%=RSequipname(0)%></font></td>
    <td align="center"><font size="2" color="#008040"><%=RSequipspec(0)%></font></td>
    <td align="center"><font size="2" color="#008040"><%=RSitem("remarks")%></font></td>
  </tr>
<%RSitem.movenext
loop
RSitem.close%>
</table>
</center></div>
<!--#include file="page_tailer.inc" -->
</body>
</html>
