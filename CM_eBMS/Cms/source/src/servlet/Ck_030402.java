/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package servlet.cm.ebms.cmc.ck;


import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcejb.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmcbusobj.billdetail.*;
import cm.ebms.cmc.cmctransobj.*;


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

public class Ck_030402 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_ck030402_01.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
											};
	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
											"spbm",//商品编码
											"ppxh",//品牌及型号
											"dw",//单位 
											"sl",//数量
											"ddbh",//定单编号
											"bz"//备注
											};

	private static final String[] ST_OutXMLFiledHeadDatas={//返回的DTD文档格式
											"return_sn",//退厂单号
											"tcsj",//退厂时间
											"gys"//供 应 商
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
	////System.out.println("1+++++++++++++++");
  String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");
  XmlHandler XmlHandler_Handle = new XmlHandler();
	////System.out.println("2++++++++++++++");
  Integer IN_Count=new Integer(0);
 	int i=0,j;
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Ck_030402"));
	////System.out.println("3+++++++++++++++");
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";//0'>
	try{
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
	    if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"ck00304")) return;


    String[][] ST_TmpValues=GetOneElement.getValues("clienttrade",Hashtable_Trade);
		if (ST_TmpValues!=null){

	  	//System.out.println("ST_TmpValues[0][0]="+ST_TmpValues[0][0]);
	  	//System.out.println("ST_TmpValues[0][1]="+ST_TmpValues[0][1]);
	  	//System.out.println("ST_TmpValues[0][2]="+ST_TmpValues[0][2]);

		Vector Vector_trans=new Vector(); 
		int i_point=0;
	    ejbSendBackBean ejbSendBackBean_Value1=new ejbSendBackBean();	
		Vector_trans.add(ST_TmpValues[0][2]);
		ctQrySendBack ctResult_Rst=ejbSendBackBean_Value1.qrySendBackAll(Vector_trans);
		ST_StrErrCode=ctResult_Rst.ST_ErrorMsg;
			if (ctResult_Rst==null){
				St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
				//System.out.println("4");
				}
			else {
				//System.out.println("5");
				if (ctResult_Rst.i_result !=0 ){
					if (ctResult_Rst.i_result==-3)
						{
							//System.out.println("Data not found! Error Msg:"+ctResult_Rst.ST_ErrorMsg);
							St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的transite值为空,不存在,返回-1
						}
					else{
					//System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
					St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的transite值为空,不存在,返回-1
					}
				}
				else{
							Vector Vector_Tmp1=ctResult_Rst.sendbackbill.getSendBacKDetail();
							//System.out.println("Vector:"+Vector_Tmp1.size());
              if (Vector_Tmp1.size()<=0){
									ST_StrErrCode="没有查到相关值";
									St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的长度为0,结果正确,仅仅没有查到相关值,返回0
									St_RtnResonps+="<servlettrade/>";

              }
                else{
							ST_StrErrCode="0";


							St_RtnResonps+=ST_StrErrCode+"'> ";

              XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符
              String ST_StrTmp=new String("");

							St_RtnResonps+="<servletheadtrade ";
              St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++];
              ST_StrTmp=ctResult_Rst.sendbackbill.getBillid();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++];
              ST_StrTmp=ctResult_Rst.sendbackbill.getBack();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++];
              ST_StrTmp=ctResult_Rst.sendbackbill.getSupplyid();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

							St_RtnResonps+="/>";

							for (i=0;i<Vector_Tmp1.size();i++){
								i_point=0;
								SendBackDetail SendBackDetail_tmp1=(SendBackDetail)Vector_Tmp1.elementAt(i);
								//System.out.println("SendBackDetail_tmp1.getModelCode()="+SendBackDetail_tmp1.getModelCode());
								St_RtnResonps+="<servlettrade "; 
              St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
              ST_StrTmp=SendBackDetail_tmp1.getModelCode();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
              ST_StrTmp=SendBackDetail_tmp1.getModelName();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
              ST_StrTmp=SendBackDetail_tmp1.getModelUnit();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
              ST_StrTmp=""+SendBackDetail_tmp1.getQty();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
              ST_StrTmp="WillBe定单编号  ";
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
              ST_StrTmp=SendBackDetail_tmp1.getRemark();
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
						St_RtnResonps+="</serversystem>";
						PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
						//System.out.println(St_RtnResonps);
						responseWriter.println(St_RtnResonps);
		}
	catch (Exception e) {
		//System.out.println(e.toString());
		PrintWriter responseWriter1 = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		St_RtnResonps="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
		St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
		ST_StrErrCode="后台服务异常出错-4 Ck_030402";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		//System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
