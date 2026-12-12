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
//window.location.href="020113.jsp"
form1.action="020113.jsp";
form1.submit();
}
</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td><span class="pt11blue">商 品 选 择</span><br>

      <form method="post" action="0101.jsp" name="form1">
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr> 
            <td class="pt11">品类名称：</td>
          </tr>
        </table>

        <br>
        <table width="520" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt11">序列</td>
            <td class="pt11" align="center">选择</td>
            <td class="pt11">商品名称</td>
            <td class="pt11">原价</td>
            <td class="pt11">现价</td>
            <td class="pt11">最高限价</td>
            <td class="pt11">最低限价</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">1</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check1" value="checkbox">
            </td>
            <td class="pt9">V998</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9"> 
              <input type="text" name="textfield3" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield311" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield330" class="pt11" size="10">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">2</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check12" value="checkbox">
            </td>
            <td class="pt9">V8088</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9"> 
              <input type="text" name="textfield32" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield312" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield329" class="pt11" size="10">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">3</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check13" value="checkbox">
            </td>
            <td class="pt9">L2000</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9"> 
              <input type="text" name="textfield33" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield313" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield328" class="pt11" size="10">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">4</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check14" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9"> 
              <input type="text" name="textfield34" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield314" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield327" class="pt11" size="10">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">5</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check15" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9"> 
              <input type="text" name="textfield35" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield315" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield326" class="pt11" size="10">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">6</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check16" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9"> 
              <input type="text" name="textfield36" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield316" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield325" class="pt11" size="10">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">7</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check17" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9"> 
              <input type="text" name="textfield37" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield317" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield324" class="pt11" size="10">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">8</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check18" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9"> 
              <input type="text" name="textfield38" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield318" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield323" class="pt11" size="10">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">9</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check19" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9"> 
              <input type="text" name="textfield39" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield319" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield322" class="pt11" size="10">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">10</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check110" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9"> 
              <input type="text" name="textfield310" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield320" class="pt11" size="10">
            </td>
            <td class="pt9"> 
              <input type="text" name="textfield321" class="pt11" size="10">
            </td>
          </tr>
        </table>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">

          <tr align="center"> 

            <td class="pt11"> 
              <input type="button" onfocus=clickbutton(this) name="b_selectall" value="全选(Alt+F1)" class="pt11" onClick="selectall()">
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" class="pt11" onClick="submit()">
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt11" onClick="reset()">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick="href()">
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

