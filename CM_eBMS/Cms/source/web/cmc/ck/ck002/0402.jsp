<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		李富雄
Updated：		
Date：			2001-03-28
-->

<%@ page language="java" contentType="text/html; charset=gb2312" %>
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


<form name="form2" method="post" action="">
		<input type='hidden' name='form_hidden' value=''>
</form>

<script language="javascript">
 function turnto(str1){
	form2.action=str1;
	form2.submit();
}
</script>

<%
  String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
																    };

  String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"sto_no",
											"moveoutname	",
											"moveinname",
											"username",
											"trandate",
											"movememo"
											};

	String ST_StrServlet			 = new String("cms/Ck_ck002_0401_01");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_ck002_0401_01.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
    Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();

	String ST_DtdElementName="";
	Vector Vector_temp = new Vector();
	Hashtable Hashtable_table = new Hashtable();
	String[][] ST_ArrayTable=new String[1][1];
	
	String  ST_QueryName=new String("");
	String  ST_QueryCon=new String("");
	String  ST_QueryValue=new String("");	
%>

<%
	//以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("0401.jsp") || St_ReviewPage.equals("040201.jsp") || St_ReviewPage.equals("0402.jsp")) {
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
		
		if (St_ReviewPage.equals("0401.jsp"))
		{ 
			 ST_QueryName=(String)request.getParameter("select1");
			 ST_QueryCon=(String)request.getParameter("select2");
			 ST_QueryValue=(String)request.getParameter("select3");
			 session.setAttribute("cm.ebms.cmc.albert.select1", ST_QueryName);
			 session.setAttribute("cm.ebms.cmc.albert.select2", ST_QueryCon);
			 session.setAttribute("cm.ebms.cmc.albert.select3", ST_QueryValue);
		}
		if (St_ReviewPage.equals("040201.jsp") || St_ReviewPage.equals("0402.jsp") )
		{ 
			 ST_QueryName=(String)session.getAttribute("cm.ebms.cmc.albert.select1");
			 ST_QueryCon=(String)session.getAttribute("cm.ebms.cmc.albert.select2");
			 ST_QueryValue=(String)session.getAttribute("cm.ebms.cmc.albert.select3");
		}		
	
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
		turnto("0401.jsp");
	</script>				
<%
			return;
		}
	}
%>

<%
	if ("POST".equals(request.getMethod())){
				ST_DtdElementName="servlettrade";
				ST_ArrayTable=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
				Hashtable_table = InvertFun.ArrayToHash(ST_ArrayTable);
				session.setAttribute("cm.ebms.cmc.printdetail", Hashtable_table);
}
   %>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>


<body bgcolor="#FFFFFF" class="bgpicture"  topmargin="0"  onload="foc()">
<form name="form1" method="post" action="" >
<table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" height=40><td class="pt11blue">调拨单查询作废 </td></tr>
</table>

<%
	    SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
		SplitDisplay_Tmp1.setHashtable(ST_ArrayTable);

//	if ("POST".equals(request.getMethod()))
//	{
//	   if (St_ReviewPage.equals("0301.jsp") || St_ReviewPage.equals("030201.jsp") )
//	  {
//			ST_DtdElementName="servlettrade";
//			String[][] ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
//		  Hashtable Hashtable_head = InvertFun.ArrayToHash(ST_ArrayHead);
//		  session.setAttribute("cm.ebms.cmc.TableValue01", Hashtable_head);			
//	   }
//	}
		
		Vector_temp = new Vector();
		Vector_temp.add("调拨单号");
		Vector_temp.add("调出店面");
		Vector_temp.add("调入店面");
		Vector_temp.add("制表人");
		Vector_temp.add("调拨日期");
		Vector_temp.add("备注");		

   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");

   Vector Vector_Position=new Vector();
//   Vector_Position.add(new Integer(4));
//   Vector_Position.add(new Integer(5));
   SplitDisplay_Tmp1.setInputButton(Vector_Position);

   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);
   SplitDisplay_Tmp1.setRowPerPage(500);
   SplitDisplay_Tmp1.setShowButton(-1);

//   SplitDisplay_Tmp1.setDeletePage("0102detail_bridge.jsp");
//   SplitDisplay_Tmp1.setAddPage("0102detail_bridge.jsp");
//   SplitDisplay_Tmp1.setUpdatePage("0102detail_bridge.jsp");
//   SplitDisplay_Tmp1.setReturnPage("0302_bridge.jsp");
//   SplitDisplay_Tmp1.setScrollPage("0302.jsp");

   //以上display的显示做准备
   SplitDisplay_Tmp1.Display();

%>

<table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" height=40>
	<td>
     <input type="button" name="b_submit" value="选择作废(F2)" OnFocus=clickbutton(this) OnClick=submitform2("040201.jsp") class="pt11"  >
     <input type="button" name="b_back" value="返回(Alt+R)"   OnFocus=clickbutton(this) OnClick=href("index.jsp") class="pt11">          
	</td>
  </tr>
</table>
 
		<input type='hidden' name='Hidden_Check' value=''>
		<input type='hidden' name='Hidden_Button' value=''>
		<input type='hidden' name='Hidden_Select_Name' value=''>
   
</form>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
