/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : Invoice.class  			                                   			     */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a Invoice class extends from BillObj									     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     */
/*                       Insert(CMData data)																				         */
/*                       Update(CMData data)					 															         */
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
/*      Programmer    Date      Amendments                                           */
/*              																			                                       */
/*                                 																						               */
/*                                																									         */
/*                                																						               */
/*              .....                                                                        */
/*      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.                              */
/*********************************************************************************************/

package cm.ebms.cmc.cmcbusobj.billobj;
import  cm.ebms.cmc.cmcbusobj.partner.*;
import  cm.ebms.cmc.cmcbusobj.*;
import  cm.*;
import  java.util.*;
import  java.sql.*;

public class Invoice extends BillObj{
	
	private String	ST_Invoice_type;	//发票类型
	private String	ST_Invoice_no;	  //发票号
	private Long		L_Retail_tran_no;	//商品交易编号
	private Integer	I_If_delete;	    //发票状态，-1为作废，0为未使用，1为已经使用
	private String  ST_Tran_site;     //发票使用交易点
	private String	ST_Print_user;	  //发票使用人

  public void setInvoice_type(String Invoice_type){//发票类型
		this.ST_Invoice_type=Invoice_type;
	}
	public String getInvoice_type(){
		return this.ST_Invoice_type;
	}

  public void setInvoice_no(String Invoice_no){//发票号
		this.ST_Invoice_no=Invoice_no;
	}
	public String getInvoice_no(){
		return this.ST_Invoice_no;
	}

	public void setRetail_tran_no(Long Retail_tran_no){//商品交易编号
		this.L_Retail_tran_no=Retail_tran_no;
	}
		
	public Long getRetail_tran_no(){
		return this.L_Retail_tran_no;
	}

	public void setIf_delete(Integer If_delete){//发票状态，-1为作废，0为未使用，1为已经使用
		this.I_If_delete=If_delete;
	}
	public Integer getIf_delete(){
		return this.I_If_delete;
	}

  public void setTran_site(String Tran_site){//发票使用交易点
		this.ST_Tran_site=Tran_site;
	}
	public String getTran_site(){
		return this.ST_Tran_site;
	}

  public void setPrint_user(String Print_user){//发票使用人
		this.ST_Print_user=Print_user;
	}
	public String getPrint_user(){
		return this.ST_Print_user;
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
		String ST_SQL="INSERT INTO INVOICE (Invoice_type,Invoice_no,Retail_tran_no,"+
		              "If_delete,Tran_site,Print_user)";
    String ST_VALUE=" values (";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Invoice_type)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Invoice_no)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.L_Retail_tran_no)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.I_If_delete)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Tran_site)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Print_user)+")";
		ST_SQL=ST_SQL+ST_VALUE;
		CM_Log(ST_SQL);	
		if (data.DBExecute(ST_SQL)==DB_OK){
			return DB_OK;
		}
		else{
		  CM_Log(data.getDBError());
		  return DB_ERROR;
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
		String ST_SQL="Update INVOICE SET "+
		//"Invoice_type="+		CM_setSQLString(this.ST_Invoice_type)+","+
		//"Invoice_no="+		  CM_setSQLString(this.ST_Invoice_no)+","+
		"Retail_tran_no="+	CM_setSQLString(this.L_Retail_tran_no)+","+
		"If_delete="+				CM_setSQLString(this.I_If_delete)+","+
		"Tran_site="+	      CM_setSQLString(this.ST_Tran_site)+","+
		"Print_user="+			CM_setSQLString(this.ST_Print_user)+" "+
		"WHERE Invoice_no="+CM_setSQLString(this.ST_Invoice_no);
		CM_Log(ST_SQL);
		if (data.DBExecute(ST_SQL)==DB_OK){
			CM_Log(ST_SQL);	
			return DB_OK;
		}
		else{
			return DB_ERROR;
		}
	}

	/**
    Name             : getSelf
    Function         : Process the Update SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
  public  int getSelf(CMData data){
  	String ST_Sql,s;
    ST_Sql = "SELECT Invoice_type,Invoice_no,Retail_tran_no, "
           + "If_delete,Tran_site,Print_user "
           + "FROM Invoice "
           + "WHERE Invoice_no="+CM_setSQLString(this.ST_Invoice_no);
    CM_Log(ST_Sql);
    ResultSet   resSet;
    try{
      resSet = data.DBSelect(ST_Sql);
      if(resSet==null) {
      	CM_Log("oooooooooootest4");
      	return CM_ERROR;
      }
      if(!resSet.next()){
      	CM_Log("oooooooooootest6");
        return CM_NOTFIND;
      }
      this.ST_Invoice_type  =resSet.getString("Invoice_type");
      //this.ST_Invoice_no  =resSet.getString("Invoice_no");
      s = resSet.getString("Retail_tran_no");
      this.L_Retail_tran_no = (s != null) ? new Long(s) : null;
      s = resSet.getString("If_delete");
      this.I_If_delete      = (s != null) ? new Integer(s) : null;
      this.ST_Tran_site     =resSet.getString("Tran_site");
      this.ST_Print_user    =resSet.getString("Print_user");
      
    }
    catch(SQLException e){
    	CM_Log("oooooooooootest8");
      return DB_ERROR;
    }
    CM_Log("oooooooooootest9");
    return DB_OK;
  }
  
}
	