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
	AprilDisplay AprilDisplay_02015010bridge = new AprilDisplay();
	AprilDisplay_02015010bridge.Show_Turnto(response, out);
%>

<form name="form1" method="post">
</form>

<%
if ("POST".equals(request.getMethod())){

 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"sale_plan_sn",							//计划编号 
											"sale_plan_name",			      //计划名称 
											"all_dian_mian",            //所有店面 
											"all_pin_lei",              //所有品类
											"all_role",							    //所有角色 
											"sale_plan_unitprice",      //售价     
											"sale_plan_start_date",     //开始时间 
											"sale_plan_low_price",		  //最低下限 
											"sale_plan_end_date",		    //结束时间 
											"sale_plan_high_price",	    //最高上限 
											"sale_plan_desc",           //备注     
											"jie_suan_jia",             //结算价   
											"sale_plan_discount_money", //折扣     
											"sale_plan_discount_rate",  //折扣率   
											"zui_di_zhe_kou"						//最高折扣 
									    };

   int i_Dm=4;
  String[] ST_StrInXMLFiledDataChooseDms={ //店面选择 
								        "sale_plan_sn",
								        "dm_id"
    									};

	 int i_Pl=6;
    String[] ST_StrInXMLFiledDataChoosePls={  //品类选择 
							        "sale_plan_sn",
							        "model_code",
							        "code_unit_price",
							        "code1",
							        "code2",
							        "code3",
							        "code4",
							        "code5",
							        "code6",
							        "code7"
							      };

	int i_Js=8;
    String[] ST_StrInXMLFiledDataChooseJss={   //角色选择 
							        "sale_plan_sn",
							        "js_id"
							      };

	String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
									"errorno",
									"system_id"
									};

	String ST_StrServlet			 	= new String("Cg_002_06015010");//远程SERVLET名称
	tring ST_StrServerDTDName = new String("cms/dtd/in_cg06015010save.dtd");//上传数据的远程DTD文件名
	String ST_Temp1="";
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
	int j,i;	
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
   Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
	StringSplit StringSplit_Tmp1=new StringSplit();
	String[] ST_ArrayOneTmp1=new String[1];

	//分段编码长度限制
	int i_EveryUnitCount[] =	{
					3,
					3,
					3,
					3,
					3,
					0,
					0
					};
 	int i_StartLength;
%>

<%
	//以下代码请大家照抄
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("06015010.jsp")) {
		//...........想
		
		//...........
		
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
		Vector_Tmp1=(Vector)session.getAttribute("overall");
		//再添加一条记录到HASH表
		Vector Vector_Temp2=new Vector();		
		j=0;
		for ( i=0;i<Vector_Tmp1.size();i++){
			//System.out.println(" Vector_Tmp1.elementAt( "+i+") is " +(String)Vector_Tmp1.elementAt(i));
			if ((i==( i_Dm-1))||(i== (i_Pl-1))||(i==( i_Js-1))) continue;
			if (i==(i_Pl-2)) XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[j++],"2");
			else	XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[j++],(String)Vector_Tmp1.elementAt(i));
			Vector_Temp2.add((Object)XmlDtdAttObj_Temp1);
			}
		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Temp2);	//再加到HASH表
		Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	
		
		ST_Temp1=(String)Vector_Tmp1.elementAt( i_Dm-2);
		if (!ST_Temp1.equals("1")){
			//再添加一条记录到HASH表
			//Vector_Temp2=new Vector();
			ST_Temp1=(String)Vector_Tmp1.elementAt( i_Dm-1);
			StringSplit_Tmp1.ResetString(ST_Temp1,"||");
			ST_ArrayOneTmp1=StringSplit_Tmp1.toArray();
			for (j=0;j<ST_ArrayOneTmp1.length-1;j++) {
					Vector_Temp2=new Vector();
			//for (int kkk=0;kkk<ST_ArrayOneTmp1.length;kkk++) System.out.println(" ST_ArrayOneTmp1 is "+ST_ArrayOneTmp1[kkk]);
					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDataChooseDms[0],(String)Vector_Tmp1.elementAt(0));
					Vector_Temp2.add((Object)XmlDtdAttObj_Temp1);
			//for ( i=1;i<ST_StrInXMLFiledDataChooseDms.length;i++){
			//	XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDataChooseDms[i],ST_ArrayOneTmp1[i-1]);
			  	XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDataChooseDms[1],ST_ArrayOneTmp1[j]);
					Vector_Temp2.add((Object)XmlDtdAttObj_Temp1);
			//	}
			IN_Count=new Integer(IN_Count.intValue()+1);
			Hashtable_Tmp1.put(IN_Count,(Object)Vector_Temp2);	//再加到HASH表
			Vector_XmlDTDElementName.add("choosedm");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	
			}
		}
		ST_Temp1=(String)Vector_Tmp1.elementAt( i_Pl-2);
		if (!ST_Temp1.equals("1")){ 
			//再添加一条记录到HASH表
			ST_Temp1=(String)Vector_Tmp1.elementAt(i_Pl-1);
			StringSplit StringSplit_Temps2=new StringSplit(ST_Temp1,"||");
			String[] St_ArrayStrTmp1 =StringSplit_Temps2.toArray();
			for (j=0;j<St_ArrayStrTmp1.length-1;j++) {
				Vector_Temp2=new Vector();
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDataChoosePls[0],(String)Vector_Tmp1.elementAt(0));
				Vector_Temp2.add((Object)XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDataChoosePls[1],St_ArrayStrTmp1[j]);
				Vector_Temp2.add((Object)XmlDtdAttObj_Temp1);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDataChoosePls[2],"0.0");
				Vector_Temp2.add((Object)XmlDtdAttObj_Temp1);
				int i_StartInt=0;
				for (int kk1=0;kk1<i_EveryUnitCount.length;kk1++){
					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDataChoosePls[3+kk1],St_ArrayStrTmp1[j].substring(i_StartInt,i_StartInt+i_EveryUnitCount[kk1]));
					Vector_Temp2.add((Object)XmlDtdAttObj_Temp1);
					i_StartInt=i_StartInt+i_EveryUnitCount[kk1];
					}
				IN_Count=new Integer(IN_Count.intValue()+1);
				Hashtable_Tmp1.put(IN_Count,(Object)Vector_Temp2);	//再加到HASH表
				Vector_XmlDTDElementName.add("choosepl");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	
				}
			}
		ST_Temp1=(String)Vector_Tmp1.elementAt( i_Js-2);
		if (!ST_Temp1.equals("1")){
			//再添加一条记录到HASH表
			//Vector_Temp2=new Vector();
			//XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDataChooseJss[0],(String)Vector_Tmp1.elementAt(0));
			//Vector_Temp2.add((Object)XmlDtdAttObj_Temp1);
			ST_Temp1=(String)Vector_Tmp1.elementAt( i_Js-1);
			StringSplit_Tmp1.ResetString(ST_Temp1,"||");
			ST_ArrayOneTmp1=StringSplit_Tmp1.toArray();
			for (j=0;j<ST_ArrayOneTmp1.length-1;j++) {
					Vector_Temp2=new Vector();
					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDataChooseJss[0],(String)Vector_Tmp1.elementAt(0));
					Vector_Temp2.add((Object)XmlDtdAttObj_Temp1);				
			//for ( i=1;i<ST_StrInXMLFiledDataChooseJss.length;i++){
			//	XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDataChooseJss[i],ST_ArrayOneTmp1[i-1]);
			  	XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDataChooseJss[1],ST_ArrayOneTmp1[j]);
					Vector_Temp2.add((Object)XmlDtdAttObj_Temp1);
			//	}
			IN_Count=new Integer(IN_Count.intValue()+1);
			Hashtable_Tmp1.put(IN_Count,(Object)Vector_Temp2);	//再加到HASH表
			Vector_XmlDTDElementName.add("choosejs");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	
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
		window.location.href="06015010.jsp";
	</script>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>		
<%
			return;
		}
	}
}
%>
<script language="javascript">
    alert("记录保存成功!")
		turnto("0200.jsp");
</script>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>