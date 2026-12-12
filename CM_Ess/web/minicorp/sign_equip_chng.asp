<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
if Session("userlevel")="1" then
	Response.Redirect "no_sign.asp"
end if

set RScount=conn.execute("select count(billno) from ess.equipchng where manager is null and companyid='"&session("company")&"' and cancelflag is null")
if RScount(0)=0 then%>
<script Language="JavaScript"><!--
alert("没有需要签名的设备变更登记表，请返回主页面!");
location.replace("introduce.asp");
//--></script>
<%else

delete=Request.Form("R1")
if delete<>"" then
	Conn.execute("update ess.equipchng set manager='"&session("username")&"' where billno='"&delete&"' ")
end if
Set RS = Conn.Execute("select * from ess.equipchng where manager is null and companyid='"&session("company")&"' and cancelflag is null order by billno desc")

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>变更登记表签名</title>
</head>

<body>
<%if delete<>"" then%>
<script Language="JavaScript"><!--
alert("成功签名设备变更登记表<%=delete%>！");
location.replace("sign_equip_chng.asp");
// --></script>
<%else%>

<h2 align="center">变更登记表签名</h2>

<a href="introduce.asp">

<p align="center">返回主页面</a></p>

<form method="POST" action="sign_equip_chng.asp">
<div align="center"><center><table cellspacing=0 border="1" width="100%">
    <tr align="center">
      <td align="center" bgcolor="#FFFF00">详细</td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>">登记表编号</td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>">公司</td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>">基站</td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>">变更时间</td>
      <td bgcolor="<%=Default_TitleBGColor%>">填表人</td>
      <td bgcolor="<%=Default_TitleBGColor%>">填表时间</td>
      <td align="center" bgcolor="#FFFF00">签名</td>
    </tr>
<% Do While Not RS.EOF %>
    <tr align="center">
      <td align="center"><input type="radio" value="<%=RS("billno")%>" name="detail"></td>
      <td><%=RS("billno")%></td>
      <td><%=session("companyname")%></td>
      <td><%=FUT_GetEquipDetailFromID(RS("stationid"),"station")%></td>
      <td><%=FUT_NullToSpace(RS("chngdate"))%></td>
      <td><%=RS("dealwith")%></td>
      <td><%=RS("workdate")%></td>
      <td align="center"><input type="radio" value="<%=RS("billno")%>" name="R1"></td>
    </tr>
<%
 RS.MoveNext 
 Loop 
 RS.Close
%>
</table>
</center></div>
<p align="center"><input type="submit" value="确定" name="B1">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <input type="reset" value="取消" name="B2"></p>
</form>
<%
detail=Request.Form("detail")
if detail<>"" and detail<>delete then
	Set RS = Conn.Execute("select * from ess.equipchng where billno='"&detail&"'")
	Set RSdealtype = Conn.Execute("select name from ess.dealtype where id='"&RS("dealtype")&"'")
%>
  <div align="center"><center>
<p>变更登记表</p>
<table cellspacing=0 border="1" width="100%">
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>">登记表编号</td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>">公司</td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>">基站</td>
      <td bgcolor="<%=Default_TitleBGColor%>">填表人</td>
      <td bgcolor="<%=Default_TitleBGColor%>">填表时间</td>
      <td bgcolor="<%=Default_TitleBGColor%>">工程部负责人</td>
      <td bgcolor="<%=Default_TitleBGColor%>">审核人</td>
      <td bgcolor="<%=Default_TitleBGColor%>">审核结果</td>
      <td bgcolor="<%=Default_TitleBGColor%>">审核日期</td>
    </tr>
    <tr align="center">
      <td><%=RS("billno")%></td>
      <td><%=session("companyname")%></td>
      <td><%=FUT_GetEquipDetailFromID(RS("stationid"),"station")%></td>
      <td><%=RS("dealwith")%></td>
      <td><%=RS("workdate")%></td>
      <td><%=FUT_NullToSpace(RS("manager"))%></td>
      <td><%=FUT_NullToSpace(RS("verify"))%></td>
      <td><%if RS("verfyflg")="1" then%>批准<%elseif RS("verfyflg")="0" then%>不批准<%else%>&nbsp;<%end if%></td>
      <td><%=FUT_NullToSpace(RS("verfydate"))%></td>
    </tr>
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>">变更时间</td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>">变更设备编号</td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>">原设备编号</td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>">原设备处理</td>
      <td bgcolor="<%=Default_TitleBGColor%>">生产厂家</td>
      <td bgcolor="<%=Default_TitleBGColor%>">更换原因</td>
      <td bgcolor="<%=Default_TitleBGColor%>" colspan="3">备注</td>
    </tr>
    <tr align="center">
      <td><%=FUT_NullToSpace(RS("chngdate"))%></td>
      <td><%=FUT_NullToSpace(RS("equipno"))%></td>
      <td><%=RS("preequipno")%></td>
      <td><%=RSdealtype(0)%></td>
      <td><%=FUT_NullToSpace(RS("producer"))%></td>
      <td><%=RS("reason")%></td>
      <td colspan="3"><%=FUT_NullToSpace(RS("remark"))%></td>
    </tr>
    <tr align="center">
      <td bgcolor="<%=Default_TitleBGColor%>">原设备名称</td>
      <td bgcolor="<%=Default_TitleBGColor%>">原设备型号</td>
      <td bgcolor="<%=Default_TitleBGColor%>">变更设备名称</td>
      <td bgcolor="<%=Default_TitleBGColor%>">变更设备型号</td>
      <td bgcolor="<%=Default_TitleBGColor%>">变更设备频率</td>
      <td bgcolor="<%=Default_TitleBGColor%>" colspan="2">附件说明</td>
      <td bgcolor="<%=Default_TitleBGColor%>" colspan="2">技术指标说明及测试</td>
    </tr>
    <tr align="center">
      <td><%=FUT_GetEquipDetail(RS("preequipno"),"equipname")%></td>
      <td><%=FUT_GetEquipDetail(RS("preequipno"),"equipspec")%></td>
      <td><%=FUT_GetEquipDetail(RS("equipno"),"equipname")%></td>
      <td><%=FUT_GetEquipDetail(RS("equipno"),"equipspec")%></td>
      <td><%=FUT_GetEquipDetailFromID(RS("equipfreq"),"freq")%></td>
      <td colspan="2"><%=FUT_NullToSpace(RS("Appendix"))%></td>
      <td colspan="2"><%=FUT_NullToSpace(RS("Target"))%></td>
    </tr>
  </table>
  </center></div>
<%
	RS.Close
end if
end if
end if
%>
<!--#include file="page_tailer.inc" -->
</body>
</html>