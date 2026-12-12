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
//window.location.href="0200.jsp"
form1.action="0200.jsp";
form1.submit();
}
function c1()
{
//window.location.href="020105.jsp"
//form1.action="020105.jsp";
//form1.submit();
document.form1.choose1.value=window.showModalDialog("020105.jsp")
//window.open("020105.jsp",null,"status=no,scrollbars=yes,edgeStyle=raised,borderSize=thin,resizeable=0,height=400,width=600,top=0,left=0,toolbar=no,menubar=no,minimize=0")
}
</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td>
      <p><font color="#0000CC"><b><font color="#0000FF">销售打包</font></b></font><font color="#0000CC"><b><font color="#0000FF">管理</font></b></font><br>
      </p>
      <form method="post" action="020150.jsp" name="form1">
               
        <table width="520" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9" width="30" height="35">序列</td>
            <td class="pt9" align="center">&nbsp;</td>
            <td class="pt9">品类</td>
            <td class="pt9" align="center">标价</td>
            <td class="pt9" align="center">赠品</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" height="35">1</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check1" value="checkbox">
            </td>
            <td class="pt9"> 
              <input type="text" name="choose1" class="pt9" size="25">
              <input type="button" onfocus=clickbutton(this) name="b_choosedm" value="选择(Alt+D)" class="pt9" onClick="c1()">
            </td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield5" class="pt9" size="10">
            </td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield55" class="pt9" size="10">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" height="35">2</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check12" value="checkbox">
            </td>
            <td class="pt9"> 
              <input type="text" name="choose2" class="pt9" size="25">
              <input type="button" onfocus=clickbutton(this) name="b_choose2" value="选择(Alt+S)" class="pt9" onClick="c1()">
            </td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield52" class="pt9" size="10">
            </td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield56" class="pt9" size="10">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" height="35">3</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check13" value="checkbox">
            </td>
            <td class="pt9"> 
              <input type="text" name="choose3" class="pt9" size="25">
              <input type="button" onfocus=clickbutton(this) name="b_choose3" value="选择(Alt+S)" class="pt9" onClick="c1()">
            </td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield53" class="pt9" size="10">
            </td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield57" class="pt9" size="10">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" height="35">4</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check14" value="checkbox">
            </td>
            <td class="pt9"> 
              <input type="text" name="choose4" class="pt9" size="25">
              <input type="button" onfocus=clickbutton(this) name="b_choose4" value="选择(Alt+S)" class="pt9" onClick="c1()">
            </td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield54" class="pt9" size="10">
            </td>
            <td class="pt9" align="center"> 
              <input type="text" name="textfield58" class="pt9" size="10">
            </td>
          </tr>
        </table>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr align="center">
            <td>
              <input type="button" onfocus=clickbutton(this) name="b_selectall" value="全选(Alt+F1)" class="pt9" onClick="selectall()">
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" class="pt9" onClick="submit()">
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt9" onClick="reset()">
            </td>
          </tr>
          <tr align="center"> 
            <td>&nbsp;</td>
          </tr>
          <tr align="center"> 
            <td> 
              <input type="button" onfocus=clickbutton(this) name="b_add" value="增加(F7)" class="pt9" onClick="submit()">
              <input type="button" onfocus=clickbutton(this) name="b_delete" value="删除(F8)" class="pt9" onClick="submit()">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt9" onClick="href()">
            </td>
          </tr>
        </table>

        </form>

    </td>

  </tr>

</table>

</body>

</html>

