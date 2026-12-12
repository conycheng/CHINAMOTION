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

<%@ page language="java" contentType="text/html;charset=gb2312" %>
<%@
page import="
        java.io.*,
				javax.servlet.*,
				java.util.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				"
%>

<%
 if (!LoginCheck.isTruely(request,response))  return;
%>

<%
	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
							"query_sn",
              "allpay",
      	  		"query_why"
							};

	String[] ST_StrInXMLFiledDatas_2={ //上传的数据的DTD文档格式
							"InBarCode",
							"qty"
							};

 	String[] ST_StrOutXMLFiledDatas={ //上传的数据的DTD文档格式
              "result"
              };

	String ST_StrServlet			 = new String("cms/Xs_002_0103");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_0103.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1,i_count;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
	String ST_PreviewPageName="0102.jsp";
  charType charType_charType1=new charType();
%>

<%
	Hashtable Hashtable_disp = new Hashtable();
	Hashtable_disp = (Hashtable)session.getAttribute("Hashtable_save_disp");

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

	if	(ST_PreviewPageName.equals(XiTong_Value.getPageName()))

			{
				Vector_Tmp1 = new Vector();
				String ST_SN = (String)session.getAttribute("query_sn");
				XmlDtdAttObj_Temp1 = new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_SN);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);

    		String ST_ALLPAY   	= charType.UnicodeToGB((String)request.getParameter("allpay"));
				XmlDtdAttObj_Temp1=new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_ALLPAY);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);

    		String ST_WHY   	  = charType.UnicodeToGB((String)request.getParameter("query_why"));
				XmlDtdAttObj_Temp1=new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_WHY);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);

				IN_Count=new Integer(IN_Count.intValue()+1);
				Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
				Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

				for (int kk=0;kk<Hashtable_disp.size();kk++)
				{
					Vector Vector_Temp_get = new Vector();

					Vector_Tmp1 = new Vector();

					Vector_Temp_get=(Vector)Hashtable_disp.get(new Integer(kk));

					String ST_Goods_id	= charType.UnicodeToGB((String)Vector_Temp_get.elementAt(0));
					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas_2[0],ST_Goods_id);//Vector_Tmp1复位
					Vector_Tmp1.add(XmlDtdAttObj_Temp1);

					String ST_Goods_qty	= charType.UnicodeToGB((String)Vector_Temp_get.elementAt(1));
					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas_2[1],ST_Goods_qty);//Vector_Tmp1复位
					Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				}

				IN_Count= new Integer(IN_Count.intValue()+1);
				Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
				Vector_XmlDTDElementName.add("clienttrade2");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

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
					window.location.href="0100.jsp";
				</script>
				<%
				return;
				}
			session.removeAttribute("query_sn");
			session.removeAttribute("Hashtable_save_disp");
			session.removeAttribute("account_id");
			}
%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<html>
<head>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<script language="javascript">
function href_exit()
{
	window.location.href="0100.jsp"
}

function href_back()
{
	window.location.href="0102.jsp"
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
    <td> <br>
      <p>&nbsp;</p>
      <p align="center"><b class="pt11"><font color="#0000FF">营业点商品零售</font></b></p>
      <p align="center"><b><font color="#0000FF">商品退货处理</font></b> </p>
      <form name="form1" method="post" action="">
        <br>
        <%
        	if(ST_Values[0][0].equals("0") )
				%>
        <input type="button" name="b_exit" value="提交成功退出(F12)" onClick="href_exit()" onfocus= clickbutton(this) >
        <%
				else
				%>
        <input type="button" name="b_back" value="提交不成功请返回(Alt+R)" onClick="href_back()") onfocus= clickbutton(this) >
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