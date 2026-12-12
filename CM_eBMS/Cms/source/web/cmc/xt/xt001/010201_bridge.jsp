<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="../../../commom.inc"%>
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
    String ST_transite = (String)request.getParameter("textfield");            //门店编号
    String ST_sitename = (String)request.getParameter("textfield2");           //门店名称
	  String ST_sitegrade = (String)request.getParameter("select");              //级别
	  String ST_sitelocation = (String)request.getParameter("textfield4");       //地点
	  String ST_sitearea = (String)request.getParameter("textfield5");           //所属地区
	  String ST_tel = (String)request.getParameter("textfield6");                //电话
	  String ST_monitorid = (String)request.getParameter("textfield7");          //店长工号
	  String ST_siteatt = (String)request.getParameter("select2");               //门店属性
	  String ST_sitebuild = (String)request.getParameter("textfield10");         //建店时间
	  String ST_sitepeople = (String)request.getParameter("textfield11");        //员工数
	  String ST_memo = (String)request.getParameter("textfield13");              //备注

		charType charType_charType2=new charType();	  
		ST_sitename=charType_charType2.UnicodeToGB(ST_sitename);	
		ST_sitegrade=charType_charType2.UnicodeToGB(ST_sitegrade);	
		ST_sitelocation=charType_charType2.UnicodeToGB(ST_sitelocation);	
		ST_sitearea=charType_charType2.UnicodeToGB(ST_sitearea);	
		ST_memo=charType_charType2.UnicodeToGB(ST_memo);	

	  Vector Vector_new=new Vector();            //this Vector will be add to Hashtable
	  Vector_new.add((String)ST_transite);
	  Vector_new.add((String)ST_sitename);
	  Vector_new.add((String)ST_sitegrade);
	  Vector_new.add((String)ST_sitelocation);
	  Vector_new.add((String)ST_sitearea);
	  Vector_new.add((String)ST_tel);
	  Vector_new.add((String)ST_monitorid);
	  Vector_new.add(ST_siteatt.equals("1")?"自营":"加盟");
	  Vector_new.add((String)ST_sitebuild);
	  Vector_new.add((String)ST_sitepeople);
	  Vector_new.add((String)ST_memo);
	  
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
               "pers_siteid",
               "pers_name",
               "pers_grade",
               "pers_location",
               "pers_area",
               "pers_tel",
               "pers_leaderid",
               "pers_property",
               "pers_build",
               "pers_staff",
               "pers_memo"
					    };
				String ST_StrServlet			 = new String("cms/Xt_010201update");//远程SERVLET名称
				String ST_StrServerDTDName = new String("cms/dtd/in_xt010201add.dtd");//上传数据的远程DTD文件名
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
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_transite);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_sitename=charType_charType1.UnicodeToGB(ST_sitename);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_sitename);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_sitegrade);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_sitelocation=charType_charType1.UnicodeToGB(ST_sitelocation);	
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_sitelocation);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_sitearea=charType_charType1.UnicodeToGB(ST_sitearea);		
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_sitearea);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_tel);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_monitorid);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_siteatt);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_sitebuild);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_sitepeople);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);				
				ST_memo=charType_charType1.UnicodeToGB(ST_memo);			
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_memo);//Vector_Tmp1复位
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
				   VectorOprate_Tmp1.update(i_rowid,Vector_new);
		   }
		}
		else{			//增加操作
//begin combine element to Hashtable and Vector to translate to Servlet using ClientTranslate		
				String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
               "pers_siteid",
               "pers_name",
               "pers_grade",
               "pers_location",
               "pers_area",
               "pers_tel",
               "pers_leaderid",
               "pers_property",
               "pers_build",
               "pers_staff",
               "pers_memo"
					    };
				String ST_StrServlet			 = new String("cms/Xt_010201add");//远程SERVLET名称
				String ST_StrServerDTDName = new String("cms/dtd/in_xt010201add.dtd");//上传数据的远程DTD文件名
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
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_transite);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_sitename=charType_charType1.UnicodeToGB(ST_sitename);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_sitename);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_sitegrade);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_sitelocation=charType_charType1.UnicodeToGB(ST_sitelocation);	
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_sitelocation);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_sitearea=charType_charType1.UnicodeToGB(ST_sitearea);		
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_sitearea);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_tel);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_monitorid);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_siteatt);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_sitebuild);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_sitepeople);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);				
				ST_memo=charType_charType1.UnicodeToGB(ST_memo);			
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_memo);//Vector_Tmp1复位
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
				  VectorOprate_Tmp1.add(Vector_new,false);
		  }
	 }
}

%>	
<script language="javascript">
	turnto("01020102.jsp");
</script>
