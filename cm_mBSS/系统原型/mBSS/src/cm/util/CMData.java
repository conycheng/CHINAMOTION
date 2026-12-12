/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.util;

import java.io.*;
import java.sql.*;
import java.util.*;
import javax.naming.*;
import cm.exception.CMException;

public class  CMData 
{   
    
    private static Context ctx = null; 
       
    private static Hashtable ht = new Hashtable();
    
    private ResultSet   selectSet;        
    private Connection  thisConn;
    private Statement   thisState;
    private CallableStatement CState ;
    private String 	errmsg="No Error";
    private int 	updaterow;
    
    //private Log theLog;
    
    public CMData(){
        //this.theLog = LogFactory.getInstance(CM_Key.FILELOG);
    }
    public int DBConnect() throws CMException
    {
   	
   		return this.DBConnect("UASDataSource");

   		
  	}
  	
  	public int DBConnect(String dataSourceName) throws CMException
    {
   	

   		try { 	
      		
  			//this.thisConn = super.dataSource.getConnection();
  			
  				Hashtable ht = new Hashtable();
            ht.put(Context.INITIAL_CONTEXT_FACTORY,"weblogic.jndi.WLInitialContextFactory");  
            System.out.println("begin connect to database server ......");
            ht.put(Context.PROVIDER_URL,"t3://localhost:7001");
            Context ctx = new InitialContext(ht);    
     
            System.out.println("please wait ......");
            
            javax.sql.DataSource dataSource1 = (javax.sql.DataSource) ctx.lookup (dataSourceName);
            System.out.println("complete connect to database server"); 
  			
  			this.thisConn = dataSource1.getConnection(); 
  		
  			//this.thisConn.setAutoCommit(false);
  			this.thisState =this.thisConn.createStatement(); 
  			
            }
        catch (Exception e) {
         	/*
         	this.errmsg=e.toString();
         	return CM_Key.CM_ERROR;
         	*/
         	throw new CMException(-1,e.getMessage(),e);
        } 
        return CM_Key.CM_OK;
  	}
  	
  	
    public  ResultSet DBSelect(String ST_SQL)throws CMException 
    {    	
      	try 
      	{ 	
         	this.selectSet = thisState.executeQuery(ST_SQL);
                  
      	} 
      	catch (Exception e) 
      	{
        	this.errmsg=e.toString();
         //theLog.print(e.getMessage());    
            throw new CMException(-2,e.getMessage(),e);
         	//return null;
      	} 
      	return this.selectSet;
    } 
    
    
    
    public Resultobj DBSelect(String ST_SQL,int mode) throws CMException
    {    	
        Resultobj obj = new Resultobj();
      	try 
      	{ 	
         	this.selectSet = thisState.executeQuery(ST_SQL);
         	ComFunc f = new ComFunc();
         	obj = f.convertRes(this.selectSet);
         	obj.setStatus(CM_Key.CM_OK);
                  
      	} 
      	catch (Exception e) 
      	{
        	this.errmsg=e.toString();
         //theLog.print(e.getMessage());        	
         	obj.setStatus(CM_Key.CM_ERROR);
         	obj.setErrMessage(e.getMessage());
         	throw new CMException(-2,e.getMessage(),e);
      	} 
      	return obj;
    } 
    
    public  int  DBExecute(String strSQL) throws CMException
    {
      	try 
      	{

      	 	this.updaterow=this.thisState.executeUpdate(strSQL);
      		
      	} 
      	catch (Exception e) {
         	this.errmsg=e.toString();
         	//theLog.print(e.getMessage());        	
         	throw new CMException(-2,e.getMessage(),e);
         	//return CM_Key.CM_ERROR;
        } 
        return CM_Key.CM_OK;
     }



     
    public  CallableStatement  Callproc(String strSQL) throws CMException
    {
      	try 
      	{ 
      		
      		String ST_SQL="{call "+strSQL+"}";      
      		this.CState = this.thisConn.prepareCall(ST_SQL);

      		
      	} 
      	catch (Exception e) {
         	this.errmsg=e.toString();
         	//theLog.print(e.getMessage());        	
         	//return  null;//this.CM_ERROR;
         	throw new CMException(-2,e.getMessage(),e);
        } 
        return  this.CState;//this.CM_OK;
     }
          
     public  int  DBCommit() throws CMException
     {
      	try {
 
      	 	thisConn.commit();
      		
      	} catch (Exception e) {
         	this.errmsg=e.toString();
         	//return CM_Key.CM_ERROR;
         	throw new CMException(-2,e.getMessage(),e);
        } 
        return CM_Key.CM_OK;
     }
     
     public int DBRollback() throws CMException
     {
      	try {
 
      	 	thisConn.rollback();
      		
      	} catch (Exception e) {
         	this.errmsg=e.toString();
         	throw new CMException(-2,e.getMessage(),e);
         	//return CM_Key.CM_ERROR;
        } 
        return CM_Key.CM_OK;
     }

     public int DBClose() throws CMException
     {
      	try {
      		
 		thisState.close();
      	 	thisConn.close();
      		
      	} catch (Exception e) {
         	this.errmsg=e.toString();
         	//return CM_Key.CM_ERROR;
         	throw new CMException(-2,e.getMessage(),e);
        } 
        return CM_Key.CM_OK;
     }

     public String getDBError()
     {
     	return this.errmsg;	
     }
     
}
