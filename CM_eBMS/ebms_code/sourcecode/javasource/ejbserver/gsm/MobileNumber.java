//==================================================================
//                                                                                           
//      Class IDCard    : ModelCode.class   			            
//      Parent Class    : CMCBusObj	                                
//      Related Class   :                                           
//      Creator         : Leon Shi                                                         
//      Create Date     : 2001-03-26                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel         : 		                     			
//      Remarks         :                                           
//                                                                  
//      Modification History                                        
//              Programmer    Date      Amendments                  
//              													
//                                 									
//                                									
//                                									
//              .....                                               
//      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.     
//==================================================================


package cm.ebms.cmc.cmcbusobj;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import java.sql.*;
import java.io.*;
public class MobileNumber extends  CMCBusObj  implements java.io.Serializable
{
	
	//Attribute
	private String ST_MobileNumber;  //手机号码
	private String ST_ModelCode;     //品类码
	private String ST_SalerID;       //供应商ID
	private String ST_SalerName;     //供应商名称
	private String ST_StockID;       //店面ID
	private String ST_StockName;     //店面名称
	private String ST_Charge;        //选号费
	private String ST_Status;        //号码状态
	private String ST_Commen;        //备注
	
	public void setMobileNumber(String MobileNumber){
		ST_MobileNumber = MobileNumber;
	}
	public String getMobileNumber(){
		return ST_MobileNumber;
	}
	public void setModelCode(String ModelCode){
		ST_ModelCode = ModelCode;
	}
	public String getModelCode(){
		return ST_ModelCode;
	}
	public void setSalerID(String SalerID){
		ST_SalerID = SalerID;
	}
	public String getSalerID(){
		return ST_SalerID;
	}
	public void setSalerName(String SalerName){
		ST_SalerName = SalerName;
	}
	public String getSalerName(){
		return ST_SalerName;
	}
	public void setStockID(String StockID){
		ST_StockID = StockID;
	}
	public String getStockID(){
		return ST_StockID;
	}
	public void setStockName(String StockName){
		ST_StockName = StockName;
	}
	public String getStockName(){
		return ST_StockName;
	}
	public void setCharge(String Charge){
		ST_Charge = Charge;
	}
	public String getCharge(){
		return ST_Charge;
	}
	public void setStatus(String Status){
		ST_Status = Status;
	}
	public String getStatus(){
		return ST_Status;
	}
	public void setCommen(String Commen){
		ST_Commen = Commen;
	}
	public String getCommen(){
		return ST_Commen;
	}
	
}
