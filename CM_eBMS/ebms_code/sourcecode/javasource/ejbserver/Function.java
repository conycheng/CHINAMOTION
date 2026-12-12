/*********************************************************************************************/
/*                                                                               
/*      Class Name      : Function.class   			                                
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

import cm.ebms.cmc.*;        
import cm.*; 

public class Function  extends CMCBusObj{

	private 	String	ST_RoleID;     		//	角色ID
	private 	String	ST_FuncCode;     	//	功能编码
	private 	Integer  I_FuncType;		//	功能类型
	private 	String  ST_FuncName;		//	功能名称  
	private 	String	ST_FuncTeam;	    //  功能组 
	private 	Integer	 I_FuncLevel;		//	功能权限	
	private	 	String	ST_Remark;			//	备注
	
	//set and get ST_RoleID method	         
	                                             
	public void setRoleID(String RoleID){  
		this.ST_RoleID = RoleID;           
	}                                            
	public String getRoleID(){                
		return this.ST_RoleID;                
    }   
	
	//set and get ST_FuncCode method	         
	                                             
	public void setFuncCode(String FuncCode){  
		this.ST_FuncCode = FuncCode;           
	}                                            
	public String getFuncCode(){                
		return this.ST_FuncCode;                
    }                                            
	
	
	
	////set and get I_FuncType method                                     
	public void setFuncType(Integer FuncType){
		this.I_FuncType = FuncType;             
	}                              
	public Integer getFuncType(){
		return this.I_FuncType;
	}	
	
	//set and get ST_FuncName method	         
	                                             
	public void setFuncName(String FuncName){  
		this.ST_FuncName = FuncName;           
	}                                            
	public String getFuncName(){                
		return this.ST_FuncName;                
    }      

	//set and get ST_Remark method	         
	                                             
	public void setRemark(String Remark){  
		this.ST_Remark = Remark;           
	}                                            
	public String getRemark(){                
		return this.ST_Remark;                
    }      

	//set and get ST_FuncTeam method	         
	                                             
	public void setFuncTeam(String FuncTeam){  
		this.ST_FuncTeam = FuncTeam;           
	}                                            
	public String getFuncTeam(){                
		return this.ST_FuncTeam;                
    }      

	//set and get I_FuncLevel method	         
	                                             
	public void setFuncLevel(Integer FuncLevel){  
		this.I_FuncLevel = FuncLevel;           
	}                                            
	public Integer getFuncLevel(){                
		return this.I_FuncLevel;                
    }     

	//=============================================================================
	//Name       :getDetail(CMData data)<br>
	//Author     :liangchengguo<br>
	//Date       :2001-03-30<br>
	//Discribtion:从数据库中取得功能信息.<br>
	//ReturnValue:CM_OK---------successful<br>
	//			  CM_ERROR-----System ERROR<br>
	//			  CM_NOTFIND---Can not find <br>
	//warnning:Everyone before use  CMData must call this method <br>	
	//==============================================================================		
	public int getDetail(CMData data){
    	if(this.ST_RoleID == null || this.ST_RoleID.trim()=="") return CM_IDEMPTY;
    	String ST_Sql;
    	ST_Sql = "SELECT  RIGHTS.ROLE_ID,RIGHTS.FUNC_CODE,FUNCTION.FUNC_TYPE,"+   
    		     "FUNCTION.FUNC_DESC,FUNCTION.FUNC_TEAM,RIGHTS.FUNC_LEVEL "+  
   				 "FROM FUNCTION,RIGHTS  "+ 
                 "WHERE ( rights.func_code = function.func_code (+))  and  ROLE_ID='" + this.ST_RoleID + "'";
    	ResultSet   resSet;
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return CM_ERROR;
	    	if(!resSet.next()){
	    		return CM_NOTFIND;
	    	}
				this.ST_RoleID     	= resSet.getString("ROLE_ID");
				this.ST_FuncCode    = resSet.getString("FUNC_CODE");
				this.I_FuncType		= new Integer(resSet.getString("FUNC_TYPE"));
				this.ST_FuncName	= resSet.getString("FUNC_DESC");
				this.ST_FuncTeam	= resSet.getString("FUNC_TEAM");
				this.I_FuncLevel	= new Integer(resSet.getString("FUNC_LEVEL"));
			}   	
			catch (SQLException e)
			{
				return CM_ERROR;
			}
			return CM_OK;
	}
	
	public int getDetail(CMData data,String RoleID){
		if(RoleID == null || RoleID.trim()=="") return CM_IDEMPTY;
		this.ST_RoleID = RoleID;
		if(this.getDetail(data) != CM_OK) return CM_ERROR;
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
			
		if(this.ST_RoleID == null || this.ST_RoleID.trim()=="") return CM_IDEMPTY;
			
			
		//SELECT COMP_ID,STO_STOR_ID, 								
   
     	String ST_Sql ="INSERT INTO RIGHTS(ROLE_ID,FUNC_CODE,FUNC_LEVEL) VALUES(";
   		
   		//STOR_CLERK_COUNT,STOR_WARE_ATTR
    


    	ST_Sql = ST_Sql + CM_setSQLString(this.ST_RoleID); 
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_FuncCode);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.I_FuncLevel);
    	ST_Sql = ST_Sql + ")";
		
		CM_Log("Function insert sql is:"+ST_Sql);

			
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
			
		if(this.ST_RoleID == null || this.ST_RoleID.trim()=="") return CM_IDEMPTY;
		
     	String ST_Sql = "UPDATE RIGHTS SET ";
   				
    	ST_Sql = ST_Sql +  "ROLE_ID=" + CM_setSQLString(this.ST_RoleID); 
    	ST_Sql = ST_Sql +  ",FUNC_CODE=" + CM_setSQLString(this.ST_FuncCode);
    	ST_Sql = ST_Sql +  ",FUNC_LEVEL="+ CM_setSQLString(this.I_FuncLevel);
		ST_Sql = ST_Sql +  " WHERE ROLE_ID='" + ST_RoleID + "'";
		
		CM_Log("Function update sql is:"+ST_Sql);

			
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
					
		if(this.ST_RoleID == null || this.ST_RoleID.trim()=="") return CM_IDEMPTY;	
		 
		String ST_Sql = "DELETE FROM RIGHTS WHERE ROLE_ID ='";
		
		ST_Sql = ST_Sql + this.ST_RoleID + "' AND FUNC_CODE='"+this.ST_FuncCode+"'";
		
		CM_Log("Function delete sql is:"+ST_Sql);
	
		if (data.DBExecute(ST_Sql) != CM_OK){
			data.DBRollback();
			return CM_ERROR;
			}
		else{
			return CM_OK;}
		
	}
	
	public int Delete(CMData data, String RoleID){
		this.ST_RoleID = RoleID;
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
