<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
dim equipip(12),AllotNumber
AllotNumber=0
for i=1 to 12
	if Request.Form("D"&CStr(i))<>"" then
		AllotNumber=AllotNumber+1
		equipip(AllotNumber)=Request.Form("D"&CStr(i))
	        'Response.Write("select count(1) num from ess.equipment where id in (select id from equipment where status in ( select id  from ess.equipstatus where name <>'借用')) and id = '"&equipip(AllotNumber)&"' and companyid  = '"&session("company")&"'") 
	        set RSexist=conn.execute("select count(1) num from ess.equipment where id in (select id from equipment where status in ( select id  from ess.equipstatus where name <>'借用')) and id = '"&equipip(AllotNumber)&"' and companyid  = '"&session("company")&"'") 
                bool_val = RSexist("num")
		if Clng(bool_val) = 0 then 
                     Response.Write("<p align=center>")
		     Response.Write("第")
		     Response.Write(i)
		     Response.Write("行没有当前编号")
		     Response.Write(equipip(AllotNumber))
		     Response.Write("的设备！")
		     Response.Write("<br>")
		     Response.Write("<img src='hua.gif' WIDTH='600' HEIGHT='35' border=0>")
		     Response.Write("</p><p align='center'>")
		     Response.Write("<a href='javascript:history.go(-1)'>")
		     Response.Write("<img src='back.gif' width='75' height='42'")
		     Response.Write("alt='返回' border='0'></a></p>")
		     response.End
		 end if

	end if
next
if AllotNumber<1 then
	Response.Redirect "equip_allot.asp"
end if

set RSnocount=conn.execute("select count(billno) from ess.allot")
bool_val = RSnocount(0)
if Clng(bool_val) =0 then
	billnum="00000001"
else
	set RSno=conn.execute("select lpad(max(billno)+1,8,'0') from ess.allot")
	billnum=RSno(0)
end if
prestationid=Request.form("Dstation")
if prestationid <> ""	then
	billno=billnum
	fixdate=session("today")
	plnstationid=Request.form("Dstation2")
	reason=Request.form("T7")
	incharge=Request.form("T8")
	sqlstr="insert into ess.allot(billno,infodeptno,companyid,prestationid,plnstationid,fixdate,reason,incharge)"
	sqlstr10=sqlstr&"values('"&billno&"','"&session("infodeptno_allot")&"','"&session("company")&"','"&prestationid&"','"&plnstationid&"','"&fixdate&"','"&reason&"','"&incharge&"')"
	conn.execute(sqlstr10)

	sqlstr0="insert into ess.allotitem(billno,equipno,amount,remarks,equipfreq)"
	for i=1 to AllotNumber
		sqlstr1=sqlstr0&"values('"&billno&"','"&equipip(i)&"',1,'"&Request.form("T"&CStr(i)&"2")&"','"&Request.form("D5"&CStr(i))&"')"
		conn.execute(sqlstr1)
	next

	fillflag=1
end if
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>工程物资调拨单录入2</title>
</head>

<body>
<%if fillflag="1" then%>

<p><script Language="JavaScript"><!--
alert("成功填完工程物资调拨单<%=billno%>，返回主页面!");
location.replace("introduce.asp");
//--></script> </p>
<%end if%>

<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{

  if (theForm.T7.value == "")
  {
    alert("请输入撤消原因及去向!");
    theForm.T7.focus();
    return (false);
  }
  return (true);
}
// --></script>

<h2 align="center">工程物资调拨单录入单（二）</h2>

<form action="equip_allot_step2.asp" method="post"
onsubmit="return FrontPage_Form1_Validator(this)" name="FrontPage_Form1">
  <div align="center"><center><table cellspacing=0 border="1" width="100%">
    <tr align="center">
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">单据编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">信息部编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">日期</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">分公司</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">原规划安装基站</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">现规划安装地点</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">基站或设备调拨原因*</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">工程部签名</font></td>
    </tr>
    <tr align="center">
      <td><%=billnum%></td>
      <td><%=session("infodeptno_allot")%></td>
      <td><%=Session("today")%></td>
      <td><%=session("companyname")%></td>
      <td><select name="Dstation" size="1">
<%StrStationname=FUT_ListEquipDetail(session("company"),"station")%>
<%=StrStationname%>
      </select></td>
      <td><select name="Dstation2" size="1">
<%=StrStationname%>
      </select></td>
      <td><input type="text" name="T7" size="20" maxlength="50"></td>
      <td><%if session("userlevel")="2" then%><input type="text" name="T8" size="10" maxlength="12" value="<%=session("username")%>">
<%else%>&nbsp;<%end if%></td>
    </tr>
    <tr align="center">
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备编号*</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">规格型号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">频率</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">频段</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">变更后的频率</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备序列号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>"><font size="2">备注</font></td>
    </tr>
<%for i=1 to AllotNumber%>
    <tr align="center">
      <td><input type="hidden" name="D<%=i%>" value="<%=equipip(i)%>"><%=equipip(i)%></td>
      <td><%=FUT_GetEquipDetail(equipip(i),"equipname")%> </font></td>
      <td><%=FUT_GetEquipDetail(equipip(i),"equipspec")%></td>
      <td><%=FUT_GetEquipDetail(equipip(i),"freq")%></td>
      <td><%=FUT_GetEquipDetail(equipip(i),"freqseg")%></td>
	<td><div align="left"><select name="D5<%=i%>" size="1"><option value=""></option>
<%=FUT_ListEquipDetail("","freq")%></select></td>
      <td><%=FUT_GetEquipDetail(equipip(i),"seriesno")%></td>
      <td><input type="text" name="T<%=i%>2" size="10" maxlength="20"></td>
    </tr>
<%next%>
  </table>
  </center></div><div align="center"><center><p><input type="submit" value="确定"
  name="B1" tabindex="2">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <input type="reset"
  value="重设" name="B2" tabindex="1"></p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
