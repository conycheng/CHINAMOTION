/*********************************************************************************************/
/*                                                                                           
/*      Class Name      : Price.class   			                                       
/*      Parent Class    : CmcbusObj	                                                           
/*      Related Class   :                                                                    
/*      Description     : Price																     
/*      Fields          : 			                          								                   
/*      Methods         :    																                   					     
		fitThisPrice (Float f_inPrice)
		calResult(Float f_inPrice)
		setMaxPrice(Float f_inprice)
		setMinPrice(Float f_inprice)
		setMinRebat(Float f_inprice)
		setDiscount(Float f_inprice)
		setMinDiscount(Float f_inprice)
		setRebat(Float f_inprice)
		setBasePrice (Float f_inprice)
		getMaxPrice(Float f_inprice)
		getMinPrice(Float f_inprice)
		getMinRebat(Float f_inprice)
		getDiscount(Float f_inprice)
		getMinDiscount(Float f_inprice)
		getRebat(Float f_inprice)
		getBasePrice (Float f_inprice)
		
/*                                																									         
/*      Creator         : Wanzhong                                                         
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
import cm.*;
import cm.ebms.*;
import java.sql.*;
public class Backup extends  CMCBusObj  {
	public Integer I_BillId;			//备机单号;
	public String ST_BarCode;			//商品序列号;
	public Integer I_SerialNo;		//备机使用序列号;
	public String ST_ModelCode;		//品类编号;
	public String ST_ModelName;		//品类名称;
	public String ST_UserName;		//管理人;
	public Integer I_Status;			//备机状态;
	public String ST_BakDate;			//备机时间;                 
	public String ST_OutType;			//借出类型:  
	public String ST_Reason;			//原因:  修理 故障 维护 遗失                          
	public String ST_OutDate;			//借用日期;                            
	public String ST_ReturnDate;	//归还期;                                  
	public Float	F_Payment;			//付款;                                       
	public String	ST_BorrowMan;		//借用人;                                        
	public String	ST_LendMan;			//批借人; 
	public String ST_Remark;			//备注信息;
	public Float	F_Deposit;      //押金;
	public String ST_ReturnType;	//还机类型
	public String ST_PaymentType;	//付款种类
	public String ST_PaymentMode;	//付款方式
	public String ST_LoanMan;			//借出人；
	public Integer I_Delete;			//删除标志；
	
	public void setBillId(Integer I_Input){
		I_BillId=I_Input;
	}
	
	public Integer getBillId(){
		return I_BillId;
	}
	
	////////////////////////////////
	
	public void setBarCode(String ST_Input){
		ST_BarCode=ST_Input;
	}
	
	public String getBarCode(){
		return ST_BarCode;
	}
	//////////////////////////
	public void setSerialNo(Integer I_Input){
		I_SerialNo=I_Input;
	}
	
	public Integer getSerialNo(){
		return I_SerialNo;
	}
	///////////////////////////
	public void setModelCode(String ST_Input){
		ST_ModelCode=ST_Input;
	}
	
	public String getModelCode(){
		return ST_ModelCode;
	}
	
	////////////////////////////////////////
	public void setModelName(String ST_Input){
		ST_ModelName=ST_Input;
	}
	
	public String getModelName(){
		return ST_ModelName;
	}
	///////////////////////////////////////
	
	public void setUserName(String ST_Input){
		ST_UserName=ST_Input;
	}
	
	public String getUserName(){
		return ST_UserName;
	}
	////////////////////////////////
	public void setStatus(Integer I_Input){
		I_Status=I_Input;
	}
	
	public Integer getStatus(){
		return I_Status;
	}
	
	
	/////////////////////////////////
	
		
	public void setBakDate(String ST_Input){
		ST_BakDate=ST_Input;
	}
	
	public String getBakDate(){
		return ST_BakDate;
	}
	//////////////////////////
	
	
	public void setOutType(String ST_Input){
		ST_OutType=ST_Input;
	}
	
	public String getOutType(){
		return ST_OutType;
	}
	//////////////////////////
	
	
	public void setReason(String ST_Input){
		ST_Reason=ST_Input;
	}
	
	public String getReason(){
		return ST_Reason;
	}
	//////////////////////////
	
	
	
	public void setOutDate(String ST_Input){
		ST_OutDate=ST_Input;
	}
	
	public String getOutDate(){
		return ST_OutDate;
	}
	//////////////////////////
	
	
	public void setReturnDate(String ST_Input){
		ST_ReturnDate=ST_Input;
	}
	
	public String getReturnDate(){
		return ST_ReturnDate;
	}
	//////////////////////////
	
	
	public void setPayment(Float F_Input){
		F_Payment=F_Input;
	}
	
	public Float getPayment(){
		return F_Payment;
	}
	/////////////////////////////////////////
	
	public void setBorrowMan(String ST_Input){
		ST_BorrowMan=ST_Input;
	}
	
	public String getBorrowMan(){
		return ST_BorrowMan;
	}
	//////////////////////////
	
	public void setLendMan(String ST_Input){
		ST_LendMan=ST_Input;
	}
	
	public String getLendMan(){
		return ST_LendMan;
	}
	//////////////////////////

	public void setReturnType(String ST_Input){
		ST_ReturnType=ST_Input;
	}
	
	public String getReturnType(){
		return ST_ReturnType;
	}
	//////////////////////////
	
	
	public void setPaymentType(String ST_Input){
		ST_PaymentType=ST_Input;
	}
	
	public String getPaymentType(){
		return ST_PaymentType;
	}
	//////////////////////////
	
	public void setPaymentMode(String ST_Input){
		ST_PaymentMode=ST_Input;
	}
	
	public String getPaymentMode(){
		return ST_PaymentMode;
	}
	//////////////////////////
	

	public void setDeposit(Float F_Input){
		F_Deposit=F_Input;
	}
	
	public Float getDeposit(){
		return F_Deposit;
	}
	/////////////////////////////////////////
	
	
	public void setRemark(String ST_Input){
		ST_Remark=ST_Input;
	}
	
	public String getRemark(){
		return ST_Remark;
	}   
	
	
	public void setLoanMan(String ST_Input){     
  	ST_LoanMan=ST_Input;                       
  }                                           
                                              
  public String getLoanMan(){                  
  	return ST_LoanMan;                         
  }                                        
	
	       
	////////////////////////////////
	public void setDelete(Integer I_Input){
		I_Delete=I_Input;
	}
	
	public Integer getDelete(){
		return I_Delete;
	}                                     
}    