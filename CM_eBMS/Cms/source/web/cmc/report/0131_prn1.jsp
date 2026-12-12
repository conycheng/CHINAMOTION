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
/*
if (!LoginCheck.isTruely(request,response))  return;
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
*/
%>
<html>
<head>
<title></title>
<link rel="stylesheet" href="../../ebms.css">
</head>
<div align="center">
		<input type="button" name="b_print" value="打印(Alt+F5)" class="pt11" onclick="parent.fr1.print()">
		<input type="button" name="b_exit" value="退出(F12)" class="pt11" onclick=href("0130.jsp")>
</div>
<FRAMESET> 
    <FRAME SRC="0131_prn.jsp" name="fr1"> 
 </FRAMESET> 

        <br>

</body>

</html>
<Script language="javascript">
  	alert("报表已完成!");
</script>
<%
/*
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
*/
%>