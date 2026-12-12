<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
      set RSno=conn.execute("select lpad(max(billno)+1,8,'0') from ess.scrap")
      set RSnocount=conn.execute("select count(billno) from ess.scrap")
if not RSno.EOF	then
bool_val = RSnocount(0)
if Clng(bool_val)=0 then
             billno="00000001"
          else
             billno=RSno(0)
          end if
end if

no=Request.Form("T11")
    if no <> ""	then

         equipno=Request.Form("T2")
         equipvalue=Request.Form("T3")
         depreciation=Request.Form("T4")
         netvalue=Request.Form("T5")
         producer=Request.Form("T6")
         usedyear=Request.Form("T7")
         outdate=Request.Form("T8")
         estivalue=Request.Form("T9")
         describe=Request.Form("T10")
         handle=Request.Form("T11")
         smanager=Request.Form("T12")
         sgrlmang=Request.Form("T13")
         sqlstr0="insert into ess.scrap(billno,infodeptno,companyid,repdate,equipno,equipvalue,depreciation,netvalue,producer,usedyear,outdate,estivalue,describe,smanager,sgrlmang,handle)"
         sqlstr1=sqlstr0&"values('"&billno&"','"&session("infodeptno_scrap")&"','"&session("company")&"','"&session("today")&"','"&equipno&"','"&equipvalue&"','"&depreciation&"','"&netvalue&"','"&producer&"','"&usedyear&"','"&outdate&"','"&estivalue&"','"&describe&"','"&smanager&"','"&sgrlmang&"','"&session("username")&"')"
         conn.execute(sqlstr1)

         fillflag=1
        end if 
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>设备报损申请表录入 </title>
</head>

<body>
<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{
if (theForm.T2.value == "")
  {
    alert("请输入资产设备编号!");
    theForm.T2.focus();
    return (false);
  }  

  return (true);
}
// --></script>
<h2 align="center">设备报损申请表录入</h2>

<p align="center"><a href="introduce.asp">返回主页面</a></p>

<p align="center"><%if fillflag="1" then%> <script Language="JavaScript"><!--
alert("成功填完设备变更登记表<%=billno%>，返回主页面!");
location.replace("introduce.asp");
//--></script> <%end if%> </p>

<form action="equip_scrap.asp" method="post"
onsubmit="return FrontPage_Form1_Validator(this)" name="FrontPage_Form1">
  <div align="center"><center><table cellspacing=0 border="1" width="100%">
    <tr>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">单据编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">信息部编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">申报单位</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">填报日期</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">资产设备编号*</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">资产原值</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">累计折旧</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">资产净值</font></td>
    </tr>
    <tr>
      <td align="center"><font size="2"><%=billno%> </font></td>
      <td align="center"><font size="2"><%=session("infodeptno_scrap")%></font></td>
      <td align="center"><font size="2"><%=session("companyname")%> </font></td>
      <td align="center"><font size="2"><%=session("today")%> </font></td>
      <td align="center"><font size="2"><input
      type="text" name="T2" size="12" maxlength="11"></font></td>
      <td align="center"><font
      size="2"><input type="text" name="T3" size="8"></font></td>
      <td align="center"><font size="2"><input type="text" name="T4" size="8"></font></td>
      <td align="center"><font size="2"><input type="text" name="T5" size="8"></font></td>
    </tr>
    <tr align="center">
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">制造厂家</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">已使用年限</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">出厂年月</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">估计处理价格</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">描述（资产现状及处理原因）</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">填报人</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">工程部负责人</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司总经理</font></td>
    </tr>
    <tr align="center">
      <td align="center"><input type="text" name="T6"
      size="8"></td>
      <td align="center"><input type="text" name="T7"
      size="8"></td>
      <td align="center"><input type="text" name="T8"
      size="8"></td>
      <td align="center"><input type="text" name="T9"
      size="8"></td>
      <td align="center"><input type="text"
      name="T10" size="20"></td>
      <td align="center"><input type="text"
      name="T11" size="8" value="<%=session("username")%>"></td>
<%if session("userlevel")="2" then%>
      <td align="center"><input type="text" name="T12" size="8" maxlength="12" value></td>
<%end if%>
<%if session("userlevel")="4" then%>
      <td align="center"><input type="text" name="T13" size="8" maxlength="12" value></td>
<%end if%>
    </tr>
  </table>
  </center></div><dl>
    <dd align="center"><div align="center"><center><p><input type="submit" value="确定"
      name="B1"> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <input type="reset" value="重填"
      name="B2"> </p>
      </center></div></dd>
  </dl>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
