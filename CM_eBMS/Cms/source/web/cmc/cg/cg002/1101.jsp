<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="../../../commom.inc"%>
<!--
Function：
Designed：	深圳润迅信息技术有限公司eBMS项目组
Descript：
Parameter：
Author：			章桂华
Updated：		
Date：				2001-6-18
-->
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
<%
String ST_SysDate = new String("");
SLWFDate SLWFDate_tmp1 = new SLWFDate();
ST_SysDate = SLWFDate_tmp1.getStrSysDate();
%>

<html>
<head>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="../../../buttonshare.js"></script>
<script language="javascript" src="../../../CheckAll.js"></script>

<script languge="javascript">
function href_exit(){
	window.location.href="0200.jsp"
	}
</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">
<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt11blue" valign="top" align="center">
      <p>&nbsp;</p>
      <p align="center">历史价格查询</p>
      <form name="form1" method="post" action="">
        <div align="center">
          <table width="100%" border="0" cellspacing="0" cellpadding="0" height="20">
            <tr>
              <td align="center">
                <p>&nbsp;</p>
                <table width="450" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399" class="pt11" align="center">
                  <tr align="center" valign="middle" bgcolor="#FFFFFF"> 
                    <td height="40" class="pt9"> 
                      <div align="center">商品名称或编码</div>
                    </td>
                    <td height="40" class="pt9"> 
                      <div align="center">
                        <input type="text" name="textfield1" onFocus="next(this)">
                      </div>
                    </td>
                  </tr>
                </table>
                <table width="450" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399" class="pt11" align="center">
                  <tr align="center" valign="middle" bgcolor="#FFFFFF"> 
                    <td height="40" class="pt9"> 
                      <div align="center">&nbsp;&nbsp;&nbsp;起始时间&nbsp;&nbsp;&nbsp;</div>
                    </td>
                    <td height="40" class="pt9"> 
                      <div align="center">
                        <input type="text" name="textfield2" CM_EBMS_CMC_Check='datecannull'  CM_EBMS_CMC_Title='起始时间' onFocus="next(this)">
                      </div>
                    </td>
                  </tr>
                </table>
                <table width="450" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399" class="pt11" align="center">
                  <tr align="center" valign="middle" bgcolor="#FFFFFF"> 
                    <td height="40" class="pt9"> 
                      <div align="center">&nbsp;&nbsp;&nbsp;终止时间&nbsp;&nbsp;&nbsp;</div>
                    </td>
                    <td height="40" class="pt9"> 
                      <div align="center"> 
                        <input type="text" name="textfield3" CM_EBMS_CMC_Check='date'  CM_EBMS_CMC_Title='终止时间' VALUE="<%=ST_SysDate%>"  onFocus="next(this)">
                      </div>
                    </td>
                  </tr>
                </table>
                <p>
                  <input type="button" name="b_next" value="下一步(F4)" onClick="CheckAllValid('1102.jsp')" onfocus= clickbutton(this) >
                  <input type="reset" name="Reset" value="重置(Alt+F3)">
                  <input type="button" name="b_exit" value="退出(F12)" onClick="href_exit()" onfocus= clickbutton(this) >
                </p>
                <p>&nbsp;</p>
              </td>
            </tr>
          </table>
        </div>
      </form>
      <p>&nbsp;</p>
      </td>
  </tr>
</table>
</body>
</html>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
