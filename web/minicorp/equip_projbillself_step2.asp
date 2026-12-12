<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
dim equipip(6)
if session("equipself_1") <>"" then
session("number")=1
equipip(1)=session("equipself_1")
if session("equipself_2") <>"" then
session("number")=2
equipip(2)=session("equipself_2")
if session("equipself_3") <>"" then
session("number")=3
equipip(3)=session("equipself_3")
if session("equipself_4") <>"" then
session("number")=4
equipip(4)=session("equipself_4")
if session("equipself_5") <>"" then
session("number")=5
equipip(5)=session("equipself_5")
if session("equipself_6") <>"" then
session("number")=6
equipip(6)=session("equipself_6")
end if
end if
end if
end if
end if
end if

set RSno=conn.execute("select lpad(max(billno)+1,8,'0') from ess.projbillself")
set RSnocount=conn.execute("select count(billno) from ess.projbillself")
          bool_val = RSnocount(0)
          if Clng(bool_val)=0 then
             billno="00000001"
          else
             billno=RSno(0)
          end if
set RSstation=conn.execute("select id,name from ess.station where companyid='"&session("company")&"'")
stationid=Request.form("D10")
if stationid <> ""	then
      itemno=Request.form("T1")
      overdate=Request.form("T2")
      frequency=Request.form("T3")
      address=Request.form("T4")
      judge=Request.form("T6")
      conclusion=Request.form("T7")
      incharge=Request.form("T5")
      smanager=Request.form("T8")
      sfinances=Request.form("T9") 

           dim equipspec(6),amount(6),price(6),sum(6),outno(6),seriesno(6)
           equipspec(1)=Request.form("D1")
           equipspec(2)=Request.form("D2")
           equipspec(3)=Request.form("D3")
           equipspec(4)=Request.form("D4")
           equipspec(5)=Request.form("D5")
           equipspec(6)=Request.form("D6")
           amount(1)=Request.form("T11")
           amount(2)=Request.form("T12")
           amount(3)=Request.form("T13")
           amount(4)=Request.form("T14")
           amount(5)=Request.form("T15")
           amount(6)=Request.form("T16")
           price(1)=Request.form("T21")
           price(2)=Request.form("T22")
           price(3)=Request.form("T23")
           price(4)=Request.form("T24")
           price(5)=Request.form("T25")
           price(6)=Request.form("T26")
           sum(1)=Request.form("T31")
           sum(2)=Request.form("T32")
           sum(3)=Request.form("T33")
           sum(4)=Request.form("T34")
           sum(5)=Request.form("T35")
           sum(6)=Request.form("T36")
           outno(1)=Request.form("T41")
           outno(2)=Request.form("T42")
           outno(3)=Request.form("T43")
           outno(4)=Request.form("T44")
           outno(5)=Request.form("T45")
           outno(6)=Request.form("T46")
           seriesno(1)=Request.form("T51")
           seriesno(2)=Request.form("T52")
           seriesno(3)=Request.form("T53")
           seriesno(4)=Request.form("T54")
           seriesno(5)=Request.form("T55")
           seriesno(6)=Request.form("T56")

      sqlstr="insert into ess.projbillself(billno,infodeptno,companyid,stationid,itemno,overdate,filldate,frequency,address,judge,conclusion,incharge,dealwith,smanager,sfinances)"
      sqlstr=sqlstr&"values('"&billno&"','"&session("infodeptno_projbillself")&"','"&session("company")&"','"&stationid&"','"&itemno&"','"&overdate&"','"&session("today")&"','"&frequency&"','"&address&"','"&judge&"','"&conclusion&"','"&incharge&"','"&session("username")&"','"&smanager&"','"&sfinances&"')"
      conn.execute(sqlstr)
        
    for i=1 to session("number")
         equipname=equipip(i)
         sqlstr="insert into ess.projbillselfitem(billno,equipname,equipspec,amount,price,sum,outno,seriesno)" 
         sqlstr=sqlstr&"values('"&billno&"','"&equipname&"','"&equipspec(i)&"','"&amount(i)&"','"&price(i)&"','"&sum(i)&"','"&outno(i)&"','"&seriesno(i)&"')"
         conn.execute(sqlstr) 
     next 
          fillflag=1
 end if 
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>自购设备安装完工清单2</title>
</head>

<body>

<p align="center"><font size="4" color="#008000">自购设备安装完工清单（二）</font></p>

<p align="center"><a href="introduce.asp">回到主页面</a> <script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{
  if (theForm.T2.value == "")

  {
    alert("请输入完工日期如：19981001!");
    theForm.T2.focus();
    return (false);
  }
<%for i=1 to session("number")%>
if (theForm.T1<%=i%>.value == "")

  {
    alert("请输入第<%=i%>种完工设备数量!");
    theForm.T1<%=i%>.focus();
    return(false);
  }

<%next%>
return (true);
}
// --></script> <%if fillflag="1" then%> <script Language="JavaScript"><!--
alert("成功填完自购设备完工清单<%=billno%>，返回主页面!");
location.replace("introduce.asp");
//--></script> </p>
<%end if%>

<form method="POST" action="equip_projbillself_step2.asp" onsubmit="return(FrontPage_Form1_Validator(this))" name="Form1">
  <table cellspacing=0 border="1" width="100%">
    <tr>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">单据编号</font></td>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">项目号</font></td>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">公司名</font></td>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">基站名</font></td>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">完工日期*</font></td>
      <td width="15%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填表日期</font></td>
      <td width="15%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备频率</font></td>
    </tr>
    <tr>
      <td width="14%" align="center"><font size="2"><%=billno%></font></td>
      <td width="14%" align="center"><input type="text" name="T1" size="10" maxlength="12"></td>
      <td width="14%" align="center"><font size="2"><%=session("companyname")%> </font></td>
      <td width="14%" align="center"><select name="D10" size="1">
<%Do while not RSstation.EOF	 %>        <option value="<%=RSstation("id")%>"><%=Rsstation("name")%> </option>
<%RSstation.movenext%><%loop%>      </select></td>
      <td width="14%" align="center"><input type="text" name="T2" size="8" maxlength="8"></td>
      <td width="15%" align="center"><font size="2"><%=session("today")%> </font></td>
      <td width="15%" align="center"><input type="text" name="T3" size="10" maxlength="8"></td>
    </tr>
    <tr>
      <td width="28%" colspan="2" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">详细安装地址</font></td>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">项目负责人</font></td>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填表人</font></td>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">工程部负责人</font></td>
      <td width="15%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">财务部负责人</font></td>
      <td width="15%" align="center" bgcolor="<%=Default_TitleBGColor%>">　</td>
    </tr>
    <tr>
      <td width="28%" colspan="2" align="center"><input type="text" name="T4" size="25" maxlength="50"></td>
      <td width="14%" align="center"><input type="text" name="T5" size="8" maxlength="12"></td>
      <td width="14%" align="center"><font size="2"><%=session("username")%></font></td>
<%if session("userlevel")="2" then%>
      <td width="15%" align="center"><font size="2"><input type="text" name="T8" size="8" value="<%=session("username")%>" maxlength="12" style="border: 0"></font></td>
<%end if%>
      <td width="15%" align="center">　</td>
<%if session("userlevel")="3" then%>
      <td width="15%" align="center"><font size="2"><input type="text" name="T9" size="8" value="<%=session("username")%>" style="border: 0"></font></td>
<%end if%>
      <td width="14%" align="center">　</td>
    </tr>
    <tr>
      <td width="56%" colspan="4" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">技术鉴定记录</font></td>
      <td width="44%" colspan="3" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">验收结论</font></td>
    </tr>
    <tr>
      <td width="56%" colspan="4"><input type="text" name="T6" size="50" maxlength="100"></td>
      <td width="44%" colspan="3"><input type="text" name="T7" size="40" maxlength="100"></td>
    </tr>
  </table>
  <p>　</p>
  <table cellspacing=0 border="1" width="100%">
    <tr>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称</font></td>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备规格型号</font></td>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">数量*</font></td>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">单价</font></td>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">金额</font></td>
      <td width="15%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">出厂编号</font></td>
      <td width="15%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">机身序列号</font></td>
    </tr>
<%for i=1 to session("number")
set RSequipname=conn.execute("select name from ess.equipname where id='"&equipip(i)&"'") 
set RSspec=conn.execute("select id,name from ess.equipspec where nameid='"&equipip(i)&"'")
%>
    <tr>
      <td width="14%"><font size="2"><%=RSequipname(0)%></font></td>
      <td width="14%"><select name="D<%=i%>" size="1">
<%Do while not RSspec.EOF	 %>        <option value="<%=RSspec("id")%>"><%=Rsspec("name")%> </option>
<%RSspec.movenext%><%loop%>      </select></td>
      <td width="14%"><div align="center"><center><p><input type="text" name="T1<%=i%>" size="6" maxlength="5"></td>
      <td width="14%" align="center"><div align="center"><center><p><input type="text" name="T2<%=i%>" size="8" maxlength="15"></td>
      <td width="14%" align="center"><div align="center"><center><p><input type="text" name="T3<%=i%>" size="8" maxlength="20"></td>
      <td width="15%" align="center"><div align="center"><center><p><input type="text" name="T4<%=i%>" size="10" maxlength="20"></td>
      <td width="15%" align="center"><div align="center"><center><p><input type="text" name="T5<%=i%>" size="10" maxlength="20"></td>
    </tr>
<%next%>
  </table>
  <div align="center"><center><p><input type="submit" value="确定" name="B1">&nbsp; <input type="reset" value="重填" name="B2"> </p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
