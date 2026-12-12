/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package servlet.cm.ebms.cmc.gsm;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcejb.*;
import cm.ebms.cmc.cmcbusobj.*;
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

public class gsm_002_0103 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_xt0101add.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;
	private static final String[] ST_InXMLFiledDatas={ 	//上传的数据的DTD文档格式
              "pers_01",
              "pers_02",
              "pers_03",
              "pers_04", 
					    "pers_05",
					    "pers_06",
					    "pers_07",
					    "pers_08",
					    "pers_09",
					    "pers_10",
					    "pers_11",
					    "pers_12",
					    "pers_13",
					    "pers_14",
					    "pers_15",
					    "pers_16",
					    "pers_17",
					    "pers_18",
					    "pers_19",
					    "pers_20",
					    "pers_21",
					    "pers_22",
					    "pers_23",
					    "pers_24",
					    "pers_25",
					    "pers_26",
					    "pers_27",
					    "pers_28",
					    "pers_29",
					    "pers_30",
					    "pers_31",
					    "pers_32",
					    "pers_33",
					    "pers_34",
					    "pers_35"					 
					    };
										
	private static final String[] ST_InXMLFiledFee={ 		//上传的数据的DTD文档格式
              "pers_one",
              "pers_two",
              "pers_thr",
              "pers_four",
              "pers_five",
              "pers_six"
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
  String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");
 
  XmlHandler XmlHandler_Handle = new XmlHandler();
  Integer IN_Count=new Integer(0);

 	int i=0,j,k;
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("gsm_002_0103"));
	
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";
	
	try{
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
		System.out.println("the IN_Count is "+Hashtable_Trade.size());
	  resp.setContentType("text/xml;charset=gb2312");
		
		if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
			ST_StrErrCode="上传结果为空值,不存在,返回-3";
			St_RtnResonps+=ST_StrErrCode+"'>";
			}
		else{
			
			
			IN_Count=new Integer(0);

			//以下是CACheck的公用模块,2001-5-20 "f02"表示你的功能操作代码,如功能"采购查询"的代码是f02
			//if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"f02")) return;
			//if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"Xt00101")) return;
			//以上是CACheck的公用模块,2001-5-20


			Vector Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);
			Vector Vector_Value2 = new Vector();
			for (i=0;i<Vector_Value1.size()-1;i++){
				XmlDtdAttObj XmlDtdAttObj_Value = (XmlDtdAttObj)Vector_Value1.elementAt(i);
				Vector_Value2.add((Object)XmlDtdAttObj_Value);
				}
			CACheck CACheck_CA=new CACheck(Vector_Value2);
		
		
		
		
		
			
			IN_Count=new Integer(1);
			Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);

			GsmCust GsmCust_Values=new GsmCust();
			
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
			
			i=0;
			GsmCust_Values.Cust_id				      =	(ST_ResultDatas[i++]);
			GsmCust_Values.Open_type			      =	(ST_ResultDatas[i++]);
			GsmCust_Values.Gsm_no					      =	(ST_ResultDatas[i++]);
			GsmCust_Values.Serial_no			      =	(ST_ResultDatas[i++]);
			GsmCust_Values.Hold_card_id         =	(ST_ResultDatas[i++]); 
			GsmCust_Values.Password             =	(ST_ResultDatas[i++]); 
			GsmCust_Values.Call_broadcast       =	(ST_ResultDatas[i++]); 
			GsmCust_Values.Sim_id               =	(ST_ResultDatas[i++]); 
			GsmCust_Values.Join_date			      =	(ST_ResultDatas[i++]);
			//GsmCust_Values.International        =	"";//(ST_ResultDatas[i++]);
			i++;
			//GsmCust_Values.Inter_roam           =	"";//(ST_ResultDatas[i++]);
			i++;
			GsmCust_Values.Call_display         =	(ST_ResultDatas[i++]);
			GsmCust_Values.Call_forward         =	(ST_ResultDatas[i++]);
			GsmCust_Values.Call_wap             =	(ST_ResultDatas[i++]);
			GsmCust_Values.Call_voice           =	(ST_ResultDatas[i++]);
			GsmCust_Values.User_type            =	(ST_ResultDatas[i++]);
			GsmCust_Values.User_name						=	(ST_ResultDatas[i++]);
			GsmCust_Values.Tele                 =	(ST_ResultDatas[i++]);
			GsmCust_Values.Zipcode              =	(ST_ResultDatas[i++]);
			GsmCust_Values.Address              =	(ST_ResultDatas[i++]);
			GsmCust_Values.Cert_no              =	(ST_ResultDatas[i++]);
			GsmCust_Values.Cert_add             =	(ST_ResultDatas[i++]);
			GsmCust_Values.Cust_type            =	(ST_ResultDatas[i++]);
			GsmCust_Values.Club_card_no         =	(ST_ResultDatas[i++]);
			GsmCust_Values.Location_type        =	(ST_ResultDatas[i++]);
			GsmCust_Values.Grt_cert_no          =	(ST_ResultDatas[i++]);
			GsmCust_Values.Guarantor            =	(ST_ResultDatas[i++]);
			GsmCust_Values.Grt_tele             =	(ST_ResultDatas[i++]);
			GsmCust_Values.Grt_address              =	(ST_ResultDatas[i++]);
			GsmCust_Values.Autopay_code         =	(ST_ResultDatas[i++]);
			GsmCust_Values.Autopay_bank         =	(ST_ResultDatas[i++]);
			GsmCust_Values.Autopay_bank_account =	(ST_ResultDatas[i++]);
			GsmCust_Values.Autopay_com					=	(ST_ResultDatas[i++]); 
			GsmCust_Values.Ensure_com_id        =	(ST_ResultDatas[i++]); 
			GsmCust_Values.Ensure_date          =	(ST_ResultDatas[i++]); 
			
			Vector V_GsmCust=new Vector();
			V_GsmCust.add(GsmCust_Values);
			
			
			
			
			
			
			
			Vector V_GsmFee=new Vector();
			Vector V_GsmOpr=new Vector();
			
			for (k=2;k<Hashtable_Trade.size();k++){ 
			
			IN_Count=new Integer(k);
			Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);
			
			GsmFee GsmFee_Values=new GsmFee();
			GsmOpr   GsmOpr_Values=new GsmOpr();

			
			String[] ST_ResultFee=new String[ST_InXMLFiledFee.length];

			for (i=0;i<ST_InXMLFiledFee.length;i++){
				for (j=0;j<Vector_Value1.size()-1;j++){
						XmlDtdAttObj XmlDtdAttObj_Value1 = (XmlDtdAttObj)Vector_Value1.elementAt(j);
						if (ST_InXMLFiledFee[i].equals(XmlDtdAttObj_Value1.getDtdAttName())){
						ST_ResultFee[i]=XmlDtdAttObj_Value1.getDtdAttValue();//找到匹配数据存储到ST_ResultFee
						break;
						}
				}
			}
			
			i=0;
			GsmFee_Values.fee_type=					(ST_ResultFee[i++]);
			GsmFee_Values.fee_amount=				(ST_ResultFee[i++]);
			GsmOpr_Values.new_id=						(ST_ResultFee[i++]);

			
			GsmFee_Values.fee_discounter=		(ST_ResultFee[i++]);
			GsmFee_Values.fee_discount=			(ST_ResultFee[i++]);
			GsmFee_Values.fee_real_amount=	(ST_ResultFee[i++]);
			
			GsmOpr_Values.opr_code=					(ST_ResultFee[0]);			
			GsmOpr_Values.opr_ctGsmFee=(GsmFee)GsmFee_Values;
			
						
			V_GsmFee.add(GsmFee_Values);
			V_GsmOpr.add(GsmOpr_Values);
				
			}




	
			//开始调用EJB
			System.out.println("ejb call ===========================AAA");			
			/*Context ctx = getInitialContext();
			ejbGSMServiceHome home = (ejbGSMServiceHome) ctx.lookup("ejbGSMService");
			ejbGSMService ejbGSMService_tmp = home.create();
			//ejbGSMServiceRemote ejbGSMService_This = home.create(CACheck_CA);*/
			ejbGsmCustomer  ejbGsmCustomer_temp = new ejbGsmCustomer();
			
			
			System.out.println("ejb call ===========================BBB");
			

		
		
			ctGsmTranobj	ctQryGsmTranobj_con=new  	ctGsmTranobj();
			
			ctQryGsmTranobj_con.V_GsmCust=V_GsmCust;
			ctQryGsmTranobj_con.V_GsmFee=V_GsmFee;
			ctQryGsmTranobj_con.V_GsmFee=V_GsmOpr;

			
			//ctGsmTranobj ctQryGsmTranobj_Rst=ejbGSMService_tmp.updateGsmCustInfo(ctQryGsmTranobj_con,0);
			ctResult ctQryGsmTranobj_Rst=ejbGsmCustomer_temp.insert(ctQryGsmTranobj_con);
			
			
			System.out.println(" ctGsmTranobj ");
			//调用EJB结束
			
			
	
	if (ctQryGsmTranobj_Rst==null){
		St_RtnResonps+=ST_StrErrCode+"'>";				//查询结果为空,不存在,返回-1
		}
	else {
			if (ctQryGsmTranobj_Rst.i_result !=0 ){
		 		System.out.println(" the error is "+ctQryGsmTranobj_Rst.ST_ErrorMsg);
				St_RtnResonps+=ST_StrErrCode+"'>";		
				}
				else{
					ST_StrErrCode="0";
					St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的store值长度为0,结果正确,仅仅没有查到相关值,返回0
					}
				//ejbTransSite_This.remove();
				}
			St_RtnResonps+="</serversystem>";
			System.out.println(St_RtnResonps);
			PrintWriter responseWriter = resp.getWriter();
			responseWriter.println(St_RtnResonps);
			}
		}
	catch (Exception e) {
		System.out.println(e.toString());
		PrintWriter responseWriter1 = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		St_RtnResonps="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
		St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
		ST_StrErrCode="服务器小应用程序Xt_0102add异常,返回-4!";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
