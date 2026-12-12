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
    
</form>
<%
if ("POST".equals(request.getMethod())){
		String ST_roleid = (String)request.getParameter("textfield");           //role id
		String ST_toproleid = (String)request.getParameter("textfield1");       //top role id
		String ST_rolename = (String)request.getParameter("textfield2");        //role name
		String ST_rolememo = (String)request.getParameter("textfield3");        //role memo
		String ST_rolegrade = (String)request.getParameter("textfield4");       //role grade
		String ST_roleres = (String)request.getParameter("textfield5");         //role restrice
 
 		charType charType_charType2=new charType();
		ST_rolename=charType_charType2.UnicodeToGB(ST_rolename);				
		ST_rolememo=charType_charType2.UnicodeToGB(ST_rolememo);				

		Vector Vector_new=new Vector();            //this Vector will be add to Hashtable
		Vector_new.add((String)ST_roleid);
		Vector_new.add((String)ST_toproleid);
		Vector_new.add((String)ST_rolename);
		Vector_new.add((String)ST_rolememo);
		Vector_new.add((String)ST_rolegrade);
		Vector_new.add((String)ST_roleres);

		if ("update".equals(request.getParameter("Hidden_Button"))){        //修改操作
		   String ST_Rowid=(String)request.getParameter("Hidden_Check");
	     int i,count=0,i_location;
	     Integer Int_count=new Integer(count);
	     i=ST_Rowid.indexOf("||",0);
	     ST_Rowid=ST_Rowid.substring(0,i);
	      
		   Integer Int_Rowid=new Integer(ST_Rowid);
		   int i_rowid=Int_Rowid.intValue();
//begin combine element to Hashtable and Vector to translate to Servlet using ClientTranslate		
				String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
              "pers_roleid",
              "pers_topid",
              "pers_rolename",
              "pers_roledesc",
              "pers_rolegrade",
              "pers_rolerest"
					    };

				String ST_StrServlet			 = new String("cms/Xt4_0103update");//远程SERVLET名称
				String ST_StrServerDTDName = new String("cms/dtd/in4_xt0103add.dtd");//上传数据的远程DTD文件名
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
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_roleid);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_toproleid);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_rolename=charType_charType1.UnicodeToGB(ST_rolename);				
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_rolename);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_rolememo=charType_charType1.UnicodeToGB(ST_rolememo);	
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_rolememo);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_rolegrade);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_roleres);//Vector_Tmp1复位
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
//end of combine
			 else{
				   VectorOprate VectorOprate_Tmp1=new VectorOprate(request);

				   //find the detial string from session and put the string to the new Vector
				   Hashtable Hashtable_old=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
				   String ST_detail=new String("");
				   if (Hashtable_old==null){
				     	ST_detail="";
				     	Vector_new.add(ST_detail);
					 }
					 else{
					    Vector Vector_detail=new Vector();
					    Vector_detail=(Vector)Hashtable_old.get(new Integer(6));
					 		ST_detail=(String)Vector_detail.elementAt(i_rowid);
					 		Vector_new.add(ST_detail);
					 }
				   
				   VectorOprate_Tmp1.update(i_rowid,Vector_new);
		   }
		}
		else{			//增加操作
//begin combine element to Hashtable and Vector to translate to Servlet using ClientTranslate		
				String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
              "pers_roleid",
              "pers_topid",
              "pers_rolename",
              "pers_roledesc",
              "pers_rolegrade",
              "pers_rolerest"
					    };
				String ST_StrServlet			 = new String("cms/Xt4_0103add");//远程SERVLET名称
				String ST_StrServerDTDName = new String("cms/dtd/in4_xt0103add.dtd");//上传数据的远程DTD文件名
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
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_roleid);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_toproleid);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_rolename=charType_charType1.UnicodeToGB(ST_rolename);				
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_rolename);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_rolememo=charType_charType1.UnicodeToGB(ST_rolememo);	
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_rolememo);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_rolegrade);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_roleres);//Vector_Tmp1复位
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
//end of combine
				else{
					  VectorOprate VectorOprate_Tmp1=new VectorOprate(request);
					  Vector_new.add("");
					  VectorOprate_Tmp1.add(Vector_new,false);
			  }
		}
}
%>	
<script language="javascript">
	turnto("0101.jsp");
</script>