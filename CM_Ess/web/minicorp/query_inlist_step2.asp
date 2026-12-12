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
'response.write("SELECT INBILL.BILLNO billno, FINANCE, INDATE, INCLASS,STATIONID, EQUIPID, EQUIPNAME, EQUIPSPEC, FREQSEG, EQUIPFREQ, UNIT, AMOUNT, PRICE, MONEYKIND, SUM, RMBPRICE FROM INBILL, INBILLITEM WHERE ( INBILL.BILLNO = INBILLITEM.BILLNO ) and companyid='"&session("company")&"' and cancelflag is null and (inbill.billno='"&billno&"' or '"&billno&"' is null) and (indate >='"&indateform&"' or '"&indateform&"' is null) and (indate <='"&indateto&"' or '"&indateto&"' is null) and (stationid='"&stationid&"' or '"&stationid&"' is null) and (inclass='"&inclass&"' or '"&inclass&"' is null)  and (equipid='"&no&"' or '"&no&"' is null)  and (equipname='"&equipname&"' or '"&equipname&"' is null)  and (equipspec='"&equipspec&"' or '"&equipspec&"' is null)  and (equipfreq='"&equipfreq&"' or '"&equipfreq&"' is null)  and (freqseg='"&freqseg&"' or '"&freqseg&"' is null)  order by billno desc")
'response.end
Set RS=Conn.Execute("SELECT INBILL.BILLNO billno, FINANCE, INDATE, INCLASS,STATIONID,dealwith, EQUIPID, EQUIPNAME, EQUIPSPEC, FREQSEG, EQUIPFREQ, UNIT, AMOUNT, PRICE, MONEYKIND, price, RMBPRICE FROM INBILL, INBILLITEM WHERE ( INBILL.BILLNO = INBILLITEM.BILLNO ) and companyid='"&session("company")&"' and cancelflag is null and (inbill.billno='"&billno&"' or '"&billno&"' is null) and (indate >='"&indateform&"' or '"&indateform&"' is null) and (indate <='"&indateto&"' or '"&indateto&"' is null) and (stationid='"&stationid&"' or '"&stationid&"' is null) and (inclass='"&inclass&"' or '"&inclass&"' is null)  and (equipid='"&no&"' or '"&no&"' is null)  and (equipname='"&equipname&"' or '"&equipname&"' is null)  and (equipspec='"&equipspec&"' or '"&equipspec&"' is null)  and (equipfreq='"&equipfreq&"' or '"&equipfreq&"' is null)  and (freqseg='"&freqseg&"' or '"&freqseg&"' is null)  order by billno desc")
%> 
<html>

<head>
<title>查询入库单明细</title>
</head>

<body>

<h2 align="center">查询入库单明细</h2>
<p align="center"><a href="introduce.asp">回到主页面</a></p>

<form method="POST" align="center" action="query_inbill_step2.asp">
  <div align="center"><center><table cellspacing=0 border="1" width="140%">
    <tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">入库单号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">财务单据编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">入库日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">入库类型</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">入库基站</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">制单人</font></td>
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
    </tr>
<% Do While Not RS.EOF %>
    <tr>
      <td align="center"><% = FUT_NullToSpace(RS("billno")) %></td>
      <td align="center"><% = FUT_NullToSpace(RS("FINANCE")) %></td>
      <td align="center"><% = FUT_NullToSpace(RS("INDATE")) %></td>
      <td align="center"><% = FUT_GetEquipDetailFromID(RS("inclass"),"inclass") %></td>
      <td align="center"><% = FUT_GetEquipDetailFromID(RS("stationid"),"station") %></td>
      <td align="center"><% = FUT_NullToSpace(RS("dealwith")) %></td>
      <td align="center"><% = FUT_NullToSpace(RS("EQUIPID")) %></td>
      <td align="center"><% = FUT_GetEquipDetailFromID(RS("equipname"),"equipname") %></td>
      <td align="center"><% = FUT_GetEquipDetailFromID(RS("equipspec"),"equipspec") %></td>
      <td align="center"><% = FUT_GetEquipDetailFromID(RS("freqseg"),"freqseg") %></td>
      <td align="center"><% = FUT_GetEquipDetailFromID(RS("equipfreq"),"freq") %></td>
      <td align="center"><% = FUT_NullToSpace(RS("UNIT")) %></td>
      <td align="center"><% = FUT_NullToSpace(RS("amount")) %></td>
      <td align="center"><% = FUT_GetEquipDetailFromID(RS("moneykind"),"moneykind") %></td>
      <td align="center"><% = FUT_NullToSpace(RS("price")) %></td>
      <td align="center"><% = FUT_NullToSpace(RS("rmbprice")) %></td>
    </tr>
<%
  RS.MoveNext 
   Loop 
   RS.Close
%>
  </table>

</body>
</html>
