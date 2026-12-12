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
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
%>
<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css" type="text/css">
</head>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript" src="../../../buttonshare.js"></script>
<script language="javascript" src="../../../CheckAll.js"></script>

<body bgcolor="#FFFFFF" onload="foc()">
<p align="center" class="pt11"><b>员工修改密码</b></p>
<form name="form1" method="post" action="">
  <table width="300" border="0" cellspacing="1" cellpadding="1" align="center">
    <tr>
      <td width="132" class="pt11">用户名:</td>
      <td width="161" class="pt11"><%=XiTong_Value.getDTDNameValue()%></td>
    </tr>
    <tr> 
      <td width="132" class="pt11"> 请输入原密码:</td>
      <td width="161"> 
        <div align="center"> 
          <input type="password" name="textfield" onfocus="next(this)" class="pt11">
        </div>
      </td>
    </tr>
    <tr> 
      <td width="132" class="pt11"> 请输入新密码:</td>
      <td width="161"> 
        <div align="center"> 
          <input type="password" name="textfield2" onfocus="next(this)" class="pt11">
        </div>
      </td>
    </tr>
    <tr> 
      <td width="132" class="pt11"> 再次确认新密码:</td>
      <td width="161"> 
        <div align="center"> 
          <input type="password" name="textfield3" onfocus="next(this)">
        </div>
      </td>
    </tr>
  </table>
  <div align="center">
     <input type="button" name="b_submit" value="提交(F2)" onfocus=clickbutton(this) Onclick=submitform("0110_bridge.jsp") class="pt11">
     <input type="button" name="b_back" value="返回(Alt+R)" onfocus=clickbutton(this) Onclick=href("index.jsp") class="pt11">
  </div>
</form>
<p>&nbsp;</p>
</body>
</html>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>