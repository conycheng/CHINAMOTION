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
%>


<%
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
										"stoc_no"             ,					//单号:
										"stor_id"             ,         //到货仓库:
										"supply_id"           ,         //供货商:
										"stoc_date"           ,         //到货日期:
										"contract_id"         ,         //合同号:
										"stoc_goods_num"      ,         //采购总量:
										"stoc_goods_amount"   ,         //总金额:
										"mark"								,         //其他说明:
										"sale_type"	  									//商品销售类型
									    };


 	String[] ST_StrInXMLFiledDataDetails={ //上传的明晰数据的DTD文档格式
										"class_id"					,						//品类号
										"class_id_name"     ,           //品类Name
										"quantity"            ,         // 数量
										"sin_price"           ,         // 单价
										"protect_price"       ,         // 价格保护
										"account_date"        ,         // 帐期
										"validdate"                     //有效期
									    };

	String ST_StrServlet			 = new String("Cg_001_010101");//远程SERVLET名称
	String ST_StrServerDTDName = new String("dtd/in_cg001_010101.dtd");//上传数据的远程DTD文件名
	//String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
   Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
%>
<%
	AprilDisplay AprilDisplay_tmp = new AprilDisplay();
	AprilDisplay_tmp.Show_Turnto(response, out);
%>
<%
	//以下代码请大家照抄
	//SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	//XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("010101.jsp")) {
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

	   Vector Vector_Master=(Vector)session.getAttribute("overall");
		int i_Counts1=0;
		//再添加一条记录到HASH表
		
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		for (i_Counts1=0;i_Counts1<ST_StrInXMLFiledDatas.length;i_Counts1++){
			XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_Counts1],(String)Vector_Master.elementAt(i_Counts1));
			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		}
		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
		Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

	   Hashtable Hashtable_Detail=(Hashtable)session.getAttribute("Hashtable_save");
	   Hashtable_Detail=Translation.Hashtable_ColToRow(Hashtable_Detail);
	   String[][] ST_ArrayStr1=InvertFun.HashToArray(Hashtable_Detail);
System.out.println("	   ST_ArrayStr1.length == " + ST_ArrayStr1.length);
	   for (int i=0;i<ST_ArrayStr1.length;i++){
	   		Vector_Tmp1=new Vector();//Vector_Tmp1复位
	   		for (i_Counts1=0;i_Counts1<ST_ArrayStr1[i].length;i_Counts1++){
	   			XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDataDetails[i_Counts1],ST_ArrayStr1[i][i_Counts1]);
				Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
	   			}
			IN_Count=new Integer(IN_Count.intValue()+1);
			Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
			Vector_XmlDTDElementName.add("clienttradedetail");		//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
	   		}
System.out.println("	 End .........   ");	   		
		ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
		ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
		ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
		ClientTranslate_Translate.setServletFileName(ST_StrServlet);
		ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
		ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
		ClientTranslate_Translate.TranslateData();
		i_ErrorNo=ClientTranslate_Translate.getErrorNo();
		System.out.println("i_ErrorNo is "+i_ErrorNo);
		if (i_ErrorNo!=0){
%>

	<script language="javascript">
		alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
	</script>
	<script language="javascript">
		turnto("010101.jsp");
	</script>
<%
	  SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	  SystemOprate_Tmp1.ResetSystemParameter();
    session.setAttribute("Submit_Page","010102.jsp");
		return;
		}
	}
%>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript" src="../../../zth2.js"></script>

<form name="form1" method="post">
<table width="520" border="0" cellspacing="0" cellpadding="0">
  <input type="hidden" name="QUERY_VALUE" value=<%=request.getParameter("QUERY_VALUE")%>>
<tr align="center">
<td align="center">
  <input type="button" onFocus=clickbutton(this) name="b_next" value="打印(F9)"  onClick=submitform("0301.jsp") class="pt11">
  <input type="button" onFocus=clickbutton(this) name="b_back" value="返回(Alt+R)"   onClick=href("0100.jsp") class="pt11">
</td>
</tr>
</table>
</form>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
	session.setAttribute("Submit_Page","010102.jsp");
%>
<script language="javascript">
    alert("记录保存成功!")
</script>
