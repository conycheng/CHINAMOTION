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

<title>角色定价</title>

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
function href4()
{
//window.location.href="020101.jsp"
form1.action="020101.jsp";
form1.submit();
}
</script>
<script language="javascript">
function href6()
{
//window.location.href="020101.jsp"
form1.action="020101.jsp";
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

      <form method="post" action="" name="form1">

        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr> 
            <td class="pt11">角色定价</td>
          </tr>
        </table>

        <br>
        <table width="520" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9" align="center">&nbsp;</td>
            <td class="pt9">销售计划</td>
            <td class="pt9">人员</td>
            <td class="pt9">制定日期</td>
            <td class="pt9">开始日期</td>
            <td class="pt9">结束日期</td>
            <td class="pt9">属性</td>
            <td class="pt9">折扣金额</td>
            <td class="pt9">折扣率</td>
            <td class="pt9">更新折扣金额</td>
            <td class="pt9">更新折扣率</td>
            <td class="pt9">备注</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check1" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield2" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield3" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp; </td>
            <td class="pt9">
              <input type="text" name="textfield7" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield21" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check2" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield4" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield5" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield6" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp; </td>
            <td class="pt9">
              <input type="text" name="textfield10" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield22" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check3" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield11" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield12" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield13" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp; </td>
            <td class="pt9">
              <input type="text" name="textfield15" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield23" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check4" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield16" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield17" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield18" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp; </td>
            <td class="pt9">
              <input type="text" name="textfield20" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield24" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check5" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield8" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield9" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield14" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield19" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield212" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check6" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield213" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield214" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield215" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield216" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield217" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check7" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield218" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield219" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield2110" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield2111" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield2112" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check8" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield2113" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield2114" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield2115" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield2116" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield2117" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check9" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield2118" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield2120" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield2121" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield2124" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield2125" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check10" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield2119" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield2122" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield2123" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="text" name="textfield2126" class="pt9" size="10">
            </td>
            <td class="pt9">
              <input type="text" name="textfield2127" class="pt9" size="10">
            </td>
            <td class="pt9">&nbsp;</td>
          </tr>
        </table>
        <br>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">

          <tr align="center"> 

            <td> 
              <input type="button" onfocus=clickbutton(this) name="b_selectall" value="全选(Alt+F1)" class="pt9" onfocus="next(this)" onClick="selectall()">
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" class="pt9" onfocus="next(this)" onClick="submit()">
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt9" onfocus="next(this)" onClick="reset()">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt9" onfocus="next(this)" onClick="href()">
            </td>

          </tr>

        </table>

        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr> 
            <td align="center" height="40"> 
              <input type="button" onfocus=clickbutton(this) name="b_previous" value="上页(F4)" class="pt9" onfocus="next(this)" onClick="href4()">
              <input type="button" onfocus=clickbutton(this) name="b_next" value="下页(F6)" class="pt9" onfocus="next(this)" onClick="href6()">
            </td>
          </tr>
        </table>
      </form>

    </td>

  </tr>

</table>

</body>

</html>

