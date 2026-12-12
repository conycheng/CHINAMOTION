<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
detail=Request.Form("R1")
billno =session("tranarray")(0)
outdateform = session("tranarray")(1)
outdateto = session("tranarray")(2)
stationid = session("tranarray")(3)
inclass = session("tranarray")(4)

'billno =Request.Form("DC3")
'outdateform = Request.Form("DC1")
'outdateto = Request.Form("DC2")
'stationid = Request.Form("D1")
'inclass = Request.Form("DC4")
Set RS=Conn.Execute("select billno,OutDate,AppealNo,inclass,CompanyId,stationid,ProjectNo,ItemNo,PlanFlag,DepIncharge,handle,Warehoust,Dealwith,FINANCE from ess.outbill where companyid='"&session("company")&"' and cancelflag is null and (billno='"&billno&"' or '"&billno&"' is null) and (outdate >='"&outdateform&"' or '"&outdateform&"' is null) and (outdate <='"&outdateto&"' or '"&outdateto&"' is null) and (stationid='"&stationid&"' or '"&stationid&"' is null) and (inclass='"&inclass&"' or '"&inclass&"' is null)  order by billno desc")
%> 
<html>

<head>
<title>查询出库单</title>
</head>

<body>

<h2 align="center">查询出库单</h2>
<p align="center"><a href="introduce.asp">回到主页面</a></p>

<form method="POST" align="center" action="query_outbill_step2.asp">
  <div align="center"><center><table cellspacing=0 border="1" width="140%">
    <tr>
      <td align="center" bgcolor="#FFFF00"><font size="2">查看项目表</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">财务单据编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">出库单号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">出库日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">申领单号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">出库类型</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">领用部门</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">项目编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">部门负责人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">领用人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">仓管员</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">制单人</font></td>
    </tr>
<% Do While Not RS.EOF %>
    <tr>
      <td align="center"><input type="radio" value="<% = RS(0) %>" name="R1"></td>
      <td align="center"><% = FUT_NullToSpace(RS(13)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(0)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(1)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(2)) %></td>
      <td align="center"><% = FUT_GetEquipDetailFromID(RS("inclass"),"outclass") %></td>
      <td align="center"><% = session("companyname") %></td>
      <td align="center"><% = FUT_NullToSpace(RS(7)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(9)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(10)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(11)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(12)) %></td>
    </tr>
<%
  RS.MoveNext 
   Loop 
   RS.Close
%>
    <tr>
      <td align="center" colspan="13"><input type="submit"
      value="确定" name="B1">&nbsp;&nbsp;&nbsp; <input type="reset" value="取消" name="B2"></td>
    </tr>
  </table>
  </center></div><p>　</p>
<%if detail<>"" then
	Set RSdetail = Conn.Execute("select EquipNo,EquipName,equipspec,equipfreq,stationid,SeriesNo,sign,unit,amount,IsChange,CostStyle,Remarks,sign from ess.outbillitem where billno='"&detail&"'")
%>
<table cellspacing=0 border="1" width="150%">
  <tr align="center">
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备编号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备名称</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">规格型号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备频段</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">基站代码</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">机身序列号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">单位</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">数量</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">换机标志</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">费用类别</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">备注</font></td>
  </tr>
<% Do While Not RSdetail.EOF %>
  <tr>
    <td align="center"><% = FUT_NullToSpace(RSdetail(0)) %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("equipname"),"equipname") %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("equipspec"),"equipspec") %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("equipfreq"),"freq") %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("stationid"),"station")%></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(5)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail("unit")) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail("amount")) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail("IsChange")) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail("CostStyle")) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail("remarks")) %></td>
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
