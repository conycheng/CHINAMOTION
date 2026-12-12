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

public class Xs_001_0306 extends HttpServlet{

private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
private static final String ST_DTDErrorNoName="errorno";
private static final String ST_DTDServerSystemName="system_id";
private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
private static final String ST_ServerDTD=new String("dtd/out_xs001_0306.dtd");
private String ST_ServerURL=new String("");
private String parserClass;

private static final String[] ST_InXMLFiledDatas_Sys={ //上传的DTD文档格式1
											"user_name",
											"password",
											"system_id",
											"dianmian_id"
											};

private static final String[] ST_InXMLFiledDatas_infos={							//商品销售基本系统资料
											"goods_employeeid",															//商品销售营业员编号(营业员CM号码)
											"goods_custid"
											};

private static final String[] ST_InXMLFiledDatas_goods={
											"goods_id",
											"goods_qty",
											"goods_sales_price",														//商品的销售单价
                      "goods_sales_plan",	        										//商品的销售计划
											"goods_sales_amount"														//商品的销售金额
											};

private static final String[] ST_InXMLFiledDatas_payment={
											"MoneyType",
											"PayType",
                      "Money"
                      };

private static final	String[] ST_OutXMLFiledDatas={									//返回的DTD文档格式
											"goods_sales_result"														//商品的销售结果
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
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Xs_001_0306"));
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
		String ST_check_flag = new String("true");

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

			ctSales CT_Sales = new ctSales();

			//系统参数
			String[][] ST_ArrayValue_infos=GetOneElement.getValues("clientinfos",Hashtable_Trade);

			CT_Sales.ST_EmpId = ST_ArrayValue_infos[0][0];

			CT_Sales.ST_StoreId = ST_ResultDatas[3];

			CT_Sales.ST_CustId = ST_ArrayValue_infos[0][1];

			//商品基本信息
			GoodsInfo Goodsinfo_temp;

			String[][] ST_ArrayValue_goods=GetOneElement.getValues("clienttrade",Hashtable_Trade);

			for (i=0;i<ST_ArrayValue_goods.length;i++)
			{
				Goodsinfo_temp = new GoodsInfo();

				Goodsinfo_temp.ST_BarCode =ST_ArrayValue_goods[i][0];

				Goodsinfo_temp.I_Qty = ( new Integer (ST_ArrayValue_goods[i][1]));

				Goodsinfo_temp.F_ActualPrice =	(new Float (ST_ArrayValue_goods[i][2]));

				Goodsinfo_temp.ST_SalePlan = 	ST_ArrayValue_goods[i][3];

				Goodsinfo_temp.F_TotalPrice = (new Float (ST_ArrayValue_goods[i][4]));

				Goodsinfo_temp.ST_CustId = ST_ArrayValue_infos[0][1];

				CT_Sales.V_Comm.addElement(Goodsinfo_temp);

			}

			//客户交易付款信息
			String[][] ST_ArrayValue_payment=GetOneElement.getValues("clientpayment",Hashtable_Trade);

			for (i=0;i<ST_ArrayValue_payment.length;i++)

			{
				if ( !(ST_ArrayValue_payment[i][2]).equals("0.00") )
				{
					Payment Payment_temp	= new Payment();

					Payment_temp.ST_MoneyType	=	ST_ArrayValue_payment[i][0];

					Payment_temp.ST_PayType		=	ST_ArrayValue_payment[i][1];

					Payment_temp.F_Money			= (new Float (ST_ArrayValue_payment[i][2]));

					CT_Sales.V_Payment.addElement(Payment_temp);
				}
			}

			//Context ctx = getInitialContext();

			//ejbSalesHome home = (ejbSalesHome) ctx.lookup("jndiSales");

			//ejbSalesRemote ejbSalesRemote_this = home.create();

			ejbSalesBean ejbSalesRemote_this = new ejbSalesBean();

			CT_Sales = ejbSalesRemote_this.SubmitPayment(CT_Sales);

			if	(CT_Sales.i_result !=0 )
			{
				ST_StrErrCode=CT_Sales.ST_ErrorMsg;
				St_RtnResonps+=ST_StrErrCode + "'";
				St_RtnResonps+=">";
				System.out.println(CT_Sales.ST_ErrorMsg);
			}
			else
			{
				if	(CT_Sales.i_result==0)
						{
							ST_StrErrCode="0";
 							St_RtnResonps+=ST_StrErrCode+"'> ";
 							System.out.println(" EJB 调用成功!!!");

							String ST_StrTmp=new String("");
							XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符
							St_RtnResonps+="<servlettrade ";

							int point=0;

							//结果放到XML中返回
							St_RtnResonps+=ST_OutXMLFiledDatas[point++];

							ST_StrTmp=(String)ST_StrErrCode;

							if (ST_StrTmp==null) ST_StrTmp="";
							XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
							ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
							St_RtnResonps+="='"+ ST_StrTmp + "' ";

							St_RtnResonps+="/>";
						}
				}

				PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
				St_RtnResonps+="</serversystem>";
				System.out.println(St_RtnResonps);
				responseWriter.println(St_RtnResonps);

			}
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