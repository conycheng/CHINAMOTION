<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
detail=Request.Form("R1")
delete=Request.Form("R2")

if delete <>"" then
         Set RSverfyflg = Conn.Execute("select verfyflg from ess.allot where billno='"&delete&"' ")
              if RSverfyflg(0) ="1" then
                  code=2
              else
                  Conn.execute("update ess.allot set cancelflag='1',canceldate='"&session("today")&"',cancelname='"&session("username")&"'where billno='"&delete&"'")             
                  code=1
              end if
end if
Set RS=Conn.Execute("select * from ess.allot where companyid='"&session("company")&"' and cancelflag is null order by billno desc")

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>查询及删除工程物资调拨单</title>
</head>

<body>
<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{
for (i=0;i<theForm.R2.length;i++) if (theForm.R2[i].checked) break;

if (i<theForm.R2.length)
  {
if (confirm("确定要删除此工程物资调拨单?")) { }
else
{return (false);}
}
return (true);
}
// --></script>


<p align="center"><font size="4" color="#008000">查询及删除工程物资调拨单</font></p>

<p align="center"><a href="introduce.asp">回到主页面</a></p>

<form method="POST" action="query_equip_allot.asp" align="center"
onsubmit="return FrontPage_Form1_Validator(this)">
  <table cellspacing=0 border="1" width="100%">
    <tr>
      <td align="center" bgcolor="#FFFF00"><font size="2">查看项目表</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">单据编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">信息部编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">填报日期</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">原规划安装基站</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">现规划安装基站</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">基站或设备撤消原因及去向</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">分公司工程部签名</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">审核结果</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">审核日期</font></td>
      <td align="center" bgcolor="#FFFF00"><font size="2">删除调拨单</font></td>
    </tr>
<% Do While Not RS.EOF%>
    <tr>
      <td><div align="center"><center><p><input type="radio"
      value="<% = RS("billno") %>" name="R1"></td>
      <td align="center"><font size="2" color="#008040"><%=RS("billno")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=RS("infodeptno")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=RS("fixdate")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=session("companyname")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=FUT_GetEquipDetailFromID(RS("prestationid"),"station")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=FUT_GetEquipDetailFromID(RS("plnstationid"),"station")%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=FUT_NullToSpace(RS("reason"))%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=FUT_NullToSpace(RS("incharge"))%> </font></td>
      <td align="center"><font size="2" color="#008040"><%if RS("verfyflg")="1" then%>批准<%elseif RS("verfyflg")="0" then%>不批准<%else%>&nbsp;<%end if%> </font></td>
      <td align="center"><font size="2" color="#008040"><%=FUT_NullToSpace(RS("verfydate"))%> </font></td>
      <td align="center"><div align="center"><center><p><input type="radio"
      value="<% = RS("billno") %>" name="R2"></td>
    </tr>
<%
  RS.MoveNext 
   Loop 
   RS.Close
%>
  </table>
  <dl>
    <dd align="center"><div align="center"><center><p><input type="submit" value="确定"
      name="B1">&nbsp;&nbsp; <input type="reset" value="取消" name="B2"></p>
      </center></div></dd>
  </dl>
</form>

<p align="center">　</p>
<div align="center"><%if code=1 then%>


<p align="center"><script Language="JavaScript"><!--
alert("成功删除调拨单<%=delete%>！");
// --></script> <%end if%> <%if code=2 then%> </p>

<p align="center"><script Language="JavaScript"><!--
alert("已批准调拨单不能被删除！");
// --></script> <%end if%> <%if detail =delete or detail ="" then%> <%else%> <%Set RSdetail = Conn.Execute("select * from ess.allotitem where billno='"&detail&"'")
%> 申领设备</p>
<div align="center"><center>

<table cellspacing=0 border="1" width="81%" bordercolor="#808080">
  <tr>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">单据编号</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备编号</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备名称</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">规格型号</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">频率</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">频段</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">备注</font></td>
  </tr>
<% Do While Not RSdetail.EOF %>
  <tr align="center">
    <td><font size="2" color="#008040"><%=RSdetail("billno")%></font></td>
    <td><font size="2" color="#008040"><%=RSdetail("equipno")%> </font></td>
    <td><font size="2" color="#008040"><%=FUT_GetEquipDetail(RSdetail("equipno"),"equipname")%> </font></td>
    <td><font size="2" color="#008040"><%=FUT_GetEquipDetail(RSdetail("equipno"),"equipspec")%> </font></td>
    <td><font size="2" color="#008040"><%=FUT_GetEquipDetail(RSdetail("equipno"),"freq")%> </font></td>
    <td><font size="2" color="#008040"><%=FUT_GetEquipDetail(RSdetail("equipno"),"freqseg")%> </font></td>
    <td><font size="2" color="#008040"><%=FUT_NullToSpace(RSdetail("remarks"))%> </font></td>
  </tr>
<% 
 RSdetail.MoveNext 
 Loop 
 RSdetail.Close
%>
</table>
</center></div></div><%end if%>
<!--#include file="page_tailer.inc" -->
</body>
</html>
