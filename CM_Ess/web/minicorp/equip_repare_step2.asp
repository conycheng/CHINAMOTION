<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
session("equipno")=Request.form("T1")
if session("equipno") = ""	then
Response.Redirect " equip_repare.asp"
end if
set RSno=conn.execute("select lpad(max(billno)+1,8,'0') from ess.maintain")
set RSnocount=conn.execute("select count(billno) from ess.maintain")
bool_val = RSnocount(0)
if Clng(bool_val)=0 then
	billnum="00000001"
else
	billnum=RSno(0)
end if
session("billno")=billnum
Set RStrueflag=Conn.Execute("select companyid from ess.equipment where id='"&session("equipno")&"' ")
if not RStrueflag.EOF then
	if RStrueflag(0)=session("company") then
		trueflag=1
      		Set RSequip=Conn.Execute("select equipname,equipspec,stationid,seriesno,outno,freqseg,equipfreq from ess.equipment where id='"&session("equipno")&"' ")
      		session("stationid")=RSequip("stationid")
      		session("equipname")=RSequip("equipname")
      		session("equipspec")=RSequip("equipspec")
		session("equipfreq")=RSequip("equipfreq")
      		session("freqseg")=RSequip("freqseg")
      		session("seriesno")=RSequip("seriesno")
      		session("outno")=RSequip("outno")
	else
		trueflag=2
	end if
else
	trueflag=0
end if
'mdlesum=0
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>设备报修单录入2</title>
</head>

<body>

<h2 align="center">设备报修单录入（二）</h2>
<%if trueflag=0 then%>

<p align="center"><script Language="JavaScript"><!--
alert("报修设备编号<%=session("equipno")%>不正确，无此设备记录,\n请重新填写或与总公司联系!");
location.replace("equip_repare.asp");
//--></script> </p>
<%end if%>
<%if trueflag=2 then%>

<p align="center"><script Language="JavaScript"><!--
alert("设备编号为<%=session("equipno")%>的设备不在<%=session("companyname")%>公司,\n请重新填写设备编号或与总公司联系!");
location.replace("equip_repare.asp");
//--></script> </p>
<%end if%>
<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{

if (theForm.T2.value == "")

  {
    alert("请输入设备故障日期，如：19990101!");
    theForm.T2.focus();
    return(false);
  }
 return (true);
}
// --></script>


<form method="POST" action="equip_repare_step3.asp"
onsubmit="return FrontPage_Form1_Validator(this)" name="FrontPage_Form1">
  <table cellspacing=0 border="1" width="100%">
    <tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修单编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修设备编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修设备名称</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备规格型号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">送修公司</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修日期</font></td>
    </tr>
    <tr>
      <td><div align="center"><center><p><font size="2"><%=billnum%></font></td>
      <td align="center"><div align="center"><center><p><font size="2"><%=session("equipno")%></font></td>
      <td align="center"><div align="center"><center><p><font size="2"><%=FUT_GetEquipDetailFromID(RSequip("equipname"), "equipname")%></font></td>
      <td align="center"><div align="center"><center><p><font size="2"><%=FUT_GetEquipDetailFromID(RSequip("equipspec"), "equipspec")%></font></td>
      <td align="center"><div align="center"><center><p><font size="2"><%=session("companyname")%></font></td>
      <td align="center"><div align="center"><center><p><font size="2"><%=session("username")%></font></td>
      <td align="center"><div align="center"><center><p><font size="2"><%=session("today")%></font></td>
    </tr>
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">故障地点(基站)</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">开始使用日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">故障日期*</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备频率</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备频段</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">出厂编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">机身序列号</font></td>
    </tr>
    <tr>
      <td align="center"><%=FUT_GetEquipDetailFromID(RSequip("stationid"), "station")%></td>
      <td align="center"><input type="text" name="T1" size="8" maxlength="8"></td>
      <td align="center"><input type="text" name="T2" size="8" maxlength="8"></td>
      <td align="center"><%=FUT_GetEquipDetailFromID(session("equipfreq"), "freq")%></td>
      <td align="center"><%=FUT_GetEquipDetailFromID(session("freqseg"), "freqseg")%></td>
      <td align="center"><%=FUT_NullToSpace(session("outno"))%></td>
      <td align="center"><%=FUT_NullToSpace(session("seriesno"))%></td>
    </tr>
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><div align="center"><center><p><font
      size="2">工程部负责人</font></td>
      <td width="86%" colspan="6" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">故障简述</font></td>
    </tr>
    <tr align="center">
      <td><%if session("userlevel")="2" then%>
<p><input type="text" name="T7" size="8" maxlength="8"
      value="<%=session("username")%>"><%else%>&nbsp;<%end if%></td>
      <td width="86%" colspan="6"><input type="text" name="T6" size="80" maxlength="200"></td>
    </tr>
  </table>
<div align="center"><center><p><input type="submit" value="确定"
  name="B1">&nbsp; <input type="reset" value="重填" name="B2"> </p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
