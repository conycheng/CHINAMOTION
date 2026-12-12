<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- common -->
<%@ page contentType="text/html; charset=gb2312" %>

<%@
page import="
        java.io.*,
        javax.servlet.*,
        java.util.*,
        javax.servlet.http.*,
        client.cm.ebms.cmc.share.*,
        java.awt.image.*,
        java.awt.print.*,
        java.awt.*,
        com.sun.image.codec.jpeg.*
        "
%>
<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
</head>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript"src="/cms/js/buttonshare.js"></script>

<body bgcolor="#FFFFFF" class="bgpicture" text="#000000">
<form name="form1" method="post" action="">
  <p align="center"> 
    <input type="button" onfocus=clickbutton(this) name="b_print" value="换货交易单打印" onClick=submitform("prn_exchange_goods.jsp")>
  </p>
  <p align="center"> 
    <input type="button" onfocus=clickbutton(this) name="Submit2" value="备机借用登记表打印" onClick=submitform("prn_spare_register.jsp")>
  </p>
  <p align="center"></p>
  <p align="center"> 
    <input type="button" onfocus=clickbutton(this) name="Submit3" value="交易单打印" onClick=submitform("prn_transaction.jsp")>
  </p>
  <p align="center">
    <input type="button" onfocus=clickbutton(this) name="Submit4" value="损益单打印" onClick=submitform("prn_loss.jsp")>
  </p>
  <p align="center">
    <input type="button" onfocus=clickbutton(this) name="Submit5" value="CMC采购定单打印" onClick=submitform("prn_orderform.jsp")>
  </p>
  <p align="center">
    <input type="button" onfocus=clickbutton(this) name="Submit6" value="CMC系统入库单打印" onClick=submitform("prn_instore.jsp")>
  </p>
  <p align="center">
    <input type="button" onfocus=clickbutton(this) name="Submit7" value="CMC调拔单打印" onClick=submitform("prn_move.jsp")>
  </p>
  <p align="center">
    <input type="button" onfocus=clickbutton(this) name="Submit8" value="退厂单打印" onClick=submitform("prn_returnfactory.jsp")>
  </p>
  <p align="center">
    <input type="button" onfocus=clickbutton(this) name="Submit9" value="退货单打印" onClick=submitform("prn_return.jsp")>
  </p>
  <p align="center">
    <input type="button" onfocus=clickbutton(this) name="Submit10" value="红单打印" onClick=submitform("prn_cancel.jsp")>
  </p>
  </form>
</body>
</html>
