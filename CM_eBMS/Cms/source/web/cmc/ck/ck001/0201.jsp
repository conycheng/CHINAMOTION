<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		周浩靓
Updated：		
Date：			2001-03-28
-->

<%
	//no cache cotroll  inc page
    response.setHeader("Pragma", "No-cache");
    response.setHeader("Cache-Control", "no-cache");
    response.setDateHeader("Expires", 0);
%>

<%@ page contentType="text/html;charset=gb2312" %>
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



<html>
<head>
<title>欢迎使用润迅概念EBMS-CMC系统</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css" type="text/css">
</head>
<script language="javascript" src="/cms/js/quickey.js"></script> <script language="javascript" src="/cms/js/enter.js"></script><script language="javascript" src="/cms/js/CheckAll.js"></script>


<body bgcolor="#FFFFFF" topmargin="0"class="bgpicture"  onload="foc()">
<form name="form1" method="post"  >
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF">入库单查询打印</font></b></font> 
        <br>
        <br>
        <table width="" border="0" cellspacing="1" cellpadding="1" height="32" >
          <tr bgcolor="#FFFFFF"> 
            <td> 
              <div align="right"><font color="#000000" class="pt9">查询条件</font></div>
            </td>
            <td> 
              <select name="QUERY_NAME" class="pt9" onFocus="next(this)" size="1">
                <option value="1">按时间</option>
                <option value="2">按供货商</option>
                <option value="3">按交易点</option>
                <option value="4">制单人代码</option>
                <option value="5">入库单号</option>
              </select>
            </td>
            <td width=""> 
              <select name="QUERY_CONDITION" class="pt9" onFocus="next(this)">
                <option value="&lt;=">小于等于</option>
                <option value="=">等于</option>
                <option value="&gt;">大于</option>
                <option value="&gt;=">大于等于</option>
                <option value="!=">不等于</option>
              </select>
            </td>
            <td> 
              <input type="text" name="QUERY_VALUE"  onfocus="next(this)" class="pt9" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="退厂单查询条件">
            </td>
          </tr>
        </table>
        <p>&nbsp;</p>
        <table width="437" border="0" cellspacing="1" cellpadding="1" height="32"  align="center">
          <tr bgcolor="#FFFFFF"  align="center"> 
            <td> 
              <input type="button"  onfocus=clickbutton(this)   name="b_submit" value="查询(F2)" onclick=CheckAllValid("0202.jsp") class="pt11" >
              <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onclick=parenthref("indexout.jsp") class="pt11">
          </tr>
        </table>
        <p>&nbsp; </p>
        </td>
    </tr>
  </table>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>
<%
 SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
 SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
 SystemOprate_Tmp1.ResetSystemParameter();
 SplitDisplay SplitDisplay_tmp1 = new SplitDisplay (request, response);
 SplitDisplay_tmp1.ClearSession();
%>
