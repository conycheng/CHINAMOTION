<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="../../../commom.inc"%>
<%@ page contentType="text/html; charset=gb2312" %>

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

<script language="javascript">
function turnto(a){
	form1.action=a;
	form1.submit();
}
</script>
<form name="form1" method="post">
    
</form>
<%
if ("POST".equals(request.getMethod())){
		String ST_old = (String)request.getParameter("textfield");           //原密码
		String ST_new1 = (String)request.getParameter("textfield2");         //新密码
		String ST_new2 = (String)request.getParameter("textfield3");         //现次录入的新密码
		
		if (ST_old==null) ST_old="";
		charType charType_charType2=new charType();	  
	  ST_old=charType_charType2.UnicodeToGB(ST_old);	
		ST_new1=charType_charType2.UnicodeToGB(ST_new1);	
		ST_new2=charType_charType2.UnicodeToGB(ST_new2);	

		if (!ST_new1.equals(ST_new2)){
%>
			<script language="javascript">
			   alert("第一次输入的新密码与第二次输入的新密码不符!");
			   javascript:history.back();
  		</script>
<%
		}

		String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
					"pers_user",
          "pers_old",
          "pers_new"
			    };

		String ST_StrServlet			 = new String("cms/Xt_0110");//远程SERVLET名称
		String ST_StrServerDTDName = new String("cms/dtd/in_xt0110.dtd");//上传数据的远程DTD文件名

		String ST_ReviewPage;
		String ST_User=new String("");
		Integer IN_Count=new Integer(0);
		int i_ErrorNo=-1,i_count;
		ClientTranslate ClientTranslate_Translate=new ClientTranslate();
	  Vector Vector_Tmp1=new Vector();
		Hashtable Hashtable_Tmp1=new Hashtable();
		Vector Vector_XmlDTDElementName=new Vector();
		XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();

		//以下代码请大家照抄
		//SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
		//XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
		//ST_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
		ST_User=XiTong_Value.getDTDNameValue(); //用户名
				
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

		i_count=0;
		Vector_Tmp1 = new Vector();
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_User);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_old);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);
		if (ST_new1==null) ST_new1="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_new1);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);

		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
		Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	

		ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
				System.out.println("XiTong_Value.getHttpClient()="+XiTong_Value.getHttpClient());
		ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
				System.out.println("XiTong_Value.getHttpServer()="+XiTong_Value.getHttpServer());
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
				javascript:history.back();
			</script>
<%
		}
		else{
			XiTong_Value.setDTDPasswdValue(ST_new1);
			SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
			SystemOprate_Tmp1.ResetSystemParameter();
%>
			<script language="javascript">
				alert("恭喜,更改密码成功!");
				turnto("index.jsp");
			</script>		
<%		
		}
}

%>	

