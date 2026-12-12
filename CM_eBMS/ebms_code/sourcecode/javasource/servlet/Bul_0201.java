/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package servlet.cm.ebms.cmc.bul;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcejb.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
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

public class Bul_0201 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_bu2_1.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
											};

	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
											"subject",		          //发布标题
											"sender",    	          //发布人
											"b_date", 		          //发布日期
											"b_open", 		          //是否公开，原始1-公开,非1不公开，查询返回界面上用是否表示
											"content" 		          //内容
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
	resp.setContentType("text/xml;charset=gb2312");
  String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");
  XmlHandler XmlHandler_Handle = new XmlHandler();
  Integer IN_Count=new Integer(0);
 	int i=0,j;
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Bul_0201"));
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  //St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='0'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";
	try{
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
		if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
			ST_StrErrCode="上传结果为空值,不存在,返回-3";
			St_RtnResonps+=ST_StrErrCode+"'>";
			}
		else{
			IN_Count=new Integer(0);
//...........................................................................
			//以下是CACheck的公用模块,2001-5-20 "f02"表示你的功能操作代码,如功能"采购查询"的代码是f02
			if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"bul003")) return;
			//以上是CACheck的公用模块,2001-5-20
//...........................................................................			
			Context ctx = getInitialContext();
			String[][] ST_ResultDatas=GetOneElement.getValues("clienttrade",Hashtable_Trade);
			ejbBulletinQryBean ejbBulletinQryBean_Tmp1=new ejbBulletinQryBean();
			ctBulletinQry ctBulletinQry_Rst=ejbBulletinQryBean_Tmp1.qryBulletinUnit(ST_ResultDatas[0]);
			if (ctBulletinQry_Rst==null){
				ST_StrErrCode="返回值为空！";
				St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
				}
			else {
				if (ctBulletinQry_Rst.i_result !=0 ){
			 		System.out.println(" the error is "+ctBulletinQry_Rst.ST_ErrorMsg);
					St_RtnResonps+=ctBulletinQry_Rst.ST_ErrorMsg+"'>";//查询结果的雇员值为空,不存在,返回-1
					}
				else{
				 		if (ctBulletinQry_Rst.V_BulletinUnit==null){
				 			System.out.println(" the error is "+ctBulletinQry_Rst.ST_ErrorMsg);
							St_RtnResonps+=ctBulletinQry_Rst.ST_ErrorMsg+"'>";//查询结果的雇员值为空,不存在,返回-1
							}
						else{
							Vector V_BulletinUnit=ctBulletinQry_Rst.V_BulletinUnit;
							if (V_BulletinUnit.size()<=0){
							ST_StrErrCode="查询结果为0,没有查到相关值,返回0";
							St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的雇员值长度为0,结果正确,仅仅没有查到相关值,返回0
							}
					 		else{
								ST_StrErrCode="0";
								St_RtnResonps+=ST_StrErrCode+"'> ";
								XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符
								String ST_StrTmp=new String("");
								for (i=0;i<V_BulletinUnit.size();i++){
									St_RtnResonps+="<servlettrade ";
									BulletinUnit BulletinUnit_Tmp1=(BulletinUnit)V_BulletinUnit.elementAt(i);
									int point=0;
									//结果放到XML中返回		
									//发布标题
									//发布人
									//发布日期
									//是否公开，原始1-公开,非1不公开，查询返回界面上用是否表示
									//内容

									//	1
									St_RtnResonps+=ST_OutXMLFiledDatas[point++];
									ST_StrTmp=BulletinUnit_Tmp1.getSubject();
									if (ST_StrTmp==null) ST_StrTmp="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
									ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp + "' ";			
														
									//	2
									St_RtnResonps+=ST_OutXMLFiledDatas[point++];
									ST_StrTmp=BulletinUnit_Tmp1.getSender();
									if (ST_StrTmp==null) ST_StrTmp="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
									ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp + "' ";								

									//	3
									St_RtnResonps+=ST_OutXMLFiledDatas[point++];
									ST_StrTmp=BulletinUnit_Tmp1.getB_Date();
									if (ST_StrTmp==null) ST_StrTmp="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
									ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp + "' ";								

									//	4
									St_RtnResonps+=ST_OutXMLFiledDatas[point++];
									ST_StrTmp=BulletinUnit_Tmp1.getB_Open();
									if (ST_StrTmp==null) ST_StrTmp="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
									ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
									if (ST_StrTmp.equals("1"))
										ST_StrTmp="是";
									else
										ST_StrTmp="否";
									St_RtnResonps+="='"+ ST_StrTmp + "' ";								

									//	5
									St_RtnResonps+=ST_OutXMLFiledDatas[point++];
									ST_StrTmp=BulletinUnit_Tmp1.getContent();
									if (ST_StrTmp==null) ST_StrTmp="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
									ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
									ST_StrTmp=BulletinReplace.BulletinRepRev(ST_StrTmp);
									
									System.out.println("ST_StrTmp is:"+ST_StrTmp);
									St_RtnResonps+="='"+ ST_StrTmp + "' ";								
									St_RtnResonps+="/>";																		
								}
							}
						}
					}
				}
			}	
/*
			St_RtnResonps+="<servlettrade subject	 = '消息1' sender		 = '章桂华' b_date	 = '2002-7-1' b_open	= '是' content='55555555555555555555555555555555555555587ghfdhhhhhhhhhhjjjjjjjjjjjjjjjjjjjjjjj'/>";
			St_RtnResonps+="<servlettrade subject	 = '消息2' sender		 = '王海鸥' b_date	 = '2002-7-2' b_open	= '否' content='33'/>";
			St_RtnResonps+="<servlettrade subject	 = '消息3' sender		 = '姚主任' b_date	 = '2002-7-3' b_open	= '是' content='33'/>";
			St_RtnResonps+="<servlettrade subject	 = '消息4' sender		 = 'admin'  b_date	 = '2002-7-4' b_open	= '否' content='33'/>";
			St_RtnResonps+="<servlettrade subject	 = '消息5' sender		 = 'TESING' b_date	 = '2002-7-4' b_open	= '是' content='33'/>";
			St_RtnResonps+="<servlettrade subject	 = '消息6' sender		 = 'TESING' b_date	 = '2002-7-4' b_open	= '否' content='33'/>";
			St_RtnResonps+="<servlettrade subject	 = '消息7' sender		 = 'TESING' b_date	 = '2002-7-4' b_open	= '是' content='33'/>";
*/
			St_RtnResonps+="</serversystem>";
			System.out.println(St_RtnResonps);
			PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
			responseWriter.println(St_RtnResonps);
			}		
	catch (Exception e) {
		System.out.println(e.toString());
		PrintWriter responseWriter1 = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		St_RtnResonps="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
		St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
		//ST_StrErrCode="异常,返回-4";
		ST_StrErrCode="异常,返回-4";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		//System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
