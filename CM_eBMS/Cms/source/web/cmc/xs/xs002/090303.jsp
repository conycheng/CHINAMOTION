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

<%
	String ST_hidden=(String)request.getParameter("Hidden_Check");
	SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
	StringSplit StringSplit_Tmp1=new StringSplit(ST_hidden,"||");
	String[] ST_Selected = StringSplit_Tmp1.toArray();
	SplitDisplay_Tmp1.delete(Integer.valueOf(ST_Selected[0]).intValue());
	Hashtable Hashtable_Del=SplitDisplay_Tmp1.getDelHashRst();//得到删除的记录,提交到数据库
	String[][] ST_ArrayValues=InvertFun.HashToArray(Hashtable_Del);
	SplitDisplay_Tmp1.ClearSession();
%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center" height="450">
  <tr align="center">
    <td class="pt11blue" valign="top">
      <p>&nbsp;</p>
      <p>客户投诉查询</p>
      <p>打印结果</p>
      <form method="post" action="" name="form1">
        <table width="530" border="0" cellspacing="1" cellpadding="1" height="200" align="center" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="left" valign="middle">
            <td width="65" class="pt9">
              <p align="left">客户姓名: </p>
            </td>
            <td width="53" class="pt9"><%=ST_ArrayValues[0][12]%>
              <div align="left"></div>
            </td>
            <td width="81" class="pt9">
              <div align="left">客户联系地址:</div>
            </td>
            <td colspan="2" class="pt9"><%=ST_ArrayValues[0][2]%>
              <div align="left"></div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="left" valign="middle">
            <td width="65" class="pt9">
              <div align="left">投诉品牌: </div>
            </td>
            <td width="53" class="pt9"><%=ST_ArrayValues[0][3]%>
              <div align="left"></div>
            </td>
            <td width="81" class="pt9">
              <div align="left">规格型号:</div>
            </td>
            <td colspan="2" class="pt9"><%=ST_ArrayValues[0][5]%>
              <div align="left"></div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="left" valign="middle">
            <td width="65" class="pt9">
              <div align="left">投诉细目: </div>
            </td>
            <td colspan="4" class="pt9"><%=ST_ArrayValues[0][6]%>
              <div align="left"></div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="left" valign="middle">
            <td width="65" class="pt9">
              <div align="left">投诉人员: </div>
            </td>
            <td colspan="2" class="pt9"><%=ST_ArrayValues[0][4]%>
              <div align="left"></div>
            </td>
            <td width="69" class="pt9">
              <div align="left">投诉部门:</div>
            </td>
            <td width="246" class="pt9"><%=ST_ArrayValues[0][13]%>
              <div align="left"></div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="left" valign="middle">
            <td width="65" height="36" class="pt9">
              <div align="left">处理人员: </div>
            </td>
            <td colspan="2" height="36" class="pt9"> <%=ST_ArrayValues[0][7]%>
              <div align="left"></div>
            </td>
            <td height="36" width="69" class="pt9">
              <div align="left">处理标志: </div>
            </td>
            <td height="36" width="246" class="pt9"> <%=ST_ArrayValues[0][8]%>
              <div align="left"></div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="left" valign="middle">
            <td width="65" class="pt9" height="49">
              <div align="left">处理细目:</div>
            </td>
            <td colspan="4" class="pt9" height="49"> <%=ST_ArrayValues[0][9]%>
              <div align="left"></div>
            </td>
          </tr>
        </table>
        <p>
          <input type="button" name="b_back" value="返回(Alt+R)" onClick=href("090301.jsp") onfocus= clickbutton(this) >
          <br>
        </p>
        </form>
      </td>
    </tr>
  </table>
</body>
</html>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
