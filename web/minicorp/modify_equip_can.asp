<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
detail=Request.Form("detail")
Set RSdetail = Conn.Execute("select stationid,equipname from ess.equipcanitem where billno='"&detail&"'")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>退库申请单修改1</title>
</head>

<body>

<h2 align="center"><%=session("companyname")%>分公司退库申请单修改（一）</h2>

<p align="center"><a href="introduce.asp">返回主页面</a></p>

<form action="modify_equip_can_step2.asp" method="post">
<input type="hidden" name="detail" value="<%=detail%>">
  <div align="center"><center>
  <table cellspacing=0 border="1">
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">基站名</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称*</font></td>
    </tr>
<%
strStation=FUT_ListEquipDetail(session("company"),"station")
strRS=FUT_ListEquipDetail("","equipname")
for i=1 to 18
	if not RSdetail.Eof then
		strStation1=Replace(strStation, "value="""&RSdetail("stationid")&"""", "value="""&RSdetail("stationid")&""" selected")
		strRS1=Replace(strRS, "value="""&RSdetail("equipname")&"""", "value="""&RSdetail("equipname")&""" selected")
		RSdetail.MoveNext
	else
		strStation1=strStation
		strRS1=strRS
	end if
%>
    <tr align="center">
      <td><%=i%>.<select name="DStation<%=i%>" size="1">
        <option></option>
	<%=strStation1%>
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
</form>

<table cellspacing=0 border="0" width="65%">
  <tr>
    <td width="100%"><p align="center"><font color="#0000FF"><strong>填 表 须 知</strong></font></td>
  </tr>
  <tr>
    <td width="100%">1.当申领设备超过18种，请另填一张预算清单。</td>
  </tr>
</table>
</center></div>
<!--#include file="page_tailer.inc" -->
</body>
</html>
