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
<style type="text/css">
<!--
.pt9 {  font-family: "宋体"; font-size: 9pt; text-decoration: none}
.pt11 {  font-family: "宋体"; font-size: 11pt; text-decoration: none; border-style: none}
a:link {  text-decoration: underline}
a:hover {  text-decoration: underline; color: #FF0000}
input{font-size:9pt;background-color:#ffffff}
table {  }
a:active {  color: #00CC00; text-decoration: none}
a:visited {  color: #000000; text-decoration: none}
.pt9Copy { font-family: "宋体"; font-size: 9pt; text-decoration: none ; line-height: 15pt}
-->
</style>
</head>

<body bgcolor="#FFFFFF">
<div align="center">
 <form method="post" action="">
  <table width="530" border="0" cellpadding="0" cellspacing="0">
    <tr>
      <td>
        <table width="520" border="0" cellpadding="0" cellspacing="0" align="center">
          <tr> 
              <td width="100" height="35" class="pt11"><b><font color="#0000FF">手机：</font></b></td>
              <td width="420" class="pt11"><b><font color="#0000FF">诺机亚 
                <select name="select">
                  <option>请选择</option>
                  <option>8210</option>
                  <option>8250</option>
                </select>
                摩托罗拉 
                <select name="select2">
                  <option>请选择</option>
                  <option>8210</option>
                  <option>8250</option>
                </select>
                爱立信
                <select name="select3">
                  <option>请选择</option>
                  <option>8210</option>
                  <option>8250</option>
                </select>
                </font></b></td>
          </tr>
          <tr> 
              <td height="35" class="pt11"><b><font color="#0000FF">呼机：</font></b></td>
              <td class="pt11"><b><font color="#0000FF">诺机亚 
                <select name="select4">
                  <option>请选择</option>
                  <option>8210</option>
                  <option>8250</option>
                </select>
                摩托罗拉 
                <select name="select5">
                  <option>请选择</option>
                  <option>8210</option>
                  <option>8250</option>
                </select>
                爱立信
                <select name="select6">
                  <option>请选择</option>
                  <option>8210</option>
                  <option>8250</option>
                </select>
                </font></b></td>
          </tr>
          <tr> 
              <td height="35" class="pt11"><b><font color="#0000FF">卡类：</font></b></td>
              <td class="pt11"><b><font color="#0000FF">IP卡 
                <select name="select7">
                  <option>请选择</option>
                  <option>中国电信</option>
                  <option>中国连通</option>
                </select>
                上网卡
                <select name="select8">
                  <option>请选择</option>
                  <option>50元</option>
                  <option>20元</option>
                  <option>100元</option>
                </select>
                </font></b></td>
          </tr>
        </table>
      </td>
    </tr>
  </table> 
    <br>
    <input type="submit" name="Submit" value="加入采购订单" onclick=aaa()>
    <input type="button" onfocus=clickbutton(this) name="Submit2" value="查看订单">
  </form>
 </div>
</body>
</html>
