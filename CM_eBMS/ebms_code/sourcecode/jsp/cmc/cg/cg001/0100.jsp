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
   AprilDisplay AprilDisplayCao = new AprilDisplay(request,response);
	AprilDisplayCao.ClearSession();
   	
    SplitDisplay SplitDisplayCao = new SplitDisplay(request,response,out);
	SplitDisplayCao.ClearSession();
%>
<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	String St_ReviewPage=new String("");
	St_ReviewPage = XiTong_Value.getPageName();
%>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>

<%
	AprilDisplay AprilDisplay_0100 = new AprilDisplay();
	AprilDisplay_0100.Showcg001_0100(response, out);
%>

<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css">
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0">
<form name="form1" method="post" action="">
  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
    <td>
      <p><font color="#0033FF"><b> 采 购 定 单<br>
        <br>
        <input type="button" onfocus=clickbutton(this) name="Button" value=" 定  单  输  入 " onclick="menu1()" class="pt11">
        <br>
        <br>
        <input type="button" onfocus=clickbutton(this) name="Submit2" value=" 定  单  作  废 " onclick="menu2()" class="pt11">
        <br>
        <br>
        <input type="button" onfocus=clickbutton(this) name="Submit3" value=" 定  单  打  印 " onClick="menu3()" class="pt11">
        <br>
        <br>
        <input type="button" onfocus=clickbutton(this) name="Submit4" value=" 定单查询及修改 " onClick="menu4()" class="pt11">
        </b>
        <br>
				<br>
				<input type="button" onfocus=clickbutton(this) name="Submit5" value="  主   菜   单  " onClick="menu5()" class="pt11">
        <br>    
				</font></p>
  		<input type="hidden" name="Hidden_Check" value="TMD">
  		<input type="hidden" name="Hidden_Button" value="TMD">                
    </td>
      </tr>
  </table>

<div align="center"></div>
<div align="center"></div>
</body></html>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>

<%
session.setAttribute("Submit_Page","0100.jsp");
%>