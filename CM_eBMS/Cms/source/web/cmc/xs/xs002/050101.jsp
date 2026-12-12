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
function href_exit()
{
	window.location.href="0501.jsp";
}

</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">

<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt11blue" valign="middle" align="left">
      <div align="center"><br>
      </div>
      <form method="post" action="" name="form1">
        <p align="center">商品销售售后管理</p>
        <p align="center"><font class="pt11blue">客户资料登记表录入</font></p>
        <div align="center">
          <table width="450" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
            <tr bgcolor="#FFFFFF" align="center" valign="middle">
              <td>
                <div align="center"><span class="pt9">姓名</span>：</div>
              </td>
              <td align="left">
                <div align="left">
                  <input type="text" name="cust_name" maxlength="20" onFocus="next(this)" CM_EBMS_CMC_Title="客户姓名"  CM_EBMS_CMC_Check="notnull" size="10" >
                </div>
              </td>
              <td>
                <div align="center" class="pt9">性别：</div>
              </td>
              <td>
                <div align="left">
                  <select name="cust_sex"  onFocus="next(this)">
                    <option value=1 selected>男</option>
                    <option value=2>女</option>
                  </select>
                </div>
              </td>
            </tr>
            <tr bgcolor="#FFFFFF" align="center" valign="middle">
              <td>
                <div align="center" class="pt9">年龄：</div>
              </td>
              <td align="left">
                <div align="left">
                  <input type="text" name="cust_age" maxlength="20" onFocus="next(this)" CM_EBMS_CMC_Title="客户年龄"  CM_EBMS_CMC_Check="plusnumnotnull" size="10" >
                </div>
              </td>
              <td>
                <div align="center" class="pt9">客户类别：</div>
              </td>
              <td>
                <div align="left">
                  <select name="cust_type" onFocus="next(this)">
                    <option value=1 selected>普通客户</option>
                    <option value=2>会员</option>
                    <option value=3>VIP客户</option>
                  </select>
                </div>
              </td>
            </tr>
            <tr bgcolor="#FFFFFF" align="center" valign="middle">
              <td>
                <div align="center" class="pt9">电话：</div>
              </td>
              <td colspan="3" align="left">
                <div align="left">
                  <input type="text" name="cust_tele" maxlength="20" onFocus="next(this)" CM_EBMS_CMC_Title="客户联系电话"  CM_EBMS_CMC_Check="notnull" size="10" >
                </div>
              </td>
            </tr>
            <tr bgcolor="#FFFFFF" align="center" valign="middle">
              <td>
                <div align="center" class="pt9">地址：</div>
              </td>
              <td colspan="3">
                <div align="left">
                  <input type="text" name="cust_adress" maxlength="40" onFocus="next(this)" size="40" CM_EBMS_CMC_Title="客户联系地址"  CM_EBMS_CMC_Check="notnull" size="10" >
                </div>
              </td>
            </tr>
            <tr bgcolor="#FFFFFF" align="center" valign="middle">
              <td>
                <div align="center" class="pt9">备注：</div>
              </td>
              <td colspan="3">
                <div align="left">
                  <textarea name="cust_memo" onFocus="next(this)" cols="40"></textarea>
                </div>
              </td>
            </tr>
          </table>
        </div>
        <p align="center">
          <input type="button" name="b_submit" value="提交(F2)" onClick="CheckAllValid('050102.jsp')" onfocus= clickbutton(this) >
          <input type="button" name="b_reset" value="取消(Alt+F3)" onClick="resetform()" onfocus= clickbutton(this) >
          <input type="button" name="b_back" value="返回(Alt+R)" onClick="href_exit()" onfocus= clickbutton(this) >
        </p>
        <p align="left"><br>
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