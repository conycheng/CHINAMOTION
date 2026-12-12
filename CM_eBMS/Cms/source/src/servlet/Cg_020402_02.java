/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package servlet.cm.ebms.cmc.cg;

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

public class Cg_020402_02 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_cg020402_02.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
											};
	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
											"sale_plan_sn",    	         	//计划编号
											"sale_plan_name",           	//计划名称
											"all_dian_mian",					//所有店面
											"choosedm",						//店面选择
											"all_pin_lei",							//所有品类
											"choosepl",							//品类选择
											"all_role",								//所有角色
											"choosejs",							//角色选择
											"sale_plan_unitprice", 			//售价
											"sale_plan_start_date",		//开始时间
											"sale_plan_low_price",			//最低下限
											"sale_plan_end_date",			//结束时间
											"sale_plan_high_price",		//最高上限
											"sale_plan_desc",					//备注
											"jie_suan_jia",						//结算价
											"sale_plan_discount_money",	//折扣
											"sale_plan_discount_rate",		//折扣率
											"zui_di_zhe_kou",						//最低折扣
											"plprice"							//品类价格选择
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
	Float F_Tmp1=new Float(1.0);
	Integer I_Tmp1=new Integer(0);
	this.ST_ServerURL = new HttpUtils().getRequestURL(req).toString();
	resp.setContentType("text/xml;charset=gb2312");
  String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");
  XmlHandler XmlHandler_Handle = new XmlHandler();
  Integer IN_Count=new Integer(0);
 	int i=0,j;
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Cg_020402_02"));
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";
	try{
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
		if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
			//ST_StrErrCode="-3";
			ST_StrErrCode="上传结果为空值,不存在,返回-3";
			St_RtnResonps+=ST_StrErrCode+"'>";
			}
		else{
			IN_Count=new Integer(0);
//...........................................................................
//...........................................................................
			//以下是CACheck的公用模块,2001-5-20 "f02"表示你的功能操作代码,如功能"采购查询"的代码是f02
			//if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"f02")) return;
			if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"cg00203")) return;
			//以上是CACheck的公用模块,2001-5-20
//...........................................................................
//...........................................................................			
			Vector Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);
			Vector Vector_Value2 = new Vector();
			for (i=0;i<Vector_Value1.size()-1;i++){
				XmlDtdAttObj XmlDtdAttObj_Value = (XmlDtdAttObj)Vector_Value1.elementAt(i);
				Vector_Value2.add((Object)XmlDtdAttObj_Value);
				}
			CACheck CACheck_CA=new CACheck(Vector_Value2);
			String[][] St_ArrayValue1=GetOneElement.getValues("clienttrade",Hashtable_Trade);
			
			//开始调用EJB
			//Context ctx = getInitialContext();
//		ejbSalesPlanHome home = (ejbSalesPlanHome) ctx.lookup("ejbSalesPlans");
//		ejbSalesPlanRemote ejbEmployee_This = home.create();//CACheck_CA
//		ctQryEmployee ctQryEmployee_Rst=ejbEmployee_This.qryEmployee(ST_ResultDatas[0],ST_ResultDatas[1],ST_ResultDatas[2]);
		
		ejbSalesPlanBean ejbSalesPlanBean_Tmp1=new ejbSalesPlanBean();
		//ctQrySalesPlan ctQrySalesPlan_Rst=ejbSalesPlanBean_Tmp1.querySalesPlan(St_ArrayValue1[0][0],St_ArrayValue1[0][1],St_ArrayValue1[0][2]);
		ctQrySalesPlan ctQrySalesPlan_Rst=ejbSalesPlanBean_Tmp1.querySalesPlanOne(St_ArrayValue1[0][0],St_ArrayValue1[0][1],St_ArrayValue1[0][2]);
		if (ctQrySalesPlan_Rst==null){
			ST_StrErrCode="返回值为空！";
			St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
			}
		else {
			if (ctQrySalesPlan_Rst.i_result !=0 ){
		 		System.out.println(" the error is "+ctQrySalesPlan_Rst.ST_ErrorMsg);
				St_RtnResonps+=ctQrySalesPlan_Rst.ST_ErrorMsg+"'>";//查询结果的雇员值为空,不存在,返回-1
				}
			else{
			 		if (ctQrySalesPlan_Rst.V_SalesPlan==null){
			 			System.out.println(" the error is "+ctQrySalesPlan_Rst.ST_ErrorMsg);
						St_RtnResonps+=ctQrySalesPlan_Rst.ST_ErrorMsg+"'>";//查询结果的雇员值为空,不存在,返回-1
						}
					else{
						Vector V_SalesPlan=ctQrySalesPlan_Rst.V_SalesPlan;
						if (V_SalesPlan.size()<=0){
						ST_StrErrCode="没有查到相关值";
						St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的雇员值长度为0,结果正确,仅仅没有查到相关值,返回0
						System.out.println("St_RtnResonps is "+St_RtnResonps);
						}
				 		else{
							ST_StrErrCode="0";
							St_RtnResonps+=ST_StrErrCode+"'> ";
							XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符
							String ST_StrTmp=new String("");
							for (i=0;i<V_SalesPlan.size();i++){
								St_RtnResonps+="<servlettrade ";
								SalesPlan SalesPlan_Tmp=(SalesPlan)V_SalesPlan.elementAt(i);
								int point=0;
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=SalesPlan_Tmp.getPlanID();                 //销售计划编号
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=SalesPlan_Tmp.getPlanName();               //销售计划名称
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
					
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								I_Tmp1=SalesPlan_Tmp.getAllPosition();               //所有店面    
								if (I_Tmp1==null) ST_StrTmp="";
								else ST_StrTmp=I_Tmp1.toString();
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
					
								String ST_VSalePlanStoreDetail="";
								Vector VSalePlanStoreDetail=SalesPlan_Tmp.getVSalePlanStoreDetail();//明细
								if (VSalePlanStoreDetail!=null){
									for (j=0;j<VSalePlanStoreDetail.size();j++){
										SalePlan_Store SalePlan_Store_Tmp1=(SalePlan_Store)VSalePlanStoreDetail.elementAt(j);
										ST_VSalePlanStoreDetail+=SalePlan_Store_Tmp1.getStore_ID()+"||";
										}
									//if (ST_VSalePlanStoreDetail.length()>2) ST_VSalePlanStoreDetail=ST_VSalePlanStoreDetail.substring(0,ST_VSalePlanStoreDetail.length()-2);
									}
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=ST_VSalePlanStoreDetail;
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
					
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								I_Tmp1=SalesPlan_Tmp.getAllModel();               //所有品类    
								if (I_Tmp1==null) ST_StrTmp="";
								else ST_StrTmp=I_Tmp1.toString();
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
								
								String ST_VSalePlanGoodsDetail="";
								String ST_VSalePlanPriceDetail="";
								Vector VSalePlanGoodsDetail=SalesPlan_Tmp.getVmolModels();
								if (VSalePlanGoodsDetail!=null){
									for (j=0;j<VSalePlanGoodsDetail.size();j++){
										Sale_Plan_Goods Sale_Plan_Goods_Temp=(Sale_Plan_Goods)VSalePlanGoodsDetail.elementAt(j);
									  ST_VSalePlanGoodsDetail+=Sale_Plan_Goods_Temp.getModelCode()+"||"; //品类号
									  ST_VSalePlanPriceDetail+=Sale_Plan_Goods_Temp.getCode_Unit_Price()+"||"; //价格
										}
									//if (ST_VSalePlanGoodsDetail.length()>2) ST_VSalePlanGoodsDetail=ST_VSalePlanGoodsDetail.substring(0,ST_VSalePlanGoodsDetail.length()-2);
									//if (ST_VSalePlanPriceDetail.length()>2) ST_VSalePlanPriceDetail=ST_VSalePlanPriceDetail.substring(0,ST_VSalePlanPriceDetail.length()-2);
									}
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=ST_VSalePlanGoodsDetail;
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			

					
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								I_Tmp1=SalesPlan_Tmp.getAllActor();               //所有角色    
								if (I_Tmp1==null) ST_StrTmp="";
								else ST_StrTmp=I_Tmp1.toString();
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
					
								String ST_VRoleRightsDetail="";
								Vector VRoleRightsDetail=SalesPlan_Tmp.getVacVector();
								if (VRoleRightsDetail!=null){
									for (j=0;j<VRoleRightsDetail.size();j++){
										Role_Rights Role_Rights_Tmp1=(Role_Rights)VRoleRightsDetail.elementAt(j);
										ST_VRoleRightsDetail+=Role_Rights_Tmp1.getRole_ID()+"||";
										}
									//if (ST_VRoleRightsDetail.length()>2) ST_VRoleRightsDetail=ST_VRoleRightsDetail.substring(0,ST_VRoleRightsDetail.length()-2);
									}
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=ST_VRoleRightsDetail;
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
					
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								F_Tmp1=SalesPlan_Tmp.getPlanPrice();               //计划单价    
								if (F_Tmp1==null) ST_StrTmp="";
								else ST_StrTmp=F_Tmp1.toString();
								System.out.println("计划单价 is  "+ST_StrTmp);
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
					
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=SalesPlan_Tmp.getBeginTime();                 //开始日期        
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
					
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								F_Tmp1=SalesPlan_Tmp.getLowPrice();               //最低限价    
								if (F_Tmp1==null) ST_StrTmp="";
								else ST_StrTmp=F_Tmp1.toString();
								System.out.println("最低限价 is  "+ST_StrTmp);
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
					
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=SalesPlan_Tmp.getEndTime();                   //结束日期    
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
					
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								F_Tmp1=SalesPlan_Tmp.getHighPrice();               //最高限价    
								if (F_Tmp1==null) ST_StrTmp="";
								else ST_StrTmp=F_Tmp1.toString();
								System.out.println("最高限价 is  "+ST_StrTmp);
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
					
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=SalesPlan_Tmp.getRemark();                 //属性        
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
					
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								Float  F_Account1=SalesPlan_Tmp.getAccount_Price();//结算价 
								if (F_Account1==null) ST_StrTmp="";
								else	ST_StrTmp=F_Account1.toString();
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
					
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								F_Account1=SalesPlan_Tmp.getDiscount_Money();//折扣金额    
								if (F_Account1==null) ST_StrTmp="";
								else	ST_StrTmp=F_Account1.toString();
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
					
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								F_Account1=SalesPlan_Tmp.getDiscount_Rate();//折扣率    
								if (F_Account1==null) ST_StrTmp="";
								else	ST_StrTmp=F_Account1.toString();
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			

								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								F_Account1=SalesPlan_Tmp.getHigh_Discount();//最高折扣率    
								if (F_Account1==null) ST_StrTmp="";
								else	ST_StrTmp=F_Account1.toString();
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
					/*
								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								ST_StrTmp=SalesPlan_Tmp.getPersName(); 													//用户名
								if (ST_StrTmp==null) ST_StrTmp="";
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			
					*/

								St_RtnResonps+=ST_OutXMLFiledDatas[point++];
								XmlStrRepl_Tmp1.setXmlStrRepl(ST_VSalePlanPriceDetail);
								ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
								St_RtnResonps+="='"+ ST_StrTmp + "' ";			

								St_RtnResonps+="/>";																		
								}
							}
						}
					}
				}
			}	
			St_RtnResonps+="</serversystem>";
			System.out.println(St_RtnResonps);
			PrintWriter responseWriter = resp.getWriter();
			responseWriter.println(St_RtnResonps);			
		}
	catch (Exception e) {
		System.out.println(e.toString());
		PrintWriter responseWriter1 = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		St_RtnResonps="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
		St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
		ST_StrErrCode="异常,返回-4";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
