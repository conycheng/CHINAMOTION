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
import cm.ebms.cmc.cmcbusobj.customer.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.customer.personal.*;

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

public class Xs_004_01012 extends HttpServlet{

	private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
	private static final String ST_ServerDTD=new String("dtd/out_xs004_01012.dtd");

	private String ST_ServerURL=new String("");
	private String parserClass;

 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
					"goods_model_code",
					"goods_set_price",
					"goods_high_price",
					"goods_low_price",
					"goods_set_site"
					};

 	String[] ST_StrOutXMLFiledDatas={ //下传的数据的DTD文档格式
					"result"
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

  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Xs_004_01012"));

	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";

	try{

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


	String[][] ST_values= GetOneElement.getValues("clienttrade",Hashtable_Trade);

	//Context ctx = getInitialContext();

	//ejbQueryPriceHome home = (ejbQueryPriceHome) ctx.lookup("jndiQueryPrice");

	//ejbQueryPriceRemote ejbQueryPriceRemote_this = home.create();

	ejbQueryPriceBean ejbQueryPriceRemote_this = new ejbQueryPriceBean();

	ctQueryPrice CT_QueryPrice = new ctQueryPrice();

	QueryPrice QueryPrice_temp = new QueryPrice();

	for (i=0;i<ST_values.length;i++)
	{
		QueryPrice_temp.setModelCode(ST_values[i][0]);
		QueryPrice_temp.setActualPrice( new Float (ST_values[i][1]));
		QueryPrice_temp.setMaxPrice( new Float (ST_values[i][2]));
		QueryPrice_temp.setMinPrice( new Float (ST_values[i][3]));
		QueryPrice_temp.setAddress(ST_values[i][4]);
		CT_QueryPrice.V_QueryPrice.addElement(QueryPrice_temp);
	}

	CT_QueryPrice = ejbQueryPriceRemote_this.Add(CT_QueryPrice);

	System.out.println(CT_QueryPrice.i_result);

	if	(CT_QueryPrice.i_result !=0 )
	{
		ST_StrErrCode=CT_QueryPrice.ST_ErrorMsg;
		St_RtnResonps+=ST_StrErrCode + "'";
		St_RtnResonps+=">";
		System.out.println(CT_QueryPrice.ST_ErrorMsg);
	}
	else
	{
		if (CT_QueryPrice.i_result==0)
		{
			ST_StrErrCode="0";
 			St_RtnResonps+=ST_StrErrCode+"'> ";

			String ST_StrTmp=new String("");
			XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符

			St_RtnResonps+="<servlettrade ";

			int point=0;
			//结果放到XML中返回
			St_RtnResonps+=ST_StrOutXMLFiledDatas[point++];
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
		ST_StrErrCode="-4";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
	}
	}
}