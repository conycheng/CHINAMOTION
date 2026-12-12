<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<%
 dim localarray(10)
 billno =Request.Form("DC3")
 outDateform = Request.Form("DC1")
 outDateto = Request.Form("DC2")
 stationid = Request.Form("D1")
 inclass = Request.Form("DC4")
 localarray(0) = billno
 localarray(1) = outDateform
 localarray(2) = outDateto
 localarray(3) = stationid
 localarray(4) = inclass
 session("tranarray") = localarray
 Response.Redirect "query_outbill_step2.asp"
%>