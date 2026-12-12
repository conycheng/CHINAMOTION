/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package servlet.cm.ebms.cmc.xs;


import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.customer.*;
import cm.ebms.cmc.cmcejb.*;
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

public class Xs_002_050102 extends HttpServlet{

  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_xs002_050102.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

 	String[] ST_StrInXMLFiledDatas=
 											{ 							//上传的数据的DTD文档格式
											"cust_name",		//姓名
											"cust_sex",			//性别
											"cust_age",			//年龄
											"cust_type",		//客户类别
											"cust_tele",		//电话
											"cust_address",	//地址
											"cust_mark"			//备注
									    };

 	String[] ST_StrOutXMLFiledDatas=
 											{ 							//上传的数据的DTD文档格式
											"result"				//登记结果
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

	public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
		this.ST_ServerURL = new HttpUtils().getRequestURL(req).toString();

		String ST_StrErrCode=new String("-1");
		String St_RtnResonps=new String("");

  	XmlHandler XmlHandler_Handle = new XmlHandler();

  	Integer IN_Count=new Integer(0);

 		int i=0,j;

  	this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Xs_002_050102"));

		St_RtnResonps+="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  	St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";

	try{
     	XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
			//XmlHandler_Handle.parseXML(req.getReader(), parserClass);
			java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
			resp.setContentType("text/xml;charset=gb2312");
			//resp.setContentType("text/xml");

		if	( Hashtable_Trade.isEmpty()) //上传结果为空值,不存在,返回-3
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

				IN_Count=new Integer(0);

				Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);

				String[] ST_ResultDatas=new String[ST_StrInXMLFiledDatas.length];

				for (i=0;i<ST_StrInXMLFiledDatas.length;i++)
				{
					for (j=0;j<Vector_Value1.size()-1;j++)
					{
						XmlDtdAttObj XmlDtdAttObj_Value1 = (XmlDtdAttObj)Vector_Value1.elementAt(j);
						if (ST_StrInXMLFiledDatas[i].equals(XmlDtdAttObj_Value1.getDtdAttName()))
							{
							ST_ResultDatas[i]=XmlDtdAttObj_Value1.getDtdAttValue();//找到匹配数据存储到ST_ResultDatas
							break;
							}
					}
				}

				//Context ctx = getInitialContext();

				String[][] ST_ArrayValue_temp=GetOneElement.getValues("clienttrade",Hashtable_Trade);

				//ejbCustomerHome home = (ejbCustomerHome) ctx.lookup("jndiCustomer");
				//ejbCustomerRemote ejbCustomerRemote_this = home.create();

				ejbCustomerBean ejbCustomerRemote_this = new ejbCustomerBean();

				PersonalCustomer Cust = new PersonalCustomer();

				Cust.setName((String)ST_ArrayValue_temp[0][0]);							//客户姓名

				Cust.setSex((String)ST_ArrayValue_temp[0][1]);								//客户性别

				Cust.setAge(new Integer((String)ST_ArrayValue_temp[0][2])); 	//客户年龄

				Cust.setType((String)ST_ArrayValue_temp[0][3]);							//客户类型

				Cust.setTelNo((String)ST_ArrayValue_temp[0][4]);     				//客户联系电话

				Cust.setAddress((String)ST_ArrayValue_temp[0][5]);						//客户联系地址

				Cust.setRemark((String)ST_ArrayValue_temp[0][6]); 						//客户资料备注

				ctCustomer CT_Customer = new ctCustomer();

				CT_Customer = ejbCustomerRemote_this.Add(Cust);

				if	(CT_Customer.i_result !=0 )
					{
						ST_StrErrCode=CT_Customer.ST_ErrorMsg;
						St_RtnResonps+=ST_StrErrCode + "'";
						St_RtnResonps+=">";
				 	}
				else
					{
						if (CT_Customer.i_result==0)
						{
								ST_StrErrCode="0";
								St_RtnResonps+=ST_StrErrCode+"'";
								St_RtnResonps+=">";

								XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符

								String ST_StrTmp=new String("");
								int point=0;

								St_RtnResonps+=ST_StrOutXMLFiledDatas[point++];
								ST_StrTmp="0";
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";

								St_RtnResonps+="/>";

						}
					}

					//ejbCustomerRemote_this.remove();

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
