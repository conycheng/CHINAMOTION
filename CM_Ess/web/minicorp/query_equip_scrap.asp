<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
delete=Request.Form("R1")
if delete<>"" then
         Set RSverfyflg = Conn.Execute("select verfyflg from ess.scrap where billno='"&delete&"' ")
         if RSverfyflg(0) ="1" then
                  code=2
              else
                  Conn.execute("update ess.scrap set cancelflag='1',canceldate='"&session("today")&"',cancelname='"&session("username")&"'where billno='"&delete&"' ")
                  code=1
              end if
end if
Set RS = Conn.Execute("select * from ess.scrap where companyid='"&session("company")&"' and cancelflag is null order by billno desc")

%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>查询及删除设备报损申请表</title>
</head>

<body>
<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{
for (i=0;i<theForm.R1.length;i++) if (theForm.R1[i].checked) break;

if (i<theForm.R1.length)
  {
if (confirm("确定要删除此工程物资调拨单?")) { }
else
{return (false);}
}
return (true);
}
// --></script>


<h2 align="center">查询及删除设备报损申请表</h2>
<p align="center"><a href="introduce.asp">返回主页面</a></p>
<%if code=1 then%>
<p align="center"><script Language="JavaScript"><!--
alert("成功删除设备报损申请表<%=delete%>！");
// --></script> <%end if%> <%if code=2 then%></p>

<p align="center"><script Language="JavaScript"><!--
alert("已批准申领表不能被删除！");
// --></script>  </p><%end if%>

<form method="POST" action="query_equip_scrap.asp" name="FrontPage_Form1"
onsubmit="return FrontPage_Form1_Validator(this)">
<% Do While Not RS.EOF %>
  <div align="center"><center><table cellspacing=0 border="1" width="100%">
    <tr>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">单据编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">信息部编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">申报单位</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">填报日期</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">设备编号</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">资产原值</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">累计折旧</font></td>
      <td bgcolor="<%=Default_TitleBGColor%>" align="center"><font size="2">资产净值</font></td>
      <td bgcolor="#FFFF00" align="center"><font size="2">删除报损表</font></td>
    </tr>
    <tr align="center">
      <td><font size="2" color="#008040"><%=RS("billno")%></font></td>
      <td><font size="2" color="#008040"><%=RS("infodeptno")%></font></td>
      <td><font size="2" color="#008040"><%=session("companyname")%></font></td>
      <td><font size="2" color="#008040"><%=RS("repdate")%></font></td>
      <td><font size="2" color="#008040"><%=RS("equipno")%></font></td>
      <td><font size="2" color="#008040"><%=RS("equipvalue")%></font></td>
      <td><font size="2" color="#008040"><%=RS("depreciation")%></font></td>
      <td><font size="2" color="#008040"><%=RS("netvalue")%></font></td>
      <td><font size="2">　 <input type="radio" value="<%=RS("billno")%>" name="R1"></font></td>
    </tr>
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">制造厂家</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">已使用年限</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">出厂年月</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">估计处理价格</font></td>
      <td colspan="2" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">描述（资产现状及处理原因）</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">填表人</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">工程部签名</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">分公司总经理</font></td>
    </tr>
    <tr align="center">
      <td><font size="2" color="#008040"><%=RS("producer")%></font></td>
      <td><font size="2" color="#008040"><%=RS("usedyear")%></font></td>
      <td><font size="2" color="#008040"><%=RS("outdate")%></font></td>
      <td><font size="2" color="#008040"><%=RS("estivalue")%></font></td>
      <td colspan="2"><font size="2" color="#008040"><%=RS("describe")%></font></td>
      <td><font size="2" color="#008040"><%=RS("handle")%></font></td>
      <td><font size="2" color="#008040"><%=RS("smanager")%></font></td>
      <td><font size="2" color="#008040"><%=RS("sgrlmang")%></font></td>
    </tr>
    <tr align="center">
      <td align="center" bgcolor="<%=Default_TitleBGColor%>" colspan="4"><font size="2">技术鉴定及处理意见</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>" colspan="2"><font size="2">备注</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>">　</td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核结果</font></td>
      <td align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">审核日期</font></td>
    </tr>
    <tr align="center">
      <td colspan="4"><font size="2" color="#008040"><%=RS("dealview")%></font></td>
      <td colspan="2"><font size="2" color="#008040"><%=RS("remarks")%></font></td>
      <td>　</td>
      <td><font size="2" color="#008040"><%if RS("verfyflg")="1" then%><%="批准"%> <%end if%> <%if RS("verfyflg")="0" then%> <%="不批准"%> <%end if%> </font></td>
      <td><font size="2" color="#008040"><%=RS("verfydate")%></font></td>
    </tr>
  </table>
  </center></div><% 
 RS.MoveNext 
 Loop 
 RS.Close
%>
<div align="center"><center><p><input type="submit" value="确定" name="B1">&nbsp;&nbsp;&nbsp; 
  <input type="reset" value="取消" name="B2"> </p>
  </center></div>
</form>
<!--#include file="page_tailer.inc" -->
</body>
</html>
