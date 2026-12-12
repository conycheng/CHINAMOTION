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
    String ST_attrid = (String)request.getParameter("textfield");           //分销商编号
    String ST_attrgrade = (String)request.getParameter("select");           //级别
	  String ST_attrname = (String)request.getParameter("textfield3");        //名称
	  String ST_attradd = (String)request.getParameter("textfield4");         //地址
	  String ST_attrrepresent = (String)request.getParameter("textfield5");   //法人代表
	  String ST_contact = (String)request.getParameter("textfield6");         //联系人
	  String ST_tel = (String)request.getParameter("textfield7");             //联系电话
	  String ST_memo = (String)request.getParameter("textfield8");            //备注

		charType charType_charType2=new charType();	  
	  ST_attrgrade=charType_charType2.UnicodeToGB(ST_attrgrade);	
		ST_attrname=charType_charType2.UnicodeToGB(ST_attrname);	
		ST_attradd=charType_charType2.UnicodeToGB(ST_attradd);	
		ST_attrrepresent=charType_charType2.UnicodeToGB(ST_attrrepresent);	
		ST_contact=charType_charType2.UnicodeToGB(ST_contact);	
		ST_memo=charType_charType2.UnicodeToGB(ST_memo);
		
	  Vector Vector_new=new Vector();            //this Vector will be add to Hashtable
	  Vector_new.add((String)ST_attrid);
	  Vector_new.add((String)ST_attrgrade);
	  Vector_new.add((String)ST_attrname);
	  Vector_new.add((String)ST_attradd);
	  Vector_new.add((String)ST_attrrepresent);
	  Vector_new.add((String)ST_contact);
	  Vector_new.add((String)ST_tel);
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
              "pers_id",
              "pers_grade",
              "pers_name",
              "pers_address",
              "pers_represent",
              "pers_contact",
              "pers_tel",
              "pers_memo"
					    };
				String ST_StrServlet			 = new String("cms/Xt_0104update");//远程SERVLET名称
				String ST_StrServerDTDName = new String("cms/dtd/in_xt0104add.dtd");//上传数据的远程DTD文件名
				String St_ReviewPage;
				Integer IN_Count=new Integer(0);
				int i_ErrorNo=-1,i_count;
				ClientTranslate ClientTranslate_Translate=new ClientTranslate();
			  Vector Vector_Tmp1=new Vector();
				Hashtable Hashtable_Tmp1=new Hashtable();
				Vector Vector_XmlDTDElementName=new Vector();
				XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
//				String ST_PreviewPageName="0102.jsp";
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
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_attrid);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_attrgrade);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);         
				ST_attrname=charType_charType1.UnicodeToGB(ST_attrname);	
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_attrname);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_attradd=charType_charType1.UnicodeToGB(ST_attradd);	
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_attradd);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_attrrepresent=charType_charType1.UnicodeToGB(ST_attrrepresent);		
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_attrrepresent);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_contact=charType_charType1.UnicodeToGB(ST_contact);						
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_contact);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_tel);//Vector_Tmp1复位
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
              "pers_id",
              "pers_grade",
              "pers_name",
              "pers_address",
              "pers_represent",
              "pers_contact",
              "pers_tel",
              "pers_memo"
					    };
				String ST_StrServlet			 = new String("cms/Xt_0104add");//远程SERVLET名称
				String ST_StrServerDTDName = new String("cms/dtd/in_xt0104add.dtd");//上传数据的远程DTD文件名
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
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_attrid);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_attrgrade);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);         
				ST_attrname=charType_charType1.UnicodeToGB(ST_attrname);	
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_attrname);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_attradd=charType_charType1.UnicodeToGB(ST_attradd);	
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_attradd);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_attrrepresent=charType_charType1.UnicodeToGB(ST_attrrepresent);		
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_attrrepresent);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_contact=charType_charType1.UnicodeToGB(ST_contact);						
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_contact);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_tel);//Vector_Tmp1复位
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
	turnto("010402.jsp");
</script>
