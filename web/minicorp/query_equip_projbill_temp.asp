<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<%
 dim localarray(10)
 billno =Request.Form("DC3")
 VerfyDateform = Request.Form("DC1")
 VerfyDateto = Request.Form("DC2")
 stationid = Request.Form("D1")
 itemno = Request.Form("DC4")
 localarray(0) = billno
 localarray(1) = VerfyDateform
 localarray(2) = VerfyDateto
 localarray(3) = stationid
 localarray(4) = itemno
 session("tranarray") = localarray
 Response.Redirect "query_equip_projbill.asp"
%>