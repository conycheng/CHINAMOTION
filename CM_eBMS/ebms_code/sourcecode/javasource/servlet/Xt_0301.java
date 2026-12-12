/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package servlet.cm.ebms.cmc.xt;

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

public class Xt_0301 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_xt0301.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;
	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
											};
	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
          "pers_id",
					"pers_name",
					"pers_grade",
					"pers_owner",
					"pers_area",
					"pers_tel",
					"pers_leaderid",
					"pers_property",
					"pers_build",
					"pers_staff",
					"pers_location",
					"pers_memo"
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
 	int i=0,j;
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Xt_0301"));
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";
	try{
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
	  resp.setContentType("text/xml;charset=gb2312");
		if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
			ST_StrErrCode="上传结果为空值,不存在,返回-3";
			St_RtnResonps+=ST_StrErrCode+"'>";
			}
		else{
			IN_Count=new Integer(0);

//...........................................................................
//...........................................................................
			//以下是CACheck的公用模块,2001-5-20 "f02"表示你的功能操作代码,如功能"采购查询"的代码是f02
			//if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"f02")) return;
			if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"Xt00103")) return;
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
			//开始调用EJB
			System.out.println("ejb call ===========================AAA");
			
			Context ctx = getInitialContext();
//			ejbTransSiteHome home = (ejbTransSiteHome) ctx.lookup("jndiTransSiteBean");
//			ejbTransSiteRemote ejbTransSite_tmp = home.create();
//			ejbTransSiteRemote ejbTransSite_This = home.create(CACheck_CA);
			
			TransSite TransSite_Value;
			String ST_Type=new String("");
			ST_Type="3";
			
//			ctQryTransSite ctQryTransSite_Rst=ejbTransSite_tmp.qryTransSite(ST_ResultDatas[0],ST_ResultDatas[1],ST_ResultDatas[2],ST_Type);

//modified by zhangguihua			
			ejbTransSite ejbTransSite_tmp = new ejbTransSite();
//modified by zhangguihua
			ctQryTransSite ctQryTransSite_Rst=ejbTransSite_tmp.qryTransSite(ST_ResultDatas[0],ST_ResultDatas[1],ST_ResultDatas[2],ST_Type);
			System.out.println(" ctQryTransSite ");
			ST_StrErrCode=ctQryTransSite_Rst.ST_ErrorMsg;
			if (ctQryTransSite_Rst==null){
				St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
				}
			else {
					if (ctQryTransSite_Rst.i_result !=0 ){
				 		System.out.println(" the error is "+ctQryTransSite_Rst.ST_ErrorMsg);
						St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的transite值为空,不存在,返回-1
						}
					else{
					 		if (ctQryTransSite_Rst.V_TransSite==null){
					 			System.out.println(" the error is "+ctQryTransSite_Rst.ST_ErrorMsg);
								St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的雇员值为空,不存在,返回-1
								}
							else{
								Vector V_TransSite=ctQryTransSite_Rst.V_TransSite;
								if (V_TransSite.size()<=0){
									//ST_StrErrCode="0";
									ST_StrErrCode="查询结果为空,不存在,返回-2 ";
									St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的transite值长度为0,结果正确,仅仅没有查到相关值,返回0
									//St_RtnResonps+="<servlettrade/>";
									}
						 		else{
									ST_StrErrCode="0";
									St_RtnResonps+=ST_StrErrCode+"'> ";
									XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符
//	TransSite TransSite_Value;
								  String ST_StrTmp=new String("");
									for (i=0;i<V_TransSite.size();i++){
										St_RtnResonps+="<servlettrade ";
										TransSite_Value=(TransSite)V_TransSite.elementAt(i);
										int point=0;
										Integer Int_Tmp=new Integer(0);										

										//结果放到XML中返回
										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp=TransSite_Value.getTransSiteID();
										if (ST_StrTmp==null) ST_StrTmp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";
					
										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp=TransSite_Value.getName();
										if (ST_StrTmp==null) ST_StrTmp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";
					
										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp=TransSite_Value.getLevel();
										if (ST_StrTmp==null) ST_StrTmp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";
 
										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp = TransSite_Value.getOwnerName();
										if (ST_StrTmp==null) ST_StrTmp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";
					
										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp=TransSite_Value.getAreaID();
										if (ST_StrTmp==null) ST_StrTmp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";
			
										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp=TransSite_Value.getPhone();
										if (ST_StrTmp==null) ST_StrTmp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";
			
										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp=TransSite_Value.getManager();
										if (ST_StrTmp==null) ST_StrTmp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";										

										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp=TransSite_Value.getAttribute();
										if (ST_StrTmp==null) ST_StrTmp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";

										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp=TransSite_Value.getBuildDate();
										if (ST_StrTmp==null) ST_StrTmp="";
										//else ST_StrTmp=ST_StrTmp.substring(0,10);
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";

										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										Int_Tmp=TransSite_Value.getClerkCount();
										if (Int_Tmp==null) Int_Tmp=new Integer(0);
										ST_StrTmp=Int_Tmp.toString();
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";

										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp=TransSite_Value.getAddress();
										if (ST_StrTmp==null) ST_StrTmp="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp + "' ";
												
										St_RtnResonps+=ST_OutXMLFiledDatas[point++];
										ST_StrTmp=TransSite_Value.getRemark();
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
//				ejbTransSite_tmp.remove();
			}
		St_RtnResonps+="</serversystem>";
		System.out.println(St_RtnResonps);
		PrintWriter responseWriter = resp.getWriter();
		responseWriter.println(St_RtnResonps);
		}
	catch (Exception e) {
		System.out.println(e.toString());
		PrintWriter responseWriter1 = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		St_RtnResonps="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
		St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
		ST_StrErrCode="服务器小应用程序Xt_0301异常,返回-4!";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
