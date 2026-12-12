/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : SendBackDetail.class  			                                     */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a SendBackDetail class extends from BillObj(退厂单明细)   */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     */
/*                       Insert(CMData data)										  									         */
/*                       Update(CMData data)										  									         */
/*                       Delete(CMData data)										  									         */
/*                       Delete(CMData data,String ST_ID)										  						   */
/*                       Valid()																  									         */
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

package cm.ebms.cmc.cmcbusobj.billdetail;
import  cm.ebms.cmc.cmcbusobj.*;
import cm.*;

public class SendBackDetail extends BillObj{
	
	private String	ST_Billid;      //退厂单号；
	private String	ST_BarCode;     //三码合一
	private String	ST_ModelCode;	  //品类号
	private String	ST_ModelName;	  //品类名称
	private String	ST_ModelUnit;   //单位
	private	String	ST_Batid;       //批次号
	private Integer I_Serial;	      //退厂商品细目 
	private Long 	  L_Qty;	        //数量
	private String 	ST_Goodsid;     //商品外码
	private String	ST_Remark;	    //备注

	//set and get ST_BarCode method
	public void setBarCode(String BarCode){
		ST_BarCode=BarCode;
	}
	public String getBarCode(){
		return ST_BarCode;
	}	


	//set and get ST_Billid method
	public void setModelUnit(String ModelUnit){
		ST_ModelUnit=ModelUnit;
	}
	public String getModelUnit(){
		return ST_ModelUnit;
	}	
	//set and get ST_Billid method
	public void setBillid(String Billid){
		ST_Billid=Billid;
	}
	public String getBillid(){
		return ST_Billid;
	}

	//set and get ST_ModelName method
	public void setModelName(String ModelName){
		ST_ModelName=ModelName;
	}
	public String getModelName(){
		return ST_ModelName;
	}
	
	//set and get L_Qty method	
	public void setQty(Long Qty){
		L_Qty=Qty;
	}
	public Long getQty(){
		return L_Qty;
	}
	

	//set and get ST_Goodsid method	
	public void setGoodsid(String Goodsid){
		ST_Goodsid=Goodsid;
	}
	public String getGoodsid(){
		return ST_Goodsid;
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
	public void setSerial(Integer Serial){
		I_Serial=Serial;
	}
	public Integer getSerial(){
		return I_Serial;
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
	public int Insert(CMData data){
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
		return DB_OK;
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
