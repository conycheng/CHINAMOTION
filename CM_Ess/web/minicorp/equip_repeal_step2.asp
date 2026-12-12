<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
dim equipip(12)
number=0
for i=1 to 12
	if Request.Form("DEquip"&CStr(i))<>"" then
		number=number+1
		equipip(number)=Request.Form("DEquip"&CStr(i))
	        'Response.Write("select count(1) num from ess.equipment where id in (select id from equipment where status in ( select id  from ess.equipstatus where name <>'借用')) and id = '"&equipip(number)&"' and companyid  = '"&session("company")&"'") 
	        set RSexist=conn.execute("select count(1) num from ess.equipment where id in (select id from equipment where status in ( select id  from ess.equipstatus where name <>'借用')) and id = '"&equipip(number)&"' and companyid  = '"&session("company")&"'") 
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
if number=0 then Response.Redirect "equip_repeal.asp"

set RSnocount=conn.execute("select count(billno) from ess.repeal")
bool_val = RSnocount(0)
if Clng(bool_val)=0 then
	billnum="00000001"
else
	set RSno=conn.execute("select lpad(max(billno)+1,8,'0') from ess.repeal")
	billnum=RSno(0)
end if    

stationid=Request.form("Dstation")
if stationid <> ""	then
	billno=billnum
	incharge=Request.form("T2")
	reason=Request.form("T3")

	sqlstr="insert into ess.repeal(billno,infodeptno,companyid,stationid,dealdate,incharge,reason)"
	sqlstr=sqlstr&"values('"&billno&"','"&session("infodeptno_repeal")&"','"&session("company")&"','"&stationid&"','"&session("today")&"','"&incharge&"','"&reason&"')"
	conn.execute(sqlstr)
	fillflag=1

	sqlstr0="insert into ess.repealitem(billno,equipno,amount,remarks)"
	for i=1 to number
		amount1=Request.form("T"&CStr(i)&"1")
		remarks1=Request.form("T"&CStr(i)&"2")
		sqlstr1=sqlstr0&"values('"&billno&"','"&equipip(i)&"','"&amount1&"','"&remarks1&"')"
		conn.execute(sqlstr1)
	next
end if
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>设备撤消申请单录入2</title>
</head>

<body>

<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{
   if (theForm.T3.value == "")
  {
    alert("请输入基站或设备撤消原因及去向!");
    theForm.T3.focus();
    return (false);
  }  
<%for i=1 to session("number")%>
if (theForm.T<%=i%>0.value == "")

  {
    alert("请输入第<%=i%>种设备编号!");
    theForm.T<%=i%>0.focus();
    return(false);
  }

<%next%>
    return (true);
}
// --></script>


<h2 align="center">分公司设备撤消申请单录入（二）</h2>

<p align="center"><a href="introduce.asp">回主页面</a></p>
<%if fillflag="1" then%>
<script Language="JavaScript"><!--
alert("成功填完撤消申请单<%=billno%>，返回主页面!");
location.replace("introduce.asp");
//--></script>
<%end if%>


<form action="equip_repeal_step2.asp" method="post"
onsubmit="return FrontPage_Form1_Validator(this)" name="FrontPage_Form1">
  <div align="center"><center><table cellspacing=0 border="1" width="100%">
    <tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">单据编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">信息部编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">分公司名称</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">基站名称</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">工程部负责人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">基站或设备撤消原因去向*</font></td>
    </tr>
    <tr>
      <td align="center"><%=billnum%></td>
      <td align="center"><%=session("infodeptno_repeal")%></td>
      <td align="center"><%=session("companyname")%></td>
      <td align="center"><select name="Dstation" size="1">
	<%=FUT_ListEquipDetail(session("company"),"station")%>
	</select></td>
      <td align="center"><%=session("today")%></td>
      <td align="center"><%if session("userlevel")="2" then%>
	<input type="text" name="T2" size="8" value="<%=session("username")%>"><%else%>&nbsp;<%end if%></td>
      <td align="center"><input type="text" name="T3" size="20"></td>
    </tr>
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">规格型号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">频率</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">频段</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>" colspan="2"><font size="2">备注</font></td>
    </tr>
<%for i=1 to number%>
	<input type="hidden" name="DEquip<%=i%>" value="<%=equipip(i)%>">
    <tr align="center">
      <td align="center"><%=equipip(i)%></td>
      <td align="center"><%=FUT_GetEquipDetail(equipip(i),"equipname")%></td>
      <td align="center"><%=FUT_GetEquipDetail(equipip(i),"equipspec")%></td>
      <td align="center"><%=FUT_GetEquipDetail(equipip(i),"freq")%></td>
      <td align="center"><%=FUT_GetEquipDetail(equipip(i),"freqseg")%></td>
      <td align="center" colspan="2"><input type="text" name="T<%=i%>2" size="28"></td>
    </tr>
<%next%>
  </table>
  </center></div><div align="center"><center><p><input type="submit" value="确定"
  name="B1">&nbsp;&nbsp;&nbsp; <input type="reset" value="重设" name="B2"> </p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
