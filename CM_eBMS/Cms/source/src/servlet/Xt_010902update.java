/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package servlet.cm.ebms.cmc.xt;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcejb.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;

import server.cm.*;
import cm.ebms.cmc.cmcbusobj.customer.*;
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

public class Xt_010902update extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_xt0101add.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;
	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
                      "pers_custid",
                      "pers_sex", 
                      "pers_age", 
                      "pers_name", 
                      "pers_custtype", 
                      "pers_tel", 
                      "pers_indate", 
                      "pers_cardid", 
                      "pers_marry", 
                      "pers_career", 
                      "pers_address", 
                      "pers_memo"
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
  String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");
  XmlHandler XmlHandler_Handle = new XmlHandler();
  Integer IN_Count=new Integer(0);
 	int i=0,j;
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Xt_010902update"));
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";
	try{
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
	  resp.setContentType("text/xml;charset=gb2312");
		if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
			ST_StrErrCode="上传结果为空值,不存在,返回-3";
			St_RtnResonps+=ST_StrErrCode+"'>";
			}
		else{
			IN_Count=new Integer(0);

//...........................................................................
//...........................................................................
			//以下是CACheck的公用模块,2001-5-20 "f02"表示你的功能操作代码,如功能"采购查询"的代码是f02
			//if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"f02")) return;
			if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"Xt00109")) return;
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
			IN_Count=new Integer(1);
			Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);
			PersonalCustomer PersonalCustomer_Values=new PersonalCustomer();
			String[] ST_ResultDatas=new String[ST_InXMLFiledDatas.length+1];
			//System.out.println("+++Vector_Value1.size() is "+Vector_Value1.size());
			for (i=0;i<ST_InXMLFiledDatas.length;i++){
				for (j=0;j<Vector_Value1.size()-1;j++){
					XmlDtdAttObj XmlDtdAttObj_Value1 = (XmlDtdAttObj)Vector_Value1.elementAt(j);
					if (ST_InXMLFiledDatas[i].equals(XmlDtdAttObj_Value1.getDtdAttName())){
						ST_ResultDatas[i]=XmlDtdAttObj_Value1.getDtdAttValue();//找到匹配数据存储到ST_ResultDatas
						break;
						}
					}
				}

			i=0;

			PersonalCustomer_Values.setID				(ST_ResultDatas[i++]);
			PersonalCustomer_Values.setSex			(ST_ResultDatas[i++]);
			String ST_Age=new String("");
			ST_Age=ST_ResultDatas[i++];
			if ((ST_Age==null)||(ST_Age.equals(""))) ST_Age="0";			
			PersonalCustomer_Values.setAge			(new Integer(ST_Age));
			PersonalCustomer_Values.setName			(ST_ResultDatas[i++]);
			PersonalCustomer_Values.setType			(ST_ResultDatas[i++]);
			PersonalCustomer_Values.setTelNo	(ST_ResultDatas[i++]);
			PersonalCustomer_Values.setMemDate		(ST_ResultDatas[i++]);
			PersonalCustomer_Values.setIDCard		(ST_ResultDatas[i++]);
			PersonalCustomer_Values.setMarried		(ST_ResultDatas[i++]);
			PersonalCustomer_Values.setCareer		(ST_ResultDatas[i++]);
			PersonalCustomer_Values.setAddress	(ST_ResultDatas[i++]);
			PersonalCustomer_Values.setRemark	(ST_ResultDatas[i++]);
//		PersonalCustomer_Values.setActorID	(ST_ResultDatas[i++]);
//		PersonalCustomer_Values.setDepart		(ST_ResultDatas[i++]);
//		PersonalCustomer_Values.setLevel		(Integer.valueOf(ST_ResultDatas[i++]).intValue());
//		PersonalCustomer_Values.setRemark  	(ST_ResultDatas[i++]);
//		PersonalCustomer_Values.setTransitID(ST_ResultDatas[i++]);
//		PersonalCustomer_Values.setMarried	(ST_ResultDatas[i++]);
//		PersonalCustomer_Values.setPwd			(ST_ResultDatas[i++]);

//		PersonalCustomer_Values.setActorID	("1"										);
//		PersonalCustomer_Values.setTransitID(null										);

			//开始调用EJB
//			System.out.println("ejb call ===========================AAA");
//			Context ctx = getInitialContext();
//			ejbPersonalCustomerHome home = (ejbPersonalCustomerHome) ctx.lookup("jndiPersonalCustomerBean");
//			ejbPersonalCustomerRemote ejbPersonalCustomer_tmp = home.create();
//			System.out.println("ejb call ===========================BBB");
//			ejbPersonalCustomer ejbPersonalCustomer_tmp = home.create(CACheck_CA);
			ejbPersonalCustomer ejbPersonalCustomer_tmp = new ejbPersonalCustomer();
//			PersonalCustomer PersonalCustomer_Value;
			String ST_Type=new String("");
			ST_Type="2";
			
			ctResult ctResult_Rst=ejbPersonalCustomer_tmp.updPersonalCustomer(PersonalCustomer_Values,ST_Type);
			ST_StrErrCode=ctResult_Rst.ST_ErrorMsg;
			if (ctResult_Rst==null){
				St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
				}
			else{
				if (ctResult_Rst.i_result !=0 ){
			 		System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
					St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的store值为空,不存在,返回-1
					}
				else{
					ST_StrErrCode="0";
					St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的store值长度为0,结果正确,仅仅没有查到相关值,返回0
					}
//				ejbPersonalCustomer_This.remove();
				}
			St_RtnResonps+="</serversystem>";
			System.out.println(St_RtnResonps);
			PrintWriter responseWriter = resp.getWriter();
			responseWriter.println(St_RtnResonps);
			}
		}
	catch (Exception e) {
		System.out.println(e.toString());
		PrintWriter responseWriter1 = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		St_RtnResonps="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
		St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
		ST_StrErrCode="服务器小应用程序Xt_010902update异常,返回-4!";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
