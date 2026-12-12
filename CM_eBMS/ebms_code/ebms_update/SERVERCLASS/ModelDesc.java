/*********************************************************************************************/
/*                                                                               
/*      Class Name      : ModelDesc.class   			                                
/*      Parent Class    : cmcbusobj	                                               
/*      Related Class   :                                                            
/*      Description     : it is system function 	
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




package cm.ebms.cmc.cmcbusobj; 

import java.sql.*;
import java.util.*;
import java.io.*;
import java.lang.*;

import cm.*; 
import cm.ebms.cmc.*;  
import cm.ebms.cmc.cmcbusobj.*;      

public class ModelDesc  extends CMCBusObj{
	
	private 	String	ST_ModelCodeBig;		//大类码		
	private 	String	ST_ModelCodeBigDesc; 	//解释		
	
	//set and get ST_ModelCodeBig method	         
	                                             
	public void setModelCodeBig(String ModelCodeBig){  
		this.ST_ModelCodeBig = ModelCodeBig;           
	}                                            
	public String getModelCodeBig(){                
		return this.ST_ModelCodeBig;                
    }   
	
	//set and get ST_ModelCodeBigDesc method	         
	                                             
	public void setModelCodeBigDesc(String ModelCodeBigDesc){  
		this.ST_ModelCodeBigDesc = ModelCodeBigDesc;           
	}                                            
	public String getModelCodeBigDesc(){                
		return this.ST_ModelCodeBigDesc;                
    }                                            
	
	
	

    //=============================================================================
    //Name:ModelDesc.getDetail(CMData data,String ST_Input)
    //				 getDetail(CMData data)
    //Author:	liangchengguo
    //Date:		2001-03-016
    //Discribtion:
    //			取详细信息
    //ReturnValue:CM_OK---------successful
    //			  CM_ERROR-----System ERROR
    //==============================================================================		
    public  int getDetail(CMData data){
		
		if(this.ST_ModelCodeBig == null || this.ST_ModelCodeBig.trim()=="") return CM_IDEMPTY;
			
				
		//Make SQL String
		String ST_Sql = "SELECT  MODEL_CODE_BIG,MODEL_CODE_BIG_DESC WHERE MODEL_CODE_BIG='"+this.ST_ModelCodeBig+"'";
    	
    	
    	CM_Log("ModelDesc getdetail sql is:"+ST_Sql);
    	
    	
    	    	
    	int i_Count = 0;
    	ResultSet   resSet;
    	String  s1;
    	Integer s2;
    	
    	try{
	    	
	    	resSet = data.DBSelect(ST_Sql);
	    	
	    	//If SQL has Error
	    	
	    	if(resSet==null) {
	    		 data.DBRollback();
	    		 data.DBClose();
				 return CM_ERROR;
			}
			
			
			while(resSet.next())
			{	
				this.ST_ModelCodeBig= resSet.getString("MODEL_CODE_BIG");                         
		 	    this.ST_ModelCodeBigDesc= resSet.getString("MODEL_CODE_BIG_DESC"); 
			}
			
		}
		catch (SQLException e)
		{
			data.DBRollback();
			data.DBClose();
			return CM_ERROR;
		}
		data.DBCommit();
		data.DBClose();
		return CM_OK;
	}	

	
	
	/**
    Name             : Insert
    Function         : Process the Insert SQL Statement
    Parameter        : CMData:the datasource;
    Return           : Int;      success return 0, failed return others;
    Author           : liangchengguo
    Last Update Date : 20001-3-16 16:00
    */
	
	public int Insert(CMData data){
			
		if(this.ST_ModelCodeBig == null || this.ST_ModelCodeBig.trim()=="") return CM_IDEMPTY;
		
     	String ST_Sql ="INSERT INTO MODEL_CODE_DESC(MODEL_CODE_BIG,MODEL_CODE_BIG_DESC) VALUES(";
   		
    	ST_Sql = ST_Sql + CM_setSQLString(this.ST_ModelCodeBig); 
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_ModelCodeBigDesc);    	
    	ST_Sql = ST_Sql + ")";
		
		CM_Log("ModelDesc insert sql is:"+ST_Sql);

			
		if (data.DBExecute(ST_Sql) != CM_OK){
			 data.DBRollback();
			 return CM_ERROR;
			 }
		else{
			 return CM_OK;}
	}
	
	/**
    Name             : Update
    Function         : Process the Insert SQL Statement
    Parameter        : CMData:the datasource;
    Return           : Int;      success return 0, failed return others;
    Author           : liangchengguo
    Last Update Date : 20001-3-16 16:00
    */
	
	public int Update(CMData data){
			
		if(this.ST_ModelCodeBig == null || this.ST_ModelCodeBig.trim()=="") return CM_IDEMPTY;
		
     	String ST_Sql = "UPDATE MODEL_CODE_DESC SET ";
   		
   			
   				
    	ST_Sql =ST_Sql+ "MODEL_CODE_BIG=" + CM_setSQLString(this.ST_ModelCodeBig); 
    	ST_Sql =ST_Sql+ ",MODEL_CODE_BIG_DESC=" + CM_setSQLString(this.ST_ModelCodeBigDesc);
    	ST_Sql =ST_Sql+ " WHERE MODEL_CODE_BIG='" + this.ST_ModelCodeBig + "'";
		
		CM_Log("modeldesc update sql is:"+ST_Sql);

			
		if (data.DBExecute(ST_Sql) != CM_OK){
			 data.DBRollback();
			 return CM_ERROR;
			 }
		else{
			 return CM_OK;}
	}


	
	/**
    Name             : Delete
    Function         : Process the Delete SQL Statement
    Parameter        : CMData:the datasource;
    Return           : Int;      success return 0, failed return others;
    Author           : liangchengguo
    Last Update Date : 20001-3-16 16:00
    */
	public int Delete(CMData data){
					
		if(this.ST_ModelCodeBig == null || this.ST_ModelCodeBig.trim()=="") return CM_IDEMPTY;
		 
		String ST_Sql = "DELETE FROM MODEL_CODE_DESC WHERE MODEL_CODE_BIG = '";
		ST_Sql = ST_Sql + this.ST_ModelCodeBig + "'";
		CM_Log("Modeldesc delete sql is:"+ST_Sql);
	
		if (data.DBExecute(ST_Sql) != CM_OK){
			data.DBRollback();
			return CM_ERROR;
			}
		else{
			return CM_OK;}
		
	}
	
	public int Delete(CMData data, String ModelCodeBig){
		this.ST_ModelCodeBig = ModelCodeBig;
		return Delete(data);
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
