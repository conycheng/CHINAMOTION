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

<script language="javascript">
//用户提交调用函数
function href_next()
{
	var inputStr
	inputStr = document.form1.querytext.value
	if (inputStr == null || inputStr == "")
	{
	alert("输入的项目为空!请重新输入!");
	document.form1.querytext.focus()
	}
	else
	{
	document.form1.b_submit.focus()
	form1.action="06031.jsp";
	form1.submit();
	}
}

//用户取消操作返回上级操作函数
function href_exit()
{
	window.location.href="index.jsp"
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
      <p align="center">&nbsp;</p>
      <p align="center">商品销售售后管理</p>
      <p align="center">备机借用登记表查询</p>
      <form method="post" action="" name="form1">
        <p align="center">&nbsp;</p>
        <div align="center">
          <table width="480" border="0" cellspacing="0" cellpadding="0" class="pt9" align="center">
            <tr>
              <td align="center" valign="middle">
                <div align="center">
                  <table width="480" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="134" class="pt9" height="33">
                        <div align="center">查询条件</div>
                      </td>
                      <td width="85" class="pt9" height="33">
                        <div align="center">查询逻辑</div>
                      </td>
                      <td width="251" class="pt9" height="33">
                        <div align="center">查询内容</div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="134" class="pt9">
                        <div align="center">
                          <select name="querytype" onFocus="next(this)" >
                            <option value="1" selected>商品编码</option>
                          </select>
                        </div>
                      </td>
                      <td width="85" class="pt9">
                        <div align="center">
                          <select name="querycondi" onFocus="next(this)"  >
                            <option value="=" selected>==</option>
                            <option value="&gt;=">&gt;=</option>
                            <option value="&lt;=">&lt;=</option>
                          </select>
                        </div>
                      </td>
                      <td width="251" class="pt9">
                        <div align="center">
                          <input type="text" name="querytext" maxlength="20" onFocus="next(this)"  size="20">
                        </div>
                      </td>
                    </tr>
                  </table>
                  <p>
                    <input type="button" name="b_submit" value="提交(F2)" onClick = "href_next()" onfocus= clickbutton(this) >
        						<input type="button" name="b_reset" value="重填(Alt+F3)" onClick = "resetform()" onfocus= clickbutton(this) >
        						<input type="button" name="b_exit" value="退  出(F12)" onClick = "href_exit()" onfocus= clickbutton(this) >
                  </p>
                </div>
              </td>
            </tr>
          </table>
        </div>
        <p>&nbsp;</p>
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