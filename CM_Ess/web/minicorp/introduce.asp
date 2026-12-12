<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
set RScount1=conn.execute("select count(appealno) from ess.equipapp where companyid='"&session("company")&"' and subssign is null and cancelflag is null")
flag_1=RScount1(0)

set RScount1_H1=conn.execute("select count(billno) from ess.equipcan where companyid='"&session("company")&"' and subssign is null and cancelflag is null")
flag_1_H1=RScount1_H1(0)

set RScount2=conn.execute("select count(billno) from ess.allot where companyid='"&session("company")&"' and incharge is null and cancelflag is null")
flag_2=RScount2(0)

set RScount3=conn.execute("select count(billno) from ess.repeal where companyid='"&session("company")&"' and incharge is null and cancelflag is null")
flag_3=RScount3(0)

set RScount4=conn.execute("select count(billno) from ess.scrap where companyid='"&session("company")&"' and smanager is null and cancelflag is null")
flag_4=RScount4(0)
set RScount41=conn.execute("select count(billno) from ess.scrap where companyid='"&session("company")&"' and sgrlmang is null and cancelflag is null")
flag_41=RScount41(0)

set RScount5=conn.execute("select count(billno) from ess.projbill where smanager is null and companyid='"&session("company")&"' and cancelflag is null")
flag_5=RScount5(0)
set RScount51=conn.execute("select count(billno) from ess.projbill where sfinances is null and companyid='"&session("company")&"' and cancelflag is null")
flag_51=RScount51(0)

set RScount6=conn.execute("select count(billno) from ess.projbillself where smanager is null and companyid='"&session("company")&"' and cancelflag is null")
flag_6=RScount6(0)
set RScount61=conn.execute("select count(billno) from ess.projbillself where sfinances is null and companyid='"&session("company")&"' and cancelflag is null")
flag_61=RScount61(0)

set RScount7=conn.execute("select count(billno) from ess.maintain where sincharge is null and companyid='"&session("company")&"' and cancelflag is null")
flag_7=RScount7(0)

set RScount8=conn.execute("select count(billno) from ess.ModlChng where sincharge is null and companyid='"&session("company")&"' and cancelflag is null")
flag_8=RScount8(0)

set RScount10=conn.execute("select count(billno) from ess.equipchng where manager is null and companyid='"&session("company")&"' and cancelflag is null")
flag_10=RScount10(0)
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>主页面</title>
</head>

<body background="backgd.jpg">

<h1 align="left"><img src="logo1.gif" alt="logo1.gif (100509 bytes)" WIDTH="68" HEIGHT="43">&nbsp; <img src="logo2.gif" alt="logo2.gif (84334 bytes)" WIDTH="179" HEIGHT="41"></h1>

<h1 align="center"><font color="#b650cf">Internet Engineering Services </font></h1>

<h2 align="center">润迅公司<%=session("companyname")%>分公司工程单据录入</h2>
<div align="center"><center>

<table cellspacing=0 border="1" width="70%">
  <tr>
    <td align=center>填表</td>
    <td align="center">查询及删除单据</td>
    <td align="center">签名</td>
  </tr>
  <tr>
    <td><a href="equip_app_bool.asp">设备申领表</a></td>
    <td><a href="query_equip_app.asp">设备申领表</a></td>
    <td><p align="left"><a href="sign_equip_app.asp">设备申领表</a><strong><font color="#FF0000">(<%=flag_1%>)</font></strong></td>
  </tr>
  <tr>
    <td><a href="equip_can_bool.asp">退库申请单</a></td>
    <td><a href="query_equip_can.asp">退库申请单</a></td>
    <td><p align="left"><a href="sign_equip_can.asp">退库申请单</a><strong><font color="#FF0000">(<%=flag_1_H1%>)</font></strong></td>
  </tr>
  <tr>
    <td><a href="equip_allot.asp">工程物资调拨单</a></td>
    <td><a href="query_equip_allot.asp">工程物资调拨单</a></td>
    <td><a href="sign_equip_allot.asp">工程物资调拨单</a><strong><font color="#FF0000">(<%=flag_2%>)</font></strong></td>
  </tr>
  <tr>
    <td><a href="equip_chng.asp">变更登记表</a></td>
    <td><a href="query_equip_chng.asp">变更登记表</a></td>
    <td><a href="sign_equip_chng.asp">变更登记表</a><strong><font color="#FF0000">(<%=flag_10%>)</font></strong></td>
  </tr>
  <tr>
    <td><a href="equip_repeal.asp">撤消申请单</a></td>
    <td><a href="query_equip_repeal.asp">撤消申请单</a></td>
    <td><a href="sign_equip_repeal.asp">撤消申请单</a><strong><font color="#FF0000">(<%=flag_3%>)</font></strong></td>
  </tr>
  <tr>
    <td><a href="equip_scrap.asp">报损申请表</a></td>
    <td><a href="query_equip_scrap.asp">报损申请表</a></td>
    <td><a href="sign_equip_scrap.asp">报损申请表</a><strong><font color="#FF0000">(<%=flag_4%>,<%=flag_41%>)</font></strong></td>
  </tr>
  <tr>
    <td><a href="equip_projbill.asp">完工清单</a></td>
    <td><a href="query_equip_projbill_start.asp">完工清单</a></td>
    <td><a href="sign_equip_projbill.asp">完工清单</a><font color="#FF0000"><strong>(<%=flag_5%>,<%=flag_51%>)</strong></font></td>
  </tr>
  <tr>
    <td><a href="equip_projbillself.asp">自购设备完工清单</a></td>
    <td><a href="query_equip_projbillself.asp">自购设备完工清单</a></td>
    <td><a href="sign_equip_projbillself.asp">自购设备完工清单</a><font color="#FF0000"><strong>(<%=flag_6%>,<%=flag_61%>)</strong></font></td>
  </tr>
  <tr>
    <td width="100%" colspan="3"><hr align="center" width="80%" height=0>
    </td>
  </tr>
  <tr>
    <td><a href="equip_repare.asp">设备报修单</a></td>
    <td><a href="query_equip_repare.asp">设备报修单</a></td>
    <td><a href="sign_equip_repare.asp">设备报修单</a><font color="#FF0000"><strong>(<%=flag_7%>)</strong></font></td>
  </tr>
  <tr>
    <td><a href="equip_reparemdle.asp">模块报修单</a></td>
    <td><a href="query_equip_reparemdle.asp">模块报修单</a></td>
    <td><a href="sign_equip_reparemdle.asp">模块报修单</a><font color="#FF0000"><strong>(<%=flag_8%>)</strong></font></td>
  </tr>
</table>
<%session("infodeptno_app")="技-C-09"%>
<%session("infodeptno_allot")="技-C-10"%>
<%session("infodeptno_chng")="技-C-03"%>
<%session("infodeptno_repeal")="技-C-07"%>
<%session("infodeptno_scrap")="技-C-01"%>
<%session("infodeptno_projbill")="技-C-14"%>
<%session("infodeptno_projbillself")="技-C-14"%>

<br>

<table cellspacing=0 border="1" width="70%">
  <tr>
    <td colspan="2" align="center">设备查询</td>
  </tr>
  <tr>
    <td><a href="query_storage.asp?rang=main">查询总公司主要设备库存</a></td>
    <td><a href="query_company_storage.asp">查询本公司主要设备情况</a></td>
  </tr>
<tr><td><a href="query_storage.asp?rang=reserve_other">查询总公司辅材低耗库存</a></td>
<td><a href="query_company_storage_other_online.asp">查询本公司辅材低耗数量</a></td></tr>
<tr><td><a href="query_inlist.asp">退库单明细查询</a></td>
<td><a href="query_outlist.asp">出库单明细查询</a></td></tr>
<tr><td><a href="query_projlist.asp">完工清单明细查询</a></td>
<td><a href="query_canlist.asp">退库设备明细查询</a></td></tr>
</table>
</center></div>

<p align="center"><a href="notify.asp"><strong>帮助信息</strong></a></p>

<p align="center"><a href="modify_pwd.asp"><strong>更改密码</strong></a></p>

<p align="center"><strong><a href="modify_replace.asp">工程部负责人指定代签名人</a></strong></p>

<p align="center"><strong><a href="login.asp">以别的用户身份重新登录</a></strong></p>

<p align="center"><strong><a href="end.htm">结束所有操作</a></strong></p>

<hr height=0>
<div align="center"><center>

<table cellspacing=0 border="0" width="74%" cellpadding="4">
  <tr>
    <td width="100%"><p align="center"><font color="#FF0000"><strong>浏览建议</strong></font></td>
  </tr>
  <tr>
    <td width="100%"><p align="center">采用IE 4.0以上版本浏览器，800*600以上分辨率浏览</td>
  </tr>
</table>
</center></div>
<!--#include file="page_tailer.inc" -->
</body>
</html>
