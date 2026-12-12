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
				client.cm.ebms.cmc.share.*
				"
%>
<%
String report_permiss_function_id="bb00302";
%>
<%@ include file="permiss.jsp"%>
<%
if (!LoginCheck.isTruely(request,response))  return;
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
%>
<%
server.cm.ebms.cmc.share.DailyReport DailyReport_Tmp = new server.cm.ebms.cmc.share.DailyReport();
//java.util.Date Date_now=new java.util.Date();
String ST_now=new String("");
java.text.SimpleDateFormat formater = new java.text.SimpleDateFormat("yyyy-MM-dd");
ST_now = formater.format(new java.util.Date());
//ST_now=DailyReport_Tmp.DatetoString(Date_now,9);
%>

<script language="javascript" src="../../quickey.js"></script>
<script language="javascript" src="../../enter.js"></script>
<script language="javascript" src="../../CheckAll.js"></script>
<script language="javascript">
function a()
{
window.showModalDialog("0107-0060103.jsp")
}
function aaaa(a)
{
document.all('check'+a).click()
}
</script>
<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="../../ebms.css">
</head>
<body onload="foc()">
<table border="0" cellspacing="0" cellpadding="0" align="center" width="530">
  <tr align="center" valign="middle"> 
    <td> 
      <p><b class="pt11"><font color="#0000FF">营业点营收汇总报表</font></b></p>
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
        </table>
        <br>
        <input type="button" name="b_submit" value="查询(F2)" class="pt11" onclick=CheckAllValid("0120_bridge.jsp")>
        <input type="button" name="b_exit" value="退出(F12)" class="pt11" onclick=window.close()>
      </form>           
      </td>           
    </tr>           
  </table>  

</p>
<table width="500" border="0" align="center" cellpadding="0" cellspacing="0">
  <tr bgcolor="#EBEBEB"> 
    <td colspan="2" height="25" class="pt11"> 
      <p align="left"> <font color="#0000FF">说明：此报表按供应商汇总了任意时间段内各营业点的营业收入款。</font></p>
    </td>
</table>
         
</body></html>           



