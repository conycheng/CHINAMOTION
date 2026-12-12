<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
Session("help_bool")=request.form("D0")
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>设备申领表录入1</title>
</head>

<body>

<h2 align="center"><%=session("companyname")%>分公司设备申领表录入（一）</h2>

<p align="center"><a href="introduce.asp">返回主页面</a></p>

<form action="equip_app_step2.asp" method="post">
  <div align="center"><center><p><font color="#008000">分公司申领设备部分</font></p>
  <table cellspacing=0 border="1">
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">基站名</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称*</font></td>
    </tr>
<%
strStation=FUT_ListEquipDetail(session("company"),"station")
if Session("help_bool")= 1 then 
   strRS1=FUT_ListEquipDetail("1","equipname")
else
   strRS1=FUT_ListEquipDetail("0","equipname")
end if
for i=1 to 18
%>
    <tr align="center">
      <td><%=i%>.<select name="DStation<%=i%>" size="1">
        <option></option>
	<%=strStation%>
      </select></td>
      <td><select name="DEquip<%=i%>" size="1">
        <option></option>
	<%=strRS1%>
      </select></td>
    </tr>
<%next%>
  </table>
  <p>　</p>
  <table cellspacing=0 border=0 width=200>
    <tr>
      <td align="center"><input type="submit" value="确定" name="B1"></td>
      <td align="center"><input type="reset" value="重选" name="B2"></td>
    </tr>
  </table>
  <p><font color="#008000">分公司自购设备部分</font></p>
  <table cellspacing=0 border="1">
    <tr>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">基站名</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备名称*</font></td>
    </tr>
<%for i=1 to 10 %>
    <tr>
      <td><%=i%>.<select name="DSelfStation<%=i%>" size="1">
        <option></option>
	<%=strStation%>
      </select></td>
      <td><select name="DSelfEquip<%=i%>" size="1">
        <option></option>
	<%=strRS1%>
      </select></td>
    </tr>
<%next%>
  </table>
</form>

<table cellspacing=0 border="0" width="65%">
  <tr>
    <td width="100%"><p align="center"><font color="#0000FF"><strong>填 表 须 知</strong></font></td>
  </tr>
  <tr>
    <td width="100%">1.当申领设备超过18种或自购设备超过10种时，请另填一张预算清单。</td>
  </tr>
</table>
</center></div>
<!--#include file="page_tailer.inc" -->
</body>
</html>
