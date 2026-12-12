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

<%
	String[] ST_StrInXMLFiledDatas={ 								//上传的数据的DTD文档格式
				        									"exhcid",
																	"incode",
																	"outcode",
																	"elsemoney",
																	"reason",
																	"m_type1",
																	"p_type1",
																	"money1",
																	"m_type2",
																	"p_type2",
																	"money2"
																	};
 	String[] ST_StrOutXMLFiledDatas={ 							//上传的数据的DTD文档格式
                									"result"
                									};

	String ST_StrServlet			 = new String("cms/Xs_002_0203");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_0203.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	String ST_PreviewPageName="0202.jsp";
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1,i_count;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
	charType charType_charType1=new charType();
%>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写

	//添加一条记录到HASH表
	Vector_Tmp1 = new Vector();

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDStoreIdLab(),XiTong_Value.getDTDStoreIdValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
	Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
%>

<%
	i_count=0;

	if (ST_PreviewPageName.equals(XiTong_Value.getPageName()))
	{
		Vector_Tmp1 = new Vector();

		String ST_ID     	= charType.UnicodeToGB((String)request.getParameter("exchid"));
		XmlDtdAttObj_Temp1 = new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_ID);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);

	  String ST_INCODE 	= charType.UnicodeToGB((String)request.getParameter("incode"));
		XmlDtdAttObj_Temp1 = new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_INCODE);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);

	  String ST_OUTCODE     = charType.UnicodeToGB((String)request.getParameter("outcode"));
		XmlDtdAttObj_Temp1 = new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_OUTCODE);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);

	  String ST_ELSEMONEY   	= charType.UnicodeToGB((String)request.getParameter("elsemoney"));
		XmlDtdAttObj_Temp1 = new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_ELSEMONEY);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);

		String ST_WHY   	= charType.UnicodeToGB((String)request.getParameter("why"));
		XmlDtdAttObj_Temp1 = new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_WHY);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);

	  String ST_MONEYKIND1  	= charType.UnicodeToGB((String)request.getParameter("select"));
		XmlDtdAttObj_Temp1 = new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_MONEYKIND1);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);

	  String ST_PAYTYPE1  	= charType.UnicodeToGB((String)request.getParameter("select1"));
		XmlDtdAttObj_Temp1 = new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_PAYTYPE1);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);

		String ST_MONEY1   	= charType.UnicodeToGB((String)request.getParameter("pay_fee1"));
		XmlDtdAttObj_Temp1 = new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_MONEY1);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);

		String ST_MONEYKIND2  	= charType.UnicodeToGB((String)request.getParameter("select"));
		XmlDtdAttObj_Temp1 = new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_MONEYKIND2);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);

		String ST_PAYTYPE2  	= charType.UnicodeToGB((String)request.getParameter("select2"));
		XmlDtdAttObj_Temp1 = new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_PAYTYPE2);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);

		String ST_MONEY2   	= charType.UnicodeToGB((String)request.getParameter("pay_fee2"));
		XmlDtdAttObj_Temp1 = new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_MONEY2);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);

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
			window.location.href="0201.jsp";
		</script>
		<%
		return;
		}
	}
		%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script language="javascript">
function href_parent()
{
	window.location.href="0101.jsp"
}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  >
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<%

	String[][] ST_Values=ClientTranslate_Translate.getElementRowColString("servlettrade");

%>

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
    <td>
      <p>&nbsp;</p>
      <p class="pt11blue">营业点商品交易</p>
      <p><span class="pt11blue">换货处理</span><br>
      </p>
      <form name="form1" method="post" action="">
        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td align="center" valign="middle">
              <div align="center">
                <%
               	if(ST_Values[0][0].equals("0") )
								%>
                <input type="button" name="b_exit" value="提交成功返回(F12)" onClick=href("0201.jsp") onfocus= clickbutton(this) >
                <%
								else
								%>
                <input type="button" name="b_back" value="提交不成功请返回(F10)" onClick=href("0202.jsp") onfocus= clickbutton(this) >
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
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>