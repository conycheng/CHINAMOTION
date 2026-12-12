/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package servlet.cm.ebms.cmc.cg;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcejb.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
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

public class Cg_020112 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_cg020112_01.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
											};
	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
											"dm_id",    	               //店面ID
											"dm_desc"		           //店面描述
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
 	int i=0,j;
   this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Cg_020112"));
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
			
			//开始调用EJB
			//Context ctx = getInitialContext();
//		ejbTransSiteHome home = (ejbTransSiteHome) ctx.lookup("ejbTransSites");
//		ejbTransSiteRemote ejbEmployee_This = home.create();//CACheck_CA
//		ctQryEmployee ctQryEmployee_Rst=ejbEmployee_This.qryEmployee(ST_ResultDatas[0],ST_ResultDatas[1],ST_ResultDatas[2]);
		
		ejbTransSiteQueryBean ejbTransSiteQueryBean_Tmp1=new ejbTransSiteQueryBean();
		ctQryTransSite ctQryTransSite_Rst=ejbTransSiteQueryBean_Tmp1.qryTransSite("","","");
		
		if (ctQryTransSite_Rst==null){
			ST_StrErrCode="返回值为空！";
			St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
			}
		else {
			if (ctQryTransSite_Rst.i_result !=0 ){
		 		System.out.println(" the error is "+ctQryTransSite_Rst.ST_ErrorMsg);
				St_RtnResonps+=ctQryTransSite_Rst.ST_ErrorMsg+"'>";//查询结果的雇员值为空,不存在,返回-1
				}
			else{
			 		if (ctQryTransSite_Rst.V_TransSite==null){
			 			System.out.println(" the error is "+ctQryTransSite_Rst.ST_ErrorMsg);
						St_RtnResonps+=ctQryTransSite_Rst.ST_ErrorMsg+"'>";//查询结果的雇员值为空,不存在,返回-1
						}
					else{
						Vector V_TransSite=ctQryTransSite_Rst.V_TransSite;
						if (V_TransSite.size()<=0){
						ST_StrErrCode="查询结果为0,没有查到相关值,返回0";
						St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的雇员值长度为0,结果正确,仅仅没有查到相关值,返回0
						//St_RtnResonps+="<servlettrade/>";
						System.out.println("St_RtnResonps is "+St_RtnResonps);
						}
				 		else{
							ST_StrErrCode="0";
							St_RtnResonps+=ST_StrErrCode+"'> ";
							XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符
							String ST_StrTmp=new String("");							
							for (i=0;i<V_TransSite.size();i++){
								St_RtnResonps+="<servlettrade ";
								TransSite TransSite_Tmp1=(TransSite)V_TransSite.elementAt(i);
								int point=0;
								//结果放到XML中返回		
								//"dm_id",    	               //店面ID
								//"dm_desc"		           //店面描述
								// 1
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=TransSite_Tmp1.getTransSiteID();
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
													
								//	2
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=TransSite_Tmp1.getName();
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";								
								St_RtnResonps+="/>";																		
								}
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
	/*{
       XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
	   resp.setContentType("text/xml");
		PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		
		
		//St_RtnResonps+="<servlettrade stor_rec_no	 = '121' stor_name		 = '121' stor_rec_time	 = '121' pers_username	 = '121' stoc_no				 = '121' supply_name		 = '121' />";
		//St_RtnResonps+="<servlettrade stor_rec_no	 = '120' stor_name		 = '120' stor_rec_time	 = '120' pers_username	 = '120' stoc_no				 = '120' supply_name		 = '120' />";
		St_RtnResonps+="<servlettrade dm_id='1234' dm_desc='陵园西'/>";
		St_RtnResonps+="<servlettrade dm_id='1235' dm_desc='员村'/>";
		St_RtnResonps+="<servlettrade dm_id='1236' dm_desc='东都'/>";
		St_RtnResonps+="<servlettrade dm_id='1237' dm_desc='长提'/>";
		St_RtnResonps+="<servlettrade dm_id='1238' dm_desc='中山三'/>";
		St_RtnResonps+="<servlettrade dm_id='1239' dm_desc='桂花'/>";
		St_RtnResonps+="<servlettrade dm_id='1230' dm_desc='龟会'/>";		
		St_RtnResonps+="</serversystem>";
		System.out.println(St_RtnResonps);
		responseWriter.println(St_RtnResonps);
		}
	*/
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
