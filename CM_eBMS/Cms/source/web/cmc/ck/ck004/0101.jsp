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



<%
String ST_SysDate = new String("");
SLWFDate SLWFDate_tmp1 = new SLWFDate();
ST_SysDate = SLWFDate_tmp1.getStrSysDate();
if (ST_SysDate==null) { 
    ST_SysDate = new String("");  
}

	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
%>

<script language="javascript" src="/cms/js/quickey.js"></script> <script language="javascript" src="/cms/js/enter.js"></script><script language="javascript" src="/cms/js/CheckAll.js"></script>
 

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">
  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
      <td> 
        
      <p class="pt11"><b class="pt11"><font color="#0000FF">损 益 单</font></b></p>
        
         <form name="form1" method="post" action="">
            
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" height="27">
          <tr>
            <td height="1" width="100"> 
              <p align="right">损益单编号：</p>
            </td>
            <td height="1" width="160">
              <input type="text" name="sn" size="20" class="pt9" onfocus="next(this)"  CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="损益单编号">
            </td>
            <td height="20" width="100"> 
              <p align="right">制单人：</p>
            </td>
            <td height="1" width="160">
              <input type="text" name="pers_userid" size="20" class="pt9" onfocus="next(this)"  VALUE=<%=XiTong_Value.getDTDNameValue()%>  CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="制单人">
            </td>
          </tr>
          <tr>
            <td height="1" width="100">
              <p align="right">记帐时间：
            </td>
            <td height="1" width="160">
              <input type="text" name="jzsj" size="20" class="pt9" onfocus="next(this)"   VALUE=<%=ST_SysDate%> CM_EBMS_CMC_Check="date" CM_EBMS_CMC_Title="记帐时间">
            </td>
            <td height="20" width="100"> 
              <p align="right">录入时间：
            </td>
            <td height="1" width="160">
              <input type="text" name="lrsj" size="20" class="pt9" onfocus="next(this)"   VALUE=<%=ST_SysDate%> CM_EBMS_CMC_Check="date" CM_EBMS_CMC_Title="录入时间">
            </td>
          </tr>
          <tr>
            <td height="1" width="100">
              <p align="right">交易地点：
            </td>
            <td height="1" width="160">
              <input type="text" name="jydd" size="20" class="pt9" onfocus="next(this)"  VALUE=<%=XiTong_Value.getDTDStoreIdValue()%> CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="交易地点">
            </td>
            <td height="20" width="100"> 
              <p align="right">
            </td>
            <td height="1" width="160">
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
 SystemOprate_Tmp1=new SystemOprate(request,session);
 SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
 SystemOprate_Tmp1.ResetSystemParameter();
 SplitDisplay SplitDisplay_tmp1 = new SplitDisplay (request, response);
 SplitDisplay_tmp1.ClearSession();
%>
