/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : Sale_Plan_Goods.class  						                                   */
/*      Parent Class    : CmcbusObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a SALE_PLAN_GOODS class extends from CmcbusObj*/
/*      Fields          : 			                          								                   */
/*      Methods         :    																	                   				     */
/*                       Insert(CMData data)																				         */
/*                       Update(CMData data)					 															         */
/*                       Delete(CMData data)																				         */
/*                       Delete(CMData data,String ST_ID)														         */
/*                       Valid()																										         */
/*      Creator         : WanZhong                                                          */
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
package cm.ebms.cmc.cmcbusobj;
import  cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.*;
import cm.*;
import cm.ebms.*;
import java.util.*;

public class Sale_Plan_Goods extends CMCBusObj{
	public String	Sale_Plan_Sn;
	public String	Sale_Plan_Goods_Sn;
	public String	Code_One;
	public String	Code_Two;
	public String	Code_Three;
	public String	Code_Four;
	public String	Code_Five;
	public String	Code_Six;	
	public String	Code_Seven;	
	public String	ModelCode;
	public String	Code_Unit_Price;	
	public String	Model_Name;
	/**
    Name             : Insert
    Function         : Process the Insert SQL Statement
    Parameter        : CMData
    Return           : Integer;      success return CM_OK, 
                       failed return others;
    Author           : WanZhong
    Last Update Date : 20001-3-16 
    */
  public void setModel_Name(String ST_Input){
		this.Model_Name=ST_Input;
	}
	public String getModel_Name(){
		return this.Model_Name;
	}
	public void setModelCode(String ST_Input){
		this.ModelCode=ST_Input;
	}
	public String getModelCode(){
		return this.ModelCode;
	}
	public void setSale_Plan_Sn(String ST_Input){
		this.Sale_Plan_Sn=ST_Input;
	}
	public String getSale_Plan_Sn(){
		return this.Sale_Plan_Sn;
	}
	public void setSale_Plan_Goods_Sn(String ST_Input){
		this.Sale_Plan_Goods_Sn=ST_Input;
	}
	public String getSale_Plan_Goods_Sn(){
		return this.Sale_Plan_Goods_Sn;
	}
	public void setCode_One(String ST_Input){
		this.Code_One=ST_Input;
	}
	public String getCode_One(){
		return this.Code_One;
	}
	public void setCode_Two(String ST_Input){
		this.Code_Two=ST_Input;
	}
	public String getCode_Two(){
		return this.Code_Two;
	}
	public void setCode_Three(String ST_Input){
		this.Code_Three=ST_Input;
	}
	public String getCode_Three(){
		return this.Code_Three;
	}
	public void setCode_Four(String ST_Input){
		this.Code_Four=ST_Input;
	}
	public String getCode_Four(){
		return this.Code_Four;
	}
	public void setCode_Five(String ST_Input){
		this.Code_Five=ST_Input;
	}
	public String getCode_Five(){
		return this.Code_Five;
	}
	public void setCode_Six(String ST_Input){
		this.Code_Six=ST_Input;
	}
	public String getCode_Six(){
		return this.Code_Six;
	}
	public void setCode_Seven(String ST_Input){
		this.Code_Seven=ST_Input;
	}
	public String getCode_Seven(){
		return this.Code_Seven;
	}
	public void setCode_Unit_Price(String ST_Input){
		this.Code_Unit_Price=ST_Input;
	}
	public String getCode_Unit_Price(){
		return this.Code_Unit_Price;
	}
	/**
    Name             : Insert
    Function         : Process the Update SQL Statement
    Parameter        : CMData
    Return           : Integer;      success return DB_OK, failed return others;
    Author           : WanZhong
    Last Update Date : 20001-3-16 16:00
    */
	public int Insert(CMData data){
		return CM_OK;
	}
	
	/**
    Name             : Update
    Function         : Process the Update SQL Statement
    Parameter        : CMData
    Return           : Integer;      success return DB_OK, failed return others;
    Author           : WanZhong
    Last Update Date : 20001-3-16 16:00
    */
	public int Update(CMData data){
		return DB_OK;
	}
	
	/**
    Name             : Delete
    Function         : Process the Delete SQL Statement
    Parameter        : CMData
    Return           : Integer;      success return CM_OK, 
                       failed return others;
    Author           : Wanzhong
    Last Update Date : 20001-3-16 16:00
    */
	public int Delete(CMData data){
		return CM_OK;
	}
	
	/**
    Name             : Valid
    Function         : Process the Class Validate
    Parameter        : CMData
    								 : ST_ID
    Return           : boolean;      success return CM_OK, 
                       failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
    
    public int Delete(CMData data,String ST_ID){
		return CM_OK;
	}
	
	/**
    Name             : Valid
    Function         : Process the Class Validate
    Parameter        : null
    Return           : boolean      success return CM_OK, 
                       failed return false;
    Author           : Wanzhong
    Last Update Date : 20001-3-16 16:00
    */
    
	public int Valid(){
		return CM_OK;
	}
}
