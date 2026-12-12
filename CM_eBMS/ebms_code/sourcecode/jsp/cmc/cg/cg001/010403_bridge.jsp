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

<%
	AprilDisplay AprilDisplay_010403bridge = new AprilDisplay();
	AprilDisplay_010403bridge.Show_Turnto(response, out);
%>

<form name="form1" method="post">
</form>
<%
if ("POST".equals(request.getMethod())){
		String ST_01 = (String)charType.UnicodeToGB(request.getParameter("dan_hao"));          //单号
		String ST_02 = (String)charType.UnicodeToGB(request.getParameter("detail_sn"));          //明细序号		
		String ST_11 = (String)charType.UnicodeToGB(request.getParameter("class_id"));        //品类号
		String ST_12 = (String)charType.UnicodeToGB(request.getParameter("quantity"));        //数量
		String ST_13 = (String)charType.UnicodeToGB(request.getParameter("sin_price"));        //单价
		String ST_14 = (String)charType.UnicodeToGB(request.getParameter("protect_price"));        //价格保护
		String ST_15 = (String)charType.UnicodeToGB(request.getParameter("account_date"));        //帐期
		String ST_16 = (String)charType.UnicodeToGB(request.getParameter("validdate"));        //有效期

		if (ST_01==null) { ST_01 = new String(""); }
		if (ST_02==null) { ST_02 = new String(""); }
		if (ST_11==null) { ST_11 = new String(""); }
		if (ST_12==null) { ST_12 = new String(""); }				
		if (ST_13==null) { ST_13 = new String(""); }				
		if (ST_14==null) { ST_14 = new String(""); }
		if (ST_15==null) { ST_15 = new String(""); }
		if (ST_16==null) { ST_16 = new String(""); }	
	  		
		Vector Vector_new=new Vector();            //this Vector will be add to Hashtable
		Vector_new.add((String)ST_01);
		Vector_new.add((String)ST_02);
		Vector_new.add((String)ST_11);
		Vector_new.add((String)ST_12);
		Vector_new.add((String)ST_13);
		Vector_new.add((String)ST_14);
		Vector_new.add((String)ST_15);
		Vector_new.add((String)ST_16);

		if ("update".equalsIgnoreCase(request.getParameter("Hidden_Button"))){        //修改操作
		   String ST_Rowid=(String)request.getParameter("Hidden_Check");
	      
	     int i,count=0,i_location;
	     Integer Int_count=new Integer(count);
	     i=ST_Rowid.indexOf("||",0);
	     ST_Rowid=ST_Rowid.substring(0,i);
	      
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
					"dan_hao",
					"detail_sn", 		
					"class_id",		
					"quantity",			
					"sin_price",			
					"protect_price",	
					"account_date",	
					"validdate"
				    };
	String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
					"errorno",   
					"system_id"	
						};

	String ST_StrServlet			 = new String("Cg_010403_02");//远程SERVLET名称
	String ST_StrServerDTDName = new String("dtd/in_cg010403update.dtd");//上传数据的远程DTD文件名
	//String St_ReviewPage;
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
	//SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	//XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("010403.jsp")) {
		//添加一条记录到HASH表	
		if ("update".equals((String)request.getParameter("Hidden_Button")))	ST_StrServlet			 = new String("Cg_010403_01");//远程SERVLET名称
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
	
		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0], ST_01);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1], ST_02);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2], ST_11);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[3], ST_12);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[4], ST_13);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[5], ST_14);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[6], ST_15);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[7], ST_16);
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
					window.location.href="010402.jsp";
				</script>
<%
			return;
		} else {
		   Integer Int_Rowid=new Integer(ST_Rowid);
		   int i_rowid=Int_Rowid.intValue();
		   VectorOprate VectorOprate_Tmp1=new VectorOprate(request);
		   VectorOprate_Tmp1.update(i_rowid,Vector_new);
%>
			<script language="javascript">
				turnto("010402.jsp");
			</script>
<%		   
		}   
		}
		else{			//增加操作
		  VectorOprate VectorOprate_Tmp1=new VectorOprate(request);
		  VectorOprate_Tmp1.add(Vector_new,false);
		}
}
}
%>
