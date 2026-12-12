<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
<%@
page import="
        java.io.*,
				javax.servlet.*,
				java.util.*,
				javax.servlet.http.*,
				java.sql.*,
				client.cm.ebms.cmc.share.*
				"
%>
<%
String 	report_permiss_function_id="bb00305";
%>
<%@ include file="permiss.jsp"%>
<%
if (!LoginCheck.isTruely(request,response))  return;
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
%>
<%
session.removeAttribute("cm.ebms.cmc.Hashtable_save");
server.cm.ebms.cmc.share.CtReportResult CtReportResult_Tmp = new server.cm.ebms.cmc.share.CtReportResult();
String ST_now=new String("");
java.text.SimpleDateFormat formater = new java.text.SimpleDateFormat("yyyy-MM-dd");
ST_now = formater.format(new java.util.Date());
%>

<script language="javascript" src="../../quickey.js"></script>
<script language="javascript" src="../../enter.js"></script>
<script language="javascript" src="../../CheckAll.js"></script>
<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="../../ebms.css">
</head>
<body onload="foc()">
<table border="0" cellspacing="0" cellpadding="0" align="center" width="530">
  <tr align="center" valign="middle"> 
    <td> 
      <p><b class="pt11"><font color="#0000FF">仓库收发报表</font></b></p>
         <form name="form1" method="post" action=""> 
        <table width="320" border="0" cellspacing="1" cellpadding="1" class="pt9" height="27" bgcolor="#003399">
          <tr bgcolor="#FFFFFF"> 
            <td height="20" align="right" bgcolor="#EBEBEB" width="74"> 时间：</td>
            <td height="20" colspan="2"> 
              <input type="text" name="textfield" class="pt9" size="10" value="<%=ST_now%>" onfocus=next(this) CM_EBMS_CMC_Check="date" CM_EBMS_CMC_Title="时间">
              至 
              <input type="text" name="textfield2" class="pt9" size="10" value="<%=ST_now%>" onfocus=next(this) CM_EBMS_CMC_Check="date" CM_EBMS_CMC_Title="时间">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF">
            <td height="20" align="right" bgcolor="#EBEBEB" width="74">营点业：</td>
            <td height="20" colspan="2">
              <select name="TranSite" size="1" onfocus=next(this)>
			            <option value="C001">C001 广州总仓 </option>
              </select>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" name="b_submit" value="查询(F2)" class="pt11" onclick=onclick=CheckAllValid("0160_bridge.jsp")>
        <input type="button" name="b_exit" value="退出(F12)" class="pt11" onclick=window.close()>
      </form>           
      </td>           
    </tr>           
  </table>            
</body>
</html>           
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>

