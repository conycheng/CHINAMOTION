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
import cm.ebms.cmc.cmcbusobj.customer.*;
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

public class Xs_002_080102 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_xs002_080102.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

 	String[] ST_StrInXMLFiledDatas={ 				//上传的数据的DTD文档格式
											"bar_code"					//备机商品编号
										 	};

 	String[] ST_StrOutXMLFiledDatas={ 			//返回的数据的DTD文档格式
											"goods_id",					//商品编号
											"goods_site",				//商品库存点
											"goods_model_desc", //商品规格型号
											"goods_status",	    //商品状态
											"goods_if_bak",			//商品是否备机
											"goods_desc",       //商品说明
											"goods_memo"	   		//商品备注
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
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Xs_002_080102"));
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

	String[][] ST_ArrayValue_temp=GetOneElement.getValues("clienttrade",Hashtable_Trade);

	//Context ctx = getInitialContext();

	//ejbBackupHome home = (ejbBackupHome) ctx.lookup("jndiBackup");

	//ejbBackupRemote ejbBackupRemote_this = home.create();

	ejbBackupBean ejbBackupRemote_this = new ejbBackupBean();

	ctBackup CT_Backup = new ctBackup();

	Backup Backup_temp = new Backup();

	CommOne	CommOne_temp = new CommOne();

	String temp_bar_code = new String(ST_ArrayValue_temp[0][0]);//商品编号(商品外码)

	CT_Backup.V_Backup.addElement(temp_bar_code);

	CT_Backup = ejbBackupRemote_this.qtyGoodsItem(CT_Backup);

	if	(CT_Backup.i_result !=0 )
	{
		ST_StrErrCode=CT_Backup.ST_ErrorMsg;
		St_RtnResonps+=ST_StrErrCode + "'";
		St_RtnResonps+=">";
	}
	else
	{
		if (CT_Backup.i_result==0)
		{
			int point=0;

			CommOne_temp = (CommOne)CT_Backup.V_Backup.elementAt(0);

			String ST_StrTmp=new String("");

			if (CT_Backup.V_Backup.size()<=0)
			{
				ST_StrErrCode="系统查询结果为空!";
 				St_RtnResonps+=ST_StrErrCode+"'> ";
				St_RtnResonps+="<servlettrade/>";
			}
			else
			{

			ST_StrErrCode="0";
 			St_RtnResonps+=ST_StrErrCode+"'";
			St_RtnResonps+="> ";
			XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符

			St_RtnResonps+="<servlettrade ";
			St_RtnResonps+=ST_StrOutXMLFiledDatas[point++];
			ST_StrTmp=CommOne_temp.getBarCode();
			if (ST_StrTmp==null) ST_StrTmp="";
			XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
			ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
			St_RtnResonps+="='"+ ST_StrTmp + "' ";

			St_RtnResonps+=ST_StrOutXMLFiledDatas[point++];
			ST_StrTmp=CommOne_temp.getTransSite();
			if (ST_StrTmp==null) ST_StrTmp="";
			XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
			ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
			St_RtnResonps+="='"+ ST_StrTmp + "' ";

			St_RtnResonps+=ST_StrOutXMLFiledDatas[point++];
			ST_StrTmp=CommOne_temp.getModelName();
			if (ST_StrTmp==null) ST_StrTmp="";
			XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
			ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
			St_RtnResonps+="='"+ ST_StrTmp + "' ";

			St_RtnResonps+=ST_StrOutXMLFiledDatas[point++];
			ST_StrTmp=CommOne_temp.getStatue().toString();
			if (ST_StrTmp==null) ST_StrTmp="";
			XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
			ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
			St_RtnResonps+="='"+ ST_StrTmp + "' ";

			St_RtnResonps+=ST_StrOutXMLFiledDatas[point++];
			Integer i_temp_backup;
			i_temp_backup=CommOne_temp.getBackup();
			ST_StrTmp =(i_temp_backup!=null)?i_temp_backup.toString():"";
			if (ST_StrTmp==null) ST_StrTmp="";
			XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
			ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
			St_RtnResonps+="='"+ ST_StrTmp + "' ";

			St_RtnResonps+=ST_StrOutXMLFiledDatas[point++];
			ST_StrTmp=CommOne_temp.getDesc();
			if (ST_StrTmp==null) ST_StrTmp="";
			XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
			ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
			St_RtnResonps+="='"+ ST_StrTmp + "' ";

			St_RtnResonps+=ST_StrOutXMLFiledDatas[point++];
			ST_StrTmp=CommOne_temp.getDesc();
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
		System.out.println(St_RtnResonps);
		responseWriter.println(St_RtnResonps);
		}
	catch (Exception e) {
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