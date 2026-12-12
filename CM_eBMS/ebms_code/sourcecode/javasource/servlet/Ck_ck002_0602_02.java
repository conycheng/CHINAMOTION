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

public class Ck_ck002_0602_02 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
  private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_ck002_0602_02.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_StrInXMLFiledDatas1={ //上传的数据的DTD文档格式（表头）
											"moveout",
											"movein",
											"userid",
											"trandate"
												    };

	private static final String[] ST_StrInXMLFiledDatas2={ //上传的数据的DTD文档格式（表内容）
											"good_no",
											"good_qty"
												    };

	private static final String[] ST_StrOutXMLFiledDatas1={ //返回的数据的DTD文档格式（表头）
											"sto_no",
											"moveoutname	",
											"moveinname",
											"trandate",
											"username"
										};

	private static final String[] ST_StrOutXMLFiledDatas2={ //返回的数据的DTD文档格式（表内容）
											"good_no",
											"good_name",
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
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Ck_ck002_0602_02"));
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
			String ST_Trandate=new String("");
			String ST_UserID=new String("");

			XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl("");

			//主表
			String[][] ST_TmpValues=GetOneElement.getValues("clientheadtrade", Hashtable_Trade);
			if (ST_TmpValues!=null && ST_TmpValues.length>=1 &&  ST_TmpValues[0].length>=4)
			{	
				i=0;
				ST_Moveout		= ST_TmpValues[0][i++];
				ST_Movein		= ST_TmpValues[0][i++];
				ST_UserID		= ST_TmpValues[0][i++];
				ST_Trandate	= ST_TmpValues[0][i++];
				i=0;
			}
			XmlDtdAttObj XmlDtdAttObj_Value =(XmlDtdAttObj) Vector_Value1.elementAt(0);
			ST_UserID = XmlDtdAttObj_Value.getDtdAttValue();		//制单人

//System.out.println("========================ST_Moveout="+ST_Moveout);
//System.out.println("========================ST_Movein="+ST_Movein);
//System.out.println("========================ST_UserID="+ST_UserID);
//System.out.println("========================ST_Trandate="+ST_Trandate);

			DisplaceHead DisplaceHead_Temp = new DisplaceHead();
			DisplaceHead_Temp.setFrom_Store_Id(ST_Moveout);
			DisplaceHead_Temp.setTo_Store_Id(ST_Movein);
			DisplaceHead_Temp.setOperator_Id(ST_UserID);
			DisplaceHead_Temp.setPrint_Date(ST_Trandate);
			
			// 子表
			Vector Vector_Detail = new Vector();
			String[][] ST_Detail=GetOneElement.getValues("clienttrade", Hashtable_Trade);
			for (i=0; i<ST_Detail.length; i++) {
				int point=0;
				DisplaceDetail DisplaceDetail_Temp = new DisplaceDetail();
				DisplaceDetail_Temp.setProduct_Code(ST_Detail[i][point++]);
				DisplaceDetail_Temp.setProduct_Quantity(Long.parseLong(ST_Detail[i][point++]));
				Vector_Detail.add((Object)DisplaceDetail_Temp);
			}
	
			// 构造数据
			ctDisplaceQuery ctDisplaceQuery_Temp= new ctDisplaceQuery();
			ctDisplaceQuery_Temp.displace_head = DisplaceHead_Temp;
			ctDisplaceQuery_Temp.v_Displace_Detail = Vector_Detail;

			//提交
			Displace Displace_Temp = new Displace();
			ctDisplaceQuery ctResult_Rst = Displace_Temp.updateDisplace(ctDisplaceQuery_Temp, 0);

			// 返回结果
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
						DisplaceHead_Temp = ctResult_Rst.displace_head;
						Vector_Detail = ctResult_Rst.v_Displace_Detail;

						if (DisplaceHead_Temp==null) {
							//System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
							St_RtnResonps+=ctResult_Rst.ST_ErrorMsg+"'>";//主表为空
						}
						else if (Vector_Detail==null || Vector_Detail.size()<=0) {
							//System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
							St_RtnResonps+=ctResult_Rst.ST_ErrorMsg+"'>";//子表为空
						}
						
						else {						
									//System.out.println("6");
									ST_StrErrCode="0";
									St_RtnResonps+=ST_StrErrCode+"'> ";
								    St_RtnResonps+="<servletheadtrade ";
			
									ST_Temp =Integer.toString( DisplaceHead_Temp.getDisplace_No());
									if (ST_Temp==null) ST_Temp="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
									ST_Temp=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+=" sto_no='"+ST_Temp+ "' ";

									ST_Temp = DisplaceHead_Temp.getFrom_Store_Name();
									if (ST_Temp==null) ST_Temp="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
									ST_Temp=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+=" moveoutname='"+ST_Temp+ "' ";

									ST_Temp = DisplaceHead_Temp.getTo_Store_Name();
									if (ST_Temp==null) ST_Temp="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
									ST_Temp=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+=" moveinname='"+ST_Temp+ "' ";

									ST_Temp = DisplaceHead_Temp.getPrint_Date();
									if (ST_Temp==null) ST_Temp="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
									ST_Temp=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+=" trandate='"+ST_Temp+ "' ";

									ST_Temp = DisplaceHead_Temp.getOperator_Id();
									if (ST_Temp==null) ST_Temp="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
									ST_Temp=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+=" username='"+ST_Temp+ "' ";

									St_RtnResonps+=" /> ";

									// 子表
									for (i=0; i<Vector_Detail.size(); i++) {
										St_RtnResonps+="<servlettrade ";
										DisplaceDetail DisplaceDetail_Temp = (DisplaceDetail)Vector_Detail.elementAt(i);
										int point=0;

										 // 1、商品编码
										St_RtnResonps+=ST_StrOutXMLFiledDatas2[point++];
										ST_Temp=DisplaceDetail_Temp.getProduct_Code();
										if (ST_Temp==null) ST_Temp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
										ST_Temp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_Temp + "' ";   
								  
										 // 2、商品名称
										St_RtnResonps+=ST_StrOutXMLFiledDatas2[point++];
										ST_Temp=DisplaceDetail_Temp.getProduct_Name();
										if (ST_Temp==null) ST_Temp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
										ST_Temp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_Temp + "' ";   

										 // 3、单位
										St_RtnResonps+=ST_StrOutXMLFiledDatas2[point++];
										ST_Temp=DisplaceDetail_Temp.getProduct_Unit();
										if (ST_Temp==null) ST_Temp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
										ST_Temp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_Temp + "' ";   

										 // 4、数量
										St_RtnResonps+=ST_StrOutXMLFiledDatas2[point++];
										ST_Temp=Long.toString( DisplaceDetail_Temp.getProduct_Quantity() );
										if (ST_Temp==null) ST_Temp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_Temp);
										ST_Temp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_Temp + "' ";   

								        St_RtnResonps+=" /> ";    
									}			
						}
                   }
			}       

			PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
//		    St_RtnResonps+="<servletheadtrade moveoutname='概念店' moveinname='东都'  />";
/////////////////////////////////////////////////////////////////////////////////////////////////
	
	
//	PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度

//	St_RtnResonps+="<servletheadtrade  sto_no='1234' moveoutname='概念店'  moveinname='中山三'  trandate='2001-05-01' username='张三' />";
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
