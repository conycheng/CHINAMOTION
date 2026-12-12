/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           
/*      Class Name      : Company.class   			                                       
/*      Parent Class    : CMCBusObj	                                                           
/*      Related Class   :                                                                    
/*      Description     : Company information																     
/*      Fields          : 			                          								                   
/*      Methods         :    																                   					     
/*							isValid(String ST_Input)
/*							getDetail(String ST_Input)
/*							getDetail()		
/*							Insert(CMData data)
/*							Update(CMData data)
/*							delete(CMData data)		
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

package cm.ebms.cmc.cmcbusobj;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import java.sql.*;
import java.lang.*;
public class Company extends CMCBusObj {
    
    private 	String   ST_No;		
   	private 	String   ST_UpNo;	    								
    private 	String   ST_Name;	
    private 	String   ST_Level;  
    private		String   ST_Address;
    private		String   ST_Phone;  
    private		String   ST_Fax;    
    private		String   ST_Email;   
    private		String   ST_Remark; 
    
    //=============================================================================
    // Get & Set
    //==============================================================================		
    public  int setName(String ST_Input){
        this.ST_Name=ST_Input;
        return CM_OK;
    }
    public  int setNo(String ST_Input){
        this.ST_No=ST_Input;
        return CM_OK;
    }
    
    public  int setUpNo(String ST_Input){
        this.ST_UpNo=ST_Input;
        return CM_OK;
    }
    
    public  int setLevel(String ST_Input){
        this.ST_Level=ST_Input;
        return CM_OK;
    }
    public  int setAddress(String ST_Input){
        this.ST_Address=ST_Input;
        return CM_OK;
    }
    public  int setFax(String ST_Input){
        this.ST_Fax=ST_Input;
        return CM_OK;
    }
    public  int setEmail(String ST_Input){
        this.ST_Email=ST_Input;
        return CM_OK;
    }
    public  int setPhone(String ST_Input){
        this.ST_Phone=ST_Input;
        return CM_OK;
    }
    public  int setRemark(String ST_Input){
        this.ST_Remark=ST_Input;
        return CM_OK;
    }
    public  String getName(){
        return this.ST_Name;
    }
    public  String getNo(){
        return this.ST_No;
    }
    
    public  String getUpNo(){
        return this.ST_UpNo;
    }
    
    public  String getLevel(){
        return this.ST_Level;
    }
    public  String getAddress(){
        return this.ST_Address;
    }
    public  String getFax(){
        return this.ST_Fax;
    }
    public  String getEmail(){
        return this.ST_Email;
    }
    public  String getPhone(){
        return this.ST_Phone;
    }
    public  String getRemark(){
        return this.ST_Remark;
    }
    
    
    //=============================================================================
    //Name:Supply.isValid(String ST_Input)
    //Author:	wan zhong
    //Date:		2001-03-016
    //Discribtion:
    //			设供应商详细信息
    //ReturnValue:CM_OK---------successful
    //			  CM_ERROR-----System ERROR
    //==============================================================================		
    public int isValid(String ST_Input){
        return CM_OK;
    }
    
    
    
    
    //=============================================================================
    //Name:Supply.getDetail(CMData data,String ST_Input)
    //						getDetail(CMData data)
    //Author:	wan zhong
    //Date:		2001-03-016
    //Discribtion:
    //			取公司详细信息
    //ReturnValue:CM_OK---------successful
    //			  CM_ERROR-----System ERROR
    //==============================================================================		
    public  int getDetail(CMData data){
        
        if(this.ST_No == null || this.ST_No.trim()=="") return CM_IDEMPTY;
        String ST_Sql;
        ST_Sql = "SELECT COMP_ID,COM_COMP_ID,COMP_NAME,COMP_LEVEL,COMP_ADDRESS"
				+",COMP_TELE,COMP_FAX,COMP_EMAIL,COMP_MARK "
               	+ " FROM COMPANY WHERE COMP_ID='" + this.ST_No + "'";
       
        CM_Log("Company getdetail sql is:"+ST_Sql);
        ResultSet   resSet;
        
        try{
            resSet = data.DBSelect(ST_Sql);
            if(resSet==null) return CM_ERROR;
            if(!resSet.next()){
                return CM_NOTFIND;
            }
            this.ST_No		=	resSet.getString("COMP_ID");		
            this.ST_UpNo	=	resSet.getString("COM_COMP_ID");
            this.ST_Name	=	resSet.getString("COMP_NAME");	    	
            this.ST_Level	=	resSet.getString("COMP_LEVEL");	    
            this.ST_Address	=	resSet.getString("COMP_ADDRESS");    
            this.ST_Phone	=	resSet.getString("COMP_TELE");	    
            this.ST_Fax		=	resSet.getString("COMP_FAX");	    
            this.ST_Email	=	resSet.getString("COMP_EMAIL");	    
            this.ST_Remark	=	resSet.getString("COMP_MARK");	    
        }                                     
        catch (SQLException e)
        { 
        }
        return CM_OK;
    }
    public  int getDetail(CMData data,String ST_Input){
        this.ST_No = ST_Input;
			if(getDetail(data) != CM_OK)
				return CM_ERROR;
    	return CM_OK;
    }
 
 
 
    //=============================================================================
    //Name:Insert(CMData data)
    //		 Updata(CMData data)
    //		 Delete(CMData data,String ST_Input)
    //Author:	WanZhong
    //Date:		2001-03-07
    //Discribtion:DataBase Operation :Update Delete Insert.
    //ReturnValue:CM_OK---------successful
    //			CM_ERROR-----System ERROR
    //==============================================================================    
	public int Insert(CMData data){
	    if(this.ST_No == null || this.ST_No.trim()=="") return CM_IDEMPTY;
	    
     	String ST_Sql ="INSERT INTO COMPANY(COMP_ID,COM_COMP_ID,COMP_NAME,COMP_LEVEL,COMP_ADDRESS"
				+",COMP_TELE,COMP_FAX,COMP_EMAIL,COMP_MARK)  VALUES(";
   
    	ST_Sql = ST_Sql + CM_setSQLString(this.ST_No); 
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_UpNo);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Name);
    	ST_Sql = ST_Sql + "," +	CM_setSQLString(this.ST_Level);  
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Address);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Phone);
    	ST_Sql = ST_Sql + "," +	CM_setSQLString(this.ST_Fax);  
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Email);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Remark);                                                         
    	ST_Sql = ST_Sql + ")";
		
		CM_Log("Company insert sql is:"+ST_Sql);

			
		if (data.DBExecute(ST_Sql) != CM_OK){
			 data.DBRollback();
			 return CM_ERROR;
			 }
		else{
			 return CM_OK;}
	 }
	
	
		
	public int Update(CMData data){
	    if(this.ST_No == null || this.ST_No.trim()=="") return CM_IDEMPTY;
		
     	String ST_Sql = "UPDATE COMPANY SET ";
   				
    	//ST_Sql = ST_Sql + " COMP_ID="      + CM_setSQLString(this.ST_No); 
    	ST_Sql = ST_Sql + " COM_COMP_ID="  + CM_setSQLString(this.ST_UpNo);
    	ST_Sql = ST_Sql + ",COMP_NAME="	   + CM_setSQLString(this.ST_Name);
		ST_Sql = ST_Sql + ",COMP_LEVEL="   + CM_setSQLString(this.ST_Level);
		ST_Sql = ST_Sql + ",COMP_ADDRESS=" + CM_setSQLString(this.ST_Address);
		ST_Sql = ST_Sql + ",COMP_TELE="    + CM_setSQLString(this.ST_Phone);
		ST_Sql = ST_Sql + ",COMP_FAX="	   + CM_setSQLString(this.ST_Fax);
		ST_Sql = ST_Sql + ",COMP_EMAIL="   + CM_setSQLString(this.ST_Email);
		ST_Sql = ST_Sql + ",COMP_MARK="    + CM_setSQLString(this.ST_Remark);
		ST_Sql = ST_Sql+" WHERE   COMP_ID='"+this.ST_No+"'";
		
        
		CM_Log("company update sql is:"+ST_Sql);

			
		if (data.DBExecute(ST_Sql) != CM_OK){
			 data.DBRollback();
			 return CM_ERROR;
			 }
		else{
			 return CM_OK;}
	}
	
	
	
		
	public int Delete(CMData data){
	    if(this.ST_No == null || this.ST_No.trim()=="") return CM_IDEMPTY;
		 
		String ST_Sql = "DELETE FROM COMPANY WHERE COMP_ID = '";
		ST_Sql = ST_Sql + this.ST_No + "'";
		
		CM_Log("company delete sql is:"+ST_Sql);
	
		if (data.DBExecute(ST_Sql) != CM_OK){
			
			ST_Sql = "UPDATE COMPANY SET IF_DELETE="+CM_DELETE+" WHERE COMP_ID = '";
			ST_Sql = ST_Sql + this.ST_No + "'";
			
			CM_Log("company ifdelete  sql is:"+ST_Sql);
			
			if (data.DBExecute(ST_Sql) != CM_OK)
			{                                   
			data.DBRollback();                  
			return CM_ERROR;                    
			}           
			return CM_OK;			
			}
		else{
			return CM_OK;}
	}
		
	public int Delete(CMData data, String ST_Input){
	    this.ST_No = ST_Input;
		return Delete(data);
	}
}