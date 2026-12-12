<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
detail=Request.Form("R1")

billno =session("tranarray")(0)
indateform = session("tranarray")(1)
indateto = session("tranarray")(2)
stationid = session("tranarray")(3)
inclass = session("tranarray")(4)

'billno =Request.Form("DC3")
'indateform = Request.Form("DC1")
'indateto = Request.Form("DC2")
'stationid = Request.Form("D1")
'inclass = Request.Form("DC4")
Set RS=Conn.Execute("select billno,indate,companyid,inclass,stationid,boxbillno,dealwith,warehoust,handle,finance from ess.inbill where companyid='"&session("company")&"' and cancelflag is null and (billno='"&billno&"' or '"&billno&"' is null) and (indate >='"&indateform&"' or '"&indateform&"' is null) and (indate <='"&indateto&"' or '"&indateto&"' is null) and (stationid='"&stationid&"' or '"&stationid&"' is null) and (inclass='"&inclass&"' or '"&inclass&"' is null)  order by billno desc")
%> 
<html>

<head>
<title>查询入库单</title>
</head>

<body>

<h2 align="center">查询入库单</h2>
<p align="center"><a href="introduce.asp">回到主页面</a></p>

<form method="POST" align="center" action="query_inbill_step2.asp">
  <div align="center"><center><table cellspacing=0 border="1" width="100%">
    <tr>
      <td align="center" bgcolor="#FFFF00"><font size="2">查看项目表</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">入库单号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">入库日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">分公司</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">入库类型</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">入库基站</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">装箱单号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">制单人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">仓管员</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">交货人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">财务单据编号</font></td>
    </tr>
<% Do While Not RS.EOF %>
    <tr>
      <td align="center"><input type="radio" value="<% = RS(0) %>" name="R1"></td>
      <td align="center"><% = FUT_NullToSpace(RS(0)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(1)) %></td>
      <td align="center"><% = session("companyname") %></td>
      <td align="center"><% = FUT_GetEquipDetailFromID(RS("inclass"),"inclass") %></td>
      <td align="center"><% = FUT_GetEquipDetailFromID(RS("stationid"),"station") %></td>
      <td align="center"><% = FUT_NullToSpace(RS(5)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(6)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(7)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(8)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(9)) %></td>
    </tr>
<%
  RS.MoveNext 
   Loop 
   RS.Close
%>
  </table>
<!--#include file="submit.htm" -->
  </center></div><p>　</p>
<%if detail<>"" then
	Set RSdetail = Conn.Execute("select contractno,equipid,equipname,equipspec,freqseg,equipfreq,unit,amount,moneykind,price,rmbprice,sign,remarks from ess.inbillitem where billno='"&detail&"'")
%>
<table cellspacing=0 border="1" width="150%">
  <tr align="center">
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">合同号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备编号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备名称</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">规格型号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备频段</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备频率</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">单位</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">数量</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">币种</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">原币金额</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">人民币单价</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">资产性质</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">备注</font></td>
  </tr>
<% Do While Not RSdetail.EOF %>
  <tr>
    <td align="center"><% = FUT_NullToSpace(RSdetail(0)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(1)) %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("equipname"),"equipname") %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("equipspec"),"equipspec") %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("equipfreq"),"freq") %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("freqseg"),"freqseg") %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(6)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(7)) %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("moneykind"),"moneykind") %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(9)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(10)) %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("sign"),"sign") %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(12)) %></td>
  </tr>
<% 
 RSdetail.MoveNext 
 Loop 
 RSdetail.Close
%>
</table>

<%end if%>
</body>
</html>
