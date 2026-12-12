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
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script languge="javascript">
function href0()
{
parent.location.href="../../../second.jsp"
}
function href1()
{
window.location.href="0401.jsp"
}
function href2()
{
window.location.href="010402.jsp"
}
function href3()
{
window.location.href=""
}
</script>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="../../../ebms.css">
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">
  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
      
    <td> 
      <p><b class="pt11"><span style="mso-bidi-font-size: 10.0pt; font-family: 宋体; mso-ascii-font-family: Times New Roman; mso-hansi-font-family: Times New Roman; mso-bidi-font-family: Times New Roman; mso-font-kerning: 1.0pt; mso-ansi-language: EN-US; mso-fareast-language: ZH-CN; mso-bidi-language: AR-SA"><font color="#0000FF">采购订单查询</font></span></b></p>
      <form name="form2" method="post" action="">
      </form>
      <form name="form1" method="post" action="">
        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr> 
                  <td bgcolor="#FFFFFF" width="130" align="center" class="pt9">订单编号</td>
                  <td bgcolor="#FFFFFF" width="127" align="center" class="pt9">金额</td>
                  <td bgcolor="#FFFFFF" width="204" align="center" class="pt9">备注</td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" align="center" width="130" class="pt9"><a href="010402.jsp">订单编号1</a></td>
                  <td bgcolor="#FFFFFF" align="center" width="127" class="pt9">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" align="center" width="204">&nbsp; </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" align="center" width="130" class="pt9"><a href="010402.jsp">订单编号2</a></td>
                  <td bgcolor="#FFFFFF" align="center" width="127" class="pt9">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" align="center" width="204">&nbsp; </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="130"><a href="010402.jsp">订单编号3</a></td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="127">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="204">&nbsp; 
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="130">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="127">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="204">&nbsp; 
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="130">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="127">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="204">&nbsp; 
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="130">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="127">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="204">&nbsp; 
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="130">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="127"> 
                    　 </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="204">&nbsp; 
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="130">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="127"> 
                    　 </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="204">&nbsp; 
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="130" height="19">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="127" height="19"> 
                    　 </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="204" height="19">&nbsp; 
                  </td>
                </tr>
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="40" colspan="3"> 
                    <input type="button" onfocus=clickbutton(this) name="b_previous" value="上一步(F6)"  onClick="href1()" class="pt9">
                    <input type="button" onfocus=clickbutton(this) name="b_exit" value="退出(F12)"    onClick="href0()" class="pt9">
                  </td>
                </tr>
              </table>          
            </td>          
          </tr>          
        </table></form>          
      </td>          
    </tr>          
  </table>          
          
<div align="center"></div>          
<div align="center"></div>          
</body></html>          
