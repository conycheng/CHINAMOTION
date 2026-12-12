/******************************************************************************************
/*                                                                                         
/*      Class Name      : Angency.class   			                                       
/*      Parent Class    : GroupCustomer	                                                   
/*      Related Class   :                                                                  
/*      Description     : Angency  分销商													
/*      Fields          : 			                          								
/*      Methods         :    																
/*
/*                                															
/*      Creator         : Wanzhong                                                         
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
/******************************************************************************************/

package cm.ebms.cmc.cmcbusobj.customer.group;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.customer.*;
import cm.*;
import cm.ebms.*;
import java.sql.*;
import java.util.*;

public class Angency extends  GroupCustomer  {
	private String ST_ID;
  	private String ST_Name;
  	private String ST_Address;
  	private String ST_LawPerson;
  	private String ST_ConnPerson;
  	private String ST_PhoneNo;
  	private String ST_Remark;
  	private String I_Level;
  
  	private int     i_RespCode;       //sp返回int
  	private String  ST_RespText;      //sp返回string
    
    
    
    
    public void setLevel(String i_Input){
    	this.I_Level =i_Input;
    }
    public String getLevel(){
    	return this.I_Level;
    }
    
    public void setID(String ST_Input){
    	this.ST_ID = ST_Input;
    }
    public String getID(){
    	return this.ST_ID;
    }
    
    public void setName(String ST_Input){
    	this.ST_Name = ST_Input;
    }
    public String getName(){
    	return this.ST_Name;
    }
    
    public void setAddress(String ST_Input){
    	this.ST_Address = ST_Input;
    }
    public String getAddress(){
    	return this.ST_Address;
    }
    
    public void setLawPerson(String ST_Input){
    	this.ST_LawPerson = ST_Input;
    }
    public String getLawPerson(){
    	return this.ST_LawPerson;
    }
    
    public void setConnPerson(String ST_Input){
    	this.ST_ConnPerson = ST_Input;
    }
    public String getConnPerson(){
    	return this.ST_ConnPerson;
    }
    
    public void setRemark(String ST_Input){
    	this.ST_Remark = ST_Input;
    }
    public String getRemark(){
    	return this.ST_Remark;
    }
    
    public void setPhoneNo(String ST_Input){
    	this.ST_PhoneNo = ST_Input;
    }
    public String getPhoneNo(){
    	return this.ST_ConnPerson;
    }
    
//=============================================================================
//Name:getDetail(CMData data)<br>
//		 getDetail(CMData data,String ST_INPUT)<br>
//Author:	WanZhong<br>
//Date:		2001-03-07<br>
//Discribtion:<br>
//			从数据库中取得分销商信息.<br>
//ReturnValue:CM_OK---------successful<br>
//			CM_ERROR-----System ERROR<br>
//			CM_NOTFIND---Can not find this Actor<br>
//warnning:Everyone before use  CMData must call this method 	<br>
//==============================================================================    
    public int getDetail(CMData data){
        String ST_Sql;
        ST_Sql = "SELECT AGENCY_SN,AGENCY_LEVEL,AGENCY_NAME,"
               + "AGENCY_ADDRESS,AGENCY_PRINCIPAL,AGENCY_LINKMAN,"
               + "AGENCY_TELE,AGENCY_FAX,AGENCY_EMAIL,AGENCY_MARK "
               + " FROM AGENCY WHERE AGENCY_SN='" + this.ST_ID + "'";
        ResultSet   resSet;
        String s;
        try{
            resSet = data.DBSelect(ST_Sql);
            if(resSet==null) return CM_ERROR;
            if(!resSet.next()){
                return CM_NOTFIND;
            }
            this.ST_ID=			resSet.getString("AGENCY_SN");
            this.I_Level=		resSet.getString("AGENCY_LEVEL");
      		//this.I_Level= 		(s != null) ? new Integer(s) : null;
            this.ST_Name=		resSet.getString("AGENCY_NAME");
            this.ST_Address=	resSet.getString("AGENCY_ADDRESS");
            this.ST_LawPerson=	resSet.getString("AGENCY_PRINCIPAL");
            this.ST_ConnPerson=	resSet.getString("AGENCY_LINKMAN");
            this.ST_PhoneNo=	resSet.getString("AGENCY_TELE");
            this.ST_Remark=		resSet.getString("AGENCY_MARK");
        }
        catch (SQLException e)
        { 
        }
    	return CM_OK;
    }
    
    public int getDetail(CMData data,String ST_Input){
        this.ST_ID = ST_Input;
        if(getDetail(data) != CM_OK)
            return CM_ERROR;
    	return CM_OK;
    }
    
    
    
    
//=============================================================================
//Name:Insert(CMData data)<br>
//		 update(CMData data)<br>
//		 delete(CMData data)<br>
//     delete(CMData data,String ST_INPUT)<br>
//Author:	WanZhong<br>
//Date:		2001-03-07<br>
//Discribtion:DataBase Operation :Update Delete Insert<br>
//ReturnValue:CM_OK---------successful<br>
//			CM_ERROR-----System ERROR<br>
//==============================================================================    
   public int Insert(CMData data){
	  
	  if(this.ST_ID == null) return CM_IDEMPTY;
	  if(this.ST_ID.trim() == "") return CM_IDEMPTY;
	 
	  String ST_Sql = "INSERT INTO AGENCY(AGENCY_SN,AGENCY_LEVEL,AGENCY_NAME,"+
	  				  "AGENCY_ADDRESS,AGENCY_PRINCIPAL,AGENCY_LINKMAN,"+	    
	                  "AGENCY_TELE,AGENCY_MARK) VALUES(";		    
	    //,AGENCY_FAX,AGENCY_EMAIL
   	  ST_Sql = ST_Sql +		  CM_setSQLString(this.ST_ID);
      ST_Sql = ST_Sql + "," + CM_setSQLString(this.I_Level);
      ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Name);
      ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Address);
      ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_LawPerson);
      ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_ConnPerson);
      ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_PhoneNo);
      ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Remark);
      ST_Sql = ST_Sql + ")";	    
	  CM_Log("Angency insert sql is:"+ST_Sql);
	  
	  try{  
	  
	  	 if (data.DBExecute(ST_Sql) != CM_OK){
			 data.DBRollback();
			 return CM_ERROR;
			 }
		 else{
			 return CM_OK;}
			 
	    /*CallableStatement spState;
	    spState=data.Callproc(ST_Sql);
	    spState.setString(1,this.ST_ID);
	    spState.setInt(2,this.I_Level.intValue());
	    spState.setString(3,this.ST_Name);
	    spState.setString(4,this.ST_Address);
	    spState.setString(5,this.ST_LawPerson);
	    spState.setString(6,this.ST_ConnPerson);
	    spState.setString(7,this.ST_PhoneNo);
	    spState.setString(8,this.ST_Remark);
	    spState.registerOutParameter(9, java.sql.Types.INTEGER);
	    spState.registerOutParameter(10,java.sql.Types.VARCHAR);
	    spState.execute();
	    this.i_RespCode = spState.getInt(9);
	    this.ST_RespText = spState.getString(10);
	    if(this.i_RespCode < 0) return CM_ERROR;
	    System.out.println("ok!");*/
	    
	  }
	  catch (Exception e) {
	    System.out.println("Error: " + e);
	    return CM_ERROR;
	  }
   }
   
   
   
	
   public int Update(CMData data){
	    if(this.ST_ID == null) return CM_IDEMPTY;
	    if(this.ST_ID.trim() == "") return CM_IDEMPTY;
	    String ST_Sql = " UPDATE AGENCY SET"
                     +"	AGENCY_LEVEL=    '" + this.I_Level + "'"   
                     +",AGENCY_NAME=     '" + this.ST_Name + "'"  
                     +",AGENCY_ADDRESS=  '" + this.ST_Address + "'"
                     +",AGENCY_PRINCIPAL='" + this.ST_LawPerson + "'"
                     +",AGENCY_LINKMAN=  '" + this.ST_ConnPerson + "'"
                     +",AGENCY_TELE=     '" + this.ST_PhoneNo + "'"
                     +",AGENCY_MARK=     '" + this.ST_Remark + "'"
                     +" WHERE AGENCY_SN ='" + this.ST_ID + "'";
	    if (data.DBExecute(ST_Sql) != CM_OK){
	      System.out.println(data.getDBError());
	      return CM_ERROR;
	    }
	    
	    return CM_OK;
	}
	
	
	
	
	public int Delete(CMData data){
		if(this.ST_ID == null) return CM_IDEMPTY;
		if(this.ST_ID.trim() == "") return CM_IDEMPTY;
		
		String ST_Sql = " DELETE FROM AGENCY "
                   +" WHERE AGENCY_SN = '" + this.ST_ID + "'";
	    	    	    
	    if (data.DBExecute(ST_Sql) != CM_OK){
	      System.out.println(data.getDBError());
	      return CM_ERROR;
	    }
	    
		return CM_OK;
	}
	
	
		
	public int Delete(CMData data, String ST_Input){
		this.ST_ID = ST_Input;
		return Delete(data);
	}
}
