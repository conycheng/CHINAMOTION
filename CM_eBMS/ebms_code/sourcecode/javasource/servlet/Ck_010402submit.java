/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package servlet.cm.ebms.cmc.ck;


import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
//import cm.ebms.cmc.cmcejb.*;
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

public class Ck_010402submit extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
  private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_ck010402submit_01.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledHeadDatas={ //上传的DTD文档格式
                      "stor_rec_no",             //入库单编号 
                      "stor_rec_time",//入库时间               
                      "stoc_no",                  //订单编号     
                      "stor_id",                  //入库地点      
                      "dhsj",                //到货时间              
                      "supply_id",             //供应商           
                      "stor_rec_mark"         //其它说明                            
											};
	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
											};
	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
											"stor_rec_no",    //入库单编号
											"stor_rec_time",//入库时间
											"stoc_no",//订单编号
											"stor_id",//入库地点
											"dhsj",//到货时间
											"supply_id",//供应商
											"stor_rec_mark",//其它说明
											"model_name",//商品名称
											"dw",//单位
											"jhsl",//计划数量
											"store_in_det_count",//单品数
											"sotre_batch_validdate",//有效期
											"bz",//备注
											"rklx",//入库类型
                     "count"//对应的明细记录的个数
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
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Ck_010402submit"));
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
if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"ck00104")) return;
									ST_StrErrCode="0";


									St_RtnResonps+=ST_StrErrCode+"'> ";

String[][] ST_TmpValues=GetOneElement.getValues("clientheadtrade",Hashtable_Trade);
St_RtnResonps+="<servletheadtrade stor_rec_no='"+ST_TmpValues[0][0]+"' stor_rec_time='"+ST_TmpValues[0][1]+"' stoc_no='"+ST_TmpValues[0][2]+"' stor_id='"+ST_TmpValues[0][3]+"' dhsj='"+ST_TmpValues[0][4]+"' supply_id='"+ST_TmpValues[0][5]+"' stor_rec_mark='"+ST_TmpValues[0][6]+"' />";


ST_TmpValues=GetOneElement.getValues("clienttrade",Hashtable_Trade);
if (ST_TmpValues!=null)
{
    for (i=0;i<ST_TmpValues.length;i++) {
      St_RtnResonps+="<servlettrade model_id='"+ST_TmpValues[i][0]+"' model_name='"+ST_TmpValues[i][1]+"' dw='"+ST_TmpValues[i][2]+"' jhsl='"+ST_TmpValues[i][3]+"' store_in_det_count='"+ST_TmpValues[i][8]+"' sotre_batch_validdate ='"+ST_TmpValues[i][5]+"' bz='"+ST_TmpValues[i][6]+"' rklx='"+ST_TmpValues[i][7]+"'  count='"+ST_TmpValues[i][8]+"'  />";//count='6'  
  }
}

ST_TmpValues=GetOneElement.getValues("clienttradedetail",Hashtable_Trade);
if (ST_TmpValues!=null)
{
  for (i=0;i<ST_TmpValues.length;i++) {
    St_RtnResonps+="<servlettradedetail serial_no='"+ST_TmpValues[i][0]+"'  class_id='"+ST_TmpValues[i][1]+"' quantity='"+ST_TmpValues[i][2]+"'  />";// serial_no='0'
  }
}

//明细传送处理
String[][]  ST_TmpDetailValues=GetOneElement.getValues("clienttradedetail",Hashtable_Trade);
if (ST_TmpDetailValues!=null)
{
    for (i=0;i<ST_TmpDetailValues.length;i++) {
      for (j=0;j<ST_TmpDetailValues[i].length;j++)
      {
    //System.out.println("clienttradedetail["+i+"]["+j+"]"+ST_TmpValues[i][j]);
      }
    }
}

ST_TmpValues=GetOneElement.getValues("clienttrade",Hashtable_Trade);
int i_count=0;
for (i=0;i<ST_TmpValues.length;i++) {
  for (j=0;j<Integer.valueOf(ST_TmpValues[i][8]).intValue();j++)
  {
      ST_TmpDetailValues[i_count++][0]=new String(ST_TmpValues[i][0]);
  }
}

//ST_TmpValues=GetOneElement.getValues("clienttradedetail",Hashtable_Trade);
if (ST_TmpDetailValues!=null)
{
    for (i=0;i<ST_TmpDetailValues.length;i++) {
      for (j=0;j<ST_TmpDetailValues[i].length;j++)
      {
    //System.out.println("clienttradedetail["+i+"]["+j+"]"+ST_TmpDetailValues[i][j]);
      }
    }
}

//明细传送处理


    //System.out.println(St_RtnResonps);
    St_RtnResonps+="</serversystem>";
    //System.out.println("St_RtnResonps  is "+St_RtnResonps);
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
		ST_StrErrCode="后台服务异常出错-4 Ck_010402submit";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		//System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
