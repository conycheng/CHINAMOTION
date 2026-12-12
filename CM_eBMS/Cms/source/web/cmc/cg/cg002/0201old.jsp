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

<title>定价管理</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css">

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>

<script language="javascript" src="/cms/js/enter.js"></script>

<script language="javascript">
function salesplan()
{
	window.location.href="020101.jsp"
}
</script>
<script language="javascript">
function salesrole()
{
	window.location.href="020102.jsp"
}
</script>
<script language="javascript">
function salespackage()
{
	window.location.href="020104.jsp"
}
</script>
<script language="javascript">
function href()
{
parent.location.href="../../../second.jsp"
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

    <td class="pt11blue">定价管理<br>

      <form method="post" action="" name="form1">

        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr> 
            <td class="pt9">&nbsp;</td>
          </tr>
        </table>

      <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#FFFFFF" bordercolor="#CCCCCC">
          <tr> 
            <td class="pt9"> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr> 
                  <td class="pt11" width="70" align="right">销售计划</td>
                  <td class="pt11" width="190"> 
                    <input type="text" name="textfield" size="20" class="pt11">
                  </td>
                  <td class="pt11" width="70">&nbsp;</td>
                  <td class="pt11" width="190">&nbsp; </td>
                </tr>
                <tr> 
                  <td class="pt11" align="right">店面地点</td>
                  <td class="pt11">
                    <input type="text" name="textfield2" size="20" class="pt11">
                  </td>
                  <td class="pt11">所有店面</td>
                  <td class="pt11">
                    <input type="checkbox" name="checkbox2" value="checkbox" class="pt11">
                  </td>
                </tr>
                <tr> 
                  <td class="pt11" align="right" height="26">品类编号</td>
                  <td class="pt11" height="26"> 
                    <input type="text" name="textfield3" size="20" class="pt11">
                  </td>
                  <td class="pt11" height="26">所有品类</td>
                  <td class="pt11" height="26"> 
                    <input type="checkbox" name="checkbox3" value="checkbox" class="pt11">
                  </td>
                </tr>
                <tr> 
                  <td class="pt11" align="right">人员角色</td>
                  <td class="pt11">
                    <input type="text" name="textfield4" size="20" class="pt11">
                  </td>
                  <td class="pt11">所有角色</td>
                  <td class="pt11">
                    <input type="checkbox" name="checkbox4" value="checkbox" class="pt11">
                  </td>
                </tr>
                <tr> 
                  <td class="pt11" align="right">更新价</td>
                  <td class="pt11">
                    <input type="text" name="textfield5" size="20" class="pt11">
                  </td>
                  <td class="pt11">&nbsp;</td>
                  <td class="pt11">&nbsp;</td>
                </tr>
                <tr> 
                  <td class="pt11" align="right">更新上限</td>
                  <td class="pt11">
                    <input type="text" name="textfield6" size="20" class="pt11">
                  </td>
                  <td class="pt11">&nbsp;</td>
                  <td class="pt11">&nbsp;</td>
                </tr>
                <tr> 
                  <td class="pt11" align="right">更新下限</td>
                  <td class="pt11">
                    <input type="text" name="textfield7" size="20" class="pt11">
                  </td>
                  <td class="pt11">&nbsp;</td>
                  <td class="pt11">&nbsp;</td>
                </tr>
                <tr> 
                  <td class="pt11" align="right">折扣金额</td>
                  <td class="pt11">
                    <input type="text" name="textfield8" size="20" class="pt11">
                  </td>
                  <td class="pt11">&nbsp;</td>
                  <td class="pt11">&nbsp;</td>
                </tr>
                <tr> 
                  <td class="pt11" align="right">折扣率</td>
                  <td class="pt11">
                    <input type="text" name="textfield9" size="20" class="pt11">
                  </td>
                  <td class="pt11">&nbsp;</td>
                  <td class="pt11">&nbsp;</td>
                </tr>
                <tr> 
                  <td class="pt11" align="right">&nbsp;</td>
                  <td class="pt11">&nbsp;</td>
                  <td class="pt11">&nbsp;</td>
                  <td class="pt11">&nbsp;</td>
                </tr>
              </table>
            </td>
          </tr>
        </table>

      <br>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">

          <tr align="center"> 

            <td> 
              <input type="button" onfocus=clickbutton(this) name="b_salesplan" value="品类(Alt+P)" class="pt9"  onClick="salesplan()">
              <input type="button" onfocus=clickbutton(this) name="b_salesrole" value="角色(Alt+S)" class="pt9" onClick="salesrole()">
              <input type="button" onfocus=clickbutton(this) name="b_salespackage" value="打包(Alt+K)" class="pt9"  onClick="salespackage()">
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt9"  onClick="reset()">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt9"  onClick="href()">
            </td>

          </tr>

        </table>

      </form>

    </td>

  </tr>

</table>

</body>

</html>

