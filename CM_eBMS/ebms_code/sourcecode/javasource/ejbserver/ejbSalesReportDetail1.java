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
public class ejbSalesReportDetail1 extends CMCEjb implements javax.ejb.SessionBean {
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
  	Vector V_GoodsDetail = new Vector();
  	Account A_PlanId;
  	CMData data = new CMData();
  	GoodsDetail GD_Detail;
  	CM_Log("111");
  	ST_Condition="";
  	//提取查询条件
  	for(int i=0;i<CT_Input.V_Comm.size();i++){
  		CT_Condi = (ctCondition)CT_Input.V_Comm.elementAt(i);
  		if (i>=1){
  			ST_Condition = ST_Condition +" AND "+ CM_getColumnName("SALESREPORT",CT_Condi.ST_ColumnId)+" "+CT_Condi.ST_ConditionValue+" "+CM_setSQLString(CT_Condi.ST_Value)+" ";
  		}else{
  			ST_Condition = ST_Condition +" AND "+ CM_getColumnName("SALESREPORT",CT_Condi.ST_ColumnId)+" "+CT_Condi.ST_ConditionValue+" "+CM_setSQLString(CT_Condi.ST_Value);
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
		ST_Sql="SELECT  A.RETAIL_TRAN_SN,A.STOR_ID,A.CUST_ID,A.RETAIL_TRAN_COUNT,A.RETAIL_TRAN_AMOUNT"+
		",A.RETAIL_TRAN_TIME,A.RETAIL_TRAN_MARK,A.PERS_USERNAME,A.IF_DELETE , B.SALE_PLAN_SN,"+  
    " B.MODEL_CODE,B.STORE_BATCH_CODE,B.RETAIL_GOODS_DET_SN,B.RETAIL_GOODS_DET_SUM,B.RETAIL_GOODS_DET_MONEY,"+   
    " B.GOODS_SN,B.RETAIL_TRAN_SN,B.RETAIL_GOODS_DET_COST_PRICE,B.EXCHANGE_PRICE ,"+
    " C.MODEL_NAME,D.STOR_NAME ,E.PERS_NAME"+
		" FROM RETAIL_TRAN A,RETAIL_GOODS_DETAIL B ,MODEL C,STORE D, EMPLOYEE E WHERE "+
		" A.RETAIL_TRAN_SN = B.RETAIL_TRAN_SN AND B.MODEL_CODE = C.MODEL_CODE "+
		" AND A.STOR_ID = D.STOR_ID AND A.PERS_USERNAME = E.PERS_USERNAME "+ST_Condition;
		ST_Sql += " ORDER BY A.RETAIL_TRAN_TIME ";
		
		
		
		CM_Log("444");
		CM_Log(ST_Sql);
		resSet = data.DBSelect(ST_Sql);
		CM_Log(data.getDBError());
		try{
			while(resSet.next()){
				GD_Detail = new GoodsDetail();
				GD_Detail.ST_PersName = resSet.getString("PERS_NAME");
	    	CM_Log("GoodDetail-->>1");
				GD_Detail.ST_StorName = resSet.getString("STOR_NAME");
	    	CM_Log("GoodDetail-->>2");
	   		GD_Detail.ST_ModelName = resSet.getString("MODEL_NAME");
	    	CM_Log("GoodDetail-->>3");
	    	GD_Detail.ST_ModelCode =  resSet.getString("MODEL_CODE");
	    	CM_Log("GoodDetail-->>4");
	    	GD_Detail.ST_BatchCode =  resSet.getString("STORE_BATCH_CODE");
	    	CM_Log("GoodDetail-->>5");
	    	GD_Detail.ST_GoodsSn				 =	resSet.getString("GOODS_SN");
	    	CM_Log("GoodDetail-->>6");
	    	GD_Detail.ST_DetSum			 =  resSet.getString("RETAIL_GOODS_DET_SUM");
	    	CM_Log("GoodDetail-->>7");
	    	GD_Detail.ST_DetMoney			 =  resSet.getString("RETAIL_GOODS_DET_MONEY");
	    	CM_Log("GoodDetail-->>8");
	    	GD_Detail.ST_ExchangedPrice =  resSet.getString("EXCHANGE_PRICE");
	    	CM_Log("GoodDetail-->>9");
	    	GD_Detail.ST_CostPrice=  resSet.getString("RETAIL_GOODS_DET_COST_PRICE");
	    	CM_Log("GoodDetail-->>10");
	    	GD_Detail.ST_RETAIL_TRAN_SN=  resSet.getString("RETAIL_TRAN_SN");//交易单号     
	    	CM_Log("GoodDetail-->>11");     
	    	GD_Detail.ST_STOR_ID=  resSet.getString("STOR_ID");//店面编号 
	    	CM_Log("GoodDetail-->>12");                
	    	GD_Detail.ST_CUST_ID=  resSet.getString("CUST_ID");//客户编号  
	    	CM_Log("GoodDetail-->>13");               
	    	GD_Detail.ST_RETAIL_TRAN_COUNT=  resSet.getString("RETAIL_TRAN_COUNT");//交易商品总数量 
	    	CM_Log("GoodDetail-->>14");
	    	GD_Detail.ST_RETAIL_TRAN_AMOUNT=  resSet.getString("RETAIL_TRAN_AMOUNT");//交易总金额 
	    	CM_Log("GoodDetail-->>15");   
	    	GD_Detail.ST_RETAIL_TRAN_TIME=  resSet.getString("RETAIL_TRAN_TIME");//交易时间 
	    	CM_Log("GoodDetail-->>16");       
	    	GD_Detail.ST_RETAIL_TRAN_MARK=  resSet.getString("RETAIL_TRAN_MARK");//备注 
	    	CM_Log("GoodDetail-->>17");           
	    	GD_Detail.ST_PERS_USERNAME=  resSet.getString("PERS_USERNAME");//营业员编号  
	    	CM_Log("GoodDetail-->>18");       
	    	GD_Detail.ST_IF_DELETE=  resSet.getString("IF_DELETE");//交易状态标志    
	    	CM_Log("GoodDetail-->>19");      
	    	GD_Detail.ST_SalePlan =  resSet.getString("SALE_PLAN_SN");//销售计划
	    	//把销售商品明细压到矢量表中
	    	V_GoodsDetail.addElement(GD_Detail);
			} 
			  
				
		}catch(SQLException e){
			CT_Sales.i_result = CM_ERROR;
			super.CM_Log(e.getMessage());
			e.printStackTrace();
			
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E44");
			data.DBClose();
			return CT_Sales;
		}

			
			CM_Log("666");
			CT_Sales.V_Comm = V_GoodsDetail;

		return CT_Sales;
		
  }
}

  