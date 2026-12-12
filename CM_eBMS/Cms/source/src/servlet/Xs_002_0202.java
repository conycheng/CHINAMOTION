//<!--
//Function：
//Designed：	深圳润迅信息技术有限公司eBMS项目组
//Descript：
//Parameter：
//Author：		陈玮
//Updated：
//Date：			2001-03-20
//-->
// Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.

package servlet.cm.ebms.cmc.xs;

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

public class Xs_002_0202 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_xs002_0202.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"exchid",
              				"incode",
       								"outcode",
       								"site_id"
											};

	private static final String[] ST_OutXMLFiledDatas_1={//返回的DTD文档格式
											"exchid",
          						"exchtime",
          						"exchport",
          						"exchuser",
          						"exchamount",
          						"outproductname"
											};

	private static final String[] ST_OutXMLFiledDatas_2={//返回的DTD文档格式
											"modelcode_desc",
          						"com_price",
          						"qty",
          						"amount",
          						"sales_plan"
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

  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Xs_002_0202"));

	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";

	try
	{
  	XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		//XmlHandler_Handle.parseXML(req.getReader(), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
		resp.setContentType("text/xml;charset=gb2312");
		//resp.setContentType("text/xml");

			if ( Hashtable_Trade.isEmpty()) //上传结果为空值,不存在,返回-3
				{
				ST_StrErrCode="-3";
				St_RtnResonps+=ST_StrErrCode+"'>";
				}
				else
				{
				IN_Count=new Integer(0);
				//系统定义的字段名称
				Vector Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);
				//系统定义的字段相应的值
				Vector Vector_Value2 = new Vector();
				for (i=0;i<Vector_Value1.size()-1;i++)
				{
				XmlDtdAttObj XmlDtdAttObj_Value = (XmlDtdAttObj)Vector_Value1.elementAt(i);
				Vector_Value2.add((Object)XmlDtdAttObj_Value);
				}
				//相应的系统安全检查实例化定义
				CACheck CACheck_CA=new CACheck(Vector_Value2);

				IN_Count=new Integer(1);
				Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);

				String[] ST_ResultDatas=new String[ST_InXMLFiledDatas.length];

				for (i=0;i<ST_InXMLFiledDatas.length;i++)
				{
					for (j=0;j<Vector_Value1.size()-1;j++)
					{
						XmlDtdAttObj XmlDtdAttObj_Value1 = (XmlDtdAttObj)Vector_Value1.elementAt(j);
						if (ST_InXMLFiledDatas[i].equals(XmlDtdAttObj_Value1.getDtdAttName()))
						{
							ST_ResultDatas[i]=XmlDtdAttObj_Value1.getDtdAttValue();//找到匹配数据存储到ST_ResultDatas
							break;
						}
					}
				}

				//Context ctx = getInitialContext();

				//ejbCustomerHome home = (ejbCustomerHome) ctx.lookup("jndiCustomer");
				//ejbCustomerRemote ejbCustomerRemote_this = home.create();

				ctChangeComm CT_comm_temp = new ctChangeComm();

				ctChangeComm CT_comm_temp_model_name = new ctChangeComm();

				ejbChangeComm ejbChangeComm_temp = new ejbChangeComm();

				String ST_exchid = new String();
				String ST_incode = new String();
				String ST_outcode= new String();
				String ST_siteid = new String();

				String ST_model_name = new String();

				ST_exchid = (String)ST_ResultDatas[0];

				ST_incode = (String)ST_ResultDatas[1];

				ST_outcode = (String)ST_ResultDatas[2];

				ST_siteid = (String)ST_ResultDatas[3];

				CT_comm_temp_model_name = ejbChangeComm_temp.getModename(ST_outcode);

				if	(CT_comm_temp_model_name.i_result !=0 )
				{
					ST_StrErrCode=CT_comm_temp.ST_ErrorMsg;
					St_RtnResonps+=ST_StrErrCode + "'";
					St_RtnResonps+=">";
				}
				else
				{
					if (CT_comm_temp_model_name.i_result == 0 )
					{
						if (CT_comm_temp_model_name.ST_OutModeName == null) CT_comm_temp_model_name.ST_OutModeName ="";
						ST_model_name = CT_comm_temp_model_name.ST_OutModeName;
					}
				}

				CT_comm_temp = ejbChangeComm_temp.checkComm(ST_exchid,ST_incode,ST_siteid );

				if	(CT_comm_temp.i_result !=0 )
				{
					ST_StrErrCode=CT_comm_temp.ST_ErrorMsg;
					St_RtnResonps+=ST_StrErrCode + "'";
					St_RtnResonps+=">";
				}
				else
				{
					if (CT_comm_temp.i_result == 0 )
					{
						ST_StrErrCode="0";
			 		  St_RtnResonps+=ST_StrErrCode+"'";
						St_RtnResonps+=">";
						XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符

						Account account_temp = new Account();

						int point=0;

						account_temp = (Account)CT_comm_temp.account;

						String ST_StrTmp=new String("");

						St_RtnResonps+="<servlettrade ";

						St_RtnResonps+=ST_OutXMLFiledDatas_1[point++];
						ST_StrTmp=account_temp.getAccountID();
						if (ST_StrTmp==null) ST_StrTmp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
						ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
						St_RtnResonps+="='"+ ST_StrTmp + "' ";

						St_RtnResonps+=ST_OutXMLFiledDatas_1[point++];
						ST_StrTmp=account_temp.getDate();
						if (ST_StrTmp==null) ST_StrTmp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
						ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
						St_RtnResonps+="='"+ ST_StrTmp + "' ";

						St_RtnResonps+=ST_OutXMLFiledDatas_1[point++];
						ST_StrTmp=account_temp.getTransSitID();
						if (ST_StrTmp==null) ST_StrTmp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
						ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
						St_RtnResonps+="='"+ ST_StrTmp + "' ";

						St_RtnResonps+=ST_OutXMLFiledDatas_1[point++];
						ST_StrTmp=account_temp.getEmployeeID();
						if (ST_StrTmp==null) ST_StrTmp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
						ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
						St_RtnResonps+="='"+ ST_StrTmp + "' ";

						St_RtnResonps+=ST_OutXMLFiledDatas_1[point++];
						Float amount_temp;
						amount_temp=account_temp.getAmount();
						ST_StrTmp =(amount_temp!=null)?amount_temp.toString():"";
						if (ST_StrTmp==null) ST_StrTmp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
						ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
						St_RtnResonps+="='"+ ST_StrTmp + "' ";

						St_RtnResonps+=ST_OutXMLFiledDatas_1[point++];
						ST_StrTmp=ST_model_name;
						if (ST_StrTmp==null) ST_StrTmp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
						ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
						St_RtnResonps+="='"+ ST_StrTmp + "' ";

						St_RtnResonps+="/>";

						Vector vector_accountdetail = new Vector();
						vector_accountdetail = (Vector)account_temp.getAccountComm();

						for (i=0;i<vector_accountdetail.size();i++)
						{

								int point_temp=0;
								AccountComm accountcomm_temp = new AccountComm();
								accountcomm_temp=(AccountComm)vector_accountdetail.elementAt(i);
								String ST_StrTmp_2=new String("");

								St_RtnResonps+="<servlettrade2 ";

								St_RtnResonps+=ST_OutXMLFiledDatas_2[point_temp++];
								ST_StrTmp_2=accountcomm_temp.ST_ModelName;
								if (ST_StrTmp_2==null) ST_StrTmp_2="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_2);
								ST_StrTmp_2=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp_2 + "' ";

								St_RtnResonps+=ST_OutXMLFiledDatas_2[point_temp++];
								Float price_temp_2;
								price_temp_2=new Float(accountcomm_temp.f_Price);
								ST_StrTmp_2 =(price_temp_2!=null)?price_temp_2.toString():"";
								if (ST_StrTmp_2==null) ST_StrTmp_2="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_2);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp_2 + "' ";

								St_RtnResonps+=ST_OutXMLFiledDatas_2[point_temp++];
								Integer qty_temp_2;
								qty_temp_2=new Integer(accountcomm_temp.i_Count);
								ST_StrTmp_2 =(qty_temp_2!=null)?qty_temp_2.toString():"";
								if (ST_StrTmp_2==null) ST_StrTmp_2="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_2);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp_2 + "' ";

								St_RtnResonps+=ST_OutXMLFiledDatas_2[point_temp++];
								Float amount_temp_2;
								amount_temp_2=new Float(accountcomm_temp.f_Amount);
								ST_StrTmp_2 =(amount_temp_2!=null)?amount_temp_2.toString():"";
								if (ST_StrTmp_2==null) ST_StrTmp_2="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_2);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp_2 + "' ";

								St_RtnResonps+=ST_OutXMLFiledDatas_2[point_temp++];
								ST_StrTmp_2=accountcomm_temp.ST_PlanID;
								if (ST_StrTmp_2==null) ST_StrTmp_2="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_2);
								ST_StrTmp_2=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp_2 + "' ";

								St_RtnResonps+="/>";

						}
						}
				}
				}
				  PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
					St_RtnResonps+="</serversystem>";
					System.out.println(St_RtnResonps);
					responseWriter.println(St_RtnResonps);
				}

	catch (Exception e)
		{
			resp.setContentType("text/xml;charset=gb2312");
			System.out.println(e.toString());
			PrintWriter responseWriter1 = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
			St_RtnResonps="<?xml version='1.0'?>";
			St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
			St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
			ST_StrErrCode="系统异常错误";
			St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
			St_RtnResonps+="</serversystem>";
			System.out.println(St_RtnResonps);
			responseWriter1.println(St_RtnResonps);
		}
	}
}