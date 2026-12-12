<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html;charset=gb2312" %>
<%@include file="/incl/common.inc" %>

<html>

<!--head -->

<%@include file="/incl/head.jsp" %>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
%>

<body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" class=bgpic > <!--onLoad="MM_preloadimages('/cms/image/button_02_ckgl.gif','/cms/image/button_01_cggl_a.gif','/cms/image/button_02_ckgl_a.gif','/cms/image/button_03_xsgl_a.gif','/cms/image/button_04_xtwh_a.gif','/cms/image/button_05_pfgl_a.gif','/cms/image/button_help_a.gif')">-->
<%@include file="/incl/menu.jsp" %>
<table width="772" border="0" cellspacing="0" cellpadding="0">
	
  <%@include file="/incl/top.jsp" %>
  <tr valign="top"> 
    <td height="46"> 
      <table width="772" border="0" cellspacing="0" cellpadding="0" height="49" background="/cms/image/top_02.gif">
        <tr> 
          <td valign="top" height="31"> 
          	
      		<%@include file="/incl/popmenu.jsp" %>

      		<%@include file="navigator.jsp" %>
            
          </td>
        </tr>
      </table>
    </td>
  </tr>
  <tr> 
    <td valign="top"> 
      <table width="772" border="0" cellspacing="0" cellpadding="0">
        <tr> 
          	
      
            <%@include file="left.jsp" %>
          <td width="542" valign="top">
            <table width="542" border="0" cellspacing="0" cellpadding="0">
              <tr> 
                <td height="383" valign="top"> 
                  <table width="542" border="0" cellspacing="5" cellpadding="5">
                    <tr> 
                      <td align="center" valign="top"><!-- #BeginEditable "data_input" --> 
      
                        
                      <%
								String ST_ClientURL = new HttpUtils().getRequestURL(request).toString().toLowerCase();
								String ST_Index1="indexout";
								int pos1;
								ST_Index1=ST_Index1.toLowerCase();
								pos1=ST_ClientURL.indexOf(ST_Index1);
								String src=ST_ClientURL.substring(pos1+ST_Index1.length());
								if(src.equals(".jsp"))
								src="index.jsp";
								%>
                  <iframe name="center" src="<%=src%>" marginwidth=0 marginheight=0 frameborder=0 vspace=0 hspace=0 valign=center width=100% height="350">
                  
                  </iframe>                        
                        <!-- #EndEditable --> </td>
                    </tr>
                  </table>
                  </td>
              </tr>
            </table>
          </td>
          
          <%@include file="/incl/right.jsp" %>
        </tr>
      </table>
    </td>
  </tr>
</table>

<%@include file="/incl/bottom.jsp" %>
</body>
<!-- #EndTemplate --></html>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
