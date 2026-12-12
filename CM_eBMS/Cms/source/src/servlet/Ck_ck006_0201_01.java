/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package servlet.cm.ebms.cmc.ck;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcejb.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;

import server.cm.*;
import server.cm.ebms.cmc.share.*;

import javax.servlet.*;
import javax.ejb.*;
import javax.naming.*;
import java.util.*;
import weblogic.jndi.*;
import weblogic.common.*;
import org.xml.sax.*;
import javax.servlet.http.*;
import javax.rmi.PortableRemoteObject;
import java.io.*;
import java.sql.*;

public class Ck_ck006_0201_01 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_ck006_020101.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"model_code"
									    };

  String[] ST_OutXMLFiledDatas={ //回传的数据的DTD文档格式
											"model_code",		      //商品编号
											"model_code_name",		//商品名称
											"model_name",					//店面名称
											"store_num",					//库存数
											"onroad_sum",					//在途数
											"memo"								//备注
									  }; 

	public void init(ServletConfig config) throws ServletException
	{
		super.init(config);
    parserClass = getInitParameter("parser");
    if(parserClass == null) 
    	parserClass = DEFAULT_PARSER_NAME;
	}

  public Context getInitialContext()	throws NamingException
	{
	Context ctx = null;  
  Hashtable ht = new Hashtable();  
  ht.put(Context.INITIAL_CONTEXT_FACTORY,"weblogic.jndi.WLInitialContextFactory");  
  ht.put(Context.PROVIDER_URL,this.ST_ServerURL);
	ctx = new InitialContext(ht);
	return ctx;
	}

public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
	this.ST_ServerURL = new HttpUtils().getRequestURL(req).toString();
	resp.setContentType("text/xml;charset=gb2312");
	String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");
  XmlHandler XmlHandler_Handle = new XmlHandler();
  Integer IN_Count=new Integer(0);
	Long  L_Temp1;
 	int i=0,j;
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Ck_ck006_0201_01"));
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";
  
	try{
	  XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
		if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
			//ST_StrErrCode="-3";
			ST_StrErrCode="上传结果为空值,不存在,返回-3";
			St_RtnResonps+=ST_StrErrCode+"'>";
			}
		else{
			IN_Count=new Integer(0);
//...........................................................................
//...........................................................................
			//以下是CACheck的公用模块,2001-5-20 "f02"表示你的功能操作代码,如功能"采购查询"的代码是f02
			//if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"f02")) return;
			//if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"cg00204")) return;
			//以上是CACheck的公用模块,2001-5-20
//...........................................................................
//...........................................................................			
			Vector Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);
			Vector Vector_Value2 = new Vector();
			for (i=0;i<Vector_Value1.size()-1;i++){
				XmlDtdAttObj XmlDtdAttObj_Value = (XmlDtdAttObj)Vector_Value1.elementAt(i);
				Vector_Value2.add((Object)XmlDtdAttObj_Value);
				}
			CACheck CACheck_CA=new CACheck(Vector_Value2);
			String[][] St_ArrayValue1=GetOneElement.getValues("clienttrade",Hashtable_Trade);

		  Context ctx = getInitialContext();
//		ejbCommNewHome home = (ejbCommNewHome) ctx.lookup("ejbCommNews");
//		ejbCommNewRemote ejbEmployee_This = home.create();//CACheck_CA
//		ctQryEmployee ctQryEmployee_Rst=ejbEmployee_This.qryEmployee(ST_ResultDatas[0],ST_ResultDatas[1],ST_ResultDatas[2]);

		ejbCommQueryNew  ejbCommQueryNew_Tmp1=new ejbCommQueryNew();
		ctQueryCommNew ctQueryCommNew_Rst=ejbCommQueryNew_Tmp1.querycommnewStat(St_ArrayValue1[0][0]);
		//
		if (ctQueryCommNew_Rst==null){
			ST_StrErrCode="返回值为空！";
			St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
			}
		else {
			if (ctQueryCommNew_Rst.i_result !=0 ){
		 		System.out.println(" the error is "+ctQueryCommNew_Rst.ST_ErrorMsg);
				St_RtnResonps+=ctQueryCommNew_Rst.ST_ErrorMsg+"'>";//查询结果的雇员值为空,不存在,返回-1
				}
			else{
			 		if (ctQueryCommNew_Rst.VCommNew==null){
			 			System.out.println(" the error is "+ctQueryCommNew_Rst.ST_ErrorMsg);
						St_RtnResonps+=ctQueryCommNew_Rst.ST_ErrorMsg+"'>";//查询结果的雇员值为空,不存在,返回-1
						}
					else{
						Vector V_CommNew=ctQueryCommNew_Rst.VCommNew;
						if (V_CommNew.size()<=0){
						ST_StrErrCode="没有查到相关值,返回0";
						St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的雇员值长度为0,结果正确,仅仅没有查到相关值,返回0
						System.out.println("St_RtnResonps is "+St_RtnResonps);
						}
				 		else{
							ST_StrErrCode="0";
							St_RtnResonps+=ST_StrErrCode+"'> ";
							XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符

							String ST_StrTmp=new String("");
							String ST_ModeCodeNow = null;
//							String ST_ModeCodeNew = "";
							long i_StoreSum = 0 ;
							long i_OnbroadSum = 0 ;
							long i_StoreSumAll = 0 ;
							long i_OnbroadSumAll = 0 ;
							boolean b_AddItem = false;
							int point=0;
							String St_RtnResonpsTmp1 = "";
							
							for (i=0;i<V_CommNew.size();i++){
								point=0;
								St_RtnResonpsTmp1 = "<servlettrade ";
								CommNew CommNew_Tmp1=(CommNew)V_CommNew.elementAt(i);
								//结果放到XML中返回		
								//	1		//品类编号
								//	2		//品类描述
								//	3		//店面名称
								//  4		//库存数
								//  5		//在途数
								//  6		//备注

								// 1
								St_RtnResonpsTmp1+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=CommNew_Tmp1.getMODEL_CODE();
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonpsTmp1+="='"+ ST_StrTmp + "' ";
								if (ST_ModeCodeNow==null) ST_ModeCodeNow = ST_StrTmp;
									else {
										if (!ST_ModeCodeNow.equals(ST_StrTmp)) b_AddItem = true;
										ST_ModeCodeNow = ST_StrTmp;
										}

								//	2
								St_RtnResonpsTmp1+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=CommNew_Tmp1.getMODEL_NAME();
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonpsTmp1+="='"+ ST_StrTmp + "' ";							
								//add to temp	

								//3
								St_RtnResonpsTmp1+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=CommNew_Tmp1.getSTOR_NAME();
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonpsTmp1+="='"+ ST_StrTmp + "' ";																
								//add to temp

								//4
								St_RtnResonpsTmp1+=ST_OutXMLFiledDatas[point++];
								L_Temp1=CommNew_Tmp1.getSTORE_SUM();
								if (L_Temp1==null) {
									i_StoreSum = 0 ;
									ST_StrTmp="";
									}
								else {
									ST_StrTmp=L_Temp1.toString();
									i_StoreSum = L_Temp1.longValue();
									}
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonpsTmp1+="='"+ ST_StrTmp + "' ";																
								//add to temp

								//5
								St_RtnResonpsTmp1+=ST_OutXMLFiledDatas[point++];
								L_Temp1=CommNew_Tmp1.getONROAD_SUM();
								if (L_Temp1==null) {
									ST_StrTmp="";
									i_OnbroadSum = 0 ;
									}
								else {
									ST_StrTmp = L_Temp1.toString();
									i_OnbroadSum = L_Temp1.longValue();
									}
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonpsTmp1+="='"+ ST_StrTmp + "' ";																
								//add to temp

								//6
								St_RtnResonpsTmp1+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=CommNew_Tmp1.getMEMO();
								if (ST_StrTmp==null) ST_StrTmp="";
								else ST_StrTmp=L_Temp1.toString();
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonpsTmp1+="='"+ ST_StrTmp + "' ";																
								//add to temp

								St_RtnResonpsTmp1+="/>";

								if (b_AddItem){
									point=0;
									St_RtnResonps+="<servlettrade ";
									St_RtnResonps+=ST_OutXMLFiledDatas[point++];
									ST_StrTmp="合计";
									St_RtnResonps+="='"+ ST_StrTmp + "' ";
									St_RtnResonps+=ST_OutXMLFiledDatas[point++];
									ST_StrTmp="";
									St_RtnResonps+="='"+ ST_StrTmp + "' ";
									St_RtnResonps+=ST_OutXMLFiledDatas[point++];
									ST_StrTmp="";
									St_RtnResonps+="='"+ ST_StrTmp + "' ";
									St_RtnResonps+=ST_OutXMLFiledDatas[point++];
									ST_StrTmp=(new Long(i_StoreSumAll)).toString();
									St_RtnResonps+="='"+ ST_StrTmp + "' ";
									St_RtnResonps+=ST_OutXMLFiledDatas[point++];
									ST_StrTmp=(new Long(i_OnbroadSumAll)).toString();
									St_RtnResonps+="='"+ ST_StrTmp + "' ";
									St_RtnResonps+=ST_OutXMLFiledDatas[point++];
									ST_StrTmp="";
									St_RtnResonps+="='"+ ST_StrTmp + "' ";
									St_RtnResonps+="/>";
									i_StoreSumAll = i_StoreSum ;
									i_OnbroadSumAll = i_OnbroadSum ;
									b_AddItem = false;
									}
									else{
										i_StoreSumAll += i_StoreSum;
										i_OnbroadSumAll += i_OnbroadSum ;
										}
								St_RtnResonps += St_RtnResonpsTmp1;
								}
							point=0;
							St_RtnResonps+="<servlettrade ";
							St_RtnResonps+=ST_OutXMLFiledDatas[point++];
							ST_StrTmp="合计";
							St_RtnResonps+="='"+ ST_StrTmp + "' ";
							St_RtnResonps+=ST_OutXMLFiledDatas[point++];
							ST_StrTmp="";
							St_RtnResonps+="='"+ ST_StrTmp + "' ";
							St_RtnResonps+=ST_OutXMLFiledDatas[point++];
							ST_StrTmp="";
							St_RtnResonps+="='"+ ST_StrTmp + "' ";
							St_RtnResonps+=ST_OutXMLFiledDatas[point++];
							ST_StrTmp=(new Long(i_StoreSumAll)).toString();
							St_RtnResonps+="='"+ ST_StrTmp + "' ";
							St_RtnResonps+=ST_OutXMLFiledDatas[point++];
							ST_StrTmp=(new Long(i_OnbroadSumAll)).toString();
							St_RtnResonps+="='"+ ST_StrTmp + "' ";
							St_RtnResonps+=ST_OutXMLFiledDatas[point++];
							ST_StrTmp="";
							St_RtnResonps+="='"+ ST_StrTmp + "' ";
							St_RtnResonps+="/>";
							}
						}
					}
				}
			}	
			St_RtnResonps+="</serversystem>";
			System.out.println(St_RtnResonps);
			PrintWriter responseWriter = resp.getWriter();
			responseWriter.println(St_RtnResonps);			
		}
	catch (Exception e) {
		System.out.println(e.toString());
		PrintWriter responseWriter1 = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		St_RtnResonps="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
		St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
		ST_StrErrCode="异常,返回-4";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
