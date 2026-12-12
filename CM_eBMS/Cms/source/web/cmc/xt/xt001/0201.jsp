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
<%	session.removeAttribute("cm.ebms.cmc.Hashtable_save");
		session.removeAttribute("cm.ebms.cmc.Hashtable_old"	);
    session.removeAttribute("cm.ebms.cmc.BeginRow"				);
		session.removeAttribute("cm.ebms.cmc.UpdateOldValue"	);
%>
<%
if (!LoginCheck.isTruely(request,response))  return;
%>
	
<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css" type="text/css">
</head>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript"src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<form name="form1" method="post" action="01020102.jsp">
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td> <font color="#000000"><b class="pt11"><font color="#0000FF">门 店 资 料 
        查 询 条 件</font></b></font> <br>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" bgcolor="#330099">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td colspan="2" class="pt9">查询字段</td>
                  <td class="pt9" width="113">逻辑条件</td>
                  <td colspan="2" class="pt9" width="281">查询条件</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td colspan="2" class="pt9" align="center"> 
                    <select name="select3" class="pt9" onfocus="next(this)">
                      <option value="1">门店编号</option>
                      <option value="2">门店名称</option>
                      <option value="3">店长工号</option>
                    </select>
                  </td>
                  <td class="pt9" width="113" align="center">
                    <select name="select2" class="pt9" onfocus="next(this)">
                      <option value="=">=</option>
                      <option value="&gt;">&gt;</option>
                      <option value="&gt;=">&gt;=</option>
                      <option value="&lt;=">&lt;=</option>
                      <option value="!=">!=</option>
                    </select>
                  </td>
                  <td colspan="2" class="pt9" align="center" width="281"> 
                    <input type="text" name="textfield" size="36" onfocus="next(this)">
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" name="b_add" value="新增(F7)" onfocus=clickbutton(this) Onclick=press_add("010201.jsp")>
        <input type="hidden" name="Hidden_Button" value="" >
        <input type="button" name="b_submit" value="提交(F2)" onfocus=clickbutton(this) Onclick=submitform("0201_bridge.jsp")>
        <input type="button" name="b_back" value="返回(Alt+R)" onfocus=clickbutton(this) Onclick=href("index.jsp")>
      </td>
    </tr>
  </table>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>
<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
	
	SplitDisplay SplitDisplay_tmp1 = new SplitDisplay (request, response);
	SplitDisplay_tmp1.ClearSession();
%>