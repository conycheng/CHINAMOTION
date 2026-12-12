<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<%
 dim localarray(10)
 billno =Request.Form("DC3")
 inDateform = Request.Form("DC1")
 inDateto = Request.Form("DC2")
 stationid = Request.Form("D1")
 inclass = Request.Form("DC4")
 no =Request.Form("DL1")
 equipname =Request.Form("DL2")
 equipspec =Request.Form("DL3")
 equipfreq =Request.Form("DL4")
 freqseg  =Request.Form("DL5")
 localarray(0) = billno
 localarray(1) = inDateform
 localarray(2) = inDateto
 localarray(3) = stationid
 localarray(4) = inclass
 localarray(5) = no
 localarray(6) = equipname
 localarray(7) = equipspec
 localarray(8) = equipfreq
 localarray(9) = freqseg
 
 session("tranarray") = localarray
 Response.Redirect "query_canlist_step2.asp"
%>