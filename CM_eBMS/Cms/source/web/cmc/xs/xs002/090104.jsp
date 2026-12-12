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
</head>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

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
	String[] ST_StrInXMLFiledDatas={ 	//上传的数据的DTD文档格式
			        "custid",			//客户编号
			        "custname",		//客户姓名
         			"custaddr",		//客户联系地址
         			"brand",			//客户投诉商品品牌
         			"model_code",	//客户投诉商品规格型号
         			"in_memo",		//客户投诉细目
         			"in_userid",	//客户投诉人员
         			"in_depart"		//客户投诉部门
							};

 	String[] ST_StrOutXMLFiledDatas={ 	//上传的数据的DTD文档格式
           		"result"			//客户投诉登记EJB处理标志
           		};

	String ST_StrServlet       = new String("cms/Xs_002_090104");		//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_090104.dtd");	//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1,i_count;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
	String ST_PreviewPageName="090103.jsp";
  charType charType_charType1=new charType();

	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();		//上一个页面名，全部小写
	//添加一条记录到HASH表
	Vector_Tmp1 = new Vector();
	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
	Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
	Vector_XmlDTDElementName.add("clientsystem");		//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
%>

<%
i_count=0;

if (ST_PreviewPageName.equals(XiTong_Value.getPageName()))

{
	Vector_Tmp1 = new Vector();

	String ST_CUSTID     	= (String)session.getAttribute("cust_id");
	XmlDtdAttObj_Temp1=new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_CUSTID);//Vector_Tmp1复位
	Vector_Tmp1.add(XmlDtdAttObj_Temp1);

	String ST_CUSTNAME     	= (String)session.getAttribute("cust_name");
	XmlDtdAttObj_Temp1=new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_CUSTNAME);//Vector_Tmp1复位
	Vector_Tmp1.add(XmlDtdAttObj_Temp1);

	String ST_CUSTADDR  	= (String)session.getAttribute("cust_address");
	XmlDtdAttObj_Temp1=new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_CUSTADDR);//Vector_Tmp1复位
	Vector_Tmp1.add(XmlDtdAttObj_Temp1);

  String ST_BRAND   	= request.getParameter("brand");
	XmlDtdAttObj_Temp1=new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_BRAND);//Vector_Tmp1复位
	Vector_Tmp1.add(XmlDtdAttObj_Temp1);

	String ST_MODEL_CODE   	= request.getParameter("model_code");
	XmlDtdAttObj_Temp1=new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_MODEL_CODE);//Vector_Tmp1复位
	Vector_Tmp1.add(XmlDtdAttObj_Temp1);

  String ST_IN_MEMO  	= request.getParameter("in_memo");
	XmlDtdAttObj_Temp1=new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_IN_MEMO);//Vector_Tmp1复位
	Vector_Tmp1.add(XmlDtdAttObj_Temp1);

	String ST_IN_USERID   	= request.getParameter("in_userid");
	XmlDtdAttObj_Temp1=new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_IN_USERID);//Vector_Tmp1复位
	Vector_Tmp1.add(XmlDtdAttObj_Temp1);

	String ST_IN_DEPART  	= request.getParameter("in_depart");
	XmlDtdAttObj_Temp1=new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_IN_DEPART);//Vector_Tmp1复位
	Vector_Tmp1.add(XmlDtdAttObj_Temp1);

	IN_Count=new Integer(IN_Count.intValue()+1);
	Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);		//再加到HASH表
	Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
	ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
	ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
	ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
	ClientTranslate_Translate.setServletFileName(ST_StrServlet);
	ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
	ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
	ClientTranslate_Translate.TranslateData();

	i_ErrorNo=ClientTranslate_Translate.getErrorNo();

	System.out.println(i_ErrorNo);

	if (i_ErrorNo!=0)
	{
%>
<script language="javascript">
	alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
	<%
	session.removeAttribute("cust_id");
	session.removeAttribute("cust_name");
	session.removeAttribute("cust_address");
	%>
	href("0901.jsp");

</script>
<%
	return;
	}

}
%>
<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  >

<script language="JavaScript">
if (document.all)
document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<script language="javascript">
function href_parent()
{
	<%
	session.removeAttribute("cust_id");
	session.removeAttribute("cust_name");
	session.removeAttribute("cust_address");
	%>
	////history.back();
	window.location.href="0901.jsp"
}
</script>

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
    <td>
      <p>&nbsp;</p>
      <p>商品销售售后管理</p>
      <p><span class="pt11blue">客户投诉登记表</span><br>
      </p>
      <form name="form1" method="post" action="">
				<!--<input type="button" name="b_print" value="打印(Alt+P)" >-->
        <input type="button" name="b_back" value="返回(Alt+R)" Onclick=submitform("0901.jsp") onfocus= clickbutton(this) >
      </form>
    </td>
  </tr>
</table>

</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>