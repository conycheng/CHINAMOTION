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

public class Cg_010401delete extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_cg010401delete.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;
	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
                      "stor_no"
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
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Cg_010401delete"));
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";
	try{
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
	  resp.setContentType("text/xml");
		PrintWriter responseWriter = resp.getWriter(); 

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

//begin to combine
/*
			IN_Count=new Integer(1);
			Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);
			TransSite TransSite_Values=new TransSite();
			String[] ST_ResultDatas=new String[ST_InXMLFiledDatas.length+1];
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
			TransSite_Values.setID				(ST_ResultDatas[i++]);
			TransSite_Values.setName			(ST_ResultDatas[i++]);
*/
			
			Vector Vector_trans=new Vector();		
			for (i=1;i<Hashtable_Trade.size();i++){
				Vector Vector_element=new Vector();
				XmlDtdAttObj XmlDtdAttObj_element=new XmlDtdAttObj();
				Vector_element=(Vector)Hashtable_Trade.get(new Integer(i));
				XmlDtdAttObj_element=(XmlDtdAttObj)Vector_element.elementAt(0);
				Vector_trans.add(XmlDtdAttObj_element.getDtdAttValue());
			}
//end of combine

			//开始调用EJB
			System.out.println("ejb call ===========================AAA");
			//Context ctx = getInitialContext();
//			ejbOrderBillBeanHome home = (ejbOrderBillBeanHome) ctx.lookup("jndiTransSiteBean");
//			ejbOrderBillBeanRemote ejbOrderBillBean_tmp = home.create();
//			System.out.println("ejb call ===========================BBB");
//			ejbOrderBillBean ejbOrderBillBean_This = home.create(CACheck_CA);
//			ejbOrderBillBean ejbOrderBillBean_tmp = new ejbOrderBillBean();

			String ST_Type=new String("");
			ST_Type="1";
			
			ejbOrderBillBean ejbOrderBillBean_tmp = new ejbOrderBillBean();
			ctResult ctResult_Rst=ejbOrderBillBean_tmp.deleteOrderBill(Vector_trans,ST_Type);
			if (ctResult_Rst==null){
				ST_StrErrCode="查询结果为空,不存在,返回-1";
				St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
				}
			else{
				if (ctResult_Rst.i_result !=0 ){
			 		System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
			 		ST_StrErrCode="查询结果的transite值为空,不存在,返回-1";
					St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的transite值为空,不存在,返回-1
					}
				else{
					ST_StrErrCode="0";
					St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的transite值长度为0,结果正确,仅仅没有查到相关值,返回0
					}
//				ejbOrderBillBean_This.remove();
				}
			St_RtnResonps+="</serversystem>";
			System.out.println(St_RtnResonps);
//			PrintWriter responseWriter = resp.getWriter();
			responseWriter.println(St_RtnResonps);
			}
		}
	catch (Exception e) {
		System.out.println(e.toString());
		PrintWriter responseWriter1 = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		St_RtnResonps="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
		St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
		//ST_StrErrCode="异常,返回-4";
		ST_StrErrCode="异常,返回-4";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
