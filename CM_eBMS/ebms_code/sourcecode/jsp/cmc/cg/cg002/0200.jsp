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
	AprilDisplay AprilDisplay_0200 = new AprilDisplay();
	AprilDisplay_0200.Showcg002_0200(response, out);
%>


<script language=javascript> 
	function menu9() {
		form1.action="0801.jsp"; form1.submit(); 
		}
</script> 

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
      <p><font color="#0033FF"><b> 销 售 计 划<br>
        <br>
        <input type="button" onfocus=clickbutton(this) name="b_menu1" value="非打包计划输入" onclick=menu1()  class="pt11">
        <br>
        <br>
        <input type="button" onfocus=clickbutton(this) name="b_menu2" value=" 打包计划输入 " onclick=menu2()  class="pt11">
        <br>
        <br>
        <input type="button" onfocus=clickbutton(this) name="b_menu3" value="非打包计划维护" onClick=menu3()  class="pt11">
        </b></font></p>
      <p><font color="#0033FF"><b>
        <input type="button" onfocus=clickbutton(this) name="b_menu4" value=" 打包计划维护 " onClick=menu7()  class="pt11">
        <br>
        <br>
        <input type="button" onfocus=clickbutton(this) name="b_menu5" value=" 销售价格维护 " onClick=menu4()  class="pt11">
        </b></font></p>

      <p><font color="#0033FF"><b>
        <!--input type="button" onfocus=clickbutton(this) name="b_menu9" value=" 销售价格查询 " onclick=menu9()  class="pt11"-->
        <input type="button" onfocus=clickbutton(this) name="b_menu9" value=" 销售价格查询 " onclick=submitform("1001.jsp")  class="pt11">
       	</b></font></p>

      <p><font color="#0033FF"><b>
        <!--input type="button" onfocus=clickbutton(this) name="b_menu8" value=" 历史价格查询 " onclick=menu8()  class="pt11"-->
        <input type="button" onfocus=clickbutton(this) name="b_menu8" value=" 历史价格查询 " onclick=submitform("1101.jsp") class="pt11">
       	</b></font></p>
      
      <p><font color="#0033FF"><b> 
        <input type="button" onfocus=clickbutton(this) name="b_menu7" value=" 回 主 菜 单  " onClick=menu5()  class="pt11">
        </b></font></p>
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
session.setAttribute("Submit_Page","0200.jsp");
%>