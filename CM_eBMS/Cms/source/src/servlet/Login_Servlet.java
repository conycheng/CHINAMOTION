/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package servlet.cm.ebms.cmc;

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

public class Login_Servlet extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_login.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
                      "dianmian_id"	,	//仓库/店面号
                      "user_name"		,	//用户名
                      "password"			//用户密码	
											};

	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
                      "dianmian_id"	,	//仓库/店面号
                      "system_id"	,		//系统标志
                      "user_name"	,		//用户名
                      "password"	,		//用户密码
                      "client_ip"	,		//本地IP
                      "server_ip",			//远程IP
							 "user_name_cn",		// 取得营业员中文名称
 							 "store_name"  		// 取得营业点中文名称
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
	resp.setContentType("text/xml;charset=gb2312");	
	this.ST_ServerURL = new HttpUtils().getRequestURL(req).toString();
	String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");
	String ST_StrTmp="";
  XmlHandler XmlHandler_Handle = new XmlHandler();
  Integer IN_Count=new Integer(0);
 	int i=0,j;
 	int i_point=0;
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Login_Servlet"));
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";
	try{
    XmlHandler_Handle.parseXML(req.getReader(), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
		if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
			ST_StrErrCode="上传结果为空值,不存在,返回-3";
			St_RtnResonps+=ST_StrErrCode+"'>";
			}
		else{

			IN_Count=new Integer(0);
			String[] St_ArrayValue1 = new String[4];
			Vector Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);
			i=0;
			for (i=0;i<Vector_Value1.size()-1;i++){
				XmlDtdAttObj XmlDtdAttObj_Value = (XmlDtdAttObj)Vector_Value1.elementAt(i);
				St_ArrayValue1[i]=XmlDtdAttObj_Value.getDtdAttValue();
				}

			cm.Login Login_Temp = new cm.Login();
			ctLoginInfo ctLoginInfo_Tmp1 = new ctLoginInfo();
			i=0;
			if (St_ArrayValue1==null) System.out.println("St_ArrayValue1[0].length ");
      for (i=0;i<St_ArrayValue1.length-1;i++ )
      {
        System.out.println(i+"St_ArrayValue1[] is "+St_ArrayValue1[i]);
      }
      i=0;
      ctLoginInfo_Tmp1.setStoreId(St_ArrayValue1[i++]);
			ctLoginInfo_Tmp1.setUserName(St_ArrayValue1[i++]);
			ctLoginInfo_Tmp1.setPassword(St_ArrayValue1[i++]);
			ctLoginInfo_Tmp1 = Login_Temp.doLogin(ctLoginInfo_Tmp1);
			if (ctLoginInfo_Tmp1.i_result!=0){
				ST_StrErrCode=ctLoginInfo_Tmp1.ST_ErrorMsg;
				St_RtnResonps+=ST_StrErrCode+"'>";
				}
			else{
				ST_StrErrCode="0";
//if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"f02")) return;

				St_RtnResonps+=ST_StrErrCode+"'>";
				XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符				
				i_point=0;
				St_RtnResonps+="<servertrade ";
				//1
				St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
				ST_StrTmp=ctLoginInfo_Tmp1.getStoreId();
				if (ST_StrTmp==null) ST_StrTmp="";
				XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
				ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
				St_RtnResonps+="='"+ ST_StrTmp + "' ";	

				//2
				St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
				ST_StrTmp=ctLoginInfo_Tmp1.getSysId();
				if (ST_StrTmp==null) ST_StrTmp="";
				XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
				ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
				St_RtnResonps+="='"+ ST_StrTmp + "' ";	

				//3
				St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
				ST_StrTmp=ctLoginInfo_Tmp1.getUserName();
				if (ST_StrTmp==null) ST_StrTmp="";
				XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
				ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
				St_RtnResonps+="='"+ ST_StrTmp + "' ";	

				//4
				St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
				ST_StrTmp=ctLoginInfo_Tmp1.getPassword();
				if (ST_StrTmp==null) ST_StrTmp="";
				XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
				ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
				St_RtnResonps+="='"+ ST_StrTmp + "' ";	

				//5
				St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
				ST_StrTmp=ctLoginInfo_Tmp1.getLocalIP();
				if (ST_StrTmp==null) ST_StrTmp="http://localhost:7001/";
				XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
				ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
				St_RtnResonps+="='"+ ST_StrTmp + "' ";	

				//6
				St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
				ST_StrTmp=ctLoginInfo_Tmp1.getRemoteIP();
				if (ST_StrTmp==null) ST_StrTmp="http://localhost:7001/";
				XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
				ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
				St_RtnResonps+="='"+ ST_StrTmp + "' ";
				
				//操作人员姓名。
				St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
				ST_StrTmp=ctLoginInfo_Tmp1.getUserNameCN();
				if (ST_StrTmp==null) ST_StrTmp="";
				XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
				ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
				St_RtnResonps+="='"+ ST_StrTmp + "' ";
				
				//营业点中文名称
				St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
				ST_StrTmp=ctLoginInfo_Tmp1.getStoreName();
				if (ST_StrTmp==null) ST_StrTmp="";
				XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
				ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
				St_RtnResonps+="='"+ ST_StrTmp + "' ";
				
				

				St_RtnResonps+="/>";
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
