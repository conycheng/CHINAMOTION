/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//============================================================================
//          CMData ver 1.0
//author:	Liang Chengguo
//Date:		2001-03-07
//Discribtion:
//			This class is used for Data operation,
//			Every programer will use it to operate database,
//			This class can management the connection pool and SQL
//				transaction.
//============================================================================

package cm;        


import java.io.*;
import java.sql.*;
import java.util.*;
import javax.naming.*;
import javax.sql.*;
public class  CMData extends CMObj implements Serializable  {   
    
    private static Context ctx = null; 
       
    private static Hashtable ht = new Hashtable();
    
    private ResultSet   selectSet;        
    private Connection  thisConn;
    private Statement   thisState;
    private CallableStatement CState ;
    private String 	errmsg="No Error";
    private int 	updaterow;
/*
//=============================================================================
//Name:CMData.getStatement()
//Author:	Leon Shi
//Date:		2001-03-29
//Discribtion:
//			This Method just for datapool's connect.
//ReturnValue:thisStatement
//warnning:一般情况下不要使用该函数（除非使用存储过程）
//============================================================================== 
 	public Statement getStatement(){
 		return this.thisState;
 	}      */ 
//=============================================================================
//Name:CMData.DBConnect()<br>
//Author:	Liang Chengguo<br>
//Date:		2001-03-07<br>
//Discribtion:<br>
//			This Method just for datapool's connect.<br>
//ReturnValue:CM_OK---------successful<br>
//			CM_ERROR-----unsucessful<br>
//warnning:Everyone before use  CMData must call this method 	<br>
//==============================================================================
    
    public int DBConnect()
    {
   	
	   //this.ht.put(Context.INITIAL_CONTEXT_FACTORY,this.ST_Ctx);  
    	//this.ht.put(Context.PROVIDER_URL,this.ST_PortNumber);

   		try { 	
      		
      	/*this.ctx = new InitialContext(this.ht);    
  			javax.sql.DataSource ds = (javax.sql.DataSource) ctx.lookup (this.ST_Poolname);   
  			*/
  			//this.thisConn = this.dataSource.getConnection();
  			this.thisConn = super.connectionPool.getConnection();
  			this.thisConn.setAutoCommit(false);
  			this.thisState =this.thisConn.createStatement(); 
  			
            }
        catch (Exception e) {
         	this.errmsg=e.toString();
         	return CM_ERROR;
        } 
        return this.CM_OK;
  	}
  	
//=========================================
//Name:CMData.DBSelect()<br>
//Author:	Liang Chengguo<br>
//Date:		2001-03-07<br>
//Discribtion:<br>
//			This Method just for datapool's connect.<br>
//ReturnValue:RecordSet---------Select Result<br>
//			NULL-----unsucessful<br>
//warnning:Everyone before use  CMData must call this method 	<br>
//=========================================
  
    public  ResultSet DBSelect(String ST_SQL) 
    {    	
      	try 
      	{ 	
//super.CM_Log(ST_SQL);
         	this.selectSet = thisState.executeQuery(ST_SQL);
                  
      	} 
      	catch (Exception e) 
      	{
        	this.errmsg=e.toString();
         super.CM_Log(e.getMessage());        	
         	return null;
      	} 
      	return this.selectSet;
    } 
    
//=========================================
//Name:CMData.DBExecute()<br>
//Author:	Liang Chengguo<br>
//Date:		2001-03-07<br>
//Discribtion:<br>
//			This Method for executing a SQL String<br>
//ReturnValue:CM_OK---------successful<br>
//			CM_ERROR-----unsuccessful<br>
//=========================================   
    public  int  DBExecute(String strSQL) 
    {
      	try 
      	{
//super.CM_Log(strSQL);
      	 	this.updaterow=this.thisState.executeUpdate(strSQL);
      		
      	} 
      	catch (Exception e) {
         	this.errmsg=e.toString();
         	super.CM_Log(e.getMessage());        	
         	return this.CM_ERROR;
        } 
        return this.CM_OK;
     }



     
//=========================================
//Name:CMData.Callproc()<br>
//Author:	Liang Chengguo<br>
//Date:		2001-03-07<br>
//Discribtion:<br>
//			This Method for call procedure<br>
//ReturnValue:this.CState---------successful<br>
//			null-----unsuccessful<br>
//=========================================   
    public  CallableStatement  Callproc(String strSQL) 
    {
      	try 
      	{ 
      		
      		String ST_SQL="{call "+strSQL+"}";      
      		this.CState = this.thisConn.prepareCall(ST_SQL);

      	 	//this.updaterow=this.thisState.executeUpdate(strSQL);
      		
      	} 
      	catch (Exception e) {
         	this.errmsg=e.toString();
         	super.CM_Log(e.getMessage());        	
         	return  null;//this.CM_ERROR;
        } 
        return  this.CState;//this.CM_OK;
     }
          
//=========================================
//Name:CMData.DBCommit()<br>
//Author:	Liang Chengguo<br>
//Date:		2001-03-07<br>
//Discribtion:<br>
//			This Method for committing a transaction<br>
//ReturnValue:CM_OK---------successful<br>
//			CM_ERROR-----unsuccessful<br>
//warnning:Everyone must use this method to complate the transaction 	<br>
//=========================================         
     public  int  DBCommit() 
     {
      	try {
 
      	 	thisConn.commit();
      		
      	} catch (Exception e) {
         	this.errmsg=e.toString();
         	return this.CM_ERROR;
        } 
        return this.CM_OK;
     }
//=========================================
//Name:CMData.DBRollback()<br>
//Author:	Liang Chengguo<br>
//Date:		2001-03-07<br>
//Discribtion:<br>
//			This Method for committing a transaction<br>
//ReturnValue:CM_OK---------successful<br>
//			CM_ERROR-----unsuccessful<br>
//=========================================         
     public int DBRollback() 
     {
      	try {
 
      	 	thisConn.rollback();
      		
      	} catch (Exception e) {
         	this.errmsg=e.toString();
         	return this.CM_ERROR;
        } 
        return this.CM_OK;
     }
//=========================================
//Name:CMData.DBClose()<br>
//Author:	Shi Liang<br>
//Date:		2001-03-07<br>
//Discribtion:<br>
//			This Method for Close the Connection<br>
//ReturnValue:CM_OK---------successful<br>
//			CM_ERROR-----unsuccessful<br>
//=========================================    
     public int DBClose() 
     {
      	try {
      		
 		thisState.close();
      	 	thisConn.close();
      		
      	} catch (Exception e) {
         	this.errmsg=e.toString();
         	return this.CM_ERROR;
        } 
        return this.CM_OK;
     }
//=========================================
//Name:CMData.getDBError()<br>
//Author:	Shi Liang<br>
//Date:		2001-03-07<br>
//Discribtion:<br>
//			This Method for get DB Error Message<br>
//ReturnValue:String---------ErrorMessage<br>
//=========================================    

     public String getDBError()
     {
     	return this.errmsg;	
     }
     
}
