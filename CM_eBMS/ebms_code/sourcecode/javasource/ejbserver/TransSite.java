/*********************************************************************************************/
/*                                                                                
/*      Class Name      : TransSite.class   			                    
/*      Parent Class    : CMCBusObj	                                           
/*      Related Class   :                                                        
/*      Description     : It is inventory or shop 										
/*      Fields          : 			                          							
/*      Methods         :getDetail(ST_TransSiteID)    							
/*                       Insert(CMData)													
/*                       Update(CMData)											
/*                       Delete(CMData)											
/*                       Valid(CMData)												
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
import java.util.*;
import java.io.*;

     

public class TransSite extends CMCBusObj{
	//in database   
	private	String  ST_Company;					//公司编号
	
	private	String	ST_TransSiteID;				//ID号      
	private	String	ST_Name;					//仓库名称          
	private	String	I_Type;						//1：仓库2：店面、专柜i
	
	private	String	I_Level;					//级别i     
	private	String	ST_Address;					//地点
	private	String	ST_Phone;					//电话
	private	String	ST_Attribute;				//仓库属性
	private	String	DA_BuildDate;				//建仓时间
	
	//in database  
	private	Integer I_ClerkCount;				//员工数i
	private	String	ST_Remark;					//备注
	                    
	                      
  	//in database 
  	private	Integer I_WareAttr;					//仓库性质i
  	private	String  ST_IFDELETE;				//是否已删除
                      
 	//in object                    
	private	String	employee_manager;		//负责人
	private	String 	  	ST_AreaID;			//所属地区        
	private	String	ST_OwnerName;               //业主名称	
	
	


	public void  TransSite(){
		
		}
	
	
	//set and get ST_TransSiteID method
	public void setTransSiteID(String TransSiteID){
		this.ST_TransSiteID=TransSiteID;
	}
	
	
	public String getTransSiteID(){
		return this.ST_TransSiteID;
	}

	
	//set and get ST_Name method	
	public void setName(String Name){
		this.ST_Name=Name;
	}
	
	
	public String getName(){
		return this.ST_Name;
	}
	
	
	
	////set and get ST_Address method
	public void setAddress(String Address){
		this.ST_Address=Address;
	}
	
	
	public String getAddress(){
		return this.ST_Address;
	}
	
		
	
	////set and get ST_AreaID  method
	public void setAreaID(String AreaID){
		this.ST_AreaID=AreaID;
	}
	
	
	public String getAreaID(){
		return this.ST_AreaID;
	}
	
	
	////set and get ST_Attribute  method
	public void setAttribute(String Attribute){
		this.ST_Attribute=Attribute;
	}
	
	
	public String getAttribute(){
		return this.ST_Attribute;
	}
	

	////set and get DA_BuildDate   method                    
	public void setBuildDate(String BuildDate){                  
		this.DA_BuildDate=BuildDate;                                
	}                                                       
	                                                        
	                                                        
	public String getBuildDate(){                             
		return this.DA_BuildDate;                                
	}                                                       
	                                                        
 
 
 
	////set and get I_Level    method   
	public void setLevel(String Level){  
		this.I_Level=Level;                
	}                                       
	                                         
	                                                                                                  
	public String getLevel(){                                                                      
		return this.I_Level;                                                                         
	}                                       
	
		
		
	//add database


	 ////set and get I_ClerkCount    method    
	public void setClerkCount(Integer ClerkCount){     
		this.I_ClerkCount=ClerkCount;                 
	}                                    
                                       
                                       
	public Integer getClerkCount(){           
		return this.I_ClerkCount;                
	}                                    
                                     

	////set and get I_WareAttr    method    
	public void setWareAttr(Integer WareAttr){     
		this.I_WareAttr=WareAttr;                 
	}                                    
                                     
                                     
	public Integer getWareAttr(){           
			return this.I_WareAttr;                
		}                                    
       
	////set and get ST_IFDELETE    method    
	public void setIFDELETE(String IFDELETE){     
		this.ST_IFDELETE=IFDELETE;                 
	}                                    
                                     
                                     
	public String getIFDELETE(){           
			return this.ST_IFDELETE;                
		}                                    
        
 
 
 	////set and get ST_Company     method         
 	public void setCompany(String Company){    
 		this.ST_Company=Company;                  
 	}                                         
                                               
                                               
 	public String getCompany(){               
 		return this.ST_Company;                  
 	}                        
     
     
 	
 	
 	////set and get ST_Phone     method         
 	public void setPhone(String Phone){    
     	this.ST_Phone=Phone;                  
     }                                         
 	                                          
 	                                          
 	public String getPhone(){               
     	return this.ST_Phone;                  
     }                                         
                                               
     

	////set and get ST_Remark   method         
	public void setRemark(String Remark){    
		this.ST_Remark=Remark;                  
	}                                         
                                              
                                              
	public String getRemark(){               
		return this.ST_Remark;                  
	}                                         
                                              
    
	////set and get employee_manager  method                        
	public void setManager(String manager){                       
		this.employee_manager=manager;                                     
	}                                                            
                                                                 
                                                                 
	public String getManager(){                                  
		return this.employee_manager;                                     
	}                                                            
                                                                 
    
    
    ////set and get I_Type      method                        
	public void setType(String  Type){                       
		this.I_Type=Type;                                     
	}                                                            
	                                                             
                                                                 
    public String getBackup(){                                  
		return this.I_Type;                                     
	}                                                            
	                                                             
    
    ////set and get ST_OwnerName      method        
    public void setOwnerName(String  OwnerName){        
    	this.ST_OwnerName=OwnerName;                     
    }                                         
                                             
                                              
    public String getOwnerName(){                
    	return this.ST_OwnerName;                   
    }                                         
	               
	               
	//=============================================================================
	//Name:getDetail(CMData data,String ST_SiteID)
    //Author:	LiangChengGou
    //Date:		2001-03-17
	//Discribtion:
	//			用户LOGOUT的记录保存.
	//ReturnValue:CM_OK---------successful
    //			CM_ERROR-----System ERROR
    //			CM_NOTFIND---Can not find this Site
    //warnning:Everyone before use  CMData must call this method 	
    //============================================================================== 
    
 public int GetDetail(CMData data,String ST_SiteID){
     
     if(ST_SiteID == null) return CM_IDEMPTY;      
	 if(ST_SiteID.trim() == "") return CM_IDEMPTY; 
    
     this.ST_TransSiteID=ST_SiteID;
    
     						
     
     String ST_Sql="SELECT COMP_ID,STOR_ID,STOR_NAME,"+
            "STOR_TYPE,STOR_LEVEL,STOR_ADDRESS,STOR_TELE,STOR_ATTR,"+
            "STOR_BIULD_DATE,STOR_CLERK_COUNT,STOR_MARK,STOR_WARE_ATTR,IF_DELETE,PERS_USERNAME,STOR_CITY,STOR_OWNER_NAME"+
            " FROM STORE WHERE STOR_ID='" + this.ST_TransSiteID + "' AND STOR_TYPE='"+this.I_Type+"'";
     
  
     
 	 CM_Log("select sql is:"+ST_Sql);
     
     ResultSet   resSet;
    	String s;
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return CM_ERROR;
	    	if(!resSet.next()){
	    		return CM_NOTFIND;
	    	} 
	    
	  //this.ST_Company=  resSet.getString("COMP_ID");                 		//公司编号                          
	  this.ST_TransSiteID=resSet.getString("STOR_ID");	               		//ID号        
	  this.ST_Name= 	  resSet.getString("STOR_NAME");               		//仓库名称                       
      this.I_Type= 	   	  resSet.getString("STOR_TYPE");               		//1：仓库2：店面、专柜i           
      this.I_Level = 	  resSet.getString("STOR_LEVEL");              		//级别i                          
      this.ST_Address=    resSet.getString("STOR_ADDRESS");	           		//地点                           
      this.ST_Phone	=     resSet.getString("STOR_TELE");	           		//电话                           
      this.ST_Attribute	= resSet.getString("STOR_ATTR");	           		//仓库属性                       
      this.DA_BuildDate = resSet.getString("STOR_BIULD_DATE");         		//建仓时间                       
      
      s	=	resSet.getString("STOR_CLERK_COUNT");
      this.I_ClerkCount = (s != null) ? new Integer(s) : null;	       		//员工数i                             
      
      this.ST_Remark = resSet.getString("STOR_MARK");					    //备注  
      
      s	=	resSet.getString("STOR_WARE_ATTR");	                                                     
      this.I_WareAttr = (s != null) ? new Integer(s) : null;	            //仓库性质i                                  
      
      //this.ST_IFDELETE= resSet.getString("IF_DELETE");                  	//是否已删                                   
      this.employee_manager=resSet.getString("PERS_USERNAME");                                                       
      //this.employee_manager=(Employee)resSet.getString("PERS_USERNAME");  //负责人工号              
      this.ST_AreaID = resSet.getString("STOR_CITY");                       //所属地区                                  
      this.ST_OwnerName=resSet.getString("STOR_OWNER_NAME");                //业主姓名                                                                        
                                                                                               
  			}                                                                                   
			catch (SQLException e)                                                      
			{
				//加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
				//CM_ERRORMSG = CM_GetMessage(ERROR_ID);
				return CM_ERROR;
			}
			return CM_OK;
	}                                                                                                                                                                                              
                                                                	
 
 
	//=============================================================================
	//Name:getDetailW(CMData data,String ST_SiteID)
    //Author:	WANGYUE
    //Date:		2001-05-27
	//Discribtion:
	//			用户LOGOUT的记录保存.
	//ReturnValue:CM_OK---------successful
    //			CM_ERROR-----System ERROR
    //			CM_NOTFIND---Can not find this Site
    //warnning:Everyone before use  CMData must call this method 	
    //============================================================================== 
    
 public int GetDetailW(CMData data,String ST_SiteID){
     
     if(ST_SiteID == null) return CM_IDEMPTY;      
	 if(ST_SiteID.trim() == "") return CM_IDEMPTY; 
    
     this.ST_TransSiteID=ST_SiteID;
    
     						
     
     String ST_Sql="SELECT COMP_ID,STOR_ID,STOR_NAME,"+
            "STOR_TYPE,STOR_LEVEL,STOR_ADDRESS,STOR_TELE,STOR_ATTR,"+
            "STOR_BIULD_DATE,STOR_CLERK_COUNT,STOR_MARK,STOR_WARE_ATTR,IF_DELETE,PERS_USERNAME,STOR_CITY,STOR_OWNER_NAME"+
            " FROM STORE WHERE STOR_ID=" + CM_setSQLString(this.ST_TransSiteID) ;
     
  
     
 	 CM_Log("select sql is:"+ST_Sql);
     
     ResultSet   resSet;
    	String s;
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return CM_ERROR;
	    	if(!resSet.next()){
	    		return CM_NOTFIND;
	    	} 
	    
	  //this.ST_Company=  resSet.getString("COMP_ID");                 		//公司编号                          
	  this.ST_TransSiteID=resSet.getString("STOR_ID");	               		//ID号        
	  this.ST_Name= 	  resSet.getString("STOR_NAME");               		//仓库名称                       
      this.I_Type= 	   	  resSet.getString("STOR_TYPE");               		//1：仓库2：店面、专柜i           
      this.I_Level = 	  resSet.getString("STOR_LEVEL");              		//级别i                          
      this.ST_Address=    resSet.getString("STOR_ADDRESS");	           		//地点                           
      this.ST_Phone	=     resSet.getString("STOR_TELE");	           		//电话                           
      this.ST_Attribute	= resSet.getString("STOR_ATTR");	           		//仓库属性                       
      this.DA_BuildDate = resSet.getString("STOR_BIULD_DATE");         		//建仓时间                       
      
      s	=	resSet.getString("STOR_CLERK_COUNT");
      this.I_ClerkCount = (s != null) ? new Integer(s) : null;	       		//员工数i                             
      
      this.ST_Remark = resSet.getString("STOR_MARK");					    //备注  
      
      s	=	resSet.getString("STOR_WARE_ATTR");	                                                     
      this.I_WareAttr = (s != null) ? new Integer(s) : null;	            //仓库性质i                                  
      
      //this.ST_IFDELETE= resSet.getString("IF_DELETE");                  	//是否已删                                   
      this.employee_manager=resSet.getString("PERS_USERNAME");                                                       
      //this.employee_manager=(Employee)resSet.getString("PERS_USERNAME");  //负责人工号              
      this.ST_AreaID = resSet.getString("STOR_CITY");                       //所属地区                                  
      this.ST_OwnerName=resSet.getString("STOR_OWNER_NAME");                //业主姓名                                                                        
                                                                                               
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
    Name             : Insert
    Function         : Process the Insert SQL Statement
    Parameter        : CMData:the datasource;
    Return           : Int;      success return 0, failed return others;
    Author           : liangchengguo
    Last Update Date : 20001-3-16 16:00
    */
	
	public int Insert(CMData data){
			
		if(this.ST_TransSiteID == null) return CM_IDEMPTY;      
		if(this.ST_TransSiteID.trim() == "") return CM_IDEMPTY; 
			
			
		//SELECT COMP_ID,STO_STOR_ID, 								
   
     	String ST_Sql ="INSERT INTO STORE(COMP_ID,STOR_ID,STO_STOR_ID,STOR_NAME,"+
          "STOR_TYPE,STOR_LEVEL,STOR_ADDRESS,STOR_TELE,STOR_ATTR,"+
          "STOR_BIULD_DATE,STOR_CLERK_COUNT,STOR_MARK,STOR_WARE_ATTR,PERS_USERNAME,STOR_CITY,STOR_OWNER_NAME) VALUES(";
   		
   		//STOR_CLERK_COUNT,STOR_WARE_ATTR
    


    	ST_Sql = ST_Sql + CM_setSQLString(this.ST_Company);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_TransSiteID);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_TransSiteID);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Name);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.I_Type);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.I_Level);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Address);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Phone);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(new Integer(this.ST_Attribute));
    	ST_Sql = ST_Sql + "," + CM_setSQLStringDate(this.DA_BuildDate);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.I_ClerkCount);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Remark);
		ST_Sql = ST_Sql + "," + CM_setSQLString(this.I_WareAttr);
		ST_Sql = ST_Sql + "," + CM_setSQLString(this.employee_manager);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_AreaID);
		ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_OwnerName);
				
		ST_Sql = ST_Sql + ")";
		
		CM_Log("sql is:"+ST_Sql);

			
		if (data.DBExecute(ST_Sql) != CM_OK){
			 data.DBRollback();
			 return CM_ERROR;
			 }
		else{
			 return CM_OK;}
	}
	
	
	
	
	
	
	/**
    Name             : Update
    Function         : Process the Update SQL Statement
    Parameter        : CMData:the datasource;
    Return           : Int;      success return 0, failed return others;
    Author           : liangchengguo
    Last Update Date : 20001-3-16 16:00
    */
	public int Update(CMData data ){
			
			if(this.ST_TransSiteID == null) return CM_IDEMPTY;      
			if(this.ST_TransSiteID.trim() == "") return CM_IDEMPTY; 		
			
	 String ST_Sql = "UPDATE STORE  SET ";
			ST_Sql =ST_Sql + " COMP_ID="+CM_setSQLString(this.ST_Company);
			ST_Sql =ST_Sql + ",STOR_ID=" +CM_setSQLString(this.ST_TransSiteID);
			ST_Sql =ST_Sql + ",STO_STOR_ID="+CM_setSQLString(this.ST_TransSiteID);
			ST_Sql =ST_Sql + ",STOR_NAME="+ CM_setSQLString(this.ST_Name);
            ST_Sql =ST_Sql + ",STOR_TYPE=" +CM_setSQLString(this.I_Type);
            ST_Sql =ST_Sql + ",STOR_LEVEL="+CM_setSQLString(this.I_Level);
            ST_Sql =ST_Sql + ",STOR_ADDRESS="+CM_setSQLString(this.ST_Address);
            ST_Sql =ST_Sql + ",STOR_TELE="+CM_setSQLString(this.ST_Phone);
            ST_Sql =ST_Sql + ",STOR_ATTR=" +CM_setSQLString(new Integer(this.ST_Attribute));
            ST_Sql =ST_Sql + ",STOR_BIULD_DATE="+CM_setSQLStringDate(this.DA_BuildDate);
            ST_Sql =ST_Sql + ",STOR_CLERK_COUNT="+CM_setSQLString(this.I_ClerkCount);
            ST_Sql =ST_Sql + ",STOR_MARK="+CM_setSQLString(this.ST_Remark);
            ST_Sql =ST_Sql + ",STOR_WARE_ATTR="+CM_setSQLString(this.I_WareAttr);
            ST_Sql =ST_Sql + ",PERS_USERNAME="+CM_setSQLString(this.employee_manager);
            ST_Sql =ST_Sql + ",STOR_CITY="+CM_setSQLString(this.ST_AreaID);
            ST_Sql =ST_Sql + ",STOR_OWNER_NAME="+CM_setSQLString(this.ST_OwnerName);
            ST_Sql =ST_Sql + " WHERE STOR_ID='" + this.ST_TransSiteID + "' AND STOR_TYPE='"+this.I_Type+"'";
  	  
  	  CM_Log("sql is:"+ST_Sql);

			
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
					
		if(this.ST_TransSiteID == null) return CM_IDEMPTY;        
		if(this.ST_TransSiteID.trim() == "") return CM_IDEMPTY; 	
		 
		String ST_Sql = "DELETE FROM STORE WHERE STOR_ID = '";
		ST_Sql = ST_Sql + this.ST_TransSiteID + "' AND  STOR_TYPE='"+this.I_Type+"'";
	    CM_Log("transSite delete is"+ST_Sql);
		
		if (data.DBExecute(ST_Sql) != CM_OK){
			
			ST_Sql="UPDATE STORE SET IF_DELETE="+CM_DELETE+"WHERE STOR_ID = '";
			ST_Sql = ST_Sql + this.ST_TransSiteID + "' AND  STOR_TYPE='"+this.I_Type+"'";
			CM_Log("transSite  ifdelete is "+ST_Sql);
			if (data.DBExecute(ST_Sql) != CM_OK)
			{
			data.DBRollback();
			return CM_ERROR;
			}
			return CM_OK;
			}
		else{
			return CM_OK;}
		
			
		/*用Store Produce实现的程序
				String ST_sql = "delete_employee(" 
					 + CM_setSQLString(this.ST_ID) + "'";
				
				if (data.DBCallProc(ST_Sql) != CM_OK)
					return CM_ERROR;
	  		else
					return CM_OK;
				
		*/
	}
	public int Delete(CMData data, String TransSiteID){
		this.ST_TransSiteID = TransSiteID;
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
