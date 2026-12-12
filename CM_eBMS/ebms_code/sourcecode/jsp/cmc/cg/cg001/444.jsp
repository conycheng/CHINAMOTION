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
<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	String St_ReviewPage=new String("");
	St_ReviewPage = XiTong_Value.getPageName();
%>
<%
if (St_ReviewPage.equals("0100.jsp")) {
   AprilDisplay AprilDisplayCao = new AprilDisplay(request,response);
	 AprilDisplayCao.ClearSession();
   SplitDisplay SplitDisplayCao = new SplitDisplay(request,response,out);
   SplitDisplayCao.ClearSession();	
}	
%>
<html>
<head>
<title>定单查询修改</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css"></head>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>

<%
	AprilDisplay AprilDisplay_444= new AprilDisplay();
	AprilDisplay_444.Show_fNextPrevBackHref(response, out);
%>

<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<form name="form1" method="post" action="">
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td> <font color="#000000"><b class="pt11"><font color="#0000FF">采 购 查 询 
        条 件</font></b></font> <br>
        <br>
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
                    <select name="QUERY_NAME" class="pt9" onfocus="next(this)">
                      <option value=1 selected >采购单号</option>
                      <option value=2>供货商号</option>
                      <option value=4>制单人</option>
                    </select>
                  </td>
                  <td class="pt11" width="86" align="center"> 
                    <select name="QUERY_CONDITION" class="pt9" onfocus="next(this)">
                      <option value="&lt;=">&lt;=</option>
                      <option value="=" selected >=</option>
                      <option value="&gt;">&gt;</option>
                      <option value="&gt;=">&gt;=</option>
                      <option value="!=">!=</option>
                    </select>
                  </td>
                  <td colspan="2" class="pt11" align="center" width="293"> 
                    <input type="text" name="QUERY_VALUE" size="36" onfocus="next(this)">
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" Onclick=fNextStep("44474.jsp") class="pt11">
        <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" Onclick=back("0100.jsp") class="pt11">
      </td>
    </tr>
  </table>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
