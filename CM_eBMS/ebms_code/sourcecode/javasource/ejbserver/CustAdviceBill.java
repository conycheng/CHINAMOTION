/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : CustAdviceBill.class  			                                       */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a CustAdviceBill class extends from BillObj						     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     */
/*                       Insert(CMData data)										  									         */
/*                       Update(CMData data)										  									         */
/*                       Delete(CMData data)										  									         */
/*                       Delete(CMData data,String I_ID)																		 */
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

package cm.ebms.cmc.cmcbusobj.billobj;
import  cm.ebms.cmc.cmcbusobj.*;
import cm.*;
import java.util.*;
import java.sql.*;
import java.io.*;

public class CustAdviceBill extends BillObj implements java.io.Serializable {
	
	private String	ST_CustID;			//客户编号
	private Integer	I_ID;						//投诉单号
	private String	ST_Address;			//客户地址
	private String	ST_Productid;		//投诉商品
	private String	ST_Person;			//投诉人员
	private String	ST_Type;				//商品规格
	private String	ST_Reason;			//投诉细目
	private String	ST_Handler;			//处理人员
	private Integer	I_Flag;					//处理标志
	private String	ST_Remark;			//处理细目
	private String	ST_AppealDate;	//投诉日期
	private String	ST_DealDate;		//处理日期
	private String 	ST_CustName;		//客户姓名
	private String	ST_DeptName;		//投诉部门名称
	private String 	ST_Temp;
	//private Employee	Type	


	
	//set and get ST_DeptName method
	public void setDeptName(String DeptName){
		ST_DeptName=DeptName;
	}
	
	
	public String getDeptName(){
		return ST_DeptName;
	}
	
	//set and get ST_CustName method
	public void setCustName(String CustName){
		ST_CustName=CustName;
	}
	
	
	public String getCustName(){
		return ST_CustName;
	}
	//set and get ST_CustID method
	public void setCustID(String CustID){
		ST_CustID=CustID;
	}
	
	
	public String getCustID(){
		return ST_CustID;
	}

	
	//set and get I_ID method	
	public void setID(Integer ID){
		I_ID=ID;
	}
	
	
	public Integer getID(){
		return I_ID;
	}
	
	
	
	////set and get ST_Address method
	public void setAddress(String Address){
		ST_Address=Address;
	}
	
	
	public String getAddress(){
		return ST_Address;
	}
	
	
	
	
	//set and get ST_Productid method
	public void setProductid(String Productid){
		ST_Productid=Productid;
	}
	
	
	public String getProductid(){
		return ST_Productid;
	}
	
	//set and get ST_Person method
	public void setPerson(String Person){
		ST_Person=Person;
	}
	
	
	public String getPerson(){
		return ST_Person;
	}
	
	//set and get ST_Type method
	public void setType(String Type){
		ST_Type=Type;
	}
	
	
	public String getType(){
		return ST_Type;
	}
	
	//set and get ST_Reason method
	public void setReason(String Reason){
		ST_Reason=Reason;
	}
	
	
	public String getReason(){
		return ST_Reason;
	}
	
	
	//set and get ST_Handler method
	public void setHandler(String Handlerd){
		ST_Handler=Handlerd;
	}
	
	
	public String getHandler(){
		return ST_Handler;
	}
	
	
	//set and get ST_WholeSaleQty method
	public void setFlag(Integer Flag){
		I_Flag=Flag;
	}
	
	
	public Integer getFlag(){
		return I_Flag;
	}
	
	
	//set and get ST_Remark method
	public void setRemark(String Remark){
		ST_Remark=Remark;
	}
	
	
	public String getRemark(){
		return ST_Remark;
	}
	
	
	//set and get ST_AppealDate method
	public void setAppealDate(String AppealDate){
		ST_AppealDate=AppealDate;
	}
	
	
	public String getAppealDate(){
		return ST_AppealDate;
	}
	
	
	//set and get ST_DealDate method
	public void setDealDate(String DealDate){
		ST_DealDate=DealDate;
	}
	
	
	public String getDealDate(){
		return ST_DealDate;
	}
	
	
	
	/*//set and get Customer_Customer method
	public void setCustomer( Customer	customer){
		Customer_Customer=customer;
	}
	
	
	public Customer getCustomer(){
		return Customer_Customer;
	}
	
	//set and get Comm_Communacate method
	public void setCommunacation(Communacation	comm_communacate){
		Comm_Communacate=comm_communacate;
	}
	
	
	public Communacation getCommunacation(){
		return Comm_Communacate;
	}
	*/
/**
    Name             : Insert
    Function         : Process the Insert SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int Insert(CMData data){
		String ST_Sql="INSERT INTO CUST_APPEAL (CUST_ID,CUST_APPEAL_SN,CUST_APPEAL_DATE,CUST_APPEAL_DEAL_DATE,CUST_APPEAL_IF_DEAL,CUST_APPEAL_CONTENT,CUST_APPEAL_ACCUSED,"+      
									"CUST_APPEAL_LABEL,CUST_APPEAL_MODELTYPE,CUST_APPEAL_NAME,CUST_APPEAL_ADDRESS,CUST_APPEAL_DEPARTMENT) VALUES ("+    
									CM_setSQLString(ST_CustID)+","+
									//CM_setSQLString(I_ID)+","+
									"SEQ_CUST_APPEAL.NEXTVAL"+","+
									CM_setSQLStringDate(ST_AppealDate)+","+
									CM_setSQLStringDate(ST_DealDate)+","+
									CM_setSQLString(I_Flag)+","+
									CM_setSQLString(ST_Reason)+","+
									CM_setSQLString(ST_Person)+" ,"+
									CM_setSQLString(ST_Productid)+" ,"+
									CM_setSQLString(ST_Type)+" ,"+
									CM_setSQLString(ST_CustName)+" ,"+
									CM_setSQLString(ST_Address)+","+
									CM_setSQLString(ST_DeptName)+" )";
		CM_Log(ST_Sql);
		if(data.DBExecute(ST_Sql) == CM_OK){
			return CM_OK;
		}else{
			return CM_ERROR;
		}
		
		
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
		CM_Log("I_Flag:"+I_Flag);
		CM_Log("ST_Handler:"+ST_Handler);
		CM_Log("ST_Remark:"+ST_Remark);
		CM_Log("I_ID:"+I_ID);
		
		String ST_Sql="UPDATE CUST_APPEAL SET"+
									" CUST_APPEAL_DEAL_DATE=sysdate,"+
									" CUST_APPEAL_IF_DEAL="+CM_setSQLString(I_Flag)+","+
									" CUST_APPEAL_DEALMAN="+CM_setSQLString(ST_Handler)+","+
									" CUST_APPEAL_DEALMEAN="+CM_setSQLString(ST_Remark)+
									" WHERE CUST_APPEAL_SN="+CM_setSQLString(I_ID);
			CM_Log(ST_Sql);
		if(data.DBExecute(ST_Sql) == CM_OK){
			CM_Log("process ok!");
			return CM_OK;
		}else{
		CM_Log("process Error!");
			return CM_ERROR;
		}
		
		
	}
	
	/**
    Name             : Delete
    Function         : Process the Delete SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	/*public int Delete(CMData data){
		return DB_OK;
	}*/
	
	
	/**
    Name             : Valid
    Function         : Process the Class Validate
    Parameter        : CMData
    								 : I_ID
    Return           : boolean;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
    
    public int Delete(CMData data,Integer I_ID){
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
	
	
	public int getDetail(CMData data,String ST_Input){
		ST_CustID= ST_Input;
		return getDetail(data);
	}
	
	
	
	public int getDetail(CMData data){
		ResultSet resSet;
		String ST_Sql="SELECT CUST_ID,CUST_APPEAL_SN,CUST_APPEAL_DATE,CUST_APPEAL_DEAL_DATE,CUST_APPEAL_IF_DEAL,CUST_APPEAL_CONTENT,CUST_APPEAL_ACCUSED,CUST_APPEAL_MARK,IF_DELETE,CUST_APPEAL_LABEL,CUST_APPEAL_MODELTYPE,CUST_APPEAL_DEALMAN,CUST_APPEAL_DEALMEAN,CUST_APPEAL_NAME,CUST_APPEAL_ADDRESS "+           
                  " WHERE CUST_APPEAL_SN = "+CM_setSQLString(I_ID);
		try{
			resSet = data.DBSelect(ST_Sql);
			if(resSet == null ){
				return CM_ERROR;
			}else{
				while(resSet.next()){
					ST_CustID      = resSet.getString("CUST_ID");       
					I_ID        = new Integer(resSet.getString("CUST_APPEAL_SN"));	                      
					ST_Person    = resSet.getString("CUST_APPEAL_ACCUSED");
					ST_Reason    = resSet.getString("CUST_APPEAL_CONTENT");
					ST_AppealDate= resSet.getString("CUST_APPEAL_DATE"); 
					ST_DealDate  = resSet.getString("CUST_APPEAL_DEAL_DATE"); 
					ST_Temp =   resSet.getString("CUST_APPEAL_IF_DEAL");
					I_Flag      = (ST_Temp !=null)?new Integer(ST_Temp):null;
					ST_Remark    = resSet.getString("CUST_APPEAL_DEALMEAN");
				}
			}
		}catch(SQLException e){
			return CM_ERROR;
		}
		return CM_OK;
	}
	
	public int qrySelect(CMData data,String ST_Input){
		ResultSet resSet;
		String ST_Sql="CUST_ID, CUST_APPEAL_SN,CUST_APPEAL_DATE,CUST_APPEAL_DEAL_DATE,CUST_APPEAL_IF_DEAL"+
									"CUST_APPEAL_CONTENT,CUST_APPEAL_ACCUSED,CUST_APPEAL_MARK FROM CUST_APPEAL WHERE "+
									ST_Input;
		try{
			resSet = data.DBSelect(ST_Sql);
			if(resSet == null ){
				return CM_ERROR;
			}else{
				while(resSet.next()){
					ST_CustID      = resSet.getString("CUST_ID");       
					I_ID        = new Integer(resSet.getString("CUST_APPEAL_SN"));	                      
					ST_Person    = resSet.getString("CUST_APPEAL_ACCUSED");
					ST_Reason    = resSet.getString("CUST_APPEAL_CONTENT");
					ST_AppealDate= resSet.getString("CUST_APPEAL_DATE"); 
					ST_DealDate  = resSet.getString("CUST_APPEAL_DEAL_DATE");   
					ST_Temp =   resSet.getString("CUST_APPEAL_IF_DEAL");
					I_Flag      = (ST_Temp !=null)?new Integer(ST_Temp):null;
					ST_Remark    = resSet.getString("CUST_APPEAL_MARK");
				}
			}
		}catch(SQLException e){
			return CM_ERROR;
		}
		return CM_OK;
	}
	
	
	
	public int Delete(CMData data){
		CM_Log("to this");
	  if(this.I_ID == null) return CM_IDEMPTY;
		//if(this.I_ID.trim() == "") return CM_IDEMPTY;
		String ST_Sql = "UPDATE CUST_APPEAL SET IF_DELETE  = "+CM_YES+ 
            " WHERE CUST_APPEAL_SN="+CM_setSQLString(this.I_ID);
    CM_Log(ST_Sql);
    if (data.DBExecute(ST_Sql) != CM_OK)    return CM_ERROR;
    return CM_OK;
	}
	
	
}
