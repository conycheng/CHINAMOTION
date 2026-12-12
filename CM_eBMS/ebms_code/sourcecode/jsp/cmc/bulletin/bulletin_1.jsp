<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!--
Function：
Designed：	深圳润迅信息技术有限公司eBMS项目组
Descript：
Parameter：
Author：		章桂华
Updated：
Date：			2002-07-2
-->
<%@ page contentType="text/html;charset=gb2312" import ="client.cm.ebms.cmc.share.*"%>

<%@
page import="
        java.io.*,
				java.util.*,
				javax.servlet.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*,
				client.cm.ebms.cmc.share.ClientTranslate,
				client.cm.ebms.cmc.share.XmlStrRepl,
				client.cm.ebms.cmc.share.charType
				"
%>


<%
	//no cache cotroll  inc page
    response.setHeader("Pragma", "No-cache");
    response.setHeader("Cache-Control", "no-cache");
    response.setDateHeader("Expires",0); 
%>

<html>
<head>
<script language="javascript" src="../../quickey.js"></script>
<script language="javascript" src="../../enter.js"></script>
<script language=javascript> 
function menu1() { 
form1.action="bulletin_11.jsp"; 
form1.submit(); 
}  
function menu2() { 
form1.action="bulletin_21.jsp?oparete=2"; 
form1.submit(); 
}
function menu3() { 
form1.action="bulletin_21.jsp?oparete=3"; 
form1.submit(); 
}
function menu4(){ 
form1.action="bulletin_21.jsp?oparete=4"; 
form1.submit(); 
}
</script> 
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../ebms.css">
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0">
<form name="form1" method="post" action="">
  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
      <td> 
        <p><font color="#0033FF"><b> 布 告 栏 信 息 管 理 <br>
          <br>
          <input type="button" onFocus=clickbutton(this) name="Button3" value="阅读布告栏信息" onClick="menu4()" class="pt11">
          </b></font></p>
        <p><font color="#0033FF"><b>
          <input type="button" onFocus=clickbutton(this) name="Button1" value="发布布告栏信息" onClick="menu1()" class="pt11">
          <br>
          <br>
          <input type="button" onFocus=clickbutton(this) name="Button2" value="修改布告栏信息" onClick="menu2()" class="pt11">
          </b> </font></p>
        <p><font color="#0033FF"><b>
          <input type="button" onFocus=clickbutton(this) name="Button5" value="退出布告栏信息" onClick="window.close();" class="pt11">
          </b></font></p>
        <p align="center"><font color="#0033FF"><b> </b><br>
          </font><font color="#0033FF"><b>
          <input type="hidden" onFocus=clickbutton(this) name="Button4" value="删除布告栏信息" onClick="menu4()" class="pt11">
          </b> </font></p>
        <input type="hidden" name="Hidden_Check" value="TMD">
  		<input type="hidden" name="Hidden_Button" value="TMD">                
    </td>
      </tr>
  </table>
</form>
<div align="center"></div>
<div align="center"></div>
</body></html>



<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
	session.setAttribute("cm.ebms.cmc.Bulletin.Oprate",new Integer(-1));//2--修改；4--查询;-1无
	session.setAttribute("cm.ebms.cmc.Bulletin.Hashtable_save",new String(""));
%>
