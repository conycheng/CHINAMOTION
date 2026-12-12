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
<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css">
</head>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript">
function back()
{
//window.location.href="999.jsp"
form1.action="999.jsp";
form1.submit();
}
function add()
{
//window.location.href="0101.jsp"
form1.action="0101.jsp";
form1.submit();
}
</script>
<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<form name="form1" method="post" action="010124.jsp">
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td> <font color="#000000"><b class="pt11"><font color="#0000FF">采 购 查 询 
        条 件</font></b></font> <br>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" bgcolor="#330099">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td colspan="2" class="pt9">查询字段</td>
                  <td class="pt9" width="86">逻辑条件</td>
                  <td colspan="2" class="pt9" width="293">查询条件</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td colspan="2" class="pt9" align="center"> 
                    <select name="select3" class="pt9" onfocus="next(this)">
                      <option value=1 selected >采购单号</option>
                      <option value=2>供货商号</option>
                    </select>
                  </td>
                  <td class="pt9" width="86" align="center"> 
                    <select name="select2" class="pt9" onfocus="next(this)">
                      <option value="&lt;"></option>
                      <option value="&lt;=">&lt;=</option>
                      <option value="=">=</option>
                      <option value="&gt;">&gt;</option>
                      <option value="&gt;=">&gt;=</option>
                      <option value="!=">!=</option>
                    </select>
                  </td>
                  <td colspan="2" class="pt9" align="center" width="293"> 
                    <input type="text" name="textfield" size="36" onfocus="next(this)">
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" onfocus=clickbutton(this) name="b_add" value="新增(F7)" onClick="add()">
        <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" Onclick="submit()">
        <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" Onclick="back()">
      </td>
    </tr>
  </table>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>
