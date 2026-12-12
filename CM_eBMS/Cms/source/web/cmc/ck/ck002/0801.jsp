<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		李富雄
Updated：		
Date：			2001-03-28
-->

<%@ page language="java" contentType="text/html; charset=gb2312" %>
<%@ 
		page import="
						java.io.*,
						javax.servlet.*,
						java.util.*,
						javax.servlet.http.*,
						client.cm.ebms.cmc.share.*
						"	
%>

<%
 if (!LoginCheck.isTruely(request,response))  return;
%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<html>
<head>
<title> 调拨申请单修改 </title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

</script>
<body bgcolor="#FFFFFF" class="bgpicture"  topmargin="0" onload="foc()">

<form method="post" action="" name="form1" onsubmit="return Purchase()">

<table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" height=40><td class="pt11blue">调拨申请单修改</td></tr>
</table>

 <table width="520" border="0" cellspacing="1" cellpadding="1" align="center"  bgcolor="#000099"  class="pt11">
     <tr align="center"> 
         <td height="35" bgcolor="#FFFFFF">调拨申请单号: <input type="text" name="sto_no" size="18" class="pt9"  onFocus="next(this)" > </td>
     </tr>
</table>

        <br>
        <br>

 <table width=100% border="0" cellspacing="0" cellpadding="0">
     <tr align="center"> 
        <td> 
              <input type="button" name="b_next" value="下一步(F4)"  OnFocus=clickbutton(this) OnClick=submitform("0802.jsp") class="pt11"  >
              <input type="button" name="b_back" value="退出(Alt+R)" class="pt11" >
        </td>
     </tr>
     <tr align="center"><td align="center">&nbsp;</td></tr>
     <tr align="center"><td> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td></tr>
 </table>

</form>
</body>
</html>
<%
SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
SystemOprate_Tmp1.ResetSystemParameter();
SplitDisplay SplitDisplay_tmp1 = new SplitDisplay (request, response);
SplitDisplay_tmp1.ClearSession();
%>
