/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : SER_TRAN.class  			                           			             */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a SER_TRAN class extends from BillObj										     */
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

public class SER_TRAN extends BillObj{
	
	private String ST_Acc_sertran_id;//	商品零售交易单编号
	private String ST_Operator_id;	//商品零售交易操作员
	private String ST_Tran_time;		//商品零售交易时间
	private String ST_Tran_site;		//商品零售交易地点



	
	//set and get ST_Acc_sertran_id method
	public void setAcc_sertran_id(String Acc_sertran_id){
		ST_Acc_sertran_id=Acc_sertran_id;
	}
	
	
	public String getAcc_sertran_id(){
		return ST_Acc_sertran_id;
	}

	
	//set and get ST_Operator_id method	
	public void setOperator_id(String Operator_id){
		ST_Operator_id=Operator_id;
	}
	
	
	public String getOperator_id(){
		return ST_Operator_id;
	}
	
	
	
	////set and get ST_Tran_time method
	public void setTran_time(String Tran_time){
		ST_Tran_time=Tran_time;
	}
	
	
	public String getTran_time(){
		return ST_Tran_time;
	}
	
	
	
	
	//set and get ST_Tran_site method
	public void setTran_site(String Tran_site){
		ST_Tran_site=Tran_site;
	}
	
	
	public String getTran_site(){
		return ST_Tran_site;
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
