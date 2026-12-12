<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		周浩靓
Updated：		
Date：			2001-03-28
-->
<%@ page contentType="text/html;charset=gb2312" %>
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
String strPrev = request.getParameter("prev");
String strNext = request.getParameter("next");
%>

<script language="javascript" src="/cms/js/quickey.js"></script> <script language="javascript" src="/cms/js/enter.js"></script><script language="javascript" src="/cms/js/CheckAll.js"></script>
 
<script languge="javascript">
function href0()
{
parent.location.href="indexout.jsp"
}
function href1()
{
window.location.href="0402.jsp"
}
function href2()
{
window.location.href="0402.jsp"
}
function href3()
{
window.location.href=""
}
</script>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" class="bgpicture"  marginwidth="0" marginheight="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center"> 
    <td class="pt11"> <font color="#0000FF"><b>序列号商品录入</b></font> 
      <form name="form1" method="get" action="0402.jsp">       
        <table width="450" border="0" cellspacing="0" cellpadding="0" align="center" bgcolor="#000099">
          <tr>
            <td> 
              <table width="100%" align="center" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="center" width="220" height="20">序列号起</td>
                  <td class="pt11" align="center" width="80">数量</td>
                  <td class="pt11" align="center" width="80">商品名称</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td> 
                    <input type="text" name="t011" size="29" onFocus=next(this)>
                  </td>
                  <td> 
                    <input type="text" name="T012" size="10" onFocus=next(this)>
                  </td>
                  <td>&nbsp;</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td> 
                    <input type="text" name="T021" size="29" onFocus=next(this)>
                  </td>
                  <td> 
                    <input type="text" name="T022" size="10" onFocus=next(this)>
                  </td>
                  <td>&nbsp;</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td> 
                    <input type="text" name="T031" size="29" onFocus=next(this)>
                  </td>
                  <td> 
                    <input type="text" name="T032" size="10" onFocus=next(this)>
                  </td>
                  <td>&nbsp;</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td height="27"> 
                    <input type="text" name="T041" size="29" onFocus=next(this)>
                  </td>
                  <td height="27"> 
                    <input type="text" name="T042" size="10" onFocus=next(8)>
                  </td>
                  <td height="27">&nbsp;</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td> 
                    <input type="text" name="T051" size="29" onFocus=next(9)>
                  </td>
                  <td> 
                    <input type="text" name="T052" size="10" onFocus=next(10)>
                  </td>
                  <td>&nbsp;</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td> 
                    <input type="text" name="T061" size="29" onFocus=next(11)>
                  </td>
                  <td> 
                    <input type="text" name="T062" size="10" onFocus=next(12)>
                  </td>
                  <td>&nbsp;</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td> 
                    <input type="text" name="T071" size="29" onFocus=next(13)>
                  </td>
                  <td> 
                    <input type="text" name="T072" size="10" onFocus=next(14)>
                  </td>
                  <td>&nbsp;</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td> 
                    <input type="text" name="T081" size="29" onFocus=next(15)>
                  </td>
                  <td> 
                    <input type="text" name="T082" size="10" onFocus=next(16)>
                  </td>
                  <td>&nbsp;</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td> 
                    <input type="text" name="T091" size="29" onFocus=next(17)>
                  </td>
                  <td> 
                    <input type="text" name="T092" size="10" onFocus=next(18)>
                  </td>
                  <td>&nbsp;</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td> 
                    <input type="text" name="T101" size="29" onFocus=next(19)>
                  </td>
                  <td> 
                    <input type="text" name="T102" size="10" onFocus=next(20)>
                  </td>
                  <td>&nbsp;</td>
                </tr>
              </table>
          </td>
        </tr>
      </table>      
        <p> 
           <input type="button"  onfocus=clickbutton(this)   name="b_submit" value="增加(F2)"  onclick="submit()" class="pt11">
           <input type="button"  onfocus=clickbutton(this)   name="b_previous" value="上一步(F6)"  onclick="href1()" class="pt11">
           <input type="button"  onfocus=clickbutton(this)   name="b_next" value="下一步(F4)"  onclick="href2()" class="pt11">
           <input type="hidden" name="b_print" value="打印(Alt+P)"  onclick="href3()" class="pt11">
           <input type="hidden" name="b_exit" value="退出(F12)"    onclick="href0()" class="pt11">
          <br>
        </p>
      </form>
    </td>   
  </tr>   
</table>   
<br>
</body>  
</html>  
