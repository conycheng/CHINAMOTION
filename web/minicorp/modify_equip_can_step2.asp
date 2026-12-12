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
billno=Request.Form("detail")
if number+number1 < 2 or number <> number1  then Response.Redirect "modify_equip_can.asp?detail="&billno

reporter=Request.form("T6")
'Response.Write(reporter)

if reporter <> ""	then

	conn.Execute("delete from ess.equipcan where billno='"&billno&"'")
	conn.Execute("delete from ess.equipcanitem where billno='"&billno&"'")

	appdate=session("today")
	is_part=Request.form("D200")
	reporter=Request.form("T6")
	return_type=Request.form("D100")
	sqlstr="insert into ess.equipcan(billno,inclass,companyid,candate,reporter,verdict)"
	sqlstr=sqlstr&" values('"&billno&"','"&return_type&"','"&session("company")&"','"&appdate&"','"&session("username")&"','"&is_part&"')"
	conn.execute(sqlstr) 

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
			id=Request.form("T"&CStr(i)&"3")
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
<title>退库申请单修改2</title>
</head>

<body>

<h2 align="center">分公司退库申请单修改（二） 
</h2>

<p align="center"><a href="introduce.asp">回到主页面</a></p>
<script Language="JavaScript"><!--
function form_onsubmit(theForm)

{
<%for i=1 to number%>
if (theForm.T<%=i%>2.value == "")

  {
    alert("请输入第<%=i%>种退库设备数量!");
    theForm.T<%=i%>2.focus();
    return(false);
  }
if (theForm.D200.value == "1")
  {
  if (theForm.T<%=i%>3.value == "")
    {
    alert("请输入第<%=i%>种退库设备编号!");
    theForm.T<%=i%>3.focus();
    return(false);
    }
  }
<%next%>
 return (true);
}
// --></script>
<%if fillflag="1" then%>


<p><script Language="JavaScript"><!--
alert("成功修改申领表<%=billno%>，返回!");
location.replace("query_equip_can.asp");
//--></script> </p>
<%else
Set RS=Conn.Execute("select * from ess.equipcan where billno='"&billno&"'")
%>

<form action="modify_equip_can_step2.asp" onsubmit="return(form_onsubmit(this))" name="Form1" method="post">
<input type="hidden" name="detail" value="<%=billno%>">
  <div align="center"><center>
  <table cellspacing=0 border="1" width="100%">
    <tr>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>" nowrap>退库单号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>" nowrap>退库公司</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">申请日期</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">退库类型</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">是否辅材</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">填表人</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">工程部负责人</td>
    </tr>
    <tr align="center">
	<td nowrap><%=billno%></td>
	<td align="center" nowrap><%=session("companyname")%></td>
	<td align="center"><%=Session("today")%></td>
	<td align="center"><select name="D100" size="1">
	  <option value="2"<%if RS("inclass")="2" then%>selected<%end if%>>分公司好设备退库</option>
	  <option value="3"<%if RS("inclass")="3" then%>selected<%end if%>>分公司维修好设备退库</option>
	  <option value="4"<%if RS("inclass")="4" then%>selected<%end if%>>分公司待维修设备退库</option>
	  <option value="5"<%if RS("inclass")="5" then%>selected<%end if%>>分公司报废设备退库</option>
	</select></td>
	<td align="center"><select name="D200" size="1">
	  <option value="1"<%if RS("VERDICT")="1" then%>selected<%end if%>>是</option>
	  <option value="0"<%if RS("VERDICT")="0" then%>selected<%end if%>>否</option>
	</select></td>
	<td align="center"><input type="text" name="T6" size="8" maxlength="10" value="<%=session("username")%>"></td>
	<td align="center"><input type="text" name="T7" size="8" maxlength="10" value=></td>
    </tr>
    <tr align="center">
	<td align="center" bgcolor="<%=Default_TitleBGColor%>" nowrap>报修单号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>" nowrap>基站名称</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">设备名称</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">规格型号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">设备频段</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">设备频率</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">单位</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">数量</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">设备编号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">出厂编号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">机身序列号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">备注</td>
    </tr>
<%
RS.Close
StrEquipfreq=FUT_ListEquipDetail("","freq")
Set RSdetail = Conn.Execute("select * from ess.equipcanitem where billno='"&billno&"'")
for i=1 to number%>
	<input type="hidden" name="DStation<%=i%>" value="<%=stationip(i)%>">
	<input type="hidden" name="DEquip<%=i%>" value="<%=equipip(i)%>">
    <tr align="center">
<%
strEquipspec=FUT_ListEquipDetail(equipip(i),"equipspec")
strEquipfreq=FUT_ListEquipDetail(equipip(i),"freq")
strFreqseg=FUT_ListEquipDetail(equipip(i),"freqseg")
strT0=""
strT1=""
strT2=""
strT3=""
strT4=""
strT5=""
strT6=""
if not RSdetail.Eof then
	if equipip(i)=RSdetail("equipname") then
		strEquipspec=Replace(strEquipspec, "value="""&RSdetail("equipspec")&"""", "value="""&RSdetail("equipspec")&""" selected")
		strEquipfreq=Replace(strEquipfreq, "value="""&RSdetail("equipfreq")&"""", "value="""&RSdetail("equipfreq")&""" selected")
		strFreqseg=Replace(strFreqseg, "value="""&RSdetail("freqseg")&"""", "value="""&RSdetail("freqseg")&""" selected")
		strT0=RSdetail("maintain")
		strT1=RSdetail("unit")
		strT2=RSdetail("qty")
		strT3=RSdetail("id")
		strT4=RSdetail("outno")
		strT5=RSdetail("seriesno")
		strT6=RSdetail("remarks")
        end if
	RSdetail.MoveNext
end if
%>
	<td align="center"><input type="text" name="T<%=i%>0" size="8" maxlength="6"value="<%=strT0%>"></td>
	<td nowrap><%=FUT_GetEquipDetailFromID(stationip(i),"station")%></td>
	<td nowrap><%=FUT_GetEquipDetailFromID(equipip(i),"equipname")%></td>
	<td><div align="left"><select name="D<%=i%>" size="1">
<%=strEquipspec%></select></td>
	<td><div align="left"><select name="D4<%=i%>" size="1"><option value=""></option>
<%=StrEquipfreq%></select></td>
	<td><div align="left"><select name="D5<%=i%>" size="1"><option value=""></option>
<%=strFreqseg%></select></td>
	<td align="center"><input type="text" name="T<%=i%>1" size="8" maxlength="6" value="<%=strT1%>"></td>
	<td align="center"><input type="text" name="T<%=i%>2" size="8" value="<%=strT2%>"></td>
	<td align="center"><input type="text" name="T<%=i%>3" size="8" maxlength="12" value="<%=strT3%>"></td>
	<td align="center"><input type="text" name="T<%=i%>4" size="12" maxlength="30" value="<%=strT4%>"></td>
	<td align="center"><input type="text" name="T<%=i%>5" size="12" maxlength="12" value="<%=strT5%>"></td>
	<td align="center"><input type="text" name="T<%=i%>6" size="12" maxlength="30" value="<%=strT6%>"></td>
    </tr>
<%next%>
  </table>

<p><font size="2" color="#008000">共申领<%=number%>种设备</font></p>
<p><input type="submit" value="确定"
  name="B1" tabindex="2">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <input type="reset"
  value="重设" name="B2" tabindex="1"> </p>
  </center></div>
</form>
<%end if%>
<!--#include file="page_tailer.inc" -->
</body>
</html>