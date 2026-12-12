/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : IncrDecrBillDetail.class  			                                   */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a IncrDecrBillDetail class extends from BillObj					     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																	                   				     */
/*                       Insert(CMData data)																				         */
/*                       Update(CMData data)					 															         */
/*                       Delete(CMData data)																				         */
/*                       Delete(CMData data,String ST_ID)														         */
/*                       Valid()																										         */
/*      Creator         : Qinjunjun                                                          */
/*      Create Date     : 2001-03-23                                                         */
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

package cm.ebms.cmc.cmcbusobj.billdetail;
import  cm.ebms.cmc.cmcbusobj.*;
import cm.*;
import java.util.*;

public class IncrDecrBillDetail extends BillObj{
	
	private String	ST_Recordnum;		//损益记录号
	private Integer	ST_Productid;	//损益商品序列号
	private String	ST_Batchcode; 	//批次码
	private String	ST_Productcode;	//品类编码
	private String	ST_ModelName;	 //品类名称
	private String	ST_Goodsn;	//商品内码
//	private Integer	I_Quantity;	//商品数量
	private Long	L_Quantity;	//商品数量
	private String	ST_Remarks;	//备注
	private String 	ST_ModelUnit; //单位
	private String 	ST_ModelType; //类型
	
	private String	ST_BarCode; 	//三码合一前台用
	
	private Vector V_CommoditySet = new Vector();	//商品集

//
	public void setModelType(String ModelType)
	{
		this.ST_ModelType = ModelType;
	}
	public String getModelType()
	{	
		return this.ST_ModelType;
	}

	public void setBarCode(String InpBarCode)
	{
		this.ST_BarCode = InpBarCode;
	}
	public String getBarCode()
	{	
		return this.ST_BarCode;
	}

	
	public void setModelUnit(String ST_Input)
	{
		this.ST_ModelUnit = ST_Input;
	}
	public String getModelUnit()
	{	
		return this.ST_ModelUnit;
	}
	
	//private int			i_Quantity;	//商品数量
	//private String	ST_Reason	;//损益原因

	//set and get V_CommoditySet method	
	public void setCommoditySet(Vector CommoditySet){
		V_CommoditySet=CommoditySet;
	}
	public Vector getCommoditySet(){
		return V_CommoditySet;
	}
	//set and get ST_Recordnum method	
	public void setRecordnum(String ST_Id){
		ST_Recordnum=ST_Id;
	}
	public String getRecordnum(){
		return ST_Recordnum;
	}
	
	//set and get ST_Productid method	
	public void setProductid(Integer ST_Id){
		ST_Productid=ST_Id;
	}
	public Integer getProductid(){
		return ST_Productid;
	}
	
	//set and get ST_Batchcode method	
	public void setBatchcode(String ST_Id){
		ST_Batchcode=ST_Id;
	}
	public String getBatchcode(){
		return ST_Batchcode;
	}
	
	//set and get ST_Productcode method	
	public void setProductcode(String ST_Id){
		ST_Productcode=ST_Id;
	}
	public String getProductcode(){
		return ST_Productcode;
	}
	
	public void setModelName(String ModelName){
		ST_ModelName=ModelName;
	}
	public String getModelName(){
		return ST_ModelName;
	}
	
	//set and get ST_Goodsn method	
	public void setGoodsn(String ST_Id){
		ST_Goodsn=ST_Id;
	}
	public String getGoodsn(){
		return ST_Goodsn;
	}
	
	//set and get L_Quantity method	
	public void setQuantity(Long Quantity){
		L_Quantity=Quantity;
	}
	public Long getQuantity(){
		return L_Quantity;
	}
	
	//set and get ST_Remarks method	
	public void setRemarks(String ST_Id){
		ST_Remarks=ST_Id;
	}
	public String getRemarks(){
		return ST_Remarks;
	}
		
/**
    Name             : Insert
    Function         : Process the Insert SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 2001-03-23 11:40
    */
	public int Insert(CMData data){
			if(this.ST_Recordnum== null) return CM_IDEMPTY;
		if(this.ST_Recordnum.trim() == "") return CM_IDEMPTY;
		 
		String ST_Sql = "INSERT INTO LOST_DET(SN,LOST_DET_SN,STORE_BATCH_CODE,MODEL_CODE,GOODS_SN,LOST_GOODS_SUM,LOST_DET_DESC) VALUES(";
    	ST_Sql = ST_Sql  + CM_setSQLString(this.ST_Recordnum);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Productid);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Batchcode);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Productcode);    	
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Goodsn);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.L_Quantity);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Remarks);
    	ST_Sql = ST_Sql + ")";
		if (data.DBExecute(ST_Sql) != DB_OK)
			return DB_ERROR;
		else
			return DB_OK;
	}
	
	
	/**
    Name             : Update
    Function         : Process the Update SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 2001-03-23 11:40
    */
	public int Update(CMData data){
		if(this.ST_Recordnum == null) return CM_IDEMPTY;
		if(this.ST_Recordnum.trim() == "") return CM_IDEMPTY;
		 
		String ST_Sql = "UPDATE LOST_DET ";
		ST_Sql = "SET SN=" + CM_setSQLString(this.ST_Recordnum);
		ST_Sql = ",SET LOST_DET_SN=" + CM_setSQLString(this.ST_Productid);
		ST_Sql = ",SET STORE_BATCH_CODE=" + CM_setSQLString(this.ST_Batchcode);
		ST_Sql = ",SET MODEL_CODE=" + CM_setSQLString(this.ST_Productcode);
		ST_Sql = ",SET GOODS_SN=" + CM_setSQLString(this.ST_Goodsn);
		ST_Sql = ",SET LOST_GOODS_SUM=" + CM_setSQLString(this.L_Quantity);
		ST_Sql = ",SET LOST_DET_DESC=" + CM_setSQLString(this.ST_Remarks);
		ST_Sql = " WHERE SN = '" + CM_setSQLString(this.ST_Recordnum)+ "'";
		if (data.DBExecute(ST_Sql) != DB_OK)
			return DB_ERROR;
		else
			return DB_OK;
	}

	/**
    Name             : Delete
    Function         : Process the Delete SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 2001-03-23 11:40
    */
	public int Delete(CMData data){
		if(this.ST_Recordnum== null) return CM_IDEMPTY;
		if(this.ST_Recordnum.trim() == "") return CM_IDEMPTY;
		 
		String ST_Sql = "DELETE FROM LOST_DET WHERE SN = '";
		ST_Sql = ST_Sql + this.ST_Recordnum + "'";
	
		if (data.DBExecute(ST_Sql) != DB_OK)
			return DB_ERROR;
		else
			return DB_OK;
	}
	
	
	/**
    Name             : Delete
    Function         : Process the Delete SQL Statement
    Parameter        : CMData
    									 ST_ID
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 2001-03-23 11:40
    */
    
    public int Delete(CMData data,String ST_ID){
    	this.ST_Recordnum=ST_ID;
			return Delete(data);
	}
	
	
	/**
    Name             : Valid
    Function         : Process the Class Validate
    Parameter        : null
    Return           : boolean      success return CHECK_PASS, failed return false;
    Author           : Qinjunjun
    Last Update Date : 2001-03-23 11:40
    */
    
	public boolean Valid(){
		return CHECK_PASS;
	}
}
