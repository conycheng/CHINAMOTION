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
<style type="text/css">
<!--
.pt9 {  font-family: "宋体"; font-size: 9pt; text-decoration: none}
.pt11 {  font-family: "宋体"; font-size: 11pt; text-decoration: none}
a:link {  text-decoration: underline}
a:hover {  text-decoration: underline; color: #FF0000}
input{font-size:9pt;background-color:#ffffff}
table {  }
a:active {  color: #00CC00; text-decoration: none}
a:visited {  color: #000000; text-decoration: none}
.pt9Copy { font-family: "宋体"; font-size: 9pt; text-decoration: none ; line-height: 15pt}

-->
</style>
<script language="javascript">
function aaa()
{
window.location.href="buy.jsp"
}
</script>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
</head>

<body bgcolor="#FFFFFF">
<div align="center"> 
  <table width="530" border="0" cellpadding="0" cellspacing="0" align="center">
    <tr align="center" valign="middle"> 
      <td class="pt11"><b class="pt11"><font color="#0000FF">采 购 定 单</font></b><br>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" align="center">
          <tr> 
            <td height="20" width="100">&nbsp;</td>
            <td height="20" width="160">&nbsp;</td>
            <td height="20" width="100">&nbsp;</td>
            <td height="20" width="160">订单编号：</td>
          </tr>
          <tr> 
            <td height="20" width="100">供应商编号： </td>
            <td height="20" width="160">&nbsp; </td>
            <td height="20" width="100">需求方编号：</td>
            <td height="20" width="160">&nbsp; </td>
          </tr>
          <tr> 
            <td height="20">合同编号：</td>
            <td height="20">&nbsp; </td>
            <td>签定时间：</td>
            <td>&nbsp; </td>
          </tr>
          <tr> 
            <td>到货时间：</td>
            <td>&nbsp; </td>
            <td>到货地点：</td>
            <td>&nbsp; </td>
          </tr>
          <tr> 
            <td height="20">联系人：</td>
            <td height="20">&nbsp; </td>
            <td>运输方式：</td>
            <td>&nbsp; </td>
          </tr>
          <tr> 
            <td height="20">结算方式：</td>
            <td height="20">&nbsp; </td>
            <td>维修方式：</td>
            <td>&nbsp; </td>
          </tr>
          <tr> 
            <td height="20">备注： </td>
            <td height="20">&nbsp; </td>
            <td>&nbsp;</td>
            <td>&nbsp;</td>
          </tr>
        </table>
        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" width="130" align="center" height="20">商品描述</td>
                  <td bgcolor="#FFFFFF" width="130" align="center" class="pt9">数量</td>
                  <td bgcolor="#FFFFFF" width="130" align="center" class="pt9">单价</td>
                  <td bgcolor="#FFFFFF" width="130" align="center" class="pt9">金额</td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp; </td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp; </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp; </td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp; </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                </tr>
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                </tr>
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt9" height="20">合计</td>
                  <td bgcolor="#FFFFFF" class="pt9" height="20">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9">&nbsp;</td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <b><font color="#0000FF"><a href="buy.jsp"> 
        <input type="button" onfocus=clickbutton(this) name="Button" value="返  回" class="pt11" onclick="aaa()">
        </a></font></b> </td>
    </tr>
  </table>
</div>
</body>
</html>
