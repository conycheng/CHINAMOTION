//==================================================================
//      Class IDCard    : CommNew.class   			            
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
//              .....                                               
//      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.     
//==================================================================
package cm.ebms.cmc.cmcbusobj;
import  cm.*;
import  cm.ebms.*;
import  cm.ebms.cmc.*;
import  cm.ebms.cmc.cmcbusobj.*;
import  java.sql.*;
import  java.io.*;
public  class CommNew extends  CMCBusObj  {
	//Attribute
	private String  ST_STOR_ID;      //电面ID
	private String  ST_STOR_NAME;    //电面名称
	private String  ST_MODEL_CODE;   //品类吗
	private String  ST_MODEL_NAME;   //品类名称
	private Long    F_STORE_SUM;     //库存总辆
	private Long    F_ONROAD_SUM;    //再土总量
	private String  ST_MEMO;         //备注
	
	public void setONROAD_SUM(Long ONROAD_SUM){
		F_ONROAD_SUM=ONROAD_SUM;
	}
	public Long getONROAD_SUM(){
		return F_ONROAD_SUM;
	}

	public void setSTORE_SUM(Long STORE_SUM){
		F_STORE_SUM=STORE_SUM;
	}
	public Long getSTORE_SUM(){
		return F_STORE_SUM;
	}
	
	public String getSTOR_ID(){
		return this.ST_STOR_ID;
	}
	public void setSTOR_ID(String ST_Input){
			this.ST_STOR_ID = ST_Input;
	}
	
	public String getSTOR_NAME(){
		return this.ST_STOR_NAME;
	}
	public void setSTOR_NAME(String ST_Input){
			this.ST_STOR_NAME = ST_Input;
	}

	public String getMODEL_CODE(){
		return this.ST_MODEL_CODE;
	}
	public void setMODEL_CODE(String ST_Input){
			this.ST_MODEL_CODE = ST_Input;
	}
	
	public String getMODEL_NAME(){
		return this.ST_MODEL_NAME;
	}
	public void setMODEL_NAME(String ST_Input){
			this.ST_MODEL_NAME = ST_Input;
	}

  public String getMEMO(){
		return this.ST_MEMO;
	}
	public void setMEMO(String ST_Input){
			this.ST_MEMO = ST_Input;
	}

}
