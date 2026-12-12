/**
 *                                                                                          
 *     	Class Name      : GoodsInfo.class<br>  			                                       
 *      Parent Class    : Object<br>                                                
 *      Related Class   : <br>                                                                 
 *      Description     : 这是一个商品属性的基本对象，用于保存商品的基本数据资料<br>						     
 *      Fields          : <br>			
 *      Creator         : Qinjunjun<br>                                                        
 *      Create Date     : 2001-03-30<br>                                                       
 *      Last Update     : <br> 				                                                         
 *      Programming Language    : Java<br>                                                     
 *      compiler        : JDK1.3<br>					          															         
 *      Version         : 1.0<br>                                                              
 *      Package         :<br> 		                     					                               
 *      Remarks         :<br>                                                                  
 *                                                                                         
 *      Modification History<br>                                                               
 *              Programmer    Date      Amendments<br>                                         
 *              																			                                     
 *                                 																						             
 *                                																									       
 *                                																						             
 *              .....                                                                      
 *      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.<br>                            
 **/
package cm.ebms.cmc.cmctransobj;
import java.io.*;
import cm.ebms.cmc.*;
public class GoodsInfo extends CMCTransObj  implements java.io.Serializable {
	public String ST_BillNo;				//交易单号；
	public String ST_BarCode;				//商品编码（三码合一，唯一）；
	public String	ST_ModelCode;			//品类编码；
	public String ST_ModelName;			//品类名称
	public Integer		I_Qty;				//商品数量；
	public Integer		I_Type;				//商品类型；
	public Float	F_BasicPrice;			//基本价格；
	public Float	F_ActualPrice;		//实际价格；
	public Float	F_TotalPrice;			//总价；
	public Float	F_PaymentPrice;		//结算价格
	public String ST_SalePlan;			//销售计划；
	public int	 i_Batch;						//打包为1，不打包为0；
	public String ST_StoreId;				//销售店面；
	public String ST_CustId;				//客户编号；
}

