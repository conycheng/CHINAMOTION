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

<link rel="stylesheet" href="../../../ebms.css">

</head>

<script language="javascript" src="../../../quickey.js"></script>

<script language="javascript" src="../../../enter.js"></script>

<script language="javascript">
function href()
{
//window.location.href="0100.jsp"
form1.action="0100.jsp";
form1.submit();
}
function fadd()
{
//window.location.href="0101.jsp"
form1.action="0101.jsp";
form1.submit();
}
function fdelete()
{
var num=0
for(var i=0;i<form1.elements.length;i++){
if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")){
num+=1
}
}
if(num==0 )
{alert("您最少要选择一个才能删除!")
}else {
 if (confirm("您选择了删除"+num+"个记录?"))
     {document.write("删除"+num+"个记录") }
}
}
</script>
<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td class="pt11blue">采购定单<br>

      <form method="post" action="010101.jsp" name="form1">
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9">
          <tr bgcolor="#FFFFFF"> 
            <td align="right">制单人: </td>
            <td align="left">&nbsp; </td>
            <td align="right">单号:</td>
            <td align="left"> 
              <input type="text" name="textfield32" size="20" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right">到货仓库:</td>
            <td align="left"> 
              <select name="select" class="pt9">
                <option>华强北</option>
                <option>深南东路</option>
                <option>广州天河区</option>
              </select>
            </td>
            <td align="right">供货商:</td>
            <td align="left">
              <input type="text" name="textfield42" size="20" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right">到货日期:</td>
            <td align="left">
              <input type="text" name="textfield52" size="20" class="pt9">
            </td>
            <td align="left">合同号:</td>
            <td align="left">
              <input type="text" name="textfield522" size="20" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right">其他说明: </td>
            <td align="left" colspan="3"> 
              <textarea name="textfield82" cols="60" class="pt9"></textarea>
            </td>
          </tr>
        </table>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" bgcolor="#003399">
          <tr> 
            <td>
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF" align="center">
                  <td class="pt9" width="4%">&nbsp;</td>
                  <td class="pt9" width="16%">品类号</td>
                  <td class="pt9" width="20%">数量</td>
                  <td class="pt9" width="20%">单价</td>
                  <td class="pt9" width="20%">价格保护</td>
                  <td class="pt9" width="20%">帐期</td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center">
                  <td class="pt9" height="32" width="4%">
                    <input type="checkbox" name="checkbox" value="checkbox">
                  </td>
                  <td class="pt9" height="32" width="16%"> 
                    <input type="text" name="textfield422" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield4222" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield4223" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield4224" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield4225" size="10" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center">
                  <td class="pt9" height="32" width="4%">
                    <input type="checkbox" name="checkbox2" value="checkbox">
                  </td>
                  <td class="pt9" height="32" width="16%"> 
                    <input type="text" name="textfield4227" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield4228" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield4229" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42210" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42211" size="10" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center">
                  <td class="pt9" height="32" width="4%">
                    <input type="checkbox" name="checkbox3" value="checkbox">
                  </td>
                  <td class="pt9" height="32" width="16%"> 
                    <input type="text" name="textfield42213" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42214" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42215" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42216" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42217" size="10" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center">
                  <td class="pt9" height="32" width="4%">
                    <input type="checkbox" name="checkbox4" value="checkbox">
                  </td>
                  <td class="pt9" height="32" width="16%"> 
                    <input type="text" name="textfield42219" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42220" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42221" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42222" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42223" size="10" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center">
                  <td class="pt9" height="32" width="4%">
                    <input type="checkbox" name="checkbox5" value="checkbox">
                  </td>
                  <td class="pt9" height="32" width="16%"> 
                    <input type="text" name="textfield42225" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42226" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42227" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42228" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42229" size="10" class="pt9">
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>  <br>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr align="center"> 
            <td align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_next" value="下一步(F4)" class="pt11"  onClick="submit()">
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt11"  onClick="reset()">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick="href()">
            </td>
          </tr>
          <tr align="center">
            <td align="center">&nbsp;</td>
          </tr>
          <tr align="center"> 
            <td align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_selectall" value="全选(Alt+F1)" class="pt11" onClick="selectall()">
              <input type="button" onfocus=clickbutton(this) name="b_add" value="增加(F7)" class="pt11"  onClick="fadd()">
              <input type="button" onfocus=clickbutton(this) name="b_delete" value="删除(F8)" class="pt11"  onClick="fdelete()">
            </td>
          </tr>
          <tr align="center"> 
            <td> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
          </tr>
        </table>

      </form>

    </td>

  </tr>

</table>

</body>

</html>

