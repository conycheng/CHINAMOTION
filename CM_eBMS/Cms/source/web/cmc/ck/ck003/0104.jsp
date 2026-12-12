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
 
<script languge="javascript">
function href0()
{
parent.location.href="indexout.jsp"
}
function href1()
{
window.location.href="0101.jsp"
}
function href2()
{
window.location.href=""
}
function href3()
{
window.location.href="0103.jsp"
}
</script>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">

  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr>
      
    <td align="center"> 
      <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" class="pt11">
          <tr align="center"> 
            <td height="25" colspan="2"><b><span class="pt11">退 厂 单</span></b> 
              <span class="pt11"><b class="pt11"></b></span></td>
          </tr>
          <tr align="center"> 
            <td height="25" colspan="2"><b class="pt11"><font color="#FF0000">（提交成功）</font></b></td>
          </tr>
          <tr> 
            <td height="25">退厂单号:</td>
            <td height="25">退厂时间: </td>
          </tr>
          <tr> 
            <td height="25">供 应 商：</td>
            <td height="25">&nbsp;</td>
          </tr>
        </table>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt11" width="73" align="center"> 
                    商品编码</td>
                  <td bgcolor="#FFFFFF" class="pt11" width="146" align="center"> 
                    品牌及型号</td>
                  <td bgcolor="#FFFFFF" width="51" align="right" class="pt11"> 
                    <p align="center">单位 
                  </td>
                  <td bgcolor="#FFFFFF" width="58" align="center" class="pt11"> 
                    数量</td>
                  <td bgcolor="#FFFFFF" width="108" align="center" class="pt11"> 
                    定单编号</td>
                  <td bgcolor="#FFFFFF" width="70" align="center" class="pt11"> 
                    备注</td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="108">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp;</td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="108">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp;</td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="108">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp;</td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="108">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp;</td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp; </td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9"> 
                    <p align="center">&nbsp;</p>
                  </td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp; </td>
                  <td bgcolor="#FFFFFF" align="center" width="108"> 　 </td>
                  <td bgcolor="#FFFFFF" align="center"> 　 </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9"> 
                    <p align="center">&nbsp;</p>
                  </td>
                  <td bgcolor="#FFFFFF" align="center">&nbsp; </td>
                  <td bgcolor="#FFFFFF" align="center" width="108"> 　 </td>
                  <td bgcolor="#FFFFFF" align="center"> 　 </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right" width="270" colspan="3"> 
                    <p align="left">&nbsp;&nbsp;&nbsp; <span class="pt11">合&nbsp;&nbsp;&nbsp; 
                      计: </span> 
                  </td>
                  <td bgcolor="#FFFFFF" align="center" width="58">&nbsp; </td>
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
              <p align="left" class="pt11">复核: 　　　制表人:　　　配送中心验收： 　　　配送审核人：</p>
              </td>
          </tr>
          <tr align="center"> 
            <td>
                    <input type="hidden" name="b_submit" value="提交(F2)"  onclick="submit()" class="pt11">
                    <input type="button"  onfocus=clickbutton(this)   name="b_print" value="打印(Alt+P)"  onclick="href3()" class="pt11">
<input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onclick=parenthref("indexout.jsp") class="pt11">
            </td>
          </tr>
        </table>
      
    </td>
    </tr>
  </table>
</body></html>          
