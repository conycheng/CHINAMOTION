<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
delete=Request.Form("R1")
if delete <> "" then

              Set RSverfyflg = Conn.Execute("select PreResult from ess.maintain where billno='"&delete&"' ")
              if RSverfyflg(0) ="1" then
                  code=2
              else         
              Conn.execute("update ess.maintain set cancelflag='1',canceldate='"&session("today")&"',cancelname='"&session("username")&"'where billno='"&delete&"' ")
                  code=1
              end if
end if
Set RS=Conn.Execute("select * from ess.maintain where companyid='"&session("company")&"' and cancelflag is null order by billno")

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>查询及删除设备报修单</title>
</head>

<body>

<h2 align="center">查询及删除设备报修单</h2>

<p align="center"><a href="introduce.asp">回到主页面</a></p>
<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{
for (i=0;i<theForm.R1.length;i++) if (theForm.R1[i].checked) break;

if (i<theForm.R1.length)
  {
if (confirm("确定要删除此设备报修单?")) { }
else
{return (false);}
}
return (true);
}
// --></script>
<%if code=1 then%>


<p align="center"><script Language="JavaScript"><!--
alert("成功删除设备报修单<%=delete%>！");
// --></script> <%end if%> <%if code=2 then%> </p>

<p align="center"><script Language="JavaScript"><!--
alert("已批准设备报修单不能被删除！");
// --></script> <%end if%> </p>

<form method="POST" action="query_equip_repare.asp">
<% Do While Not RS.EOF%>
  <table cellspacing=0 border="1" width="100%">
    <tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修单编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">规格型号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">送修公司</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">报修日期</font></td>
      <td align="center" bgcolor="#FFFF00"><div align="center"><center><p><font
      size="2">删除报修单</font></td>
    </tr>
    <tr align="center">
      <td align="center"><font size="2" color="#008000"><%=RS("billno")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=RS("equipno")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=FUT_GetEquipDetailFromID(RS("equipname"), "equipname")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=FUT_GetEquipDetailFromID(RS("equipspec"),"equipspec")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=session("companyname")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=RS("reporter")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=RS("repdate")%></font></td>
      <td><input type="radio" value="<%=RS("billno")%>" name="R1"> </td>
    </tr>
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">故障地点</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">故障日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">使用日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备频率</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备频段</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">出厂编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备序列号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">工程部负责人</font></td>
    </tr>
    <tr align="center">
      <td align="center"><font size="2" color="#008000"><%=FUT_GetEquipDetailFromID(RS("badaddr"),"station")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=RS("baddate")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=FUT_NullToSpace(RS("usedate"))%></font></td>
      <td align="center"><font size="2" color="#008000"><%=FUT_GetEquipDetailFromID(RS("equipfreq"),"freq")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=FUT_GetEquipDetailFromID(RS("freqseg"),"freqseg")%></font></td>
      <td align="center"><font size="2" color="#008000"><%=FUT_NullToSpace(RS("fo"))%></font></td>
      <td align="center"><font size="2" color="#008000"><%=FUT_NullToSpace(RS("sn"))%></font></td>
      <td align="center"><font size="2" color="#008000"><%=FUT_NullToSpace(RS("sincharge"))%></font></td>
    </tr>
    <tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><div align="center"><center><p><font
      size="2">故障简述</font></td>
      <td colspan="5"><font size="2" color="#008000"><%=FUT_NullToSpace(RS("describe"))%></font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">初检结果</font></td>
      <td align="center"><%if RS("preresult")="1" then%>
符合
<%elseif RS("preresult")="2" then%>
有误
<%elseif RS("preresult")="3" then%>
好设备
<%else%>
&nbsp;
<%end if%>
</td>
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
