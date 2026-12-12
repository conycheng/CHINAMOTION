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

public class Ck_010102 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
  private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_ck010102_01.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
											};

	private static final String[] ST_OutXMLFiledHeadDatas={//返回的DTD文档格式
											"stor_rec_no",
											"stor_rec_time",
											"stoc_no",
											"stor_id",
											"dhsj",
											"supply_id",
											"stor_rec_mark"
											};
	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
											"model_id",
											"model_name",
											"dw",
											"jhsl",
											"store_in_det_count",
											"sotre_batch_validdate",
											"bz",
											"rklx",
											"splx",
											"count"
											};

	private static final String[] ST_OutXMLFiledDetailDatas={//返回的DTD文档格式
											"serial_no",
											"class_id",
											"quantity"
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
	if (ctx ==null ) System.out.println(" Error!!!!!!!!!!!!!!11");
	return ctx;
	}

public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
	  resp.setContentType("text/xml;charset=gb2312");
	this.ST_ServerURL = new HttpUtils().getRequestURL(req).toString();
  String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");
  XmlHandler XmlHandler_Handle = new XmlHandler();
  Integer IN_Count=new Integer(0);
 	int i=0,j;
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Ck_010102"));
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";//0'>
	try{
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();

		if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
			ST_StrErrCode="-3";
			St_RtnResonps+=ST_StrErrCode+"'>";
			}
		else{
    if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"ck00101")) return;
		Vector Vector_trans=new Vector();  
		String[][] ST_TmpValues=GetOneElement.getValues("clienttrade",Hashtable_Trade);
		//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][1]);
		//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][2]);



			//开始调用EJB
			//Context ctx = getInitialContext();
			//ejbStoreInBean ejbStoreInHome_tmp = new ejbStoreInBean();
			//ejbStoreInHome home = (ejbStoreInHome) ctx.lookup("jndiStoreInBean");
			//ejbStoreInRemote ejbStoreInRemote_This = home.create(CACheck_CA);
			//ctQryStoreLevel ctResult_Rst=ejbStoreInRemote_This.inpOrderBill(ST_ResultDatas[2]);

			//ejbTransSite ejbStoreInBean		
			//TransSite OrderBill 
			//ctQryTransSite ctQryStoreLevel
			
			
			ejbStoreInBean ejbStoreInBean_tmp = new ejbStoreInBean();
			OrderBill OrderBill_Value;
			String ST_Type=new String("");
			
			ctQryStoreLevel ctResult_Rst=ejbStoreInBean_tmp.inpOrderBill(ST_TmpValues[0][2],ST_TmpValues[0][1]);
			ST_StrErrCode=ctResult_Rst.ST_ErrorMsg;
			//System.out.println("3++++");
			if (ctResult_Rst==null){
				St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
				//System.out.println("4");
				}
			else {
					//System.out.println("5");
					if (ctResult_Rst.i_result !=0 ){
				 		//System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
						St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的transite值为空,不存在,返回-1
						}
					else{
					 		if (ctResult_Rst.orderbill==null){
					 			//System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
								St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的雇员值为空,不存在,返回-1
								}
							else{
							int i_point=0;
									ST_StrErrCode="0";

									St_RtnResonps+=ST_StrErrCode+"'> ";

            
              XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符
              String ST_StrTmp=new String("");

              St_RtnResonps+="<servletheadtrade ";

              St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++];
              ST_StrTmp=ctResult_Rst.ST_InBill;
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++];
              ST_StrTmp=ctResult_Rst.ST_ThisDate;
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++];
              ST_StrTmp=ctResult_Rst.orderbill.getBillid();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              
              St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++];
              ST_StrTmp=ST_TmpValues[0][0];
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              
              St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++];
              ST_StrTmp=ctResult_Rst.orderbill.getStore_Date();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              
              St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++];
              ST_StrTmp=ctResult_Rst.orderbill.getSupplyName();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++];
              ST_StrTmp=ctResult_Rst.orderbill.getRemark();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="/>";

						Vector Vector_Tmp1=ctResult_Rst.orderbill.getOrderDetail();
						for (i=0;i<Vector_Tmp1.size();i++){

              St_RtnResonps+="<servlettrade "; 
							i_point=0;
							OrderBillDetail OrderBillDetail_tmp1=(OrderBillDetail)Vector_Tmp1.elementAt(i);

              St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
              ST_StrTmp=OrderBillDetail_tmp1.getModelcode();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
              ST_StrTmp=OrderBillDetail_tmp1.getModelName();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
              ST_StrTmp=OrderBillDetail_tmp1.getModelUnit();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
              ST_StrTmp=""+OrderBillDetail_tmp1.getQuantity();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
              ST_StrTmp="0";
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
              ST_StrTmp="0";
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
              ST_StrTmp="";
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
              ST_StrTmp=""+OrderBillDetail_tmp1.getPrice();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			


if (OrderBillDetail_tmp1.getModelType().equals("01"))
{
St_RtnResonps+=ST_OutXMLFiledDatas[i_point++]+"='一类' ";
}
if (OrderBillDetail_tmp1.getModelType().equals("02"))
{
St_RtnResonps+=ST_OutXMLFiledDatas[i_point++]+"='二类' ";
}
if (OrderBillDetail_tmp1.getModelType().equals("03"))
{
St_RtnResonps+=ST_OutXMLFiledDatas[i_point++]+"='三类' ";
}
St_RtnResonps+=ST_OutXMLFiledDatas[i_point++]+"='0' ";
St_RtnResonps+="/>";							
							}


										}
								}
							}
      St_RtnResonps+="</serversystem>";
      PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
      //System.out.println("St_RtnResonps  is "+St_RtnResonps);
      responseWriter.println(St_RtnResonps);
		}
	}
	catch (Exception e) {
		//System.out.println(e.toString());
		PrintWriter responseWriter1 = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		St_RtnResonps="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
		St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
		ST_StrErrCode="后台服务异常出错-4 Ck_010102";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		//System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
