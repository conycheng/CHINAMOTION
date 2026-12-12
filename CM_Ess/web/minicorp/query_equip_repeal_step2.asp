<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
detail=Request.Form("R1")
delete=Request.Form("R2")

if delete <>"" then
	Set RSverfyflg = Conn.Execute("select verfyflg from ess.repeal where billno='"&delete&"' ")
	if RSverfyflg(0) ="1" then
		code=2
	else
		Conn.execute("update ess.repeal set cancelflag='1',canceldate='"&session("today")&"',cancelname='"&session("username")&"'where billno='"&delete&"' ")
		code=1
	end if
end if

if session("stationallflag")="ON" then
	Set RS = Conn.Execute("select billno,infodeptno,companyid,stationid,dealdate,incharge,reason,headmang,verify,verfyflg,verfydate from ess.repeal where companyid='"&session("company")&"' and cancelflag is null order by billno desc")
else
	Set RS = Conn.Execute("select billno,infodeptno,companyid,stationid,dealdate,incharge,reason,headmang,verify,verfyflg,verfydate from ess.repeal where companyid='"&session("company")&"' and stationid='"&session("stationname")&"' and cancelflag is null order by billno desc")
end if

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>查询及删除设备撤消申请单2 </title>
</head>

<body>
<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{
for (i=0;i<theForm.R2.length;i++) if (theForm.R2[i].checked) break;

if (i<theForm.R2.length)
  {
if (confirm("确定要删除此设备撤消申请单?")) { }
else
{return (false);}
}
return (true);
}
// --></script>


<h2 align="center">查询及删除设备撤消申请单（二）</h2>

<p align="center"><a href="introduce.asp">回到主页面</a></p>
<form method="POST" action="query_equip_repeal_step2.asp"
onsubmit="return FrontPage_Form1_Validator(this)">
  <div align="center"><center><table cellspacing=0 border="1" width="100%" bordercolor="#808080">
    <tr>
      <td align="center" bgcolor="#FFFF00"><font size="2">查看项目表</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">单据编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">信息部编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">分公司名称</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">基站名称</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填报日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">工程部负责人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">撤消原因及去向</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核结果</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核日期</font></td>
      <td align="center" bgcolor="#FFFF00"><font size="2">删除申请单</font></td>
    </tr>
<% Do While Not RS.EOF %>
    <tr>
      <td align="center"><input type="radio" value="<%=RS(0)%>" name="R1"></td>
      <td align="center"><% =RS(0)%></td>
      <td align="center"><% =RS(1)%></td>
      <td align="center"><% =session("companyname")%></td>
      <td align="center"><% =FUT_GetEquipDetailFromID(RS("stationid"),"station")%></td>
      <td align="center"><% =RS(4)%></td>
      <td align="center"><% =FUT_NullToSpace(RS(5))%></td>
      <td align="center"><% =FUT_NullToSpace(RS(6))%></td>
      <td align="center"><% =FUT_NullToSpace(RS(9))%></td>
      <td align="center"><% =FUT_NullToSpace(RS(10))%></td>
      <td align="center"><input type="radio" name="R2" value="<%=RS(0)%>"></td>
    </tr>
<%RS.MoveNext 
Loop 
RS.Close%>

  </table>
  <p><input type="submit" value="确定"
  name="B1">&nbsp;&nbsp;&nbsp; <input type="reset" value="取消" name="B2"></p>
  <table cellspacing=0>
    <tr>
      <td><div align="center"><center><p><%if code=1 then%> <script Language="JavaScript"><!--
alert("成功删除设备撤消申请单<%=delete%>！");
// --></script> <%end if%> <%if code=2 then%> </p>
      <p><script Language="JavaScript"><!--
alert("已批准设备撤消申请单不能被删除！");
// --></script> <%end if%> </td>
      </font><%if detail =delete or detail ="" then%>
<%else%>
<%Set RSdetail = Conn.Execute("select equipno,equipname,equipspec,amount,remarks from ess.repealitem where billno='"&detail&"'")
%>

    </tr>
  </table>
  <table cellspacing=0 border="1" width="100%">
    <tr>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">单据编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备规格型号</font></td>
	<td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">频率</font></td>
	<td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">频段</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">备注</font></td>
    </tr>
<% Do While Not RSdetail.EOF %>
    <tr align="center">
      <td><%=detail%></td>
      <td><% =RSdetail(0)%></td>
      <td><% =FUT_GetEquipDetail(RSdetail(0),"equipname")%></td>
      <td><% =FUT_GetEquipDetail(RSdetail(0),"equipspec")%></td>
      <td><% =FUT_GetEquipDetail(RSdetail(0),"freq")%></td>
      <td><% =FUT_GetEquipDetail(RSdetail(0),"freqseg")%></td>
      <td><% =FUT_NullToSpace(RSdetail(4))%></td>
    </tr>
<% 
 RSdetail.MoveNext 
 Loop 
 RSdetail.Close
%>
  </table>
  </center></div><%end if%>

</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
