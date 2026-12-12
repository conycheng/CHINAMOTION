<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!--
Function：
Designed：	深圳润迅信息技术有限公司eBMS项目组
Descript：
Parameter：
Author：		陈玮
Updated：
Date：			2001-03-20
-->

<html>
<head>
<%@ page contentType="text/html;charset=gb2312" import ="client.cm.ebms.cmc.share.*"%>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">

<%@
page	import="
			java.io.*,
			java.util.*,
			javax.servlet.*,
			javax.servlet.http.*,
			client.cm.ebms.cmc.share.ClientTranslate,
			client.cm.ebms.cmc.share.XmlStrRepl,
			client.cm.ebms.cmc.share.charType
			"
%>

</head>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script languge="javascript">
function href_exit()
{
	window.location.href="index.jsp"
}

function href_next()
{
	var inputStr
	inputStr = document.form1.exchid.value

	if (inputStr == null || inputStr == "")
	{
		alert("输入的商品交易编码项目为空!请重新输入!");
		document.form1.exchid.focus()
		return false;
	}
	else
	{
		inputStr = document.form1.incode.value
		if (inputStr == null || inputStr == "")
			{
				alert("换入商品编码项目为空!请重新输入!");
				document.form1.incode.focus()
				return false;
			}
		else
			{
			inputStr = document.form1.outcode.value
			if (inputStr == null || inputStr == "")
				{
					alert("换出商品编码项目为空!请重新输入!");
					document.form1.outcode.focus()
					return false;
				}
			}
	}

	document.form1.b_next.focus()

	form1.action="0202.jsp";

	form1.submit();

	return true;

}

</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt9" valign="top" align="center">
      <p align="center">&nbsp;</p>
      <p align="center"><font face="宋体" class="pt11blue">商品销售售后管理</font></p>
      <p align="center"><font face="宋体" class="pt11blue">营业点商品换货处理</font></p>
      <form name="form1" method="post" action="">
        <div align="center">
          <table width="480" border="0" cellspacing="0" cellpadding="0">
            <tr>
              <td align="center" valign="top">
                <table width="480" border="0" cellspacing="1" cellpadding="1" class="pt11" bgcolor="#003399">
                  <tr bgcolor="#FFFFFF" align="center" valign="middle">
                    <td class="pt9">
                      <div align="center"><font face="宋体" class="pt11"><span class="pt9">商品交易编码</span></font><span class="pt9"><font face="宋体" size="4">:</font></span></div>
                    </td>
                    <td class="pt9">
                      <div align="center"><font face="宋体" size="4">
                        <input type="text" name="exchid" maxlength="30" onFocus="next(this)" size="30">
                        </font></div>
                    </td>
                  </tr>
                  <tr bgcolor="#FFFFFF" align="center" valign="middle">
                    <td class="pt9">
                      <div align="center"><font face="宋体" class="pt11"><span class="pt9">换入商品编码</span></font><span class="pt9"><font face="宋体" size="4">:</font></span></div>
                    </td>
                    <td class="pt9">
                      <div align="center"><font face="宋体" size="4">
                        <input type="text" name="incode" maxlength="30" onFocus="next(this)" size="30">
                        </font></div>
                    </td>
                  </tr>
                  <tr bgcolor="#FFFFFF" align="center" valign="middle">
                    <td class="pt9">
                      <div align="center"><font face="宋体" class="pt11"><span class="pt9">换出商品编码</span></font><span class="pt9"><font face="宋体" size="4">:</font></span></div>
                    </td>
                    <td class="pt9">
                      <div align="center"><font face="宋体" size="4">
                        <input type="text" name="outcode" maxlength="30" onFocus="next(this)" size="30">
                        </font></div>
                    </td>
                  </tr>
                </table>
                <br>
                <input type="button" name="b_next" value="下一步(F4)" onClick="href_next()" onfocus= clickbutton(this) >
                <input type="button" name="b_reset" value="取消(Alt+F3)" onClick="resetform()" onfocus= clickbutton(this) >
                <input type="button" name="b_exit" value="退出(F12)" onClick="href_exit()" onfocus= clickbutton(this) >
                <p>&nbsp; </p>
              </td>
            </tr>
          </table>
        </div>
      </form>
    </td>
  </tr>
</table>
</body>
</html>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>