/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : Role_Rights.class  						                                   */
/*      Parent Class    : CmcbusObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a Role_Rights class extends from CmcbusObj*/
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
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.customer.*;
import cm.*;
import cm.ebms.*;
import java.sql.*;

public class Role_Rights extends CMCBusObj{
	private String	Role_ID;
	private String	Sale_Plan_Sn;
	private String	Role_Name;
	
	public void setRole_Name(String ST_Input){
		this.Role_Name=ST_Input;
	}
	public String getRole_Name(){
		return this.Role_Name;
	}
	public void setRole_ID(String ST_Input){
		this.Role_ID=ST_Input;
	}
	public String getRole_ID(){
		return this.Role_ID;
	}
	public void setSale_Plan_Sn(String ST_Input){
		this.Sale_Plan_Sn=ST_Input;
	}
	public String getSale_Plan_Sn(){
		return this.Sale_Plan_Sn;
	}
	/**
    Name             : Insert
    Function         : Process the Insert SQL Statement
    Parameter        : CMData
    Return           : Integer;      success return CM_OK, 
                       failed return others;
    Author           : WanZhong
    Last Update Date : 20001-3-16 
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
