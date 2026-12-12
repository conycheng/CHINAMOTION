/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package servlet.cm.ebms.cmc.bul;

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

public class Bul_0202 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_bu1_1.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"subject",		          //发布标题
											"sender",    	          //发布人
											"b_open", 		          //是否公开，原始1-公开,非1不公开，查询返回界面上用是否表示
											"content" 		          //内容
											};
 	
 	private static final String[] ST_StrInXMLConditions={ //上传的要修改的数据的DTD条件
											"b_date",
											"subject",
											"sender"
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
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Bul_0202"));
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";
	try{
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
		if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
			ST_StrErrCode="上传结果为空值,不存在,返回-3";
			St_RtnResonps+=ST_StrErrCode+"'>";
			}
		else{
			IN_Count=new Integer(0);
//...........................................................................
			//以下是CACheck的公用模块,2001-5-20 "f02"表示你的功能操作代码,如功能"采购查询"的代码是f02
			if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"bul002")) return;
			//以上是CACheck的公用模块,2001-5-20
//...........................................................................			
			Context ctx = getInitialContext();
			String[][] ST_ResultDatas=GetOneElement.getValues("clienttrade",Hashtable_Trade);
			ejbBulletinQryBean ejbBulletinQryBean_Tmp1=new ejbBulletinQryBean();
			BulletinUnit BulletinUnit_Tmp = new BulletinUnit();
			j=0;
			BulletinUnit_Tmp.setSubject(ST_ResultDatas[0][j++]);
			BulletinUnit_Tmp.setSender(ST_ResultDatas[0][j++]);
			BulletinUnit_Tmp.setB_Open(ST_ResultDatas[0][j++]);
			BulletinUnit_Tmp.setContent(BulletinReplace.BulletinRepPos(ST_ResultDatas[0][j++]));

			BulletinUnit BulletinUnit_Con = new BulletinUnit();
			String[][] ST_ConditonDatas=GetOneElement.getValues("clientcondition",Hashtable_Trade);
			j=0;
			BulletinUnit_Con.setB_Date(ST_ConditonDatas[0][j++]);
			BulletinUnit_Con.setSubject(ST_ConditonDatas[0][j++]);
			BulletinUnit_Con.setSender(ST_ConditonDatas[0][j++]);
			
			ctBulletinQry ctBulletinQry_Rst=ejbBulletinQryBean_Tmp1.UpdateBulletin(BulletinUnit_Con,BulletinUnit_Tmp);
			if (ctBulletinQry_Rst==null){
				ST_StrErrCode="返回值为空！";
				St_RtnResonps+=ST_StrErrCode+"'>";//更新结果为空,不存在,返回-1
				}
			else {
				if (ctBulletinQry_Rst.i_result !=0 ){
			 		//System.out.println(" the error is "+ctBulletinQry_Rst.ST_ErrorMsg);
					St_RtnResonps+=ctBulletinQry_Rst.ST_ErrorMsg+"'>";//更新结果的雇员值为空,不存在,返回-1
					}
				else{
					St_RtnResonps+="0'>";//成功
					}
				}
			}	
			St_RtnResonps+="</serversystem>";
			System.out.println(St_RtnResonps);
			PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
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
		responseWriter1.println(St_RtnResonps);
		}
	}
}
