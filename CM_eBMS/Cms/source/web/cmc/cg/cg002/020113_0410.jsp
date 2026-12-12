<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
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

<title>商品打包</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css">

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>

<script language="javascript" src="/cms/js/enter.js"></script>

<script language="javascript">
function href()
{
//window.location.href="0101.jsp"
window.returnValue="No selection"
window.close()
}
function submit2()
{
var restr=""
for(var i=0;i<form1.elements.length;i++){
if ((form1.elements[i].type=="text") && (form1.elements[i].value!="")){
restr+=form1.elements[i].value+" "
//document.write(restr)
}
}
window.returnValue=restr
window.close()
}
</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center"> 

    <td><span class="pt11blue">品 类 选 择</span><br>

      <form method="post" action="020114.jsp" name="form1">
        <br>
        <table width="374" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt11" width="39">序列</td>
            <td class="pt11" width="130">商品编码位段名称</td>
            <td class="pt11" width="80">代码</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">1</td>
            <td class="pt9">码段1</td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield" class="pt9" size="6">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">2</td>
            <td class="pt9">码段2</td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield2" class="pt9" size="6">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">3</td>
            <td class="pt9">码段3</td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield3" class="pt9" size="6">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">4</td>
            <td class="pt9">码段4</td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield4" class="pt9" size="6">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">5</td>
            <td class="pt9">码段5</td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield5" class="pt9" size="6">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">6</td>
            <td class="pt9">码段6</td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield6" class="pt9" size="6">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">7</td>
            <td class="pt9">码段7</td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield7" class="pt9" size="6">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">8</td>
            <td class="pt9">码段8</td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield8" class="pt9" size="6">
            </td>
          </tr>
        </table>
        <br>

        <table border="0" cellspacing="0" cellpadding="0">
          <tr align="center"> 

            <td class="pt11"> 
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" class="pt11" onClick="submit2()">
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt11" onClick="reset()">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick="href()">
            </td>

          </tr>

        </table>

        </form>

    </td>

  </tr>

</table>

</body>

</html>

