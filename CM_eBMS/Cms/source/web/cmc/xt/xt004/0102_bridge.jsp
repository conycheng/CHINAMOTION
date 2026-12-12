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
              "pers_roleid",
              "pers_funcid"
					    };
				String ST_StrServlet			 = new String("cms/Xt4_0102delete");//远程SERVLET名称
				String ST_StrServerDTDName = new String("cms/dtd/in4_xt0102delete.dtd");//上传数据的远程DTD文件名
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
				String ST_roleid=new String("");
				ST_roleid=(String)request.getParameter("Hidden_Roleid");
				Hashtable Hashtable_save=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
				Vector Vector_hash=(Vector)Hashtable_save.get(new Integer(0));
				i_count=0;
				for (i=0;i<Vector_Tmp.size();i++){
						String ST_position=new String("");
						ST_position=(String)Vector_Tmp.elementAt(i);
						Integer Int_position=new Integer(ST_position);
						i_position=Int_position.intValue();
						String ST_funcid=new String("");
						ST_funcid=(String)Vector_hash.elementAt(i_position);
							  
						Vector_Tmp1 = new Vector();
						XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_roleid);//Vector_Tmp1复位
						Vector_Tmp1.add(XmlDtdAttObj_Temp1);
						XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_funcid);//Vector_Tmp1复位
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
							alert("数据库操作出错，请返回重先操作！");
							turnto("0102.jsp");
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
					turnto("0102.jsp");
				</script>
<%
	  }
		if ("return".equals(request.getParameter("Hidden_Button"))){       //返回操作
				String ST_Detail=SplitDisplay_Tmp1.getDetailsValue();
				System.out.println("retrub is "+ST_Detail);
				SplitDisplay_Tmp1.RestoreSession();
				SplitDisplay_Tmp1.SaveDetails(ST_Detail);
%>
				<script language="javascript">
					turnto("0101.jsp");
				</script>
<%
		}
		if ("add".equals(request.getParameter("Hidden_Button"))){       //增加操作
				String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
														"query_name",
														"query_condition",
														"query_value"
												    };
				String ST_StrServlet			 = new String("cms/Xt4_0102group");//远程SERVLET名称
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
			  String  ST_QueryName="aaa";  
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
							alert("操作出错，请返回重新操作！");
							turnto("0102.jsp");
						</script>					
<%					
				}
				else{
						String ST_DtdElementName=new String("servlettrade");
						String[][] ST_Arraygroup=new String[1][1];
  		      ST_Arraygroup=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
  		      Vector Vector_group=new Vector();
  		      for (int i_group=0;i_group<ST_Arraygroup.length;i_group++){
  		      		String ST_temp=ST_Arraygroup[i_group][0];
//System.out.println("group "+i_group+" is "+ST_temp);
  		          Vector_group.add(ST_temp);
  		      }
  		      if (Vector_group.size()<=0) Vector_group.add("");
  		      session.setAttribute("cm.ebms.cmc.Function_group",Vector_group);
%>  		      
				<script language="javascript">
					turnto("0104.jsp");
				</script>
<%				
				}
		}
}
%>  
  
