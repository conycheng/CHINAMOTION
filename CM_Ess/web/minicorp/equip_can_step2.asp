<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
Session("code_bool")=request.form("D1")
dim equipip(12)
number=0
bcode = Session("code_bool")
for i=1 to 12
	if Request.Form("DEquip"&CStr(i)) <> "" then
		number=number+1
		equipip(number)=Request.Form("DEquip"&CStr(i))
	end if
     if Session("code_bool") = "0" then
	set RSnocount = conn.execute("select count(1) num from ess.equipment where id ='"&equipip(number)&"' and companyid='"&session("company")&"' ") 
	bool_val = RSnocount("num")
	if Clng(bool_val) = 0 then 
            Response.Write("<p align=center>")
            Response.Write("第"&i&"行没有编号为"&equipip(number)&"的设备")
	    Response.Write("<br>")
	    Response.Write("<img src='hua.gif' WIDTH='600' HEIGHT='35' border=0>")
	    Response.Write("</p><p align='center'>")
	    Response.Write("<a href='javascript:history.go(-1)'>")
	    Response.Write("<img src='back.gif' width='75' height='42'")
	    Response.Write("alt='返回' border='0'></a></p>")
	    response.End	    
	end if
     end if
     if Session("code_bool") = "1" then
	set RSnocount = conn.execute("select count(1) num from ess.equipment where seriesno ='"&equipip(number)&"' and companyid='"&session("company")&"' ")
	bool_val = RSnocount("num")
	if Clng(bool_val) = 0 then 
            Response.Write("<p align=center>")
            Response.Write("select count(1) num from ess.equipment where seriesno ='"&equipip(number)&"'"&bcode)
            Response.Write("第"&i&"行没有序列号为"&equipip(number)&"的设备")
	    Response.Write("<br>")
	    Response.Write("<img src='hua.gif' WIDTH='600' HEIGHT='35' border=0>")
	    Response.Write("</p><p align='center'>")
	    Response.Write("<a href='javascript:history.go(-1)'>")
	    Response.Write("<img src='back.gif' width='75' height='42'")
	    Response.Write("alt='返回' border='0'></a></p>")
	    response.End	    
	end if
	if Clng(bool_val) > 1 then 
            Response.Write("<p align=center>")
            Response.Write("第"&i&"行没有序列号为"&equipip(number)&"的设备序列号重复")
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
'if number < 1 then Response.Redirect "equip_can.asp"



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
	is_part=Request.form("D200")
	reporter=Request.form("T6")
	return_type=Request.form("D100")
	sqlstr="insert into ess.equipcan(billno,inclass,companyid,candate,reporter,verdict)"
	sqlstr=sqlstr&" values('"&billno&"','"&return_type&"','"&session("company")&"','"&appdate&"','"&session("username")&"','"&is_part&"')"
	conn.execute(sqlstr) 
	for i=1 to 12
   		    set RSseq=conn.execute("select ess.ess_equipcan_seq.nextval from dual")
                    seq=RSseq(0) 
		    maintain = Request.form("T"&CStr(i)&"0")
		    station = Request.form("T"&CStr(i)&"8")
		    equipname = Request.form("T"&CStr(i)&"9")
		    equipspec = Request.form("D"&CStr(i))
		    freqseg = Request.form("D4"&CStr(i))
		    equipfreq = Request.form("D5"&CStr(i))
		    unit=Request.form("T"&CStr(i)&"1")
		    amount=Request.form("T"&CStr(i)&"2")
		if amount <> "" then		 
		    id=Request.form("T"&CStr(i)&"3")
		    outno=Request.form("T"&CStr(i)&"4")
		    seriesno=Request.form("T"&CStr(i)&"5")
		    remarks1=Request.form("T"&CStr(i)&"6")
		    sqlstr0="insert into ess.equipcanitem(seq,billno,stationid,equipname,maintain,equipspec,freqseg,equipfreq,unit,qty,id,outno,seriesno,remarks) values('"&seq&"','"&billno&"','"&station&"','"&equipname&"','"&maintain&"','"&equipspec&"','"&freqseg&"','"&equipfreq&"','"&unit&"','"&amount&"','"&id&"','"&outno&"','"&seriesno&"','"&remarks1&"')"
		    conn.execute(sqlstr0)
'		    Response.Write("seq= "&seq&"<br>")
'		    Response.Write("billno= "&billno&"<br>")
'		    Response.Write("station= "&station&"<br>")
'		    Response.Write("id= "&id&"<br>")
'		    Response.Write("maintain= "&maintain&"<br>")
'		    Response.Write("equipname= "&equipname&"<br>")
'		    Response.Write("equipspec= "&equipspec&"<br>")
'		    Response.Write("freqseg= "&freqseg&"<br>")
'		    Response.Write("equipfreq= "&equipfreq&"<br>")
'		    Response.Write("amount= "&amount&"<br>")
'		    Response.Write("outno= "&outno&"<br>")
'		    Response.Write("seriesno= "&seriesno&"<br>")
'		    Response.Write("sqlstr0= "&sqlstr0&"<br>")
'        	    Response.end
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
    if (theForm.D100.value == 100) 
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
alert("成功填完退库申请表<%=billno%>，返回!");
location.replace("equip_can.asp");
//--></script> </p>
<%end if%>

<form action="equip_can_step2.asp" onsubmit="return(form_onsubmit(this))" name="Form1" method="post">
  <div align="center"><center>
  <table cellspacing=0 border="1" width="100%">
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
<%for i=1 to number%>
        <%
        if Clng(bcode) = 0 then
            set RSdetail = conn.execute("select * from ess.equipment where id = '"&equipip(i)&"'")
        else
            set RSdetail = conn.execute("select * from ess.equipment where seriesno = '"&equipip(i)&"'")
        end if
        %>
     <tr align="center">
	<td align="center" bgcolor="<%=Default_TitleBGColor%>" nowrap>报修单号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">设备编号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>" nowrap>基站名称</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">设备名称</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">规格型号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">设备频段</td>
    </tr>
    <tr align="center">
	<td align="center"><input type="text" name="T<%=i%>0" size="8" maxlength="6"></td>
	<%id_code =RSdetail("id")%>
	<td><input type="hidden" name="T<%=i%>3" value =<%=id_code%>><%=id_code%> </td>
	<td><input type="hidden" name="T<%=i%>8" value =<%=RSdetail("stationid")%>><%=FUT_GetEquipDetail(id_code,"station")%></td>
	<td><input type="hidden" name="T<%=i%>9" value =<%=RSdetail("equipname")%>><%=FUT_GetEquipDetail(id_code,"equipname")%></td>
	<td><input type="hidden" name="D<%=i%>"  value =<%=RSdetail("equipspec")%>><%=FUT_GetEquipDetail(id_code,"equipspec")%></td>
	<td><input type="hidden" name="D4<%=i%>" value =<%=RSdetail("freqseg")%>><%=FUT_GetEquipDetail(id_code,"freqseg")%></td>
    </tr>
    <tr align="center">
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">设备频率</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">单位</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">数量</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">出厂编号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">机身序列号</td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>">备注</td>
    </tr>
    <tr align="center">
	<td><input type="hidden"  name="D5<%=i%>" value =<%=RSdetail("equipfreq")%>><%=FUT_GetEquipDetail(id_code,"freq")%></td>
	<td align="center"><input type="text" name="T<%=i%>1" size="8" maxlength="6"></td>
	<td align="center"><input type="text" name="T<%=i%>2" size="8"></td>
	<td><input type="hidden"  name="T<%=i%>4" value =<%=RSdetail("outno")%>><%=FUT_GetEquipDetail(id_code,"outno")%></td>
	<td><input type="hidden"  name="T<%=i%>5" value=<%=RSdetail("seriesno")%>><%=FUT_GetEquipDetail(id_code,"seriesno")%></td>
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