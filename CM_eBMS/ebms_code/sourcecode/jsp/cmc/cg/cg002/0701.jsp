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
 if (!LoginCheck.isTruely(request,response))  return;
%>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<%
	AprilDisplay AprilDisplay_0701 = new AprilDisplay();
	AprilDisplay_0701.Show_fNextPrevBackHref(response,out);
%>

<html>
<head>
<title>销 售 价 格 查 询</title>
<link rel="stylesheet" href="../../../ebms.css">
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">
  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
      
    <td class="pt11"> 
      <p class="pt11"><b class="pt11"><span style="mso-bidi-font-size: 10.0pt; font-family: 宋体; mso-ascii-font-family: Times New Roman; mso-hansi-font-family: Times New Roman; mso-bidi-font-family: Times New Roman; mso-font-kerning: 1.0pt; mso-ansi-language: EN-US; mso-fareast-language: ZH-CN; mso-bidi-language: AR-SA"><font color="#0000FF">销 售 价 格 查 询</font></span></b></p>    
        <form name="form1" method="post" action="">
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" bgcolor="#330099">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td colspan="2" class="pt11">查询字段</td>
                  <td class="pt11" width="86">逻辑条件</td>
                  <td colspan="2" class="pt11" width="293">查询条件</td>
                </tr>
                <tr bgcolor="#FFFFFF">
                  <td colspan="2" class="pt11" align="center">
                    <select name="QUERY_NAME1" class="pt9" onfocus="next(this)">
                      <option value=1 selected >品类编号</option>
                      <option value=2 >品类编码</option>
                      <option value=3 >销售计划编号</option>
                    </select>
                  </td>
                  <td class="pt11" width="86" align="center">
                    <select name="QUERY_CONDITION1" class="pt9" onfocus="next(this)">
                      <option value="&lt;"></option>
                      <option value="&lt;=">&lt;=</option>
                      <option value="=" selected >=</option>
                      <option value="&gt;">&gt;</option>
                      <option value="&gt;=">&gt;=</option>
                      <option value="!=">!=</option>
                    </select>
                  </td>
                  <td colspan="2" class="pt11" align="center" width="293">
                    <input type="text" name="QUERY_VALUE1" size="36" onfocus="next(this)">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td colspan="2" class="pt11" align="center"> 
                    <select name="QUERY_NAME2" class="pt9" onfocus="next(this)">
                      <option value=1 selected >品类编号</option>
                      <option value=2 >品类编码</option>
                      <option value=3 >销售计划编号</option>
                    </select>
                  </td>
                  <td class="pt11" width="86" align="center"> 
                    <select name="QUERY_CONDITION2" class="pt9" onfocus="next(this)">
                      <option value="&lt;"></option>
                      <option value="&lt;=">&lt;=</option>
                      <option value="=" selected >=</option>
                      <option value="&gt;">&gt;</option>
                      <option value="&gt;=">&gt;=</option>
                      <option value="!=">!=</option>
                    </select>
                  </td>
                  <td colspan="2" class="pt11" align="center" width="293"> 
                    <input type="text" name="QUERY_VALUE2" size="36" onfocus="next(this)">
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <p>
          <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" onClick=fNextStep("020701.jsp") class="pt11">
          <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" onClick=back("0200.jsp") class="pt11">
          <br>
        </p>
        </form> 
         </table> 
</body></html> 
<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>
