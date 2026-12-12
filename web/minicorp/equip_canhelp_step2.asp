<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
dim equipip(18),stationip(18),equipip2(18),stationip2(18)
number=0
number1=0
for i=1 to 18
	if Request.Form("DEquip"&CStr(i)) <> "" then
		number=number+1
		equipip(number)=Request.Form("DEquip"&CStr(i))
	end if
	stationip(i)=Request.Form("DStation"&CStr(i))
	if Request.Form("DStation"&CStr(i)) <> "" then
		number1=number1+1
	end if
next
if number+number1 < 2 or number <> number1  then Response.Redirect "equip_can.asp"



set RSno=conn.execute("select lpad(max(billno)+1,8,'0') from ess.equipcan")
set RSnocount=conn.execute("select count(billno) from ess.equipcan")
bool_val = RSnocount(0)
if Clng(bool_val)=0 then
	billnum="00000001"
else
	billnum=RSno(0)
end if    
reporter=Request.form("T6")
if reporter <> ""	then

	billno=billnum
	appdate=session("today")
	is_part="1"
	reporter=Request.form("T6")
	return_type=Request.form("D100")
	sqlstr="insert into ess.equipcan(billno,inclass,companyid,candate,reporter,verdict)"
	sqlstr=sqlstr&" values('"&billno&"','"&return_type&"','"&session("company")&"','"&appdate&"','"&session("username")&"','"&is_part&"')"
	conn.execute(sqlstr) 
	'Response.Write(sqlstr)
	
	for i=1 to 18
		if i <= number then
   		    set RSseq=conn.execute("select ess.ess_equipcan_seq.nextval from dual")
            seq=RSseq(0) 
		    maintain = Request.form("T"&CStr(i)&"0")
		    equipspec = Request.form("D"&CStr(i))
		    freqseg = Request.form("D4"&CStr(i))
		    equipfreq = Request.form("D5"&CStr(i))
		    unit=Request.form("T"&CStr(i)&"1")
			amount=Request.form("T"&CStr(i)&"2")
			id=""
			outno=Request.form("T"&CStr(i)&"4")
			seriesno=Request.form("T"&CStr(i)&"5")
			remarks1=Request.form("T"&CStr(i)&"6")
			sqlstr0="insert into ess.equipcanitem(seq,billno,stationid,equipname,maintain,equipspec,freqseg,equipfreq,unit,qty,id,outno,seriesno,remarks)"
			sqlstr1=sqlstr0&" values('"&seq&"','"&billno&"','"&stationip(i)&"','"&equipip(i)&"','"&maintain&"','"&equipspec&"','"&freqseg&"','"&equipfreq&"','"&unit&"','"&amount&"','"&id&"','"&outno&"','"&seriesno&"','"&remarks1&"')"
			conn.execute(sqlstr1)
'			Response.Write(sqlstr1)
		end if

	next

	fillflag=1
end if
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>退库申请单录入2</title>
</head>

<body>

<h2 align="center">分公司退库申请单录入（二） 
</h2>

<p align="center"><a href="introduce.asp">回到主页面</a></p>
<script Language="JavaScript"><!--
function form_onsubmit(theForm)

{
<%for i=1 to number%>
if (theForm.T<%=i%>0.value == "")

  {
    if (theForm.D100.value == 0) 
       {
        alert("请输入第<%=i%>种退库设备报修单号!");
        theForm.T<%=i%>0.focus();
        return(false);
       }
  }
if (theForm.T<%=i%>2.value == "")

  {
    alert("请输入第<%=i%>种退库设备数量!");
    theForm.T<%=i%>2.focus();
    return(false);
  }
<%next%>
 return (true);
}
// --></script>
<%if fillflag="1" then%>


<p><script Language="JavaScript"><!--
alert("成功填完退库申请表<%=billno%>，返回!");
location.replace("equip_canhelp.asp");
//--></script> </p>
<%end if%>

<form action="equip_canhelp_step2.asp" onsubmit="return(form_onsubmit(this))" name="Form1" method="post">
  <div align="center"><center>
  <table cellspacing=0 border="1" width="90%">
    <tr>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>" nowrap>退库单号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>" nowrap>退库公司</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">申请日期</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">退库类型</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">填表人</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">工程部负责人</td>
    </tr>
    <tr align="center">
	<td nowrap><%=billnum%></td>
	<td align="center" nowrap><%=session("companyname")%></td>
	<td align="center"><%=Session("today")%></td>
	<td align="center"><select name="D100" size="1">
	  <option value="2">分公司好设备退库</option>
	  <option value="3">分公司维修好设备退库</option>
	  <option value="4">分公司待维修设备退库</option>
	  <option value="5">分公司报废设备退库</option>
	</select></td>
	<td align="center"><input type="text" name="T6" size="8" maxlength="10" value="<%=session("username")%>"></td>
	<td align="center"><input type="text" name="T7" size="8" maxlength="10" value=></td>
	</tr>
<%StrEquipfreq=FUT_ListEquipDetail("","freq")%>
<%for i=1 to number%>
	<input type="hidden" name="DStation<%=i%>" value="<%=stationip(i)%>">
	<input type="hidden" name="DEquip<%=i%>" value="<%=equipip(i)%>">
	<tr align="center">
	<td align="center" bgcolor="<%=Default_TitleBGColor%>" nowrap>报修单号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>" nowrap>基站名称</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">设备名称</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">规格型号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">设备频段</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">设备频率</td>
    </tr>
    <tr align="center">
	<td align="center"><input type="text" name="T<%=i%>0" size="8" maxlength="6"></td>
	<td nowrap><%=FUT_GetEquipDetailFromID(stationip(i),"station")%></td>
	<td nowrap><%=FUT_GetEquipDetailFromID(equipip(i),"equipname")%></td>
	<td><div align="left"><select name="D<%=i%>" size="1">
<%=FUT_ListEquipDetail(equipip(i),"equipspec")%></select></td>
	<td><div align="left"><select name="D4<%=i%>" size="1"><option value=""></option>
<%=FUT_ListEquipDetail(equipip(i),"freqseg")%></select></td>
	<td><div align="left"><select name="D5<%=i%>" size="1"><option value=""></option>
<%=StrEquipfreq%></select></td>
    </tr>
    <tr align="center">
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">单位</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">数量</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">出厂编号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">机身序列号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">备注</td>
    </tr>
    <tr align="center">
	<td align="center"><input type="text" name="T<%=i%>1" size="8" maxlength="6"></td>
	<td align="center"><input type="text" name="T<%=i%>2" size="8"></td>
	<td align="center"><input type="text" name="T<%=i%>4" size="8" maxlength="12"></td>
	<td align="center"><input type="text" name="T<%=i%>5" size="12" maxlength="30"></td>
	<td align="center"><input type="text" name="T<%=i%>6" size="12" maxlength="30"></td>
    </tr>
<%next%>
  </table>
<p><font size="2" color="#008000">共申领<%=number%>种设备</font></p>
<p><input type="submit" value="确定"
  name="B1" tabindex="2">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <input type="reset"
  value="重设" name="B2" tabindex="1"> </p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>