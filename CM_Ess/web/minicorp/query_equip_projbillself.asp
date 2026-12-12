<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
detail=Request.Form("R1")
delete=Request.Form("R2")

if delete <>"" then
         Set RSverfyflg = Conn.Execute("select verfyflg from ess.projbillself where billno='"&delete&"' ")
              if RSverfyflg(0) ="1" then
                  code=2
              else
                  Conn.execute("update ess.projbillself set cancelflag='1',canceldate='"&session("today")&"',cancelname='"&session("username")&"'where billno='"&delete&"'")             
                  code=1
              end if
end if
Set RS=Conn.Execute("select * from ess.projbillself where companyid='"&session("company")&"' and cancelflag is null order by billno desc")

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>查询及删除自购设备完工清单</title>
</head>

<body>
<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{
for (i=0;i<theForm.R2.length;i++) if (theForm.R2[i].checked) break;

if (i<theForm.R2.length)
  {
if (confirm("确定要删除此自购设备完工清单?")) { }
else
{return (false);}
}
return (true);
}
// --></script>
<font color="#008000" size="4">

<p align="center">查询及删除自购设备完工清单</font></p>

<p align="center"><a href="introduce.asp">返回主页面</a></p>
<% Do While Not RS.EOF 
Set RSstationname = Conn.Execute("select name from ess.station where id='"&RS("stationid")&"'")
%>

<form method="POST" action="query_equip_projbillself.asp" align="center"
onsubmit="return FrontPage_Form1_Validator(this)">
  <table cellspacing=0 border="1" width="100%" bordercolor="#808080">
    <tr>
      <td width="12%" align="center" bgcolor="#FFFF00"><font size="2">查询项目</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">单据编号</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">项目号</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">公司</font></td>
      <td width="13%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">基站名</font></td>
      <td width="13%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">完工日期</font></td>
      <td width="13%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填表日期</font></td>
      <td width="13%" align="center" bgcolor="#FFFF00"><font size="2">删除完工单</font></td>
    </tr>
    <tr>
      <td width="12%" align="center"><div align="center"><center><p>　 <input type="radio"
      value="<% = RS("billno") %>" name="R1"> </td>
      <td width="12%" align="center"><font size="2" color="#008040"><%=RS("billno")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008040"><%=RS("itemno")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008040"><%=session("companyname")%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RSstationname(0)%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RS("overdate")%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RS("filldate")%></font></td>
      <td width="13%" align="center"><input type="radio" name="R2" value="<% = RS("billno") %>"></td>
    </tr>
    <tr align="center">
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备频率</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">安装地址</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">项目负责人</font></td>
      <td width="12%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填表人</font></td>
      <td width="13%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">工程部签名</font></td>
      <td width="13%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">财务部签名</font></td>
      <td width="13%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核结果</font></td>
      <td width="13%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核日期</font></td>
    </tr>
    <tr align="center">
      <td width="12%" align="center"><font size="2" color="#008040"><%=RS("frequency")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008040"><%=RS("address")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008040"><%=RS("incharge")%></font></td>
      <td width="12%" align="center"><font size="2" color="#008040"><%=RS("dealwith")%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RS("smanager")%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RS("sfinances")%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RS("verfyflg")%></font></td>
      <td width="13%" align="center"><font size="2" color="#008040"><%=RS("verfydate")%></font></td>
    </tr>
    <tr align="center">
      <td width="36%" colspan="3" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">技术鉴定记录</font></td>
      <td width="25%" colspan="2" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">验收结论</font></td>
    </tr>
    <tr align="center">
      <td width="36%" colspan="3" align="center"><font size="2" color="#008040"><%=RS("judge")%></font></td>
      <td width="25%" colspan="2" align="center"><font size="2" color="#008040"><%=RS("conclusion")%></font></td>
    </tr>
  </table>
<%
  RS.MoveNext 
   Loop 
   RS.Close
%>
  <div align="center"><center><p><input type="submit" value="确定" name="B1">&nbsp;&nbsp;&nbsp; 
  <input type="reset" value="取消" name="B2"></p>
  </center></div>
</form>
<%if code=1 then%>

<p align="center"><script Language="JavaScript"><!--
alert("成功删除完工清单<%=delete%>！");
// --></script> <%end if%> <%if code=2 then%> </p>

<p align="center"><script Language="JavaScript"><!--
alert("已批准完工清单不能被删除！");
// --></script> <%end if%> </p>

<p align="center">　</p>
<%if detail =delete or detail ="" then%>
<%else%>
<%Set RSdetail = Conn.Execute("select * from ess.projbillselfitem where billno='"&detail&"'")
%>
<align="center">

<p align="center">自购设备完工清单项目表</p>
<div align="center"><div align="center"><center>

<table cellspacing=0 border="1" width="100%" bordercolor="#808080">
  <tr>
    <td width="12%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">单据编号</font></td>
    <td width="12%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备名称</font></td>
    <td width="12%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备规格</font></td>
    <td width="12%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">数量</font></td>
    <td width="13%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">单价</font></td>
    <td width="13%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">金额</font></td>
    <td width="13%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">出厂编号</font></td>
    <td width="13%" bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">机身序列号</font></td>
  </tr>
<% Do While Not RSdetail.EOF 
Set RSequipname = Conn.Execute("select name from ess.equipname where id='"&RSdetail("equipname")&"'")
Set RSequipspec = Conn.Execute("select name from ess.equipspec where id='"&RSdetail("equipspec")&"'")
%>
  <tr>
    <td width="12%" align="center"><font size="2" color="#008040"><%=RSdetail("billno")%></font></td>
    <td width="12%" align="center"><font size="2" color="#008040"><%=RSequipname(0)%></font></td>
    <td width="12%" align="center"><font size="2" color="#008040"><%=RSequipspec(0)%></font></td>
    <td width="12%" align="center"><font size="2" color="#008040"><%=RSdetail("amount")%></font></td>
    <td width="13%" align="center"><font size="2" color="#008040"><%=RSdetail("price")%></font></td>
    <td width="13%" align="center"><font size="2" color="#008040"><%=RSdetail("sum")%></font></td>
    <td width="13%" align="center"><font size="2" color="#008040"><%=RSdetail("outno")%></font></td>
    <td width="13%" align="center"><font size="2" color="#008040"><%=RSdetail("seriesno")%></font></td>
  </tr>
<% 
 RSdetail.MoveNext 
 Loop 
 RSdetail.Close
%>
</table>
</center></div><%end if%>
</div>
<!--#include file="page_tailer.inc" -->
</body>
</html>
