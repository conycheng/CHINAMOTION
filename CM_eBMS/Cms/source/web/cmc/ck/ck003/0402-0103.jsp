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

<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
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
function fck0030401()
{
window.location.href="0401.jsp"}
function aaa()
{
window.alert("退厂单作废成功")
}
</script>
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF">
<div align="center"> 
  <table width="530" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" class="pt11">
          <tr align="center"> 
            <td height="25" colspan="2"><b class="pt11"><font color="#0000FF">eBMS-CMC系统管理</font></b></td>
          </tr>
          <tr align="center"> 
            <td height="25" colspan="2"><b>退 厂 单</b> </td>
          </tr>
          <tr> 
            <td height="25">退厂单号:</td>
            <td height="25">退厂时间: </td>
          </tr>
          <tr> 
            <td height="25">供 应 商：</td>
            <td height="25">&nbsp;</td>
          </tr>
        </table>  <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" width="73" align="right" height="35"> 
                    商品编码 </td>
                  <td bgcolor="#FFFFFF" class="pt9" width="146" align="center"> 
                    品牌及型号 </td>
                  <td bgcolor="#FFFFFF" width="51" align="right" class="pt9"> 
                    <p align="center">单位
                  </td>
                  <td bgcolor="#FFFFFF" width="58" align="center" class="pt9"> 
                    数量 </td>
                  <td bgcolor="#FFFFFF" width="108" align="center" class="pt9"> 
                    定单编号 </td>
                  <td bgcolor="#FFFFFF" width="70" align="center" class="pt9"> 
                    备注 </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right" height="35" width="73">11111111111111</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="146"> 
                    XXX手机一电一充 </td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9" width="51"> 
                    <p align="center">套</p>
                  </td>
                  <td bgcolor="#FFFFFF" align="center" width="58"> 1 </td>
                  <td bgcolor="#FFFFFF" align="center" width="108"> 　 </td>
                  <td bgcolor="#FFFFFF" align="center" width="70"> 　 </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right" height="35" width="73">22222222222222</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="146"> 
                    xxxxPDA..... </td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9" width="51"> 
                    <p align="center">台</p>
                  </td>
                  <td bgcolor="#FFFFFF" align="center" width="58"> 1 </td>
                  <td bgcolor="#FFFFFF" align="center" width="108"> 　 </td>
                  <td bgcolor="#FFFFFF" align="center" width="70"> 　 </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right" height="35" width="270" colspan="3"> 
                    <p align="left">&nbsp;&nbsp;&nbsp; 合&nbsp;&nbsp;&nbsp; 计:
                  </td>
                  <td bgcolor="#FFFFFF" align="center" width="58"> 2 </td>
                  <td bgcolor="#FFFFFF" align="center" width="108"> 　 </td>
                  <td bgcolor="#FFFFFF" align="center" width="70"> 　 </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
          <tr> 
            <td height="40"> 
              <p align="left" class="pt9">复核: 　　　制表人:　　　配送中心验收： 　　　配送审核人：</p>
            </td>
          </tr>
          <tr align="center"> 
            <td>&nbsp;&nbsp; 
              <input type="button"  onfocus=clickbutton(this)   value="作废" name="B3" onclick="aaa()" class="pt11">
              <input type="button"  onfocus=clickbutton(this)   value="返回" name="B32" onclick="fck0030401()" class="pt11">
            </td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  <p align="left">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
  </p>              
  
</div>  
<p align="left">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
</p>              
<p align="center">&nbsp;&nbsp; &nbsp; &nbsp;&nbsp; </p>           
</body></html>             
