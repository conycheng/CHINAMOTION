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

public class Cg_010202 extends HttpServlet{
    private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
    private static final String ST_ServerDTD=new String("dtd/out_cg010202.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"stor_no",
											"memo"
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

  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Cg_010202"));
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
//  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='0'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";
	try{
    XmlHandler_Handle.parseXML(req.getReader(), parserClass);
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
			if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"cg00102")) return;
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
//		ejbOrderBillHome home = (ejbOrderBillHome) ctx.lookup("ejbOrderBills");
//		ejbOrderBillRemote ejbEmployee_This = home.create();//CACheck_CA
//		ctQryEmployee ctQryEmployee_Rst=ejbEmployee_This.qryEmployee(ST_ResultDatas[0],ST_ResultDatas[1],ST_ResultDatas[2]);
		
		ejbOrderBillBean ejbOrderBillBean_Tmp1=new ejbOrderBillBean();
		//OrderBill OrderBill_Tmp1=new OrderBill();
		int i_Count=0;
		String[][] St_ArrayValue1=GetOneElement.getValues("clienttrade",Hashtable_Trade);
		//OrderBill_Tmp1.setBillid			(St_ArrayValue1[0][ i_Count++]);//定单编号
		//OrderBill_Tmp1.setRemark		(St_ArrayValue1[0][ i_Count++]);//备注信息
		Vector OrderBill_Tmp1 = new Vector();
		OrderBill_Tmp1.add(SLWFNew.nS2S(St_ArrayValue1[0][ i_Count++]));		//定单编号
		String ST_Type = new String("");
		ST_Type = SLWFNew.nS2S(St_ArrayValue1[0][ i_Count++]);//备注信息
				
		ctResult ctResult_Rst=new ctResult();
		ctResult_Rst.i_result =0;

		//System.out.println("cancelOrderBill Begin");
/*
2001.5.14 17:25PM
Cg_010202.java:105: Incompatible type for method. Can't convert cm.ebms.cmc.cmcbusobj.billobj.Or
derBill to java.util.Vector.
                ctResult_Rst=ejbOrderBillBean_Tmp1.cancelOrderBill(OrderBill_Tmp1, ST_Type);
                                                                   ^
1 error
*/		
		//ctResult_Rst=ejbOrderBillBean_Tmp1.updateOrderBill(OrderBill_Tmp1);
		//ctResult_Rst=ejbOrderBillBean_Tmp1.cancelOrderBill(OrderBill_Tmp1, ST_Type);
/*
2001.5.15 10:00AM
ctResult cancelOrderBill(Vector V_StringID,String ST_Type)
Vector V_StringID中放 定单号
String ST_Type   中放 作废原因
*/		
		ctResult_Rst=ejbOrderBillBean_Tmp1.cancelOrderBill(OrderBill_Tmp1, ST_Type);
		//System.out.println("cancelOrderBill End");
		
		if (ctResult_Rst==null){
			ST_StrErrCode="返回值为空！";
			St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
			}
		else {
				if (ctResult_Rst.i_result !=0 ){
		 			System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
					St_RtnResonps+=ctResult_Rst.ST_ErrorMsg+"'>";//查询结果的雇员值为空,不存在,返回-1
					}
				else{
					St_RtnResonps+="0'>";//查询结果的雇员值为空,不存在,返回-1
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
		//ST_StrErrCode="异常,返回-4";
		ST_StrErrCode="异常,返回-4";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
