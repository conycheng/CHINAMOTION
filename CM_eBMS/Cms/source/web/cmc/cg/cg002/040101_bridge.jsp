<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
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
	int i,len1,j;
	AprilDisplay AprilDisplay_040101bridge = new AprilDisplay();
	AprilDisplay_040101bridge.Show_Turnto(response, out);

 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"model_code",		                 //品类编号
											"model_code_name",		           //品类描述
											"stor_id",									//营业点仓库编号
											"basic_unitprice",						//基本价格
											"account_unitprice",					//结算价格	
											"isnew"													//是否是新的
									    };


	String ST_StrServlet			 = new String("cms/Cg_002_040101_02");//远程SERVLET名称
	tring ST_StrServerDTDName = new String("cms/dtd/in_cg02040101_02.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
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
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("040101.jsp")) {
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

    SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
		SplitDisplay_Tmp1.BackupTextDatas();
//		SplitDisplay_Tmp1.BakupSession();
		if ("myupdate".equals(request.getParameter("Hidden_Button"))){       //更新操作		
			String ST_hidden=new String("");
		  ST_hidden=(String)request.getParameter("Hidden_Check");
 			StringSplit StringSplit_Tmp1=new StringSplit(ST_hidden,"||");
 			String[] St_ArrayStrTmp1=StringSplit_Tmp1.toArray();
 			for (len1=0;len1<St_ArrayStrTmp1.length-1;len1++) SplitDisplay_Tmp1.delete(Integer.valueOf(St_ArrayStrTmp1[len1]).intValue());
 			Hashtable Hashtable_Select = SplitDisplay_Tmp1.getDelHashRst();
 			//Hashtable_Select=Translation.Hashtable_ColToRow(Hashtable_Select);
 			System.out.println(Hashtable_Select.size()+" is Hashtable_Select.size()");
 			for (len1=0;len1<Hashtable_Select.size();len1++){
 				Vector_Tmp1 = new Vector();
 				Vector Vector_Values =(Vector) Hashtable_Select.get(new Integer(len1));
 				System.out.println(Vector_Values.size()+" is Vector_Values.size()");
 					for(i=0;i<Vector_Values.size();i++){
 						XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i],(String)Vector_Values.elementAt(i));
						Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
 					 }
 				IN_Count=new Integer(IN_Count.intValue()+1);
				Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再添加一条记录到HASH表
				Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	
 				}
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
		window.location.href="040101.jsp";
	</script>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>		
<%
		//SplitDisplay_Tmp1.RestoreSession();
		return;
		}
%>
		
<form name="form1" method="post">
    <input type="hidden" name="Hidden_Button" value="<%=(String)request.getParameter("Hidden_Button")%>">
</form>
<%
if ("POST".equals(request.getMethod())){
    /*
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
	  */
	  /*
		if ("return".equals(request.getParameter("Hidden_Button"))){       //返回操作
		  	SplitDisplay_Tmp1.ClearSession();
		}	
		*/ 
		
	}
}
%> 
<script language="javascript">
  alert("售价更新成功!");
	turnto("040101.jsp");
</script>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>