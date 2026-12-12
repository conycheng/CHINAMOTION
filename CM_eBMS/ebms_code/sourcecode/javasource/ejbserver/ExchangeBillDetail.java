/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : ExchangeBillDetail.class  		                                     */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a WholeSaleDetail class extends from BillObj						     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     */
/*                       Insert(CMData data)																				         */
/*                       Update(CMData data)					 															         */
/*                       Delete(CMData data)																				         */
/*                       Delete(CMData data,String ST_ID)														         */
/*                       Valid()																										         */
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

package cm.ebms.cmc.cmcbusobj.billdetail;
import  cm.ebms.cmc.cmcbusobj.*;
import cm.*;
import java.sql.*;
import java.util.*;
public class ExchangeBillDetail extends BillObj{
	
	public String	ST_ID;	//调拨单号；
	public String	ST_ModelCode;	//品类编码
	public String	ST_ModelName;	//品类名称
	public String  ST_ModelUnit;
	public	String	ST_Serial;	//细目序号
	public String 	ST_Batid;	//批次码；
	public Vector	V_CommoditySet = new Vector();	//商品集
	public String	ST_Locationin;	//调入地点
	//public Float		F_Amount;	//数量
	public Long    L_Qty;      //数量
	public String	ST_Unit;	//单位
	public String	ST_Model;	//名称及型号
	public String	ST_Makesheet;	//制表人
	public String	ST_Remark;//备注
	public Vector	V_CommOne =new Vector();//一类商品明细
	public String	ST_CommCode;      //一类商品内码；
	private String	ST_BarCode;     //三码合一
	
	
	//set and get ST_BarCode method
	public void setBarCode(String BarCode){
		ST_BarCode=BarCode;
	}
	public String getBarCode(){
		return ST_BarCode;
	}	

	public void setModelName(String ST_Input)
	{
		this.ST_ModelName = ST_Input;
	}
	public String getModelName()
	{
		return this.ST_ModelName;
	}
	
	public void setModelUnit(String ST_Input)
	{
		this.ST_ModelUnit = ST_Input;
	}
	public String getModelUnit()
	{
		return ST_ModelUnit;
	}

	//set and get ST_CommCode method
	public void setCommCode(String CommCode){
		ST_CommCode=CommCode;
	}
	public String getCommCode(){
		return ST_CommCode;
	}
	
	//set and get ST_ID method
	public void setID(String ID){
		ST_ID=ID;
	}
	
	
	public String getID(){
		return ST_ID;
	}


//set and get ST_ModelCode method
	public void setModelCode(String ModelCode){
		ST_ModelCode=ModelCode;
	}
	
	
	public String getModelCode(){
		return ST_ModelCode;
	}
	
	
	//set and get ST_Batid method
	public void setBatid(String Batid){
		ST_Batid=Batid;
	}
	
	
	public String getBatid(){
		return ST_Batid;
	}
	
	
	//set and get ST_Serial method
	public void setSerial(String Serial){
		ST_Serial=Serial;
	}
	
	
	public String getSerial(){
		return ST_Serial;
	}

	
	//set and get ST_Locationin method
	public void setLocationin(String Locationin){
		ST_Locationin=Locationin;
	}
	
	
	public String getLocationin(){
		return ST_Locationin;
	}
	
	
	//set and get V_CommoditySet method	
	public void setCommoditySet(Vector CommoditySet){
		V_CommoditySet=CommoditySet;
	}
	public Vector getCommoditySet(){
		return V_CommoditySet;
	}

	//set and get V_CommOne method	
	public void setCommOne(Vector CommOne){
		V_CommOne=CommOne;
	}
	public Vector getCommOne(){
		return V_CommOne;
	}

	////set and get ST_Qty method
	public void setQty(Long Qty){
		L_Qty=Qty;
	}
	
	
	public Long getQty(){
		return L_Qty;
	}
	
	
	
	
	//set and get ST_SalePlan method
	public void setUnit(String Unit){
		ST_Unit=Unit;
	}
	
	
	public String getUnit(){
		return ST_Unit;
	}
	
	//set and get D_Model method
	public void setModel(String Model){
		ST_Model=Model;
	}
	
	
	public String getModel(){
		return ST_Model;
	}
	
	//set and get ST_Makesheet method
	public void setMakesheet(String Makesheet){
		ST_Makesheet=Makesheet;
	}
	
	
	public String getMakesheet(){
		return ST_Makesheet;
	}
	
	//set and get ST_Remark method
	public void setRemark(String Remark){
		ST_Remark=Remark;
	}
	
	
	public String getRemark(){
		return ST_Remark;
	}
	
	
	
/**
    Name             : Insert
    Function         : Process the Insert SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int Insert(CMData data,Integer I_Serial){
		String ST_SQLIns="INSERT INTO DISTRIBUTE_DETAIL (DIST_NO,DIST_DET_SN,MODEL_CODE,STORE_BATCH_CODE,DIST_DET_SUM) VALUES("+
		CM_setSQLString(ST_ID)+","+					CM_setSQLString(I_Serial)+","+
		CM_setSQLString(ST_ModelCode)+","+			CM_setSQLString(ST_Batid)+","+
		CM_setSQLString(L_Qty)+")";
		CM_Log("ST_SQLIns:"+ST_SQLIns);
		if(data.DBExecute(ST_SQLIns) == DB_OK){
			for(int i=0;i<V_CommoditySet.size();i++){
				String ST_Comm = (String)V_CommoditySet.elementAt(i);
				ST_SQLIns="INSERT INTO DISTRIBUTE_GOODS_DET (GOODS_SN,DIST_NO,DIST_DET_SN) VALUES ("+
				CM_setSQLString(ST_Comm)+","+CM_setSQLString(ST_ID)+","+CM_setSQLString(I_Serial)+")";
				CM_Log("ST_SQLIns:"+i+"=="+ST_SQLIns);
				if(data.DBExecute(ST_SQLIns) == DB_ERROR){
					return DB_ERROR;
				}
				/*
				ST_SQLIns="UPDATE GOODS_FIRST SET STOR_ID="+CM_setSQLString(ST_Locationin)+" WHERE GOODS_SN="+CM_setSQLString(ST_Comm);
				CM_Log("ST_SQLIns:"+i+"=="+ST_SQLIns);
				if(data.DBExecute(ST_SQLIns) == DB_ERROR){
					return DB_ERROR;
				}
				*/
			}
		}else{
			return DB_ERROR;
		}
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
		String ST_SQLDel="DELETE FROM DISTRIBUTE WHERE DIST_DET_SN="+CM_setSQLString(this.ST_Serial);
    	if(data.DBExecute(ST_SQLDel) == DB_OK){
    		ST_SQLDel="DELETE FROM DISTRIBUTE_GOODS_DET WHER DIST_DET_SN="+CM_setSQLString(this.ST_Serial);
    		if(data.DBExecute(ST_SQLDel) == DB_OK){
    			return DB_OK;
    		}else{
    			return DB_ERROR;
    		}	
    	}else{
    		return DB_ERROR;
    	}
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
    
    public int Delete(CMData data,String ST_Input){
    	this.ST_ID=ST_Input;
    	if(Delete(data) == DB_OK){
    		return DB_OK;
    	}else{
    		return DB_ERROR;
    	}
    	
    	
    	
			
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
	
	
		/**
    Name             : Valid
    Function         : Process the Class Validate
    Parameter        : null
    Return           : boolean      success return CHECK_PASS, failed return false;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
    //wy
	//public int getAllDetail(CMData data,String ST_Billid,String ST_SerialNo){
	public int getAllDetail(CMData data,String ST_Billid){	
		this.ST_ID=ST_Billid;
		//this.ST_Serial=ST_SerialNo;
		//String ST_SQLSelect="SELECT DIST_NO,DIST_DET_SN,MODEL_CODE,STORE_BATCH_CODE,DIST_DET_SUM FROM DISTRIBUTE_DETAIL"+
		//										" WHERE DIST_NO="+this.ST_ID+" AND DIST_DET_CN="+ST_Serial;
		String ST_SQLSelect="SELECT DIST_NO,DIST_DET_SN,DISTRIBUTE_DETAIL.MODEL_CODE,STORE_BATCH_CODE,"+
				"DIST_DET_SUM,MODEL.MODEL_NAME,MODEL.MODEL_UNIT FROM DISTRIBUTE_DETAIL,MODEL"+
				" WHERE DISTRIBUTE_DETAIL.MODEL_CODE=MODEL.MODEL_CODE "+
				"AND DIST_NO="+CM_setSQLString(this.ST_ID);
		CM_Log("getAllDetail:"+ST_SQLSelect);
		try{
			ResultSet resSet=data.DBSelect(ST_SQLSelect);
			if(resSet == null)
				return DB_ERROR;
			while(resSet.next()){
					this.ST_ID=resSet.getString("DIST_NO");
					this.ST_Serial=resSet.getString("DIST_DET_SN");
					this.ST_ModelCode=resSet.getString("MODEL_CODE");
					this.ST_Batid=resSet.getString("STORE_BATCH_CODE");
					this.L_Qty=new Long(resSet.getString("DIST_DET_SUM"));
					
					this.ST_ModelName = resSet.getString("MODEL_NAME");
					this.ST_ModelUnit = resSet.getString("MODEL_UNIT");
					
					ST_SQLSelect="SELECT GOODS_SN FROM DISTRIBUTE_GOODS_DET  WHERE DIST_NO='"+this.ST_ID+"' AND DIST_DET_SN="+this.ST_Serial;
					CM_Log("getAllDetail--01:"+ST_SQLSelect);
					resSet=data.DBSelect(ST_SQLSelect);
					if(resSet == null ){
						return DB_ERROR;
					}else{
						while(resSet.next()){
							CM_Log("GOODS_SN="+resSet.getString("GOODS_SN"));
							V_CommOne.addElement(resSet.getString("GOODS_SN"));
						}
					}
				}	
				
			
		}catch(SQLException e){
			return DB_ERROR;
		}
		return DB_OK;
		
	}
	
/**
 Name             : Valid
 Function         : Process the Class Validate
 Parameter        : null
 Return           : int
 										CM_OK----------Successful
 										CM_DBERROR-----unSuccessful
 Author           : Leon Shi
 Last Update Date : 20001-4-25 
 */
	public int getSelfDetail(CMData data)
	{
		String ST_Sql;
		ResultSet resSet;
		ST_Sql="SELECT GOODS_SN FROM DISTRIBUTE_GOODS_DET  WHERE DIST_NO="
			+ CM_setSQLString(this.ST_ID) +" AND DIST_DET_SN=" + this.ST_Serial;
		CM_Log("======Begin SelectDetail======");
		CM_Log(ST_Sql);
		try
		{
			CM_Log("======SelectDetail1======");
			resSet=data.DBSelect(ST_Sql);
			if(resSet == null )	return DB_ERROR;
			CM_Log("======SelectDetail2======");
			while(resSet.next())
				V_CommOne.addElement(resSet.getString("GOODS_SN"));
			CM_Log("======SelectDetail3======");
		}
		catch(SQLException e)
		{
			return CM_DBERROR;
		}					
		return CM_OK;
	
	}
	
 
	    
}
