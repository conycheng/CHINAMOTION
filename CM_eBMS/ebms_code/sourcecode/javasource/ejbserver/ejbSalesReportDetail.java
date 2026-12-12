/**
 *
 *     	Class Name      : ejbSalesReport.class<br>
 *      Description     : 这是一个商品销售日报表的Bean对象<br>
 *      Methods         : qrySalesSheet(ctSales CT_Input) return ctSales.<br>
 *      Creator         : Larry.Qin<br>
 *      Create Date     : 2001-05-25<br>
 *      Last Update     : 2001-05-25<br>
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
package cm.ebms.cmc.cmcejb;
import java.rmi.*;
import javax.ejb.*;
import java.util.*;
import java.sql.*;
import javax.naming.*;
import javax.rmi.PortableRemoteObject;
import javax.sql.*;
import java.util.Date;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.customer.personal.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;
/**
                                                                                           
	描述           ejbSalesBean.class<br>  			                                       
								 这是一个商品销售查询的Session Bean对象<br>
	@author        Larry.Qin<br>                                                        
	@since     		 2001-05-25<br>       															         
	@version       1.0<br>                                                                                        
 */
public class ejbSalesReportDetail extends CMCEjb implements javax.ejb.SessionBean {
	private SessionContext ctx;
	public void ejbActivate()
	{

	}

	public void ejbPassivate()
	{

	}

	public void ejbRemove()
	{

	}

	public void setSessionContext(SessionContext ctx)
	{
		this.ctx = ctx;


	}


	public void ejbCreate()
	{

	}



    /**
	  描述             :qrySalesSheet<br>
	                    查询某天的交易记录，并返回给前台<br>
	  @param						ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
	  									CT_Input  
	  @return 					ctSales(数据传输通道对象，用于与前台程序传输数据)<br>  
	  @author 					Larry.Qin<br>                                          
	  @since  					2001-05-25 17:30                                        
	  */
  public ctSales qrySalesSheet(ctSales CT_Input){
  	
  	//变量定义
  	String ST_Condition=null;
  	ctCondition CT_Condi = new ctCondition();
  	String ST_Sql="";
  	ResultSet resSet;
  	ctSales CT_Sales = new ctSales();
  	GoodsInfo G_GoodsItem = new GoodsInfo();
  	Vector V_Sn= new Vector();
  	Account A_PlanId;
  	CMData data = new CMData();
  	CM_Log("111");
  	ST_Condition="";
  	//提取查询条件
  	for(int i=0;i<CT_Input.V_Comm.size();i++){
  		CT_Condi = (ctCondition)CT_Input.V_Comm.elementAt(i);
  		if (i>=1){
  			ST_Condition = ST_Condition +" AND "+ CM_getColumnName("SALESREPORT",CT_Condi.ST_ColumnId)+" "+CT_Condi.ST_ConditionValue+" "+CM_setSQLString(CT_Condi.ST_Value)+" ";
  		}else{
  			ST_Condition = ST_Condition + CM_getColumnName("SALESREPORT",CT_Condi.ST_ColumnId)+" "+CT_Condi.ST_ConditionValue+" "+CM_setSQLString(CT_Condi.ST_Value);
  		}
  	}
  	CM_Log("222");
  	
  	//连接数据库，如果失败则返回
		if(data.DBConnect() != 0) {
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Sales;
		}
		CM_Log("333");
		//提取查询结果，并把查询结果放到ctSales的V_AccountPlan矢量表中
		ST_Sql="SELECT  RETAIL_TRAN_SN,STOR_ID,CUST_ID,RETAIL_TRAN_COUNT,RETAIL_TRAN_AMOUNT,RETAIL_TRAN_TIME,RETAIL_TRAN_MARK,PERS_USERNAME,IF_DELETE FROM RETAIL_TRAN WHERE "+ST_Condition;
		//CM_getColumnName("SALESREPORT",CT_Condition.ST_ColumnId)+" "+CT_Condition.ST_ConditionValue+" "+CM_setSQLString(CT_Condition.ST_Value);//"AND STOR_ID="+CM_setSQLString(CT_Input.ST_StoreId);
		CM_Log("444");
		CM_Log(ST_Sql);
		resSet = data.DBSelect(ST_Sql);
		CM_Log(data.getDBError());
		try{
			while(resSet.next()){
				V_Sn.addElement(resSet.getString("RETAIL_TRAN_SN"));
				CM_Log("444.1");
				CM_Log(resSet.getString("RETAIL_TRAN_SN"));
			}
			
				
		}catch(SQLException e){
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E44");
			data.DBClose();
			return CT_Sales;
		}
		for(int i=0;i<V_Sn.size();i++){
			A_PlanId = new Account();
			A_PlanId.setAccountID((String)V_Sn.elementAt(i));				//交易单号;
			CM_Log("555");
			
			if (A_PlanId.getAllDetail(data) !=CM_OK){
				CT_Sales.i_result = CM_ERROR;
				CT_Sales.ST_ErrorMsg =CM_getSysMsg("E44");
				CM_Log("555.1");
				data.DBClose();
				return CT_Sales;
			}
			
			CM_Log("666");
			CT_Sales.V_AccountPlan.addElement(A_PlanId);
		}
		CM_Log("777");
		data.DBClose();
		return CT_Sales;
		
  }
}

  