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

<%
 if (!LoginCheck.isTruely(request,response))  return;
%>

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script languge="javascript">
function href_next()
{

	var inputStr

	inputStr = document.form1.goods_id.value

	if (inputStr == null || inputStr == "")

	{

	alert("输入的项目为空!请重新输入!");

	document.form1.goods_id.focus()

	}

	else

	{

	document.form1.b_submit.focus()

	form1.action="080102.jsp";

	form1.submit();

	}

}

function href_parent()
{
	window.location.href="0801.jsp"
}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
	if (document.all)
		document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt11blue" valign="top">
      <p>&nbsp;</p>
      <p align="center">商品销售售后管理</p>
      <p align="center">备机管理登记表增加</p>
      <form method="post" action="" name="form1">
        <div align="center">
          <table width="480" border="0" cellspacing="0" cellpadding="0" class="pt9">
            <tr>
              <td align="center" valign="middle" height="99">
                <div align="center">
                  <p>&nbsp;</p>
                  <table width="480" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
                    <tr bgcolor="#FFFFFF" align="center">
                      <td width="94" height="39" class="pt9" valign="middle">
                        <div align="center">查询类型</div>
                      </td>
                      <td width="189" class="pt9" height="39" valign="middle">
                        <div align="center">查询条件</div>
                      </td>
                      <td colspan="2" class="pt9" height="39" valign="middle">
                        <div align="center"></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center">
                      <td width="94" class="pt9" valign="middle" align="center">
                        <div align="center">
                          <p align="center">商品编号：</p>
                        </div>
                      </td>
                      <td width="189" class="pt9" height="45" valign="middle">
                        <div align="center">
                          <input type="text" name="goods_id" maxlength="20" onFocus="next(this)" size="20" >
                        </div>
                      </td>
                      <td width="83" class="pt9" height="45" valign="middle">
                        <div align="center">商品数量：</div>
                      </td>
                      <td width="65" class="pt9" height="45" valign="middle">
                        <div align="center">1</div>
                      </td>
                    </tr>
                  </table>
                  <p>
                    <input type="button" name="b_submit" value="提交(F2)" onClick="href_next()" clickbutton(this) >
                    <input type="button" name="b_reset" value="取消(Alt+F3)" onClick="resetform()"  clickbutton(this) >
                    <input type="button" name="b_back" value="返回(Alt+R)" onClick="href_parent()"  clickbutton(this) >
                  </p>
                </div>
              </td>
            </tr>
          </table>
        </div>
        <p><br>
        </p>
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