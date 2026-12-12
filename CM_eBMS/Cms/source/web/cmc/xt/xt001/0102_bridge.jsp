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
		String ST_stoid = (String)request.getParameter("textfield");           //仓库编号
		String ST_stoname = (String)request.getParameter("textfield2");        //仓库名称
		String ST_stograde = (String)request.getParameter("select");           //级别
		String ST_stolocation = (String)request.getParameter("textfield4");    //地点
		String ST_stoarea = (String)request.getParameter("textfield5");        //所属地区
		String ST_stoatt = (String)request.getParameter("select2");            //仓库属性
		String ST_stobuild = (String)request.getParameter("textfield7");       //建仓时间
		String ST_stotel = (String)request.getParameter("textfield8");         //电话
		String ST_memo = (String)request.getParameter("textfield9");        //备注
			  
		charType charType_charType2=new charType();	  
	  ST_stoname=charType_charType2.UnicodeToGB(ST_stoname);	
		ST_stolocation=charType_charType2.UnicodeToGB(ST_stolocation);	
		ST_stoarea=charType_charType2.UnicodeToGB(ST_stoarea);	
		ST_stoatt=charType_charType2.UnicodeToGB(ST_stoatt);	
		ST_memo=charType_charType2.UnicodeToGB(ST_memo);	

		Vector Vector_new=new Vector();            //this Vector will be add to Hashtable
		Vector_new.add((String)ST_stoid);
		Vector_new.add((String)ST_stoname);
		Vector_new.add((String)ST_stograde);
		Vector_new.add((String)ST_stolocation);
		Vector_new.add((String)ST_stoarea);
		//Vector_new.add((String)ST_stoatt);
		Vector_new.add(ST_stoatt.equals("1")?"总仓":"分仓");
		Vector_new.add((String)ST_stobuild);
		Vector_new.add((String)ST_stotel);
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
              "pers_stoid",
              "pers_name",
              "pers_grade",
              "pers_location",
              "pers_area",
              "pers_property",
              "pers_build",
              "pers_tel",
              "pers_memo"
					    };
				String ST_StrServlet			 = new String("cms/Xt_0102update");//远程SERVLET名称
				String ST_StrServerDTDName = new String("cms/dtd/in_xt0102add.dtd");//上传数据的远程DTD文件名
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
//				if (ST_PreviewPageName.equals(XiTong_Value.getPageName())){
				Vector_Tmp1 = new Vector();
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stoid);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_stoname=charType_charType1.UnicodeToGB(ST_stoname);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stoname);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stograde);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_stolocation=charType_charType1.UnicodeToGB(ST_stolocation);	
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stolocation);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_stoarea=charType_charType1.UnicodeToGB(ST_stoarea);		
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stoarea);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stoatt);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stobuild);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stotel);//Vector_Tmp1复位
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
              "pers_stoid",
              "pers_name",
              "pers_grade",
              "pers_location",
              "pers_area",
              "pers_property",
              "pers_build",
              "pers_tel",
              "pers_memo"
					    };
				String ST_StrServlet			 = new String("cms/Xt_0102add");//远程SERVLET名称
				String ST_StrServerDTDName = new String("cms/dtd/in_xt0102add.dtd");//上传数据的远程DTD文件名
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
//				if (ST_PreviewPageName.equals(XiTong_Value.getPageName())){
				Vector_Tmp1 = new Vector();
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stoid);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_stoname=charType_charType1.UnicodeToGB(ST_stoname);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stoname);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stograde);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_stolocation=charType_charType1.UnicodeToGB(ST_stolocation);	
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stolocation);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				ST_stoarea=charType_charType1.UnicodeToGB(ST_stoarea);		
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stoarea);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stoatt);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stobuild);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_stotel);//Vector_Tmp1复位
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
	turnto("010102.jsp");
</script>
