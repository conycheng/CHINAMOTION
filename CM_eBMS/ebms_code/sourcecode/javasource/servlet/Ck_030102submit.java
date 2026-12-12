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

public class Ck_030102submit extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
  private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_ck030102submit_01.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
                      "sn",
                      "return_goods_count	",
                      "memo"
											};

  private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
                      "model_id",//商品编码
                      "model_name",//品牌及型号
											"dw",//单位
											"sl",//数量
											"stoc_no",//定单编号
											"bz",//备注
											};

  private static final String[] ST_OutXMLFiledHeadDatas={//返回的DTD文档格式
											"stor_rec_no",    //退厂单号
											"stor_rec_time",// 退厂时间
											"supply_id",//供应商
                     "tcyy"//退厂原因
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
  String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");
  XmlHandler XmlHandler_Handle = new XmlHandler();
  Integer IN_Count=new Integer(0);
 	int i=0,j;
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Ck_030102submit"));
	////System.out.println("3+++++++++++++++");
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";//0'>
	try{
    	XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"ck00301")) return;

		Vector Vector_trans=new Vector();  
    ctinSendBack ctinSendBack_Value1=new ctinSendBack();	
    ctinDetail ctinDetail_Value1=new ctinDetail();

		String[][] ST_TmpValues=GetOneElement.getValues("clientheadtrade",Hashtable_Trade);
		//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][0]);
		//System.out.println("ST_TmpValues[0][1]"+ST_TmpValues[0][1]);

		ctinSendBack_Value1.setBillid(ST_TmpValues[0][0]);
		ctinSendBack_Value1.setRemark(ST_TmpValues[0][1]);
		//交易点
		ctinSendBack_Value1.setLocationin(ST_TmpValues[0][2]);
    System.out.println("ST_TmpValues[0][2]="+ST_TmpValues[0][2]);
		ST_TmpValues=GetOneElement.getValues("clienttrade",Hashtable_Trade);
    System.out.println("ST_TmpValues.length="+ST_TmpValues.length);
		if (ST_TmpValues!=null){
	  	for (i=0;i<ST_TmpValues.length;i++) {

			j=0;
			ctinDetail_Value1=new ctinDetail();
			ctinDetail_Value1.setBarCode(ST_TmpValues[i][j++]);
    System.out.println("setBarCode="+ST_TmpValues[i][0]);
			ctinDetail_Value1.setQty(new Long(ST_TmpValues[i][j++]));
			ctinDetail_Value1.setMemo(ST_TmpValues[i][j++]);
			Vector_trans.add(ctinDetail_Value1);
		}
   	
		ctinSendBack_Value1.setVCommSet(Vector_trans);
		
		ctinSendBack_Value1.setTranType("SELE");


		ejbSendBackBean ejbSendBackBean_tmp = new ejbSendBackBean();
		ctQrySendBack ctResult_Rst=ejbSendBackBean_tmp.setSendBack(ctinSendBack_Value1);
ST_StrErrCode=ctResult_Rst.ST_ErrorMsg;

			ST_StrErrCode=ctResult_Rst.ST_ErrorMsg;
			if (ctResult_Rst==null){
				St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
				}
			else {
					if (ctResult_Rst.i_result !=0 ){
				 		//System.out.println(" the error is!0 "+ctResult_Rst.ST_ErrorMsg);
						St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的transite值为空,不存在,返回-1
						}
					else{
					 		if (ctResult_Rst.sendbackbill==null){
					 			//System.out.println("The Error Message: "+ctResult_Rst.ST_ErrorMsg);
								St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的雇员值为空,不存在,返回-1
								}
							else{
//St_RtnResonps+="<servletheadtrade stor_rec_no='0001' stor_rec_time='2001-02-03' supply_id='公司' tcyy='质量' />";
							ST_StrErrCode="0";

							St_RtnResonps+=ST_StrErrCode+"'> ";
              XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符
              String ST_StrTmp=new String("");

int i_point=0;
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
              ST_StrTmp=ctResult_Rst.sendbackbill.getSupplyName();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++];
              ST_StrTmp=ctResult_Rst.sendbackbill.getRemark();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

St_RtnResonps+="/>";
Vector Vector_Tmp1;
Vector_Tmp1=new Vector();  
Vector_Tmp1=ctResult_Rst.sendbackbill.getSendBacKDetail();
if (Vector_Tmp1==null)
{
	//System.out.println("The Error Message: Detail is NULL");
	St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的雇员值为空,不存在,返回-1
}
else
{
	System.out.println("Vector_Tmp1.size()="+Vector_Tmp1.size());
	for (i=0;i<Vector_Tmp1.size();i++){
	St_RtnResonps+="<servlettrade "; 
	i_point=0;
	SendBackDetail SendBackDetail_tmp1=(SendBackDetail)Vector_Tmp1.elementAt(i);

	//St_RtnResonps+="<servlettrade 	model_id='C' model_name='CC' dw='个' sl='1' stoc_no='0125' bz='备注' />";

              St_RtnResonps+=ST_OutXMLFiledDatas[i_point++];
              ST_StrTmp=SendBackDetail_tmp1.getBarCode();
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
              ST_StrTmp=ctResult_Rst.sendbackbill.getOrderid();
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

//System.out.println(St_RtnResonps);
				 		      //System.out.println(" the error is else"+ctResult_Rst.ST_ErrorMsg);
									}
							}
		}
	}
		

/*
	   Vector Vector_trans=new Vector();  
	   for (i=1;i<Hashtable_Trade.size();i++){
	    Vector Vector_element=new Vector();
	    XmlDtdAttObj XmlDtdAttObj_element=new XmlDtdAttObj();
	    Vector_element=(Vector)Hashtable_Trade.get(new Integer(i));
		//System.out.println("Vector_element.size()="+Vector_element.size());
	   for (j=0;j<Vector_element.size()-1;j++){
	    XmlDtdAttObj_element=(XmlDtdAttObj)Vector_element.elementAt(j);
	    Vector_trans.add(XmlDtdAttObj_element.getDtdAttValue());
	    //System.out.println(XmlDtdAttObj_element.getDtdAttValue());
   }

   }
*/


		PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		//St_RtnResonps+="<servletheadtrade stor_rec_no='0001' stor_rec_time='2001-02-03' supply_id='公司' tcyy='质量' />";


    //St_RtnResonps+="<servlettrade 	model_id='A' model_name='AA' dw='个' sl='1' stoc_no='0125' bz='备注' />";
   // St_RtnResonps+="<servlettrade 	model_id='B' model_name='BB' dw='个' sl='1' stoc_no='0125' bz='备注' />";
    //St_RtnResonps+="<servlettrade 	model_id='C' model_name='CC' dw='个' sl='1' stoc_no='0125' bz='备注' />";

    St_RtnResonps+="</serversystem>";
		//System.out.println(St_RtnResonps);
		responseWriter.println(St_RtnResonps);
		}
	catch (Exception e) {
		//System.out.println(e.toString());
		PrintWriter responseWriter1 = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		St_RtnResonps="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
		St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
		ST_StrErrCode="后台服务异常出错-4 Ck_030102submit";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		//System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
