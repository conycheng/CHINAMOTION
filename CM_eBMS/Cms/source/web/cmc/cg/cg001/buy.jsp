<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- common -->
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
<script langugage="javascript" src="/cms/js/quickey.js">
</script>
<script language="javascript">
function aaa(){
window.location.href="b2.jsp"
}
</script>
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

<body topmargin="0" class="bgpicture" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0">

  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
      <td> 
        
      <p><b class="pt11"><font color="#0000FF">采 购 定 单</font></b></p>
        
         <form name="form1" method="post" action="">
            
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr>
            <td height="20" width="100">&nbsp;</td>
            <td height="20" width="160">&nbsp;</td>
            <td height="20" width="100">&nbsp;</td>
            <td height="20" width="160">订单编号：</td>
          </tr>
          <tr> 
            <td height="20" width="100" align="right">供应商编号： </td>
            <td height="20" width="160"> 
              <input type="text" name="textfield" size="20">
            </td>
            <td height="20" width="100" align="right">需求方编号：</td>
            <td height="20" width="160"> 
              <input type="text" name="textfield2" size="20">
            </td>
          </tr>
          <tr> 
            <td height="20" align="right">合同编号：</td>
            <td height="20"> 
              <input type="text" name="textfield3" size="20">
            </td>
            <td align="right">签定时间：</td>
            <td> 
              <input type="text" name="textfield8" size="20">
            </td>
          </tr>
          <tr> 
            <td align="right">到货时间：</td>
            <td> 
              <input type="text" name="textfield4" size="20">
            </td>
            <td align="right">到货地点：</td>
            <td> 
              <input type="text" name="textfield9" size="20">
            </td>
          </tr>
          <tr> 
            <td height="20" align="right">联系人：</td>
            <td height="20"> 
              <input type="text" name="textfield5" size="20">
            </td>
            <td align="right">运输方式：</td>
            <td> 
              <input type="text" name="textfield10" size="20">
            </td>
          </tr>
          <tr> 
            <td height="20" align="right">结算方式：</td>
            <td height="20"> 
              <input type="text" name="textfield6" size="20">
            </td>
            <td align="right">维修方式：</td>
            <td> 
              <input type="text" name="textfield11" size="20">
            </td>
          </tr>
          <tr> 
            <td height="20" align="right">帐期（天数）： </td>
            <td height="20"> 
              <input type="text" name="textfield7" size="20">
            </td>
            <td align="right">备注：</td>
            <td>
              <input type="text" name="textfield72" size="20">
            </td>
          </tr>
        </table>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" width="173" align="center" height="20">商品编码</td>
                  <td bgcolor="#FFFFFF" width="174" align="center" class="pt9">数量</td>
                  <td bgcolor="#FFFFFF" width="173" align="center" class="pt9">单价</td>
                  <td bgcolor="#FFFFFF" width="173" align="center" class="pt9">价格保护天数</td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20"> 
                    <input type="text" name="textfield12" size="20">
                  </td>
                  <td bgcolor="#FFFFFF" align="center"> 
                    <input type="text" name="textfield13" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" align="center"> 
                    <input type="text" name="textfield1311" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" align="center"> 
                    <input type="text" name="textfield1321" size="10">
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20"> 
                    <input type="text" name="textfield122" size="20">
                  </td>
                  <td bgcolor="#FFFFFF" align="center"> 
                    <input type="text" name="textfield132" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" align="center"> 
                    <input type="text" name="textfield1312" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" align="center"> 
                    <input type="text" name="textfield1322" size="10">
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20"> 
                    <input type="text" name="textfield125" size="20">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield133" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1313" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1323" size="10">
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20"> 
                    <input type="text" name="textfield127" size="20">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield134" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1314" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1324" size="10">
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20"> 
                    <input type="text" name="textfield128" size="20">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield135" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1315" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1325" size="10">
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20"> 
                    <input type="text" name="textfield129" size="20">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield136" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1316" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1326" size="10">
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20"> 
                    <input type="text" name="textfield1210" size="20">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield137" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1317" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1327" size="10">
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20"> 
                    <input type="text" name="textfield1211" size="20">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield138" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1318" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1328" size="10">
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20"> 
                    <input type="text" name="textfield1212" size="20">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield139" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1319" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1329" size="10">
                  </td>
                </tr>
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20"> 
                    <input type="text" name="textfield1213" size="20">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1310" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1320" size="10">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield1330" size="10">
                  </td>
                </tr>
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt11" colspan="4" height="35"> 
                    <input type="submit" name="Submit" value="提交" class="pt9">
                    <input type="button" onfocus=clickbutton(this) name="Submit2" value="重置" class="pt9">
                    <input type="button" onfocus=clickbutton(this) name="Submit3" value="预览" onclick="aaa()">
                    <input type="submit" name="Submit4" value="添加">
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
