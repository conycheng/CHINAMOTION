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
		<input type="hidden" name="Hidden_Roleid" value="<%=(String)request.getParameter("Hidden_Roleid")%>">
		<input type="hidden" name="Hidden_Rolename" value="<%=(String)request.getParameter("Hidden_Rolename")%>">
</form>
<%
if ("POST".equals(request.getMethod())){
		String ST_group = (String)request.getParameter("select");       		 //功能组
		String ST_func = (String)request.getParameter("select2");       		 //功能编码
		String ST_desc = (String)request.getParameter("textfield");     		 //功能描述
		String ST_grade = (String)request.getParameter("textfield2");    		 //级别
		String ST_roleid = (String)request.getParameter("Hidden_Roleid");    //角色ID

		charType charType_charType2=new charType();	  
		ST_group=charType_charType2.UnicodeToGB(ST_group);	
		ST_func=charType_charType2.UnicodeToGB(ST_func);	
		ST_desc=charType_charType2.UnicodeToGB(ST_desc);	

		Vector Vector_new=new Vector();            //this Vector will be add to Hashtable
		Vector_new.add((String)ST_func);
		Vector_new.add((String)ST_group);
		Vector_new.add((String)ST_desc);
		Vector_new.add((String)ST_grade);

		if ("add".equals(request.getParameter("Hidden_Button"))){        //修改操作
				String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
              "pers_funcid",
              "pers_funcgroup",
              "pers_funcdesc",
              "pers_funcgrade",
              "pers_roleid"
					    };
				String ST_StrServlet			 = new String("cms/Xt4_0104add");//远程SERVLET名称
				String ST_StrServerDTDName = new String("cms/dtd/in4_xt0104add.dtd");//上传数据的远程DTD文件名
				String St_ReviewPage;
				Integer IN_Count=new Integer(0);
				int i_ErrorNo=-1,i_count;
				ClientTranslate ClientTranslate_Translate=new ClientTranslate();
			  Vector Vector_Tmp1=new Vector();
				Hashtable Hashtable_Tmp1=new Hashtable();
				Vector Vector_XmlDTDElementName=new Vector();
				XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
			  charType charType_charType1=new charType();

				//以下代码请大家照抄
				SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
				XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
				St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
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
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_func);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_group);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_desc=charType_charType1.UnicodeToGB(ST_desc);				
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_desc);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_grade);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_roleid);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);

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
							javascript:history.back();
						</script>
<%
				}
				else{
					  VectorOprate VectorOprate_Tmp1=new VectorOprate(request);
					  VectorOprate_Tmp1.add(Vector_new,false);
			  }
		}

		session.removeAttribute("cm.ebms.cmc.Function_group");
		session.removeAttribute("cm.ebms.cmc.Function_list");
		session.removeAttribute("cm.ebms.cmc.Function_desc");
}
%>	
<script language="javascript">
	turnto("0102.jsp");
</script>
