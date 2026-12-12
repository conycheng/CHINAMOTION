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
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	String St_ReviewPage=new String("");
	St_ReviewPage = XiTong_Value.getPageName();
	String ST_choosepl= new String("");

  String ST_Model2 = new String("");
  String ST_Model  = new String("               ");
	if ("POST".equals(request.getMethod())){	
		if (St_ReviewPage.equals("01010324.jsp")) {
		    ST_Model = (String)request.getParameter("class_id");   //品类编码
		}
	}
	if (ST_Model==null) { ST_Model = new String("               "); }
	session.setAttribute("lwf_maduan", ST_Model);
	session.setAttribute("lwf_choosepl",ST_choosepl);
	//System.out.println(ST_Model.substring(0,3));
	//System.out.println(ST_Model.substring(3,6));
	//System.out.println(ST_Model.substring(6,9));
	//System.out.println(ST_Model.substring(9,12));
	//System.out.println(ST_Model.substring(12,15));
	//session.setAttribute("lwf_choosepl",ST_Model);		
	//System.out.println(ST_Model);
	//System.out.println("Hidden_Model");
%>		
<%
	AprilDisplay AprilDisplay_tmp = new AprilDisplay();
	AprilDisplay_tmp.Show_Turnto(response, out);
%>

<form name="form1" method="post">
</form>
<%
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"code1",
											"code2",
											"code3",
											"code4",
											"code5",
											"code6",
											"code7"
									    };
	String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"pl_id",    	               //品类ID
											"pl_desc"		           //品类描述
											};

	String ST_StrServlet			 = new String("Cg_02011301");//远程SERVLET名称
	String ST_StrServerDTDName = new String("dtd/in_cg02011301_01.dtd");//上传数据的远程DTD文件名
	String ST_TmpValue;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
   Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
	String[] ST_OneArrTmp=new String[1];
	String[][] ST_TmpArray1=new String[1][1];
%>

<%
	//以下代码请大家照抄
	//SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	//XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("01010324.jsp")) {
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
	   // String  ST_QueryName=request.getParameter("QUERY_NAME");
	   String  ST_QueryName= "品类选择";
	  //System.out.println("ST_QueryName"+ST_QueryName);
	  charType charType_charType1=new charType();
	  ST_QueryName=charType_charType1.GBToUnicode(ST_QueryName);
	  //String  ST_QueryCon=request.getParameter("QUERY_CONDITION");  
	  String  ST_QueryCon="=";
	  //String  ST_QueryValue=request.getParameter("QUERY_VALUE");
	  String  ST_QueryValue=ST_Model;
	
		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_Model.substring(0,3));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_Model.substring(3,6));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],ST_Model.substring(6,9));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[3],ST_Model.substring(9,12));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[4],ST_Model.substring(12,15));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[5],ST_Model2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[6],ST_Model2);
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
				alert("请确认输入的品类号是正确的!");		
			</script>
			<script language="javascript">
				turnto("01010324.jsp");
			</script>	
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
<%
		return;
		}
	}
%>
<%
	 	//Hashtable_Tmp1=ClientTranslate_Translate.getAllColStringHash();//列
  	 //SplitDisplay_Tmp1.setHashtable(Hashtable_Tmp1,false);//fasle---列，true---行
		//Hashtable_Tmp1=ClientTranslate_Translate.getElementRowColString("servlettrade");	//行
	   //SplitDisplay_Tmp1.setHashtable(Hashtable_Tmp1);
	   //String[][] ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组
	   ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组
	   //System.out.println(ST_TmpArray1[0][0]);
	   //System.out.println(ST_TmpArray1[0][1]);
	   ST_Model=ST_TmpArray1[0][0];
	   ST_choosepl=ST_TmpArray1[0][1];
		 session.setAttribute("lwf_maduan", ST_Model);
		 session.setAttribute("lwf_choosepl",ST_choosepl);	   
%>        
			<script language="javascript">
				turnto("01010324.jsp");
			</script>	
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
