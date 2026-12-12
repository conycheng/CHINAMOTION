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

public class Xs_001_INVOICE extends HttpServlet{

private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
private static final String ST_DTDErrorNoName="errorno";
private static final String ST_DTDServerSystemName="system_id";
private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
private static final String ST_ServerDTD=new String("dtd/out_xs001_INVOICE.dtd");
private String ST_ServerURL=new String("");
private String parserClass;

private static final String[] ST_InXMLFiledDatas_Sys={ 	//上传的DTD文档格式1
											"user_name",
											"password",
											"system_id",
											"dianmian_id"
											};

private static final String[] ST_InXMLFiledDatas={ 			//上传的DTD文档格式
											"Invoice_no",		             			//发票号
											"Retail_tran_no"			            //商品交易编号
											};

private static final	String[] ST_OutXMLFiledDatas={		//返回的DTD文档格式
											"Result"													//发票处理返回结果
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
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Xs_001_INVOICE"));
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";
	try
	{
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
		resp.setContentType("text/xml;charset=gb2312");
	
		if	( Hashtable_Trade.isEmpty()) //上传结果为空值,不存在,返回-3
				{
					ST_StrErrCode="-3";
					St_RtnResonps+=ST_StrErrCode+"'>";
				}
			else
				{
					//CA检查程序，对系统功能进行权限检查
					//if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"xs001_01")) return;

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
			
			IN_Count=new Integer(0);
			Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);

			String[] ST_ResultDatas=new String[ST_InXMLFiledDatas_Sys.length];
			for (i=0;i<ST_InXMLFiledDatas_Sys.length;i++)
			{
				for (j=0;j<Vector_Value1.size();j++)
				{
					XmlDtdAttObj XmlDtdAttObj_Value1 = (XmlDtdAttObj)Vector_Value1.elementAt(j);
					if (ST_InXMLFiledDatas_Sys[i].equals(XmlDtdAttObj_Value1.getDtdAttName()))
					{
						ST_ResultDatas[i]=XmlDtdAttObj_Value1.getDtdAttValue();//找到匹配数据存储到ST_ResultDatas
						break;
					}
				}
			}

			String[][] ST_ArrayValue_temp=GetOneElement.getValues("clienttrade",Hashtable_Trade);
			System.out.println("-------length-----------" + ST_ArrayValue_temp.length);
			ctInvoice CT_Invoice = new ctInvoice();

			Invoice Invoice_temp;

			for (i=0;i<ST_ArrayValue_temp.length;i++)
			{
				Invoice_temp  = new Invoice();

				Invoice_temp.setInvoice_type("01");  
				
				System.out.println("-------i-----------" + i); 
				
				System.out.println("-------1-----------" + ST_ArrayValue_temp[i][0]);              
				Invoice_temp.setInvoice_no(ST_ArrayValue_temp[i][0]);
				
				System.out.println("-------2-----------" + ST_ArrayValue_temp[i][1]);
				Invoice_temp.setRetail_tran_no(new Long(ST_ArrayValue_temp[i][1]));
				
				System.out.println("-------20-----------" );
				Invoice_temp.setIf_delete(new Integer("1"));				
				
				System.out.println("-------3-----------");
				Invoice_temp.setTran_site(ST_ResultDatas[3]);
				
				System.out.println("-------4-----------");
				Invoice_temp.setPrint_user(ST_ResultDatas[0]);
				
				System.out.println("-------5-----------");
				CT_Invoice.V_Invoice.addElement(Invoice_temp);
			}

			//Context ctx = getInitialContext();

			ejbInvoiceBean ejbInvoiceRemote_this = new ejbInvoiceBean();

			System.out.println("------------------ejb is begin------------------------");
			CT_Invoice = ejbInvoiceRemote_this.manageInvoice(CT_Invoice);
			System.out.println("------------------ejb is end ------------------------");
			if	(CT_Invoice.i_result !=0  )
			{
					ST_StrErrCode=(String)CT_Invoice.ST_ErrorMsg;
					St_RtnResonps+=ST_StrErrCode + "'";
					St_RtnResonps+=">";
			}

			else

			{
					if (CT_Invoice.i_result==0)
					{
						ST_StrErrCode="0";
			 			St_RtnResonps+=ST_StrErrCode+"'";
						St_RtnResonps+=">";
						XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符

						int point=0;

						String ST_StrTmp=new String("");

						St_RtnResonps+="<servlettrade ";

						St_RtnResonps+=ST_OutXMLFiledDatas[point++];
						ST_StrTmp="0";
						if (ST_StrTmp==null) ST_StrTmp="";
						XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
						ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
						St_RtnResonps+="='"+ ST_StrTmp + "' ";

						St_RtnResonps+="/>";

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