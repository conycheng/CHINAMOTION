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

<%

String ST_SysDate = new String("");

SLWFDate SLWFDate_tmp1 = new SLWFDate();

ST_SysDate = SLWFDate_tmp1.getStrSysDate();

%>

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script languge="javascript">
function href_submit()
{
  document.form1.action="060102.jsp";
  document.form1.submit();
}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script languge="javascript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt11blue" valign="middle">
      <p align="center">&nbsp;</p>
      <p align="center">商品销售售后管理</p>
      <p align="center">备机借用登记表增加</p>
      <form method="post" action="" name="form1">
        <div align="center">
          <table width="480" border="0" cellspacing="0" cellpadding="0" class="pt9">
            <tr>
              <td align="center" valign="middle">
                <div align="center">
                  <table width="480" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="118" height="30" class="pt9">
                        <div align="center">商品序列号：</div>
				                 </td>
				                 <td width="129" height="30" class="pt9">
				                   <div align="center">
				                     <input type="text" name="bak_mac_sn" maxlength="20" onFocus="next(this)" size="10" CM_EBMS_CMC_Title="商品序列号"  CM_EBMS_CMC_Check="notnull" >
				                   </div>
				                 </td>
				                 <td width="129" class="pt9">
				                   <div align="center">借出类型:</div>
                      	</td>
                      <td width="130" class="pt9">
                        <div align="center">
                          <input type="text" name="lend_type" maxlength="20" onFocus="next(this)" size="10" CM_EBMS_CMC_Title="借出类型"  CM_EBMS_CMC_Check="notnull" >
                        </div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="118" height="30" class="pt9">
                        <div align="center">原因:</div>
                      </td>
                      <td width="129" height="30" class="pt9">
                        <div align="center">
                          <select name="explain" onFocus="next(this)">
                            <option value="修理" selected>修理</option>
                            <option value="故障">故障</option>
                            <option value="维护">维护</option>
                            <option value="遗失">遗失</option>
                          </select>
                        </div>
                      </td>
                      <td width="129" class="pt9">
                        <div align="center">借用日期:</div>
                      </td>
                      <td width="130" class="pt9">
                        <div align="center">
                          <input type="text" name="out_date" maxlength="20" onFocus="next(this)" size="10"  CM_EBMS_CMC_Title="借用日期"  CM_EBMS_CMC_Check="date" value="<%=ST_SysDate%>">
                        </div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="118" class="pt9">
                        <div align="center">归还期：</div>
                      </td>
                      <td width="129" class="pt9">
                        <div align="center">
                          <input type="text" name="back_date" maxlength="20" onFocus="next(this)" size="10" CM_EBMS_CMC_Title="归还期"  CM_EBMS_CMC_Check="date" value="<%=ST_SysDate%>" >
                        </div>
                      </td>
                      <td width="129" class="pt9">
                        <div align="center">押金：</div>
                      </td>
                      <td width="130" class="pt9">
                        <div align="center">
                          <input type="text" name="deposit" maxlength="20" onFocus="next(this)" size="10" CM_EBMS_CMC_Title="押金"  CM_EBMS_CMC_Check="floatnonull" >
                        </div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="118" class="pt9">
                        <div align="center">借用人:</div>
                      </td>
                      <td width="129" class="pt9">
                        <div align="center">
                          <input type="text" name="debit_man" maxlength="20" onFocus="next(this)" size="10" CM_EBMS_CMC_Title="借用人"  CM_EBMS_CMC_Check="notnull" >
                        </div>
                      </td>
                      <td width="129" class="pt9">
                        <div align="center">批借人:</div>
                      </td>
                      <td width="130" class="pt9">
                        <div align="center">
                          <input type="text" name="agree_man" maxlength="20" onFocus="next(this)" size="10" CM_EBMS_CMC_Title="批借人"  CM_EBMS_CMC_Check="notnull" >
                        </div>
                      </td>
                    </tr>
                  </table>
                  <p>
                    <input type="button" name="b_submit" value="提交(F2)" onClick="CheckAllValid('060102.jsp')" onfocus= clickbutton(this) >
                    <input type="button" name="b_reset" value="取消(Alt+F3)" onClick="resetform()" onfocus= clickbutton(this) >
                    <input type="button" name="b_back" value="返回(Alt+R)" onClick=href("0601.jsp") onfocus= clickbutton(this) >
                  </p>
                </div>
              </td>
            </tr>
          </table>
          <br>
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