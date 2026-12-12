/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : MaintainBilll.class   			                                       */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a basic class of Bill Obj																     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     */
/*                       Insert(CMData data)																				         */
/*                       Update(CMData data)					 															         */
/*                       Delete(CMData data)																				         */
/*                       Delete(CMData data,String ST_ID)														         */
/*                       Valid()																										         */
/*                                																									         */
/*      Creator         : Qinjunjun                                                          */
/*      Create Date     : 2001-03-16                                                         */
/*      Last Update     :  				                                                           */
/*      Programming Language    : Java                                                       */
/*      compiler        : JDK1.3					          															           */
/*      Version         : 1.0                                                                */
/*      Package         : 		                     					                                 */
/*      Remarks         :                                                                    */
/*                                                                                           */
/*      Modification History                                                                 */
/*              Programmer    Date      Amendments                                           */
/*              																			                                       */
/*                                 																						               */
/*                                																									         */
/*                                																						               */
/*              .....                                                                        */
/*      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.                              */
/*********************************************************************************************/



package cm.ebms.cmc.cmcbusobj.billobj;
import  cm.ebms.cmc.cmcbusobj.*;
import cm.*;
public class MaintainBill extends BillObj{
	
	private String	ST_Maintainsn;		//维修养护单号
	private String	ST_Modelcode;			//品类编码
	private String	ST_BarCode;				//商品外码
	private String	ST_Goodssn;				//商品序号
	private String	ST_PayType;				//付款类型
	private String	ST_CurrencyType;	//币种类型
	private String	ST_CustId;				//客户编号
	private String	ST_MaintainReason;//维修原因
	private String	ST_MaintainType;	//维修类型
	private Float		F_BudGet;					//维修预算	
	private Float		F_Bail;						//维修保证金	
	private Integer I_MaintainStatus;	//维修状态
	private Float		F_MaintainFare;		//维修费用	
	private String	ST_Remark;				//维修备注
	///////////////////////////////////为前台显示使用
	private String ST_GoodsName;			//商品名称
	private String ST_CustName;				//客户名称
	//Customer	Customer_Customer	
	//Communacation	Comm_Communacate	
	
	//set and get ST_Billid method
	public void setMaintainsn(String Maintainsn){
		ST_Maintainsn=Maintainsn;
			}	
	public String getMaintainsn(){
		return ST_Maintainsn;
	}

	
	//set and get ST_Productid method	
	public void setModelcode(String Modelcode){
		ST_Modelcode=Modelcode;
	}
	public String getModelcode(){
		return ST_Modelcode;
	}
	
	
	////set and get ST_BarCode method
	public void setBarCode(String BarCode){
		ST_BarCode=BarCode;
	}	
	public String getBarCode(){
		return ST_BarCode;
	}
	
	
	////set and get ST_Reasontype method
	public void setGoodssn(String Goodssn){
		ST_Goodssn=Goodssn;
	}	
	public String getGoodssn(){
		return ST_Goodssn;
	}
	
	
	////set and get ST_Reasontype method
	public void setPayType(String PayType){
		ST_PayType=PayType;
	}	
	public String getPayType(){
		return ST_PayType;
	}
	
	
	
	////set and get ST_Reasontype method
	public void setCurrencyType(String CurrencyType){
		ST_CurrencyType=CurrencyType;
	}	
	public String getCurrencyType(){
		return ST_CurrencyType;
	}
	
	
	
	////set and get ST_Reasontype method
	public void setCustId(String CustId){
		ST_CustId=CustId;
	}	
	public String getCustId(){
		return ST_CustId;
	}
	
	
	
	////set and get ST_Reasontype method
	public void setMaintainReason(String MaintainReason){
		ST_MaintainReason=MaintainReason;
	}	
	public String getMaintainReason(){
		return ST_MaintainReason;
	}
	
	
	
	////set and get ST_Reasontype method
	public void setMaintainType(String MaintainType){
		ST_MaintainType=MaintainType;
	}	
	public String getMaintainType(){
		return ST_MaintainType;
	}
	
	
	
	////set and get ST_Reasontype method
	public void setBudGet(Float BudGet){
		F_BudGet=BudGet;
	}	
	public Float getBudGet(){
		return F_BudGet;
	}
	
	
	
	////set and get ST_Reasontype method
	public void setBail(Float Bail){
		F_Bail=Bail;
	}	
	public Float getBail(){
		return F_Bail;
	}
	
	
	
	////set and get ST_Reasontype method
	public void setMaintainStatus(Integer MaintainStatus){
		I_MaintainStatus=MaintainStatus;
	}	
	public Integer getMaintainStatus(){
		return I_MaintainStatus;
	}
	
	
	
	////set and get ST_Reasontype method
	public void setMaintainFare(Float MaintainFare){
		F_MaintainFare=MaintainFare;
	}	
	public Float getMaintainFare(){
		return F_MaintainFare;
	}
	
	
	////set and get ST_Reasontype method
	public void setRemark(String Remark){
		ST_Remark=Remark;
	}	
	public String getRemark(){
		return ST_Remark;
	}
	
	////set and get ST_Reasontype method
	public void setGoodsName(String GoodsName){
		ST_GoodsName=GoodsName;
	}	
	public String getGoodsName(){
		return ST_GoodsName;
	}
	
	////set and get ST_Reasontype method
	public void setCustName(String CustName){
		ST_CustName=CustName;
	}	
	public String getCustName(){
		return ST_CustName;
	}
	
/**
    Name             : Insert
    Function         : Process the Insert SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int Insert(CMData data){
		if(this.ST_Maintainsn== null) return CM_IDEMPTY;
		if(this.ST_Maintainsn.trim() == "") return CM_IDEMPTY;
		 
		
		String ST_Sql = "INSERT INTO MAINTAIN_REC (MAINTAIN_SN,MODEL_CODE,GOODS_SN,PAY_TYPE_ID,CURRENCY_CODE,"+
		" CUST_ID,MAINTAIN_REASON,MAINTAIN_TYPE,MAINTAIN_ESTIMATE,MAINTAIN_MONEY_G,MAINTAIN_STATUS,MAINTAIN_FARE,MAINTAIN_MARK ) VALUES("+
    	CM_setSQLString(this.ST_Maintainsn)			+ "," +
    	CM_setSQLString(this.ST_Modelcode) 			+ "," +
    	CM_setSQLString(this.ST_BarCode)   			+ "," +
    	CM_setSQLString(this.ST_PayType)   			+ "," +
    	CM_setSQLString(this.ST_CurrencyType)   + "," +
    	CM_setSQLString(this.ST_CustId)  				+ "," +
    	CM_setSQLString(this.ST_MaintainReason) + "," +
    	CM_setSQLString(this.ST_MaintainType)   + "," +
    	CM_setSQLString(this.F_BudGet)   				+ "," +
    	CM_setSQLString(this.F_Bail)   					+ "," +
    	CM_setSQLString(this.I_MaintainStatus)  + "," +
    	CM_setSQLString(this.F_MaintainFare)   	+ "," +
    	CM_setSQLString(this.ST_Remark)   			+
    	")";
    	
			


    	 
    	CM_Log(ST_Sql);
		if (data.DBExecute(ST_Sql) != DB_OK)
			return DB_ERROR;
		return DB_OK;
	}
	
	
	/**
    Name             : Update
    Function         : Process the Update SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int Update(CMData data){
		if(this.ST_Maintainsn == null) return CM_IDEMPTY;
		if(this.ST_Maintainsn.trim() == "") return CM_IDEMPTY;
		 
		String ST_Sql = "UPDATE MAINTAIN_REC SET "+
		" MAINTAIN_SN="				+ CM_setSQLString(this.ST_Maintainsn)			+ "," + 
		" MODEL_CODE=" 				+ CM_setSQLString(this.ST_Modelcode) 			+ "," + 
		" GOODS_SN="   				+ CM_setSQLString(this.ST_BarCode)   			+ "," + 
		" PAY_TYPE_ID="				+ CM_setSQLString(this.ST_PayType)   			+ "," + 
		" CURRENCY_CODE="			+ CM_setSQLString(this.ST_CurrencyType)   + "," + 
		" CUST_ID="						+ CM_setSQLString(this.ST_CustId)  				+ "," + 
		" MAINTAIN_REASON="		+ CM_setSQLString(this.ST_MaintainReason) + "," + 
		" MAINTAIN_TYPE="			+ CM_setSQLString(this.ST_MaintainType)   + "," + 
		"	MAINTAIN_ESTIMATE="	+ CM_setSQLString(this.F_BudGet)   				+ "," + 
		" MAINTAIN_MONEY_G="	+ CM_setSQLString(this.F_Bail)   					+ "," + 
		"	MAINTAIN_STATUS="		+ CM_setSQLString(this.I_MaintainStatus)  + "," + 
		" MAINTAIN_FARE="			+ CM_setSQLString(this.F_MaintainFare)   	+ "," + 
		" MAINTAIN_MARK="			+ CM_setSQLString(this.ST_Remark)   			+ 
		" WHERE MAINTAIN_SN=" + CM_setSQLString(this.ST_Maintainsn);       
		CM_Log(ST_Sql);                                                        
		//ST_Sql = ST_Sql + "'";
		if (data.DBExecute(ST_Sql) != DB_OK)
			return DB_ERROR;
		return DB_OK;
	}
	
	/**
    Name             : Delete
    Function         : Process the Delete SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int Delete(CMData data){
		if(this.ST_Maintainsn == null) return CM_IDEMPTY;
		if(this.ST_Maintainsn.trim() == "") return CM_IDEMPTY;
		String ST_Sql = "DELETE FROM MAINTAIN_REC WHERE MAINTAIN_SN = '";
		ST_Sql = ST_Sql + this.ST_Maintainsn + "'";	
		CM_Log(ST_Sql);
		if (data.DBExecute(ST_Sql) != DB_OK)
			return DB_ERROR;
		return DB_OK;
	}
	
	
	/**
    Name             : Valid
    Function         : Process the Class Validate
    Parameter        : CMData
    								 : ST_ID
    Return           : boolean;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
    
    public int Delete(CMData data,String ST_ID){
    this.ST_Maintainsn = ST_ID;
		return Delete(data);
	}
	
	
	/**
    Name             : Valid
    Function         : Process the Class Validate
    Parameter        : null
    Return           : boolean      success return CHECK_PASS, failed return false;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
    
	public boolean Valid(){
		return CHECK_PASS;
	}
}
