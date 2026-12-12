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

public class Ck_ck005_0201_01 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
  private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_ck005_0201_01.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
											};
	
	private static final   String[] ST_StrOutXMLFiledDatas1={ //返回的数据的DTD文档格式
											"stock_name",    // 店面名称
											"trandate"	
										};

	private static final   String[] ST_StrOutXMLFiledDatas2={ //返回的数据的DTD文档格式
											"good_no",
											"good_name",
											"good_dw",
											"good_qty",
											"good_qty2",
											"good_memo"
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
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Ck_ck005_0201_01"));
	//System.out.println("31+++++++++++++++");

	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";//0'>

	try{
			//System.out.println("41+++++++++++++++");
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
	//System.out.println("42+++++++++++++++");
	java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
	//System.out.println("42+++++++++++++++");

/////////////////////////////////////////////////////////////////////////////////////////////////
		if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
//			ST_StrErrCode="-3";
			ST_StrErrCode="您必须上传数据！";
			St_RtnResonps+=ST_StrErrCode+"'>";
			}
		else{
		if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"Ck00502")) return;
		
					String ST_Temp=new String("");
					String ST_Transite	 = new String("");
					Vector Vector_Detail = new Vector();
					StoreHead StoreHead_Temp = new StoreHead();

				   IN_Count=new Integer(0);
				   Vector Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);
				   Vector Vector_Value2 = new Vector();
				   for (i=0;i<Vector_Value1.size()-1;i++){
					XmlDtdAttObj XmlDtdAttObj_Value = (XmlDtdAttObj)Vector_Value1.elementAt(i);
					Vector_Value2.add((Object)XmlDtdAttObj_Value);
				}
				 CACheck CACheck_CA=new CACheck(Vector_Value2);


					String[][] ST_TmpValues=GetOneElement.getValues("clienttrade", Hashtable_Trade);
					if (ST_TmpValues!=null && ST_TmpValues.length>=1 && ST_TmpValues[0].length>=1) 
					ST_Transite		= ST_TmpValues[0][0];

					StoreCheck StoreCheck_FromBack = new StoreCheck();
					ctStoreQuery ctResult_Rst = StoreCheck_FromBack.qryStore(ST_Transite, true, "");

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
						StoreHead_Temp = ctResult_Rst. store_head;
						Vector_Detail = ctResult_Rst.v_Store_Detail;

						if (StoreHead_Temp==null) {
							//System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
							St_RtnResonps+=ctResult_Rst.ST_ErrorMsg+"'>";//主表为空
						}
						else if (Vector_Detail==null || Vector_Detail.size()<=0) {
							//System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
							St_RtnResonps+=ctResult_Rst.ST_ErrorMsg+"'>";//子表为空
						}
						
						else {
								ST_StrErrCode="0";
								St_RtnResonps+=ST_StrErrCode+"'> ";
								XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); file://替换特殊字符

							   St_RtnResonps+="<servletheadtrade ";
							   ST_Temp = ctResult_Rst. store_head.getStore_Name();
								if (ST_Temp==null) ST_Temp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
								ST_Temp=XmlStrRepl_Tmp1.beginReplace();
							   St_RtnResonps+=" stock_name='"+ST_Temp+ "'";
							   
							   ST_Temp = ctResult_Rst. store_head.getPrint_Date();
								if (ST_Temp==null) ST_Temp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
								ST_Temp=XmlStrRepl_Tmp1.beginReplace();
//								ST_Temp=ST_Temp.substring(0,9);
							   St_RtnResonps+=" trandate='"+ST_Temp+ "'";
							   
							   St_RtnResonps+=" />";

								// 子表
								for (i=0; i<Vector_Detail.size(); i++) {
										St_RtnResonps+="<servlettrade ";
										StoreCheckDetail StoreCheckDetail_Temp = (StoreCheckDetail)Vector_Detail.elementAt(i);
										int point=0;

										 // 1、商品编码
										St_RtnResonps+=ST_StrOutXMLFiledDatas2[point++];
										ST_Temp=StoreCheckDetail_Temp.getProduct_Code();
										if (ST_Temp==null) ST_Temp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
										ST_Temp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_Temp + "' ";   
								  
										 // 2、商品名称
										St_RtnResonps+=ST_StrOutXMLFiledDatas2[point++];
										ST_Temp=StoreCheckDetail_Temp.getProduct_Name();
										if (ST_Temp==null) ST_Temp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
										ST_Temp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_Temp + "' ";   

										 // 3、单位
										St_RtnResonps+=ST_StrOutXMLFiledDatas2[point++];
										ST_Temp=StoreCheckDetail_Temp.getProduct_Unit();
										if (ST_Temp==null) ST_Temp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
										ST_Temp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_Temp + "' ";   

										 // 4、数量
										St_RtnResonps+=ST_StrOutXMLFiledDatas2[point++];
//										ST_Temp = " ";
										ST_Temp=Long.toString( StoreCheckDetail_Temp.getProduct_Quantity() );
										if (ST_Temp==null) ST_Temp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
										ST_Temp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_Temp + "' ";   

										 // 5、实际数量
										St_RtnResonps+=ST_StrOutXMLFiledDatas2[point++];
										ST_Temp = "0";
//										ST_Temp=Long.toString( StoreCheckDetail_Temp.getProduct_Quantity() );
//										if (ST_Temp==null) ST_Temp="";
//										XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
//										ST_Temp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_Temp + "' ";   

										 // 6、备注
										St_RtnResonps+=ST_StrOutXMLFiledDatas2[point++];
										ST_Temp=StoreCheckDetail_Temp.getRemark();
										if (ST_Temp==null) ST_Temp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
										ST_Temp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_Temp + "' ";   

								        St_RtnResonps+=" />";    
								}
						}								
                   }
			}       
/////////////////////////////////////////////////////////////////////////////////////////////////

	PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度

//	    St_RtnResonps+="<servletheadtrade stock_name='hello'  trandate='2001-5-1' />";
/**
	St_RtnResonps+="<servlettrade  good_no='111111'  good_name='诺基亚-3310'   good_dw='台'	 good_qty='1'   good_qty2 = '1' good_memo='aa' />";
	St_RtnResonps+="<servlettrade  good_no='111112'  good_name='飞利浦-969'		good_dw='台'	good_qty='12'   good_qty2 = '12' good_memo='aa'  />";
	St_RtnResonps+="<servlettrade  good_no='111113'  good_name='爱立信-T18SC-1电1充'  good_dw='盒'	 good_qty='6'   good_qty2 = '6' good_memo='aa'  />";
	St_RtnResonps+="<servlettrade  good_no='111114'  good_name='阿尔卡特-301-1电1充'	good_dw='盒'	 good_qty='8'   good_qty2 = '8' good_memo='aa'  />";
	St_RtnResonps+="<servlettrade  good_no='111117'  good_name='TCL特灵通-999D（宝石版）'	 good_dw='部'	 good_qty='1'   good_qty2 = '1' good_memo='aa'  />";
	St_RtnResonps+="<servlettrade  good_no='111134'  good_name='MOTOROLA-LF2000-WWW-1电1充'   good_dw='盒'  good_qty='1'    good_qty2 = '1' good_memo='aa'  />";
	St_RtnResonps+="<servlettrade  good_no='111119'  good_name='GVC-168F'  good_dw='辆'	good_qty='1'    good_qty2 = '1' good_memo='aa'  />";
	St_RtnResonps+="<servlettrade  good_no='111211'  good_name='NEC-DB3300-1电1充'	 good_dw='盒'	 good_qty='1'   good_qty2 = '1' good_memo='aa'  />";
	St_RtnResonps+="<servlettrade  good_no='112111'  good_name='飞利浦-969'	 good_dw='台' 	good_qty='1'  good_qty2 = '1' good_memo='aa'   />";
	St_RtnResonps+="<servlettrade  good_no='121111'  good_name='康佳-3118'	 good_dw='台'		good_qty='1'  good_qty2 = '1' good_memo='aa'   />";
*/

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
