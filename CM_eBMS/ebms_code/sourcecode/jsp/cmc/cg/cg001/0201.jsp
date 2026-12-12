<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="../../../commom.inc"%>
<%@ page contentType="text/html; charset=gb2312" %>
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
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<%
	AprilDisplay AprilDisplay_0201 = new AprilDisplay();
	AprilDisplay_0201.Showcg001_0201(response, out);
%>

<%
if (("POST".equals(request.getMethod())) && ("0100.jsp".equals((String)session.getAttribute("Submit_Page")))){
   AprilDisplay AprilDisplayCao = new AprilDisplay(request,response);
	 AprilDisplayCao.ClearSession();
   SplitDisplay SplitDisplayCao = new SplitDisplay(request,response,out);
   SplitDisplayCao.ClearSession();	
}	
%>

<html>
<head>
<title>作废定单</title>
<link rel="stylesheet" href="../../../ebms.css">
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">
  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
      
    <td class="pt11"> 
      <p class="pt11"><b class="pt11"><span style="mso-bidi-font-size: 10.0pt; font-family: 宋体; mso-ascii-font-family: Times New Roman; mso-hansi-font-family: Times New Roman; mso-bidi-font-family: Times New Roman; mso-font-kerning: 1.0pt; mso-ansi-language: EN-US; mso-fareast-language: ZH-CN; mso-bidi-language: AR-SA"><font color="#0000FF">采购订单作废</font></span></b></p>    
        
      <form name="form1" method="post" action="0201.jsp">
        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="512" align="right">采购定单编号: 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="512" align="left"> 
                    <input type="text" name="QUERY_VALUE" size="27" onfocus="next(this)" >
                  </td>
                </tr>
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="1024" align="right">作废原因:</td>
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="1024" align="left"> 
                    <textarea name="memo" cols="30" onfocus="next(this)"></textarea>
                  </td>
                </tr>
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="1024" align="center" colspan="2"> 
                    <p align="center"> 
                      <input type="button" onfocus=clickbutton(this) name="b_next" value="下一步(F4)"  onClick=fNextStep("010201.jsp")  class="pt11">
                      <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)"   onClick=back("0100.jsp")  class="pt11">
                    </p>
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
      </form> 
         </table> 
</body>
</html> 
<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>
<%
session.setAttribute("Submit_Page","0201.jsp");
%>