<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
<%@include file="/incl/common.inc" %>

<html>

<!--head d-->

<%@include file="/incl/head.jsp" %>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
%>
 
<body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" class=bgpic>
<table width="772" border="0" cellspacing="0" cellpadding="0">
	
  <%@include file="/incl/top.jsp" %>
  <tr valign="top"> 
    <td height="46"> 
      <table width="772" border="0" cellspacing="0" cellpadding="0" height="49" background="/cms/image/top_02.gif">
        <tr> 
          <td valign="top" height="31"> 

            
          </td>
        </tr>
      </table>
    </td>
  </tr>
  <tr> 
    <td valign="top"> 
      <table width="772" border="0" cellspacing="0" cellpadding="0">
        <tr> 
          	
      
            <%@include file="/incl/left.jsp" %>
          <td width="542" valign="top">
            <table width="542" border="0" cellspacing="0" cellpadding="0">
              <tr> 
                <td height="383" valign="top"> 
                  <table width="542" border="0" cellspacing="5" cellpadding="5">
                    <tr> 
                      <td align="center" valign="top"><!-- #BeginEditable "data_input" --> 
      
                        
                      <form name="form1" method="post" action="second.jsp">
                          <p>&nbsp;</p>
                          <p><b><font color="#FF0000" size="5">欢迎使用CMS正式版</font></b></p>
                          <p>&nbsp;</p>
                          <p>仓库/店面号: 
                            <input type="text" name="textbox3" size="20">
                          </p>
                          <p>用户编号: 
                            <input type="text" name="textbox" size="20">
                          </p>
                          <p>用户密码: 
                            <input type="password" name="textbox2" size="20" value="">
                          </p>
                          <p> 
                            <input type="submit" name="Submit" value=" 登 录 " class="button">
                            <input type="button" name="Submit2" value=" 重 输 " class="button">
                          </p>
                        </form>
                         </td>
                    </tr>
                  </table>
                  </td>
              </tr>
            </table>
          </td>
          
          <td width="130" background="/cms/image/bg_right.gif" valign="top"> 
          </td>
        </tr>
      </table>
    </td>
  </tr>
</table>

<%@include file="/incl/bottom.jsp" %>
</body>
<%
	Boolean B_CM_Login=new Boolean(false);
	session.setAttribute("CM.EBMS.CMC.LOGIN",B_CM_Login);
	//SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1.ResetSystemParameter("http://localhost:8080/");
%>

<!-- #EndTemplate --></html>
