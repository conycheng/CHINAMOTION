<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
detail=Request.Form("R1")

billno =session("tranarray")(0)
indateform = session("tranarray")(1)
indateto = session("tranarray")(2)
stationid = session("tranarray")(3)
no =session("tranarray")(5)
equipname = session("tranarray")(6)
equipspec = session("tranarray")(7)
equipfreq = session("tranarray")(8)
freqseg = session("tranarray")(9)

'Set RS=Conn.Execute("select billno,indate,companyid,inclass,stationid,boxbillno,dealwith,warehoust,handle,finance from ess.OUTBILL where companyid='"&session("company")&"' and cancelflag is null and (billno='"&billno&"' or '"&billno&"' is null) and (indate >='"&indateform&"' or '"&indateform&"' is null) and (indate <='"&indateto&"' or '"&indateto&"' is null) and (stationid='"&stationid&"' or '"&stationid&"' is null) and (inclass='"&inclass&"' or '"&inclass&"' is null)  order by billno desc")
'response.write("select projbill.billno,projbill.infodeptno,projbill.stationid,projbill.overdate,projbill.itemno,projbill.stuffcost,projbill.lwvalecost,projbill.address,projbill.longitude,projbill.latitude,projbill.dealwith,projbill.filldate,projbill.smanager,projbill.sfinances,projbill.verfydate,projbillitem.outbillno,projbillitem.equipno,equipment.equipname,equipment.equipspec,equipment.freqseg,equipment.equipfreq,projbillitem.otherindex,projbillitem.price,projbillitem.amntmoney,projbillitem.remarks from ess.projbill,ess.projbillitem,equipment  where id = EQUIPNO and projbill.billno = projbillitem.billno and projbill.companyid='"&session("company")&"' and cancelflag is null and (projbill.billno='"&billno&"' or '"&billno&"' is null) and (verfydate >='"&indateform&"' or '"&indateform&"' is null)  and (verfydate <='"&indateto&"' or '"&indateto&"' is null) and (projbill.stationid='"&stationid&"' or '"&stationid&"' is null)   and (equipno='"&no&"' or '"&no&"' is null)  and (equipment.equipname='"&equipname&"' or '"&equipname&"' is null)  and (equipment.equipspec='"&equipspec&"' or '"&equipspec&"' is null)  and (equipment.equipfreq='"&equipfreq&"' or '"&equipfreq&"' is null)  and (equipment.freqseg='"&freqseg&"' or '"&freqseg&"' is null)  order by projbill.billno desc")
'response.end
Set RS=Conn.Execute("select projbill.billno,projbill.infodeptno,projbill.stationid,projbill.overdate,projbill.itemno,projbill.stuffcost,projbill.lwvalecost,projbill.address,projbill.longitude,projbill.latitude,projbill.dealwith,projbill.filldate,projbill.smanager,projbill.sfinances,projbill.verfydate,projbillitem.outbillno,projbillitem.equipno,equipment.equipname,equipment.equipspec,equipment.freqseg,equipment.equipfreq,projbillitem.otherindex,projbillitem.price,projbillitem.amntmoney,projbillitem.remarks from ess.projbill,ess.projbillitem,equipment  where id = EQUIPNO and projbill.billno = projbillitem.billno and projbill.companyid='"&session("company")&"' and cancelflag is null and (projbill.billno='"&billno&"' or '"&billno&"' is null) and (verfydate >='"&indateform&"' or '"&indateform&"' is null)  and (verfydate <='"&indateto&"' or '"&indateto&"' is null) and (projbill.stationid='"&stationid&"' or '"&stationid&"' is null)   and (equipno='"&no&"' or '"&no&"' is null)  and (equipment.equipname='"&equipname&"' or '"&equipname&"' is null)  and (equipment.equipspec='"&equipspec&"' or '"&equipspec&"' is null)  and (equipment.equipfreq='"&equipfreq&"' or '"&equipfreq&"' is null)  and (equipment.freqseg='"&freqseg&"' or '"&freqseg&"' is null)  order by projbill.billno desc")
%> 
<html>

<head>
<title>查询完工清单明细</title>
</head>

<body>

<h2 align="center">查询完工清单明细</h2>
<p align="center"><a href="introduce.asp">回到主页面</a></p>

<form method="POST" align="center" action="query_outbill_step2.asp">
  <div align="center"><center><table cellspacing=0 border="1" width="240%">
    <tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">完工单编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">信息部编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">分公司</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">基站</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">完工日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">项目编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">安装材料费用</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">低值耗品费用</font></td>
      <td colspan="2" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">详细地址</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">经度</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">纬度</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填表人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填表日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">工程部负责人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">财务部负责人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核结果</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">出库单号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备规格</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">频率</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">频段</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">其他指标</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">单价</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">数量</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">金额</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">备注</font></td>
    </tr>
<% Do While Not RS.EOF %>
    <tr>
      <td align="center"><%=RS("billno")%></td>
      <td align="center"><%=RS("infodeptno")%></td>
      <td align="center"><%=session("companyname")%></td>
      <td align="center"><%=FUT_GetEquipDetailFromID(RS("stationid"),"station")%></td>
      <td align="center"><%=FUT_NullToSpace(RS("overdate"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("itemno"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("stuffcost"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("lwvalecost"))%></td>
      <td colspan="2" align="center"><%=FUT_NullToSpace(RS("address"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("longitude"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("latitude"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("dealwith"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("filldate"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("smanager"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("sfinances"))%></td>
      <td align="center"><%if RS("verfyflg")="1" then%>批准<%elseif RS("verfyflg")="0" then%>不批准<%else%>&nbsp;<%end if%></td>
      <td align="center"><%=FUT_NullToSpace(RS("verfydate"))%></td>
      <td align="center"><%=RSdetail("outbillno")%></td>
      <td align="center"><%=FUT_NullToSpace(RS("equipno"))%></td>
      <td align="center"><%=FUT_GetEquipDetailFromID(RS("equipname"), "equipname")%></td>
      <td align="center"><%=FUT_GetEquipDetailFromID(RS("equipspec"), "equipspec")%></td>
      <td align="center"><%=FUT_GetEquipDetailFromID(RS("equipfreq"), "freq")%></td>
      <td align="center"><%=FUT_GetEquipDetailFromID(RS("freqseg"), "freqseg")%></td>
      <td align="center"><%=FUT_NullToSpace(RSdetail("otherindex"))%></td>
      <td align="center"><%=FUT_NullToSpace(RSdetail("price"))%></td>
      <td align="center"><%if RSdetail("equipno")<>"" then %>1<%else%><%=FUT_NullToSpace(RSdetail("amount"))%><%end if%></td>
      <td align="center"><%=FUT_NullToSpace(RSdetail("amntmoney"))%></td>
      <td align="center"><%=FUT_NullToSpace(RSdetail("remarks"))%></td>
    </tr>
<%
  RS.MoveNext 
   Loop 
   RS.Close
%>
  </table>

</body>
</html>
