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



<script language="javascript" src="/cms/js/quickey.js"></script> <script language="javascript" src="/cms/js/enter.js"></script><script language="javascript" src="/cms/js/CheckAll.js"></script>
 
<script languge="javascript">
function href0()
{
parent.location.href="indexout.jsp"
}
function href1()
{
window.location.href=""
}
function href2()
{
window.location.href="0102.jsp"
}
function href3()
{
window.location.href=""
}
</script>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0"  onload="foc()">
  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
      <td> 
        
      <p><b class="pt11"><font color="#0000FF">退 厂 单</font></b></p>
        
         <form name="form1" method="post" action="">   
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" height="27">
          <tr> 
            <td height="22" width="100"> 
              <p align="right">退厂单号：</p>
            </td>
            <td height="22" colspan="3"> 
              <input onfocus="next(this)" type="text" name="RETURN_NO" size="50"   CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="退厂单号">
            </td>
          </tr>

		  <tr> 
            <td height="22" width="100"> 
              <p align="right">退厂原因：</p>
            </td>
            <td height="22" colspan="3"> 
              <input onfocus="next(this)" type="text" name="RETURN_DESC" size="50"   CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="退厂原因">
            </td>
          </tr>
        </table>
        <input type="button"  onfocus=clickbutton(this)   name="b_next" value="下一步(F4)" class="pt11"  onclick=CheckAllValid("0102.jsp")>
<input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onclick=parenthref("indexout.jsp") class="pt11">
      </form>        
      
    </td>        
    </tr>        
  </table>        
        
<div align="center"></div>        
<div align="center"></div>        
</body></html>        
<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
 SplitDisplay SplitDisplay_tmp1 = new SplitDisplay (request, response);
 SplitDisplay_tmp1.ClearSession();
%>
