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

<title>销售计划资料管理</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css">

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>

<script language="javascript" src="/cms/js/enter.js"></script>

<script language="javascript">
function href()
{
//window.location.href="0301.jsp"
form1.action="0301.jsp";
form1.submit();
}
function href4()
{
//window.location.href="020401.jsp"
form1.action="020401.jsp";
form1.submit();
}
function href6()
{
//window.location.href="020401.jsp"
form1.action="020401.jsp";
form1.submit();
}
function chooserole()
{
//window.location.href="020411.jsp"
form1.action="020411.jsp";
form1.submit();
}
function chooseshop()
{
//window.location.href="020412.jsp"
form1.action="020412.jsp";
form1.submit();
}
</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td><b class="pt11"><span style="mso-bidi-font-size: 10.0pt; font-family: 宋体; mso-ascii-font-family: Times New Roman; mso-hansi-font-family: Times New Roman; mso-bidi-font-family: Times New Roman; mso-font-kerning: 1.0pt; mso-ansi-language: EN-US; mso-fareast-language: ZH-CN; mso-bidi-language: AR-SA"><font color="#0000FF">销售计划资料</font></span></b><br>

      <form method="post" action="" name="form1">

        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr> 
            <td class="pt9">&nbsp;</td>
          </tr>
        </table>

        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td bgcolor="#003399">
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" width="3%">&nbsp;</td>
                  <td class="pt9" width="7%">品类</td>
                  <td class="pt9" width="7%">销售计划</td>
                  <td class="pt9" width="7%">商品单价</td>
                  <td class="pt9" width="7%">最高上限</td>
                  <td class="pt9" width="8%">最低下限</td>
                  <td class="pt9" width="1%">结算价</td>
                  <td class="pt9" width="7%">制定日期</td>
                  <td class="pt9" width="7%">开始日期</td>
                  <td class="pt9" width="7%">结束日期</td>
                  <td class="pt9" width="7%">折扣金额</td>
                  <td class="pt9" width="7%">最高折扣</td>
                  <td class="pt9" width="11%">折扣率</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="center" width="3%"> 
                    <input type="checkbox" name="check1" value="checkbox">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield11" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield12" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield13" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield14" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="8%"> 
                    <input type="text" name="textfield15" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="1%"> 
                    <input type="text" name="textfield162" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield17" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield18" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield19" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield20" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield21" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="11%"> 
                    <input type="text" name="textfield22" class="pt9" size="10">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="center" width="3%"> 
                    <input type="checkbox" name="check12" value="checkbox">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield113" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield122" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield104" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield95" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="8%"> 
                    <input type="text" name="textfield86" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="1%"> 
                    <input type="text" name="textfield163" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield68" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield59" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield50" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield41" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield32" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="11%"> 
                    <input type="text" name="textfield23" class="pt9" size="10">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="center" width="3%"> 
                    <input type="checkbox" name="check13" value="checkbox">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield114" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield123" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield105" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield96" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="8%"> 
                    <input type="text" name="textfield87" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="1%"> 
                    <input type="text" name="textfield164" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield69" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield60" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield51" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield42" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield33" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="11%"> 
                    <input type="text" name="textfield24" class="pt9" size="10">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="center" width="3%"> 
                    <input type="checkbox" name="check14" value="checkbox">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield115" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield124" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield106" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield97" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="8%"> 
                    <input type="text" name="textfield88" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="1%"> 
                    <input type="text" name="textfield165" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield70" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield61" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield52" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield43" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield34" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="11%"> 
                    <input type="text" name="textfield25" class="pt9" size="10">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="center" width="3%"> 
                    <input type="checkbox" name="check15" value="checkbox">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield116" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield125" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield107" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield98" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="8%"> 
                    <input type="text" name="textfield89" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="1%"> 
                    <input type="text" name="textfield166" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield71" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield62" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield53" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield44" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield35" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="11%"> 
                    <input type="text" name="textfield26" class="pt9" size="10">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="center" width="3%"> 
                    <input type="checkbox" name="check16" value="checkbox">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield117" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield126" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield108" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield99" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="8%"> 
                    <input type="text" name="textfield90" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="1%"> 
                    <input type="text" name="textfield167" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield72" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield63" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield54" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield45" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield36" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="11%"> 
                    <input type="text" name="textfield27" class="pt9" size="10">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="center" width="3%"> 
                    <input type="checkbox" name="check17" value="checkbox">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield118" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield127" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield109" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield100" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="8%"> 
                    <input type="text" name="textfield91" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="1%"> 
                    <input type="text" name="textfield168" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield73" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield64" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield55" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield46" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield37" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="11%"> 
                    <input type="text" name="textfield28" class="pt9" size="10">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="center" width="3%"> 
                    <input type="checkbox" name="check18" value="checkbox">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield119" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield128" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield110" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield101" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="8%"> 
                    <input type="text" name="textfield92" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="1%"> 
                    <input type="text" name="textfield169" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield74" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield65" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield56" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield47" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield38" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="11%"> 
                    <input type="text" name="textfield29" class="pt9" size="10">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="center" width="3%"> 
                    <input type="checkbox" name="check19" value="checkbox">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield120" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield129" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield111" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield102" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="8%"> 
                    <input type="text" name="textfield93" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="1%"> 
                    <input type="text" name="textfield1610" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield75" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield66" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield57" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield48" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield39" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="11%"> 
                    <input type="text" name="textfield30" class="pt9" size="10">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="center" width="3%"> 
                    <input type="checkbox" name="check110" value="checkbox">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield121" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield130" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield112" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield103" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="8%"> 
                    <input type="text" name="textfield94" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="1%"> 
                    <input type="text" name="textfield1611" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield76" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield67" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield58" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield49" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="7%"> 
                    <input type="text" name="textfield40" class="pt9" size="10">
                  </td>
                  <td class="pt9" width="11%"> 
                    <input type="text" name="textfield31" class="pt9" size="10">
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">

          <tr align="center"> 

            <td> 
              <input type="button" onfocus=clickbutton(this) name="b_selectall" value="全选(Alt+F1)" class="pt11" onClick="selectall()">
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" class="pt11"  onClick="submit()">
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt11" onClick="reset()">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick="href()">
            </td>

          </tr>

        </table>

        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td align="center" height="40">
              <input type="button" onfocus=clickbutton(this) name="b_chooseshop" value="店面选择(Alt+D)" class="pt11" onClick="chooseshop()">
              <input type="button" onfocus=clickbutton(this) name="b_chooserole" value="角色选择(Alt+J)" class="pt11" onClick="chooserole()">
            </td>
          </tr>
          <tr> 
            <td align="center" height="40"> 
              <input type="button" onfocus=clickbutton(this) name="b_previous" value="上页(F4)" class="pt11" onfocus="next(this)" onClick="href4()">
              <input type="button" onfocus=clickbutton(this) name="b_next" value="下页(F6)" class="pt11" onfocus="next(this)" onClick="href6()">
            </td>
          </tr>
        </table>
      </form>

    </td>

  </tr>

</table>

</body>

</html>

