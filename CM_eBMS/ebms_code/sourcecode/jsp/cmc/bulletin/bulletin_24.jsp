<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：		格式：有关如何做前端的实例
Designed：		深圳润迅信息技术有限公司eBMS项目组
Parameter：	  无
Author：			章桂华
Updated：		
Date：				2002-7-20
Remark:			
-->
<%@ include file="../../commom.inc"%>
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
	charType charType_charType1=new charType();
 	String strOpening = charType_charType1.UnicodeToGB(request.getParameter("hidden_one_open"));
	String strBDate = charType_charType1.UnicodeToGB(request.getParameter("hidden_one_b_date"));
 	String strSubject = charType_charType1.UnicodeToGB(request.getParameter("hidden_one_subject"));
 	String strContent = charType_charType1.UnicodeToGB(request.getParameter("hidden_one_content"));
  String strAllContents =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_contents"));
  String strAllSenders =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_senders"));
  String strAllBDate =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_b_date"));
  String strAllOpens =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_open"));
  String strAllSubject =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_subject"));
%>

<%
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"subject",
											"sender",
											"b_open",
											"content"
									    };

 	String[] ST_StrInXMLConditions={ //上传的要修改的数据的DTD条件
											"b_date",
											"subject",
											"sender"
									    };

	String ST_StrServlet			 = new String("Bul_0202");//远程SERVLET名称
	String ST_StrServerDTDName = new String("dtd/in_bu2_2.dtd");//上传数据的远程DTD文件名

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
	if (St_ReviewPage.equals("bulletin_23.jsp")) {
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
	  String  ST_Title=charType_charType1.UnicodeToGB(request.getParameter("title"));
	  String  ST_Context=charType_charType1.UnicodeToGB(request.getParameter("CommitContext"));  
	  String  ST_Opening=charType_charType1.UnicodeToGB(request.getParameter("opening"));
		String  ST_UserName=XiTong_Value.getDTDNameValue();
		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_Title);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_UserName);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],ST_Opening);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[3],ST_Context);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
		Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	
		
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLConditions[0],charType_charType1.UnicodeToGB(request.getParameter("hidden_one_b_date")));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLConditions[1],charType_charType1.UnicodeToGB(request.getParameter("hidden_one_subject")));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLConditions[2],ST_UserName);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
		Vector_XmlDTDElementName.add("clientcondition");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	
		
		ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
		ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
		ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
		ClientTranslate_Translate.setServletFileName(ST_StrServlet);
		ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
		ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
		ClientTranslate_Translate.TranslateData();
		i_ErrorNo=ClientTranslate_Translate.getErrorNo();
		}
%>

<html>
<head>
<title>布告栏查询结果</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../ebms.css"></head>
<script language="javascript" src="../../quickey.js"></script>
<script language="javascript" src="../../enter.js"></script>
<script language="javascript" src="../../zth3.js"></script>
<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<form name="form1" method="post" action="">
	<p>&nbsp;</p>
	<p>&nbsp;</p>
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF">
<%
	if (i_ErrorNo==0){
%>
      消 息 提 交 成 功 提 示 信 息
<%
}
%>
      </font></b></font> <br>
        <font color="#0000FF"><span class="pt9"> </span></font><br>
<div align='center'>
<%
if (i_ErrorNo==0){
%>
		<input type='button' name='b_exit' onfocus=clickbutton(this) class='pt9' value='返回(F12)' Onclick='press_return("bulletin_1.jsp")'>
<%
}
%>

</div>
			<input type='hidden' name='Hidden_Check' value=''>
			<input type='hidden' name='Hidden_Button' value=''>
			<input type='hidden' name='hidden_all_subject' value='<%=strAllSubject%>'>
			<input type='hidden' name='hidden_all_open' value='<%=strAllOpens%>'>
			<input type='hidden' name='hidden_all_contents' value='<%=strAllContents%>'>
			<input type='hidden' name='hidden_all_senders' value='<%=strAllSenders%>'>
			<input type='hidden' name='hidden_one_open' value='<%=strOpening%>'>
			<input type='hidden' name='hidden_one_content' value='<%=strContent%>'>
			<input type='hidden' name='hidden_one_subject' value='<%=strSubject%>'>
			<input type='hidden' name='hidden_one_b_date' value='<%=strBDate%>'>

      </td>
    </tr>
  </table>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
	if (i_ErrorNo!=0){
%>	
	<script language="javascript">
		alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
		form1.action="<%=St_ReviewPage%>";
		form1.submit();
	</script>
<%
	}
%>
