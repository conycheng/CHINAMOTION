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

public class Xs_001_0901 extends HttpServlet{

	private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
	private static final String ST_ServerDTD=new String("dtd/out_xs001_0901.dtd");

	private String ST_ServerURL=new String("");
	private String parserClass;

 	private static final String[] ST_StrInXMLFiledDatas={ 					//上传的数据的DTD文档格式
																"query_name",											//查询关键字段
																"query_condi",										//查询逻辑
																"query_value"											//查询关键字段值
																};

 	private static final String[] ST_StrOutXMLFiledDatas_base={			//返回的DTD文档格式
																"accountid",											//交易单编号
          											"accounttime",										//交易时间
          											"accountsite",										//交易地点
          											"accountuser",										//交易人员
          											"accountamount",									//交易金额
																"accountflag",										//交易标志
																"accountmemo",										//交易备注
																"goods_sn",												//商品编号
																"modelcode_desc",									//商品品类描述
          											"com_price",											//商品销售单价
          											"qty",														//商品销售数量
          											"sales_plan"											//商品销售计划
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

  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Xs_001_0901"));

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
			//if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"xs001_09")) return;

			//Context ctx = getInitialContext();

			String[][] ST_ArrayValue_temp=GetOneElement.getValues("clienttrade",Hashtable_Trade);

			ejbSalesReportDetail1 ejbSalesReportDetailRemote_this = new ejbSalesReportDetail1();

			ctSales CT_Sales = new ctSales();
			

			for (i=0;i<ST_ArrayValue_temp.length;i++)

			{
				ctCondition CT_Condition = new ctCondition();

				CT_Condition.ST_ColumnId = ST_ArrayValue_temp[i][0];

				CT_Condition.ST_ConditionValue =  ST_ArrayValue_temp[i][1];

				CT_Condition.ST_Value= ST_ArrayValue_temp[i][2];

				CT_Sales.V_Comm.addElement(CT_Condition);

			}

			System.out.println("-----------ejb begin-------------");
			CT_Sales = ejbSalesReportDetailRemote_this.qrySalesSheet(CT_Sales);
			System.out.println("-----------ejb end---------------");

			if	(CT_Sales.i_result !=0 )
						{
							ST_StrErrCode=CT_Sales.ST_ErrorMsg;
							St_RtnResonps+=ST_StrErrCode + "'";
							St_RtnResonps+=">";
						}
						else
						{
								if	(CT_Sales.V_Comm.size() <= 0 )
										{
											ST_StrErrCode="查找相应记录为空！请重新输入查询条件！";
											St_RtnResonps+=ST_StrErrCode + "'";
											St_RtnResonps+=">";
										}
										else
										{	
											ST_StrErrCode="0";
					 		  			St_RtnResonps+=ST_StrErrCode+"'";
											St_RtnResonps+=">";

									XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符

									for (i=0;i<CT_Sales.V_Comm.size();i++)
									{

									GoodsDetail GoodsDetail_temp  = new GoodsDetail();
									
									int point=0;

									GoodsDetail_temp=(GoodsDetail)CT_Sales.V_Comm.elementAt(i);

									String ST_StrTmp_base=new String("");

									St_RtnResonps+="<servlettrade ";

									St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
									ST_StrTmp_base=GoodsDetail_temp.ST_RETAIL_TRAN_SN;
									if (ST_StrTmp_base==null) ST_StrTmp_base="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
									ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp_base + "' ";

									St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
									ST_StrTmp_base=GoodsDetail_temp.ST_RETAIL_TRAN_TIME;
									if (ST_StrTmp_base==null) ST_StrTmp_base="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
									ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp_base + "' ";

									St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
									ST_StrTmp_base=GoodsDetail_temp.ST_StorName;
									if (ST_StrTmp_base==null) ST_StrTmp_base="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
									ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp_base + "' ";

									St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
									ST_StrTmp_base=GoodsDetail_temp.ST_PersName;
									if (ST_StrTmp_base==null) ST_StrTmp_base="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
									ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp_base + "' ";
									
									St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
									ST_StrTmp_base=GoodsDetail_temp.ST_RETAIL_TRAN_AMOUNT;
									if (ST_StrTmp_base==null) ST_StrTmp_base="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
									ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp_base + "' ";
									
									St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
									ST_StrTmp_base =GoodsDetail_temp.ST_IF_DELETE;
									if (ST_StrTmp_base==null) ST_StrTmp_base="非正常交易";
									if (ST_StrTmp_base.trim().equals("0")) ST_StrTmp_base="正常";
									if (ST_StrTmp_base.trim().equals("3")) ST_StrTmp_base="退货";
									if (ST_StrTmp_base.trim().equals("4")) ST_StrTmp_base="换货";
									if (ST_StrTmp_base.trim().equals("5")) ST_StrTmp_base="红单";
									if (ST_StrTmp_base.trim().equals("6")) ST_StrTmp_base="红单交易";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
									ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp_base + "' ";
									
									St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
									ST_StrTmp_base=GoodsDetail_temp.ST_RETAIL_TRAN_MARK;
									if (ST_StrTmp_base==null) ST_StrTmp_base="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
									ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp_base + "' ";
									
									St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
									ST_StrTmp_base=GoodsDetail_temp.ST_GoodsSn;
									if (ST_StrTmp_base==null) ST_StrTmp_base="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
									ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp_base + "' ";
									
									St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
									ST_StrTmp_base=GoodsDetail_temp.ST_ModelName;
									if (ST_StrTmp_base==null) ST_StrTmp_base="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
									ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp_base + "' ";
									
									St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
									ST_StrTmp_base=GoodsDetail_temp.ST_DetMoney;
									if (ST_StrTmp_base==null) ST_StrTmp_base="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
									ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp_base + "' ";
									
									St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
									ST_StrTmp_base=GoodsDetail_temp.ST_DetSum;
									if (ST_StrTmp_base==null) ST_StrTmp_base="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
									ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp_base + "' ";
									
									St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
									ST_StrTmp_base=GoodsDetail_temp.ST_SalePlan;
									if (ST_StrTmp_base==null) ST_StrTmp_base="";
									XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
									ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
									St_RtnResonps+="='"+ ST_StrTmp_base + "' ";
									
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