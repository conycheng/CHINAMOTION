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
function href_back()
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
    <td class="pt11blue" valign="middle">
      <p>&nbsp;</p>
      <p align="center">商品销售售后管理</p>
      <p align="center">备机<font face="宋体" class="pt11blue">查询</font></p>
      <form method="post" action="" name="form1">
        <div align="center">
          <table width="480" border="0" cellspacing="0" cellpadding="0" class="pt9">
            <tr>
              <td align="center" valign="middle">
                <p>&nbsp;</p>
                <table width="480" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
                  <tr bgcolor="#FFFFFF" align="center" valign="middle">
                    <td width="130" height="31" class="pt9">
                      <div align="center">查询类型</div>
                    </td>
                    <td width="93" class="pt9" height="31">
                      <div align="center">查询逻辑</div>
                    </td>
                    <td width="287" class="pt9" height="31">
                      <div align="center">查询条件</div>
                    </td>
                  </tr>
                  <tr bgcolor="#FFFFFF" align="center" valign="middle">
                    <td width="130" height="30" class="pt9">
                      <div align="center">
                        <select name="queryname" onFocus="next(this)" >
                          <option value="1" selected>商品编号</option>
                          <option value="2">商品品类编码</option>
                        </select>
                      </div>
                    </td>
                    <td width="93" class="pt9" height="30">
                      <div align="center">
                        <select name="querycondi" onFocus="next(this)"  >
                          <option value="=" selected>==</option>
                          <option value="&gt;=">&gt;=</option>
                          <option value="&lt;=">&lt;=</option>
                        </select>
                      </div>
                    </td>
                    <td width="287" class="pt9" height="30">
                      <div align="center">
                        <input type="text" name="queryvalues" maxlength="30" onFocus="next(this)" size="30" CM_EBMS_CMC_Title="查询内容"  CM_EBMS_CMC_Check="notnull" >
                      </div>
                    </td>
                  </tr>
                </table>
                <p>
                  <input type="button" name="b_submit" value="提交(F2)" onClick="CheckAllValid('080302.jsp')" onfocus= clickbutton(this) >
                  <input type="button" name="b_reset" value="取消(Alt+F3)" onClick="resetform()" onfocus= clickbutton(this) >
                  <input type="button" name="b_back" value="返回(Alt+R)"onClick="href_back()" onfocus= clickbutton(this) >
                </p>
              </td>
            </tr>
          </table>
          <br>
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
