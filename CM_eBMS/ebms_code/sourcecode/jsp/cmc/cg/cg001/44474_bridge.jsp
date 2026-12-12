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
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
<%
	AprilDisplay AprilDisplay_44474bridge = new AprilDisplay();
	AprilDisplay_44474bridge.Show_Turnto(response, out);
%>

<form name="form1" method="post">
</form>

<%
if ("POST".equals(request.getMethod())){
		if ("delete".equals(request.getParameter("Hidden_Button"))){       //删除操作
			  String ST_hidden=new String("");
			  ST_hidden=(String)request.getParameter("Hidden_Check");
			
			  int l,i,j,len1;
			  Vector Vector_Tmp=new Vector();			
				l=0;
				if (ST_hidden.length()>0){
			    j=0;
				  for (len1=0;ST_hidden.length()>0;len1++) {
					    j=ST_hidden.indexOf("||",0);
					    if (j==-1) break;
					    else {
			           Vector_Tmp.addElement(ST_hidden.substring(0,j));
					       ST_hidden=ST_hidden.substring(j+2,ST_hidden.length());
					    }
			    }
			  }

				//begin combine element to Hashtable and Vector to translate to Servlet using ClientTranslate		
				String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
              "stor_no",
					    };
				String ST_StrServlet			 = new String("Cg_010401delete");//远程SERVLET名称
				String ST_StrServerDTDName = new String("dtd/in_cg010401delete.dtd");//上传数据的远程DTD文件名
				//String St_ReviewPage;
				Integer IN_Count=new Integer(0);
				int i_ErrorNo=-1,i_count,i_position;
				ClientTranslate ClientTranslate_Translate=new ClientTranslate();
			  Vector Vector_Tmp1=new Vector();
				Hashtable Hashtable_Tmp1=new Hashtable();
				Vector Vector_XmlDTDElementName=new Vector();
				XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
			  charType charType_charType1=new charType();

				//以下代码请大家照抄
				//SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
				SystemOprate_Tmp1=new SystemOprate(request,session);
				//XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
				XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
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

				//批量传数据到servlet			  
				Hashtable Hashtable_save=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
				Vector Vector_hash=(Vector)Hashtable_save.get(new Integer(0));
				i_count=0;
				for (i=0;i<Vector_Tmp.size();i++){
						String ST_position=new String("");
						ST_position=(String)Vector_Tmp.elementAt(i);
						Integer Int_position=new Integer(ST_position);
						i_position=Int_position.intValue();
						String ST_trans=new String("");
						ST_trans=(String)Vector_hash.elementAt(i_position);
							  
						Vector_Tmp1 = new Vector();
						XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_trans);//Vector_Tmp1复位
						Vector_Tmp1.add(XmlDtdAttObj_Temp1);
		
						IN_Count=new Integer(IN_Count.intValue()+1);
						Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
						Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	
				}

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
							window.location.href="44474.jsp";
						</script>
<%
					return;
				}
//end of combine			   
			  else{
					  VectorOprate VectorOprate_Tmp1=new VectorOprate(request);
					
					  for (i=0;i<Vector_Tmp.size();i++){
					      String ST_location=new String("");
					      ST_location=(String)Vector_Tmp.elementAt(i);
					      //Integer Int_location=new Integer(Integer.parseInt(ST_slocation));
					      Integer Int_location=new Integer(ST_location);
					      int i_location=Int_location.intValue();
					   
					      VectorOprate_Tmp1.delete(i_location); 
%>
						<script language="javascript">
							turnto("44474.jsp");
						</script>
<%
					    return;  
					  }      
				}
	  }//end if ("delete".equals(request.getParameter("Hidden_Button")))       //删除操作

//warning: you can not remove any code here.
//         !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
if ("update".equalsIgnoreCase(request.getParameter("Hidden_Button"))){        //修改操作
		 String ST_Rowid=(String)request.getParameter("Hidden_Check");
   	 int ii=-1,count=0,i_location;
     Integer Int_count=new Integer(count);
	   ii=ST_Rowid.indexOf("||",0);
		 if (ii == -1) {
%>
	<script language="javascript">
		alert("请选择要编辑的内容!");		
		window.location.href="44474.jsp";
	</script>
<%			
			 return;
		}		   
	   ST_Rowid=ST_Rowid.substring(0,ii);
		 Integer Int_Rowid=new Integer(ST_Rowid);
		 int i_rowid=Int_Rowid.intValue();
		 //从hashtable列中找到要修改的记录生成
		 Hashtable Hashtable_update=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
		 Vector Vector_update=(Vector)Hashtable_update.get(new Integer(0));
		 String ST_stor_no = new String("");
		 ST_stor_no = (String)Vector_update.elementAt(i_rowid);
		 if (ST_stor_no==null) ST_stor_no="";
		 session.setAttribute("cmc.ebms.lwf.query.value", ST_stor_no);
		 //vector，关键字查找
		 //传送要修改的vector给servlet
		 //传回要修改的明细
		 System.out.println("lwf'sdebug ST_stor_no:  " + ST_stor_no );
%>
		<script language="javascript">
					turnto("444_bridge.jsp");
		</script>		
<%
		return;
} //end if ("update".equalsIgnoreCase(request.getParameter("Hidden_Button"))){        //修改操作
/*
		if ("update".equalsIgnoreCase(request.getParameter("Hidden_Button"))){        //修改操作
			 String ST_Rowid=(String)request.getParameter("Hidden_Check");
	    	 int ii=-1,count=0,i_location;
	     	Integer Int_count=new Integer(count);
	     	ii=ST_Rowid.indexOf("||",0);
	     	ST_Rowid=ST_Rowid.substring(0,ii);
		   Integer Int_Rowid=new Integer(ST_Rowid);
		   int i_rowid=Int_Rowid.intValue();
			 //从hashtable列中找到要修改的记录生成
			Hashtable Hashtable_update=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
			Vector Vector_update=(Vector)Hashtable_update.get(new Integer(0));
			String ST_stor_no = new String("");
			ST_stor_no = (String)Vector_update.elementAt(i_rowid);
			if (ST_stor_no==null) ST_stor_no="";
		   //vector，关键字查找
		   //传送要修改的vector给servlet
		   //传回要修改的明细
		   

 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
									    };
	String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"stor_no",    	               //单号
											"stock_detail_sn",           //定单明细序号
											"model_code",				//品类号
											"stock_detail_count",				//数量
											"stock_detail_price",				//单价
											"stock_detail_price_protect",				//价格保护
											"stock_detail_pay_date",				//帐期
											"stock_detail_validdate"					//有效期
											};

	String ST_StrServlet			 = new String("Cg_010401_02");//远程SERVLET名称
	String ST_StrServerDTDName = new String("dtd/in_cg010401_02.dtd");//上传数据的远程DTD文件名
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
	if (St_ReviewPage.equals("010401.jsp")) {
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
	  //String  ST_QueryName=request.getParameter("QUERY_NAME");
	  //System.out.println("ST_QueryName"+ST_QueryName);
	  //String ST_QueryName="采购定单";
	  String ST_QueryName="1";
	  charType charType_charType1=new charType();
	  ST_QueryName=charType_charType1.GBToUnicode(ST_QueryName);
	  //String  ST_QueryCon=request.getParameter("QUERY_CONDITION");  
	  //String  ST_QueryValue=request.getParameter("QUERY_VALUE");
	  String ST_QueryCon = "=";
	  String ST_QueryValue= ST_stor_no;
	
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
		window.location.href="010401.jsp";
	</script>
<%
			return;
		} else {
		SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
		SplitDisplay_Tmp1.ClearSession();
		String[][] ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组
	   SplitDisplay_Tmp1.setHashtable(ST_TmpArray1);		 
%>
	 <script language="javascript">
			turnto("010402.jsp");
	 </script>
<%
       }		
	} //end if (St_ReviewPage.equals("010401.jsp")) 
%>
<%
   
		}  //end if ("update".equalsIgnoreCase(request.getParameter("Hidden_Button")))        //修改操作
*/		
} //end if ("POST".equals(request.getMethod()))
%>	
