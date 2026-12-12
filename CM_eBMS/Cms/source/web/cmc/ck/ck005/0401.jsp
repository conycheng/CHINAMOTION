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
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()" >
<form method="post" action="" name="form1">

<table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" height=40><td class="pt11blue">盘 点 表 数 据 修 改</td></tr>
</table>

	   <br>
       <br>

 <table width=520 border="0" cellspacing="1" cellpadding="1" class="pt11"   align="center"  bgcolor="#003399" >
   <tr bgcolor="#FFFFFF"> 
     <td align="center">营业点编号:<input type="text" name="transite"  size="20"  onfocus="next(this)"  CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="营业点编号"> </td>
   </tr>
   <tr  bgcolor="#FFFFFF">
	 <td align="center">盘点日期:<input type="text" name="trandate"  size="20"  onfocus="next(this)"  CM_EBMS_CMC_Check="date" CM_EBMS_CMC_Title="盘点日期"> </td>
   </tr>
 </table>

        <br>
        <br>

<table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" height=40>
		<td>
			  <input type="button" name="b_next" value="下一步(F4)"  OnFocus=clickbutton(this) OnClick=CheckAllValid("0402.jsp") class="pt11">
              <input type="button" name="b_back" value="返回(Alt+R)"   OnFocus=clickbutton(this) OnClick=href("index.jsp") class="pt11">
		</td>
  </tr>
</table>

</form> 
</body></html>  

<%
SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
SystemOprate_Tmp1.ResetSystemParameter();
SplitDisplay SplitDisplay_tmp1 = new SplitDisplay (request, response);
SplitDisplay_tmp1.ClearSession();
%>
