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

<%
	//no cache cotroll  inc page
    response.setHeader("Pragma", "No-cache");
    response.setHeader("Cache-Control", "no-cache");
    response.setDateHeader("Expires", 0);
%>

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
			client.cm.ebms.cmc.share.*,
			client.cm.ebms.cmc.share.ClientTranslate,
			client.cm.ebms.cmc.share.XmlStrRepl,
			client.cm.ebms.cmc.share.charType"
			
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
function href_exit()
{
	window.location.href="index.jsp"
}

function href_next()
{
	var inputStr
	inputStr = document.form1.query_sn.value

	if (inputStr == null || inputStr == "")
	{
		alert("输入的商品交易编码项目为空!请重新输入!");
		document.form1.query_sn.focus()
		return false;
	}

	document.form1.b_next.focus()

	form1.action="0101.jsp";

	form1.submit();

	return true;

}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

	<table width="510" border="0" cellspacing="0" cellpadding="0" align="center" height="366">
  	<tr align="center">
    <td class="pt9" valign="middle" align="center">
      <p><font face="宋体" class="pt11blue">商品销售售后管理</font></p>
      <p><font face="宋体" class="pt11blue">商品退货处理</font></p>
    	  <form name="form1" method="post" action="" onSubmit=" return onaaa()">
        <p>&nbsp;</p>
        <div align="center">
          <table width="461" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399" class="pt11" align="center">
            <tr bgcolor="#FFFFFF" align="center" valign="middle">
              <td height="31" width="126" class="pt9">
                <div align="center">查询条件</div>
              </td>
              <td height="31" width="78" class="pt9">
                <div align="center">查询逻辑</div>
              </td>
              <td height="31" width="247" class="pt9">
                <div align="center">查询内容</div>
              </td>
            </tr>
            <tr bgcolor="#FFFFFF" align="center" valign="middle">
              <td height="37" width="126" class="pt9">
                <div align="center">
                  <select name="select2" onFocus="next(this)">
                    <option value="1" selected>商品交易编号</option>
                  </select>
                </div>
              </td>
              <td height="37" width="78" class="pt9">
                <div align="center"><span class="pt9"><font face="宋体" size="4">
                  <select name="select" onFocus="next(this)" >
                    <option value="=" selected>等 于</option>
                  </select>
                  </font></span> </div>
              </td>
              <td height="37" width="247" class="pt9">
                <div align="center"><span class="pt9"><font face="宋体" size="4">
                  <input type="text" name="query_sn" maxlength="30" onFocus="next(this)" size="30">
                  </font></span></div>
              </td>
            </tr>
          </table>
        </div>
        <p align="center"><br>
          <input type="button" name="b_next" value="下一步(F4)" onClick="href_next()" onfocus= clickbutton(this)  >
          <input type="button" name="b_reset" value="取消(Alt+F3)" onClick="resetform()" onfocus= clickbutton(this) >
          <input type="button" name="b_exit" value="退出(F12)" onClick="href_exit()" onfocus= clickbutton(this)  >
        </p>
      </form>
 		</tr>
	</table>
</body>
</html>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>
