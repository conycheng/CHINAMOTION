//==================================================================
//                                                                                           
//      Class IDCard    : AccountPlan.class   			            
//      Parent Class    : Customer	                                
//      Related Class   :                                           
//      Creator         : Leon Shi                                                         
//      Create Date     : 2001-03-16                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel         : 		                     			
//      Remarks         :交易明细                                           
//                                                                  
//      Modification History                                        
//              Programmer    Date      Amendments                  
//              													
//                                 									
//                                									
//                                									
//              .....                                               
//      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.     
//==================================================================


package cm.ebms.cmc.cmcbusobj;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import java.sql.*;
import java.io.*;
public class GoodsDetail extends  CMCBusObj implements java.io.Serializable   {
	
	public String ST_PersName ;//营业员姓名
	public String ST_StorName;//营业点名称
	public String ST_SalePlan;//销售计划
	public String ST_ModelCode;//品类编号
	public String ST_BatchCode;//批次编号
	public String	ST_DetSn;	//商品序号
	public String ST_DetSum;//商品数量
	public String	ST_DetMoney;//商品单价
	public String ST_GoodsSn;//商品外码
	public String	ST_CostPrice;//成本价
	public String	ST_ExchangedPrice;//交换价格
	public String ST_ModelName;//品类名称
	public String ST_RETAIL_TRAN_SN;//交易单号
	public String ST_STOR_ID;//店面编号
	public String ST_CUST_ID;//客户编号
	public String ST_RETAIL_TRAN_COUNT;//交易商品总数量
	public String ST_RETAIL_TRAN_AMOUNT;//交易总金额
	public String ST_RETAIL_TRAN_TIME;//交易时间
	public String ST_RETAIL_TRAN_MARK;//备注
	public String ST_PERS_USERNAME;//营业员编号
	public String ST_IF_DELETE;//交易状态标志
}
