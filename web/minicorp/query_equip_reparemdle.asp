<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
delete=Request.Form("R1")
if delete <> "" then

              Set RSverfyflg = Conn.Execute("select PreResult from ess.ModlChng where billno='"&delete&"' ")
              if RSverfyflg(0) ="1" then
                  code=2
              else         
              Conn.execute("update ess.ModlChng set cancelflag='1',canceldate='"&session("today")&"',cancelname='"&session("username")&"'where billno='"&delete&"' ")        
                  code=1
              end if
end if
Set RS=Conn.Execute("select * from ess.ModlChng where companyid='"&session("company")&"' and cancelflag is null order by billno desc")

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>查询及删除模块报修单</title>
</head>

<body>

<p align="center"><font size="4" color="#008000">查询及删除模块报修单</font></p>

<p align="center"><a href="introduce.asp">回到主页面</a></p>
<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{
for (i=0;i<theForm.R1.length;i++) if (theForm.R1[i].checked) break;

if (i<theForm.R1.length)
  {
if (confirm("确定要删除此模块报修单?")) { }
else
{return (false);}
}
return (true);
}
// --></script>
<%if code=1 then%>


<p align="center"><script Language="JavaScript"><!--
alert("成功删除模块报修单<%=delete%>！");
// --></script> <%end if%> <%if code=2 then%> </p>

<p align="center"><script Language="JavaScript"><!--
alert("已批准模块报修单不能被删除！");
// --></script> <%end if%> </p>

<form method="POST" action="query_equip_reparemdle.asp"
onsubmit="return FrontPage_Form1_Validator(this)">
<% Do While Not RS.EOF 
Set RSequipname = Conn.Execute("select name from ess.equipname where id='"&RS("equipname")&"'")
Set RSequipspec = Conn.Execute("select name from ess.equipspec where id='"&RS("equipspec")&"'")
Set RSmdle=Conn.Execute("select ModlNo from ess.ModlChngItem where BillNo='"&RS("billno")&"'")
%>
  <table cellspacing=0 border="1" width="100%">
    <tr>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修单编号</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备编号</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">规格型号</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">送修公司</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修人</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修日期</font></td>
      <td width="12%" align="center" bgcolor="#FFFF00"><div align="center"><center><p><font
      size="2">删除报修单</font></td>
    </tr>
    <tr align="center">
      <td width="12%" align="center"><font size="2" color="#008000"><%=RS("billno")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008000"><%=RS("equipno")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008000"><%=RSequipname(0)%></font></td>
      <td width="12%" align="center"><font size="2" color="#008000"><%=RSequipspec(0)%></font></td>
      <td width="12%" align="center"><font size="2" color="#008000"><%=session("companyname")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008000"><%=RS("reporter")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008000"><%=RS("repdate")%></font></td>
      <td width="12%"><input type="radio" value="<%=RS("billno")%>" name="R1"> </td>
    </tr>
    <tr align="center">
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">产品序列号</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">工程部负责人</font></td>
      <td width="60%" align="center" bgcolor="<%=Default_TitleBGColor%>" colspan="5"><font size="2">故障简述</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">初检结果</font></td>
    </tr>
    <tr align="center">
      <td width="12%" align="center"><font size="2" color="#008000"><%=RS("seriesno")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008000"><%=RS("sincharge")%></font></td>
      <td width="60%" align="center" colspan="5"><font size="2" color="#008000"><%=RS("describe")%></font></td>
      <td width="12%" align="center"><%if RS("PreResult")=1 then%>
<%="符合"%>
<%end if%>
<%if RS("PreResult")=2 then%>
<%="有误"%>
<%end if%>
<%if RS("PreResult")=3 then%>
<%="好设备"%>
<%end if%>
</td>
    </tr>
    <tr align="center">
      <td width="12%" bgcolor="<%=Default_TitleBGColor%>"><div align="center"><center><p><font size="2">故障模块</font></td>
<% Do While Not RSmdle.EOF%>
      <td width="12%" align="center"><font size="2" color="#008000"><%=RSmdle(0)%> </font></td>
<% 
 RSmdle.MoveNext 
 Loop 
 RSmdle.Close
%>
    </tr>
  </table>
  <hr color="#0000FF" align="center">
<% 
 RS.MoveNext 
 Loop 
 RS.Close
%>
  <div align="center"><center><p><input type="submit" value="确定" name="B1"></p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
