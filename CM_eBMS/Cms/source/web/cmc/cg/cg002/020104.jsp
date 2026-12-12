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
//window.location.href="020100.jsp"
form1.action="020100.jsp";
form1.submit();
}
</script>
<script language="javascript">
function choose020105()
{
//parent.location.href="020105.jsp"
//window.location.href="020105.jsp"
form1.action="020105.jsp";
form1.submit();
}
</script>

<script languge="javascript">

function href1()

{

window.location.href="0101.htm"

}

</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td>定价管理<br>

      <form method="post" action="020103.jsp" name="form1">

        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr> 
            <td class="pt9">&nbsp;</td>
          </tr>
        </table>

        <br>
        <br>
        <table width="520" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9" width="30" height="35">序列</td>
            <td class="pt9" align="center">&nbsp;</td>
            <td class="pt9" width="273">品类</td>
            <td class="pt9" width="170" align="center">选择</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" height="35">1</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check1" value="checkbox">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield" class="pt9" size="40">
            </td>
            <td class="pt9" align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_choose1" value="选择(Alt+S)" class="pt9" onClick="choose020105()">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" height="35">2</td>
            <td class="pt9" align="center">
              <input type="checkbox" name="check12" value="checkbox">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield2" class="pt9" size="40">
            </td>
            <td class="pt9" align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_choose2" value="选择(Alt+S)" class="pt9" onClick="choose020105()">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" height="35">3</td>
            <td class="pt9" align="center">
              <input type="checkbox" name="check13" value="checkbox">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield3" class="pt9" size="40">
            </td>
            <td class="pt9" align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_choose3" value="选择(Alt+S)" class="pt9" onClick="choose020105()">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" height="35">4</td>
            <td class="pt9" align="center">
              <input type="checkbox" name="check14" value="checkbox">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield4" class="pt9" size="40">
            </td>
            <td class="pt9" align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_choose4" value="选择(Alt+S)" class="pt9" onClick="choose020105()">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" height="35">5</td>
            <td class="pt9" align="center">
              <input type="checkbox" name="check15" value="checkbox">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield5" class="pt9" size="40">
            </td>
            <td class="pt9" align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_choose5" value="选择(Alt+S)" class="pt9" onClick="choose020105()">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" height="35">6</td>
            <td class="pt9" align="center">
              <input type="checkbox" name="check16" value="checkbox">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield6" class="pt9" size="40">
            </td>
            <td class="pt9" align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_choose6" value="选择(Alt+S)" class="pt9" onClick="choose020105()">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" height="35">7</td>
            <td class="pt9" align="center">
              <input type="checkbox" name="check17" value="checkbox">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield7" class="pt9" size="40">
            </td>
            <td class="pt9" align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_choose7" value="选择(Alt+S)" class="pt9" onClick="choose020105()">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" height="35">8</td>
            <td class="pt9" align="center">
              <input type="checkbox" name="check18" value="checkbox">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield8" class="pt9" size="40">
            </td>
            <td class="pt9" align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_choose8" value="选择(Alt+S)" class="pt9" onClick="choose020105()">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" height="35">9</td>
            <td class="pt9" align="center">
              <input type="checkbox" name="check19" value="checkbox">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield9" class="pt9" size="40">
            </td>
            <td class="pt9" align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_choose9" value="选择(Alt+S)" class="pt9" onClick="choose020105()">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" height="35">10</td>
            <td class="pt9" align="center">
              <input type="checkbox" name="check110" value="checkbox">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield10" class="pt9" size="40">
            </td>
            <td class="pt9" align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_choose10" value="选择(Alt+S)" class="pt9" onClick="choose020105()">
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
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt9" onClick="href()">
            </td>

          </tr>

        </table>

        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr> 
            <td align="center" height="40">&nbsp; </td>
          </tr>
        </table>
      </form>

    </td>

  </tr>

</table>

</body>

</html>

