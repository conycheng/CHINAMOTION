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

public class Cg_001_4444777 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_cg001_4444777.dtd");

	private String ST_ServerURL=new String("");
	private String parserClass;

 	private static final String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
 	                  "stoc_maker"          ,
										"stoc_no"             ,
										"stor_id"             ,
										"supply_id"           ,
										"stoc_date"           ,
										"contract_id"         ,
										"stoc_goods_num"      ,
										"stoc_goods_amount"   ,
										"mark"                
									    };


 	private static final String[] ST_StrInXMLFiledDataDetails={ //上传的明晰数据的DTD文档格式
										"class_id"					,
										"class_id_name"       ,
										"quantity"            ,
										"sin_price"           ,
										"protect_price"       ,
										"account_date"        ,
										"validdate"           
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

  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Cg_001_4444777"));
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
//...........................................................................
			//以下是CACheck的公用模块,2001-5-20 "f02"表示你的功能操作代码,如功能"采购查询"的代码是f02
			//if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"f02")) return;
			if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"cg00104")) return;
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
			OrderBill OrderBill_Value=new OrderBill();
			i=0;

			XmlDtdAttObj XmlDtdAttObj_Value =(XmlDtdAttObj) Vector_Value1.elementAt(0);
			OrderBill_Value.setMaker			  (SLWFNew.nS2S(St_ArrayValue1[0][i++]));		//制单人
			OrderBill_Value.setBillid				(SLWFNew.nS2S(St_ArrayValue1[0][i++]));//单号:  
			OrderBill_Value.setStore_ID			(SLWFNew.nS2S(St_ArrayValue1[0][i++]));//到货仓库:  
			OrderBill_Value.setSupplyId			(SLWFNew.nS2S(St_ArrayValue1[0][i++]));//供货商:  
			//System.out.println("St_ArrayValue1[0][i] is "+St_ArrayValue1[0][i]);
			//OrderBill_Value.setOrderDate		(St_ArrayValue1[0][i++]);//到货日期:  
			//OrderBill_Value.setBillDate		(SLWFNew.nS2S(St_ArrayValue1[0][i++]));//到货日期:  
			//2001.5.22
			OrderBill_Value.setStore_Date		(SLWFNew.nS2S(St_ArrayValue1[0][i++]));//到货日期:  
			OrderBill_Value.setInvoiceid		(SLWFNew.nS2S(St_ArrayValue1[0][i++]));//合同号:  
			OrderBill_Value.setQuantity			(SLWFNew.nS2L(St_ArrayValue1[0][i++]));//采购总量:  
			OrderBill_Value.setPayment			(SLWFNew.nS2F(St_ArrayValue1[0][i++]));//总金额:  			
			//OrderBill_Value.setQuantity			(new Long(St_ArrayValue1[0][i++]));//采购总量:  
			//OrderBill_Value.setPayment			(new Float(St_ArrayValue1[0][i++]));//总金额:  
			OrderBill_Value.setRemark				(SLWFNew.nS2S(St_ArrayValue1[0][i++]));//其他说明:  
			OrderBill_Value.setDelete			  (new Integer(0));//if delete=0 
			String ST_MasterID=SLWFNew.nS2S(St_ArrayValue1[0][1]);//定单编号
			System.out.println("ST_MasterID is "+ST_MasterID);
			
			Vector Vector_Detail=new Vector();
			St_ArrayValue1=GetOneElement.getValues("clienttradedetail",Hashtable_Trade);
			for (i=0;i<St_ArrayValue1.length;i++){
				int i_Icounts1=0;
				OrderBillDetail OrderBillDetail_Temp1=new OrderBillDetail();
				OrderBillDetail_Temp1.setBillid			( ST_MasterID );//定单编号
				OrderBillDetail_Temp1.setSerialNo(new Integer(i+1));//明细序列号
				OrderBillDetail_Temp1.setModelcode	( SLWFNew.nS2S(St_ArrayValue1[i][i_Icounts1++]));//品类编码
				OrderBillDetail_Temp1.setModelName	( SLWFNew.nS2S(St_ArrayValue1[i][i_Icounts1++]));//品类编码Name
				OrderBillDetail_Temp1.setQuantity		( SLWFNew.nS2L(St_ArrayValue1[i][i_Icounts1++]));//商品数量
				OrderBillDetail_Temp1.setPrice			( SLWFNew.nS2F(St_ArrayValue1[i][i_Icounts1++]));//商品单价
				OrderBillDetail_Temp1.setProtected	( SLWFNew.nS2F(St_ArrayValue1[i][i_Icounts1++]));//价格保护
				//OrderBillDetail_Temp1.setQuantity		( new Long(St_ArrayValue1[i][i_Icounts1++]));//商品数量
				//OrderBillDetail_Temp1.setPrice			( new Float(St_ArrayValue1[i][i_Icounts1++]));//商品单价
				//OrderBillDetail_Temp1.setProtected	( new Float(St_ArrayValue1[i][i_Icounts1++]));//价格保护				
				OrderBillDetail_Temp1.setInvoiceDate( SLWFNew.nS2S(St_ArrayValue1[i][i_Icounts1++]));//帐期时间
				OrderBillDetail_Temp1.setValidate		( SLWFNew.nS2S(St_ArrayValue1[i][i_Icounts1++]));//有效日期
				Vector_Detail.add(OrderBillDetail_Temp1);
				}
			OrderBill_Value.setOrderDetail(Vector_Detail);
			
			//开始调用EJB
			//Context ctx = getInitialContext();
//		ejbOrderBillHome home = (ejbOrderBillHome) ctx.lookup("ejbOrderBills");
//		ejbOrderBillRemote ejbEmployee_This = home.create();//CACheck_CA
//		ctQryEmployee ctQryEmployee_Rst=ejbEmployee_This.qryEmployee(ST_ResultDatas[0],ST_ResultDatas[1],ST_ResultDatas[2]);
		
		ejbOrderBillBean ejbOrderBillBean_Tmp1=new ejbOrderBillBean();
		ctResult ctResult_Rst=ejbOrderBillBean_Tmp1.updateOrderBill(OrderBill_Value);
		
		if (ctResult_Rst==null){
			ST_StrErrCode="返回值为空！";
			St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
			}
		else {
			if (ctResult_Rst.i_result !=0 ){
		 		System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
				St_RtnResonps+=ctResult_Rst.ST_ErrorMsg+"'>";//查询结果的雇员值为空,不存在,返回-1
				}
				else	{
					St_RtnResonps+=ctResult_Rst.i_result+"'>";//查询结果的雇员值为空,不存在,返回-1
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
