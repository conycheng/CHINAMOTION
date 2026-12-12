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

public class Xt_010202update extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_xt0101add.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;
	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
                      "pers_id",
                      "pers_name",
                      "pers_grade",
                      "pers_owner",
                      "pers_area",
                      "pers_tel",
                      "pers_leaderid",
                      "pers_property",
                      "pers_build",
                      "pers_staff",
                      "pers_location",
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
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Xt_010202update"));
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
			if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"Xt00103")) return;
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
			TransSite TransSite_Values=new TransSite();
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
			TransSite_Values.setTransSiteID				(ST_ResultDatas[i++]);
			TransSite_Values.setName			(ST_ResultDatas[i++]);
			TransSite_Values.setLevel			(ST_ResultDatas[i++]);
			TransSite_Values.setOwnerName	(ST_ResultDatas[i++]);
			TransSite_Values.setAreaID		(ST_ResultDatas[i++]);
			TransSite_Values.setPhone	(ST_ResultDatas[i++]);
			TransSite_Values.setManager		(ST_ResultDatas[i++]);
			TransSite_Values.setAttribute		(ST_ResultDatas[i++]);
			TransSite_Values.setBuildDate		(ST_ResultDatas[i++]);
			String ST_ClerkCount=new String("");
			ST_ClerkCount=ST_ResultDatas[i++];
			if ((ST_ClerkCount==null)||(ST_ClerkCount.equals(""))) ST_ClerkCount="0";
			TransSite_Values.setClerkCount	(new Integer(ST_ClerkCount));
			TransSite_Values.setAddress	(ST_ResultDatas[i++]);
			TransSite_Values.setRemark	(ST_ResultDatas[i++]);
//		TransSite_Values.setActorID	(ST_ResultDatas[i++]);
//		TransSite_Values.setDepart		(ST_ResultDatas[i++]);
//		TransSite_Values.setLevel		(Integer.valueOf(ST_ResultDatas[i++]).intValue());
//		TransSite_Values.setRemark  	(ST_ResultDatas[i++]);
//		TransSite_Values.setTransitID(ST_ResultDatas[i++]);
//		TransSite_Values.setMarried	(ST_ResultDatas[i++]);
//		TransSite_Values.setPwd			(ST_ResultDatas[i++]);

//		TransSite_Values.setActorID	("1"										);
//		TransSite_Values.setTransitID(null										);

			//开始调用EJB
			System.out.println("ejb call ===========================AAA");
			Context ctx = getInitialContext();
//			ejbTransSiteHome home = (ejbTransSiteHome) ctx.lookup("jndiTransSiteBean");
//			ejbTransSiteRemote ejbTransSite_tmp = home.create();
//			ejbTransSite ejbTransSite_This = home.create(CACheck_CA);
			ejbTransSite ejbTransSite_tmp = new ejbTransSite();
			TransSite TransSite_Value;
			String ST_Type=new String("");
			ST_Type="3";
			
			ctResult ctResult_Rst=ejbTransSite_tmp.updTransSite(TransSite_Values,ST_Type);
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
//				ejbTransSite_This.remove();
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
		ST_StrErrCode="服务器小应用程序Xt_010202update异常,返回-4!";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
