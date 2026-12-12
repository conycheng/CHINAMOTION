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

public class Cg_010401 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_cg010401_01.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
											};

	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
											"stor_no",    	               //单号
											"stor_id",		                  //到货仓库
											"supply_id",                   //供货商
											"stoc_date", 		          //到货日期
											"stoc_bargain_no",                    //合同号
											"stoc_goods_num",              //采购总量
											"stoc_goods_amount",				//总金额
											"stoc_mark",				//其他说明
											"if_delete",				//作废否
											"pers_username"				//制单人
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

  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Cg_010401"));
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
//  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='0'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";
	try{
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
		if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
			//ST_StrErrCode="上传结果为空值,不存在,返回-3";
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
			
/*			
			IN_Count=new Integer(1);
			Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);
			String[] ST_ResultDatas=new String[ST_InXMLFiledDatas.length];
			for (i=0;i<ST_InXMLFiledDatas.length;i++){
				for (j=0;j<Vector_Value1.size()-1;j++){
					XmlDtdAttObj XmlDtdAttObj_Value1 = (XmlDtdAttObj)Vector_Value1.elementAt(j);
					if (ST_InXMLFiledDatas[i].equals(XmlDtdAttObj_Value1.getDtdAttName())){
						ST_ResultDatas[i]=XmlDtdAttObj_Value1.getDtdAttValue();//找到匹配数据存储到ST_ResultDatas
						break;
						}
					}
				}
*/
			//开始调用EJB
			//Context ctx = getInitialContext();
//		ejbOrderBillHome home = (ejbOrderBillHome) ctx.lookup("ejbOrderBills");
//		ejbOrderBillRemote ejbEmployee_This = home.create();//CACheck_CA
//		ctQryEmployee ctQryEmployee_Rst=ejbEmployee_This.qryEmployee(ST_ResultDatas[0],ST_ResultDatas[1],ST_ResultDatas[2]);
		
		ejbOrderBillBean ejbOrderBillBean_Tmp1=new ejbOrderBillBean();
//		ctQryOrderBill ctQryOrderBill_Rst=ejbOrderBillBean_Tmp1.queryOrderBill(ST_ResultDatas[0],ST_ResultDatas[1],ST_ResultDatas[2]);
		ctQryOrderBill ctQryOrderBill_Rst=ejbOrderBillBean_Tmp1.queryOrderBill(St_ArrayValue1[0][0],St_ArrayValue1[0][1],St_ArrayValue1[0][2]);

		System.out.println("++++++++2");
		
		if (ctQryOrderBill_Rst==null){
			ST_StrErrCode="查询结果为空,不存在,返回-1";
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
						ST_StrErrCode="查询结果为0,没有查到相关值,返回0";
						St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的雇员值长度为0,结果正确,仅仅没有查到相关值,返回0
						//St_RtnResonps+="<servlettrade/>";
						System.out.println("St_RtnResonps is "+St_RtnResonps);
						}
				 		else{
							ST_StrErrCode="0";
							St_RtnResonps+=ST_StrErrCode+"'> ";
							XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符

							String ST_StrTmp=new String("");							
							for (i=0;i<V_OrderBill.size();i++){
								St_RtnResonps+="<servlettrade ";
								OrderBill OrderBill_Tmp1=(OrderBill)V_OrderBill.elementAt(i);
								int point=0;
								//结果放到XML中返回		
								//
								//		1"stor_no",               单号      =getBillid()
 								//		2"stor_id",              到货仓库  =getStore_ID()
 								//		3"supply_id",              供货商    =getSupplyId()
 								//		4"stoc_date",             到货日期  =getOrderDate()
 								//		5"stoc_bargain_no",        合同号    =getInvoiceid()
 								//		6"stoc_goods_num",         采购总量  =getQuantity()
 								//		7"stoc_goods_amount",   总金额    =getPayment()
 								//		8"stoc_mark",          其他说明  =getRemark()
 								//		9"if_delete",          作废否    =getDelete()
 								//		10"pers_username"        制单人    =getMaker()
 								//
								//St_RtnResonps+="<servlettrade stor_no = '123456'  	stor_id  = '123'  	supply_id = '123'  stoc_date = '2000-1-1'  stoc_bargain_no = '1234567890'  stoc_goods_num = '5000'  stoc_goods_amount = '5000'  	stoc_mark = 'test only'    	if_delete = 'N'  	pers_username = 'test' 	 />";	
								// 1
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=OrderBill_Tmp1.getBillid();
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
													
								//	2
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=OrderBill_Tmp1.getStore_ID();
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";								
								//	3
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=OrderBill_Tmp1.getSupplyId();
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";																
								//	4								
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								//ST_StrTmp=OrderBill_Tmp1.getOrderDate();
								//ST_StrTmp=OrderBill_Tmp1.getBillDate();
								//2001.5.22
								ST_StrTmp=OrderBill_Tmp1.getStore_Date();
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
								//	5
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=OrderBill_Tmp1.getInvoiceid();
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
								//	6
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=OrderBill_Tmp1.getQuantity().toString();
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
								//	7								
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=OrderBill_Tmp1.getPayment().toString();
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
								//	8								
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=OrderBill_Tmp1.getRemark();
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";																											
								//	9
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=OrderBill_Tmp1.getDelete().toString();
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
								//	10
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=OrderBill_Tmp1.getMaker();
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
			St_RtnResonps+="</serversystem>";
			System.out.println(St_RtnResonps);
			PrintWriter responseWriter = resp.getWriter();
			responseWriter.println(St_RtnResonps);			
			
		  	//resp.setContentType("text/xml");
			//PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
			//St_RtnResonps+="<servlettrade stor_rec_no	 = '121' stor_name		 = '121' stor_rec_time	 = '121' pers_username	 = '121' stoc_no				 = '121' supply_name		 = '121' />";
			//St_RtnResonps+="<servlettrade stor_rec_no	 = '120' stor_name		 = '120' stor_rec_time	 = '120' pers_username	 = '120' stoc_no				 = '120' supply_name		 = '120' />";
			//St_RtnResonps+="<servlettrade stor_no = '123456'  	stor_id  = '123'  	supply_id = '123'  stoc_date = '2000-1-1'  stoc_bargain_no = '1234567890'  stoc_goods_num = '5000'  stoc_goods_amount = '5000'  	stoc_mark = 'test only'    	if_delete = 'N'  	pers_username = 'test' 	 />";
			//St_RtnResonps+="<servlettrade stor_no = '123456'  	stor_id  = '123'  	supply_id = '123'  stoc_date = '2000-1-1'  stoc_bargain_no = '1234567890'  stoc_goods_num = '5000'  stoc_goods_amount = '5000'  	stoc_mark = 'test only'    	if_delete = 'N'  	pers_username = 'test' 	 />";
			//St_RtnResonps+="<servlettrade stor_no = '123456'  	stor_id  = '123'  	supply_id = '123'  stoc_date = '2000-1-1'  stoc_bargain_no = '1234567890'  stoc_goods_num = '5000'  stoc_goods_amount = '5000'  	stoc_mark = 'test only'    	if_delete = 'N'  	pers_username = 'test' 	 />";
			//St_RtnResonps+="<servlettrade stor_no = '123456'  	stor_id  = '123'  	supply_id = '123'  stoc_date = '2000-1-1'  stoc_bargain_no = '1234567890'  stoc_goods_num = '5000'  stoc_goods_amount = '5000'  	stoc_mark = 'test only'    	if_delete = 'N'  	pers_username = 'test' 	 />";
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
		//ST_StrErrCode="异常,返回-4";
		ST_StrErrCode="异常,返回-4";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
