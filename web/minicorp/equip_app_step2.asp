<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
dim equipip(18),stationip(18),equipip2(18),stationip2(18)
number=0
number1=0
number2=0
number3=0
for i=1 to 18
	if Request.Form("DEquip"&CStr(i)) <> "" then
		number=number+1
		equipip(number)=Request.Form("DEquip"&CStr(i))
	end if
	stationip(i)=Request.Form("DStation"&CStr(i))
	if Request.Form("DStation"&CStr(i)) <> "" then
		number1=number1+1
	end if
	if Request.Form("DSelfEquip"&CStr(i)) <> "" then
		number2=number2+1
		equipip2(number2)=Request.Form("DSelfEquip"&CStr(i))
	end if
	stationip2(i)=Request.Form("DSelfStation"&CStr(i))
	if Request.Form("DSelfStation"&CStr(i)) <> "" then
		number3=number3+1
	end if
next
if number+number1+number2+number3 < 2 or number <> number1  then Response.Redirect "equip_app.asp"



set RSno=conn.execute("select lpad(max(appealno)+1,8,'0') from ess.equipapp")
set RSnocount=conn.execute("select count(appealno) num from ess.equipapp")
bool_val = RSnocount("num") 
'response.write("select count(appealno) from ess.equipapp")
'response.write(bool_val)
if Clng(bool_val) =0 then
	appealnum="00000001"
else
	appealnum=RSno(0)
end if    
reporter=Request.form("T6")
if reporter <> ""	then
	for i=1 to 18
		if i <= number then
			equipspec1=Request.form("D"&CStr(i))
			equipfreq1=Request.form("D4"&CStr(i))
			freqseg1=Request.form("D5"&CStr(i))
			amount1=Request.form("T"&CStr(i)&"2")
			if Session("help_bool")= 1 then 
  			    set RSexist=conn.execute("select count(1) num from ess.reserve_other where  equipspec = '"&equipspec1&"'" )
  			else
  			    set RSexist=conn.execute("select count(1) num from ess.reserve where  equipspec = '"&equipspec1&"' and (freqseg  = '"&freqseg1&"' or freqseg is null) and (equipfreq  = '"&equipfreq1&"' or equipfreq is null)" )
  			end if    
                        bool_val = RSexist("num")
			if Clng(bool_val) = 0 then 
                            Response.Write("<p align=center>")
			    Response.Write("第")
			    Response.Write(i)
			    Response.Write("行没有当前规格的设备！")
			    Response.Write("<br>")
			    Response.Write("<img src='hua.gif' WIDTH='600' HEIGHT='35' border=0>")
			    Response.Write("</p><p align='center'>")
			    Response.Write("<a href='javascript:history.go(-1)'>")
			    Response.Write("<img src='back.gif' width='75' height='42'")
			    Response.Write("alt='返回' border='0'></a></p>")
			    response.End
			end if
			if Session("help_bool")= 1 then 
			   set RScheck=conn.execute("select remain from ess.reserve_other where equipspec = '"&equipspec1&"'")
			else
			   set RScheck=conn.execute("select to_char(remain) remain from ess.reserve where equipspec = '"&equipspec1&"' and (freqseg  = '"&freqseg1&"' or freqseg is null) and (equipfreq  = '"&equipfreq1&"' or equipfreq is null)")
			end if
            amount2 = RScheck("remain")
            if Clng(amount1) > Clng(amount2) then 
                Response.Write("<p align=center>")
               
			    Response.Write("请在第")
			    Response.Write(i)
			    Response.Write("行输入正确的设备数量！")
			    Response.Write("<img src='hua.gif' WIDTH='600' HEIGHT='35' border=0>")
			    Response.Write("</p><p align='center'>")
			    Response.Write("<a href='javascript:history.go(-1)'>")
			    Response.Write("<img src='back.gif' width='75' height='42'")
			    Response.Write("alt='返回' border='0'></a></p>")
			    response.End
			end if
		end if
	next


	appealno=appealnum
	appdate=session("today")
	itemno=Request.form("T5")
	subssign=Request.form("T8")
	memo=Request.form("D100")
	instead=Request.form("D200")
	sqlstr="insert into ess.equipapp(appealno,infodeptno,appdate,companyid,itemno,reporter,subssign,memo,instead)"
	sqlstr=sqlstr&"values('"&appealno&"','"&session("infodeptno_app")&"','"&appdate&"','"&session("company")&"','"&itemno&"','"&session("username")&"','"&subssign&"','"&memo&"','"&instead&"')"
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
			if Session("help_bool")= 1 then 
			   conn.execute("update ess.reserve_other set remain = remain - '"&amount1&"' where equipspec = '"&equipspec1&"'")
			else
  		           conn.execute("update ess.reserve set remain = remain - '"&amount1&"' where equipspec = '"&equipspec1&"' and (freqseg  = '"&freqseg1&"' or freqseg is null) and (equipfreq  = '"&equipfreq1&"' or equipfreq is null)")
			end if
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
<title>设备申领表录入2</title>
</head>

<body>

<h2 align="center">分公司设备申领表录入（二） 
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
alert("成功填完申领表<%=appealno%>，返回!");
location.replace("equip_app.asp");
//--></script> </p>
<%end if%>

<form action="equip_app_step2.asp" onsubmit="return(form_onsubmit(this))" name="Form1" method="post">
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
	<td nowrap><%=appealnum%></td>
	<td align="center" nowrap><%="技-C-09"%></td>
	<td align="center"><%=Session("today")%></td>
	<td align="center"><%=session("companyname")%></td>
	<td align="center"><input type="text" name="T5" size="10" maxlength="12" value></td>
	<td align="center"><select name="D100" size="1">
	  <option value=""></option>
	  <option value="3">工具</option>
	  <option value="1">备用</option>
	  <option value="2">借用</option>
	</select></td>
	<td align="center"><select name="D200" size="1">
	  <option></option>
	  <option value="1">换机</option>
	  <option value="2">报损</option>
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
<%StrEquipfreq=FUT_ListEquipDetail("","freq")%>
<%for i=1 to number%>
	<input type="hidden" name="DStation<%=i%>" value="<%=stationip(i)%>">
	<input type="hidden" name="DEquip<%=i%>" value="<%=equipip(i)%>">
    <tr align="center">
	<td nowrap><%=FUT_GetEquipDetailFromID(stationip(i),"station")%></td>
	<td nowrap><%=FUT_GetEquipDetailFromID(equipip(i),"equipname")%></td>
	<td><div align="left"><select name="D<%=i%>" size="1">
<%=FUT_ListEquipDetail(equipip(i),"equipspec")%></select></td>
	<td><div align="left"><select name="D4<%=i%>" size="1"><option value=""></option>
<%=StrEquipfreq%></select></td>
	<td><div align="left"><select name="D5<%=i%>" size="1"><option value=""></option>
<%=FUT_ListEquipDetail(equipip(i),"freqseg")%></select></td>
	<td align="center"><input type="text" name="T<%=i%>1" size="8" maxlength="6"></td>
	<td align="center"><input type="text" name="T<%=i%>2" size="8"></td>
	<td align="center"><input type="text" name="T<%=i%>3" size="8" maxlength="12"></td>
	<td align="center"><input type="text" name="T<%=i%>4" size="12" maxlength="30"></td>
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
<%=FUT_ListEquipDetail(equipip2(i),"equipspec")%>
	</select></td>
	<td align="center"><input type="text" name="T<%=i%>5" size="6"></td>
	<td align="center"><input type="text" name="T<%=i%>6" size="8"></td>
	<td align="center"><input type="text" name="T<%=i%>7" size="8"></td>
	<td align="center"><input type="text" name="T<%=i%>8" size="15"></td>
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
<!--#include file="page_tailer.inc" -->
</body>
</html>