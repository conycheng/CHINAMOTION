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

<title>采购定单</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css" type="text/css">
</head>

<script language="javascript" src="../../../quickey.js"></script>

<script language="javascript" src="../../../enter.js"></script>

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

<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td class="pt11blue">采 购 定 单<br>

      <form method="post" action="" name="form1">
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt11">
          <tr bgcolor="#FFFFFF"> 
            <td align="right" class="pt9">制单人: </td>
            <td align="left" class="pt9">&nbsp; </td>
            <td align="right" class="pt9">单号:</td>
            <td align="left" class="pt9"> 
              <input type="text" name="textfield32" size="20" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right" class="pt9">供货商: </td>
            <td align="left" class="pt9"> 
              <input type="text" name="textfield42" size="20" class="pt9">
            </td>
            <td align="right" class="pt9">到货日期:</td>
            <td align="left" class="pt9"> 
              <input type="text" name="textfield52" size="20" class="pt9">
            </td>
          </tr>
        </table>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" bgcolor="#003399">
          <tr> 
            <td>
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9">品类号</td>
                  <td class="pt9">名称</td>
                  <td class="pt9">型号规格</td>
                  <td class="pt9">数据</td>
                  <td class="pt9">单价</td>
                  <td class="pt9">金额</td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32"> 
                    <input type="text" name="textfield422" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield4222" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield4223" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield4224" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield4225" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield4226" size="12" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32"> 
                    <input type="text" name="textfield4227" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield4228" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield4229" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42210" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42211" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42212" size="12" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32"> 
                    <input type="text" name="textfield42213" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42214" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42215" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42216" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42217" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42218" size="12" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32"> 
                    <input type="text" name="textfield42219" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42220" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42221" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42222" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42223" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42224" size="12" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" height="32"> 
                    <input type="text" name="textfield42225" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42226" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42227" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42228" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42229" size="12" class="pt9">
                  </td>
                  <td class="pt9"> 
                    <input type="text" name="textfield42230" size="12" class="pt9">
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
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" class="pt9" onfocus="next(this)" onClick="submit()">
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt9" onfocus="next(this)" onClick="reset()">
              <input type="button" onfocus=clickbutton(this) name="b_add" value="增加(F7)" class="pt9" onfocus="next(this)" onclick=msg()>
              <input type="button" onfocus=clickbutton(this) name="b_delete" value="删除(F8)" class="pt9" onfocus="next(this)" onClick=msg()>
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt9" onfocus="next(this)" onClick="href()">
              &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>

          </tr>

        </table>

      </form>

    </td>

  </tr>

</table>

</body>

</html>

