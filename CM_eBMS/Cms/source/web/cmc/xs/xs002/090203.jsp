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
function href_parent()
{
	////history.back();
	window.location.href="090201.jsp"
}
function href_next()
{
	document.form1.action="090204.jsp";
  document.form1.submit();
}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
		document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>
<%
  int i;
	String ST_hidden=(String)request.getParameter("Hidden_Check");
  SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
  StringSplit StringSplit_Tmp1=new StringSplit(ST_hidden,"||");
  String[] ST_Selected = StringSplit_Tmp1.toArray();
  for (i=0;i<ST_Selected.length-1;i++){
  int k=Integer.valueOf(ST_Selected[i]).intValue();
  SplitDisplay_Tmp1.delete(k);
  }

	Hashtable Hashtable_Del=SplitDisplay_Tmp1.getDelHashRst();//得到删除的记录,提交到数据库

	String[][] ST_ArrayValues=InvertFun.HashToArray(Hashtable_Del);

	String[][] ST_ArrayValues_temp = new String[ST_ArrayValues.length][6];

	int i_temp;

	for (i_temp=0;i_temp<ST_ArrayValues.length;i_temp++)
	{
			ST_ArrayValues_temp[i_temp][0]=ST_ArrayValues[i_temp][1];
			ST_ArrayValues_temp[i_temp][1]=ST_ArrayValues[i_temp][12];
			ST_ArrayValues_temp[i_temp][2]=ST_ArrayValues[i_temp][2];
			ST_ArrayValues_temp[i_temp][3]=ST_ArrayValues[i_temp][3];
			ST_ArrayValues_temp[i_temp][4]=ST_ArrayValues[i_temp][6];
			ST_ArrayValues_temp[i_temp][5]=ST_ArrayValues[i_temp][8];
	}

	Vector Vector_temp=new Vector();
	Vector_temp.add("投诉单编号");
	Vector_temp.add("客户姓名");
	Vector_temp.add("客户联系地址");
	Vector_temp.add("投诉商品品牌");
	Vector_temp.add("客户投诉细目");
	Vector_temp.add("处理标志");

	Vector Vector_LinkFileName = new Vector();						//一定要与Vector_temp的长度一样
	Vector_LinkFileName.add("");													//空时就不需要加入明细
	Vector_LinkFileName.add("");
	Vector_LinkFileName.add("");
	Vector_LinkFileName.add("");
	Vector_LinkFileName.add("");
	Vector_LinkFileName.add("");

	//以下display的显示做准备
	SplitDisplay_Tmp1.setTableHeader(Vector_temp);
	SplitDisplay_Tmp1.setHashtable(ST_ArrayValues_temp);
	SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
	SplitDisplay_Tmp1.setShowButton(-1);
	SplitDisplay_Tmp1.setShowCheckButton(false);
	//以上display的显示做准备
	//SplitDisplay_Tmp1.Display();
	SplitDisplay_Tmp1.setHashtable(ST_ArrayValues);

	session.setAttribute("ST",ST_ArrayValues);
	%>

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
<form method="post" action="" name="form1">
  <tr align="center">
    <td class="pt9" valign="top">
        <p>&nbsp;</p>
        <p>商品销售售后管理</p>
      <p class="pt11blue">客户投诉处理</p>
        <p>

        </p>

        <table width="520" border="0" cellspacing="1" cellpadding="1" align="center" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="left" valign="middle">
            <td width="92" class="pt9" height="22">
              <p align="left">客户姓名：</p>
            </td>
            <td width="131" class="pt9" height="22"> <%=ST_ArrayValues[0][12]%>
              <div align="left"></div>
            </td>
            <td width="62" class="pt9" height="22">
              <div align="left">投诉品牌：</div>
            </td>
            <td colspan="2" class="pt9" height="22"> <%=ST_ArrayValues[0][3]%>
              <div align="left"></div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="left" valign="middle">
            <td width="92" class="pt9" height="22">
              <div align="left">客户联系地址：</div>
            </td>
            <td colspan="4" class="pt9" height="22"> <%=ST_ArrayValues[0][2]%>
              <div align="left"></div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="left" valign="middle">
            <td width="92" class="pt9" height="22">
              <div align="left">投诉细目：</div>
            </td>
            <td colspan="4" class="pt9" height="22"> <%=ST_ArrayValues[0][6]%>
              <div align="left"></div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="left" valign="middle">
            <td width="92" class="pt9" height="25">
              <div align="left">处理人员：</div>
            </td>
            <td colspan="2" class="pt9" height="25">
              <p align="left">
                <input type="text" name="out_user" maxlength="20" onFocus="next(this)" size="20">
              </p>
            </td>
            <td width="74" class="pt9" height="25">
              <div align="left">处理标志：</div>
            </td>
            <td width="145" class="pt9" height="25"><%=ST_ArrayValues[0][8]%>
              <div align="left"></div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="left" valign="middle">
            <td width="92" class="pt9">
              <div align="left">处理细目：</div>
            </td>
            <td colspan="4" class="pt9">
              <p align="left">
                <textarea name="out_memo" onFocus="next(this)" cols="50"></textarea>
              </p>
            </td>
          </tr>
        </table>

        <p>
          <input type="button" name="b_submit" value="提交(F2)" onClick="href_next()" onfocus= clickbutton(this) >
          <input type="button" name="b_reset" value="取消(Alt+F3)" onClick="reset()"  onfocus= clickbutton(this) >
          <input type="button" name="b_back" value="返回(Alt+R)" onClick="href_parent()"  onfocus= clickbutton(this) >
        </p>
        <p>&nbsp;</p>
    </td>
  </tr>
 </form>
</table>
</body>
</html>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>