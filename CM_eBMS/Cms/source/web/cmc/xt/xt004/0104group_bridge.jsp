<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<%@ page contentType="text/html; charset=gb2312" %>

<%@
		page import="client.cm.ebms.cmc.share.*"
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
<form name="form1" method="post">
    <input type="hidden" name="Hidden_Button" value="<%=(String)request.getParameter("Hidden_Button")%>">
    <input type="hidden" name="Hidden_Roleid" value="<%=(String)request.getParameter("Hidden_Roleid")%>">
    <input type="hidden" name="Hidden_Rolename" value="<%=(String)request.getParameter("Hidden_Rolename")%>">
    <input type="hidden" name="Hidden_Groupid" value="<%=(String)request.getParameter("select")%>">
</form>
<%
if ("POST".equals(request.getMethod())){
		String ST_group = (String)request.getParameter("select");       		 //功能组
		String ST_func = (String)request.getParameter("select2");       		 //功能编号

		String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
												"query_name",
												"query_condition",
												"query_value"
										    };
		String ST_StrServlet			 = new String("cms/Xt4_0104func");//远程SERVLET名称
		String ST_StrServerDTDName = new String("cms/dtd/in_xt0101.dtd");//上传数据的远程DTD文件名
		Integer IN_Count=new Integer(0);
		int i_ErrorNo=-1;
		ClientTranslate ClientTranslate_Translate=new ClientTranslate();
		Vector Vector_Tmp1=new Vector();
		Hashtable Hashtable_Tmp1=new Hashtable();
		Vector Vector_XmlDTDElementName=new Vector();
		XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();

		//以下代码请大家照抄
		SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
		XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();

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
	  String  ST_QueryName=ST_group;
	  String  ST_QueryCon="bbb";
	  String  ST_QueryValue="ccc";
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
					javascript:history.go(-2);
				</script>
<%
		}
		else{
				String ST_DtdElementName=new String("servlettrade");
				String[][] ST_Arrayfunc=new String[1][1];
	      ST_Arrayfunc=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
	      Vector Vector_func=new Vector();
	      for (int i_func=0;i_func<ST_Arrayfunc.length;i_func++){
	      		String ST_temp=ST_Arrayfunc[i_func][0];

	          Vector_func.add(ST_temp);
	      }
	      if (Vector_func.size()<=0) Vector_func.add("");
	      session.setAttribute("cm.ebms.cmc.Function_list",Vector_func);
	  }
}

%>
<script language="javascript">
	turnto("0104.jsp");
</script>
