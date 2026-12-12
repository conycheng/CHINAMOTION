/*********************************************************************************************/
/*                                                                               
/*      Class Name      : CommTwo.class   			                                
/*      Parent Class    : commodity	                                               
/*      Related Class   :                                                            
/*      Description     : It is two type class of commodity 	
/*      Fields          : 			                          
/*      Methods         :    									
/*                                																									         */
/*      Creator         : liangchengguo                                               
/*      Create Date     : 2001-03-16                                              
/*      Last Update     :  				                                                
/*      Programming Language    : Java                                                 
/*      compiler        : JDK1.3					          
/*      Version         : 1.0                                                          
/*      Package         : 		                     					             
/*      Remarks         :                                                        
/*                                                                                
/*      Modification History                                                        
/*              Programmer    Date      Amendments                                  
/*              																			                             
/*                                 											
/*                                										
/*                                															
/*              .....                                                                        
/*      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.                              
/*********************************************************************************************/




package cm.ebms.cmc.cmcbusobj.commodity; 

import java.sql.*;
import cm.ebms.cmc.cmcbusobj.*;        
import cm.*; 
import com.cm.*;
import com.cm.db.* ;
public class CommTwo  extends Commodity{

	private 	int	i_Count;     				//	数量
	private 	String	ST_ModelCode;				//  规格型号
	private 	String  ST_ModelName;				//	品类名称 
	private	 	String	ST_BatchID;					//	批次码
	private 	Integer	I_State;					//	状态	
	private   Long 	  L_Qty;			    //数量(排序用)
	
	public void setQty(Long Qty){ 
		this.L_Qty=Qty;              
	}                                         
	public Long getQty(){
		return this.L_Qty;
	}
      	
	//set and get l_Count method
	public void setCount(int Count){
		this.i_Count=Count;
	}
	public int getCount(){
		return this.i_Count;
	}

	
	//set and get ST_ModelCode method	
	
	public void setModelCode(String ModelCode){
		this.ST_ModelCode = ModelCode;
	}
	public String getModelCode(){
		return this.ST_ModelCode;
	}
	
	
	//set and get ST_ModelName method	
	
	public void setModelName(String ModelName){
		this.ST_ModelName = ModelName;
	}
	public String getModelName(){
		return this.ST_ModelName;
	}

	
	////set and get ST_BatchID method    
	public void setBatchID(String Batch){
		this.ST_BatchID=Batch;             
	}                                 
	public String getBatchID(){          
		return this.ST_BatchID;            
	}                                  
	
	
	////set and get I_State method                                     
	public void setState(Integer State){
		this.I_State = State;             
	}                              
	public Integer getState(){
		return this.I_State;
	}	
	


	//=================================================================
	//Name:getModelCode(CMData data)
	//		 Updata(CMData data)
	//		 Delete(CMData data,String ST_ID)
	//Author:	Leon Shi
	//Date:		2001-03-07
	//Discribtion:DataBase Operation :Update Delete Insert.
	//ReturnValue:NULL---------Error
	//==================================================================
		
	
	
	
	
	
	
	
	
	
	/**
    Name             : Valid
    Function         : Process the Class Validate
    Parameter        : null
    Return           : boolean;      success return true, failed return false;
    Author           : liangchengguo
    Last Update Date : 20001-3-16 16:00
    */
	public boolean Valid(){
		return CHECK_PASS;
	}
}
