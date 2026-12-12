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
<html>

<head>

<title>Untitled Document</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
</head>
<%@ page contentType="text/html; charset=gb2312" %>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script languge="javascript">
function href()
{
//window.location.href="0200.jsp"
form1.action="0200.jsp";
form1.submit();
}
function chooseshop()
{
//window.location.href="020611.jsp"
document.form1.choosedm.value=window.showModalDialog("020611.jsp")
}
</script>
<link rel="stylesheet" href="../../../ebms.css">
<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 
    <td class="pt11blue"> 售 价 维 护<br>
      <form method="post" action="020622.jsp" name="form1">
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
        <tr>
            <td align="center" class="pt11">请输入查询条件</td>
        </tr>
      </table>

      <br>
        <table width="520" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
          <tr bgcolor="#FFFFFF"> 
            <td class="pt11" height="30" width="16%" align="right">商品编号：</td>
            <td class="pt11" height="30" width="84%"> 
              <input type="text" name="textfield" size="4" onfocus="next(this)" class="pt9">
              <input type="text" name="textfield2" size="4"  onfocus="next(this)" class="pt9">
              <input type="text" name="textfield3" size="4" onfocus="next(this)" class="pt9">
              <input type="text" name="textfield4" size="4" onfocus="next(this)" class="pt9">
              <input type="text" name="textfield5" size="4" onfocus="next(this)" class="pt9">
              <input type="text" name="textfield6" size="4" onfocus="next(this)" class="pt9">
              <input type="text" name="textfield7" size="4" onfocus="next(this)" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt11" height="30" width="16%" align="right">售价: </td>
            <td class="pt11" height="30" width="84%"> 
              <input type="text" name="textfield8" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt11" height="30" width="16%" align="right">店面：</td>
            <td class="pt11" height="30" width="84%"> 
              <input type="text" name="choosedm" class="pt9">
              <input type="button" onfocus=clickbutton(this) name="b_detail" value="店面选择(Alt+D)" class="pt11" onClick=chooseshop() >
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt11" height="30" width="16%" align="right">所有店面：</td>
            <td class="pt11" height="30" width="84%"> 
              <input type="checkbox" name="checkbox" value="checkbox" onfocus="next(this)" class="pt9">
            </td>
          </tr>
        </table>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr align="center"> 
            <td> 
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" onclick="submit()">
              <input type="button" onfocus=clickbutton(this) name="b_exit" value="退出(F12)" onclick="href()">
            </td>
          </tr>
        </table>
      </form>
    </td>
  </tr>
</table>
</body>
</html>

