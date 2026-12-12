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

public class Cg_001_4444 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_cg001_4444.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
											};
	
	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
											"pers_username",				//制单人
											"stor_no",    	               //单号
											"stor_id",		                  //到货仓库
											"supply_id",                   //供货商
											"stoc_date", 		          //到货日期
											"stoc_bargain_no",                    //合同号
											"stoc_goods_num",              //采购总量
											"stoc_goods_amount",				//总金额
											"stoc_mark",				//其他说明
											"if_delete"				//作废否
											};
										
	private static final String[] ST_OutXMLFiledDataDetails={//返回的DTD文档格式
											"model_code",				//品类号
											"model_code_name",				//品类名称
											"stock_detail_count",				//数量
											"stock_detail_price",				//单价
											"stock_detail_price_protect",				//价格保护
											"stock_detail_pay_date",				//帐期
											"stock_detail_validdate"					//有效期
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
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Cg_001_4444"));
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
			
			//开始调用EJB
			////Context ctx = getInitialContext();
System.out.println("Before call ejb ............ "+ St_ArrayValue1[0][0]+"||"+St_ArrayValue1[0][1]+"||"+St_ArrayValue1[0][2] );

		
		ejbOrderBillBean ejbOrderBillBean_Tmp1=new ejbOrderBillBean();
		//ctQryOrderBill ctQryOrderBill_Rst=ejbOrderBillBean_Tmp1.queryOrderBill(St_ArrayValue1[0][0],St_ArrayValue1[0][1],St_ArrayValue1[0][2]);
		ctQryOrderBill ctQryOrderBill_Rst=ejbOrderBillBean_Tmp1.queryOrderBillOne(St_ArrayValue1[0][0],St_ArrayValue1[0][1],St_ArrayValue1[0][2]);
System.out.println("After call ejb ............ "+ctQryOrderBill_Rst.i_result );		
		if (ctQryOrderBill_Rst==null){
			ST_StrErrCode="返回值为空！";
			St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
			}
		else {
			if (ctQryOrderBill_Rst.i_result !=0 ){
		 		System.out.println(" the error is "+ctQryOrderBill_Rst.ST_ErrorMsg);
				St_RtnResonps+=ctQryOrderBill_Rst.ST_ErrorMsg+"'>";//查询结果的雇员值为空,不存在,返回-1
				}
			else{
			 		if (ctQryOrderBill_Rst.V_OrderBill==null){
			 			System.out.println(" the error is "+ctQryOrderBill_Rst.ST_ErrorMsg);
						St_RtnResonps+=ctQryOrderBill_Rst.ST_ErrorMsg+"'>";//查询结果的雇员值为空,不存在,返回-1
						}
					else{
						Vector V_OrderBill=ctQryOrderBill_Rst.V_OrderBill;
						if (V_OrderBill.size()<=0){
						ST_StrErrCode="没有查到相关值";
						St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的雇员值长度为0,结果正确,仅仅没有查到相关值,返回0
						//St_RtnResonps+="<servlettrade/>";
						System.out.println("St_RtnResonps is "+St_RtnResonps);
						}
				 		else{
							ST_StrErrCode="0";
							St_RtnResonps+=ST_StrErrCode+"'> ";
							XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符
							String ST_StrTmp=new String("");							
							St_RtnResonps+="<servlettrade ";
							OrderBill OrderBill_Tmp1=(OrderBill)V_OrderBill.elementAt(0);
							int i_point=0;
							//结果放到XML中返回		
							//
							//		1"stor_no",               单号      =getBillid()
							//		2"stor_id",              到货仓库  =getStore_ID()
							//		3"supply_id",              供货商    =getSupplyId()
							//		4"stoc_date",             到货日期  =getOrderDate()--getBillDate()
							//		5"stoc_bargain_no",        合同号    =getInvoiceid()
							//		6"stoc_goods_num",         采购总量  =getQuantity()
							//		7"stoc_goods_amount",   总金额    =getPayment()
							//		8"stoc_mark",          其他说明  =getRemark()
							//		9"if_delete",          作废否    =getDelete()
							//		10"pers_username"        制单人    =getMaker()
							//
							//St_RtnResonps+="<servlettrade stor_no = '123456'  	stor_id  = '123'  	supply_id = '123'  stoc_date = '2000-1-1'  stoc_bargain_no = '1234567890'  stoc_goods_num = '5000'  stoc_goods_amount = '5000'  	stoc_mark = 'test only'    	if_delete = 'N'  	pers_username = 'test' 	 />";	
							//	10
							St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
							ST_StrTmp=OrderBill_Tmp1.getMaker();
							if (ST_StrTmp==null) ST_StrTmp="";
							XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
							ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
							St_RtnResonps+="='"+ ST_StrTmp + "' ";	

							// 1
							St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
							ST_StrTmp=OrderBill_Tmp1.getBillid();
							if (ST_StrTmp==null) ST_StrTmp="";
							XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
							ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
							St_RtnResonps+="='"+ ST_StrTmp + "' ";			
												
							//	2
							St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
							ST_StrTmp=OrderBill_Tmp1.getStore_ID();
							if (ST_StrTmp==null) ST_StrTmp="";
							XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
							ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
							St_RtnResonps+="='"+ ST_StrTmp + "' ";								
							//	3
							St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
							ST_StrTmp=OrderBill_Tmp1.getSupplyId();
							if (ST_StrTmp==null) ST_StrTmp="";
							XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
							ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
							St_RtnResonps+="='"+ ST_StrTmp + "' ";																
							//	4								
							St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
							//ST_StrTmp=OrderBill_Tmp1.getOrderDate();
							//ST_StrTmp=OrderBill_Tmp1.getBillDate();
							//2001.5.22
							ST_StrTmp=OrderBill_Tmp1.getStore_Date();														
							if (ST_StrTmp==null) ST_StrTmp="";
							XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
							ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
							St_RtnResonps+="='"+ ST_StrTmp + "' ";			
							//	5
							St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
							ST_StrTmp=OrderBill_Tmp1.getInvoiceid();
							if (ST_StrTmp==null) ST_StrTmp="";
							XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
							ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
							St_RtnResonps+="='"+ ST_StrTmp + "' ";			
							//	6
							St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
							ST_StrTmp=OrderBill_Tmp1.getQuantity().toString();
							if (ST_StrTmp==null) ST_StrTmp="";
							XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
							ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
							St_RtnResonps+="='"+ ST_StrTmp + "' ";			
							//	7								
						
							St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
							Float temp_float = OrderBill_Tmp1.getPayment();
							if(temp_float ==null){
								ST_StrTmp= "";
							}else {
								ST_StrTmp=  temp_float.toString();
							}
							//
							//if (ST_StrTmp==null) ST_StrTmp="";
							XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
							ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
							St_RtnResonps+="='"+ ST_StrTmp + "' ";			
							//	8								
							St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
							ST_StrTmp=OrderBill_Tmp1.getRemark();
							if (ST_StrTmp==null) ST_StrTmp="";
							XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
							ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
							St_RtnResonps+="='"+ ST_StrTmp + "' ";																											
							//	9
							St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
							ST_StrTmp=OrderBill_Tmp1.getDelete().toString();
							if (ST_StrTmp==null) ST_StrTmp="";
							XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
							ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
							St_RtnResonps+="='"+ ST_StrTmp + "' ";	
							St_RtnResonps+="/>";														

							Vector V_OrderDetail=OrderBill_Tmp1.getOrderDetail();

							if (V_OrderDetail==null) {
								ST_StrErrCode="返回值为空！";
								St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1								
								}
							else {
System.out.println("Here .............ddd " + V_OrderDetail.size());																							
								for (i=0;i<V_OrderDetail.size();i++){
									St_RtnResonps+="<servlettradedetail ";
									OrderBillDetail OrderBillDetail_Tmp1=(OrderBillDetail)V_OrderDetail.elementAt(i);
									i_point=0;
									//结果放到XML中返回		
									//
									//		1"stor_no",    	               				//单号              
	 								//		2"stock_detail_sn",           				//定单明细序号        
	 								//		3"model_code",								//品类号        
	 								//    3a"model_code_name",				//品类名称               
	 								//		4"stock_detail_count",						//数量                 
	 								//		5"stock_detail_price",						//单价                 
	 								//		6"stock_detail_price_protect",			//价格保护     
	 								//		7"stock_detail_pay_date",				//帐期             
	 								//		8"stock_detail_validdate"					//有效期         
	 								//
									//St_RtnResonps+="<servlettrade stor_no = '123456'  	stor_id  = '123'  	supply_id = '123'  stoc_date = '2000-1-1'  stoc_bargain_no = '1234567890'  stoc_goods_num = '5000'  stoc_goods_amount = '5000'  	stoc_mark = 'test only'    	if_delete = 'N'  	pers_username = 'test' 	 />";	

									// 1
									//无单号										
									//	2
									//无定单明细序号     
									//	3
									St_RtnResonps+=ST_OutXMLFiledDataDetails[i_point++];
									ST_StrTmp=OrderBillDetail_Tmp1.getModelcode();
									if (ST_StrTmp==null) ST_StrTmp="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
									ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp + "' ";																
									//	3a
									St_RtnResonps+=ST_OutXMLFiledDataDetails[i_point++];
									ST_StrTmp=OrderBillDetail_Tmp1.getModelName();
									if (ST_StrTmp==null) ST_StrTmp="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
									ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp + "' ";																									
									//	4								
									St_RtnResonps+=ST_OutXMLFiledDataDetails[i_point++];
									
									// start Modify by Huaquan.Chen at 2002/01/24.
									//ST_StrTmp=OrderBillDetail_Tmp1.getQuantity().toString();
									//if (ST_StrTmp==null) ST_StrTmp="";
									Long temp_l = OrderBillDetail_Tmp1.getQuantity();
									if(temp_l==null){
										ST_StrTmp = "";
									}else {
										ST_StrTmp = temp_l.toString();
									}
									//end of Modify.
									
									
									
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
									ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp + "' ";			
									//	5
									St_RtnResonps+=ST_OutXMLFiledDataDetails[i_point++];
									// start Modify by Huaquan.Chen at 2002/01/24.
									//ST_StrTmp=OrderBillDetail_Tmp1.getPrice().toString();
									//if (ST_StrTmp==null) ST_StrTmp="";
									Float temp_f = OrderBillDetail_Tmp1.getPrice();
									if(temp_f == null){
										ST_StrTmp="";	
									}else {
										ST_StrTmp=temp_f.toString();
									}
									// end of Modify.
									
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
									ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp + "' ";			
									//	6
									St_RtnResonps+=ST_OutXMLFiledDataDetails[i_point++];
									// start Modify by Huaquan.Chen at 2002/01/24.
									//ST_StrTmp=OrderBillDetail_Tmp1.getProtected().toString();
									//if (ST_StrTmp==null) ST_StrTmp="";
									temp_f = OrderBillDetail_Tmp1.getProtected();
									if(temp_f == null){
										ST_StrTmp="";	
									}else {
										ST_StrTmp=temp_f.toString();
									}
									// end of modify.
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
									ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp + "' ";			
									//	7								
									St_RtnResonps+=ST_OutXMLFiledDataDetails[i_point++];
									ST_StrTmp=OrderBillDetail_Tmp1.getInvoiceDate();
									if (ST_StrTmp==null) ST_StrTmp="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
									ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp + "' ";			
									//	8								
									St_RtnResonps+=ST_OutXMLFiledDataDetails[i_point++];
									ST_StrTmp=OrderBillDetail_Tmp1.getValidate();
									if (ST_StrTmp==null) ST_StrTmp="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
									ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp + "' ";																											
									St_RtnResonps+="/>";
									}
								}	
							}
						}
					}
				}
			}	
			St_RtnResonps+="</serversystem>";
			System.out.println(St_RtnResonps);
			PrintWriter responseWriter = resp.getWriter();
			responseWriter.println(St_RtnResonps);			

    	//XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		//java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
	  	//resp.setContentType("text/xml");
		//PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		
		//St_RtnResonps+="<servlettrade stor_no = '12345678'  	stor_id  = '123'  	supply_id = '123'  stoc_date = '2000-1-1'  stoc_bargain_no = '1234567890'  stoc_goods_num = '5000'  stoc_goods_amount = '5000'  	stoc_mark = 'test only'    	if_delete = 'N'  	pers_username = 'test' 	model_code = '1234567890'  	stock_detail_count = '1000'    stock_detail_price = '1'	stock_detail_price_protect = '1'  	stock_detail_pay_date = '365'   stock_detail_validdate = '365' />";
		//St_RtnResonps+="<servlettrade stor_no = '12345678'  	stor_id  = '123'  	supply_id = '123'  stoc_date = '2000-1-1'  stoc_bargain_no = '1234567890'  stoc_goods_num = '5000'  stoc_goods_amount = '5000'  	stoc_mark = 'test only'    	if_delete = 'N'  	pers_username = 'test' 	model_code = '2234567890'  	stock_detail_count = '100'    stock_detail_price = '10'	stock_detail_price_protect = '10'  	stock_detail_pay_date = '365'   stock_detail_validdate = '365' />";
		//St_RtnResonps+="<servlettrade stor_no = '12345678'  	stor_id  = '123'  	supply_id = '123'  stoc_date = '2000-1-1'  stoc_bargain_no = '1234567890'  stoc_goods_num = '5000'  stoc_goods_amount = '5000'  	stoc_mark = 'test only'    	if_delete = 'N'  	pers_username = 'test' 	model_code = '3234567890'  	stock_detail_count = '100'    stock_detail_price = '10'	stock_detail_price_protect = '9'  	stock_detail_pay_date = '365'   stock_detail_validdate = '365' />";
		//St_RtnResonps+="<servlettrade stor_no = '12345678'  	stor_id  = '123'  	supply_id = '123'  stoc_date = '2000-1-1'  stoc_bargain_no = '1234567890'  stoc_goods_num = '5000'  stoc_goods_amount = '5000'  	stoc_mark = 'test only'    	if_delete = 'N'  	pers_username = 'test' 	model_code = '4234567890'  	stock_detail_count = '100'    stock_detail_price = '10'	stock_detail_price_protect = '8'  	stock_detail_pay_date = '365'   stock_detail_validdate = '365' />";
		//St_RtnResonps+="</serversystem>";
		//System.out.println(St_RtnResonps);
		//responseWriter.println(St_RtnResonps);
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
