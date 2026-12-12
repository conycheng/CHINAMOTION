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
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"cust_id"						//用户编号
									    };

	String ST_StrServlet			 = new String("cms/Xs_002_050203");//远程SERVLET名称

	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_050203.dtd");//上传数据的远程DTD文件名

	String St_ReviewPage;

	Integer IN_Count=new Integer(0);

	int i_ErrorNo=-1,i;

	ClientTranslate ClientTranslate_Translate=new ClientTranslate();

  Vector Vector_Tmp1=new Vector();

	Hashtable Hashtable_Tmp1=new Hashtable();

	Vector Vector_XmlDTDElementName=new Vector();

	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();

%>

<%

	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);

	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();

	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写

	if (St_ReviewPage.equals("050202.jsp")){

		//添加一条记录到HASH表
		Vector_Tmp1 = new Vector();

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());

		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());

		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());

		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表

		Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

		//再添加一条记录到HASH表
		i=0;

		Vector_Tmp1=new Vector();//Vector_Tmp1复位

		String  ST_Temp2=(String)request.getParameter("cust_id");

		if (ST_Temp2==null) ST_Temp2="";

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i],ST_Temp2);

		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		IN_Count=new Integer(IN_Count.intValue()+1);

		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表

		Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

		ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());

		ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());

		ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);

		ClientTranslate_Translate.setServletFileName(ST_StrServlet);

		ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);

		ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);

		ClientTranslate_Translate.TranslateData();

		i_ErrorNo=ClientTranslate_Translate.getErrorNo();

		if (i_ErrorNo!=0)
		{
		%>
		<script language="javascript">
			alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
			window.location.href="0501.jsp";
		</script>
		<%
		return;
		}
		%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script languge="javascript">
function href_back()
{
	window.location.href="0501.jsp"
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
      <p>商品销售售后管理</p>
      <p>客户资料登记表_删除<br>
      </p>
      <form method="post" action="" name="form1">
        <table width="480" border="0" cellspacing="0" cellpadding="0" class="pt9" height="40">
          <tr>
            <td align="center" valign="middle">
              <div align="center">
                <p>&nbsp;</p>
                <p>
                  <input type="button" name="b_back" value="返回(Alt+R)" onClick="href_back()" >
                </p>
              </div>
            </td>
          </tr>
        </table>
        </form>
    </td>
  </tr>
</table>
</body>
</html>

<%
	}
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>