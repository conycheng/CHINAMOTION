<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
detail=Request.Form("detail")
Set RSdetail = Conn.Execute("select stationid,equipname from ess.equipappitem where appealno='"&detail&"' and stockform='1'")
Set RSdetail2 = Conn.Execute("select stationid,equipname from ess.equipappitem where appealno='"&detail&"' and stockform='2'")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>设备申领表修改1</title>
</head>

<body>

<h2 align="center"><%=session("companyname")%>分公司设备申领表修改（一）</h2>

<p align="center"><a href="introduce.asp">返回主页面</a></p>

<form action="modify_equip_app_step2.asp" method="post">
<input type="hidden" name="detail" value="<%=detail%>">
  <div align="center"><center><p><font color="#008000">分公司申领设备部分</font></p>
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
  <p><font color="#008000">分公司自购设备部分</font></p>
  <table cellspacing=0 border="1">
    <tr>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">基站名</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备名称*</font></td>
    </tr>
<%for i=1 to 10
	if not RSdetail2.Eof then
		strStation1=Replace(strStation, "value="""&RSdetail2("stationid")&"""", "value="""&RSdetail2("stationid")&""" selected")
		strRS1=Replace(strRS, "value="""&RSdetail2("equipname")&"""", "value="""&RSdetail2("equipname")&""" selected")
		RSdetail2.MoveNext
	else
		strStation1=strStation
		strRS1=strRS
	end if
%>
    <tr>
      <td><%=i%>.<select name="DSelfStation<%=i%>" size="1">
        <option></option>
	<%=strStation1%>
      </select></td>
      <td><select name="DSelfEquip<%=i%>" size="1">
        <option></option>
	<%=strRS1%>
      </select></td>
    </tr>
<%next
RSdetail.Close
RSdetail2.Close
%>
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
