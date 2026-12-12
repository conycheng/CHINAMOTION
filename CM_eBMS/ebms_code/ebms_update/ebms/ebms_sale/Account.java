//==================================================================
//
//      Class IDCard    : Account.class
//      Parent Class    : CMCBusObj
//      Related Class   :
//      Creator         : Leon Shi
//      Create Date     : 2001-03-16
//      Last Update     :
//      Programming LanguLevel    : Java
//      compiler        : JDK1.3
//      Version         : 1.0
//      PackLevel         :
//      Remarks         :
//
//      Modification History
//              Programmer    Date      Amendments
//=======MethodList:=================================
//			public int getSelfDetail(CMData data)
//		  public int getSelfDetail(CMData data,String ST_ID)
//		  public int getAllDetail(CMData data)
//			public int getAllDetail(CMData data,String ST_ID)
//			public int InsertSelf(CMData data)
//		 	public int UpdateSelf(CMData data)
//			public int DeleteSelf(CMData data)
//      public int DeleteSelf(CMData data, String ST_ID)    
//			public int InsertAll(CMData data)
//			public int UpdateAll(CMData data)
//			protected int InsertPayment(CMData data)
//      protected int InsertAccountPlan(CMData data)
//			protected int DeleteSon(CMData data)
//			protected int InsertCommSet(CMData data,AccountPlan accPlan)
//			protected int getPaymentDetail(CMData data)
//			protected int getAccountPlanDetail(CMData data)
//			protected CommSet getCommSet(CMData data,String ST_PlanID)
//			protected String getAccountID(CMData data)
//      protected String getSystemDateTime(CMData data)
//      protected String getOutCode(CMData data,String ST_ModelCode)
//      public Vector getAccountComm
//      public int updatePayment(CMData data,Vector V_InputPayment,int i_IsStatue)
//      public int updatePayment(CMData data,Vector V_Payment,int i_IsStatue,String ST_InputID)
//      protected Vector getGoodsDetail(CMData data,String ST_PlanID)
//============End for Method List=================
//      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
//==================================================================



package cm.ebms.cmc.cmcbusobj;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;
import java.sql.*;
import java.io.*;
import java.util.*;

import com.cm.*;
import com.cm.db.* ;
public class Account extends  CMCBusObj implements java.io.Serializable   {

	private String 	ST_AccountID;//交易号，在INSERT时生成
	private String 	ST_TransSitID;//交易点、营业点编号
	private String 	ST_CustomerID;//客户编号（可为空）
	private Integer I_Count;//商品数量
	private Float	F_Amount;//交易总金额
	private String  ST_Date;//交易时间
	private String 	ST_Remark;//备注
	private String 	ST_EmployeeID;//营业员编号
	public int     i_Flag=CM_NO; //红单标志，当是红单时：CM_YES 当不是红单是为：CM_NO
	private Integer	I_IsDelete = new Integer(CM_UNDELETED);//是否为正常交易
	public Vector  V_AccountPlan;//交易计划明细
	public Vector  V_Payment;//付款明细
	public Vector V_GoodsDetail = new Vector();
//=========================================
//      Get & Set
//=========================================
	public String getAccountID(){
		return this.ST_AccountID;
	}
	public void setAccountID(String ST_Input){
		this.ST_AccountID = ST_Input;
	}

	public String getTransSitID(){
		return this.ST_TransSitID;
	}
	public void setTransSitID(String ST_Input){
		this.ST_TransSitID = ST_Input;
	}

	public String getCustomerID(){
		return this.ST_CustomerID;
	}
	public void setCustomerID(String ST_Input){
		this.ST_CustomerID = ST_Input;
	}

	public Integer getCount(){
		return this.I_Count;
	}
	public void setCount(Integer I_Input){
		this.I_Count = I_Input;
	}

  public Float getAmount(){
		return this.F_Amount;
	}
	public void setAmount(Float  F_Input){
		this.F_Amount = F_Input;
	}

	public String getDate(){
		return this.ST_Date;
	}
	public void setDate(String  ST_Input){
		this.ST_Date = ST_Input;
	}

	public String getRemark(){
		return this.ST_Remark;
	}
	public void setRemark(String  ST_Input){
		this.ST_Remark = ST_Input;
	}

	public String getEmployeeID(){
		return this.ST_EmployeeID;
	}
	public void setEmployeeID(String ST_Input){
		this.ST_EmployeeID = ST_Input;
	}

	public Integer getIsDelete(){
		return this.I_IsDelete;
	}
	public void setIsDelete(Integer  I_Input){
		this.I_IsDelete = I_Input;
	}


//=============================================================================
//IDCard:Account.getSelfDetail(CMData data)
//Author:	Leon Shi
//Date:		2001-04-09
//Discribtion:
//			从数据库中读取相应的自身信息
//ReturnValue:CM_OK---------successful
//			  CM_SYSERROR-----System ERROR
//				CM_NOTFIND---Not Find this ID
//==============================================================================
    public int getSelfDetail(CMData data){
    	String ST_Sql;
    	ST_Sql = "SELECT STOR_ID,CUST_ID,RETAIL_TRAN_COUNT,RETAIL_TRAN_AMOUNT,"+
    	"TO_CHAR(RETAIL_TRAN_TIME,'yyyy-mm-dd hh24:mi') THISTIME,RETAIL_TRAN_MARK," +
    	"PERS_USERNAME,IF_DELETE FROM " +
    	"RETAIL_TRAN WHERE RETAIL_TRAN_SN ='" + ST_AccountID + "'";
    	CM_Log("getself:" + ST_Sql);
    	ResultSet   resSet;
    	String ST_Temp;
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return CM_ERROR;
	    	if(!resSet.next()){
	    		return CM_NOTFIND;
	    	}
	    //Get Data from resultSet
			this.ST_TransSitID 		= resSet.getString("STOR_ID");
			CM_Log("self1");
			this.ST_CustomerID		= resSet.getString("CUST_ID");
			CM_Log("self2");
			ST_Temp								= resSet.getString("RETAIL_TRAN_COUNT");
			CM_Log("self3");
			this.I_Count = (ST_Temp != null) ? new Integer(ST_Temp) : null;

			ST_Temp								= resSet.getString("RETAIL_TRAN_AMOUNT");
			this.F_Amount	= (ST_Temp != null) ? new Float(ST_Temp): null;
			CM_Log("self4");
			this.ST_Date					= resSet.getString("THISTIME");
			CM_Log("self5");
			this.ST_Remark				= resSet.getString("RETAIL_TRAN_MARK");
			CM_Log("self6");
			this.ST_EmployeeID		= resSet.getString("PERS_USERNAME");
			CM_Log("self7");
			ST_Temp								= resSet.getString("IF_DELETE");
			this.I_IsDelete	= (ST_Temp != null) ? new Integer(ST_Temp) : null;
			CM_Log("self8");
			//this.i_Level Waiting DBA...
		}
		catch (SQLException e)
		{
			CM_Log("self3");
			CM_Log(e.toString());
			return CM_SYSERROR;

		}
		return CM_OK;
	}

	public int getSelfDetail(CMData data,String ST_ID){

		this.ST_AccountID = ST_ID;
		return getSelfDetail(data);

	}
//=============================================================================
//IDCard:Account.getAllDetail(CMData data)
//Author:	Leon Shi
//Date:		2001-04-09
//Discribtion:
//			读取所有交易的信息
//ReturnValue:CM_OK---------successful
//			  CM_ERROR-----System ERROR
//==============================================================================
  public int getAllDetail(CMData data){
  	int i_return;
  	CM_Log("getSelfDetail");
  	i_return = this.getSelfDetail(data);


  	if(i_return != CM_OK) return i_return;

  	CM_Log("getPaymentDetail");
    i_return = this.getPaymentDetail(data);

    if(i_return != CM_OK) return i_return;

    CM_Log("getAccountPlanDetail");
    i_return = this.getAccountPlanDetail(data);
    if(i_return != CM_OK) return i_return;

    return CM_OK;

	}
	public int getAllDetail(CMData data,String ST_ID)
	{
		this.ST_AccountID = ST_ID;
		return this.getAllDetail(data);
	}
//=============================================================================
//Name:InsertSelf(CMData data)
//		 UpdataSelf(CMData data)
//		 DeleteSelf(CMData data,String ST_ID)
//Author:	Leon Shi
//Date:		2001-04-09
//Discribtion:DataBase Operation :Update Delete Insert.
//		Note: Only opratate the  table:RETAIL_TRAN
//ReturnValue:CM_OK---------successful
//			CM_ERROR-----System ERROR
//==============================================================================
	public int InsertSelf(CMData data){

		this.ST_Date = this.getSystemDateTime(data);
		if(this.ST_Date == null) return CM_DBERROR;
		this.ST_AccountID = this.getAccountID(data);
		if(this.ST_AccountID == null) return CM_IDEMPTY;
		if(this.ST_AccountID.trim() == "") return CM_IDEMPTY;
    CM_Log("i_Flag is:"+i_Flag);
    CM_Log("i_Count is:"+((i_Flag == CM_YES)?((this.I_Count != null)?new Integer(0 - this.I_Count.intValue()):null):this.I_Count));
    CM_Log("i_Count is:"+((i_Flag == CM_YES)?((this.F_Amount != null)?new Float(0 - this.F_Amount.floatValue()):null):this.F_Amount));
		String ST_Sql = "INSERT INTO RETAIL_TRAN (RETAIL_TRAN_SN,STOR_ID,CUST_ID," +
			"RETAIL_TRAN_COUNT,RETAIL_TRAN_AMOUNT,RETAIL_TRAN_TIME," +
	    	"RETAIL_TRAN_MARK,PERS_USERNAME,IF_DELETE) VALUES(";
   	ST_Sql = ST_Sql  + CM_setSQLString(this.ST_AccountID);
   	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_TransSitID);
   	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_CustomerID);
   	ST_Sql = ST_Sql + "," + CM_setSQLString(this.I_Count);
   	ST_Sql = ST_Sql + "," + CM_setSQLString((i_Flag == CM_YES)?((this.F_Amount != null)?new Float(0 - this.F_Amount.floatValue()):null):this.F_Amount);
   	ST_Sql = ST_Sql + ",TO_DATE('" + this.ST_Date + "','yyyy-mm-dd hh24:mi:ss')";
   	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Remark);
   	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_EmployeeID);
   	ST_Sql = ST_Sql + "," + CM_setSQLString(this.I_IsDelete);
   	ST_Sql = ST_Sql + ")";
		CM_Log(ST_Sql);
		if (data.DBExecute(ST_Sql) != CM_OK)
		{
			CM_Log(data.getDBError());
			return CM_ERROR;
		}
		else
			return CM_OK;
		//return CM_OK;
	}


	public int UpdateSelf(CMData data){
		if(this.ST_AccountID == null) return CM_IDEMPTY;
		if(this.ST_AccountID.trim() == "") return CM_IDEMPTY;

		String ST_Sql = "UPDATE RETAIL_TRAN ";
		ST_Sql = ST_Sql + "SET STOR_ID=" + 					CM_setSQLString(this.ST_TransSitID);
		ST_Sql = ST_Sql + ",CUST_ID=" + 						CM_setSQLString(this.ST_CustomerID);
		ST_Sql = ST_Sql + ",RETAIL_TRAN_COUNT=" + 	CM_setSQLString(this.I_Count);
		ST_Sql = ST_Sql + ",RETAIL_TRAN_AMOUNT=" + CM_setSQLString(this.F_Amount);
		ST_Sql = ST_Sql + ",RETAIL_TRAN_TIME=" + 		CM_setSQLString(this.ST_Date);
		ST_Sql = ST_Sql + ",RETAIL_TRAN_MARK=" + 		CM_setSQLString(this.ST_Remark);
		ST_Sql = ST_Sql + ",PERS_USERNAME=" + 			CM_setSQLString(this.ST_EmployeeID);
		ST_Sql = ST_Sql + ",IF_DELETE=" + 					CM_setSQLString(this.I_IsDelete);
		ST_Sql = ST_Sql + " WHERE RETAIL_TRAN_SN = " + CM_setSQLString(this.ST_AccountID);
	//	CM_Log(ST_Sql);
		if (data.DBExecute(ST_Sql) != CM_OK)
		{
			CM_Log(data.getDBError());
			return CM_ERROR;
		}
		else
			return CM_OK;

	}

	public int DeleteSelf(CMData data){
		if(this.ST_AccountID == null) return CM_IDEMPTY;
		if(this.ST_AccountID.trim() == "") return CM_IDEMPTY;

		String ST_Sql = "DELETE FROM ACCOUNT WHERE PERS_USERNAME = '";
		ST_Sql = ST_Sql + this.ST_AccountID + "'";

		if (data.DBExecute(ST_Sql) != CM_OK)
			return CM_ERROR;
		else
			return CM_OK;
	}

	public int DeleteSelf(CMData data, String ST_ID){
		this.ST_AccountID = ST_ID;
		return DeleteSelf(data);
	}
//=============================================================================
//Name:InsertAll(CMData data)
//		 UpdataAll(CMData data)
//		 *DeleteAll(CMData data,String ST_ID)
//Author:	Leon Shi
//Date:		2001-04-09
//Discribtion:DataBase Operation :Update Delete Insert for all data
//					include the son table such as :RETAIL_TRAN_PAY.....
//ReturnValue:CM_OK---------successful
//			CM_ERROR-----System ERROR
//==============================================================================
	public int InsertAll(CMData data)
	{
		//If the PrimeKey is Sequence Will change this Method to get PK first
		int i_return;

		//First:Insert Self
		i_return = this.InsertSelf(data);
		CM_Log("ireturn :" + i_return);
		if(i_return != CM_OK) return i_return;

		//Second:Insert Payment
		CM_Log("================Leon1================");
		i_return = this.InsertPayment(data);
		if(i_return != CM_OK) return i_return;
		CM_Log("================Leon2================");
		//Third:Insert Account Plan and the CommSet
		i_return = this.InsertAccountPlan(data);
		CM_Log("================Leon3================");
		if(i_return != CM_OK) return i_return;

		return CM_OK;

	}
	public int UpdateAll(CMData data)
	{
		int i_return;

		//Update Self
		i_return = this.UpdateSelf(data);
		if(i_return != CM_OK) return i_return;

		//Delete Son table
		i_return = this.DeleteSon(data);
		if(i_return != CM_OK) return i_return;

		//Insert Son table
				//Insert Payment
		i_return = this.InsertPayment(data);
		if(i_return != CM_OK) return i_return;

				//Insert Account Plan and the CommSet
		i_return = this.InsertAccountPlan(data);
		if(i_return != CM_OK) return i_return;

		return CM_OK;

	}

//=============================================================================
//Name:InsertPayment(CMData data)
//Author:	Leon Shi
//Date:		2001-04-09
//Discribtion:DataBase Operation :Update Delete Insert for all data
//					include the son table such as :RETAIL_TRAN_PAY.....
//ReturnValue:CM_OK---------successful
//			CM_ERROR-----System ERROR
//==============================================================================
	protected int InsertPayment(CMData data)
	{
		CM_Log("================Leon1.1.0================");
		Payment pay ;
		String ST_Sql;
		if(this.V_Payment == null ) return CM_OK;
		for(int i = 0;i < this.V_Payment.size();i++)
		{
			pay = new Payment();
			pay = (Payment) this.V_Payment.elementAt(i);
			CM_Log("================Leon1.1================");
			ST_Sql = "INSERT INTO RETAIL_TRAN_PAY (CURRENCY_CODE,PAY_TYPE_ID,RETAIL_TRAN_SN," +
							"RETAIL_PAY_SN,RETAIL_PAY_AMOUNT,RETAIL_PAY_DESC)" +
					" VALUES(" + CM_setSQLString(pay.ST_MoneyType) + "," +
					CM_setSQLString(pay.ST_PayType) 	 + "," +
					CM_setSQLString(this.ST_AccountID) + "," +
					new Integer(i + 1).toString() + "," +
					CM_setSQLString((i_Flag == CM_YES)?((pay.F_Money != null)?new Float(0 - pay.F_Money.floatValue()):null):pay.F_Money) + "," +
					CM_setSQLString(pay.ST_Remark) + ")";
			CM_Log("Account.InsertPayment:" + ST_Sql);
			CM_Log("================Leon1.2================");
			if (data.DBExecute(ST_Sql) != CM_OK)
			{
				CM_Log(data.getDBError());
				return CM_DBERROR;
			}
		}
		return CM_OK;
	}
//=============================================================================
//Name:InsertAccountPlan(CMData data)
//Author:	Leon Shi
//Date:		2001-04-09
//Discribtion:DataBase Operation :Update Delete Insert for all data
//					include the son table such as :RETAIL_TRAN_PAY.....
//ReturnValue:CM_OK---------successful
//			CM_ERROR-----System ERROR
//==============================================================================
	protected int InsertAccountPlan(CMData data)
	{
		AccountPlan accPlan;
		int i_return;
		String ST_Sql;
		for(int i = 0;i < this.V_AccountPlan.size();i++)
		{
			//Insert the table RETAIL_TRAN_DETAIL
			 CM_Log("i_Flag is:"+i_Flag);
			accPlan = new AccountPlan();
			accPlan = (AccountPlan) this.V_AccountPlan.elementAt(i);
			ST_Sql = "INSERT INTO RETAIL_TRAN_DETAIL (RETAIL_TRAN_SN,RETAIL_DET_GOODS_NUMS," +
					"RETAIL_DET_AMOUNT,SALE_PLAN_SN,RETAIL_DET_IF_PACK)" +
					"VALUES(" + CM_setSQLString(this.ST_AccountID) + "," +
					CM_setSQLString((i_Flag == CM_YES)?((accPlan.I_GoodCount != null)?new Integer(0 - accPlan.I_GoodCount.intValue()):null):accPlan.I_GoodCount) 	 + "," +
					CM_setSQLString((i_Flag == CM_YES)?((accPlan.F_Amount != null)?new Float(0 - accPlan.F_Amount.floatValue()):null):accPlan.F_Amount) + "," +
					CM_setSQLString(accPlan.ST_PlanID) + "," +
					CM_setSQLString(accPlan.I_IsBatch) + ")";
			CM_Log("Account.InsertAccountPlan" + ST_Sql);
			if (data.DBExecute(ST_Sql) != CM_OK)
			{
				CM_Log(data.getDBError());
				return CM_DBERROR;
			}
			//Add the CommSet
			i_return = this.InsertCommSet(data,accPlan);
			if(i_return != CM_OK) return i_return;
		}
		return CM_OK;

}
//=============================================================================
//Name:(CMData data,AccountPlan accPlan)
//Author:	Leon Shi
//Date:		2001-04-09
//Discribtion:DataBase Operation :Delete The son table:such as RETAIL_TRAN_PAY.....
//ReturnValue:CM_OK---------successful
//			CM_ERROR-----System ERROR
//==============================================================================
	protected int DeleteSon(CMData data)
	{
		String ST_Sql1 = "DELETE FROM ";
		String ST_Sql2 = " WHERE RETAIL_TRAN_SN=";
		ST_Sql2 += CM_setSQLString(this.ST_AccountID);
		String ST_Sql;

		//Delete Payment,table: RETAIL_TRAN_PAY
		ST_Sql = ST_Sql1 + "RETAIL_TRAN_PAY" +ST_Sql2;
		if (data.DBExecute(ST_Sql) != CM_OK)
		{
			CM_Log(data.getDBError());
			return CM_ERROR;
		}

		//Delete Trans Detail ,table:RETAIL_TRAN_DETAIL
		ST_Sql = ST_Sql1 + "RETAIL_TRAN_DETAIL" +ST_Sql2;
		if (data.DBExecute(ST_Sql) != CM_OK)
		{
			CM_Log(data.getDBError());
			return CM_ERROR;
		}
		//Delete Good's Detail, table:RETAIL_GOODS_DETAIL
		ST_Sql = ST_Sql1 + "RETAIL_GOODS_DETAIL" +ST_Sql2;
		if (data.DBExecute(ST_Sql) != CM_OK)
		{
			CM_Log(data.getDBError());
			return CM_ERROR;
		}
		return CM_OK;
	}

//=============================================================================
//Name:InsertCommSet(CMData data,AccountPlan accPlan)
//Author:	Leon Shi
//Date:		2001-04-09
//Discribtion:Insert CommSet 's Information to DataBase
//ReturnValue:CM_OK---------successful
//			CM_ERROR-----System ERROR
//==============================================================================
	protected int InsertCommSet(CMData data,AccountPlan accPlan)
	{
		//Insert CommOne
		CommOne comm1;
		String ST_Sql;
		String ST_Sql_First = "INSERT INTO RETAIL_GOODS_DETAIL (SALE_PLAN_SN,RETAIL_TRAN_SN,MODEL_CODE,";
		ST_Sql_First += "STORE_BATCH_CODE,GOODS_SN,RETAIL_GOODS_DET_SN,RETAIL_GOODS_DET_SUM," +
		"RETAIL_GOODS_DET_MONEY,RETAIL_GOODS_DET_COST_PRICE,EXCHANGE_PRICE )";
		ST_Sql_First += "VALUES(";
		int i_Count = 0;
		Float F_BasicPrice = new Float(0);//成本价
		Float F_ChangePrice = new Float(0);//退换货原价
		CM_Log("Leon InsertCommset1<<<>>><<>>>");
		for(int i = 0;i < accPlan.comm.VCommOne.size(); i++)
		{
			comm1 = new CommOne();
			comm1 = (CommOne)accPlan.comm.VCommOne.elementAt(i);
			i_Count++;
			String ST_CountString = "1";   //当退货或换货时数量要为负数
			
			CM_Log("ST_Data:" + comm1.ST_Data);
			CM_Log("Delete:" + this.I_IsDelete);
			
			if((comm1.ST_Data != null) && (comm1.ST_Data.equals(CM_SENDBACK_IN)))
			{ 
				ST_CountString = "-1" ;
				if(comm1.V_Data.elementAt(0) != null ) 
						F_ChangePrice = (Float)comm1.V_Data.elementAt(0);
			}
			else
				F_ChangePrice = new Float(0);
				
			
			
			
			CM_Log("ST_CountString is:" + ST_CountString);
			CM_Log("V_data count:" + comm1.V_Data.size());
			
			
		//	if(comm1.V_Data.elementAt(1) != null ) 
			F_BasicPrice = (Float)comm1.V_Data.elementAt(1);
			CM_Log("V_data 1:" + comm1.V_Data.elementAt(1));
			ST_Sql = ST_Sql_First + CM_setSQLString(accPlan.ST_PlanID) + "," +
							CM_setSQLString(this.ST_AccountID) + "," +
							CM_setSQLString(comm1.getModelCode()) + "," +
							"NULL" + "," +
							CM_setSQLString(comm1.getSerialNo()) + "," +
							CM_setSQLString(new Integer(i_Count))+"," +
							CM_setSQLString(((i_Flag == CM_YES)?new Integer(0 - new Integer(ST_CountString).intValue()):new Integer(ST_CountString)))+"," +
							CM_setSQLString((i_Flag == CM_YES)?((comm1.F_Data != null)?new Float(0 - comm1.F_Data.floatValue()):null):comm1.F_Data) + "," +
							CM_setSQLString(F_BasicPrice)	+ "," +
							CM_setSQLString(F_ChangePrice)	+
							")";
			CM_Log("Leon Commset|||||||||||||||||||||--1" + ST_Sql);
			if (data.DBExecute(ST_Sql) != CM_OK)
			{

				CM_Log(data.getDBError());
				return CM_DBERROR;
			}
		}
			//Insert CommTwo
		CommTwo comm2;
		CM_Log("Leon InsertCommset2<<<>>><<>>>");
		for(int i = 0;i < accPlan.comm.VCommTwo.size(); i++)
		{
			comm2 = new CommTwo();
			comm2 = (CommTwo)accPlan.comm.VCommTwo.elementAt(i);
			i_Count++;
			String ST_CountString =
							CM_setSQLString(new Integer(comm2.getCount()));   //当退货或换货时数量要为负数
			
			
			
			//if(comm2.ST_Data != null && ((comm2.ST_Data.equals(CM_SENDBACK_OUT) ||
			//				this.I_IsDelete.intValue() == CM_ACCOUNT_SENDBACK)))
			
		//	if(comm2.V_Data.elementAt(0) != null ) 
			//			F_ChangePrice = (Float)comm2.V_Data.elementAt(0);
			
			
			if((comm2.ST_Data != null) && (comm2.ST_Data.equals(CM_SENDBACK_IN)))
			{ 
				ST_CountString = "-" + ST_CountString ;
				if(comm2.V_Data.elementAt(0) != null ) 
						F_ChangePrice = (Float)comm2.V_Data.elementAt(0);
			}
			else
				F_ChangePrice = new Float(0);
			
			
			
			CM_Log("ST_CountString is:" + ST_CountString);
			
			if(comm2.V_Data.elementAt(1) != null ) 
						F_BasicPrice = (Float)comm2.V_Data.elementAt(1);
			ST_Sql =  ST_Sql_First + CM_setSQLString(accPlan.ST_PlanID) + "," +
								CM_setSQLString(this.ST_AccountID) + "," +
								CM_setSQLString(comm2.getModelCode()) + "," +
								CM_setSQLString(comm2.getBatchID()) + "," +
								"NULL" + "," +
								CM_setSQLString(new Integer(i_Count))+"," +
								CM_setSQLString(((i_Flag == CM_YES)?new Integer(0 - new Integer(ST_CountString).intValue()):new Integer(ST_CountString)))+"," +
								CM_setSQLString((i_Flag == CM_YES)?((comm2.F_Data != null)?new Float(0 - comm2.F_Data.floatValue()):null):comm2.F_Data) + "," +
								CM_setSQLString(F_BasicPrice)	+ "," +
								CM_setSQLString(F_ChangePrice)	+
								")";
			CM_Log("Leon Commset|||||||||||||||||||||--2" + ST_Sql);
			if (data.DBExecute(ST_Sql) != CM_OK)
			{
				CM_Log(data.getDBError());
				return CM_DBERROR;
			}
		}
			//Insert CommThree
		CommThr comm3;
		CM_Log("Leon InsertCommset3<<<>>><<>>>");
		for(int i = 0;i < accPlan.comm.VCommThr.size(); i++)
		{
			comm3 = new CommThr();
			comm3 = (CommThr)accPlan.comm.VCommThr.elementAt(i);
			i_Count++;
			String ST_CountString =
							CM_setSQLString(new Integer(comm3.getCount()));   //当退货或换货时数量要为负数
			
			
			
			
			
			//if(comm3.ST_Data != null && ((comm3.ST_Data.equals(CM_SENDBACK_OUT) ||
			//				this.I_IsDelete.intValue() == CM_ACCOUNT_SENDBACK)))
			
		//	if(comm3.V_Data.elementAt(0) != null ) 
			//			F_ChangePrice = (Float)comm3.V_Data.elementAt(0);
			
			
			if((comm3.ST_Data != null) && (comm3.ST_Data.equals(CM_SENDBACK_IN)))
			{ 
				ST_CountString = "-" + ST_CountString  ;
				if(comm3.V_Data.elementAt(0) != null ) 
						F_ChangePrice = (Float)comm3.V_Data.elementAt(0);
			}
			else
				F_ChangePrice = new Float(0);
				
				
				
				
				
				
			
			if(comm3.V_Data.elementAt(1) != null ) 
						F_BasicPrice = (Float)comm3.V_Data.elementAt(1);
			CM_Log("ST_CountString is:" + ST_CountString);
			ST_Sql =  ST_Sql_First + CM_setSQLString(accPlan.ST_PlanID) + "," +
								CM_setSQLString(this.ST_AccountID) + "," +
								CM_setSQLString(comm3.getModelCode()) + "," +
								"NULL" + "," +
								"NULL" + "," +
								CM_setSQLString(new Integer(i_Count))+"," +
								CM_setSQLString(((i_Flag == CM_YES)?new Integer(0 - new Integer(ST_CountString).intValue()):new Integer(ST_CountString)))+"," +
								CM_setSQLString((i_Flag == CM_YES)?((comm3.F_Data != null)?new Float(0 - comm3.F_Data.floatValue()):null):comm3.F_Data) + "," +
								CM_setSQLString(F_BasicPrice)	+ "," +
								CM_setSQLString(F_ChangePrice)	+
								")";
			CM_Log("Leon Commset|||||||||||||||||||||--3" + ST_Sql);
				if (data.DBExecute(ST_Sql) != CM_OK)
				{
					CM_Log(data.getDBError());
					return CM_DBERROR;
				}
			}
					//Insert CommService
		CommService comm4;
		CM_Log("Leon InsertCommset4<<<>>><<>>>");
		for(int i = 0;i < accPlan.comm.VCommService.size(); i++)
		{
			comm4 = new CommService();
			comm4 = (CommService)accPlan.comm.VCommService.elementAt(i);
			i_Count++;
			String ST_CountString =
							CM_setSQLString(new Integer(comm4.getCount()));   //当退货或换货时数量要为负数
			
			
			
			//if(comm4.ST_Data != null && ((comm4.ST_Data.equals(CM_SENDBACK_OUT) ||
			//				this.I_IsDelete.intValue() == CM_ACCOUNT_SENDBACK)))
			
		//	if(comm4.V_Data.elementAt(0) != null ) 
		//				F_ChangePrice = (Float)comm4.V_Data.elementAt(0);
			
			if((comm4.ST_Data != null) && (comm4.ST_Data.equals(CM_SENDBACK_IN)))
			{
				ST_CountString = "-" + ST_CountString ; 
				if(comm4.V_Data.elementAt(0) != null ) 
						F_ChangePrice = (Float)comm4.V_Data.elementAt(0);
			}
			else
				F_ChangePrice = new Float(0);
				
				
			
			
			
			
			
			
			
			CM_Log("ST_CountString is:" + ST_CountString);
			
			if(comm4.V_Data.elementAt(1) != null ) 
						F_BasicPrice = (Float)comm4.V_Data.elementAt(1);
			ST_Sql =  ST_Sql_First + CM_setSQLString(accPlan.ST_PlanID) + "," +
								CM_setSQLString(this.ST_AccountID) + "," +
								CM_setSQLString(comm4.getModelCode()) + "," +
								"NULL" + "," +
								"NULL" + "," +
								CM_setSQLString(new Integer(i_Count))+"," +
								CM_setSQLString(((i_Flag == CM_YES)?new Integer(0 - new Integer(ST_CountString).intValue()):new Integer(ST_CountString)))+"," +
								CM_setSQLString((i_Flag == CM_YES)?((comm4.F_Data != null)?new Float(0 - comm4.F_Data.floatValue()):null):comm4.F_Data) + "," +
								CM_setSQLString(F_BasicPrice)	+ "," +
								CM_setSQLString(F_ChangePrice)	+
								")";
			CM_Log("Leon Commset|||||||||||||||||||||--4" + ST_Sql);
				if (data.DBExecute(ST_Sql) != CM_OK)
				{
					CM_Log(data.getDBError());
					return CM_DBERROR;
				}

		}
		return CM_OK;
	}

//=============================================================================
//Name:getPaymentDetail(CMData data)
//Author:	Leon Shi
//Date:		2001-04-09
//Discribtion:Get all Payment information from the table:RETAIL_TRAN_PAY
//ReturnValue:CM_OK---------successful
//			CM_ERROR-----System ERROR
//==============================================================================
	protected int getPaymentDetail(CMData data)
	{
		if(this.ST_AccountID == null || this.ST_AccountID.trim() == "")
			return CM_IDEMPTY;

		String ST_Sql;
		String ST_Temp;
		ST_Sql = "SELECT CURRENCY_CODE,PAY_TYPE_ID," +
				"RETAIL_PAY_AMOUNT,RETAIL_PAY_DESC FROM RETAIL_TRAN_PAY WHERE " +
				"RETAIL_TRAN_SN ='" + this.ST_AccountID + "' ORDER BY RETAIL_PAY_SN";
		CM_Log("PaymentDetail:" + ST_Sql);
		Payment pay;
		ResultSet   resSet;
    try{
    	CM_Log("Payment here1");
	    resSet = data.DBSelect(ST_Sql);
	    if(resSet==null) return CM_ERROR;
	    this.V_Payment = new Vector();
	    if(resSet.next()){
				CM_Log("Payment here1");
				pay = new Payment();
				pay.ST_MoneyType 		= resSet.getString("CURRENCY_CODE");
				pay.ST_PayType		= resSet.getString("PAY_TYPE_ID");
				ST_Temp								= resSet.getString("RETAIL_PAY_AMOUNT");
				pay.F_Money = (ST_Temp != null) ? new Float(ST_Temp) : null;
				pay.ST_Remark					= resSet.getString("RETAIL_PAY_DESC");
				this.V_Payment.addElement(pay);
				CM_Log("Payment here2");
				CM_Log("Payment here3");
	  	}
	  	CM_Log("Payment Size:" + this.V_Payment.size());
		}
		catch (SQLException e)
		{
			//加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
			//CM_ERRORMSG = CM_GetMessage(ERROR_ID);
			return CM_ERROR;
		}

		return CM_OK;
	}
//=============================================================================
//Name:(CMData data)
//Author:	Leon Shi
//Date:		2001-04-09
//Discribtion:GetAccoutPlan Detail from the Database
//			include the Commudity's information
//ReturnValue:CM_OK---------successful
//			CM_ERROR-----System ERROR
//==============================================================================
	protected int getAccountPlanDetail(CMData data)
	{
   if(this.ST_AccountID == null || this.ST_AccountID.trim() == "")
			return CM_IDEMPTY;
		int i_return;
		String ST_Sql;
		String ST_Temp;
		ST_Sql = "SELECT RETAIL_DET_GOODS_NUMS,RETAIL_DET_AMOUNT,SALE_PLAN_SN,"+
      "RETAIL_DET_IF_PACK FROM RETAIL_TRAN_DETAIL WHERE RETAIL_TRAN_SN ='"
      + this.ST_AccountID + "' ORDER BY SALE_PLAN_SN";
    CM_Log("Account Plan:" + ST_Sql);
		AccountPlan accPlan;
//Get SalePlan 's Detail
		ResultSet   resSet;
    try{
	    resSet = data.DBSelect(ST_Sql);
	    if(resSet==null) return CM_ERROR;
	    this.V_AccountPlan= new Vector();
	    while(resSet.next()){
	    	CM_Log("AccountPlan1");
        accPlan = new AccountPlan();
				ST_Temp						= resSet.getString("RETAIL_DET_GOODS_NUMS");
				CM_Log("AccountPlan2");
				accPlan.I_GoodCount  = (ST_Temp != null) ? new Integer(ST_Temp) :null;
				CM_Log("AccountPlan3");
				ST_Temp						= resSet.getString("RETAIL_DET_AMOUNT");
				CM_Log("AccountPlan4");
				accPlan.F_Amount  = (ST_Temp != null) ? new Float(ST_Temp) :null;
				CM_Log("AccountPlan5");
				accPlan.ST_PlanID = resSet.getString("SALE_PLAN_SN");
				CM_Log("AccountPlan6");
				ST_Temp						= resSet.getString("RETAIL_DET_IF_PACK");
				accPlan.I_IsBatch = (ST_Temp != null) ? new Integer(ST_Temp) :null;
				CM_Log("AccountPlan7");
				this.V_AccountPlan.addElement(accPlan);
			}
		}
		catch (SQLException e)
		{
			//加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
			//CM_ERRORMSG = CM_GetMessage(ERROR_ID);
			CM_Log(e.toString());
			return CM_ERROR;

		}
//Get CommSet 's Detail
		Vector V_NewPlan = new Vector();
		CommSet comm_temp = new CommSet();
		for( int i= 0 ; i < this.V_AccountPlan.size(); i++)
		{
			accPlan = new AccountPlan();
			accPlan = (AccountPlan) this.V_AccountPlan.elementAt(i);
			comm_temp = new CommSet();
			comm_temp = this.getCommSet(data,accPlan.ST_PlanID);
			CM_Log("GoodPlan-->>8");
			if(comm_temp == null) return CM_SYSERROR;
			CM_Log("GoodPlan-->>9");
			accPlan.comm = comm_temp;
			////////////////////////////////////////////////////Larry.Qin 2001-06-15/////////
			accPlan.V_GoodsItem=this.getGoodsDetail(data,accPlan.ST_PlanID);
			/////////////////////////////////////////////////////////end/////////////////////
			CM_Log("GoodPlan-->>10");
			V_NewPlan.addElement(accPlan);

		}
		this.V_AccountPlan = V_NewPlan;
		CM_Log("GoodPlan-->>11");
		return CM_OK;

	}
//=============================================================================
//Name:getCommSet(CMData data,String ST_PlanID)
//Author:	Leon Shi
//Date:		2001-04-09
//Discribtion:DataBase Operation :Get CommSet Information from DataBase
//ReturnValue:not null---------successful
//			null-----System ERROR
//			从Commset中取出的值的定义：
//				F_Data----------交易价
//				V_Data.elementAt(0)-------换货退货成本
//				V_Data.elementAt(1)-------成本
//==============================================================================
	protected CommSet getCommSet(CMData data,String ST_PlanID)
	{
		if(this.ST_AccountID == null || this.ST_AccountID.trim() == "")
			return null;

		if(ST_PlanID == null || ST_PlanID.trim() == "")
			return null;

		String ST_Sql;
		ST_Sql = "SELECT MODEL_CODE,STORE_BATCH_CODE,GOODS_SN,RETAIL_GOODS_DET_SUM," +
			"RETAIL_GOODS_DET_MONEY,EXCHANGE_PRICE,RETAIL_GOODS_DET_COST_PRICE " +
			"FROM RETAIL_GOODS_DETAIL " +
			"WHERE SALE_PLAN_SN='" + ST_PlanID + "' AND "+
			"RETAIL_TRAN_SN='" + this.ST_AccountID + "' ORDER BY RETAIL_GOODS_DET_SN";
		CM_Log("GoodDetail-->>0");
		CM_Log("String:" + ST_Sql);
		CommSet comm = new CommSet();
		ResultSet   resSet;
		String ST_SN,ST_BatchCode,ST_ModelCode;
		Integer I_Count;
		Float F_CommAmount;
		String ST_Temp;
		int TYPE1 = 1, TYPE2 = 2,TYPE3 =3;
		Vector VModelType = new Vector();//商品类型的集合（Float）
		Vector VAmount = new Vector();//单价的集合（Float）
		Vector VCount = new Vector();//商品数量的集合
		Vector VBarCode = new Vector();//商品的BarCode集合，从数据库的取出的
																		//，如果是三类商品则要进行处理
		Vector VChangePrice = new Vector();//换货价
		Vector VCostPrice = new Vector();//成本价
		Float F_CostPrice,F_ChangePrice;
    try{
	    resSet = data.DBSelect(ST_Sql);
	    CM_Log("GoodDetail-->>1");
	    if(resSet==null) return null;
	    CM_Log("GoodDetail-->>2");
	   // this.V_Payment = new Vector();
	   	while(resSet.next()){
	    	CM_Log("GoodDetail-->>3");
	    	ST_ModelCode =  resSet.getString("MODEL_CODE");
	    	CM_Log("GoodDetail-->>4");
	    	ST_BatchCode =  resSet.getString("STORE_BATCH_CODE");
	    	CM_Log("GoodDetail-->>5");
	    	ST_SN				 =	resSet.getString("GOODS_SN");
	    	CM_Log("GoodDetail-->>6");
	    	ST_Temp			 =  resSet.getString("RETAIL_GOODS_DET_SUM");
	    	CM_Log("GoodDetail-->>7");
	    	I_Count			 = 	(ST_Temp != null) ? new Integer(ST_Temp) : null;
	    	ST_Temp			 =  resSet.getString("RETAIL_GOODS_DET_MONEY");
	   		CM_Log("GoodDetail-->>8");
	    	F_CommAmount		 = 	(ST_Temp != null) ? new Float(ST_Temp) : null;
	    	CM_Log("GoodDetail-->>9");
	    	ST_Temp			 =  resSet.getString("EXCHANGE_PRICE");
	    	F_ChangePrice	 = 	(ST_Temp != null) ? new Float(ST_Temp) : null;
	    	
	    	ST_Temp			 =  resSet.getString("RETAIL_GOODS_DET_COST_PRICE");
	    	F_CostPrice	 = 	(ST_Temp != null) ? new Float(ST_Temp) : null;
	    	
	    	//如果是一类或二类
				VAmount.addElement(F_CommAmount);
				VCostPrice.addElement(F_CostPrice);
				VChangePrice.addElement(F_ChangePrice);
				
				
	    	if(ST_SN != null && ST_SN.trim() != "")
	    	{
	    		CM_Log("GoodDetail-->>9");
	    	//	if(comm.AddinByBarCode(data,ST_SN,1,F_Amount)!= CM_OK)	return null;
	    		VBarCode.addElement(ST_SN);
	    		VModelType.addElement(new Integer(TYPE1));
	    		VCount.addElement(new Integer(1));
	    	}
	    	else
	    	{
	    		CM_Log("GoodDetail-->>11");
	    		if(ST_BatchCode != null && ST_BatchCode.trim() != "")
	    		{
	    			CM_Log("GoodDetail-->>12");
	    			VBarCode.addElement(ST_BatchCode);
	    			//modified by Larry.Qin in 2001-05-21
	    			//======================start===================
	    			//VCount.addElement(new Integer(TYPE2));
	    			//VModelType.addElement(I_Count);
	    			VCount.addElement(I_Count);
	    			VModelType.addElement(new Integer(TYPE2));
	    			//======================end======================
	    	 	}
	    		else
	    		{

	    				CM_Log("GoodDetail-->>14");
	    				VBarCode.addElement(ST_ModelCode);

	    				VCount.addElement(I_Count);
	    				VModelType.addElement(new Integer(TYPE3));
	    				CM_Log("GoodDetail-->>16");
	    		}
	    	}

	  	}//End if
		}//End Try
		catch (SQLException e)
		{
			CM_Log(e.toString());
			return null;
		}

		//Add in to a CommSet
		for(int i = 0;i < VBarCode.size(); i++)
		{
			String ST_BarCode = (String) VBarCode.elementAt(i);
			Float F_This = (Float) VAmount.elementAt(i);
			Integer I_This = (Integer) VCount.elementAt(i);
			Integer I_ModelType = (Integer)VModelType.elementAt(i);
			if(I_ModelType.intValue() == 3)
			{
				//如果是三类商品则要从Model表中打出它的外码
				ST_BarCode = this.getOutCode(data,ST_BarCode);
				if(ST_BarCode == null ) return null;
			}


			if(I_This == null)
			{

				return null;
			}
			Vector V_Data = new Vector();
			
			V_Data.addElement(VChangePrice.elementAt(i));
			V_Data.addElement(VCostPrice.elementAt(i));
			if(comm.AddinByBarCode(data,ST_BarCode,I_This.intValue(),
								F_This,"",V_Data)!= CM_OK)	{
				CM_Log("AddInError");
				return null;
			}
		}
		CM_Log("GoodDetail-->>17");
		return comm;
	}
//=============================================================================
//Name:getAccountID(CMData data)
//Author:	Leon Shi
//Date:		2001-04-09
//Discribtion:Get Account ID from the database's sequrance
//ReturnValue:String---------successful
//			null-----System ERROR
//==============================================================================
	protected String getAccountID(CMData data)
	{
		String ST_Sql = "SELECT SEQ_TRAN_RETAIL.NEXTVAL A FROM DUAL";

		ResultSet   resSet;
		String 			ST_Return = null;
    try{
	    resSet = data.DBSelect(ST_Sql);
	    if(resSet==null) return null;
	    if(resSet.next()){
				ST_Return = resSet.getString("A");
			}
		}
		catch (SQLException e)
		{
			//加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
			//CM_ERRORMSG = CM_GetMessage(ERROR_ID);
			return null;
		}
		return ST_Return;

	}

	protected String getSystemDateTime(CMData data)
	{
		String ST_Sql = "SELECT TO_CHAR(SYSDATE,'yyyy-mm-dd hh24:mi:ss') A FROM DUAL";

		ResultSet   resSet;
		String 			ST_Return = null;
    try{
	    resSet = data.DBSelect(ST_Sql);
	    if(resSet==null) return null;
	    if(resSet.next()){
				ST_Return = resSet.getString("A");
			}
		}
		catch (SQLException e)
		{
			//加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
			//CM_ERRORMSG = CM_GetMessage(ERROR_ID);
			return null;
		}
		return ST_Return;

	}
//=============================================================================
//Name:getOutCode(CMData data)
//Author:	Leon Shi
//Date:		2001-04-09
//Discribtion:从Model表中取得商品的外部条码
//ReturnValue:String---------successful
//			null-----System ERROR
//==============================================================================
	protected String getOutCode(CMData data,String ST_ModelCode)
	{
		String ST_Sql = "SELECT MODEL_OUT_CODE FROM MODEL WHERE MODEL_CODE = " +
					CM_setSQLString(ST_ModelCode);
		CM_Log("ST_sql.getOutCode:" + ST_Sql);
		ResultSet resSet;
		try{
			resSet = data.DBSelect(ST_Sql);
			if(resSet.next())
			{
				return resSet.getString("MODEL_OUT_CODE");
			}

		}
		catch(SQLException e)
		{
			return null;
		}

		return null;

	}
//=============================================================================
//Name:getAccountComm()
//Author:	Leon Shi
//Date:		2001-04-09
//Discribtion:从Model表中取得商品的外部条码
//ReturnValue:Vector of AccountComm
//			null-----System ERROR
//==============================================================================
	public Vector getAccountComm()
	{
		Vector VResult = new Vector();
		CM_Log("Account.getAccountComm=====1=======");
		AccountComm accComm;
		for(int i = 0;i < this.V_AccountPlan.size(); i++)
		{
		//Search erey AccountPlan
			CM_Log("Account.getAccountComm=====2=======");
			AccountPlan accPlan = new AccountPlan();
			accPlan = (AccountPlan)this.V_AccountPlan.elementAt(i);
			CommSet comm = new CommSet();
			comm = accPlan.comm;


			//Get VCommOne's Information
			for(int j = 0;j < comm.VCommOne.size(); j++)
			{
				CM_Log("Account.getAccountComm=====3=======");
				accComm = new AccountComm();
				CommOne comm1 = new CommOne();
				comm1 = (CommOne)comm.VCommOne.elementAt(j);
				accComm.ST_ModelName = comm1.getModelName();
				accComm.ST_PlanID = accPlan.ST_PlanID;
				accComm.i_Count = 1;
				accComm.ST_OutCode = comm1.getSerialNo();
				if(comm1.F_Data != null)
						accComm.f_Price = comm1.F_Data.floatValue();
				else
						accComm.f_Price = 0;
				accComm.f_Amount = accComm.i_Count * accComm.f_Price;
				VResult.addElement(accComm);
			}

			//Get VCommTwo's Information
			for(int j = 0;j < comm.VCommTwo.size(); j++)
			{
				CM_Log("Account.getAccountComm=====4=======");
				accComm = new AccountComm();
				CommTwo comm2 = new CommTwo();
				comm2 = (CommTwo)comm.VCommTwo.elementAt(j);
				accComm.ST_ModelName = comm2.getModelName();
				accComm.ST_PlanID = accPlan.ST_PlanID;
				accComm.i_Count = comm2.getCount();
				accComm.ST_OutCode = comm2.getBatchID();
				if(comm2.F_Data != null)
						accComm.f_Price = comm2.F_Data.floatValue();
				else
						accComm.f_Price = 0;
				accComm.f_Amount = accComm.i_Count * accComm.f_Price;
				VResult.addElement(accComm);
			}
			//Get VCommThr's Information
			for(int j = 0;j < comm.VCommThr.size(); j++)
			{
				CM_Log("Account.getAccountComm=====5=======");
				accComm = new AccountComm();
				CommThr comm3 = new CommThr();
				comm3 = (CommThr)comm.VCommThr.elementAt(j);
				accComm.ST_ModelName = comm3.getModelName();
				accComm.ST_PlanID = accPlan.ST_PlanID;
				accComm.i_Count = comm3.getCount();
				accComm.ST_OutCode = comm3.getBarCode();
				if(comm3.F_Data != null)
						accComm.f_Price = comm3.F_Data.floatValue();
				else
						accComm.f_Price = 0;
				accComm.f_Amount = accComm.i_Count * accComm.f_Price;
				VResult.addElement(accComm);
			}
			for(int j = 0;j < comm.VCommService.size(); j++)
			{
				CM_Log("Account.getAccountComm=====6=======");
				accComm = new AccountComm();
				CommService comm4 = new CommService();
				comm4 = (CommService)comm.VCommService.elementAt(j);
				accComm.ST_ModelName = comm4.getModelName();
				accComm.ST_PlanID = accPlan.ST_PlanID;
				accComm.i_Count = comm4.getCount();
				accComm.ST_OutCode = comm4.getBarCode();
				if(comm4.F_Data != null)
						accComm.f_Price = comm4.F_Data.floatValue();
				else
						accComm.f_Price = 0;
				accComm.f_Amount = accComm.i_Count * accComm.f_Price;
				VResult.addElement(accComm);
			}


		}//End for i
		CM_Log("Account.getAccountComm=====11=======");
		return VResult;


	}
//=============================================================================
//Name:updatePayment(CMData data,Vector V_Payment,int i_IsStatue)
//Author:	Leon Shi
//Date:		2001-04-09
//Discribtion:从Model表中取得商品的外部条码
//InputValue:
//				i_IsStatue:交易单的状态。
//ReturnValue:CM_OK---------success
//						other-----System ERROR
//==============================================================================
	public int updatePayment(CMData data,Vector V_InputPayment,int i_IsStatue)
	{
		String ST_Sql;
		//Step1:Delete Son
		ST_Sql = "DELETE FROM RETAIL_TRAN_PAY WHERE RETAIL_TRAN_SN= " +
				CM_setSQLString(this.ST_AccountID);
		if(data.DBExecute(ST_Sql) != CM_OK) return CM_DBERROR;
		//Step2:Insert Payment
		this.V_Payment = V_InputPayment;
		if(this.InsertPayment(data) != CM_OK) return CM_INSERTERROR;

		//Step3:Update Account
		ST_Sql = "UPDATE RETAIL_TRAN SET IF_DELETE= " +
						i_IsStatue +
						" WHERE RETAIL_TRAN_SN =" + CM_setSQLString(this.ST_AccountID);
		if(data.DBExecute(ST_Sql) != CM_OK) return CM_UPDATEERROR;
		this.I_IsDelete = new Integer(i_IsStatue);
		return CM_OK;
	}
	public int updatePayment(CMData data,Vector V_Payment,int i_IsStatue,String ST_InputID)
	{
		this.ST_AccountID = ST_InputID;
		return updatePayment(data,V_Payment,i_IsStatue);
	}
	
	//Add in by Larry.Qin 2001-06-15
	protected Vector getGoodsDetail(CMData data,String ST_PlanID)
	{
		if(this.ST_AccountID == null || this.ST_AccountID.trim() == "")
			return null;
      Vector V_Goods = new Vector();
		if(ST_PlanID == null || ST_PlanID.trim() == "")
			return null;
		GoodsDetail GD_Detail;
		String ST_Sql;
		ST_Sql = "SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,RETAIL_GOODS_DETAIL.STORE_BATCH_CODE,RETAIL_GOODS_DETAIL.GOODS_SN,RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM," +
			"RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_COST_PRICE ,MODEL.MODEL_NAME" +
			" FROM RETAIL_GOODS_DETAIL,MODEL " +
			"WHERE RETAIL_GOODS_DETAIL.MODEL_CODE = MODEL.MODEL_CODE AND RETAIL_GOODS_DETAIL.SALE_PLAN_SN='" + ST_PlanID + "' AND "+
			"RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN='" + this.ST_AccountID + "' ORDER BY RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SN";
		CM_Log("GoodDetail-->>0");
		CM_Log("String:" + ST_Sql);
		CommSet comm = new CommSet();
		ResultSet   resSet;
		String ST_SN,ST_BatchCode,ST_ModelCode;
		Integer I_Count;
		Float F_CommAmount;
		String ST_Temp;
		int TYPE1 = 1, TYPE2 = 2,TYPE3 =3;
		Vector VModelType = new Vector();//商品类型的集合（Float）
		Vector VAmount = new Vector();//单价的集合（Float）
		Vector VCount = new Vector();//商品数量的集合
		Vector VBarCode = new Vector();//商品的BarCode集合，从数据库的取出的
																		//，如果是三类商品则要进行处理
		Vector VChangePrice = new Vector();//换货价
		Vector VCostPrice = new Vector();//成本价
		Float F_CostPrice,F_ChangePrice;
    try{
	    resSet = data.DBSelect(ST_Sql);
	    CM_Log("GoodDetail-->>1");
	    if(resSet==null) return null;
	    CM_Log("GoodDetail-->>2");
	   // this.V_Payment = new Vector();
	   	while(resSet.next()){
	   		GD_Detail = new GoodsDetail();
	   		GD_Detail.ST_ModelName = resSet.getString("MODEL_NAME");
	    	CM_Log("GoodDetail-->>3");
	    	ST_ModelCode =  resSet.getString("MODEL_CODE");
	    	GD_Detail.ST_ModelCode = ST_ModelCode;
	    	CM_Log("GoodDetail-->>4");
	    	ST_BatchCode =  resSet.getString("STORE_BATCH_CODE");
	    	GD_Detail.ST_BatchCode = ST_BatchCode;
	    	CM_Log("GoodDetail-->>5");
	    	ST_SN				 =	resSet.getString("GOODS_SN");
	    	GD_Detail.ST_GoodsSn = ST_SN;
	    	CM_Log("GoodDetail-->>6");
	    	GD_Detail.ST_DetSum		 =  resSet.getString("RETAIL_GOODS_DET_SUM");
	    	CM_Log("GoodDetail-->>7");
	    	GD_Detail.ST_DetMoney			 =  resSet.getString("RETAIL_GOODS_DET_MONEY");
	   		CM_Log("GoodDetail-->>8");
	    	GD_Detail.ST_ExchangedPrice			 =  resSet.getString("EXCHANGE_PRICE");
	    	GD_Detail.ST_CostPrice 			 =  resSet.getString("RETAIL_GOODS_DET_COST_PRICE");
	    	//把销售商品明细压到矢量表中
	    	V_GoodsDetail.addElement(GD_Detail);
	    	V_Goods.addElement(GD_Detail);
	    }
	    return V_GoodsDetail;
	  }catch(SQLException e){
	  	return null;
	  }
	}

}
