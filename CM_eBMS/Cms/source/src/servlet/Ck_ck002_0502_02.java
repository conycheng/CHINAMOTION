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


public class Ck_ck002_0502_02 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
  private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_ck002_0502_02.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

 	private static final String[] ST_StrInXMLFiledDatas1={ //上传的数据的DTD文档格式（表头）
											"sto_no",
											"moveout",
											"movein",
											"userid",
											"trandate",
											"movememo"
												    };

	private static final String[] ST_StrInXMLFiledDatas2={ //上传的数据的DTD文档格式（表内容）
											"good_no",
											"good_qty"
											};

	private static final  String[] ST_StrOutXMLFiledDatas1={ //返回的数据的DTD文档格式
											"sto_no",
											"moveoutname	",
											"moveinname",
											"trandate",
											"movememo",
											"username"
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
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Ck_ck002_0502_02"));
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

/////////////////////////////////////////////////////////////////////////////////////////////////
		if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
//			ST_StrErrCode="-3";
			ST_StrErrCode="您必须上传数据！";
			St_RtnResonps+=ST_StrErrCode+"'>";
			}
		else{
		//if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"f02")) return;
				   IN_Count=new Integer(0);
				   Vector Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);
				   Vector Vector_Value2 = new Vector();
				   for (i=0;i<Vector_Value1.size()-1;i++){
					XmlDtdAttObj XmlDtdAttObj_Value = (XmlDtdAttObj)Vector_Value1.elementAt(i);
					Vector_Value2.add((Object)XmlDtdAttObj_Value);
					}
				   CACheck CACheck_CA=new CACheck(Vector_Value2);

					String ST_Temp=new String("");
					
					String ST_Stono				= new String("");
					String ST_Moveout			= new String("");
					String ST_Movein			= new String("");
					String ST_Userid			= new String("");
					String ST_Trandate		= new String("");
					String ST_Movememo	= new String("");
					
					Vector Vector_Detail		= new Vector();
					String ST_Goodno			= new String("");
					String ST_Goodqty			= new String("");

			String[][] ST_TmpValues=GetOneElement.getValues("clientheadtrade", Hashtable_Trade);

			if (ST_TmpValues!=null && ST_TmpValues.length>=1 &&  ST_TmpValues[0].length>=6) 
			{	
				i=0;
				ST_Stono			= ST_TmpValues[0][i++];
				ST_Moveout		= ST_TmpValues[0][i++];
				ST_Movein		= ST_TmpValues[0][i++];
				ST_Userid	 		= ST_TmpValues[0][i++];
				ST_Trandate	= ST_TmpValues[0][i++];
				ST_Movememo= ST_TmpValues[0][i++];
				i=0;
			}

//System.out.println("========================ST_Stono="+ST_Stono);
//System.out.println("========================ST_Moveout="+ST_Moveout);
//System.out.println("========================ST_Movein="+ST_Movein);
//System.out.println("========================ST_Userid="+ST_Userid);
//System.out.println("========================ST_Trandate="+ST_Trandate);
//System.out.println("========================ST_Movememo="+ST_Movememo);

			ejbExchangeBean ejbExchangeBean_in = new ejbExchangeBean();
			ctinExchange ctinExchange_Temp =new ctinExchange();

			//主表
			ctinExchange_Temp.setBillid(ST_Stono);
			ctinExchange_Temp.setLocationout(ST_Moveout);
			ctinExchange_Temp.setLocationin(ST_Movein);
			ctinExchange_Temp.setMaker(ST_Userid);
			ctinExchange_Temp.setExchange(ST_Trandate);
			ctinExchange_Temp.setRemark(ST_Movememo);
			ctinExchange_Temp.setTranType("41");		// 调出标志
			
			//子表
			String[][] ST_Detail = GetOneElement.getValues("clienttrade", Hashtable_Trade);
if (ST_Detail==null) //System.out.println("===========Error");
			Vector_Detail = new Vector();
			if (ST_Detail!=null && ST_Detail.length>=1 &&  ST_Detail[0].length>=2)
				for (i=0; i<ST_Detail.length; i++) {
					CommOne CommOne_Temp = new CommOne();
					int point=0;

					CommOne_Temp.setBarCode(ST_Detail[i][point++]);
					CommOne_Temp.setQty ( new Long(ST_Detail[i][point++]) );

					Vector_Detail.add((Object)CommOne_Temp);
			}
			ctinExchange_Temp.setCommOne(Vector_Detail);

//System.out.println("===========1");
///////////////////////////////////////////////////////////////////////////////////////
          ctQryExchange ctResult_Rst=ejbExchangeBean_in.modExchange(ctinExchange_Temp);
///////////////////////////////////////////////////////////////////////////////////////
//System.out.println("===========2");

			//ctQryExchange ctQryExchange_out = new ctQryExchange();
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
								XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); file://替换特殊字符

							   St_RtnResonps+="<servletheadtrade ";
if (ctResult_Rst.exchangebill==null) //System.out.println("=========== ctResult_Rst.exchangebill is null.");
//System.out.println("===========3");

							   ST_Temp = ctResult_Rst.exchangebill.getBillid();
								if (ST_Temp==null) ST_Temp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
								ST_Temp=XmlStrRepl_Tmp1.beginReplace();
							   St_RtnResonps+=" sto_no='"+ST_Temp+ "' ";
							   
//System.out.println("===========4");
							   ST_Temp = ctResult_Rst.exchangebill.getLocationout();
								if (ST_Temp==null) ST_Temp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
								ST_Temp=XmlStrRepl_Tmp1.beginReplace();
							   St_RtnResonps+=" moveoutname='"+ST_Temp+ "' ";

//System.out.println("===========5");
							   ST_Temp = ctResult_Rst.exchangebill.getLocationin();
								if (ST_Temp==null) ST_Temp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
								ST_Temp=XmlStrRepl_Tmp1.beginReplace();
							   St_RtnResonps+=" moveinname='"+ST_Temp+ "' ";

//System.out.println("===========6");
							   ST_Temp = ctResult_Rst.exchangebill.getExchange();
								if (ST_Temp==null) ST_Temp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
								ST_Temp=XmlStrRepl_Tmp1.beginReplace();
							   St_RtnResonps+=" trandate='"+ST_Temp+ "' ";

//System.out.println("===========7");
							   ST_Temp = ctResult_Rst.exchangebill.getRemark();
								if (ST_Temp==null) ST_Temp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
								ST_Temp=XmlStrRepl_Tmp1.beginReplace();
							   St_RtnResonps+=" movememo='"+ST_Temp+ "' ";
//System.out.println("Servlet==============================ST_Movememo="+ST_Movememo);		

//System.out.println("===========8");
							   ST_Temp = ctResult_Rst.exchangebill.getMaker();
								if (ST_Temp==null) ST_Temp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
								ST_Temp=XmlStrRepl_Tmp1.beginReplace();
							   St_RtnResonps+=" username='"+ST_Temp+ "' ";

							   St_RtnResonps+=" />";

							   //子表
							   Vector_Detail = ctResult_Rst. exchangebill.getExchangeDetail();
if (Vector_Detail==null)  //System.out.println("========================Vector_Detail is null");
if (Vector_Detail.size()<=0)  //System.out.println("========================The size of Vector_Detail is 0");
//System.out.println("========================Vector_Detail.size()="+Vector_Detail.size());
							   for (i=0; i<Vector_Detail.size(); i++) {
										St_RtnResonps+="<servlettrade ";
										ExchangeBillDetail ExchangeBillDetail_Temp = (ExchangeBillDetail)Vector_Detail.elementAt(i);
										int point=0;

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
										ST_Temp=ExchangeBillDetail_Temp.getUnit();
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

										Vector Vector_Detail2 = ExchangeBillDetail_Temp.getCommOne();
										if (Vector_Detail2==null)
											;
											//System.out.println("======================Vector_Detail2 is null.");
										else if (Vector_Detail2.size()<=0) 
											;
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
							   }

//System.out.println("===============Success.");						
                   }
			}       
/////////////////////////////////////////////////////////////////////////////////////////////////

	PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
/*
	St_RtnResonps+="<servletheadtrade sto_no='123456789' moveoutname='概念店' moveinname='中山三' trandate='2001-05-01' movememo='调拨原因' username='张三' />";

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
