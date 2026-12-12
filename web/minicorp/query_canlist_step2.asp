<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
detail=Request.Form("R1")

billno =session("tranarray")(0)
indateform = session("tranarray")(1)
indateto = session("tranarray")(2)
stationid = session("tranarray")(3)
inclass = session("tranarray")(4)
no =session("tranarray")(5)
equipname = session("tranarray")(6)
equipspec = session("tranarray")(7)
equipfreq = session("tranarray")(8)
freqseg = session("tranarray")(9)

'Set RS=Conn.Execute("select billno,indate,companyid,inclass,stationid,boxbillno,dealwith,warehoust,handle,finance from ess.inbill where companyid='"&session("company")&"' and cancelflag is null and (billno='"&billno&"' or '"&billno&"' is null) and (indate >='"&indateform&"' or '"&indateform&"' is null) and (indate <='"&indateto&"' or '"&indateto&"' is null) and (stationid='"&stationid&"' or '"&stationid&"' is null) and (inclass='"&inclass&"' or '"&inclass&"' is null)  order by billno desc")
'response.write("select equipcan.billno,companyid,inclass,candate,indate,reporter,subssign,headsign,verfyflag,verfydate,maintain,stationid,equipname,equipspec,freqseg,equipfreq,unit,qty,id,outno,seriesno,remarks from ess.equipcan,ess.equipcanitem where equipcan.billno = equipcanitem.billno and companyid='"&session("company")&"' and cancelflag is null   and (equipcan.billno='"&billno&"' or '"&billno&"' is null)   and (indate >='"&indateform&"' or '"&indateform&"' is null)   and (indate <='"&indateto&"' or '"&indateto&"' is null)   and (stationid='"&stationid&"' or '"&stationid&"' is null)   and (inclass='"&inclass&"' or '"&inclass&"' is null)    and (id ='"&no&"' or '"&no&"' is null)    and (equipname='"&equipname&"' or '"&equipname&"' is null)    and (equipspec='"&equipspec&"' or '"&equipspec&"' is null)    and (equipfreq='"&equipfreq&"' or '"&equipfreq&"' is null)    and (freqseg='"&freqseg&"' or '"&freqseg&"' is null) order by billno desc")
'response.end
Set RS=Conn.Execute("select equipcan.billno,companyid,inclass,candate,indate,reporter,subssign,headsign,verfyflag,verfydate,maintain,stationid,equipname,equipspec,freqseg,equipfreq,unit,qty,id,outno,seriesno,remarks from ess.equipcan,ess.equipcanitem where equipcan.billno = equipcanitem.billno and companyid='"&session("company")&"' and cancelflag is null   and (equipcan.billno='"&billno&"' or '"&billno&"' is null)   and (indate >='"&indateform&"' or '"&indateform&"' is null)   and (indate <='"&indateto&"' or '"&indateto&"' is null)   and (stationid='"&stationid&"' or '"&stationid&"' is null)   and (inclass='"&inclass&"' or '"&inclass&"' is null)    and (id ='"&no&"' or '"&no&"' is null)    and (equipname='"&equipname&"' or '"&equipname&"' is null)    and (equipspec='"&equipspec&"' or '"&equipspec&"' is null)    and (equipfreq='"&equipfreq&"' or '"&equipfreq&"' is null)    and (freqseg='"&freqseg&"' or '"&freqseg&"' is null) order by billno desc")
'response.end
%> 
<html>

<head>
<title>查询退库设备明细</title>
</head>

<body>

<h2 align="center">查询退库设备明细</h2>
<p align="center"><a href="introduce.asp">回到主页面</a></p>

<form method="POST" align="center" action="query_inbill_step2.asp">
  <div align="center"><center><table cellspacing=0 border="1" width="220%">
    <tr>
        <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">退库单编号</font></td>
        <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">分公司</font></td>
        <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">退库类型</font></td>
        <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">申请日期</font></td>
        <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">退库日期</font></td>
        <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">填报人</font></td>
        <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">分公司工程部签名</font></td>
        <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">审核人</font></td>
        <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">审核结果</font></td>
        <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">审核日期</font></td>
        <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">报修单号</font></td>
        <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">基站名称</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备名称</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">规格型号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备频段</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备频率</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">单位</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">数量</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备编号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">出厂编号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">机身序列号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">备注</font></td>
    </tr>
<% Do While Not RS.EOF %>
    <tr>
      <td align="center"><% = FUT_NullToSpace(RS(0)) %></td>
      <td align="center"><%=session("companyname")%></td>
      <td align="center"><%if RS("inclass")=2 then%>分公司好设备退库<%elseif RS("inclass")=3 then%>分公司维修好设备退库<%elseif RS("inclass")=4 then%>分公司待维修设备退库<%elseif RS("inclass")=5 then%>分公司报废设备退库<%end if%></td>
      <td align="center"><% = FUT_NullToSpace(RS(3)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(4)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(5)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(6)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(7)) %></td>
      <td align="center"><%if RS(8)="1" then%>批准<%elseif RS(8)="0" then%>不批准<%else%>&nbsp;<%end if%></td>
      <td align="center"><% = FUT_NullToSpace(RS(9)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS("maintain")) %></td>
      <td align="center"><% = FUT_GetEquipDetailFromID(RS("stationid"),"station")%></td>
      <td align="center"><% = FUT_GetEquipDetailFromID(RS("equipname"),"equipname") %></td>
      <td align="center"><% = FUT_GetEquipDetailFromID(RS("equipspec"),"equipspec") %></td>
      <td align="center"><% = FUT_GetEquipDetailFromID(RS("freqseg"),"freqseg") %></td>
      <td align="center"><% = FUT_GetEquipDetailFromID(RS("equipfreq"),"freq") %></td>
      <td align="center"><% = FUT_NullToSpace(RS("unit")) %></td>
      <td align="center"><% = FUT_NullToSpace(RS("qty")) %></td>
      <td align="center"><% = FUT_NullToSpace(RS("id")) %></td>
      <td align="center"><% = FUT_NullToSpace(RS("outno")) %></td>
      <td align="center"><% = FUT_NullToSpace(RS("seriesno")) %></td>
      <td align="center"><% = FUT_NullToSpace(RS("remarks")) %></td>
    </tr>
<%
  RS.MoveNext 
   Loop 
   RS.Close
%>
  </table>

</body>
</html>
