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

<title>统一定价</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css">

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>

<script language="javascript" src="/cms/js/enter.js"></script>

<script language="javascript">
function href()
{
//window.location.href="0501.jsp"
form1.action="0501.jsp";
form1.submit();
}
</script>
<script language="javascript">
function href4()
{
//window.location.href="020201.jsp"
form1.action="020201.jsp";
form1.submit();
}
</script>
<script language="javascript">
function href6()
{
//window.location.href="020201.jsp"
form1.action="020201.jsp";
form1.submit();
}
</script>

<script languge="javascript">

function href1()

{

window.location.href="0101.htm"

}

</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td><font color="#0000CC">价格查询</font><br>

      <form method="post" action="" name="form1">

        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr> 
            <td class="pt11">历史价格</td>
          </tr>
        </table>

        <br>
        <table width="100%" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9">营业点</td>
            <td class="pt9">品类</td>
            <td class="pt9">销售计划</td>
            <td class="pt9">价格有效时间</td>
            <td class="pt9">商品单价</td>
            <td class="pt9">最高上限</td>
            <td class="pt9">最低下限</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9">&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
          </tr>
        </table>
        <br>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">

          <tr align="center"> 

            <td> 
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt9"  onClick="href()">
              <input type="button" onfocus=clickbutton(this) name="b_previous" value="上页(F4)" class="pt9"  onClick="href4()">
              <input type="button" onfocus=clickbutton(this) name="b_next" value="下页(F6)" class="pt9" onClick="href6()">
            </td>

          </tr>

        </table>

        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr> 
            <td align="center" height="40">&nbsp; </td>
          </tr>
        </table>
      </form>

    </td>

  </tr>

</table>

</body>

</html>

