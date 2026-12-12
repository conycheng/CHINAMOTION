<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
<%
// if (!LoginCheck.isTruely(request,response))  return;
%><%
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
window.location.href="0502.jsp"
}
function href2()
{
window.location.href="0502.jsp"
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
    <td class="pt11"> <font color="#0000FF"><b>序列号商品列表</b></font> 
      <form name="form1" method="get" action="0502.jsp">       
        <table width="300" border="0" cellspacing="0" cellpadding="0" align="center" bgcolor="#000099">
          <tr>
            <td width="300"> 
              <table width="100%" align="center" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="center" width="220" height="20">序列号起</td>
                  <td class="pt11" align="center" width="80">数量</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td>&nbsp; </td>
                  <td>&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td>&nbsp; </td>
                  <td>&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td>&nbsp; </td>
                  <td>&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td height="27">&nbsp; </td>
                  <td height="27">&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td>&nbsp; </td>
                  <td>&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td>&nbsp; </td>
                  <td>&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td>&nbsp; </td>
                  <td>&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td>&nbsp; </td>
                  <td>&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td>&nbsp; </td>
                  <td>&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td>&nbsp; </td>
                  <td>&nbsp; </td>
                </tr>
              </table>
          </td>
        </tr>
      </table>      
        <p> 
           <input type="hidden" name="b_submit" value="增加(F2)"  onClick="submit()" class="pt11">
           <input type="button" name="b_previous" value="上一步(F6)"  onClick="href1()" class="pt11">
           <input type="hidden" name="b_next" value="下一步(F4)"  onClick="href2()" class="pt11">
           <input type="hidden" name="b_print" value="打印(Alt+F5)"  onClick="href3()" class="pt11">
           <input type="hidden" name="b_exit" value="退出(F12)"    onClick="href0()" class="pt11">
          <br>
        </p>
      </form>
    </td>   
  </tr>   
</table>   
<br>
<table border="0" width="400" align="center">
  <tr>  
    <td width="100%" class="pt9">
      <p class="pt9">&nbsp;
    </td>  
  </tr>  
</table>  
</body>  
</html>  
