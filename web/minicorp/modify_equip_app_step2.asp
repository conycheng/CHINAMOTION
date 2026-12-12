<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
dim equipip(18),stationip(18),equipip2(18),stationip2(18)
number=0
number2=0
for i=1 to 18
	if Request.Form("DEquip"&CStr(i)) <> "" then
		number=number+1
		equipip(number)=Request.Form("DEquip"&CStr(i))
	end if
	stationip(i)=Request.Form("DStation"&CStr(i))
	if Request.Form("DSelfEquip"&CStr(i)) <> "" then
		number2=number2+1
		equipip2(number2)=Request.Form("DSelfEquip"&CStr(i))
	end if
	stationip2(i)=Request.Form("DSelfStation"&CStr(i))
next
appealno=Request.Form("detail")
if number+number2=0 then Response.Redirect "modify_equip_app.asp?detail="&appealno
reporter=Request.form("T6")
if reporter <> ""	then

	conn.Execute("delete from ess.equipapp where appealno='"&appealno&"'")
	conn.Execute("delete from ess.equipappitem where appealno='"&appealno&"'")

	appdate=session("today")
	itemno=Request.form("T5")
	subssign=Request.form("T8")
	memo=Request.form("D100")
	instead=Request.form("D200")
	sqlstr="insert into ess.equipapp(appealno,infodeptno,appdate,companyid,itemno,reporter,subssign,memo,instead)"
	sqlstr=sqlstr&" values('"&appealno&"','"&session("infodeptno_app")&"','"&appdate&"','"&session("company")&"','"&itemno&"','"&session("username")&"','"&subssign&"','"&memo&"','"&instead&"')"
	conn.execute(sqlstr) 

	for i=1 to 18
		if i <= number then
			equipspec1=Request.form("D"&CStr(i))
			equipfreq1=Request.form("D4"&CStr(i))
			freqseg1=Request.form("D5"&CStr(i))
			unit1=Request.form("T"&CStr(i)&"1")
			amount1=Request.form("T"&CStr(i)&"2")
			schemeflag1=Request.form("R"&CStr(i))
			coststyle1=Request.form("T"&CStr(i)&"3")
			remarks1=Request.form("T"&CStr(i)&"4")
			sqlstr0="insert into ess.equipappitem(appealno,stationid,equipname,equipspec,equipfreq,freqseg,unit,amount,coststyle,remarks,schemeflag,stockform)"
			sqlstr1=sqlstr0&"values('"&appealno&"','"&stationip(i)&"','"&equipip(i)&"','"&equipspec1&"','"&equipfreq1&"','"&freqseg1&"','"&unit1&"','"&amount1&"','"&coststyle1&"','"&remarks1&"','"&schemeflag1&"','1')"
			conn.execute(sqlstr1)
		end if

		if i <= number2 then
		  	equipspec31=Request.form("D3"&CStr(i))
	  		amount31=Request.form("T"&CStr(i)&"5")
	  		price31=Request.form("T"&CStr(i)&"6")
	  		sum31=Request.form("T"&CStr(i)&"7")
			remarks31=Request.form("T"&CStr(i)&"8")
	  		sqlstr30="insert into ess.equipappitem(appealno,stationid,equipname,equipspec,amount,price,sum,remarks,stockform)"
	  		sqlstr31=sqlstr30&"values('"&appealno&"','"&stationip2(i)&"','"&equipip2(i)&"','"&equipspec31&"','"&amount31&"','"&price31&"','"&sum31&"','"&remarks31&"','2')"
	  		conn.execute(sqlstr31)
		end if
	next

	fillflag=1
end if
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>设备申领表修改2</title>
</head>

<body>

<h2 align="center">分公司设备申领表修改（二） 
</h2>

<p align="center"><a href="introduce.asp">回到主页面</a></p>
<script Language="JavaScript"><!--
function form_onsubmit(theForm)

{
<%for i=1 to number%>
if (theForm.T<%=i%>2.value == "")

  {
    alert("请输入第<%=i%>种申领设备数量!");
    theForm.T<%=i%>2.focus();
    return(false);
  }
<%next%>
 return (true);
}
// --></script>
<%if fillflag="1" then%>


<p><script Language="JavaScript"><!--
alert("成功修改申领表<%=appealno%>，返回!");
location.replace("query_equip_app.asp");
//--></script> </p>
<%else
Set RS=Conn.Execute("select * from ess.equipapp where appealno='"&appealno&"'")
%>

<form action="modify_equip_app_step2.asp" onsubmit="return(form_onsubmit(this))" name="Form1" method="post">
<input type="hidden" name="detail" value="<%=appealno%>">
  <div align="center"><center><p align="center">分公司申领设备部分</p>
  <table cellspacing=0 border="1" width="100%">
    <tr>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>" nowrap>单据编号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>" nowrap>信息部编号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">申领日期</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">公司名称</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">项目号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">是否备用机</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">是否换机</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">填报人</td>
	<td bgcolor="<%=Default_TitleBGColor%>" align="center">工程部负责人</td>
    </tr>
    <tr align="center">
	<td nowrap><%=appealno%></td>
	<td align="center" nowrap><%="技-C-09"%></td>
	<td align="center"><%=Session("today")%></td>
	<td align="center"><%=session("companyname")%></td>
	<td align="center"><input type="text" name="T5" size="10" maxlength="12" value="<%=RS("itemno")%>"></td>
	<td align="center"><select name="D100" size="1">
	  <option></option>
	  <option value="1" <%if RS("memo")="1" then%>selected<%end if%>>备用</option>
	  <option value="2" <%if RS("memo")="2" then%>selected<%end if%>>借用</option>
	  <option value="3" <%if RS("memo")="3" then%>selected<%end if%>>工具</option>
	</select></td>
	<td align="center"><select name="D200" size="1">
	  <option></option>
	  <option value="1" <%if RS("instead")="1" then%>selected<%end if%>>换机</option>
	  <option value="2" <%if RS("instead")="2" then%>selected<%end if%>>报损</option>
	</select></td>
	<td align="center"><input type="text" name="T6" size="8" maxlength="12" value="<%=session("username")%>"></td>
	<td align="center"><%if session("userlevel")="2" then%><input type="text" name="T8" size="8" maxlength="12" value="<%=session("username")%>"><%else%>&nbsp;<%end if%></td>
    </tr>
    <tr align="center">
	<td align="center" bgcolor="<%=Default_TitleBGColor%>" nowrap>基站名称</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>" nowrap>设备名称</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">设备规格</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">设备频率</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">设备频段</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">单位</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">数量*</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">费用类别</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">备注</td>
    </tr>
<%
RS.Close
StrEquipfreq=FUT_ListEquipDetail("","freq")
Set RSdetail = Conn.Execute("select * from ess.equipappitem where appealno='"&appealno&"' and stockform='1'")
Set RSdetail2 = Conn.Execute("select * from ess.equipappitem where appealno='"&appealno&"' and stockform='2'")
for i=1 to number%>
	<input type="hidden" name="DStation<%=i%>" value="<%=stationip(i)%>">
	<input type="hidden" name="DEquip<%=i%>" value="<%=equipip(i)%>">
    <tr align="center">
	<td nowrap><%=FUT_GetEquipDetailFromID(stationip(i),"station")%></td>
	<td nowrap><%=FUT_GetEquipDetailFromID(equipip(i),"equipname")%></td>
	<td><div align="left"><select name="D<%=i%>" size="1">
<%
strEquipspec=FUT_ListEquipDetail(equipip(i),"equipspec")
strEquipfreq=FUT_ListEquipDetail(equipip(i),"freq")
strFreqseg=FUT_ListEquipDetail(equipip(i),"freqseg")
strT1=""
strT2=""
strT3=""
strT4=""
if not RSdetail.Eof then
	if equipip(i)=RSdetail("equipname") then
		strEquipspec=Replace(strEquipspec, "value="""&RSdetail("equipspec")&"""", "value="""&RSdetail("equipspec")&""" selected")
		strEquipfreq=Replace(strEquipfreq, "value="""&RSdetail("equipfreq")&"""", "value="""&RSdetail("equipfreq")&""" selected")
		strFreqseg=Replace(strFreqseg, "value="""&RSdetail("freqseg")&"""", "value="""&RSdetail("freqseg")&""" selected")
		strT1=RSdetail("unit")
		strT2=RSdetail("amount")
		strT3=RSdetail("coststyle")
		strT4=RSdetail("remarks")
        end if
	RSdetail.MoveNext
end if
%>
<%=strEquipspec%></select></td>
	<td><div align="left"><select name="D4<%=i%>" size="1"><option value=""></option>
<%=StrEquipfreq%></select></td>
	<td><div align="left"><select name="D5<%=i%>" size="1"><option value=""></option>
<%=strFreqseg%></select></td>
	<td align="center"><input type="text" name="T<%=i%>1" size="8" maxlength="6" value="<%=strT1%>"></td>
	<td align="center"><input type="text" name="T<%=i%>2" size="8" value="<%=strT2%>"></td>
	<td align="center"><input type="text" name="T<%=i%>3" size="8" maxlength="12" value="<%=strT3%>"></td>
	<td align="center"><input type="text" name="T<%=i%>4" size="12" maxlength="30" value="<%=strT4%>"></td>
    </tr>
<%next%>
  </table>
<%if number2 > 0 then%>
<p><font color="#008000">分公司自购设备部分</font></p>
<table cellspacing=0 border="1" width="100%">
    <tr>
	<td bgcolor="<%=Default_TitleBGColor%>" align="center">基站名称</td>
	<td bgcolor="<%=Default_TitleBGColor%>" align="center">设备名称</td>
	<td bgcolor="<%=Default_TitleBGColor%>" align="center">设备规格</td>
	<td bgcolor="<%=Default_TitleBGColor%>" align="center">数量*</td>
	<td bgcolor="<%=Default_TitleBGColor%>" align="center">单价</td>
	<td bgcolor="<%=Default_TitleBGColor%>" align="center">金额</td>
	<td bgcolor="<%=Default_TitleBGColor%>" align="center">备注</td>
    </tr>
<%for i=1 to number2%>
	<input type="hidden" name="DSelfStation<%=i%>" value="<%=stationip2(i)%>">
	<input type="hidden" name="DSelfEquip<%=i%>" value="<%=equipip2(i)%>">
    <tr>
	<td align="center"><%=FUT_GetEquipDetailFromID(stationip2(i),"station")%></td>
	<td align="center"><%=FUT_GetEquipDetailFromID(equipip2(i),"equipname")%></td>
	<td align="center"><div align="left"><p><select name="D3<%=i%>" size="1">
<%strEquipspec=FUT_ListEquipDetail(equipip2(i),"equipspec")
strT5=""
strT6=""
strT7=""
strT8=""
if not RSdetail2.Eof then
	if equipip2(i)=RSdetail2("equipname") then
		strEquipspec=Replace(strEquipspec, "value="""&RSdetail2("equipspec")&"""", "value="""&RSdetail2("equipspec")&""" selected")
		strT5=RSdetail2("amount")
		strT6=RSdetail2("price")
		strT7=RSdetail2("sum")
		strT8=RSdetail2("remarks")
	end if
	RSdetail2.MoveNext
end if
%>
<%=strEquipspec%>
	</select></td>
	<td align="center"><input type="text" name="T<%=i%>5" size="6" value="<%=strT5%>"></td>
	<td align="center"><input type="text" name="T<%=i%>6" size="8" value="<%=strT6%>"></td>
	<td align="center"><input type="text" name="T<%=i%>7" size="8" value="<%=strT7%>"></td>
	<td align="center"><input type="text" name="T<%=i%>8" size="15" value="<%=strT8%>"></td>
    </tr>
<%next%>
  </table>
<%end if%>
<p><font size="2" color="#008000">共申领<%=number%>种设备，自购<%=number2%>种设备</font></p>
<p><input type="submit" value="确定"
  name="B1" tabindex="2">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <input type="reset"
  value="重设" name="B2" tabindex="1"> </p>
  </center></div>
</form>
<%end if%>
<!--#include file="page_tailer.inc" -->
</body>
</html>