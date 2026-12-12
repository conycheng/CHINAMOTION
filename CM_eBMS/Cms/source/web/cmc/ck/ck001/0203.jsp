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

<script language="javascript" src="/cms/js/quickey.js"></script> <script language="javascript" src="/cms/js/enter.js"></script><script language="javascript" src="/cms/js/CheckAll.js"></script>

<script language="javascript">

function href0()
{
parent.location.href="indexout.jsp"
}
function href1()
{
window.location.href="0201.jsp"
}
function href3()
{
window.alert("打印纸准备好了吗?")
}
</script>

<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" onload="foc()">
<div align="center" class="pt11"> 
  <form name="form1" method="post" action="">
    <pre><b class="pt11"><font color="#0000FF">eBMS-CMC系统管理</font></b></pre>
  <table width="530" border="0" cellspacing="0" cellpadding="0">
    <tr> 
      <td> 
        
           <table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
          
          <tr> 
            <td class="pt9" height="30" align="left">入库单号:</td>
            <td class="pt9" align="left">入库时间: </td>
          </tr>
          <tr> 
            <td class="pt9" height="30" align="left">入库地点: </td>
            <td align="center" class="pt9">&nbsp;</td>
          </tr>
          <tr> 
            <td class="pt9" height="30" align="left">供 应 商:</td>
            <td align="center" class="pt9">&nbsp;</td>
          </tr>
        </table>
        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr> 
              <td> 
                <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                  <tr> 
                    <td bgcolor="#FFFFFF" class="pt9" width="73" align="center" height="35"> 
                      批次码</td>
                    <td bgcolor="#FFFFFF" class="pt9" width="146" align="center"> 
                      名称</td>
                    <td bgcolor="#FFFFFF" width="45" align="right" class="pt9"> 
                      <p align="center">单位 
                    </td>
                    <td bgcolor="#FFFFFF" width="55" align="center" class="pt9"> 
                      数量 </td>
                    <td bgcolor="#FFFFFF" width="54" align="center" class="pt9">入库合计</td>
                    <td bgcolor="#FFFFFF" width="76" align="center" class="pt9"> 
                      备注 </td>
                  </tr>
                  <tr> 
                    <td bgcolor="#FFFFFF" class="pt9" align="right" height="35" width="73">&nbsp;</td>
                    <td bgcolor="#FFFFFF" class="pt9" align="center" width="146">&nbsp; 
                    </td>
                    <td bgcolor="#FFFFFF" align="right" class="pt9" width="45"> 
                      <p align="center">&nbsp;</p>
                    </td>
                    <td bgcolor="#FFFFFF" align="center" width="55">&nbsp; </td>
                    <td bgcolor="#FFFFFF" align="center" width="54">&nbsp; </td>
                    <td bgcolor="#FFFFFF" align="center" width="76"> 　 </td>
                  </tr>
                  <tr> 
                    <td bgcolor="#FFFFFF" class="pt9" align="right" height="35" width="73">&nbsp;</td>
                    <td bgcolor="#FFFFFF" class="pt9" align="center" width="146">&nbsp; 
                    </td>
                    <td bgcolor="#FFFFFF" align="right" class="pt9" width="45"> 
                      <p align="center">&nbsp;</p>
                    </td>
                    <td bgcolor="#FFFFFF" align="center" width="55">&nbsp; </td>
                    <td bgcolor="#FFFFFF" align="center" width="54">&nbsp; </td>
                    <td bgcolor="#FFFFFF" align="center" width="76"> 　 </td>
                  </tr>
                  <tr> 
                    <td bgcolor="#FFFFFF" class="pt9" align="left" height="35" colspan="3"> 
                      合计: </td>
                    <td bgcolor="#FFFFFF" align="center" width="55">&nbsp; </td>
                    <td bgcolor="#FFFFFF" align="center" width="54">&nbsp; </td>
                    <td bgcolor="#FFFFFF" align="center" width="76"> 　 </td>
                  </tr>
                </table>
              </td>
          </tr>
        </table>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
          <tr> 
            <td height="30" class="pt11" width="260">仓库验收:</td>
            <td class="pt11">采购:</td>
          </tr>
          <tr> 
            <td height="30" class="pt11">审核:</td>
            <td class="pt11">制单:</td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  <br>
    
  
          
          <input type="button"  onfocus=clickbutton(this)   name="b_previous" value="上一步(F6)"  onclick=submitform("0202.jsp") class="pt11">
          
          <input type="button"  onfocus=clickbutton(this)   name="b_print" value="打印(Alt+P)"  onclick="href3()" class="pt11">
          <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onclick="href0()" class="pt11">
    
 </form>
</div>
</body></html>    
