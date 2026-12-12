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

public class Ck_ck002_0501_01 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
  private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_ck002_0501_01.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
											};

	private static final  String[] ST_StrOutXMLFiledDatas1={ //返回的数据的DTD文档格式
											"sto_no",
											"moveoutname	",
											"moveinname",
											"trandate",
											"movememo",
											"username",
											"movein",
											"moveout"
											};

	private static final  String[] ST_StrOutXMLFiledDatas2={ //返回的数据的DTD文档格式
											"good_no",
											"good_name	",
											"good_dw",
											"good_qty"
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
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Ck_ck002_0501_01"));
	//System.out.println("31+++++++++++++++");

	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
	St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";//0'>

	try{
			//System.out.println("41+++++++++++++++");
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
	//System.out.println("42+++++++++++++++");
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
			//System.out.println("42+++++++++++++++Albert");

//////////////////////////////////////////////////////////////////////////////////////////
	if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
			ST_StrErrCode="-3";
			St_RtnResonps+=ST_StrErrCode+"'>";
	}
	else{
	//if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"f02")) return;
			String ST_Temp=new String("");
			String ST_Stono	 = new String("");
			Vector Vector_Detail = new Vector();
				
			String[][] ST_TmpValues=GetOneElement.getValues("clienttrade", Hashtable_Trade);
			if (ST_TmpValues!=null && ST_TmpValues.length>=1 && ST_TmpValues[0].length>=1) 
				ST_Stono		= ST_TmpValues[0][0];

//System.out.println("========================ST_Stono="+ST_Stono);
	
			ejbExchangeBean ejbExchangeBean_in = new ejbExchangeBean();
			ctQryExchange ctResult_Rst=ejbExchangeBean_in.inpExchangeBill(ST_Stono);

			if (ctResult_Rst==null)
			{
				St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
				//System.out.println("4");
			}
			else 
			{
					//System.out.println("5");
					if (ctResult_Rst.i_result !=0 )
					{
				 		//System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
						St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的transite值为空,不存在,返回-1
					}
					else
					{
						//System.out.println("===================OK");
						ST_StrErrCode="0";
						St_RtnResonps+=ST_StrErrCode+"'> ";
						XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符


//					 		if (ctResult_Rst.orderbill==null){
//					 			//System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
//								St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的雇员值为空,不存在,返回-1
//								}
							
					   // 主表
					   St_RtnResonps+="<servletheadtrade";
					   St_RtnResonps+=" sto_no='"+ST_Stono + "' ";

					   ST_Temp = ctResult_Rst.exchangebill.getLocationoutName();
						if (ST_Temp==null) ST_Temp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
						ST_Temp=XmlStrRepl_Tmp1.beginReplace();
						St_RtnResonps+=" moveoutname='"+ST_Temp+ "' ";
//					   St_RtnResonps+=" moveoutname='"+"概念店" + "'";

					   ST_Temp = ctResult_Rst.exchangebill.getLocationinName() ;
						if (ST_Temp==null) ST_Temp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
						ST_Temp=XmlStrRepl_Tmp1.beginReplace();
						St_RtnResonps+=" moveinname='"+ST_Temp+ "' ";
//					   St_RtnResonps+=" moveinname='"+"中山三" + "'";

					   ST_Temp = ctResult_Rst.exchangebill.getExchange() ;
						if (ST_Temp==null) ST_Temp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
						ST_Temp=XmlStrRepl_Tmp1.beginReplace();
						ST_Temp=ST_Temp.substring(0, 9);
						St_RtnResonps+=" trandate='"+ST_Temp+ "' ";
//					St_RtnResonps+=" trandate='"+"2001-05-01" + "'";

					   ST_Temp = ctResult_Rst.exchangebill.getRemark() ;
						if (ST_Temp==null) ST_Temp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
						ST_Temp=XmlStrRepl_Tmp1.beginReplace();
						St_RtnResonps+=" movememo='"+ST_Temp+ "' ";
//						St_RtnResonps+=" movememo='"+"调拨原因" + "'";

					   ST_Temp = ctResult_Rst.exchangebill.getMaker();
						if (ST_Temp==null) ST_Temp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
						ST_Temp=XmlStrRepl_Tmp1.beginReplace();
						St_RtnResonps+=" username='"+ST_Temp+ "' ";
//						St_RtnResonps+=" username='"+"张三" + "'";

					   ST_Temp = ctResult_Rst.exchangebill.getLocationout();
						if (ST_Temp==null) ST_Temp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
						ST_Temp=XmlStrRepl_Tmp1.beginReplace();
						St_RtnResonps+=" moveout='"+ST_Temp+ "' ";
//					   St_RtnResonps+=" moveout='"+"001" + "'";

					   ST_Temp = ctResult_Rst.exchangebill.getLocationin() ;
						if (ST_Temp==null) ST_Temp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
						ST_Temp=XmlStrRepl_Tmp1.beginReplace();
						St_RtnResonps+=" movein='"+ST_Temp+ "' ";
//					   St_RtnResonps+=" movein='"+"001" + "'";

					   St_RtnResonps+=" />";

							   //子表
							   Vector_Detail = ctResult_Rst. exchangebill.getCommOneDisp();
if (Vector_Detail==null)  //System.out.println("========================Vector_Detail is null");
if (Vector_Detail.size()<=0)  //System.out.println("========================The size of Vector_Detail is 0");
//System.out.println("========================Vector_Detail.size()="+Vector_Detail.size());
							   for (i=0; i<Vector_Detail.size(); i++) {
										St_RtnResonps+="<servlettrade ";
										ExchangeBillDetail ExchangeBillDetail_Temp = (ExchangeBillDetail)Vector_Detail.elementAt(i);
										int point=0;

//System.out.println("========================good_no="+ExchangeBillDetail_Temp.getBarCode());
//System.out.println("========================good_name="+ExchangeBillDetail_Temp.getModelName());
//System.out.println("========================good_unit="+ExchangeBillDetail_Temp.getModelUnit());
//System.out.println("========================good_qty="+ExchangeBillDetail_Temp.getQty());

										St_RtnResonps+=ST_StrOutXMLFiledDatas2[point++];
										ST_Temp=ExchangeBillDetail_Temp.getBarCode();
										if (ST_Temp==null) ST_Temp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
										ST_Temp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_Temp + "' ";   
										
										St_RtnResonps+=ST_StrOutXMLFiledDatas2[point++];
										ST_Temp=ExchangeBillDetail_Temp.getModelName();
										if (ST_Temp==null) ST_Temp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
										ST_Temp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_Temp + "' ";   
										
										St_RtnResonps+=ST_StrOutXMLFiledDatas2[point++];
										ST_Temp=ExchangeBillDetail_Temp.getModelUnit();
										if (ST_Temp==null) ST_Temp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
										ST_Temp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_Temp + "' ";   
										
										St_RtnResonps+=ST_StrOutXMLFiledDatas2[point++];
										ST_Temp=Long.toString(ExchangeBillDetail_Temp.getQty().longValue());
										if (ST_Temp==null) ST_Temp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
										ST_Temp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_Temp + "' ";   
										
								        St_RtnResonps+=" />";

/*
										Vector Vector_Detail2 = ExchangeBillDetail_Temp.getCommOne();
										if (Vector_Detail2==null)
											//System.out.println("======================Vector_Detail2 is null.");
										else if (Vector_Detail2.size()<=0) 
											//System.out.println("======================Vector_Detail2.size=0");
										else
												for (int i_loop=0; i_loop<Vector_Detail2.size(); i_loop++){
													St_RtnResonps+="<servlettrade ";
													CommOne CommOne_Temp = (CommOne)Vector_Detail2.elementAt(i_loop);
													int point2=0;

													St_RtnResonps+=ST_StrOutXMLFiledDatas2[point2++];
													ST_Temp=CommOne_Temp.getBarCode();
													if (ST_Temp==null) ST_Temp="";
													XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
													ST_Temp=XmlStrRepl_Tmp1.beginReplace();
													St_RtnResonps+="='"+ ST_Temp + "' ";   
													
													St_RtnResonps+=ST_StrOutXMLFiledDatas2[point2++];
													ST_Temp=CommOne_Temp.getModelName();
													if (ST_Temp==null) ST_Temp="";
													XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
													ST_Temp=XmlStrRepl_Tmp1.beginReplace();
													St_RtnResonps+="='"+ ST_Temp + "' ";   
													
													St_RtnResonps+=ST_StrOutXMLFiledDatas2[point2++];
													ST_Temp=CommOne_Temp.getModelUnit();
													if (ST_Temp==null) ST_Temp="";
													XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
													ST_Temp=XmlStrRepl_Tmp1.beginReplace();
													St_RtnResonps+="='"+ ST_Temp + "' ";
	
													St_RtnResonps+=ST_StrOutXMLFiledDatas2[point2++];
													ST_Temp=Integer.toString(CommOne_Temp.getCount());
													if (ST_Temp==null) ST_Temp="";
													XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
													ST_Temp=XmlStrRepl_Tmp1.beginReplace();
													St_RtnResonps+="='"+ ST_Temp + "' ";   

													St_RtnResonps+=" />";
													}
*/
										}
                   }
			}       
	
	PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
//////////////////////////////////////////////////////////////////////////////////////////

//	St_RtnResonps+="<servletheadtrade sto_no='123456789' moveoutname='概念店' moveinname='中山三' trandate='2001-05-01' movememo='调拨原因' username='张三' />";
/*
	St_RtnResonps+="<servlettrade  good_no='111111'  good_name='诺基亚-3310'   good_dw='台'	 good_qty='1'  />";
	St_RtnResonps+="<servlettrade  good_no='111112'  good_name='飞利浦-969'		good_dw='台'	good_qty='12'  />";
	St_RtnResonps+="<servlettrade  good_no='111113'  good_name='爱立信-T18SC-1电1充'  good_dw='盒'	 good_qty='6'  />";
	St_RtnResonps+="<servlettrade  good_no='111114'  good_name='阿尔卡特-301-1电1充'	good_dw='盒'	 good_qty='8'  />";
	St_RtnResonps+="<servlettrade  good_no='111117'  good_name='TCL特灵通-999D（宝石版）'	 good_dw='部'	 good_qty='1'  />";
	St_RtnResonps+="<servlettrade  good_no='111134'  good_name='MOTOROLA-LF2000-WWW-1电1充'   good_dw='盒'  good_qty='1'  />";
	St_RtnResonps+="<servlettrade  good_no='111111'  good_name='GVC-168F'  good_dw='辆'	good_qty='1'  />";
	St_RtnResonps+="<servlettrade  good_no='111211'  good_name='NEC-DB3300-1电1充'	 good_dw='盒'	 good_qty='1'  />";
	St_RtnResonps+="<servlettrade  good_no='112111'  good_name='飞利浦-969'	 good_dw='台' 	good_qty='1'  />";
	St_RtnResonps+="<servlettrade  good_no='121111'  good_name='康佳-3118'	 good_dw='台'		good_qty='1'  />";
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
