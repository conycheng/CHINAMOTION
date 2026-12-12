<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
<%
// if (!LoginCheck.isTruely(request,response))  return;
%><script language="javascript" src="/cms/js/quickey.js"></script> <script language="javascript" src="/cms/js/enter.js"></script><script language="javascript" src="/cms/js/CheckAll.js"></script>
 
<script languge="javascript">
function href0()
{
parent.location.href="indexout.jsp"
}
function href1()
{
window.location.href=""
}
function href2()
{
window.location.href="0502.jsp"
}
function href3()
{
window.location.href=""
}
</script>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" class="bgpicture"  marginwidth="0" marginheight="0" onload="foc()">
  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
      
    <td class="pt11"> 
      <p><b class="pt11"><span style="mso-bidi-font-size: 10.0pt; font-family: 宋体; mso-ascii-font-family: Times New Roman; mso-hansi-font-family: Times New Roman; mso-bidi-font-family: Times New Roman; mso-font-kerning: 1.0pt; mso-ansi-language: EN-US; mso-fareast-language: ZH-CN; mso-bidi-language: AR-SA"><font color="#0000FF">序列号商品</font></span><font color="#0000FF"><span style="mso-bidi-font-size: 10.0pt; font-family: 宋体; mso-ascii-font-family: Times New Roman; mso-hansi-font-family: Times New Roman; mso-bidi-font-family: Times New Roman; mso-font-kerning: 1.0pt; mso-ansi-language: EN-US; mso-fareast-language: ZH-CN; mso-bidi-language: AR-SA">打印</span></font></b></p>    
     	<form name="form1" method="post" action="0502.jsp">
        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="164" align="right">查询选择：</td>
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="349" align="left"> 
                    <select name="select" onfocus="next(this)">
                      <option>按品类</option>
                      <option>按批次</option>
                      <option>按起止段</option>
                    </select>
                  </td>
                </tr>
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="164" align="right">品类码/批次码：</td>
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="349" align="left"> 
                    <input type="text" name="textfield22" size="20"  onFocus="next(this)">
                  </td>
                </tr>
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="164" align="right">序列号起：</td>
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="349" align="left"> 
                    <input type="text" name="textfield23" size="20"  onFocus="next(this)">
                  </td>
                </tr>
                <tr align="center">
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="164" align="right">序列号止：</td>
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="349" align="left">
                    <input type="text" name="textfield24" size="20"  onFocus="next(this)">
                  </td>
                </tr>
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="164" align="right">营业点：</td>
                  <td bgcolor="#FFFFFF" class="pt11" height="35" width="349" align="left"> 
                    <input type="text" name="textfield2" size="20"  onFocus="next(this)">
                  </td>
                </tr>
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt11" height="35" colspan="2"> 
                    <p align="center"> 
                      <input type="button" name="b_next" value="下一步(F4)"  onClick="href2()" class="pt11">
                      <input type="button" name="b_exit" value="退出(F12)"    onClick="href0()" class="pt11">
                    </p>
                  </td>
                </tr>
              </table> 
            </td> 
          </tr> 
        </table></form> 
       
     
  </table> 
 
<div align="center"></div> 
<div align="center"></div> 
</body></html> 
