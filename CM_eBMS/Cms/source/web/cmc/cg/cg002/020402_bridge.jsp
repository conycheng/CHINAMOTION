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
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	String St_ReviewPage=new String("");
	St_ReviewPage = XiTong_Value.getPageName();
%>	

<%
	AprilDisplay AprilDisplay_020402bridge = new AprilDisplay();
	AprilDisplay_020402bridge.Show_Turnto(response, out);
%>

<form name="form1" method="post">
</form>

<%
if ("POST".equals(request.getMethod())){
		if ("delete".equals(request.getParameter("Hidden_Button"))){       //删除操作
		/*
       	  String ST_hidden=new String("");
			  ST_hidden=(String)request.getParameter("Hidden_Check");
			
			  int l,i,j,len1;
			  Vector Vector_Tmp=new Vector();			
				l=0;
				if (ST_hidden.length()>0){
						   j=0;
			  				for (len1=0;ST_hidden.length()>0;len1++) {
					    			j=ST_hidden.indexOf("||",0);
					    			if (j==-1) {  
					    					break;
					    			}  else {
			           				Vector_Tmp.addElement(ST_hidden.substring(0,j));
					       			ST_hidden=ST_hidden.substring(j+2,ST_hidden.length());
					    			}
			 			   }
			  }
			  */
			  //从hashtable列中找到要删除的记录生成
			  //vector
			  //传送删除的vector给servlet
			  %>
			  <script language="javascript">
						turnto("0104.jsp");
			  </script>
			  <%
       } //end if ("delete".equals(request.getParameter("Hidden_Button")))       //删除操作
       
		if ("update".equalsIgnoreCase(request.getParameter("Hidden_Button"))){        //修改操作
		    /*
			 String ST_Rowid=(String)request.getParameter("Hidden_Check");
	      
	    	 int ii=-1,count=0,i_location;
	     	Integer Int_count=new Integer(count);
	     	ii=ST_Rowid.indexOf("||",0);
	     	ST_Rowid=ST_Rowid.substring(0,ii);
	      
		   Integer Int_Rowid=new Integer(ST_Rowid);
		   int i_rowid=Int_Rowid.intValue();
		   VectorOprate VectorOprate_Tmp1=new VectorOprate(request);
		   VectorOprate_Tmp1.update(i_rowid,Vector_new);
		   */
		   //从hashtable列中找到要修改的记录生成
		   //vector，关键字查找
		   //传送要修改的vector给servlet
		   //传回要修改的明细
		   

 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
									    };

	String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"sale_plan_sn",    	         	//计划编号
											"sale_plan_name",           	//计划名称
											"all_dian_mian",					//所有店面
											"choosedm",						//店面选择
											"all_pin_lei",							//所有品类
											"choosepl",							//品类选择
											"all_role",								//所有角色
											"choosejs",							//角色选择
											"sale_plan_unitprice", 			//售价
											"sale_plan_start_date",		//开始时间
											"sale_plan_low_price",			//最低下限
											"sale_plan_end_date",			//结束时间
											"sale_plan_high_price",		//最高上限
											"sale_plan_desc",					//备注
											"jie_suan_jia",						//结算价
											"sale_plan_discount_money",	//折扣
											"sale_plan_discount_rate",		//折扣率
											"zui_di_zhe_kou",						//最高折扣
											"plprice"							//品类价格选择
											};

	String ST_StrServlet			 = new String("cms/Cg_020402_02");//远程SERVLET名称
	tring ST_StrServerDTDName = new String("cms/dtd/in_cg020402_02.dtd");//上传数据的远程DTD文件名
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
	if (St_ReviewPage.equals("020402.jsp")) {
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
	  String ST_QueryName="1";
	  charType charType_charType1=new charType();
	  ST_QueryName=charType_charType1.GBToUnicode(ST_QueryName);
	  //String  ST_QueryCon=request.getParameter("QUERY_CONDITION");  
	  String  ST_QueryValue=request.getParameter("Hidden_Check");
		Hashtable Hashtable_old = (Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
		Hashtable_old=Translation.Hashtable_ColToRow(Hashtable_old);
		int i_Selected=ST_QueryValue.indexOf("||");
		if (i_Selected == -1) {
%>
	<script language="javascript">
		alert("请选择要编辑的内容!");		
		window.location.href="020402.jsp";
	</script>
<%			
			return;
		}	
  	ST_QueryValue=ST_QueryValue.substring(0,i_Selected);
	  Vector Vector_Tmps1=(Vector)Hashtable_old.get(new Integer(ST_QueryValue));
	  ST_QueryValue=(String)Vector_Tmps1.elementAt(0);
	  //System.out.println("ST_QueryValue is "+ST_QueryValue);
	  String ST_QueryCon = "=";
	  //String ST_QueryValue= "";
	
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
		window.location.href="020402.jsp";
	</script>
<%
			return;
		} else {
		SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
		SplitDisplay_Tmp1.ClearSession();
		String[][] ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组

    //2001.5.20
		//第5个和最后一个为品类代码和价格(从0开始)
		if (ST_TmpArray1[0][5].length()>2) {
				StringSplit StringSplit_Tmp1 =new StringSplit(ST_TmpArray1[0][5].substring(0,ST_TmpArray1[0][5].length()-2),"||");
				String[]  ST_ArrayOneTmp1=StringSplit_Tmp1.toArray();
				StringSplit_Tmp1 =new StringSplit(ST_TmpArray1[0][ST_TmpArray1[0].length-1].substring(0,ST_TmpArray1[0][ST_TmpArray1[0].length-1].length()-2),"||");
				String[]  ST_ArrayOneTmp2=StringSplit_Tmp1.toArray();
				int j=ST_ArrayOneTmp1.length;
				if (ST_ArrayOneTmp2.length<j) j=ST_ArrayOneTmp2.length;
				String ST_Temps2="";
				for (int i =0;i<j;i++) ST_Temps2+=ST_ArrayOneTmp1[i]+"||"+" "+"||"+ST_ArrayOneTmp2[i]+"&&"; 
				if (ST_Temps2.length()>2) ST_Temps2=ST_Temps2.substring(0,ST_Temps2.length()-2);
				session.setAttribute("cm.ebms.cmc.lwf.selected",InvertFun.StringToHash(ST_Temps2));
		} else {
			  Hashtable Hashtable_null = new Hashtable(); 
			  session.setAttribute("cm.ebms.cmc.lwf.selected",Hashtable_null);
		}			
	  
   //SplitDisplay_Tmp1.setHashtable(ST_TmpArray1);		 
   int i=0;
   int ilength=ST_TmpArray1[0].length-1;
   System.out.println(ilength);
   Vector Vector_temp=new Vector();
   String ST_temp = new String("");
   for(i=0; i<ilength; i++ ) {
       System.out.println(i);
       ST_temp = (String)ST_TmpArray1[0][i];
       System.out.println(ST_temp);
   		Vector_temp.add((String)ST_temp);
   } 
   session.setAttribute("overall",Vector_temp);	
%>
	 <script language="javascript">
			turnto("020403.jsp");
	 </script>
<%
       }		
	} //end if (St_ReviewPage.equals("020402.jsp")) 
%>
<%
   
		}  //end if ("update".equalsIgnoreCase(request.getParameter("Hidden_Button")))        //修改操作
} //end if ("POST".equals(request.getMethod()))
%>	
