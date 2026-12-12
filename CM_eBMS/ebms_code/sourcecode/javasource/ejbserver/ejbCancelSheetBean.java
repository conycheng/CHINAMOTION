/**

       Class Name      		  		 : ejbBackupBean.class<br>
       Parent Class   					 : CMCEjb.class<br>
       Related Class  					 : ctSales.class<br>
 																	Account.class<br>
 																	AccountPlan.class<br>
 																	CommSet.class<br>
       Description    					 :这个类用于冲红单，包括销售记录查询和冲红单提交两个方法<br>
       Methods        					 :qrySalesSheet(ctSales CT_Input) return ctSales.<br>
 																	CancelSubmit(ctSales CT_Input) return ctSales.<br>
       Creator        					 :Larry.Qin<br>
       Create Date    					 : 2001-03-30<br>
       Last Update    					 : <br>
       Programming Language 	   : Java<br>
       compiler       					 : JDK1.3<br>
       Version        					 : 1.0<br>
       Package        					 :<br>
       Remarks        					 :<br>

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
import cm.ebms.cmc.cmcbusobj.commodity.*;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.customer.personal.*;
/**

	描述            :ejbSalesBean.class<br>
								  这个类用于冲红单，包括销售记录查询和冲红单提交两个方法<br>
	@author         Larry.Qin<br>
	@since     		  2001-03-30<br>
	@version        1.0<br>
 */
public class ejbCancelSheetBean extends CMCEjb implements javax.ejb.SessionBean {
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
    描述             : qrySalesSheet<br>
                     Query Sales Information;<br>
    								 : 查找交易信息<br>
    @param           : ctSales(传输数据通道中包含交易单号)<br>
    									CT_Input
    @return          : ctSales(传输数据通道中包含整个交易信息)<br>
    @author          : Larry.Qin<br>
    @since					 : 20001-4-23 9:00<br>
    */
  public ctSales qrySalesSheet(ctSales CT_Input){
  	String ST_Condition=null;
  	ctCondition CT_Condi = new ctCondition();
  	String ST_Sql="";
  	ResultSet resSet;
  	ctSales CT_Sales = new ctSales();
  	GoodsInfo G_GoodsItem = new GoodsInfo();
  	Account A_PlanId = new Account();
  	CMData data = new CMData();
  	CM_Log("ctCondition is:"+CT_Input.V_Comm.size());
  	CM_Log("ctCondition is:"+(ctCondition)CT_Input.V_Comm.elementAt(0));
  	CM_Log("after the get ctCondition");
  		CT_Condi = (ctCondition)CT_Input.V_Comm.elementAt(0);
  	//连接数据库，如果失败则返回
		if(data.DBConnect() != CM_OK) {
			//System.out.println("Connect Error!");
			//data.DBRollback();
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Sales;
		}
		ST_Sql="SELECT  RETAIL_TRAN_SN,STOR_ID,CUST_ID,RETAIL_TRAN_COUNT,RETAIL_TRAN_AMOUNT,RETAIL_TRAN_TIME,RETAIL_TRAN_MARK,PERS_USERNAME,IF_DELETE FROM RETAIL_TRAN WHERE "+
		CM_getColumnName("CANCELSHEET",CT_Condi.ST_ColumnId)+" "+CT_Condi.ST_ConditionValue+" "+CM_setSQLString(CT_Condi.ST_Value)+" AND IF_DELETE<>"+CM_setSQLString(new Integer(CM_DELETED));
		CM_Log(ST_Sql);
		CM_Log("begin select sql");
		resSet = data.DBSelect(ST_Sql);
		CM_Log("after select sql");
		try{
			if (resSet.next()){
				A_PlanId.setAccountID(resSet.getString("RETAIL_TRAN_SN"));				//交易单号;
				CM_Log("The AccountId is"+A_PlanId.getAccountID());
			}else{
				CM_Log("The resSet is null");
				data.DBRollback();
				data.DBClose();
				CT_Sales.i_result = CM_ERROR;
				CT_Sales.ST_ErrorMsg=CM_getSysMsg("E26");
				return CT_Sales;
		}

		}catch(SQLException e){
			data.DBRollback();
			data.DBClose();
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E28");
		}


		if (A_PlanId.getAllDetail(data) != CM_OK){
			data.DBRollback();
			data.DBClose();
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg =CM_getSysMsg("E28");
		}
			CT_Sales.i_result = CM_OK;
			//CT_Sales.ST_ErrorMsg="提取数据失败";
			CM_Log("The Size of V_Payment is:"+A_PlanId.V_Payment.size());
			CT_Sales.V_AccountPlan.addElement(A_PlanId);
			return CT_Sales;

  }


  /**
    描述             : CancelSubmit<br>
                     Query Sales Information;<br>
    								 : 冲红单提交操作<br>
    @param           : ctSales(传输数据通道中包含交易单号)<br>
    									CT_Input
    @return          : ctSales(传输数据通道中包含整个交易信息)<br>
    @author          : Larry.Qin<br>
    @since					 : 20001-4-23 9:00<br>
    */
  public ctSales CancelSubmit(ctSales CT_Input){
  	ctSales CT_Sales = new ctSales();
  	String ST_Remark;
  	ST_Remark=(String)CT_Input.V_Comm.elementAt(1);
  	CM_Log("The Remark is"+ST_Remark);
  	String ST_Empid;
  	ST_Empid=CM_TrimStr(CT_Input.ST_EmpId);
  	CM_Log("The EmpId is"+ST_Empid);
  	CM_Log("The Store is"+CT_Input.ST_StoreId);
  	if(ST_Empid.length()==0){
  		CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E46");
			return CT_Sales;
		}

  	String ST_Id="";
  	CT_Sales = qrySalesSheet( CT_Input);
  	CMData data = new CMData();
  	String ST_Sql;
  	ResultSet resSet;
  	Account A_PlanId = new Account();
  	StoreLevel storelevel = new StoreLevel();
  	AccountPlan AP_Plan;
  	//连接数据库，如果失败则返回
		if(data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Sales;
		}
  	if(CT_Sales.i_result != CM_OK){
  		return CT_Sales;
  	}
  	CM_Log("<<<<<<<<<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>>>>>>>>");
  	for(int i=0;i<CT_Sales.V_AccountPlan.size();i++){
  		A_PlanId = (Account)CT_Sales.V_AccountPlan.elementAt(i);
  		CM_Log("Into for loop");
  	}
  	float qq = A_PlanId.getAmount().floatValue();
  	ST_Sql="SELECT TO_CHAR(SYSDATE,'YYYY-MM-DD') AS TODAY  FROM DUAL";
		resSet = data.DBSelect(ST_Sql);
		if (resSet == null) {
			data.DBRollback();
			data.DBClose();
			CT_Sales.i_result=CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E29");
			return CT_Sales;
		}
		try{
			while(resSet.next()){
				A_PlanId.setDate(resSet.getString("TODAY"));
			}
		}catch(SQLException e){
			data.DBRollback();
			data.DBClose();
			CT_Sales.i_result =CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E29");
			return CT_Sales;
		}
		ST_Sql="UPDATE RETAIL_TRAN SET IF_DELETE = "+CM_setSQLString(new Integer(CM_ACCOUNT_REDACCOUNT)) +
		       " WHERE RETAIL_TRAN_SN = "+CM_setSQLString(A_PlanId.getAccountID());

		if (data.DBExecute(ST_Sql) != CM_OK){
			CT_Sales.i_result =CM_ERROR;
			CM_Log(data.getDBError());
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E30");
			return CT_Sales;
		}
		A_PlanId.setIsDelete(new Integer(CM_ACCOUNT_NEWRED));
		A_PlanId.setRemark(ST_Remark);
		A_PlanId.setEmployeeID(ST_Empid);
		A_PlanId.i_Flag=CM_YES;
		ST_Sql="INSERT INTO  VOID_FORM(VOID_DATE,VOID_AMOUNT,VOID_MARK,IF_DELETE,VOID_SN,RETAIL_TRAN_SN)"+
		"VALUES ("+CM_setSQLStringDate(A_PlanId.getDate())+","+CM_setSQLString(A_PlanId.getAmount())+","+
		CM_setSQLString(A_PlanId.getRemark())+","+CM_setSQLString(new Integer(CM_UNDELETED))+","+
		"SEQ_VOID_FORM_ID.NEXTVAL,"+CM_setSQLString(A_PlanId.getAccountID())+")";
		CM_Log(ST_Sql);
		if (data.DBExecute(ST_Sql) != CM_OK){
			CT_Sales.i_result =CM_ERROR;
			CM_Log(data.getDBError());
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E30");
			return CT_Sales;
		}
		//设置红单标志
		A_PlanId.i_Flag=CM_YES;
		if (A_PlanId.InsertAll(data)!= CM_OK){
			data.DBRollback();
			data.DBClose();
			CT_Sales.i_result =CM_ERROR;
			CM_Log(data.getDBError());
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E30");
			return CT_Sales;
		}
		for(int i=0;i<A_PlanId.V_AccountPlan.size();i++){
			AP_Plan = new AccountPlan();
			AP_Plan = (AccountPlan)A_PlanId.V_AccountPlan.elementAt(i);
			CM_Log("The Store is"+CT_Input.ST_StoreId);
			CM_Log("The Store is"+CM_ST_REDIN);
			CM_Log("The Accout id:"+A_PlanId.getAccountID());
			CT_Sales.i_result = storelevel.CtrlFromCommset(data,CM_ST_REDIN,AP_Plan.comm,A_PlanId.getAccountID(),CT_Input.ST_StoreId,"");
	    CM_Log("The i_result is:"+CT_Sales.i_result);
	    if(CT_Sales.i_result != CM_OK){
	    	CT_Sales.i_result = CM_ERROR;
		    CT_Sales.ST_ErrorMsg ="调整库存是出错！";// CM_getSysMsg(CM_MSG_INSERTERROR);
		    data.DBRollback();
		    data.DBClose();
		    return CT_Sales;
		  }
		}
		data.DBCommit();
		data.DBClose();
		CT_Sales.i_result = CM_OK;
		CM_Log("reach to return");
		return CT_Sales;

  }
}

  