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

public class Xs_001_0502 extends HttpServlet{

	private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
	private static final String ST_ServerDTD=new String("dtd/out_xs001_0502.dtd");

	private String ST_ServerURL=new String("");
	private String parserClass;

 	private static final String[] ST_StrInXMLFiledDatas={ 	//上传的数据的DTD文档格式
																"query_name",							//查询关键字段
																"query_condi",						//查询逻辑
																"query_value"							//查询关键字段值
																};

 	private static final String[] ST_OutXMLFiledDatas_1={		//返回的DTD文档格式
																"exchid",									//交易单编号
          											"exchtime",								//交易时间
          											"exchport",								//交易地点
          											"exchuser",								//交易员
          											"exchamount",							//交易金额
          											"if_undelete"							//交易状态位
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

	public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
	this.ST_ServerURL = new HttpUtils().getRequestURL(req).toString();

	String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");

  XmlHandler XmlHandler_Handle = new XmlHandler();

  Integer IN_Count=new Integer(0);
 	int i=0,j;

  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Xs_001_0502"));

	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";

	try
				{
			 		System.out.println("-------------21111111111111111111111111111----------------------------");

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

				if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"xs001_05")) return;

				System.out.println("-------------31111111111111111111111111111----------------------------");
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
				//CACheck CACheck_CA=new CACheck(Vector_Value2);

			//IN_Count=new Integer(0);

			//Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);

			//String[] ST_ResultDatas=new String[ST_StrInXMLFiledDatas.length];

				//	for (i=0;i<ST_StrInXMLFiledDatas.length;i++)
					//{
						//for (j=0;j<Vector_Value1.size();j++)
						//{
							//XmlDtdAttObj XmlDtdAttObj_Value1 = (XmlDtdAttObj)Vector_Value1.elementAt(j);
							//if (ST_StrInXMLFiledDatas[i].equals(XmlDtdAttObj_Value1.getDtdAttName()))
							//{
							//	ST_ResultDatas[i]=XmlDtdAttObj_Value1.getDtdAttValue();//找到匹配数据存储到ST_ResultDatas
							//	break;
							//}
						//}
				//}
System.out.println("-------------4111111111111111111111111111----------------------------");

				//Context ctx = getInitialContext();

				//ejbCancelSheetHome home = (ejbCancelSheetHome) ctx.lookup("jndiCancelSheet");

				//ejbCancelSheetRemote ejbCancelSheetRemote_this = home.create();

				String[][] ST_ArrayValue_temp=GetOneElement.getValues("clienttrade",Hashtable_Trade);

				ejbCancelSheetBean ejbCancelSheetRemote_this = new ejbCancelSheetBean();

				ctCondition CT_Condition = new ctCondition();

				CT_Condition.ST_ColumnId = ST_ArrayValue_temp[0][0];

				CT_Condition.ST_ConditionValue =  ST_ArrayValue_temp[0][1];

				CT_Condition.ST_Value= ST_ArrayValue_temp[0][2];

				System.out.println("-------------1111111111111111111111111111----------------------------");

				ctSales CT_Sales = new ctSales();

				CT_Sales.V_Comm.addElement(CT_Condition);

				CT_Sales = ejbCancelSheetRemote_this.qrySalesSheet(CT_Sales);

				if	(CT_Sales.i_result !=0 )
							{
								ST_StrErrCode=CT_Sales.ST_ErrorMsg;
								St_RtnResonps+=ST_StrErrCode + "'";
								St_RtnResonps+=">";
							}
							else
							{
								if (CT_Sales.i_result == 0 )
								{
									ST_StrErrCode="0";
						 		  St_RtnResonps+=ST_StrErrCode+"'";
									St_RtnResonps+=">";
									XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符

									for (i=0;i<CT_Sales.V_AccountPlan.size();i++)
									{

									Account account_temp = new Account();

									int point=0;

									account_temp=(Account)CT_Sales.V_AccountPlan.elementAt(i);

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
									Integer flag_temp;
									flag_temp=account_temp.getIsDelete();
									ST_StrTmp =(flag_temp!=null)?flag_temp.toString():"";
									if (ST_StrTmp==null) ST_StrTmp="";
									if (ST_StrTmp.trim().equals("0")) ST_StrTmp="正常";
									if (ST_StrTmp.trim().equals("3")) ST_StrTmp="退货";
									if (ST_StrTmp.trim().equals("4")) ST_StrTmp="换货";
									if (ST_StrTmp.trim().equals("5")) ST_StrTmp="红单";
									if (ST_StrTmp.trim().equals("6")) ST_StrTmp="红单交易";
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
											ST_StrTmp_2=XmlStrRepl_Tmp1.beginReplace();
											St_RtnResonps+="='"+ ST_StrTmp_2 + "' ";

											St_RtnResonps+=ST_OutXMLFiledDatas_2[point_temp++];
											Integer qty_temp_2;
											qty_temp_2=new Integer(accountcomm_temp.i_Count);
											ST_StrTmp_2 =(qty_temp_2!=null)?qty_temp_2.toString():"";
											if (ST_StrTmp_2==null) ST_StrTmp_2="";
											XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_2);
											ST_StrTmp_2=XmlStrRepl_Tmp1.beginReplace();
											St_RtnResonps+="='"+ ST_StrTmp_2 + "' ";

											St_RtnResonps+=ST_OutXMLFiledDatas_2[point_temp++];
											Float amount_temp_2;
											amount_temp_2=new Float(accountcomm_temp.f_Amount);
											ST_StrTmp_2 =(amount_temp_2!=null)?amount_temp_2.toString():"";
											if (ST_StrTmp_2==null) ST_StrTmp_2="";
											XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_2);
											ST_StrTmp_2=XmlStrRepl_Tmp1.beginReplace();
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