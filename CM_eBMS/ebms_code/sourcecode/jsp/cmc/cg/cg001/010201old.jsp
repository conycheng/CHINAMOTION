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
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script languge="javascript">
function href0()
{
parent.location.href="../../../second.jsp"
}
function href1()
{
window.location.href=""
}
function href2()
{
window.location.href="010201.jsp"
}
function href3()
{
window.location.href=""
}
</script>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="../../../ebms.css">
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td class="pt11blue">采购<b class="pt11"><span style="mso-bidi-font-size: 10.0pt; font-family: 宋体; mso-ascii-font-family: Times New Roman; mso-hansi-font-family: Times New Roman; mso-bidi-font-family: Times New Roman; mso-font-kerning: 1.0pt; mso-ansi-language: EN-US; mso-fareast-language: ZH-CN; mso-bidi-language: AR-SA"><font color="#0000FF">订</font></span></b>单作废<br>

      <form method="post" action="010201.jsp" name="form1">
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt11">
          <tr bgcolor="#FFFFFF"> 
            <td align="right">制单人: </td>
            <td align="left"> 
              <input type="text" name="textfield22" size="20" class="pt9">
            </td>
            <td align="right">单号:</td>
            <td align="left"> 
              <input type="text" name="textfield32" size="20" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right">供货商: </td>
            <td align="left"> 
              <input type="text" name="textfield42" size="20" class="pt9">
            </td>
            <td align="right">到货日期:</td>
            <td align="left"> 
              <input type="text" name="textfield52" size="20" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right">帐期: </td>
            <td align="left"> 
              <input type="text" name="textfield62" size="20" class="pt9">
            </td>
            <td align="right">价格保护:</td>
            <td align="left"> 
              <input type="text" name="textfield72" size="20" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right">其他说明: </td>
            <td align="left"> 
              <input type="text" name="textfield82" size="20" class="pt9">
            </td>
            <td align="right">&nbsp;</td>
            <td>&nbsp;</td>
          </tr>
        </table>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" bgcolor="#003399">
          <tr> 
            <td>
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#CCCCCC" align="center"> 
                  <td class="pt9">品类号</td>
                  <td class="pt9">名称</td>
                  <td class="pt9">型号规格</td>
                  <td class="pt9">数据</td>
                  <td class="pt9">单价</td>
                  <td class="pt9">金额</td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32"> 
                    <input type="text" name="textfield422" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield4222" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield4223" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield4224" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield4225" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield4226" size="10" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32"> 
                    <input type="text" name="textfield4227" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield4228" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield4229" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42210" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42211" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42212" size="10" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32"> 
                    <input type="text" name="textfield42213" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42214" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42215" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42216" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42217" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42218" size="10" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32"> 
                    <input type="text" name="textfield42219" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42220" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42221" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42222" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42223" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42224" size="10" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32"> 
                    <input type="text" name="textfield42225" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42226" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42227" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42228" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42229" size="10" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42230" size="10" class="pt9">
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>  <br>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">

          <tr align="center"> 

            <td> 
                    
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="作废(F2)"  onClick="submit()" class="pt9">
                    <input type="hidden" name="b_previous" value="上一步(F6)"  onClick="href1()" class="pt11">
                    <input type="hidden" name="b_next" value="下一步(F4)"  onClick="href2()" class="pt11">
                    <input type="hidden" name="b_print" value="打印(Alt+P)"  onClick="href3()" class="pt11">
              <input type="button" onfocus=clickbutton(this) name="b_exit" value="退出(F12)"    onClick="href0()" class="pt9">
            </td>        
          </tr>

        </table>

      </form>

    </td>

  </tr>

</table>

</body>

</html>

