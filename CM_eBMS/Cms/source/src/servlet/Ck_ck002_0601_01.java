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
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.billdetail.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;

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


public class Ck_ck002_0601_01 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
  private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_ck002_0601_01.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
											};
	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
											"stock_name",    // 店面名称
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
	//System.out.println("1+++++++++++++++");
  String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");
  XmlHandler XmlHandler_Handle = new XmlHandler();
	//System.out.println("2+++++++++++++++");
  Integer IN_Count=new Integer(0);
 	int i=0,j;
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Ck_ck002_0601_01"));
	//System.out.println("3+++++++++++++++");
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
    St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";//0'>
	try{
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
	  resp.setContentType("text/xml;charset=gb2312");

/////////////////////////////////////////////////////////////////////////////////////////////////
		if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
//			ST_StrErrCode="-3";
			ST_StrErrCode="您必须上传数据！";
			St_RtnResonps+=ST_StrErrCode+"'>";
			}
		else{
		if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"Ck00206")) return;
				   IN_Count=new Integer(0);
				   Vector Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);
				   Vector Vector_Value2 = new Vector();
				   for (i=0;i<Vector_Value1.size()-1;i++){
					XmlDtdAttObj XmlDtdAttObj_Value = (XmlDtdAttObj)Vector_Value1.elementAt(i);
					Vector_Value2.add((Object)XmlDtdAttObj_Value);
					}
				   CACheck CACheck_CA=new CACheck(Vector_Value2);

			String ST_Temp = new String("");
			
			String ST_Moveout	 = new String("");
			String ST_Movein  = new String("");
			String ST_Stono=new String("");
			String ST_Trandate=new String("");
			String ST_UserID=new String("");

			XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl("");

			String[][] ST_TmpValues=GetOneElement.getValues("clienttrade", Hashtable_Trade);
			if (ST_TmpValues!=null && ST_TmpValues.length>=1 &&  ST_TmpValues[0].length>=3)
			{	
				ST_Moveout		= ST_TmpValues[0][0];
				ST_Movein		= ST_TmpValues[0][1];
				ST_Trandate	= ST_TmpValues[0][2];
			}
			XmlDtdAttObj XmlDtdAttObj_Value =(XmlDtdAttObj) Vector_Value1.elementAt(0);
			ST_UserID = XmlDtdAttObj_Value.getDtdAttValue();		//制单人

//System.out.println("========================ST_Moveout="+ST_Moveout);
//System.out.println("========================ST_Movein="+ST_Movein);
//System.out.println("========================ST_Trandate="+ST_Trandate);
//System.out.println("========================ST_UserID="+ST_UserID);

			Displace Displace_Temp = new Displace();
			ctDisplaceQuery ctResult_Rst = Displace_Temp.qryHead(ST_Moveout, ST_Movein, ST_Trandate);
		
			if (ctResult_Rst==null)
			{
				St_RtnResonps+=ctResult_Rst.ST_ErrorMsg+"'>";//查询结果为空,不存在,返回-1
				//System.out.println("4");
			}
			else 
			{
					//System.out.println("5");
					if (ctResult_Rst.i_result !=0 )
					{
				 		//System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
						St_RtnResonps+=ctResult_Rst.ST_ErrorMsg+"'>";//查询结果的transite值为空,不存在,返回-1
					}
					else
					{
						ST_StrErrCode="0";
						St_RtnResonps+=ST_StrErrCode+"'> ";

//					 		if (ctResult_Rst.orderbill==null){
//					 			//System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
//								St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的雇员值为空,不存在,返回-1
//								}
							
					    St_RtnResonps+="<servletheadtrade";
						ST_Temp = ctResult_Rst. displace_head.getFrom_Store_Name();
						if (ST_Temp==null) ST_Temp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
						ST_Temp=XmlStrRepl_Tmp1.beginReplace();
						St_RtnResonps+=" stock_name='"+ST_Temp+ "' ";
					    St_RtnResonps+=" />";

					    St_RtnResonps+=" <servletheadtrade ";
						ST_Temp = ctResult_Rst. displace_head.getTo_Store_Name();
						if (ST_Temp==null) ST_Temp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
						ST_Temp=XmlStrRepl_Tmp1.beginReplace();
						St_RtnResonps+=" stock_name='"+ST_Temp+ "' ";
					    St_RtnResonps+=" />";
                   }
			}       

			PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
//		    St_RtnResonps+="<servletheadtrade moveoutname='概念店' moveinname='东都'  />";
/////////////////////////////////////////////////////////////////////////////////////////////////
//		PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
//	    St_RtnResonps+="<servletheadtrade stock_name='概念店'  />";
//	    St_RtnResonps+="<servletheadtrade stock_name='东都'  />";

    St_RtnResonps+="</serversystem>";
		//System.out.println(St_RtnResonps);
		responseWriter.println(St_RtnResonps);
		}
	}

	catch (Exception e) {
		//System.out.println(e.toString());
		PrintWriter responseWriter1 = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		St_RtnResonps="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
		St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
		ST_StrErrCode="异常,返回-4";
		St_RtnResonps+=ST_StrErrCode+"'>";//
		St_RtnResonps+="</serversystem>";
		//System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
