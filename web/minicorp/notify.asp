<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
set RScount1=conn.execute("select count(appealno) from ess.equipapp where companyid='"&session("company")&"' and verfydate='"&session("today")&"' and verfyflg='1' and cancelflag is null")
flag_1=RScount1(0)
set RScount11=conn.execute("select count(appealno) from ess.equipapp where companyid='"&session("company")&"' and verfydate='"&session("today")&"' and verfyflg='"&0&"' and cancelflag is null")
flag_11=RScount11(0)
set RScount2=conn.execute("select count(billno) from ess.allot where companyid='"&session("company")&"' and verfydate='"&session("today")&"' and verfyflg='1' and cancelflag is null")
flag_2=RScount2(0)
set RScount22=conn.execute("select count(billno) from ess.allot where companyid='"&session("company")&"' and verfydate='"&session("today")&"' and verfyflg='"&0&"' and cancelflag is null")
flag_22=RScount22(0)
set RScount3=conn.execute("select count(billno) from ess.equipchng where companyid='"&session("company")&"' and verfydate='"&session("today")&"' and verfyflg='1' and cancelflag is null")
flag_3=RScount3(0)
set RScount33=conn.execute("select count(billno) from ess.equipchng where companyid='"&session("company")&"' and verfydate='"&session("today")&"' and verfyflg='"&0&"' and cancelflag is null")
flag_33=RScount33(0)
set RScount4=conn.execute("select count(billno) from ess.repeal where companyid='"&session("company")&"' and verfydate='"&session("today")&"' and verfyflg='1' and cancelflag is null")
flag_4=RScount4(0)
set RScount44=conn.execute("select count(billno) from ess.repeal where companyid='"&session("company")&"' and verfydate='"&session("today")&"' and verfyflg='"&0&"' and cancelflag is null")
flag_44=RScount44(0)
set RScount5=conn.execute("select count(billno) from ess.scrap where companyid='"&session("company")&"' and verfydate='"&session("today")&"' and verfyflg='1' and cancelflag is null")
flag_5=RScount5(0)
set RScount55=conn.execute("select count(billno) from ess.scrap where companyid='"&session("company")&"' and verfydate='"&session("today")&"' and verfyflg='"&0&"' and cancelflag is null")
flag_55=RScount55(0)
set RScount6=conn.execute("select count(billno) from ess.projbill where companyid='"&session("company")&"' and verfydate='"&session("today")&"' and verfyflg='1' and cancelflag is null")
flag_6=RScount6(0)
set RScount66=conn.execute("select count(billno) from ess.projbill where companyid='"&session("company")&"' and verfydate='"&session("today")&"' and verfyflg='"&0&"' and cancelflag is null")
flag_66=RScount66(0)
set RScount7=conn.execute("select count(billno) from ess.projbillself where companyid='"&session("company")&"' and verfydate='"&session("today")&"' and verfyflg='1' and cancelflag is null")
flag_7=RScount7(0)
set RScount77=conn.execute("select count(billno) from ess.projbillself where companyid='"&session("company")&"' and verfydate='"&session("today")&"' and verfyflg='"&0&"' and cancelflag is null")
flag_77=RScount77(0)
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>帮助信息 </title>
</head>

<body>

<p align="center"><img src="logo1.gif" alt="logo1.gif (100509 bytes)" align="left" WIDTH="68" HEIGHT="43"><a href="introduce.asp"><img src="i_house.gif" alt="返回" border="0" WIDTH="40" HEIGHT="40"></a></p>

<p align="center"><big><font color="#FF0000">深圳润迅通信发展公司基站及设备管理系统帮助文件</font></big> 
</p>
<div align="center"><center>

<table cellspacing=0 border="0" width="75%">
  <tr>
    <td width="100%" colspan="6"><p align="center"><%=session("companyname")%>公司<%=application("today")%>通过审核单据情况</td>
  </tr>
  <tr>
    <td width="30%"></td>
    <td width="10%"><small><font color="#008000">批准</font></small></td>
    <td width="10%"><small><font color="#008000">不批</font></small></td>
    <td width="30%"></td>
    <td width="10%"><small><font color="#008000">批准</font></small></td>
    <td width="10%"><small><font color="#008000">不批</font></small></td>
  </tr>
  <tr>
    <td width="30%"><p align="right"><small><font color="#008000">工程预算清单：</font></small></td>
    <td width="10%"><small><font color="#008000"><%=flag_1%></font></small></td>
    <td width="10%"><small><font color="#008000"><%=flag_11%></font></small></td>
    <td width="30%"><p align="right"><small><font color="#008000">工程物资调拨单：</font></small></td>
    <td width="10%"><small><font color="#008000"><%=flag_2%></font></small></td>
    <td width="10%"><small><font color="#008000"><%=flag_22%></font></small></td>
  </tr>
  <tr>
    <td width="30%"><p align="right"><small><font color="#008000">变更登记表：</font></small></td>
    <td width="10%"><small><font color="#008000"><%=flag_3%></font></small></td>
    <td width="10%"><small><font color="#008000"><%=flag_33%></font></small></td>
    <td width="30%"><p align="right"><small><font color="#008000">撤消申请单：</font></small></td>
    <td width="10%"><small><font color="#008000"><%=flag_4%></font></small></td>
    <td width="10%"><small><font color="#008000"><%=flag_44%></font></small></td>
  </tr>
  <tr>
    <td width="30%"><p align="right"><small><font color="#008000">报损申请表：</font></small></td>
    <td width="10%"><small><font color="#008000"><%=flag_5%></font></small></td>
    <td width="10%"><small><font color="#008000"><%=flag_55%></font></small></td>
    <td width="30%"><p align="right"><small><font color="#008000">完工清单：</font></small></td>
    <td width="10%"><small><font color="#008000"><%=flag_6%></font></small></td>
    <td width="10%"><small><font color="#008000"><%=flag_66%></font></small></td>
  </tr>
  <tr>
    <td width="30%"><p align="right"><small><font color="#008000">自购材料完工清单：</font></small></td>
    <td width="10%"><small><font color="#008000"><%=flag_7%></font></small></td>
    <td width="10%"><small><font color="#008000"><%=flag_77%></font></small></td>
    <td width="30%"></td>
    <td width="10%"></td>
    <td width="10%"></td>
  </tr>
</table>
</center></div>

<p><font color="#0000FF">基站及设备管理系统分公司模块说明：</font></p>

<p><font color="#0000FF">一.单据录入</font>&nbsp; </p>

<table cellspacing=0 border="0" width="100%">
  <tr>
    <td width="100%"><font size="3">&nbsp;&nbsp;&nbsp; 
    工程预算清单：请在填写工程预算清单前一定要首先查询总公司设备，如果可用库存量不为零才可填写伸领的设备。A.选择分公司申领设备或自购设备的设备名称和所在的基站名。如果设备作为备用，则不输入基站名。不同设备规格和频率的设备算不同设备，一张单最多可填写18种申领设备，10种自购设备。完成后点击确定按钮。B.填写该预算清单的其他信息，其中“设备数量”为必填项。</font></td>
  </tr>
  <tr>
    <td width="100%"><font size="3">&nbsp;&nbsp;&nbsp; 调拨单：A.选择调拨设备名称。注意每一件设备对应一个设备名称。一张调拨单可填写12件设备。B.填写其他信息，其中“基站或设备调拨原因”为必填项。</font></td>
  </tr>
  <tr>
    <td width="100%"><font size="3">&nbsp;&nbsp;&nbsp; 
    变更表：其中“变更时间”，“新设备编号”，“原设备编号”，“更换原因”为必填项目。</font></td>
  </tr>
  <tr>
    <td width="100%"><font size="3">&nbsp;&nbsp;&nbsp; 撤消单：A.选择撤消设备名称。每一件设备对应一个设备名称。一张撤消单可填写12件设备。B.填写其他信息，其中“撤消原因及去向”，“设备编号”为必填项。</font></td>
  </tr>
  <tr>
    <td width="100%"><font size="3">&nbsp;&nbsp;&nbsp; 
    报损单：其中“资产设备编号”为必填项目。</font></td>
  </tr>
  <tr>
    <td width="100%"><font size="3">&nbsp;&nbsp;&nbsp; 
    完工单：“完工日期”，“完工设备编号”为必填项目。</font></td>
  </tr>
  <tr>
    <td width="100%"><font size="3">&nbsp;&nbsp;&nbsp; 自购材料完工单：A.选择完工设备名称。B.填写其他信息，其中“完工日期”，“设备数量”为必填。</font></td>
  </tr>
</table>

<p><font color="#0000FF">二.查询</font></p>

<table cellspacing=0 border="0" width="100%">
  <tr>
    <td width="100%">&nbsp; 
    工程预算清单，调拨单，撤消单，完工单，自购设备完工单等单据，在查询界面中可以查看项目表和删除单据，选定后按确定按钮就可以进行相关操作。但删除单据并不将此单据记录真正删除，而是设置删除标志位。</td>
  </tr>
</table>

<p><font color="#0000FF">三.签名</font></p>

<table cellspacing=0 border="0" width="100%">
  <tr>
    <td width="100%">&nbsp; 
    主界面中签名项的括号内的数字为需签名的单据。其中有两个数字的前一个为工程部负责人签名，后面为分公司财务负责人或分公司总经理。具有签名权限的有分公司工程部负责人，分公司财务部负责人，分公司总经理。所有单据均需要工程部负责人签名，分公司总经理需签名报损申请表，分公司财务部负责人需签名完工清单和自购设备完工清单。</td>
  </tr>
</table>

<p><font color="#0000FF">四.查询总公司库存和分公司设备情况</font></p>

<table cellspacing=0 border="0" width="100%">
  <tr>
    <td width="100%">&nbsp; 查询总公司库存：A.选择查询设备名称。B.查询设备。查询分公司设备情况：A.选择组合查询条件。B.查询设备，可得到关于本公司的所有设备详细情况。如果设备详细信息与实际不符，请与总公司工程部联系。</td>
  </tr>
</table>

<p><font color="#0000FF">五.其他操作</font></p>

<table cellspacing=0 border="0" width="100%">
  <tr>
    <td width="100%">&nbsp; 
    更改密码：用户更改密码。工程部负责人指定代签名人：当工程部负责人不在时，可以指定由别人代签名工程部负责人项，代签名人具有相同的签名权，工程部负责人有权随时更改此密码。</td>
  </tr>
</table>

<p align="center"><img src="hua.gif" alt="hua.gif (2057 bytes)" WIDTH="600" HEIGHT="35"></p>

<p align="center">如有任何疑问和建议，欢迎来信给<a href="mailto:szkaili@cm.com.cn">Webmaster</a></p>

<p align="center">或在<a href="http://[REDACTED_IP]/rd2/wwwboard/Default.asp" target="_blank">BMS论坛</a>中留下宝贵意见</p>

<p align="center"><a href="introduce.asp"><img src="i_house.gif" alt="返回" border="0" WIDTH="40" HEIGHT="40"></a></p>

<p>　</p>
<!--#include file="page_tailer.inc" -->
</body>
</html>
