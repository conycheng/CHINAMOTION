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

public class Ck_010202submit extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
  private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_ck010202submit_01.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"stor_rec_no"    //单号
											};
	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
											"stor_rec_no",    //入库单编号
											"stor_rec_time",//入库时间
											"stoc_no",//订单编号
											"stor_id",//入库地点
											"dhsj",//到货时间
											"supply_id",//供应商
											"stor_rec_mark",//其它说明
											"model_name",//商品名称
											"dw",//单位
											"jhsl",//计划数量
											"store_in_det_count",//单品数
											"sotre_batch_validdate",//有效期
											"bz",//备注
											"rklx",//入库类型
                     "count"//对应的明细记录的个数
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
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Ck_010202submit"));
	////System.out.println("3+++++++++++++++");
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
	St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";//0'>
	try
	{
		XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
		
		if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
			ST_StrErrCode="-3";
			St_RtnResonps+=ST_StrErrCode+"'>";
			}
		else{
if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"ck00102")) return;

		Vector Vector_trans=new Vector();  

		String[][] ST_TmpValues=GetOneElement.getValues("clienttrade",Hashtable_Trade);
		//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][0]);

		ejbStoreInBean ejbStoreInBean_tmp = new ejbStoreInBean();
		String ST_Type=new String("");
		ctQryStoreLevel ctResult_Rst=ejbStoreInBean_tmp.qryStoreLevelDet(ST_TmpValues[0][0]);
    ST_StrErrCode=ctResult_Rst.ST_ErrorMsg;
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
							
							int i_point=0;
							//System.out.println("9OK!!!!!!!!!!!!!!OK");

							ST_StrErrCode="0";

							St_RtnResonps+=ST_StrErrCode+"'> ";
              XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符
              String ST_StrTmp=new String("");

							St_RtnResonps+="<servletheadtrade ";
              St_RtnResonps+="stor_rec_no";
              ST_StrTmp=ctResult_Rst.indepotbill.getInId();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="stor_rec_time";
              ST_StrTmp=ctResult_Rst.indepotbill.getInTime();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="stor_in_id";
              ST_StrTmp=ctResult_Rst.indepotbill.getDepotId();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			
              
              St_RtnResonps+="supply_id";
              ST_StrTmp=ctResult_Rst.indepotbill.getSupplyName();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

							St_RtnResonps+=" />";


							Vector Vector_Tmp1=ctResult_Rst.indepotbill.getInDepotDetail();

		//System.out.println("0OK!!!!!!!!!!!!!!OK"+Vector_Tmp1.size());
							for (i=0;i<Vector_Tmp1.size();i++){
							St_RtnResonps+="<servlettrade "; 
							i_point=0;
							InDepotBillDetail InDepotBillDetail_tmp1=(InDepotBillDetail)Vector_Tmp1.elementAt(i);

              St_RtnResonps+="spbm";
              ST_StrTmp=InDepotBillDetail_tmp1.getBatId();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="ppxh";
              ST_StrTmp=InDepotBillDetail_tmp1.getModelName();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="ddbh";
              ST_StrTmp=InDepotBillDetail_tmp1.getModelType();
              if (ST_StrTmp.equals("01"))
              {
              ST_StrTmp="一类";
              }
              if (ST_StrTmp.equals("02"))
              {
              ST_StrTmp="二类";
              }
              if (ST_StrTmp.equals("03"))
              {
              ST_StrTmp="三类";
              }
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="dw";
              ST_StrTmp=InDepotBillDetail_tmp1.getModelUnit();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="sl";
              ST_StrTmp=""+InDepotBillDetail_tmp1.getInQty();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="bz";
              ST_StrTmp=InDepotBillDetail_tmp1.getRecMark();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="yxq";
              ST_StrTmp=InDepotBillDetail_tmp1.getValidDate();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

							
							St_RtnResonps+="rklx";
              ST_StrTmp=InDepotBillDetail_tmp1.getSinPrice()+"";
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";
              
              St_RtnResonps+="/>";					
							} 
						}
				}
		}

		PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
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
		ST_StrErrCode="后台服务异常出错-4 Ck_010202submit";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		//System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
