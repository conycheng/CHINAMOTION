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

public class Xs_001_0403 extends HttpServlet{

	private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
	private static final String ST_ServerDTD=new String("dtd/out_xs001_0403.dtd");

	private String ST_ServerURL=new String("");
	private String parserClass;

 	private static final String[] ST_StrInXMLFiledDatas={ 	//上传的数据的DTD文档格式
																"query_name",							//查询关键字段
																"query_condi",						//查询逻辑
																"query_value"							//查询关键字段值
																};

 	private static final String[] ST_StrOutXMLFiledDatas_base={		//返回的DTD文档格式
																"accountid",										//交易单编号
          											"accounttime",									//交易时间
          											"accountsite",									//交易地点
          											"accountuser",									//交易人员
          											"accountamount",								//交易金额
																"accountflag",									//交易标志
																"accountmemo"										//交易备注
																};

 	private static final String[] ST_StrOutXMLFiledDatas_payment={	//返回的DTD文档格式
																"MoneyType",											//商品交易付款币种
																"PayType",												//商品交易付款类型
          											"Money"														//商品交易付款金额
          											};

  private static final String[] ST_StrOutXMLFiledDatas={	//返回的DTD文档格式
																"goods_sn",								//商品编号
																"modelcode_desc",					//商品品类描述
          											"com_price",							//商品销售单价
          											"qty",										//商品销售数量
          											"amount",									//商品销售金额
          											"sales_plan"							//商品销售计划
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

  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Xs_001_0403"));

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

				//if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"xs001_04")) return;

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

				IN_Count=new Integer(0);

				Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);

				String[] ST_ResultDatas=new String[ST_StrInXMLFiledDatas.length];

				//Context ctx = getInitialContext();

				//ejbCancelSheetHome home = (ejbCancelSheetHome) ctx.lookup("jndiCancelSheet");

				//ejbCancelSheetRemote ejbCancelSheetRemote_this = home.create();

				String[][] ST_ArrayValue_temp=GetOneElement.getValues("clienttrade",Hashtable_Trade);

				ejbCancelSheetBean ejbCancelSheetRemote_this = new ejbCancelSheetBean();

				ctCondition CT_Condition = new ctCondition();

				CT_Condition.ST_ColumnId = ST_ArrayValue_temp[0][0];

				CT_Condition.ST_ConditionValue =  ST_ArrayValue_temp[0][1];

				CT_Condition.ST_Value= ST_ArrayValue_temp[0][2];

				ctSales CT_Sales = new ctSales();

				CT_Sales.V_Comm.addElement(CT_Condition);

				CT_Sales = ejbCancelSheetRemote_this.qrySalesSheet(CT_Sales);

				System.out.println("-----------1-------------");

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

										String ST_StrTmp_base=new String("");

										St_RtnResonps+="<servlettrade_base ";

										St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
										ST_StrTmp_base=account_temp.getAccountID();
										if (ST_StrTmp_base==null) ST_StrTmp_base="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
										ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp_base + "' ";

										St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
										ST_StrTmp_base=account_temp.getDate();
										if (ST_StrTmp_base==null) ST_StrTmp_base="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
										ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp_base + "' ";

										St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
										ST_StrTmp_base=account_temp.getTransSitID();
										if (ST_StrTmp_base==null) ST_StrTmp_base="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
										ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp_base + "' ";

										St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
										ST_StrTmp_base=account_temp.getEmployeeID();
										if (ST_StrTmp_base==null) ST_StrTmp_base="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
										ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp_base + "' ";

										St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
										Float amount_temp;
										amount_temp=account_temp.getAmount();
										ST_StrTmp_base =(amount_temp!=null)?amount_temp.toString():"";
										if (ST_StrTmp_base==null) ST_StrTmp_base="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
										ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp_base + "' ";

										St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
										Integer flag_temp;
										flag_temp=account_temp.getIsDelete();
										ST_StrTmp_base =(flag_temp!=null)?flag_temp.toString():"";
										if (ST_StrTmp_base==null) ST_StrTmp_base="";
										if (ST_StrTmp_base.trim().equals("0")) ST_StrTmp_base="正常";
										if (ST_StrTmp_base.trim().equals("3")) ST_StrTmp_base="退货";
										if (ST_StrTmp_base.trim().equals("4")) ST_StrTmp_base="换货";
										if (ST_StrTmp_base.trim().equals("5")) ST_StrTmp_base="红单";
										if (ST_StrTmp_base.trim().equals("6")) ST_StrTmp_base="红单交易";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
										ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp_base + "' ";

										St_RtnResonps+=ST_StrOutXMLFiledDatas_base[point++];
										ST_StrTmp_base=account_temp.getRemark();
										if (ST_StrTmp_base==null) ST_StrTmp_base="";
										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_base);
										ST_StrTmp_base=XmlStrRepl_Tmp1.beginReplace();
										St_RtnResonps+="='"+ ST_StrTmp_base + "' ";

										St_RtnResonps+="/>";

										Vector vector_accountdetail = new Vector();
										vector_accountdetail = (Vector)account_temp.getAccountComm();

										Vector V_Payment_detail = new Vector();
										V_Payment_detail = 	(Vector)account_temp.V_Payment;

										if	(vector_accountdetail.size()<=0)
												{
													St_RtnResonps+="<servlettrade goods_sn	='空' modelcode_desc ='空' com_price = '0.00' qty = '0' amount = '0.00' sales_plan = '空' />";
				           			}
										else
												{
												if	(!(V_Payment_detail.size()<=0))
														{
															for	(i=0;i<V_Payment_detail.size();i++)
															{
																int point_temp=0;
                 								Payment payment_temp = new Payment();
                 								payment_temp=(Payment)V_Payment_detail.elementAt(i);
                 								String ST_StrTmp_pay=new String("");

																St_RtnResonps+="<servlettrade_payment ";
																System.out.println("------------------------payment0----------------------");
																St_RtnResonps+=ST_StrOutXMLFiledDatas_payment[point_temp++];
																ST_StrTmp_pay=payment_temp.ST_MoneyType;
																if (ST_StrTmp_pay==null) ST_StrTmp_pay="";
																if (ST_StrTmp_pay.trim().equals("R")) ST_StrTmp_pay="人民币";
																if (ST_StrTmp_pay.trim().equals("H")) ST_StrTmp_pay="港币";
																XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_pay);
																ST_StrTmp_pay=XmlStrRepl_Tmp1.beginReplace();
																St_RtnResonps+="='"+ ST_StrTmp_pay + "' ";

																System.out.println("------------------------payment1----------------------");
																St_RtnResonps+=ST_StrOutXMLFiledDatas_payment[point_temp++];
																ST_StrTmp_pay=payment_temp.ST_PayType;
																if (ST_StrTmp_pay==null) ST_StrTmp_pay="";
																if (ST_StrTmp_pay.trim().equals("C")) ST_StrTmp_pay="现金";
																if (ST_StrTmp_pay.trim().equals("Q")) ST_StrTmp_pay="支票";
																XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_pay);
																ST_StrTmp_pay=XmlStrRepl_Tmp1.beginReplace();
																St_RtnResonps+="='"+ ST_StrTmp_pay + "' ";

																System.out.println("------------------------payment2----------------------");
																St_RtnResonps+=ST_StrOutXMLFiledDatas_payment[point_temp++];
																Float money_temp;
																money_temp =(Float)payment_temp.F_Money;
																ST_StrTmp_pay =(money_temp!=null)?money_temp.toString():"";
																if (ST_StrTmp_pay==null) ST_StrTmp_pay="";
																XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp_pay);
																ST_StrTmp_pay=XmlStrRepl_Tmp1.beginReplace();
																St_RtnResonps+="='"+ ST_StrTmp_pay + "' ";

																St_RtnResonps+="/>";

                  						}
                  					}
                  					else
                  					{
															St_RtnResonps+="<servlettrade_payment MoneyType	='人民币 ' PayType ='现金 ' Money = '0.00' />";
				           					}

														System.out.println("----------2---------------");

														for	(i=0;i<vector_accountdetail.size();i++)
														{
															int point_temp=0;

															AccountComm accountcomm_temp = new AccountComm();
															accountcomm_temp=(AccountComm)vector_accountdetail.elementAt(i);

															String ST_StrTmp=new String("");

															St_RtnResonps+="<servlettrade ";
															System.out.println("------------------------00----------------------");
															St_RtnResonps+=ST_StrOutXMLFiledDatas[point_temp++];
															ST_StrTmp=accountcomm_temp.ST_OutCode;
															if (ST_StrTmp==null) ST_StrTmp="";
															XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
															ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
															St_RtnResonps+="='"+ ST_StrTmp + "' ";
															System.out.println("------------------------01----------------------");
															St_RtnResonps+=ST_StrOutXMLFiledDatas[point_temp++];
															ST_StrTmp=accountcomm_temp.ST_ModelName;
															if (ST_StrTmp==null) ST_StrTmp="";
															XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
															ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
															St_RtnResonps+="='"+ ST_StrTmp + "' ";
															System.out.println("------------------------02----------------------");
															St_RtnResonps+=ST_StrOutXMLFiledDatas[point_temp++];
															Float price_temp_1;
															price_temp_1=new Float(accountcomm_temp.f_Price);
															ST_StrTmp =(price_temp_1!=null)?price_temp_1.toString():"";
															if (ST_StrTmp==null) ST_StrTmp="";
															XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
															ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
															St_RtnResonps+="='"+ ST_StrTmp + "' ";
															System.out.println("------------------------03----------------------");
															St_RtnResonps+=ST_StrOutXMLFiledDatas[point_temp++];
															Integer qty_temp_1;
															qty_temp_1=new Integer(accountcomm_temp.i_Count);
															ST_StrTmp =(qty_temp_1!=null)?qty_temp_1.toString():"";
															if (ST_StrTmp==null) ST_StrTmp="";
															XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
															ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
															St_RtnResonps+="='"+ ST_StrTmp + "' ";
															System.out.println("------------------------04----------------------");
															St_RtnResonps+=ST_StrOutXMLFiledDatas[point_temp++];
															Float amount_temp_1;
															amount_temp_1=new Float(accountcomm_temp.f_Amount);
															ST_StrTmp =(amount_temp_1!=null)?amount_temp_1.toString():"";
															if (ST_StrTmp==null) ST_StrTmp="";
															XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
															ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
															St_RtnResonps+="='"+ ST_StrTmp + "' ";
															System.out.println("------------------------05----------------------");
															St_RtnResonps+=ST_StrOutXMLFiledDatas[point_temp++];
															ST_StrTmp=accountcomm_temp.ST_PlanID;
															if (ST_StrTmp==null) ST_StrTmp="";
															XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
															ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
															St_RtnResonps+="='"+ ST_StrTmp + "' ";
															System.out.println("------------------------06----------------------");
															St_RtnResonps+="/>";
														}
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