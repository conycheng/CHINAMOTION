<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：		格式：有关如何做前端的实例
Designed：		深圳润迅信息技术有限公司eBMS项目组
Parameter：	   无
Author：			刘文锋
Updated：		
Date：				2001-3-20
Remark:			第一阶段注意套用格式,并把页面调通,有一些需要各个人自己去修改,在第二阶段需要各
						个人自己添加XML的DTD文档资料和一些SERVLET文件,在第三阶段需要各个人与EJB联调
-->
<%@ include file="../../../commom.inc"%>
<%@ page contentType="text/html;charset=gb2312" %>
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
	AprilDisplay AprilDisplay_444bridge = new AprilDisplay();
	AprilDisplay_444bridge.Show_Turnto(response, out);
%>

<form name="form1" method="post">
		<input type="hidden" name="Hidden_Check" value="">
    <input type="hidden" name="Hidden_Button" value="">
</form>

<%
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
									    };
	String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
											"pers_username",				//制单人
											"stor_no",    	               //单号
											"stor_id",		                  //到货仓库
											"supply_id",                   //供货商
											"stoc_date", 		          //到货日期
											"stoc_bargain_no",                    //合同号
											"stoc_goods_num",              //采购总量
											"stoc_goods_amount",				//总金额
											"stoc_mark",				//其他说明
											"if_delete"				//作废否
											};
										
	String[] ST_OutXMLFiledDataDetails={//返回的DTD文档格式
											"model_code",				//品类号
											"model_code_name",				//品类名称
											"stock_detail_count",				//数量
											"stock_detail_price",				//单价
											"stock_detail_price_protect",				//价格保护
											"stock_detail_pay_date",				//帐期
											"stock_detail_validdate"					//有效期
											};

	String ST_StrServlet			 = new String("Cg_001_4444");//远程SERVLET名称
	String ST_StrServerDTDName = new String("dtd/in_cg001_4444.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
	int i=0;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
   Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
%>

<%
	//以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("44474_bridge.jsp")) {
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
		//以上代码请大家照抄
	  //String  ST_QueryName=request.getParameter("QUERY_NAME");
	  //System.out.println("ST_QueryName"+ST_QueryName);
	  //String  ST_QueryName = "采购单号";
	  String  ST_QueryName = "1";
	  charType charType_charType1=new charType();
	  ST_QueryName=charType_charType1.GBToUnicode(ST_QueryName);
	  //String  ST_QueryCon=request.getParameter("QUERY_CONDITION");  
	  String  ST_QueryCon = "=";
	  //String  ST_QueryValue=request.getParameter("QUERY_VALUE");
	  String  ST_QueryValue=(String)session.getAttribute("cmc.ebms.lwf.query.value");
	  if ( ST_QueryValue==null ) { ST_QueryValue="";  }
    //session.setAttribute("cmc.ebms.lwf.query.value", ST_QueryValue);
    System.out.println("lwf'sdebug ST_QueryValue:  " + ST_QueryName + ST_QueryCon + ST_QueryValue );
	
		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_QueryName);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_QueryCon);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],ST_QueryValue);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
		Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	
	//	System.out.println(XiTong_Value.getHttpClient());
	//	System.out.println(XiTong_Value.getHttpServer());
		ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
		ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
		ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
		ClientTranslate_Translate.setServletFileName(ST_StrServlet);
		ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
		ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
		ClientTranslate_Translate.TranslateData();
		i_ErrorNo=ClientTranslate_Translate.getErrorNo();
		if (i_ErrorNo!=0){
%>
	<script language="javascript">
		alert("<%=ClientTranslate_Translate.getErrorMsg()%>");		
		window.location.href="44474.jsp";
	</script>
<%
		return;
		}
   String[][] ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组
   Vector Vector_temp=new Vector();
   for(i=0; i<ST_TmpArray1[0].length; i++ ) {
   		Vector_temp.add((String)ST_TmpArray1[0][i]);
   }		
   session.setAttribute("overall", Vector_temp);
   Hashtable_Tmp1=ClientTranslate_Translate.getElementColStringHash("servlettradedetail");
   session.setAttribute("Hashtable_save", Hashtable_Tmp1);
	}
%>

<script language="javascript">
	turnto("4444.jsp");
</script>

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>