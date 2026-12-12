<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<!--#include file="page_header.inc" -->
<%
equipself_1=Request.Form("D1")
        if equipself_1 <> ""	then
		      Session("equipself_1")=equipself_1
		      Session("equipself_2")=Request.Form("D2")
            Session("equipself_3")=Request.Form("D3")
            Session("equipself_4")=Request.Form("D4")
            Session("equipself_5")=Request.Form("D5")
            Session("equipself_6")=Request.Form("D6")

            Response.Redirect "equip_projbillself_step2.asp"
       end if
%>
<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>自购设备安装完工清单1 </title>
</head>

<body>
<script Language="JavaScript"><!--
function FrontPage_Form1_Validator(theForm)

{

    if (theForm.D1.value =="")
  {
    alert("请按顺序至少选择一种设备名称!");
    theForm.D1.focus();
    return (false);
  }
    return (true);
}
// --></script>


<p align="center"><font size="4" color="#008000">自购设备安装完工清单（一）</font></p>

<p align="center"><a href="introduce.asp">返回主页面</a></p>

<p>　</p>

<form method="POST" action="equip_projbillself.asp" onsubmit="return(FrontPage_Form1_Validator(this))" name="Form1">
  <div align="center"><center><table cellspacing=0 border="1" width="100%">
    <tr>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备名称*</font></td>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">设备规格型号</font></td>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">数量</font></td>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">单价</font></td>
      <td width="14%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">金额</font></td>
      <td width="15%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">出厂编号</font></td>
      <td width="15%" align="center" bgcolor="<%=Default_TitleBGColor%>"><font size="2">机身序列号</font></td>
    </tr>
<%for i=1 to 6
      set RS=conn.execute("select id,name from ess.equipname")
%>
    <tr>
      <td width="14%"><select name="D<%=i%>" size="1">
        <option value></option>
<%Do while not RS.EOF	 %>        <option value="<%=RS("id")%>"><%=RS("name")%> </option>
<%RS.movenext%><%loop%>      </select></td>
      <td width="14%">　</td>
      <td width="14%">　</td>
      <td width="14%">　</td>
      <td width="14%">　</td>
      <td width="15%">　</td>
      <td width="15%">　</td>
    </tr>
<%next%>
  </table>
  </center></div><div align="center"><center><p><input type="submit" value="确定" name="B1"></p>
  </center></div>
</form>
<%session("number")=0%>
<!--#include file="page_tailer.inc" -->
</body>
</html>
