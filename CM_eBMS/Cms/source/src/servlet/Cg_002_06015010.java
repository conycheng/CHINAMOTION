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

public class Cg_002_06015010 extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_cg06015010save.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"sale_plan_sn",							//计划编号 
											"sale_plan_name",			      //计划名称 
											"all_dian_mian",            //所有店面 
											"all_pin_lei",              //所有品类 
											"all_role",							    //所有角色 
											"sale_plan_unitprice",      //售价     
											"sale_plan_start_date",     //开始时间 
											"sale_plan_low_price",		  //最低下限 
											"sale_plan_end_date",		    //结束时间 
											"sale_plan_high_price",	    //最高上限 
											"sale_plan_desc",           //备注     
											"jie_suan_jia",             //结算价   
											"sale_plan_discount_money", //折扣     
											"sale_plan_discount_rate",  //折扣率   
											"zui_di_zhe_kou"						//最低折扣 
											};

   private static final  String[] ST_StrInXMLFiledDataChooseDms={ //店面选择 
									        "sale_plan_sn",
									        "dm_id"
									    };
									
   private static final  String[] ST_StrInXMLFiledDataChoosePls={  //品类选择 
									        "sale_plan_sn",
									        "model_code",
									        "code_unit_price",
									        "code1",
									        "code2",
									        "code3",
									        "code4",
									        "code5",
									        "code6",
									        "code7"
									      };

   private static final  String[] ST_StrInXMLFiledDataChooseJss={   //角色选择 
									        "sale_plan_sn",
									        "js_id"
									      };

	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
											"errorno",
											"system_id"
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
	resp.setContentType("text/xml;charset=gb2312");
   String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");
   XmlHandler XmlHandler_Handle = new XmlHandler();
   Integer IN_Count=new Integer(0);
 	int i=0,j;
   this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Cg_002_06015010"));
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
			if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"cg00206")) return;
			//以上是CACheck的公用模块,2001-5-20
//...........................................................................
//...........................................................................			
			Vector Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);
			Vector Vector_Value2 = new Vector();
			String ST_UserName=new String("");
			for (i=0;i<Vector_Value1.size()-1;i++){
				XmlDtdAttObj XmlDtdAttObj_Value = (XmlDtdAttObj)Vector_Value1.elementAt(i);
				Vector_Value2.add((Object)XmlDtdAttObj_Value);
				if (i==0) ST_UserName=XmlDtdAttObj_Value.getDtdAttValue();
				}
			CACheck CACheck_CA=new CACheck(Vector_Value2);
		
			//开始调用EJB
			//Context ctx = getInitialContext();
//		ejbOrderBillHome home = (ejbOrderBillHome) ctx.lookup("ejbOrderBills");
//		ejbOrderBillRemote ejbEmployee_This = home.create();//CACheck_CA
//		ctQryEmployee ctQryEmployee_Rst=ejbEmployee_This.qryEmployee(ST_ResultDatas[0],ST_ResultDatas[1],ST_ResultDatas[2]);
			
			SalesPlan SalesPlan_Tmp=new SalesPlan();
			String[][] St_ArrayValue1=GetOneElement.getValues("clienttrade",Hashtable_Trade);
			i=0;
			SalesPlan_Tmp.setPlanID(SLWFNew.nS2S(St_ArrayValue1[0][i++]));                 //销售计划编号
			SalesPlan_Tmp.setPlanName(SLWFNew.nS2S(St_ArrayValue1[0][i++]));               //销售计划名称
			SalesPlan_Tmp.setAllPosition(SLWFNew.nS2I(St_ArrayValue1[0][i++]));             //所有店面    
			SalesPlan_Tmp.setAllModel(SLWFNew.nS2I(St_ArrayValue1[0][i++]));                //所有品类    
			SalesPlan_Tmp.setAllActor(SLWFNew.nS2I(St_ArrayValue1[0][i++]));                //所有角色    
			SalesPlan_Tmp.setPlanPrice(SLWFNew.nS2F(St_ArrayValue1[0][i++]));               //计划单价    
			//SalesPlan_Tmp.setAllPosition(new Integer(St_ArrayValue1[0][i++]));             //所有店面    
			//SalesPlan_Tmp.setAllModel(new Integer(St_ArrayValue1[0][i++]));                //所有品类    
			//SalesPlan_Tmp.setAllActor(new Integer(St_ArrayValue1[0][i++]));                //所有角色    
			//SalesPlan_Tmp.setPlanPrice(new Float(St_ArrayValue1[0][i++]));               //计划单价    			
			SalesPlan_Tmp.setBeginTime(SLWFNew.nS2S(St_ArrayValue1[0][i++]));                 //开始日期        
			SalesPlan_Tmp.setLowPrice(SLWFNew.nS2F(St_ArrayValue1[0][i++]));                //最低限价    
			//SalesPlan_Tmp.setLowPrice(new Float(St_ArrayValue1[0][i++]));                //最低限价    
			SalesPlan_Tmp.setEndTime(SLWFNew.nS2S(St_ArrayValue1[0][i++]));                   //结束日期    
			SalesPlan_Tmp.setHighPrice(SLWFNew.nS2F(St_ArrayValue1[0][i++]));               //最高限价    
			//SalesPlan_Tmp.setHighPrice(new Float(St_ArrayValue1[0][i++]));               //最高限价    
			SalesPlan_Tmp.setRemark(SLWFNew.nS2S(St_ArrayValue1[0][i++]));                 //属性        
			SalesPlan_Tmp.setAccount_Price(SLWFNew.nS2F(St_ArrayValue1[0][i++]));//结算价 
			SalesPlan_Tmp.setDiscount_Money(SLWFNew.nS2F(St_ArrayValue1[0][i++]));          //折扣金额    
			SalesPlan_Tmp.setDiscount_Rate(SLWFNew.nS2F(St_ArrayValue1[0][i++]));           //折扣率      
			SalesPlan_Tmp.setHigh_Discount(SLWFNew.nS2F(St_ArrayValue1[0][i++]));           //最高折扣率  			
			//SalesPlan_Tmp.setAccount_Price(new Float(St_ArrayValue1[0][i++]));//结算价 
			//SalesPlan_Tmp.setDiscount_Money(new Float(St_ArrayValue1[0][i++]));          //折扣金额    
			//SalesPlan_Tmp.setDiscount_Rate(new Float(St_ArrayValue1[0][i++]));           //折扣率      
			//SalesPlan_Tmp.setHigh_Discount(new Float(St_ArrayValue1[0][i++]));           //最高折扣率  						
			SalesPlan_Tmp.setPersName(SLWFNew.nS2S(ST_UserName)); //用户名 
  		SalesPlan_Tmp.setIsBatch(new Integer("1"));                 //是否打包
  		SalesPlan_Tmp.setIsDelete(new Integer("0"));                //是否作废
			St_ArrayValue1=GetOneElement.getValues("choosedm",Hashtable_Trade);
			if (St_ArrayValue1!=null){
				Vector VSalePlanStoreDetail=new Vector();
				for (i=0;i<St_ArrayValue1.length;i++){
					j=0;
					SalePlan_Store SalePlan_Store_Tmp1=new SalePlan_Store();
					SalePlan_Store_Tmp1.setSale_Plan_Sn(SLWFNew.nS2S(St_ArrayValue1[i][j++]));
					SalePlan_Store_Tmp1.setStore_ID(SLWFNew.nS2S(St_ArrayValue1[i][j++]));
					VSalePlanStoreDetail.add(SalePlan_Store_Tmp1);
					}
				SalesPlan_Tmp.setVSalePlanStoreDetail(VSalePlanStoreDetail);
				}

			St_ArrayValue1=GetOneElement.getValues("choosepl",Hashtable_Trade);
			if (St_ArrayValue1!=null){
				Vector VSalePlanGoodsDetail=new Vector();
				for (i=0;i<St_ArrayValue1.length;i++){
					j=0;
					Sale_Plan_Goods Sale_Plan_Goods_Temp=new Sale_Plan_Goods();
					Sale_Plan_Goods_Temp.setSale_Plan_Sn(SLWFNew.nS2S(St_ArrayValue1[i][j++]));
					//Sale_Plan_Goods_Temp.setSale_Plan_Goods_Sn(new Integer(i+1));
					Sale_Plan_Goods_Temp.setSale_Plan_Goods_Sn((new Integer(i+1)).toString());
				  Sale_Plan_Goods_Temp.setModelCode(SLWFNew.nS2S(St_ArrayValue1[i][j++])); //品类号
				  Sale_Plan_Goods_Temp.setModelCode(null); //品类号在打包计划时为空指针！！！！！！！
				  //Sale_Plan_Goods_Temp.setCode_Unit_Price(new float(St_ArrayValue1[i][j++])); //价格
				  Sale_Plan_Goods_Temp.setCode_Unit_Price(SLWFNew.nS2S(St_ArrayValue1[i][j++])); //价格
				  Sale_Plan_Goods_Temp.setCode_One(SLWFNew.nS2S(St_ArrayValue1[i][j++]));                //码段一
				  Sale_Plan_Goods_Temp.setCode_Two(SLWFNew.nS2S(St_ArrayValue1[i][j++]));
				  Sale_Plan_Goods_Temp.setCode_Three(SLWFNew.nS2S(St_ArrayValue1[i][j++]));
				  Sale_Plan_Goods_Temp.setCode_Four(SLWFNew.nS2S(St_ArrayValue1[i][j++]));
				  Sale_Plan_Goods_Temp.setCode_Five(SLWFNew.nS2S(St_ArrayValue1[i][j++]));
				  Sale_Plan_Goods_Temp.setCode_Six(SLWFNew.nS2S(St_ArrayValue1[i][j++])); 
				  Sale_Plan_Goods_Temp.setCode_Seven(SLWFNew.nS2S(St_ArrayValue1[i][j++])); 
   				VSalePlanGoodsDetail.add(Sale_Plan_Goods_Temp);
					}
				SalesPlan_Tmp.setVmolModels(VSalePlanGoodsDetail);
				}

			St_ArrayValue1=GetOneElement.getValues("choosejs",Hashtable_Trade);
			if (St_ArrayValue1!=null){
				Vector VRoleRightsDetail=new Vector();
				for (i=0;i<St_ArrayValue1.length;i++){
					j=0;
					Role_Rights Role_Rights_Tmp1=new Role_Rights();
					Role_Rights_Tmp1.setSale_Plan_Sn(SLWFNew.nS2S(St_ArrayValue1[i][j++]));
					Role_Rights_Tmp1.setRole_ID(SLWFNew.nS2S(St_ArrayValue1[i][j++]));
					VRoleRightsDetail.add(Role_Rights_Tmp1);
					}
				SalesPlan_Tmp.setVacVector(VRoleRightsDetail);
				}
			ejbSalesPlanPackageBean ejbSalesPlanPackageBean_Tmp1=new ejbSalesPlanPackageBean();
			//ctResult ctResult_Rst=ejbSalesPlanPackageBean_Tmp1.updateSelfSalesPlan(SalesPlan_Tmp);
			ctResult ctResult_Rst=ejbSalesPlanPackageBean_Tmp1.updateAllSalesPlan(SalesPlan_Tmp);
			if (ctResult_Rst==null){
				ST_StrErrCode="返回值为空！";
				St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
				}
			else {
				if (ctResult_Rst.i_result !=0 ){
		 			System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
					St_RtnResonps+=ctResult_Rst.ST_ErrorMsg+"'>";//查询结果的雇员值为空,不存在,返回-1
					}
				else
					St_RtnResonps+="0'>";//查询结果的雇员值为空,不存在,返回-1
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
