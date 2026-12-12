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
window.location.href="0302.jsp"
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

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
      <td>
      <p><b class="pt11"><font color="#0000FF">损 益 单 确 认</font></b></p>           
        
      <form method="post" action="0302.jsp" name="form1">
        <b>请输入损益单编号</b> <br>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr align="center">
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="512">损益单编号： 
                    <input type="text" name="RETURN_SN" size="20" onFocus="next(this)">
                  </td>
                </tr>
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="512"> 
                    <p align="center"> 
                      <input type="button"  onfocus=clickbutton(this)   name="b_next" value="下一步(F4)"  onclick=submitform("0302.jsp") class="pt11">
                      <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"  onclick=parenthref("indexout.jsp") class="pt11">
                    </p>
                  </td>
                </tr>
              </table> 
            </td> 
          </tr> 
        </table></form> 
       
     
  </table> </body></html> 
<%
 SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
 SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
 SystemOprate_Tmp1.ResetSystemParameter();
 SplitDisplay SplitDisplay_tmp1 = new SplitDisplay (request, response);
 SplitDisplay_tmp1.ClearSession();
%>
