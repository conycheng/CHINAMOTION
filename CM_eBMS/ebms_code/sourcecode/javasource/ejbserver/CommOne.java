/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                         
/*      Class Name      : CommOne.class   			                             
/*      Parent Class    : commodity	                                          
/*      Related Class   :                                                  
/*      Description     : It is one type class of commodity 					
/*      Fields          : 			                          			
/*      Methods         :    																														         */
/*                                													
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
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import java.sql.*;
import java.util.*;
import java.io.*;
   

public class CommOne extends Commodity{
	            
  	private String	ST_SerialNo ;		//序列号                          
		private String 	ST_ModelCode;   	//品类编号   
		private String 	ST_ModelName;   	//品类名称    #(in object not in database)    
		private String 	ST_ModelUnit;   	//品类单位 
		private String 	ST_TransSite;   	//营业点仓库编号       
		private String 	ST_InNo;    		//入库单号             
		private String 	ST_ExchangeId;	//调拨单号
		private String	ST_BatchCode;		//批次码               
		private String	ST_BarCode; 	  	//外码
		private Long 	  L_Qty;			    //数量(三码合一数量不一定为 1)
		private String	ST_Memo; 	  	//备注
		private Integer	I_Statue	  ;   	//状态：1:在厍，2:.... 
		private String	ST_Desc;		  	//说明                 
		private Integer I_Backup;			//是否备机                      
    private int 	I_Count=1;			//数量  


	public void setExchangeId(String ExchangeId){ 
		this.ST_ExchangeId=ExchangeId;              
	}                                         
	public String getExchangeId(){
		return this.ST_ExchangeId;
	}
	
	public void  CommOne(){ 
	}
	
	public void setQty(Long Qty){ 
		this.L_Qty=Qty;              
	}                                         
	public Long getQty(){
		return this.L_Qty;
	}
        
	public void setSerialNo(String SerialNo){ 
		this.ST_SerialNo=SerialNo;
		this.ST_BarCode = this.ST_SerialNo;              
	}                                         
	public String getSerialNo(){
		return this.ST_SerialNo;
	}

	public void setMemo(String Memo){ 
		this.ST_Memo=Memo;              
	}                                         
	public String getMemo(){
		return this.ST_Memo;
	}

	//set and get ST_ModelCode method          
	public void setModelCode(String ModelCode){ 
		this.ST_ModelCode=ModelCode;              
	}                                         
	public String getModelCode(){
		return this.ST_ModelCode;
	}
	
	//set and get ST_ModelUnit method          
	public void setModelUnit(String ModelUnit){ 
		this.ST_ModelUnit=ModelUnit;              
	}                                         
	public String getModelUnit(){
		return this.ST_ModelUnit;
	}
		
	//set and get ST_ModelName method          
	public void setModelName(String ModelName){ 
		this.ST_ModelName=ModelName;              
	}                                         
	
	
	public String getModelName(){
		return this.ST_ModelName;
	}
	
	
	//set and get ST_TransSite method          
	public void setTransSite(String TransSite){ 
		this.ST_TransSite=TransSite;              
	}                                         
	
	
	public String getTransSite(){
		return this.ST_TransSite;
	}	
	
	
	//set and get ST_InNo method          
	public void setInNo(String InNo){ 
		this.ST_InNo=InNo;              
	}                                         
	
	
	public String getInNo(){
		return this.ST_InNo;
	}	
	                                      
	//set and get ST_BatchCode method	
	public void setBatchCode(String BatchCode){
		this.ST_BatchCode=BatchCode;
	}
	
	
	public String getBatchCode(){
		return this.ST_BatchCode;
	}
	
	
	////set and get ST_BarCode method
	public void setBarCode(String BarCode){
		this.ST_BarCode=BarCode;
		this.ST_SerialNo = this.ST_BarCode;
	}
	
	
	public String getBarCode(){
		return this.ST_BarCode;
	}
	
	
	////set and get I_Statue method
	public void setStatue(Integer Statue){
		this.I_Statue=Statue;
	}
	
	
	public Integer getStatue(){
		return this.I_Statue;
	}
	
		                                           
	////set and get ST_Desc method          
	public void setDesc(String Desc){ 
		this.ST_Desc=Desc;              
	}                                         
	
	
	public String getDesc(){
		return this.ST_Desc;
	}	
	

	////set and get Is_Backup method
	public void setBackup(Integer Backup){
		this.I_Backup=Backup;
	}
	
	
	public Integer getBackup(){
		return this.I_Backup;
	}
	
	
	////get I_Count method
	public int getCount(){
		return this.I_Count;
	}
	
		                                       
	  
	
/**                                                                      
  Name             : GetDetail                                              
  Function         : get commodity  detail information                       
  Parameter        : CMData:the datasource;ST_NO:commodity code;I_Type:code type                                
  Return           : int;      success return 0, failed return others;       
  Author           : liangchengguo                                               
  Last Update Date : 2001-3-16 16:00
                     2001-04-26 9:30 Larry.Qin                                      
*/ 
  
  public int GetDetail(CMData data,String ST_NO){				//,int I_Type

	  if(ST_NO == null) return CM_IDEMPTY;      
	  if(ST_NO.trim() == "") return CM_IDEMPTY; 
             
      String ST_Sql="SELECT GOODS_FIRST.GOODS_SN,"+   
      "GOODS_FIRST.MODEL_CODE,"+   
      "GOODS_FIRST.STOR_ID,"+   
      "GOODS_FIRST.STOR_REC_NO,"+   
      "GOODS_FIRST.STORE_BATCH_CODE,"+   
      "GOODS_FIRST.GOODS_INNER_CODE,"+   
      "GOODS_FIRST.GOODS_STATUS,"+   
      "GOODS_FIRST.GOODS_DESC,"+   
      "GOODS_FIRST.GOODS_IF_BAK,"+
      "MODEL.MODEL_NAME "+
      " FROM GOODS_FIRST,MODEL  WHERE GOODS_FIRST.MODEL_CODE = MODEL.MODEL_CODE AND GOODS_FIRST.GOODS_SN='" + ST_NO + "'";
      
      CM_Log("sql is:"+ST_Sql);
          
      ResultSet   resSet;
      
      String s;
      
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return CM_ERROR;
	    	if(!resSet.next()){
	    		return CM_NOTFIND;
	    	} 
	    	this.ST_SerialNo	= 	resSet.getString("GOODS_SN");	
	    	this.ST_ModelCode = 	resSet.getString("MODEL_CODE");
	    	this.ST_ModelName = 	resSet.getString("MODEL_NAME");
      		this.ST_TransSite	= 	resSet.getString("STOR_ID");
      		this.ST_InNo = 			resSet.getString("STOR_REC_NO");
      		this.ST_BatchCode	= 	resSet.getString("STORE_BATCH_CODE");	
      		this.ST_BarCode	= 		resSet.getString("GOODS_SN");	
      		
      		s =						resSet.getString("GOODS_STATUS");
      		this.I_Statue = (s != null) ? new Integer(s) : null;
      		
      		this.ST_Desc = 			resSet.getString("GOODS_DESC");	
      		
      		s =						resSet.getString("GOODS_IF_BAK");
      		this.I_Backup = (s != null) ? new Integer(s) : null;      		
  			}
			catch (SQLException e)
			{
				//加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
				//CM_ERRORMSG = CM_GetMessage(ERROR_ID);
				return CM_ERROR;
			}
			return CM_OK;
  	}                              
                       
                            
                               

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
