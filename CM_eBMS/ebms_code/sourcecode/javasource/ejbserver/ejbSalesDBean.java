/**
                                                                                           
       Class Name      					:ejbSalesSplitBean.class<br>  			                                       
       Parent Class    					:CMCEjb.class<br>                                                
       Related Class   					:ctSales.class<br>
 											  				 CMData.class<br>
 																 GoodsItem.class<br>
 																 PaymentItem.class<br>
 																 SalesPlan.class<br>                                                                 
 											 					:AccountDetai.class<br>
 																 CommSet.class<br>
       Description    				  :这是一个商品销售的Session Bean对象，其中包括商品销售的几个处理过程,用于销售和付款分开的情况<br>						     
       Methods         					:getDetailInfo(ReturnValue) return ReturnValue.<br>
 																 doPayment(ReturnValue) return ReturnValue.<br>
 																 PaymentSubmit(ReturnValue) return ReturnValue.<br>		
       Creator         					:Qinjunjun<br>                                                        
       Create Date     					:2001-03-30<br>                                                       
       Last Update     					:2001-05-11<br> 				                                                         
       Programming Language    	: Java<br>                                                     
       compiler        					: JDK1.3<br>					          															         
       Version         					: 1.0<br>                                                              
       Package         					:<br> 		                     					                               
       Remarks         					:<br>                                                                  
                                                                                          
       Modification History<br>                                                               
               Programmer    Date      Amendments<br>                                         
               																			                                     
                                  																						             
                                 																									       
                                 																						             
               .....                                                                      
       Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.<br>                            
 */
package cm.ebms.cmc.cmcejb;
import java.rmi.*;
import javax.ejb.*;
import java.util.*;
import java.sql.*;
import javax.naming.*;
import javax.rmi.PortableRemoteObject;
import javax.sql.*;
import cm.ebms.cmc.cmcejb.*;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.customer.personal.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;
/**
                                                                                           
	描述             ejbSalesBean.class<br>  			                                       
								 这是一个商品销售的Session Bean对象，其中包括商品销售的几个处理过程<br>
	@author         Larry.Qin<br>                                                        
	@since     		 2001-03-30<br>       															         
	@version        1.0<br>                                                                                        
 */
public class ejbSalesDBean extends ejbSalesBean implements javax.ejb.SessionBean {
	
	
	
	/**
    描述             : qrySalesSheet(方法名称)<br>
                      根据前台输入的商品编号和商品数量，得到商品的品类编号和商品的参考价格<br>
    @param		        ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
    									CT_Input
    @return           ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
    @author           Larry.Qin<br>
    @since            2001-4-18 17:30
    */	
	public ctSales qrySalesSheet(ctSales CT_Input){
  	String ST_Condition=null;
  	i_IsDelete = CM_UNPAYMENT;
  	ctCondition CT_Condi = new ctCondition();
  	String ST_Sql="";
  	ResultSet resSet;
  	ctSales CT_Sales = new ctSales();
  	GoodsInfo G_GoodsItem = new GoodsInfo();
  	Account A_PlanId = new Account();
  	CMData data = new CMData();
  	for(int i=0;i<CT_Input.V_Comm.size();i++){
  		CT_Condi = (ctCondition)CT_Input.V_Comm.elementAt(i);
  	}
  	//连接数据库，如果失败则返回
		if(data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			//data.DBRollback();
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E2");
			return CT_Sales;
		}
		ST_Sql="SELECT  RETIAL_TRAN_SN,STOR_ID,CUST_ID,RETIAL_TRAN_COUNT,RETAIL_TRAN_AMOUNT,RETAIL_TRAN_TIME,RETAIL_TRAN_MARK,PERS_USERNAME,IF_DELETE FROM RETAIL_TRAN WHERE "+
		" RETIAL_TRAN_SN= "+CM_setSQLString(CT_Condi.ST_Value)+" AND IF_DELETE="+CM_setSQLString(new Integer(CM_UNPAYMENT));
		CM_Log(ST_Sql);
		resSet = data.DBSelect(ST_Sql);
		if (resSet == null ){
			data.DBRollback();
			data.DBClose();
			data.DBClose();
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E26");
			return CT_Sales;
		}
		try{
			while(resSet.next()){
				A_PlanId.setAccountID(resSet.getString("RETIAL_TRAN_SN"));				//交易单号;
			}
		}catch(SQLException e){
			data.DBRollback();
			data.DBClose();
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E24");
		}
		
		
		if (A_PlanId.getAllDetail(data) != CM_OK){
			data.DBRollback();
			data.DBClose();
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg =CM_getSysMsg("E24");
		}
			CT_Sales.i_result = CM_OK;
			//CT_Sales.ST_ErrorMsg="提取数据失败";
			CT_Sales.V_AccountPlan.addElement(A_PlanId);
			return CT_Sales;
		
  }
  
  
  
  
  
  public ctSales doPayment(ctSales CT_Input){
  	i_IsDelete = CM_UNPAYMENT;
  	AccountPlan AP_Plan;
  	CommSet CS_Set = new CommSet();
  	Vector V_GoodsInfo = new Vector();
  	ctSales CT_Sales = new ctSales();
  	CT_Sales = qrySalesSheet(CT_Input);
  	Account A_PlanId = new Account();
  	if(CT_Sales.i_result != CM_OK){
  		return CT_Sales;
  	}
  	
  	CMData data = new CMData();
  	//连接数据库，如果失败则返回
		if(data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			//data.DBRollback();
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E2");
			return CT_Sales;
		}
		for(int i=0; i<CT_Sales.V_Comm.size();i++){
			A_PlanId = (Account)CT_Sales.V_Comm.elementAt(i);
		}
		if (A_PlanId.updatePayment(data,CT_Sales.V_Payment,CM_UNPAYMENT,A_PlanId.getAccountID()) != CM_OK){
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E24");
			return CT_Sales;
		}
		for(int i=0;i<A_PlanId.V_AccountPlan.size();i++){
			AP_Plan = new AccountPlan();
			AP_Plan = (AccountPlan)A_PlanId.V_AccountPlan.elementAt(i);
			/*StoreLevel storelevel = new StoreLevel();
      String ST_BillId = ""; 
 
	    CT_Sales.i_result = storelevel.CtrlFromCommset(data,CM_ST_RETAILOUT,AP_Plan.comm,A_PlanId.getAccountID(),CT_Sales.ST_StoreId,"");        
	    if(CT_Sales.i_result != CM_OK){
	    	CT_Sales.i_result = CM_ERROR;
		    CT_Sales.ST_ErrorMsg =CM_getSysMsg("E27");//"调整库存是出错！";// CM_getSysMsg(CM_MSG_INSERTERROR);
		    data.DBRollback(); 
		    data.DBClose();                                                                                                                           		
		  }*/
		}
		
		data.DBCommit();
		data.DBClose();
		CT_Sales.i_result = CM_OK;
		return CT_Sales;
  }
  
  
  
}

	