<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
detail=Request.Form("R1")
delete=Request.Form("R2")
if delete <> "" then

              Set RSverfyflg = Conn.Execute("select verfyflg from ess.equipapp where appealno='"&delete&"' ")
              if RSverfyflg(0) ="1" then
                  code=2
              else         
                  Conn.execute("update ess.equipapp set cancelflag='1',canceldate='"&session("today")&"',cancelname='"&session("username")&"'where appealno='"&delete&"' ")
                  code=1
              end if
end if
set cn = server.createobject("ADODB.Connection")
cn.open  "szdbs2","ess","eeeeee"
set rs = server.createobject("ADODB.Recordset")
str = "select appealno,infodeptno,appdate,itemno,reporter,subssign,instead,verify,verfyflg,verfydate,memo from ess.equipapp where companyid='"&session("company")&"' and cancelflag is null order by appealno desc"
rs.open str,cn,1
'Set RS=Conn.Execute("select appealno,infodeptno,appdate,itemno,reporter,subssign,instead,verify,verfyflg,verfydate,memo from ess.equipapp where companyid='"&session("company")&"' and cancelflag is null order by appealno desc")
'Set RScount=Conn.Execute("select floor(count(1)/20) + 1 psize,count(1) num from ess.equipapp where companyid='"&session("company")&"' and cancelflag is null order by appealno desc")
'response.write("pagecount:"&RS.Pagesize&"<BR>")
'response.write("recordcount:"&RS.recordcount&"<BR>")
'response.write("Pagecount:"&RS.PageCount)
'response.end

rs.PageSize = 10 
'设置你一页要显示的多少条留言记录。
Page = CLng(Request("Page")) 
If Page < 1 Then Page = 1 
If Page >rs.PageCount Then Page = rs.PageCount
ShowOnePage rs, Page
'检查Request("Page")所读取的页码是否在有效的范围内。
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb_2312-80">
<title>查询及删除设备申领表</title>
</head>

<body>

<h2 align="center">查询及删除设备申领表</h2>

<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{
for (i=0;i<theForm.R2.length;i++) if (theForm.R2[i].checked) break;

if (i<theForm.R2.length)
  {
if (confirm("确定要删除此设备申领表?")) { }
else
{return (false);}
}
return (true);
}
// --></script>
<p align="center"><a href="introduce.asp">回到主页面</a></p>

<form method="POST" align="center" action="query_equip_app.asp"
onsubmit="return FrontPage_Form1_Validator(this)">

<% 
If Page <> 1 Then 
Response.Write "<A HREF=query_equip_app.asp?Page=1>第一页</A>" 
Response.Write "<A HREF=query_equip_app.asp?Page=" & (Page-1) & ">上一页</A>"
End If 
If Page <> rs.PageCount Then 
Response.Write "<A HREF=query_equip_app.asp?Page=" & (Page+1) & ">下一页</A>" 
Response.Write "<A HREF=query_equip_app.asp?Page=" & rs.PageCount & ">最后一页</A>" 
End If
%> 
页数：<font color="#FF0000"><%=Page%>/<%=rs.PageCount%>&nbsp;&nbsp;&nbsp;总记录数：<%=rs.RecordCount%></font> 

  <div align="center"><center><table cellspacing=0 border="1" width="100%">
    <tr>
      <td align="center" bgcolor="#FFFF00"><font size="2">查看项目表</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">申请表编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">信息部编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">申领日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">分公司</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">项目号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">是否备用</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">是否换机</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">填报人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">分公司工程部签名</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">审核结果</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">审核日期</font></td>
      <td align="center" bgcolor="#FFFF00"><font size="2" color="#000000">删除</font></td>
    </tr>
<%
rs.AbsolutePage = Page 
For iPage = 1 To rs.PageSize 
%>
    <tr>
      <td align="center"><input type="radio" value="<% = RS(0) %>"
      name="R1"></td>
      <td align="center"><% = FUT_NullToSpace(RS(0)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(1)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(2)) %></td>
      <td align="center"><%=session("companyname")%></td>
      <td align="center"><% = FUT_NullToSpace(RS(3)) %></td>
      <td align="center"><%if RS(10)="1" then%>备用<%elseif RS(10)="2" then%>借用<%elseif RS(10)="3" then%>工具<%else%>&nbsp<%end if%></td>
      <td align="center"><%if RS(6)="1" then%>换机<%elseif RS(6)="2" then%>报损<%else%>&nbsp<%end if%></td>
      <td align="center"><% = FUT_NullToSpace(RS(4)) %></td>
      <td align="center"><% = FUT_NullToSpace(RS(5)) %></td>
      <td align="center"><%if RS(8)="1" then%>批准<%elseif RS(8)="0" then%>不批准<%else%>&nbsp;<%end if%></td>
      <td align="center"><% = FUT_NullToSpace(RS(9)) %></td>
      <td align="center"><input type="radio" name="R2" value="<% = RS(0) %>"></td>
    </tr>
<%
rs.MoveNext 
If rs.EOF Then Exit For 
Next 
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
alert("成功删除设备申领表<%=delete%>！");
// --></script> 
<%elseif code=2 then%>
<script Language="JavaScript"><!--
alert("已批准设备申领表不能被删除！");
// --></script>
<%end if%>
<%if detail<>delete and detail<>"" then
	Set RSdetail = Conn.Execute("select stationid,equipname,equipspec,equipfreq,freqseg,unit,amount,schemeflag,coststyle,remarks from ess.equipappitem where appealno='"&detail&"' and stockform='1'")
%>
<div align="center"><center>
<p>申领设备</p>
<table cellspacing=0 border="1" width="100%">
  <tr align="center">
    <td bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">申请表编号</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">基站名</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备名称</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备规格</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备频率</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">设备频段</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">单位</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">数量</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">费用类别</font></td>
    <td bgcolor="<%=Default_TitleBGColor%>"><font size="2" color="#000000">备注</font></td>
  </tr>
<% Do While Not RSdetail.EOF %>
  <tr>
    <td align="center"><%=detail%></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("stationid"),"station")%></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("equipname"),"equipname") %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("equipspec"),"equipspec") %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("equipfreq"),"freq") %></td>
    <td align="center"><% = FUT_GetEquipDetailFromID(RSdetail("freqseg"),"freqseg") %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(5)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(6)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(8)) %></td>
    <td align="center"><% = FUT_NullToSpace(RSdetail(9)) %></td>
  </tr>
<% 
 RSdetail.MoveNext 
 Loop 
 RSdetail.Close
%>
</table>
<%Set RSdetail2 = Conn.Execute("select stationid,equipname,equipspec,amount,price,sum,remarks from ess.equipappitem where appealno='"&detail&"' and stockform='2'")%>
<p align="center">自购设备</p>
<table cellspacing=0 border="1" width="100%">
  <tr>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">清单编号</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">基站名</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备规格</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">数量</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">单价</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">金额</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">备注</font></td>
  </tr>
<% Do While Not RSdetail2.EOF%>
  <tr>
    <td align="center"><%=detail%></td>
    <td align="center"><%=FUT_GetEquipDetailFromID(RSdetail2("stationid"),"station")%></td>
    <td align="center"><%=FUT_GetEquipDetailFromID(RSdetail2("equipname"),"equipname")%></td>
    <td align="center"><%=FUT_GetEquipDetailFromID(RSdetail2("equipspec"),"equipspec")%></td>
    <td align="center"><%=FUT_NullToSpace(RSdetail2(3))%></td>
    <td align="center"><%=FUT_NullToSpace(RSdetail2(4))%></td>
    <td align="center"><%=FUT_NullToSpace(RSdetail2(5))%></td>
    <td align="center"><%=FUT_NullToSpace(RSdetail2(6))%></td>
  </tr>
<% 
 RSdetail2.MoveNext 
 Loop 
 RSdetail2.Close
%>
</table>
<%
Set RS=Conn.Execute("select reporter,verfyflg from ess.equipapp where appealno='"&detail&"'")
'response.write("select reporter,verfyflg from ess.equipapp where appealno='"&detail&"'")
if (session("username")=RS(0)) and (isNull(RS(1)) or (RS(1)<>"1")) then%>
<form method="POST" align="center" action="modify_equip_app.asp">
<input type="hidden" value="<%=detail%>" name="detail">
<input type="submit" value="修改">
</form>
<%end if%>
</center></div>
<%end if%>
<!--#include file="page_tailer.inc" -->
</body>
</html>
