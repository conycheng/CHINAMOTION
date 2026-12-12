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
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;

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

public class Ck_040103 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
  private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_ck040103_01.dtd");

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
	////System.out.println("1+++++++++++++++");
  String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");
  XmlHandler XmlHandler_Handle = new XmlHandler();
	////System.out.println("2++++++++++++++");
  Integer IN_Count=new Integer(0);
 	int i=0,j;
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Ck_040103"));
	////System.out.println("3+++++++++++++++");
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
if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"ck00401")) return;

Vector V_CommOne=new Vector();
String[][] ST_TmpValues=GetOneElement.getValues("clienttrade",Hashtable_Trade);
if (ST_TmpValues!=null)
{
	
	for (i=0;i<ST_TmpValues.length;i++) 
	{
			
			//System.out.println("clienttradedetail["+i+"][0]"+ST_TmpValues[i][0]);
			//System.out.println("clienttradedetail["+i+"][1]"+ST_TmpValues[i][1]);
			//System.out.println("clienttradedetail["+i+"][2]"+ST_TmpValues[i][2]);
			CommOne CommOne_tmp1= new CommOne();
			CommOne_tmp1.setBarCode(ST_TmpValues[i][0]);
			CommOne_tmp1.setQty(new Long(ST_TmpValues[i][1]));
			CommOne_tmp1.setMemo(ST_TmpValues[i][2]);
			V_CommOne.addElement(CommOne_tmp1);
	}
}

	ST_TmpValues=GetOneElement.getValues("clientheadtrade",Hashtable_Trade);
	//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][0]);
	//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][1]);
	//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][2]);
	//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][3]);
	//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][4]);



	ejbIncrDecrBean ejbIncrDecrBean_Value1=new ejbIncrDecrBean();	
	IncrDecrBill IncrDecrBill_tmp1 = new IncrDecrBill();
	IncrDecrBill_tmp1.setRecordnum(ST_TmpValues[0][0]);
	IncrDecrBill_tmp1.setUsername(ST_TmpValues[0][1]);
	IncrDecrBill_tmp1.setBillDate(ST_TmpValues[0][2]);
	IncrDecrBill_tmp1.setAccountDate(ST_TmpValues[0][3]);
	IncrDecrBill_tmp1.setShopid(ST_TmpValues[0][4]);
	IncrDecrBill_tmp1.setTranType("61");
	
	//IncrDecrBill_tmp1.set录入时间(ST_TmpValues[0][2]);
	//IncrDecrBill_tmp1.set记帐时间(ST_TmpValues[0][3]);

	IncrDecrBill_tmp1.setCommoditySet(V_CommOne);
	
	ctQryIncrDecr ctResult_Rst = ejbIncrDecrBean_Value1.insIncrDecr(IncrDecrBill_tmp1);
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
              St_RtnResonps+="sn";
              ST_StrTmp=ctResult_Rst.incrdecrbill.getRecordnum();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="pers_userid";
              ST_StrTmp=ctResult_Rst.incrdecrbill.getUsername();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="jzsj";
              ST_StrTmp=ctResult_Rst.incrdecrbill.getBillDate();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="lrsj";
              ST_StrTmp=ctResult_Rst.incrdecrbill.getAccountDate();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="jydd";
              ST_StrTmp=ctResult_Rst.incrdecrbill.getShopid();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

							St_RtnResonps+=" />";



							Vector Vector_Tmp1=ctResult_Rst.incrdecrbill.getIndepotDetail();
							for (i=0;i<Vector_Tmp1.size();i++){
							St_RtnResonps+="<servlettrade "; 
							i_point=0;
							IncrDecrBillDetail IncrDecrBillDetail_tmp1=(IncrDecrBillDetail)Vector_Tmp1.elementAt(i);
              St_RtnResonps+="model_id";
              ST_StrTmp=IncrDecrBillDetail_tmp1.getBarCode();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="model_name";
              ST_StrTmp=IncrDecrBillDetail_tmp1.getModelName();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="dw";
              ST_StrTmp=IncrDecrBillDetail_tmp1.getModelUnit();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="sl";
              ST_StrTmp=""+IncrDecrBillDetail_tmp1.getQuantity();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

/*            St_RtnResonps+="stoc_no";
              ST_StrTmp="willbe定单编号";
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			
*/
              St_RtnResonps+="bz";
              ST_StrTmp=IncrDecrBillDetail_tmp1.getRemarks();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

							St_RtnResonps+=" />";							
							}


							
						}
				}
				//System.out.println(St_RtnResonps);
				St_RtnResonps+="</serversystem>";
				PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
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
		ST_StrErrCode="后台服务异常出错-4 Ck_040103";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		//System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
