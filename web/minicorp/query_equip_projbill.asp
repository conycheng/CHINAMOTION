<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
 
detail=Request.Form("R1")
delete=Request.Form("R2")


billno = session("tranarray")(0)
VerfyDateform = session("tranarray")(1)
VerfyDateto = session("tranarray")(2)
stationid = session("tranarray")(3)
itemno = session("tranarray")(4)

'billno =Request.Form("DC3")
'VerfyDateform = Request.Form("DC1")
'VerfyDateto = Request.Form("DC2")
'stationid = Request.Form("D1")
'itemno = Request.Form("DC4")

if delete <>"" then
         Set RSverfyflg = Conn.Execute("select verfyflg from ess.projbill where billno='"&delete&"' ")
              if RSverfyflg(0) ="1" then
                  code=2
              else
                  Conn.execute("update ess.projbill set cancelflag='1',canceldate='"&session("today")&"',cancelname='"&session("username")&"'where billno='"&delete&"'")             
                  code=1
              end if
end if
Set RS=Conn.Execute("select * from ess.projbill where companyid='"&session("company")&"' and cancelflag is null and (billno='"&billno&"' or '"&billno&"' is null) and (VerfyDate >='"&VerfyDateform&"' or '"&VerfyDateform&"' is null) and (VerfyDate <='"&VerfyDateto&"' or '"&VerfyDateto&"' is null) and (stationid='"&stationid&"' or '"&stationid&"' is null) and (itemno='"&itemno&"' or '"&itemno&"' is null)  order by billno desc")
'response.write("select * from ess.projbill where companyid='"&session("company")&"' and cancelflag is null and (billno='"&billno&"' or '"&billno&"' is null) and (VerfyDate >='"&VerfyDateform&"' or '"&VerfyDateform&"' is null) and (VerfyDate <='"&VerfyDateto&"' or '"&VerfyDateto&"' is null) and (stationid='"&stationid&"' or '"&stationid&"' is null) and (itemno='"&itemno&"' or '"&itemno&"' is null)  order by billno desc")
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>查询及删除完工清单 </title>
</head>

<body>
<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{
for (i=0;i<theForm.R2.length;i++) if (theForm.R2[i].checked) break;

if (i<theForm.R2.length)
  {
if (confirm("确定要删除此完工清单?")) { }
else
{return (false);}
}
return (true);
}
// --></script>


<h2 align="center">查询及删除完工清单</h2>

<p align="center"><a href="introduce.asp">回到主页面</a></p>

<form method="POST" action="query_equip_projbill.asp"
onsubmit="return FrontPage_Form1_Validator(this)">
<table cellspacing=0 border="1" width="100%">
<% Do While Not RS.EOF %>
    <tr>
      <td align="center" bgcolor="#FFFF00"><font size="2">查看项目表</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">完工单编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">信息部编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">分公司</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">基站</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">完工日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">项目编号</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">安装材料费用</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">低值耗品费用</font></td>
      <td align="center" bgcolor="#FFFF00"><font size="2">删除完工清单</font></td>
    </tr>
    <tr>
      <td align="center"><input type="radio" value="<% = RS("billno") %>"
      name="R1"> </td>
      <td align="center"><%=RS("billno")%></td>
      <td align="center"><%=RS("infodeptno")%></td>
      <td align="center"><%=session("companyname")%></td>
      <td align="center"><%=FUT_GetEquipDetailFromID(RS("stationid"),"station")%></td>
      <td align="center"><%=FUT_NullToSpace(RS("overdate"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("itemno"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("stuffcost"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("lwvalecost"))%></td>
      <td align="center"><input type="radio" name="R2" value="<% = RS("billno") %>"></td>
    </tr>
    <tr>
      <td colspan="2" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">详细地址</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">经度</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">纬度</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填表人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填表日期</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">工程部负责人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">财务部负责人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核结果</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核日期</font></td>
    </tr>
    <tr>
      <td colspan="2" align="center"><%=FUT_NullToSpace(RS("address"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("longitude"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("latitude"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("dealwith"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("filldate"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("smanager"))%></td>
      <td align="center"><%=FUT_NullToSpace(RS("sfinances"))%></td>
      <td align="center"><%if RS("verfyflg")="1" then%>批准<%elseif RS("verfyflg")="0" then%>不批准<%else%>&nbsp;<%end if%></td>
      <td align="center"><%=FUT_NullToSpace(RS("verfydate"))%></td>
    </tr>
<%
  RS.MoveNext 
   Loop 
   RS.Close
%>
  </table>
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
// --></script> 
<%end if
if detail <> delete and detail <> "" then
	Set RSdetail = Conn.Execute("select * from ess.projbillitem where billno='"&detail&"'")
%> <p align="center">完工清单项目表</p>

<table cellspacing=0 border="1" width="100%" bordercolor="#808080">
  <tr>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">完工单编号</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">出库单号</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备编号</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备规格</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">频率</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">频段</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">其他指标</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">单价</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">数量</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">金额</font></td>
    <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">备注</font></td>
  </tr>
<% Do While Not RSdetail.EOF %>
  <tr>
    <td align="center"><%=RSdetail("billno")%></td>
    <td align="center"><%=RSdetail("outbillno")%></td>

<%
if RSdetail("equipno")<>"" then
	equipname1=FUT_GetEquipDetail(RSdetail("equipno"), "equipname")
	equipspec1=FUT_GetEquipDetail(RSdetail("equipno"), "equipspec")
	if isNull(RSdetail("frequency")) or RSdetail("frequency")="" then
		frequency1=FUT_GetEquipDetail(RSdetail("equipno"),"freq")
	else
		frequency1=FUT_GetEquipDetailFromID(RSdetail("frequency"), "freq")
	end if
else
	equipname1=FUT_GetEquipDetailFromID(RSdetail("equipname"), "equipname")
	equipspec1=FUT_GetEquipDetailFromID(RSdetail("equipspec"), "equipspec")
	frequency1=FUT_GetEquipDetailFromID(RSdetail("frequency"), "freq")
end if
%>
    <td align="center"><%=FUT_NullToSpace(RSdetail("equipno"))%></td>
    <td align="center"><%=FUT_GetEquipDetailFromID(RSdetail("equipname"), "equipname")%></td>
    <td align="center"><%=FUT_GetEquipDetailFromID(RSdetail("equipspec"), "equipspec")%></td>
    <td align="center"><%=FUT_GetEquipDetailFromID(RSdetail("frequency"), "freq")%></td>
    <td align="center"><%=FUT_GetEquipDetailFromID(RSdetail("freqseg"), "freqseg")%></td>
    <td align="center"><%=FUT_NullToSpace(RSdetail("otherindex"))%></td>
    <td align="center"><%=FUT_NullToSpace(RSdetail("price"))%></td>
    <td align="center"><%if RSdetail("equipno")<>"" then %>1<%else%><%=FUT_NullToSpace(RSdetail("amount"))%><%end if%></td>
    <td align="center"><%=FUT_NullToSpace(RSdetail("amntmoney"))%></td>
    <td align="center"><%=FUT_NullToSpace(RSdetail("remarks"))%></td>
  </tr>
<% 
	RSdetail.MoveNext 
Loop 
RSdetail.Close
%>
</table>
<%end if%>
<!--#include file="page_tailer.inc" -->
</body>
</html>
