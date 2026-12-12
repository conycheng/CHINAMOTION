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
	String[] ST_StrInXMLFiledDatas={ 						//上传的数据的DTD文档格式
							"query_name",										//查询关键字段
							"query_condi",									//查询逻辑
							"query_value"										//查询关键字段值
							};

 	String[] ST_StrOutXMLFiledDatas_base={			//返回的DTD文档格式
							"accountid",										//交易单编号
          		"accounttime",									//交易时间
          		"accountsite",									//交易地点
          		"accountuser",									//交易人员
          		"accountamount",								//交易金额
							"accountflag",									//交易标志
							"accountmemo"										//交易备注
							};

 	String[] ST_StrOutXMLFiledDatas_payment={		//返回的DTD文档格式
							"MoneyType",										//商品交易付款币种
							"PayType",											//商品交易付款类型
    					"Money"													//商品交易付款金额
          		};

 	String[] ST_StrOutXMLFiledDatas={						//返回的DTD文档格式
							"goods_sn",
							"modelcode_desc",
          		"com_price",
          		"qty",
          		"amount",
          		"sales_plan"
							};
%>

	<%

	String ST_StrServlet       = new String("cms/Xs_001_0403");		//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs001_0403.dtd");	//上传数据的远程DTD文件名
	Integer IN_Count=new Integer(0);

	int i_ErrorNo=-1,i_count;
	i_count = 0;
	String customer_name =  charType.UnicodeToGB((String)request.getParameter("customer_name"))	;
  String inv_no =  charType.UnicodeToGB((String)request.getParameter("invoice_no"))	;
  
  
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();

  Vector Vector_Tmp1=new Vector();

	Hashtable Hashtable_Tmp1=new Hashtable();

	Vector Vector_XmlDTDElementName=new Vector();

	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();

	

  SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();

	//添加一条记录到HASH表
	

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
	Vector_XmlDTDElementName.add("clientsystem");		//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
System.out.println("GGGGGGGGGGGG");

	Vector Vector_Tmp2 = new Vector();

	String ST_querytype = charType.UnicodeToGB((String)("1"));
	XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_querytype);//Vector_Tmp1复位
		Vector_Tmp2.add(XmlDtdAttObj_Temp1);

	String ST_querycondi    = charType.UnicodeToGB((String)"=");
	XmlDtdAttObj_Temp1=new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_querycondi);//Vector_Tmp1复位
	Vector_Tmp2.add(XmlDtdAttObj_Temp1);
	
  String ST_accountid =  charType.UnicodeToGB((String)request.getParameter("accountid"))	;
  
  
	XmlDtdAttObj_Temp1=new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_accountid);//Vector_Tmp1复位
	Vector_Tmp2.add(XmlDtdAttObj_Temp1);

	IN_Count=new Integer(IN_Count.intValue()+1);

	Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp2);		//再加到HASH表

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
		href("0401.jsp");
	</script>
	
	<%
		return;
	}
	
	
	%>
	<body background="/cms/image/iframe_bg.jpg"  class="bgpicture" >
	<form name="form1">


            <%
  					
						String[][] ST_ArrayValues_base=ClientTranslate_Translate.getElementRowColString("servlettrade_base");
						String[][] ST_ArrayValues_memo=ClientTranslate_Translate.getElementRowColString("servlettrade");
			  		String[][] ST_ArrayValues_payment=ClientTranslate_Translate.getElementRowColString("servlettrade_payment");

						session.removeAttribute("ST_account_base");
						session.setAttribute("ST_account_base",ST_ArrayValues_base);

						session.removeAttribute("ST_account_detail");
						session.setAttribute("ST_account_detail",ST_ArrayValues_memo);

						session.removeAttribute("ST_Payment");
						session.setAttribute("ST_Payment",ST_ArrayValues_payment);

				
	out.println("<input type='hidden' name='accountid' value = '" + ST_ArrayValues_base[0][0] +"'>\r\n");
	out.println("<input type='hidden' name='accountport' value = '" + ST_ArrayValues_base[0][2] +"'>\r\n");
	out.println("<input type='hidden' name='accountuser' value = '" + ST_ArrayValues_base[0][3] +"'>\r\n");
	
	
  
	out.println("<input type='hidden' name='customer_name' value = '" + customer_name +"'>\r\n");
	out.println("<input type='hidden' name='invoice_no' value = '" +  inv_no +"'>\r\n");
	
%>
</form>
<script language="javascript">

function href_print()
	{
		this.form1.action="prn_transaction_inv.jsp";
		this.form1.submit();
	}
	href_print();
	</script>
				
				</body>
				</html>