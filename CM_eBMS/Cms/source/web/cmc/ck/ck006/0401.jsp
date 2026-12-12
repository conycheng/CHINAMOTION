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



<script language="javascript" src="/cms/js/quickey.js"></script> 
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>
 


<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" class="bgpicture"  marginwidth="0" marginheight="0"  onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
      
    <td class="pt11"> 
      <p><b class="pt11">序列号商品修改</b></p>    
    <form name="form1" method="post">       

        <b>请输入表单编号,包括入库单、调拨单、退厂单<br>
        </b><br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr align="center">
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="512">表单编号：
                    <input type="text" name="SNO" size="20" onFocus="next(this)">
                  </td>
                </tr>
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="512"> 
                    <p align="center"> 
                      <input type="button"  onfocus=clickbutton(this)   name="b_next" value="下一步(F4)"  onclick=submitform("0402.jsp") class="pt11">
                      <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"  onclick=parenthref("indexout.jsp") class="pt11">
                    </p>
                  </td>
                </tr>
              </table> 
            </td> 
          </tr> 
        </table></form> 
       
     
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
