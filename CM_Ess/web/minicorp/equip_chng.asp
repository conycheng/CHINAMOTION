<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
set RSno=conn.execute("select lpad(max(billno)+1,8,'0') from ess.equipchng")
set RSnocount=conn.execute("select count(billno) from ess.equipchng")
bool_val = RSnocount(0)
if Clng(bool_val)=0 then
	billno="00000001"
else
	billno=RSno(0)
end if
session("billno")=billno

set RSdealtype=conn.execute("select id,name from ess.dealtype")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>设备变更登记表录入1</title>
</head>

<body>
<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{

  if (theForm.T1.value == "")
  {
    alert("请输入变更时间!如：19990101");
    theForm.T1.focus();
    return (false);
  }
if (theForm.T6.value == "")
  {
    alert("请输入更换原因!");
    theForm.T6.focus();
    return (false);
  }
    return (true);
}
// --></script> 
<div align="center"><center>
　<form action="equip_chng_step2.asp" method="post"
    onsubmit="return FrontPage_Form1_Validator(this)" name="FrontPage_Form1">
<h2 align="center">设备变更登记表录入单</h2>
<table cellspacing=0 border="1" width="700">
        <tr>
          <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size=2>登记表编号</font></td>
          <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size=2>公司</font></td>
          <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size=2>变更基站</font></td>
          <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size=2>变更时间*</font></td>
          <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size=2>填表时间</font></td>
          <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size=2>填表人</font></td>
        </tr>
        <tr align="center">
          <td align="center"><%=billno%></td>
          <td align="center"><%=session("companyname")%></font></td>
          <td align="center"><select name="D1" size="1">
		<%=FUT_ListEquipDetail(session("company"),"station")%>
          </select></td>
          <td align="center"><input type="text" name="T1" size="8" maxlength="8"></td>
          <td align="center"><%=session("today")%></td>
          <td align="center"><%=session("username")%></td>
        </tr>
        <tr align="center">
          <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size=2>原设备编号</font></td>
          <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size=2>变更(新)设备编号*</font></td>
          <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size=2>新设备频率</font></td>
          <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size=2>原设备处理方式</font></td>
          <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size=2>生产厂家</font></td>
          <td bgcolor="<%=Default_TitleBGColor%>" colspan="2" align="center"><div align="center"><center><p><font size=2>更换原因*</font></td>
        </tr>
        <tr align="center">
          <td align="center"><input type="text" name="T3" size="10" maxlength="11"></td>
          <td align="center"><input type="text" name="T2" size="10" maxlength="11"></td>
          <td align="center" width="116"><select name="D2" size="1"><option></option>
	<%=FUT_ListEquipDetail("","freq")%></select></td>
          <td align="center"><select name="D3" size="1">
<%Do while not RSdealtype.EOF	 %>            <option value="<%=RSdealtype("id")%>"><%=RSdealtype("name")%> </option>
<%RSdealtype.movenext%><%loop%>          </select></td>
          <td align="center"><input type="text" name="T5" size="12"
          maxlength="30"></td>
          <td align="center" colspan="2"><input type="text" name="T6" size="20" maxlength="50"></td>
        </tr>
        <tr align="center">
          <td bgcolor="<%=Default_TitleBGColor%>" align="center" colspan="2"><font size="2">附件说明</font></td>
          <td bgcolor="<%=Default_TitleBGColor%>" colspan="2" align="center"><font size="2">技术指标说明及测试</font></td>
          <td bgcolor="<%=Default_TitleBGColor%>" colspan="3" align="center"><font size=2>备注</font></td>
        </tr>
        <tr>
          <td align="center" colspan="2"><input type="text" name="T10" size="30"></td>
          <td colspan="2" align="center"><input type="text" name="T11" size="30"></td>
          <td align="center" colspan="3"><input type="text" name="T7" size="30" maxlength="50"></td>
        </tr>
      </table>
<p><input type="submit" value="确定" name="B1">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <input type="reset" value="重填" name="B2"> </p>
    </form>
</center></div>
<!--#include file="page_tailer.inc" -->
</body>
</html>
