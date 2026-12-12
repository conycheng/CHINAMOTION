<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="../../../commom.inc"%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	JDK1.3,weblogic5.1
Author：		钟学明
Updated：		
Date：			2001-3-29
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

<script language="javascript">
function turnto(a){
	form1.action=a;
	form1.submit();
}
</script>
<form name="form1" method="post" action="">

</form>
<%

String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
										"query_name",
										"query_condition",
										"query_value"
								    };
String ST_StrServlet			 = new String("cms/Xt_0201");//远程SERVLET名称
String ST_StrServerDTDName = new String("cms/dtd/in_xt0101.dtd");//上传数据的远程DTD文件名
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
  String  ST_QueryName=request.getParameter("select3");  
  charType charType_charType1=new charType();
  ST_QueryName=charType_charType1.UnicodeToGB(ST_QueryName);
  String  ST_QueryCon=request.getParameter("select2");  
  String  ST_QueryValue=request.getParameter("textfield");
  ST_QueryValue=charType_charType1.UnicodeToGB(ST_QueryValue);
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
		turnto("0201.jsp");
	</script>
<%
	}
	else{
		//Hashtable_Tmp1=ClientTranslate_Translate.getElementColStringHash("servlettrade");
		Hashtable_Tmp1=ClientTranslate_Translate.getAllColStringHash();
		
		Vector V_dis=new Vector();
		Vector V_disnew=new Vector();
		Vector V_rep=new Vector();
		Hashtable Hashtable_Tmp2=new Hashtable();
		String ST_disp;
		V_dis=(Vector)Hashtable_Tmp1.get(new Integer(7));
		if (V_dis.size()>0){
			for (int y=0;y<V_dis.size();y++){
				ST_disp=new String("");
				ST_disp=(String)V_dis.elementAt(y);
				ST_disp=(ST_disp.equals("1"))?"自营":"加盟";
				V_disnew.add(ST_disp);
			}
			
			for (int z=0;z<Hashtable_Tmp1.size();z++){
		  	V_rep=new Vector();
				if (z==7) V_rep=V_disnew;
				else V_rep=(Vector)Hashtable_Tmp1.get(new Integer(z));
				Hashtable_Tmp2.put(new Integer(z),V_rep);
			}
		}

		SplitDisplay SplitDisplay_temp=new SplitDisplay(request,response,out);
		SplitDisplay_temp.setHashtable(Hashtable_Tmp2,false);
	}
}
%>
	<script language="javascript">
		turnto("01020102.jsp");
	</script>


