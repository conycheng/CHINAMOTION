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
 


<script language="javascript">

function href0()
{
parent.location.href="indexout.jsp"
}


</script>


<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="top"> 
    <td> 
      <p><b class="pt11"><font color="#0000FF">入 库 单 作 废</font></b></p>
     <form method="post" action="" name="form1">
        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#003399">
          <tr>
            <td>
              <table width="520" border="0" cellspacing="1" cellpadding="1" class="pt9" height="29">
                <tr bgcolor="#FFFFFF"> 
                  <td height="30" width="200" align="right">入库单编号：</td>
                  <td height="30" width="320"> 
                    <input type="text" name="stor_rec_no" size="20" onFocus="next(this)" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="入库单编号">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td height="30" width="200" align="right">作废原因：</td>
                  <td height="30" width="320"> 
                    <input type="text" name="ifvalid" size="50" onFocus="next(this)" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="作废原因">
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <table width="520" border="0" cellspacing="1" cellpadding="1" align="center">
          <tr align="center"> 
            <td class="pt11" height="35" width="512"> 
              <p align="center"> 
                <input type="button"  onfocus=clickbutton(this)   name="b_next" value="下一步(F4)"   onclick=CheckAllValid("0302.jsp")  class="pt11">
                <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onclick=parenthref("indexout.jsp") class="pt11">
                
              </p>
            </td>
          </tr>
        </table>
      </form>
  </table> 
</body></html> 
<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
 SplitDisplay SplitDisplay_tmp1 = new SplitDisplay (request, response);
 SplitDisplay_tmp1.ClearSession();
%>
