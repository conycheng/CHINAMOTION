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

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script languge="javascript">
function href_parent()
{
	<%
	session.removeAttribute("cust_id");
	session.removeAttribute("cust_name");
	session.removeAttribute("cust_address");
	%>
	window.location.href="0901.jsp"
}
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

	Vector Vector_temp=new Vector();
	Vector_temp.add("客户编号");
	Vector_temp.add("客户姓名");
	Vector_temp.add("客户联系地址");

	Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
	Vector_LinkFileName.add("");//空时就不需要加入明细
	Vector_LinkFileName.add("");
	Vector_LinkFileName.add("");

	//以下display的显示做准备
	SplitDisplay_Tmp1.setTableHeader(Vector_temp);
	SplitDisplay_Tmp1.setHashtable(Hashtable_Del);
	SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
	SplitDisplay_Tmp1.setShowButton(-1);
	SplitDisplay_Tmp1.setShowCheckButton(false);
	//以上display的显示做准备
	SplitDisplay_Tmp1.Display();
	SplitDisplay_Tmp1.ClearSession();

	String ST_cust_id = new String (ST_ArrayValues[0][0]);
  System.out.println(ST_cust_id);
  session.setAttribute("cust_id",ST_cust_id);

	String ST_cust_name = new String (ST_ArrayValues[0][1]);
  System.out.println(ST_cust_name);
 	session.setAttribute("cust_name",ST_cust_name);

 	String ST_cust_address = new String (ST_ArrayValues[0][2]);
 	System.out.println(ST_cust_address);
 	session.setAttribute("cust_address",ST_cust_address);

%>
<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">

<script language="JavaScript">
if (document.all)
document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt11blue" valign="top">
      <p>&nbsp;</p>
      <p>商品销售售后管理</p>
      <p>客户投诉登记表</p>
      <form method="post" action="" name="form1">
        <table width="520" border="0" cellspacing="1" cellpadding="1" height="152" bgcolor="#003399" bordercolor="#FFFFFF">
          <tr align="left" bgcolor="#FFFFFF" valign="middle">
            <td width="84" class="pt9" height="26">
              <p align="left">客户姓名: </p>
            </td>
            <td class="pt9" width="157" height="26">
              <div align="left"> <%=ST_ArrayValues[0][1]%> </div>
            </td>
            <td class="pt9" height="26">
              <div align="left">联系地址:</div>
            </td>
            <td class="pt9" height="26">
							<div align="left"><%=ST_ArrayValues[0][2]%>	</div>
						</td>
          </tr>
          <tr align="left" bgcolor="#FFFFFF" valign="middle">
            <td class="pt9" width="84" height="29">
              <div align="left">投诉品牌:</div>
            </td>
            <td class="pt9" height="29">
              <div align="left">
                <input type="text" name="brand" maxlength="20" onFocus="next(this)" size="20" class="pt9">
              </div>
            </td>
            <td class="pt9" height="29">规格型号:</td>
            <td class="pt9" height="29">
              <input type="text" name="model_code" maxlength="30" onFocus="next(this)" size="30" class="pt9">
            </td>
          </tr>
          <tr align="left" bgcolor="#FFFFFF" valign="middle">
            <td class="pt9" width="84">
              <div align="left">投诉细目: </div>
            </td>
            <td colspan="3" class="pt9">
              <div align="left">
                <textarea name="in_memo" onFocus="next(this)" cols="60" class="pt9"></textarea>
              </div>
            </td>
          </tr>
          <tr align="left" bgcolor="#FFFFFF" valign="middle">
            <td class="pt9" width="84">
              <div align="left">投诉人员: </div>
            </td>
            <td class="pt9" width="157">
              <div align="left">
                <input type="text" name="in_userid" maxlength="20" onFocus="next(this)" class="pt9">
              </div>
            </td>
            <td width="84" class="pt9">
              <div align="left">投诉部门: </div>
            </td>
            <td width="182" class="pt9">
              <div align="left">
                <input type="text" name="in_depart" maxlength="20" onFocus="next(this)" class="pt9">
              </div>
            </td>
          </tr>
        </table>
        <p><font face="宋体" size="4" class="pt9">
          <input type="button" name="b_submit" value="确认提交(F2)" onclick=submitform("090104.jsp") onfocus= clickbutton(this) >
          <input type="button" name="b_cancel" value="取消(Alt+F3)" onfocus= clickbutton(this) >
          <input type="button" name="b_back" value="返回(Alt+R)" onClick="href_parent()"  onfocus= clickbutton(this) >
          </font></p>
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