/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */


package com.cm.db;
import java.io.*;
import java.sql.*;
import java.util.*;
/**
 * @author 陈华权
 * @see CMDBObj
 * @since 2001-12-10
 * @version 1.0.1
 */
public abstract class CMData extends CMDBObj 
{
   
   public CMData() 
   {
   }
   
   /**
 
	  描述：   抽象方法，由于数据库的连接。
	  @return   0  -- 连接成功<br> -1 -- 连接失败<br>
	  @author        Huaquan.Chueng
	  @version 1.0   
	  @since 2001-07-01 
	 */
    
   public abstract int DBConnect()throws SQLException  ;
    
   /**
 
	  描述：   抽象方法，由于数据库的连接。
	  @param   host -- 数据库服务器名称<br> sid -- 数据库实例<br>userName -- 用户名<br> password -- 用户密码<br>
	  @return   0  -- 连接成功<br> -1 -- 连接失败<br>
	  @author        Huaquan.Chueng
	  @version 1.0   
	  @since 2001-07-01 
 	*/

   //public abstract int DBConnect(String host,String sid,String username,String password)throws SQLException  ;
    
   public  ResultSet DBSelect(String ST_SQL) 
    {    	
      	try 
      	{ 	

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
   /**
 
	  描述：   执行数据库查询。
	  @param   sql -- 查询语句
	  @return   Resultobj  -- 结果集
	  @author        Huaquan.Chueng
	  @version 1.0   
	  @since 2001-07-01 
	 */
  
    public  Resultobj DBSelect(String ST_SQL,boolean isCollection)  throws SQLException
    {    
         Resultobj result = new Resultobj();
      	try 
      	{ 	
         	this.selectSet = thisState.executeQuery(ST_SQL);
         	result = super.convertRes(this.selectSet);
            result.setStatus(super.CM_OK);
            
      	} catch(java.sql.SQLException sqlerr){
      	   
      	   this.errmsg=sqlerr.toString();
      	   
        	   result.setStatus(super.CM_ERROR);
            result.setErrMessage(this.errmsg);
            throw sqlerr;
      	} catch (Exception e) 
      	{
        	   this.errmsg=e.toString();
        	   result.setStatus(super.CM_ERROR);
            result.setErrMessage(this.errmsg);
            throw new SQLException(this.errmsg);
           
      	} 
      	return result;
    } 
    
	/**
	 
	  描述：   执行数据库修改（删除，更新）。
	  @param   sql -- 执行语句
	  @return   0 -- 执行成功 <br> -1 -- 执行失败
	  @author        Huaquan.Chueng
	  @version 1.0   
	  @since 2001-07-01 
	 */
    public  int  DBExecute(String strSQL)
    {
		try 
		{
		
		 	this.updaterow=this.thisState.executeUpdate(strSQL);
			
		} 
		catch (Exception e) {
			this.errmsg=e.toString();
			//throw new SQLException(this.errmsg);
			return super.CM_ERROR;
		} 
		return this.CM_OK;
    }



     
	/**
	 
	  描述：   准备CallableStatement 对象。
	  @param   sql -- 要准备的sql 语句。
	  @return   CallableStatement
	  @author        Huaquan.Chueng
	  @version 1.0   
	  @since 2001-07-01 
	 */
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
			//throw new SQLException(this.errmsg);
			return null;
		} 
		return  this.CState;//this.CM_OK;
	}
          
	/**
	 
	  描述：  数据库提交。
	  
	  @return   0 -- 提交成功 <br> -1 --提交失败
	  @author        Huaquan.Chueng
	  @version 1.0   
	  @since 2001-07-01 
	 */
   public  int  DBCommit()
	{
		try 
		{
	
		 	thisConn.commit();
			
		} catch (Exception e) {
	   	this.errmsg=e.toString();
	   	//throw new SQLException(this.errmsg);
	   	return this.CM_ERROR;
	  } 
	  return this.CM_OK;
	}
	
	/**
	
	描述：  数据库回滚。
	
	@return   0 -- 回滚成功 <br> -1 --回滚失败
	@author        Huaquan.Chueng
	@version 1.0   
	@since 2001-07-01 
	*/
  	public int DBRollback()
  	{
   	try {

   	 	thisConn.rollback();
   		
   	} catch (Exception e) {
      	this.errmsg=e.toString();
      	//throw new SQLException(this.errmsg);
      	return this.CM_ERROR;
     } 
     return this.CM_OK;
  	}
  	
	/**
	 
	  描述：  关闭数据库连接。
	  
	  @return   0 -- 关闭成功 <br> -1 --关闭失败
	  @author        Huaquan.Chueng
	  @version 1.0   
	  @since 2001-07-01 
	 */
	public int DBClose()
	{
		try 
		{
			
			thisState.close();
		 	thisConn.close();
			
		} catch (Exception e) {
	   	this.errmsg=e.toString();
	   //	throw new SQLException(this.errmsg);
	   	return this.CM_ERROR;
	  } 
	  return this.CM_OK;
	}
	/**
	 
	  描述：  取得数据库错误信息。
	  
	  @return  String -- 错误信息
	  @author        Huaquan.Chueng
	  @version 1.0   
	  @since 2001-07-01 
	 */

	public String getDBError()
	{
		return this.errmsg;	
	}
  // private static Context ctx = null; 
       
   private static Hashtable ht = new Hashtable();
    
	private ResultSet   selectSet;        
	protected  Connection  thisConn;
	protected  Statement   thisState;
	protected CallableStatement CState ;
	private String 	errmsg="No Error";
	private int 	updaterow;
	
	/**数据连接对象*/
    protected static javax.sql.DataSource dataSource = null;
}
