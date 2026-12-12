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

public class Ck_010402 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
  private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_ck010402_01.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
											};

	private static final String[] ST_OutXMLFiledHeadDatas={//返回的DTD文档格式
											"stor_rec_no",
											"stor_rec_time",
											"stoc_no",
											"stor_id",
											"dhsj",
											"supply_id",
											"stor_rec_mark"
											};
	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
											"model_id",
											"model_name",
											"dw",
											"jhsl",
											"store_in_det_count",
											"sotre_batch_validdate",
											"bz",
											"rklx",
											"count"
											};

	private static final String[] ST_OutXMLFiledDetailDatas={//返回的DTD文档格式
											"serial_no",
											"class_id",
											"quantity"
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
	int i_point=0,j_point=0;

  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Ck_010402"));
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
if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"ck00104")) return;

		Vector Vector_trans=new Vector();  
		Vector V_CommOne=new Vector();

		String[][] ST_TmpValues=GetOneElement.getValues("clienttrade",Hashtable_Trade);
		////System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][1]);
		//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][2]);



			//开始调用EJB
			//Context ctx = getInitialContext();
			//ejbStoreInBean ejbStoreInHome_tmp = new ejbStoreInBean();
			//ejbStoreInHome home = (ejbStoreInHome) ctx.lookup("jndiStoreInBean");
			//ejbStoreInRemote ejbStoreInRemote_This = home.create(CACheck_CA);
			//ctQryStoreLevel ctResult_Rst=ejbStoreInRemote_This.inpOrderBill(ST_ResultDatas[2]);

			//ejbTransSite ejbStoreInBean		
			//TransSite OrderBill 
			//ctQryTransSite ctQryStoreLevel
			
			
			ejbStoreInBean ejbStoreInBean_tmp = new ejbStoreInBean();
			OrderBill OrderBill_Value;
			String ST_Type=new String("");
			
			ctQryStoreLevel ctResult_Rst=ejbStoreInBean_tmp.qryStoreLevelDet(ST_TmpValues[0][2]);
      ST_StrErrCode=ctResult_Rst.ST_ErrorMsg;
			//System.out.println("3++++");
			////System.out.println("ctResult_Rst.OrderBill.getBillid="+ctResult_Rst.orderbill.getBillid());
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
					 		if (ctResult_Rst.indepotbill==null){
					 			//System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
								St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的雇员值为空,不存在,返回-1
								}
							else{
									ST_StrErrCode="0";

									St_RtnResonps+=ST_StrErrCode+"'> ";
									XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符
//	TransSite TransSite_Value;
								  String ST_StrTmp=new String("");
//St_RtnResonps+="<servletheadtrade stor_id='SH01' dhsj='2001-03-31' supply_id='联通' stor_rec_mark='测试数据' />";
									
									St_RtnResonps+="<servletheadtrade ";
St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++]+"='"+ctResult_Rst.indepotbill.getInId()+"' ";
St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++]+"='2001-05-01' ";//WillBe入库时间
St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++]+"='"+ctResult_Rst.indepotbill.getOrderId()+"' ";
St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++]+"='001' ";//WillBe入库地点
St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++]+"='2001-05-11' ";//WillBe到货时间
St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++]+"='"+ctResult_Rst.indepotbill.getSupplyName()+"' ";
St_RtnResonps+=ST_OutXMLFiledHeadDatas[i_point++]+"='"+ctResult_Rst.indepotbill.getRemark()+"' ";
St_RtnResonps+="/>";

						Vector Vector_Tmp1=ctResult_Rst.indepotbill.getInDepotDetail();
						for (i=0;i<Vector_Tmp1.size();i++){
							//Vector Vector_Tmp2=(Vector)Vector_Tmp1.elementAt(i);
							//
							//....
							//for (j=0;j...) Vector_Tmp2.size();

							St_RtnResonps+="<servlettrade "; 
							i_point=0;
							InDepotBillDetail InDepotBillDetail_tmp1=(InDepotBillDetail)Vector_Tmp1.elementAt(i);


St_RtnResonps+=ST_OutXMLFiledDatas[i_point++]+"='"+InDepotBillDetail_tmp1.getModelCode()+"' ";
St_RtnResonps+=ST_OutXMLFiledDatas[i_point++]+"='"+InDepotBillDetail_tmp1.getModelName()+"' ";
St_RtnResonps+=ST_OutXMLFiledDatas[i_point++]+"='"+InDepotBillDetail_tmp1.getModelUnit()+"' ";
St_RtnResonps+=ST_OutXMLFiledDatas[i_point++]+"='"+InDepotBillDetail_tmp1.getQty()+"' ";
St_RtnResonps+=ST_OutXMLFiledDatas[i_point++]+"='"+InDepotBillDetail_tmp1.getInQty()+"' ";
St_RtnResonps+=ST_OutXMLFiledDatas[i_point++]+"='"+InDepotBillDetail_tmp1.getValidDate()+"' ";
St_RtnResonps+=ST_OutXMLFiledDatas[i_point++]+"='"+InDepotBillDetail_tmp1.getRecMark()+"' ";
St_RtnResonps+=ST_OutXMLFiledDatas[i_point++]+"='"+InDepotBillDetail_tmp1.getRecType()+"' ";
St_RtnResonps+=ST_OutXMLFiledDatas[i_point++]+"='"+InDepotBillDetail_tmp1.getInQty()+"' ";
St_RtnResonps+="/>";							

V_CommOne=new Vector(); 
V_CommOne=InDepotBillDetail_tmp1.getCommOne();
j_point=0;
for (j=0;j<V_CommOne.size();j++)
{
	CommOne CommOne_tmp1=(CommOne)V_CommOne.elementAt(j);
	St_RtnResonps+="<servlettradedetail ";
	St_RtnResonps+="serial_no='"+j_point+"' ";
	St_RtnResonps+="class_id='"+CommOne_tmp1.getSerialNo()+"' ";
	St_RtnResonps+="quantity='"+CommOne_tmp1.getCount()+"' ";
	St_RtnResonps+="/>";	
	j_point=j_point+1;
	//System.out.println("sn="+CommOne_tmp1.getSerialNo());
	//System.out.println("gs="+CommOne_tmp1.getCount());
}

							}
//System.out.println(St_RtnResonps);
			    //St_RtnResonps+="<servletheadtrade stor_rec_no='' stor_rec_time='2001-03-31' stoc_no='"+ctResult_Rst.orderbill.getBillid()+"' stor_id='SH01' dhsj='2001-03-31' supply_id='联通' stor_rec_mark='测试数据' />";
          //St_RtnResonps+="<servlettrade model_name='0010000100' dw='个' jhsl='30' store_in_det_count='29' sotre_batch_validdate ='2001-06-01' bz='无' rklx='代销'  count='6'  />";//count='6'  
          //St_RtnResonps+="<servlettrade model_name='0010000101' dw='个' jhsl='30' store_in_det_count='28' sotre_batch_validdate ='2001-06-01' bz='无' rklx='代销'  count='0'  />";//count='0'  
          //St_RtnResonps+="<servlettrade model_name='0010000102' dw='个' jhsl='30' store_in_det_count='27' sotre_batch_validdate ='2001-06-01' bz='无' rklx='代销'  count='4'  />";

//          St_RtnResonps+="<servlettradedetail serial_no='9'  class_id='01' quantity='1'  />";// serial_no='0'
//          St_RtnResonps+="<servlettradedetail serial_no='7'  class_id='02' quantity='10'  />";
//          St_RtnResonps+="<servlettradedetail serial_no='8'   class_id='03' quantity='3'  />";
//          St_RtnResonps+="<servlettradedetail serial_no='6'    class_id='01' quantity='4'  />"; 
//          St_RtnResonps+="<servlettradedetail serial_no='5'    class_id='02' quantity='5'  />";
//          St_RtnResonps+="<servlettradedetail serial_no='4'    class_id='03' quantity='16'  />";
//          St_RtnResonps+="<servlettradedetail serial_no='3'   class_id='04' quantity='17'  />";
//          St_RtnResonps+="<servlettradedetail serial_no='2'   class_id='06' quantity='2'  />";
//          St_RtnResonps+="<servlettradedetail serial_no='0'   class_id='05' quantity='2'  />";
//          St_RtnResonps+="<servlettradedetail serial_no='1'    class_id='06' quantity='2'  />";

          St_RtnResonps+="</serversystem>";
          //System.out.println("St_RtnResonps  is "+St_RtnResonps);

										}
								}
							}
			
			
			
			
/*请不要删除
			ejbStoreLeveHome home = (ejbStoreLeveHome) ctx.lookup("jndiZgh");
			//System.out.println("1++++");
			ejbStoreLeveRemote ejbStoreLeveRemote_This = home.create();
			//System.out.println("2++++");
请不要删除*/			
//add wy ====begin

	
// add wy ====end
			

			PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
      responseWriter.println(St_RtnResonps);
		}
	}
	catch (Exception e) {
		//System.out.println(e.toString());
		PrintWriter responseWriter1 = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		St_RtnResonps="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
		St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
		ST_StrErrCode="后台服务异常出错-4 Ck_010402";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		//System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
