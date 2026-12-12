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

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt11blue" valign="top">
      <p>&nbsp;</p>
      <p align="center" class="pt11blue">商品销售售后管理</p>
      <p align="center" class="pt11blue">维修养护单管理<br>
      </p>
      <p class="pt11blue">登记表增加</p>
      <form method="post" action="" name="form1">
        <table width="480" border="0" cellspacing="0" cellpadding="0" class="pt9" height="40">
          <tr>
            <td align="center" valign="middle">
              <div align="center">
                <p>&nbsp;</p>
                <table width="349" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
                  <tr bgcolor="#FFFFFF" align="center" valign="middle">
                    <td width="99" height="39" class="pt9">
                      <div align="center">商品编号：</div>
                    </td>
                    <td width="243" class="pt9" height="39">
                      <div align="left">
                        <input type="text" name="goods_id" maxlength="20" onFocus="next(this)" CM_EBMS_CMC_Title="商品编号"  CM_EBMS_CMC_Check="notnull" size="20">
                      </div>
                    </td>
                  </tr>
                  <tr bgcolor="#FFFFFF" align="center" valign="middle">
                    <td width="99" class="pt9">
                      <div align="center">故障原因：</div>
                    </td>
                    <td width="243" class="pt9">
                      <div align="left">
                        <textarea name="reason" onFocus="next(this)" cols="30"></textarea>
                      </div>
                    </td>
                  </tr>
                  <tr bgcolor="#FFFFFF" align="center" valign="middle">
                    <td width="99" height="34" class="pt9"  >
                      <div align="center">维修估算：</div>
                    </td>
                    <td width="243" class="pt9" height="34">
                      <div align="left">
                        <input type="text" name="compute" maxlength="10" onFocus="next(this)" CM_EBMS_CMC_Title="维修估算"  CM_EBMS_CMC_Check="onlynum" size="10">
                      </div>
                    </td>
                  </tr>
                  <tr bgcolor="#FFFFFF" align="center" valign="middle">
                    <td width="99" height="35" class="pt9">
                      <div align="center">维修类型：</div>
                    </td>
                    <td width="243" class="pt9" height="35">
                      <div align="left">
                        <select name="service_type" onFocus="next(this)">
                          <option value="1">免费</option>
                          <option value="2">收费</option>
                        </select>
                      </div>
                    </td>
                  </tr>
                  <tr bgcolor="#FFFFFF" align="center" valign="middle">
                    <td width="99" height="37" class="pt9">
                      <div align="center">客户号：</div>
                    </td>
                    <td width="243" class="pt9" height="37">
                      <div align="left">
                        <input type="text" name="cust_id" maxlength="20" onFocus="next(this)" size="20" >
                      </div>
                    </td>
                  </tr>
                </table>
                <p>
                  <input type="button" name="b_submit" value="提交(F2)" onClick="CheckAllValid('030102.jsp')" onfocus= clickbutton(this) >
                  <input type="button" name="b_reset" value="取消(Alt+F3)" onClick="resetform()" onfocus= clickbutton(this) >
                  <input type="button" name="b_exit" value="退出(F12)" onClick=href("0301.jsp") onfocus= clickbutton(this) >
                </p>
              </div>
            </td>
          </tr>
        </table>
        <br>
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