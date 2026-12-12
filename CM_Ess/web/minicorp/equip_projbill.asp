<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%

      set RSno=conn.execute("select lpad(max(billno)+1,8,'0') from ess.projbill")
      set RSstationname=conn.execute("select id,name from ess.station where companyid='"&session("company")&"'")
      set RSnocount=conn.execute("select count(billno) from ess.projbill")
      bool_val = RSnocount(0)
          if Clng(bool_val)=0 then
             billnum="00000001"
          else
             billnum=RSno(0)
          end if

      stationid=Request.form("Dstation")
if stationid <> ""	then
      billno=billnum
      filldate=session("today")
      overdate=Request.form("T0")
      stuffcost=Request.form("T2")
      lwvalecost=Request.form("T3")
      address=Request.form("T4")
      longitude=Request.form("T5")
      latitude=Request.form("T6")
      incharge=Request.form("T7")
      handle=Request.form("T8")
      smanager=Request.form("T9")
      itemno=Request.form("T10")
      sqlstr="insert into ess.projbill(billno,infodeptno,companyid,stationid,overdate,filldate,stuffcost,lwvalecost,address,longitude,latitude,incharge,dealwith,smanager,itemno)"
      sqlstr10=sqlstr&"values('"&billno&"','"&session("infodeptno_projbill")&"','"&session("company")&"','"&stationid&"','"&overdate&"','"&session("today")&"','"&stuffcost&"','"&lwvalecost&"','"&address&"','"&longitude&"','"&latitude&"','"&incharge&"','"&session("username")&"','"&smanager&"','"&itemno&"')"
      conn.execute(sqlstr10)

	fillflag=1
	sqlstr0="insert into ess.projbillitem(billno,equipno,equipname,equipspec,outbillno,frequency,otherindex,price,amntmoney,remarks,amount)"
	for i=1 to 18
		tonext=0
		equipno=Request.form("T"&i&"1")
		if equipno <> "" then
		    set RSequipnotype=conn.execute("select status from ess.equipment where id ='"&equipno&"'")
		    if ((RSequipnotype("status") = "04") or (RSequipnotype("status") = "07") or (RSequipnotype("status") = "08")) then
			    equipname=""
			    equipspec=""
			    equipamount="1"
			else
			    Response.Write("<p align=center>")
			    Response.Write("请输入正确的设备编号！")
			    Response.Write("<img src='hua.gif' WIDTH='600' HEIGHT='35' border=0>")
			    Response.Write("</p><p align='center'>")
			    Response.Write("<a href='javascript:history.go(-1)'>")
			    Response.Write("<img src='back.gif' width='75' height='42'")
			    Response.Write("alt='返回' border='0'></a></p>")
			end if
		else
			equipname=Request.form("Dn"&i)
			if equipname <> "" then
				equipspec=equipname&Request.form("Ds"&i)
				equipamount=Request.form("T"&i&"n")
				if equipamount="" then equipamount="0"
			else
				tonext=1
			end if
		end if
		if tonext<>1 then
			outbillno1=Request.form("T"&i&"2")
			equipfreq1=Request.form("D1"&i)
			otherindex1=Request.form("T"&i&"3")
			price1=Request.form("T"&i&"4")
			amntmoney1=Request.form("T"&i&"5")
			remarks1=Request.form("T"&i&"6")
			sqlstr1=sqlstr0&"values('"&billno&"','"&equipno&"',substr('"&equipno&"',1,3),substr('"&equipno&"',1,6),'"&outbillno1&"','"&equipfreq1&"','"&otherindex1&"','"&price1&"','"&amntmoney1&"','"&remarks1&"',"&equipamount&")"
'                        response.write(sqlstr1)
'                        response.end
			conn.execute(sqlstr1)
		end if
	next

end if
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>完工清单录入 </title>
</head>

<body>
<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{
if (theForm.T0.value == "")
  {
    alert("请输入完工时间，如19980101!");
    theForm.T0.focus();
    return (false);
  }  
if (theForm.T1n.value == "")
  {
    alert("请输入设备数量!");
    theForm.T1n.focus();
    return (false);
  }  
//if (theForm.T11.value == "")
//  {
//    alert("请输入完工设备编号!");
//    theForm.T11.focus();
//    return (false);
//  } 
  return (true);
}
// --></script>
<%if fillflag="1" then%>
<script Language="JavaScript"><!--
alert("成功填完完工清单<%=billno%>，返回主页面!");
location.replace("introduce.asp");
//--></script>
<%end if%>

<h2 align="center">完工清单录入单</h2>

<p align="center"><a href="introduce.asp">回主页面</a></p>

<form method="POST" action="equip_projbill.asp" onsubmit="return(FrontPage_Form1_Validator(this))" name="Form1">
  <table cellspacing=0 border="1" width="100%">
    <tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">完工单编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">信息部编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">分公司</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">基站</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">项目编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">完工日期*</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">安装材料费用</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">低值耗品费用</font></td>
    </tr>
    <tr>
      <td align="center"><%=billnum%></td>
      <td align="center"><%=session("infodeptno_projbill")%></td>
      <td align="center"><%=session("companyname")%></td>
      <td align="center"><select name="Dstation" size="1">
<%Do while not RSstationname.EOF	 %>        <option value="<%=RSstationname("id")%>"><%=RSstationname("name")%> </option>
<%RSstationname.movenext%><%loop%>      </select></font></td>
      <td align="center"><input type="text" name="T10" size="10" maxlength="12"></td>
      <td align="center"><input type="text" name="T0" size="8" maxlength="8"></td>
      <td align="center"><input type="text" name="T2" size="8" maxlength="15"></td>
      <td align="center"><input type="text" name="T3" size="8" maxlength="15"></td>
    </tr>
    <tr align="center">
      <td colspan="2" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">详细地址</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">经度</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">纬度</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填表日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填表人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">分公司工程部负责人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">分公司财务部经理</font></td>
    </tr>
    <tr align="center">
      <td colspan="2"><input type="text" name="T4" size="15" maxlength="50"></td>
      <td align="center"><input type="text" name="T5" size="8" maxlength="20"></td>
      <td align="center"><input type="text" name="T6" size="8" maxlength="20"></td>
      <td align="center"><%=session("today")%></td>
      <td align="center"><%=session("username")%></td>
      <td align="center"><%if session("userlevel")="2" then%><input type="text" name="T9" size="8" value="<%=session("username")%>"><%else%>&nbsp;<%end if%></td>
      <td align="center">&nbsp;</td>
    </tr>
  </table>
<p align="left"><small>注：如果有设备编号，则不必填设备名称、规格及数量。</small></p>
  <div align="center"><center><table cellspacing=0 border="1" width="100%">
    <tr>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备名称</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备规格</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">数量</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">出库单号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">安装频率</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">其他指标</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">单价</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">金额</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">备注</font></td>
    </tr>
<%
EquipfreqStr="<option></option>"&FUT_ListEquipDetail("","freq")
EquipnameStr="<option></option>"&FUT_ListEquipDetail("1","equipname")
set RSequipspec=conn.execute("select equipspec.id,equipspec.name as name1,equipname.name as name from ess.equipname,ess.equipspec where equipname.id=nameid and type='1' and equipspec.name<>'无' order by nameid")
EquipspecStr="<option value=""001""></option>"
do while not RSequipspec.EOF
	EquipspecStr=EquipspecStr&Chr(10)&"<option value="""&right(RSequipspec("id"),3)&""">"&RSequipspec("name")&RSequipspec("name1")&"</option>"
	RSequipspec.movenext
loop
RSequipspec.Close
Set RSequipspec=Nothing
for i=1 to 18
%>
   <tr>
      <td align="center"><%=i%>.<input type="text" name="T<%=i%>1" size="10" maxlength="11" ></td>
      <td align="center"><select name="Dn<%=i%>" size="1">
<%=EquipnameStr%></select></td>
      <td align="center"><select name="Ds<%=i%>" size="1">
<%=EquipspecStr%></select></td>
      <td align="center"><input type="text" name="T<%=i%>n" size="4" maxlength=10></td>
      <td align="center"><input type="text" name="T<%=i%>2" size="10" maxlength="8"></td>
      <td align="center"><select name="D1<%=i%>" size="1">
<%=EquipfreqStr%></select></td>
      <td align="center"><input type="text" name="T<%=i%>3" size="8" maxlength="20"></td>
      <td align="center"><input type="text" name="T<%=i%>4" size="4" maxlength=8></td>
      <td align="center"><input type="text" name="T<%=i%>5" size="4" maxlength=8></td>
      <td align="center"><input type="text" name="T<%=i%>6" size="10" maxlength="20"></td>
    </tr>
<%next%>
  </table>
  <p><input type="submit" value="确定" name="B1">&nbsp;&nbsp;&nbsp; <input type="reset" value="重填" name="B2"> </p>
  </center></div>
</form>

<table cellspacing=0 border="0" width="83%" cellspacing="0" cellpadding="0">
  <tr>
    <td width="100%"><p align="center"><strong>注&nbsp; 意</strong></td>
  </tr>
  <tr>
    <td width="100%">1.主表中完工日期，填表人为必填项目。</td>
  </tr>
</table>
</center></div>
<!--#include file="page_tailer.inc" -->
</body>
</html>
