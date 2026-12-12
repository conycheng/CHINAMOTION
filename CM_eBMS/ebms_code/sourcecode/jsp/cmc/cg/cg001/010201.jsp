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
											"stock_detail_sn",           //定单明细序号
											"model_code",				//品类号
											"model_code_name",				//品类名称
											"stock_detail_count",				//数量
											"stock_detail_price",				//单价
											"stock_detail_price_protect",				//价格保护
											"stock_detail_pay_date",				//帐期
											"stock_detail_validdate"					//有效期
											};

	String ST_StrServlet			 = new String("Cg_010201");//远程SERVLET名称
	String ST_StrServerDTDName = new String("dtd/in_cg010201_01.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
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
	if (St_ReviewPage.equals("0201.jsp")) {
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
	  String  ST_QueryValue=request.getParameter("QUERY_VALUE");
	  String  ST_MemoValue=request.getParameter("memo");
	  
      session.setAttribute("cmc.ebms.lwf.query.value", ST_QueryValue);
	  session.setAttribute("cmc.ebms.lwf.memo",   ST_MemoValue);
	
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
		window.location.href="0201.jsp";
	</script>
<%
		return;
		}
	}
%>
<html>
<head>
<title>作废定单确认</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css">
</head>
<script language="javascript" src="../../../quickey.js"></script>

<script language="javascript" src="../../../enter.js"></script>

<%
	AprilDisplay AprilDisplay_010201 = new AprilDisplay();
	AprilDisplay_010201.Show_fNextPrevBackHref(response, out);
%>
<body bgcolor="#FFFFFF" topmargin="0" >
<form name="form1" method="post" action="" enctype="multipart/form-data">
  <div align="center"><font color="#000000"><b class="pt11"><font color="#0000FF" align="center">作 
    废 定 单 确 认 表</font></b></font><br>
  </div>
<%
if (St_ReviewPage.equals("0201.jsp")){
	int i_CountsTemp=0;
	String[][] ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组
   session.setAttribute("cmc.ebms.lwf.master.result",  ST_TmpArray1[0]);

%>
  <table width="520" border="0" cellspacing="1" cellpadding="1" class="pt9" align="center">
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">制单人: </td>
      <td align="left" width="34%"><%=ST_TmpArray1[0][ i_CountsTemp++]%></td>
      <td align="left" width="13%">单号:</td>
      <td align="left" width="37%"><%=ST_TmpArray1[0][ i_CountsTemp++]%></td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">到货仓库ID:</td>
      <td align="left" width="34%"><%=ST_TmpArray1[0][ i_CountsTemp++]%></td>
      <td align="left" width="13%">供货商ID:</td>
      <td align="left" width="37%"><%=ST_TmpArray1[0][ i_CountsTemp++]%></td>
    </tr>
    <tr bgcolor="#FFFFFF">
      <td align="left" width="16%">到货日期:</td>
      <td align="left" width="34%"><%=ST_TmpArray1[0][ i_CountsTemp++]%></td>
      <td align="left" width="13%">合同号:</td>
      <td align="left" width="37%"><%=ST_TmpArray1[0][ i_CountsTemp++]%></td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">采购总量:</td>
      <td align="left" width="34%"><%=ST_TmpArray1[0][ i_CountsTemp++]%></td>
      <td align="left" width="13%">总金额:</td>
      <td align="left" width="37%"><%=ST_TmpArray1[0][ i_CountsTemp++]%></td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">其他说明: </td>
      <td align="left" width="34%"><%=ST_TmpArray1[0][ i_CountsTemp++]%></td>
      <td align="left" width="13%">是否删除:</td>
      <td align="left" width="37%"><%=ST_TmpArray1[0][ i_CountsTemp++]%></td>
    </tr>
  </table>

  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center">
        <font color="#0000FF"><span class="pt9"> </span></font><br>
        <%
        	//Hashtable_Tmp1=ClientTranslate_Translate.getAllColStringHash();
        	Hashtable_Tmp1=ClientTranslate_Translate.getElementColStringHash("servlettradedetail");
      	   session.setAttribute("cmc.ebms.lwf.detail.result", Hashtable_Tmp1);

					DisplayModuleParm TableHeader_Tmp;
					Vector_Tmp1=new Vector();
/*					TableHeader_Tmp=new DisplayModuleParm("单号");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("到货仓库");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("供货商"	);
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("到货日期");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("合同号");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("采购总量" );
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("总金额" );
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("其他说明");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("作废否");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("制单人");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
*/
					TableHeader_Tmp=new DisplayModuleParm("序列号");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("品类号");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("品类名称");
					Vector_Tmp1.add((Object)TableHeader_Tmp);					
					TableHeader_Tmp=new DisplayModuleParm("数量");
					Vector_Tmp1.add((Object)TableHeader_Tmp);				
					TableHeader_Tmp=new DisplayModuleParm("单价");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("价格保护");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("帐期"	);
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("有效期");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
			        DisplayModule Subsection_Tmp1=new DisplayModule(Vector_Tmp1,Hashtable_Tmp1, out);
			        Subsection_Tmp1.setShowCheck(0);
			        Subsection_Tmp1.FirstSection(response);
	        }
        %>
        
<%
if (St_ReviewPage.equals("010201_bridge.jsp")){
	int i_CountsTemp=0;
	String[] ST_TmpArray1=(String[])session.getAttribute("cmc.ebms.lwf.master.result");
%>

  <table width="520" border="0" cellspacing="1" cellpadding="1" class="pt9" align="center">
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">制单人: </td>
      <td align="left" width="34%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
      <td align="left" width="13%">单号:</td>
      <td align="left" width="37%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">到货仓库ID:</td>
      <td align="left" width="34%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
      <td align="left" width="13%">供货商ID:</td>
      <td align="left" width="37%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
    </tr>
    <tr bgcolor="#FFFFFF">
      <td align="left" width="16%">到货日期:</td>
      <td align="left" width="34%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
      <td align="left" width="13%">合同号:</td>
      <td align="left" width="37%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">采购总量:</td>
      <td align="left" width="34%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
      <td align="left" width="13%">总金额:</td>
      <td align="left" width="37%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">其他说明: </td>
      <td align="left" width="34%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
      <td align="left" width="13%">是否删除:</td>
      <td align="left" width="37%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
    </tr>
  </table>

  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center">
        <font color="#0000FF"><span class="pt9"> </span></font><br>
        <%
        	//Hashtable_Tmp1=ClientTranslate_Translate.getAllColStringHash();
        	Hashtable_Tmp1=(Hashtable)session.getAttribute("cmc.ebms.lwf.detail.result");

					DisplayModuleParm TableHeader_Tmp;
					Vector_Tmp1=new Vector();
					if (Hashtable_Tmp1==null) System.out.println("i===null");
					System.out.println("i==="+Hashtable_Tmp1.size());
/*					TableHeader_Tmp=new DisplayModuleParm("单号");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("到货仓库");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("供货商"	);
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("到货日期");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("合同号");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("采购总量" );
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("总金额" );
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("其他说明");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("作废否");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("制单人");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
*/
					TableHeader_Tmp=new DisplayModuleParm("序列号");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("品类号");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("品类名称");
					Vector_Tmp1.add((Object)TableHeader_Tmp);					
					TableHeader_Tmp=new DisplayModuleParm("数量");
					Vector_Tmp1.add((Object)TableHeader_Tmp);				
					TableHeader_Tmp=new DisplayModuleParm("单价");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("价格保护");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("帐期"	);
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("有效期");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
			        DisplayModule Subsection_Tmp1=new DisplayModule(Vector_Tmp1,Hashtable_Tmp1, out);
			        Subsection_Tmp1.setShowCheck(0);
			        Subsection_Tmp1.FirstSection(response);
	        }
        %>
        <br>
        <font color="#0000FF"><span class="pt9">
        <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" class="pt11"  onClick=fNextStep("010201_bridge.jsp")>
        <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick=back("0201.jsp")>        
      </td>
    </tr>
  </table>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>

<%
  session.setAttribute("Hashtable_save", Hashtable_Tmp1);	   
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
<%
session.setAttribute("Submit_Page","010201.jsp");
%>
