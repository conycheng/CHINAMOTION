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
<title> 调拨单打印 </title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body bgcolor="#FFFFFF" class="bgpicture"  topmargin="0" onload="foc()">

<form method="post" action="" name="form1" onsubmit="return Purchase()">

<table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" height=40><td class="pt11blue">调拨单查询打印 </td></tr>
</table>

	   <br>
       <br>

 <table width=520 border="0" cellspacing="1" cellpadding="1" class="pt11"   align="center"  bgcolor="#003399" >
   <tr bgcolor="#FFFFFF" align="center"> 
     <td colspan="2" height="13" >查询字段</td>
     <td width="113" height="13">逻辑条件</td>
     <td colspan="2" width="302" height="13">查询条件</td>
   </tr>
   <tr bgcolor="#FFFFFF"> 
     <td colspan="2" align="center"> 
       <select name="select1" class="pt9" onfocus="next(this)">
       <option value=1>按时间</option>
 <option value=2>按调出地</option>
       <option value=3>按调入地</option>
   <option value=4>制单人</option>
   <option value=5>调拨单号</option>
       </select>
     </td>
     <td width="113" align="center"> 
       <select name="select2" class="pt9" onfocus="next(this)">
         <option value="&lt;"></option>
         <option value="&lt;=">&lt;=</option>
         <option value="=">=</option>
         <option value="&gt;">&gt;</option>
         <option value="&gt;=">&gt;=</option>
         <option value="!=">!=</option>
       </select>
     </td>
     <td colspan="2" align="center" width="302"> 
       <input type="text" name="select3" size="36" onfocus="next(this)"  CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="查询条件">
     </td>
   </tr>
 </table>

        <br>
        <br>

 <table width=100% border="0" cellspacing="0" cellpadding="0">
     <tr align="center"> 
        <td> 
              <input type="button" name="b_next" value="下一步(F4)"  OnFocus=clickbutton(this) OnClick=CheckAllValid("0302.jsp") class="pt11"  >
              <input type="button" name="b_back" value="返回(Alt+R)"  OnFocus=clickbutton(this) OnClick=href("index.jsp") class="pt11" >
        </td>
     </tr>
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
