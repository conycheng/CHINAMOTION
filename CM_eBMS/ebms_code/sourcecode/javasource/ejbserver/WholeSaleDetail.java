/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : WholeSaleDetail.class  			                                       */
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

public class WholeSaleDetail extends BillObj{
	
	private String	ST_Billid;	//批发单编号
	private String	ST_TranDate;	//批发日期
	private String	ST_Kind;  	//批发种类
	private String	ST_Distribution;	//分销商
	private String	ST_ContractNo;	//合同号
	private String	ST_Operator;	//操作员
	private String	ST_CommodityId;	//商品序号
	private String	ST_CommodityName;	//商品名称
	private int			I_WholeSaleQty;	//批发数量
	private double	D_WholeSaleAmount;	//批发金额
	private double	D_ProtectPrice;	//价格保护
	private String	ST_PayDate;	//付款日期
	private String	ST_AccountDate;	//付帐日期
	private String	ST_Memo;	//备注

	
	//set and get ST_Billid method
	public void setBillid(String Billid){
		ST_Billid=Billid;
	}
	
	
	public String getBillid(){
		return ST_Billid;
	}

	
	//set and get ST_TranDate method	
	public void setTranDate(String TranDate){
		ST_TranDate=TranDate;
	}
	
	
	public String getTranDate(){
		return ST_TranDate;
	}
	
	
	
	////set and get ST_Kind method
	public void setKind(String Kind){
		ST_Kind=Kind;
	}
	
	
	public String getKind(){
		return ST_Kind;
	}
	
	
	
	
	//set and get ST_Distribution method
	public void setDistribution(String Distribution){
		ST_Distribution=Distribution;
	}
	
	
	public String getDistribution(){
		return ST_Distribution;
	}
	
	//set and get ST_ContractNo method
	public void setContractNo(String ContractNo){
		ST_ContractNo=ContractNo;
	}
	
	
	public String getContractNo(){
		return ST_ContractNo;
	}
	
	//set and get ST_Operator method
	public void setOperator(String Operator){
		ST_Operator=Operator;
	}
	
	
	public String getOperator(){
		return ST_Operator;
	}
	
	//set and get ST_CommodityId method
	public void setCommodityId(String CommodityId){
		ST_CommodityId=CommodityId;
	}
	
	
	public String getCommodityId(){
		return ST_CommodityId;
	}
	
	
	//set and get ST_CommodityName method
	public void setCommodityName(String CommodityNamed){
		ST_CommodityName=CommodityNamed;
	}
	
	
	public String getCommodityName(){
		return ST_CommodityName;
	}
	
	
	//set and get I_WholeSaleQtymethod
	public void setWholeSaleQty(int WholeSaleQty){
		I_WholeSaleQty=WholeSaleQty;
	}
	
	
	public int getWholeSaleQty(){
		return I_WholeSaleQty;
	}
	
	
	//set and get ST_WholeSaleAmount method
	public void setWholeSaleAmount(double WholeSaleAmount){
		D_WholeSaleAmount=WholeSaleAmount;
	}
	
	
	public double getWholeSaleAmount(){
		return D_WholeSaleAmount;
	}
	
	
	
	//set and get ST_ProtectPrice method
	public void setProtectPrice(double ProtectPrice){
		D_ProtectPrice=ProtectPrice;
	}
	
	
	public double getProtectPrice(){
		return D_ProtectPrice;
	}
	
	
	
	//set and get ST_PayDate method
	public void setPayDate(String PayDate){
		ST_PayDate=PayDate;
	}
	
	
	public String getPayDate(){
		return ST_PayDate;
	}
	
	
	
	//set and get ST_AccountDatek method
	public void setAccountDate(String AccountDate){
		ST_AccountDate=AccountDate;
	}
	
	
	public String getAccountDate(){
		return ST_AccountDate;
	}
	
	
	//set and get ST_Memo method
	public void setMemo(String Memo){
		ST_Memo=Memo;
	}
	
	
	public String getMemo(){
		return ST_Memo;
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
