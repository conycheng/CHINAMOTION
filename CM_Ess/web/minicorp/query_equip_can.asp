<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
detail=Request.Form("R1")
delete=Request.Form("R2")
Response.Write(detail)
Response.Write(delete)
 
if delete <> "" then

              Set RSverfyflg = Conn.Execute("select verfyflag from ess.equipcan where billno='"&delete&"' ")
              if RSverfyflg(0) ="1" then
                  code=2
              else         
              Conn.execute("update ess.equipcan set cancelflag='1',canceldate='"&session("today")&"',cancelname='"&session("username")&"' where billno='"&delete&"' ")        
                  code=1
              end if
end if
Set RS=Conn.Execute("select billno,companyid,inclass,candate,indate,reporter,subssign,headsign,verfyflag,verfydate from ess.equipcan where companyid='"&session("company")&"' and cancelflag is null order by billno desc")

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>查询及删除退库申请单</title>
</head>

<body>

<h2 align="center">查询及删除退库申请单</h2>

<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{
for (i=0;i<theForm.R2.length;i++) if (theForm.R2[i].checked) break;

if (i<theForm.R2.length)
  {
if (confirm("确定要删除此退库申请单?")) { }
else
{return (false);}
}
return (true);
}
// --></script>
<p align="center"><a href="introduce.asp">回到主页面</a></p>

<form method="POST" align="center" action="query_equip_can.asp"
onsubmit="return FrontPage_Form1_Validator(this)">
  <div align="center"><center><table cellspacing=0 border="1" width="100%">
    <tr>
      <td align="center" bgcolor="#FFFF00"><font size="2">查看项目表</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">退库单编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">分公司</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">退库类型</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">申请日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">退库日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">填报人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">分公司工程部签名</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">审核人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">审核结果</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">审核日期</font></td>
      <td align="center" bgcolor="#FFFF00"><font size="2" color="#000000">删除</font></td>
    </tr>
<% Do While Not RS.EOF %>
    <tr>
      <td align="center"><input type="radio" value="<% = RS(0) %>"
      name="R1"></td>
      <td align="center"><% = FUT_NullToSpace(RS(0)) %></td>
      <td align="center"><%=session("companyname")%></td>
      <td align="center"><%if RS("inclass")=2 then%>分公司好设备退库<%elseif RS("inclass")=3 then%>分公司维修好设备退库<%elseif RS("inclass")=4 then%>分公司待维修设备退库<%elseif RS("inclass")=5 then%>分公司报废设备退库<%end if%></td>
      <td align="center"><% = FUT_NullToSpace(RS(3)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(4)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(5)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(6)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(7)) %></td>
      <td align="center"><%if RS(8)="1" then%>批准<%elseif RS(8)="0" then%>不批准<%else%>&nbsp;<%end if%></td>
      <td align="center"><% = FUT_NullToSpace(RS(9)) %></td>
      <td align="center"><input type="radio" name="R2" value="<% = RS(0) %>"></td>
    </tr>
<%
  RS.MoveNext 
   Loop 
   RS.Close
%>
    <tr>
      <td align="center" colspan="13"><input type="submit"
      value="确定" name="B1">&nbsp;&nbsp;&nbsp; <input type="reset" value="取消" name="B2"></td>
    </tr>
  </table>
  </center></div><p>　</p>
</form>
<%if code=1 then%>
<script Language="JavaScript"><!--
alert("成功删除退库申请单<%=delete%>！");
// --></script> 
<%elseif code=2 then%>
<script Language="JavaScript"><!--
alert("已批准退库申请单不能被删除！");
// --></script>
<%end if%>
<%if detail<>delete and detail<>"" then
	Set RSdetail = Conn.Execute("select maintain,equipment.stationid,equipment.equipname,equipment.equipspec,equipment.freqseg,equipment.equipfreq,equipment.unit,qty,equipment.id,equipment.outno,equipment.seriesno,remarks from ess.equipcanitem,equipment where (equipment.id =equipcanitem.id or equipment.seriesno =equipcanitem.seriesno) and equipcanitem.billno='"&detail&"'")
'	Response.Write("select maintain,equipment.stationid,equipment.equipname,equipment.equipspec,equipment.freqseg,equipment.equipfreq,equipment.unit,qty,equipment.id,equipment.outno,equipment.seriesno,remarks from ess.equipcanitem,equipment where equipment.id =equipcanitem.id and equipcanitem.billno='"&detail&"'")
'        response.end
%>
<div align="center"><center>
<p>退库设备</p>
<table cellspacing=0 border="1" width="150%">
  <tr align="center">
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">报修单号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">基站名称</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备名称</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">规格型号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备频段</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备频率</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">单位</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">数量</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备编号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">出厂编号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">机身序列号</font></td>
	<td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">备注</font></td>
  </tr>
<% Do While Not RSdetail.EOF %>
  <tr>
    <td align="center"><% = FUT_NullToSpace(RSdetail(0)) %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("stationid"),"station")%></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("equipname"),"equipname") %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("equipspec"),"equipspec") %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("freqseg"),"freqseg") %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("equipfreq"),"freq") %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(6)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(7)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(8)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(9)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(10)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(11)) %></td>
  </tr>
<% 
 RSdetail.MoveNext 
 Loop 
 RSdetail.Close
%>
</table>
<%
Set RS=Conn.Execute("select reporter,verfyflag from ess.equipcan where billno='"&detail&"'")
if (session("username")=RS(0)) and (isNull(RS(1)) or (RS(1)<>"1")) then%>
<form method="POST" align="center" action="modify_equip_can.asp">
<input type="hidden" value="<%=detail%>" name="detail">
<input type="submit" value="修改">
</form>
<%end if%>
</center></div>
<%end if%>
<!--#include file="page_tailer.inc" -->
</body>
</html>
