<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	JDK1.3,weblogic5.1
Author：		钟学明
Updated：		
Date：			2001-3-29
-->
<%@ page contentType="text/html;charset=gb2312" %>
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
<form name="form1" method="post" action="">
    <input type="hidden" name="Hidden_Button" value="<%=(String)request.getParameter("Hidden_Button")%>">
</form>
<%
if ("POST".equals(request.getMethod())){
    SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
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
              "pers_id",
					    };
				String ST_StrServlet			 = new String("cms/Xt4_0101delete");//远程SERVLET名称
				String ST_StrServerDTDName = new String("cms/dtd/in_xt010102delete.dtd");//上传数据的远程DTD文件名
				String St_ReviewPage;
				Integer IN_Count=new Integer(0);
				int i_ErrorNo=-1,i_count,i_position;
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
							turnto("0101.jsp");
						</script>
<%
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
					  }      
				}
%>
				<script language="javascript">
				  	turnto("0101.jsp");
				</script>
<%
	  }
		if ("return".equals(request.getParameter("Hidden_Button"))){       //返回操作
		  	SplitDisplay_Tmp1.ClearSession();
%>
						<script language="javascript">
							turnto("index.jsp");
						</script>			
<%
		}
		if ("browse".equals(request.getParameter("Hidden_Button"))){       //查询操作
				String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
														"query_name",
														"query_condition",
														"query_value"
												    };
				String ST_StrServlet			 = new String("cms/Xt4_0101");//远程SERVLET名称
				String ST_StrServerDTDName = new String("cms/dtd/in_xt0101.dtd");//上传数据的远程DTD文件名
				String St_ReviewPage;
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
			  String  ST_QueryName=request.getParameter("select3");  
			  charType charType_charType1=new charType();
			  ST_QueryName=charType_charType1.UnicodeToGB(ST_QueryName);
			  String  ST_QueryCon=request.getParameter("select2");  
			  String  ST_QueryValue=request.getParameter("textfield2");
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
							turnto("0101.jsp");
						</script>					
<%					
				}
				else{
						//SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
						String ST_DtdElementName=new String("servlettrade");
						//<明细处理
									String[][] ST_ArrayHead=new String[1][1];
						      ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
						      ST_DtdElementName="servlettradedetail";
						      String[][] ST_ArrayDetail=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
						      DetailReplace DetailReplace_Tmp=new DetailReplace();
						      ST_ArrayHead=DetailReplace_Tmp.ArrayRepl(ST_ArrayHead,ST_ArrayDetail);
						//>明细处理   
						SplitDisplay_Tmp1.setHashtable(ST_ArrayHead);
				}
%>
				<script language="javascript">
				  	turnto("0101.jsp");
				</script>
<%
		}
}
%>  
