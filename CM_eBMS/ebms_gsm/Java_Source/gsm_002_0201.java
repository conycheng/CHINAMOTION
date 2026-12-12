/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package servlet.cm.ebms.cmc.gsm;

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

public class gsm_002_0201 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_gsm_002_0201.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;
	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
											};
	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
			    "pers_stoid",    
					"pers_name",     
					"pers_grade",    
					"pers_location",
					"five",
					"six"
										};
	/*private static final String[] ST_OutXMLDetail={//返回的DTD文档格式
					"pers_stoid",
					"pers_name"
										};*/
	 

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
		
  String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");
	int i=0,j;
	
	
  XmlHandler XmlHandler_Handle = new XmlHandler();
  Integer IN_Count=new Integer(0);  
		
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("gsm_002_0201"));
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";
	try{
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
	  resp.setContentType("text/xml;charset=gb2312");
		if ( Hashtable_Trade.isEmpty()) {												//上传结果为空值,不存在,返回-3
			ST_StrErrCode="-3";
			St_RtnResonps+=ST_StrErrCode+"'>";
			}
		else{
			
	
			
			IN_Count=new Integer(0);
			Vector Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);
			Vector Vector_Value2 = new Vector();
			for (i=0;i<Vector_Value1.size()-1;i++){
				XmlDtdAttObj XmlDtdAttObj_Value = (XmlDtdAttObj)Vector_Value1.elementAt(i);
				Vector_Value2.add((Object)XmlDtdAttObj_Value);
				}
			//CACheck CACheck_CA=new CACheck(Vector_Value2);		//相应的系统安全检查实例化定义	
			
			
			
			
			IN_Count=new Integer(1);
			Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);
			String[] ST_ResultDatas=new String[ST_InXMLFiledDatas.length];
			for (i=0;i<ST_InXMLFiledDatas.length;i++){
				for (j=0;j<Vector_Value1.size()-1;j++){					//为什么-1(可以减也可以不减)
					XmlDtdAttObj XmlDtdAttObj_Value1 = (XmlDtdAttObj)Vector_Value1.elementAt(j);
					if (ST_InXMLFiledDatas[i].equals(XmlDtdAttObj_Value1.getDtdAttName())){
						ST_ResultDatas[i]=XmlDtdAttObj_Value1.getDtdAttValue();
						break;
						}
					}
				}																								//找到匹配数据存储到ST_ResultDatas
			//根据相应的DTD逻辑不正确	但为什么能正确运行
				
				
			//开始调用EJB
			System.out.println("ejb call ===========================AAA");			
			Context ctx = getInitialContext();
			ejbGSMServiceHome home = (ejbGSMServiceHome) ctx.lookup("ejbGSMService");
			ejbGSMService ejbGSMService_tmp = home.create();
			//ejbGSMServiceRemote ejbGSMService_This = home.create(CACheck_CA);
			
			System.out.println("ejb call ===========================BBB");
			

		
		
			ctGsmTranobj	ctQryGsmTranobj_con=new  	ctGsmTranobj();
			
			GsmCust GsmCust_con=new GsmCust();
			GsmCust_con.Gsm_no=(String)ST_ResultDatas[2];
			
			Vector V_GsmCust_con=new Vector();
			V_GsmCust_con.add(GsmCust_con);
			
			ctQryGsmTranobj_con.V_GsmCust=V_GsmCust_con;
			
			ctGsmTranobj ctQryGsmTranobj_Rst=ejbGSMService_tmp.getGsmCustInfo(ctQryGsmTranobj_con);
			
			GsmCust GsmCust_Value;
			GsmFee  GsmFee_Value;			
			
			System.out.println(" ctGsmTranobj " + ctQryGsmTranobj_Rst.i_result);
			//调用EJB结束
			
			if (ctQryGsmTranobj_Rst==null){
				St_RtnResonps+=ST_StrErrCode+"'>";				//查询结果为空,不存在,返回-1
				}
			else {
					if (ctQryGsmTranobj_Rst.i_result !=0 ){
				 		System.out.println(" the error is "+ctQryGsmTranobj_Rst.ST_ErrorMsg);
						St_RtnResonps+=ST_StrErrCode+"'>";		
						}
					else{
					 		if (ctQryGsmTranobj_Rst.V_GsmCust==null /*|| ctQryGsmTranobj_Rst.V_GsmFee==null*/){
					 			System.out.println(" the error is "+ctQryGsmTranobj_Rst.ST_ErrorMsg);
								St_RtnResonps+=ST_StrErrCode+"'>";
								}
							else{
								Vector V_GsmCust=ctQryGsmTranobj_Rst.V_GsmCust;
								Vector V_GsmFee=ctQryGsmTranobj_Rst.V_GsmFee;
								
								if ((V_GsmCust.size()<=0) /*|| (V_GsmFee.size()<=0)*/) {
									ST_StrErrCode="查询结果为空,不存在,返回-2 ";
									St_RtnResonps+=ST_StrErrCode+"'>";		//查询结果的transite值长度为0,结果正确,仅仅没有查到相关值,返回0
									}
						 		else{
									ST_StrErrCode="0";
									St_RtnResonps+=ST_StrErrCode+"'> ";
									
									XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符
								  String ST_StrTmp=new String("");
									
									for (i=0;i<V_GsmCust.size();i++){
										
										System.out.println("AAA"+V_GsmCust.size());
										St_RtnResonps+="<servlettrade ";
										GsmCust_Value=(GsmCust)V_GsmCust.elementAt(i);
										int point=0;
										
										//把查询结果放到XML中返回
										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp=GsmCust_Value.Cust_id;
										if (ST_StrTmp==null) ST_StrTmp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";
					
										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp=GsmCust_Value.User_name;
										if (ST_StrTmp==null) ST_StrTmp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";
					
										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp=GsmCust_Value.Gsm_no;
										if (ST_StrTmp==null) ST_StrTmp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";
					 
										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp = GsmCust_Value.Serial_no;
										if (ST_StrTmp==null) ST_StrTmp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";
										
										
										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp=GsmCust_Value.Sim_id;
										if (ST_StrTmp==null) ST_StrTmp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";
					 
										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp = GsmCust_Value.Cust_type;
										if (ST_StrTmp==null) ST_StrTmp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";					
															
															
										//查询结果放置结束
										
										St_RtnResonps+="/>";
										}
									
									
									
										/*for (i=0;i<V_GsmFee.size();i++){                                   										
										St_RtnResonps+="<servletfee ";                									  
										GsmFee_Value=(GsmFee)V_GsmFee.elementAt(i);  									  
										int point=0;                                    									  
										                                                									  
										//把查询结果放到XML中返回                       									  
										St_RtnResonps+=ST_OutXMLDetail[point++];    									  
										ST_StrTmp=GsmFee_Value.fee_type;                 									  
										if (ST_StrTmp==null) ST_StrTmp="";              									  
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);       									  
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();       									  
										St_RtnResonps+="='"+ ST_StrTmp + "' ";          									  
					                                                          									  
										St_RtnResonps+=ST_OutXMLDetail[point++];    									  
										ST_StrTmp=GsmFee_Value.fee_amount;                									  
										if (ST_StrTmp==null) ST_StrTmp="";              									  
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);       									  
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();       									  
										St_RtnResonps+="='"+ ST_StrTmp + "' ";       									  
					                                                          									  
										//查询结果放置结束                            									  
										St_RtnResonps+="/>";
										                            									  
										}*/
								
								
										
										   
									}
								}
							}
					}
				//ejbTransSite_tmp.remove();
			}
		St_RtnResonps+="</serversystem>";
		System.out.println(St_RtnResonps);
		PrintWriter responseWriter = resp.getWriter();
		responseWriter.println(St_RtnResonps);
		}
	catch (Exception e) {
		System.out.println(e.toString());
		e.printStackTrace();
		PrintWriter responseWriter1 = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		St_RtnResonps="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
		St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
		ST_StrErrCode="服务器小应用程序Xt_0101异常,返回-4!";
		St_RtnResonps+=ST_StrErrCode+"'>";							//异常,返回-4
		St_RtnResonps+="</serversystem>";
		System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
