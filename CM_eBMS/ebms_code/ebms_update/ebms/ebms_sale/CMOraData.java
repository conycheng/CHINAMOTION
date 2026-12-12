/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:/workproject/PRM/Java/com/cm/db/CMOraData.java

package com.cm.db;
import java.util.*;
import java.sql.*;
import javax.sql.*;        // Package for JDBC extension API
import oracle.jdbc.pool.*;


/**
 
  描述：   实现CMData 的抽象方法。处理与Oracle 数据库的连接。<br>
  Copyright:     深圳润迅信息技术有限公司 Copyright (c) 2001
  @author        Huaquan.Chueng
  @version 1.0   
  @since 2001-07-01 
 */
public class CMOraData extends CMData 
{
	private static  PooledConnection  m_connectionPool = null;
    
   /**
 
      描述：   构造函数。
      @param   host -- 数据库服务器名称<br> sid -- 数据库实例<br>userName -- 用户名<br> password -- 用户密码<br>
      
      @author        Huaquan.Chueng
      @version 1.0   
      @since 2001-07-01 
      */
    public CMOraData(String host,String sid,String username,String password){
    	
    }
    
    public CMOraData() 
    {
    }
    /**
 
      描述：   抽象方法，由于数据库的连接。
      @return   0  -- 连接成功<br> -1 -- 连接失败<br>
      @author        Huaquan.Chueng
      @version 1.0   
      @since 2001-07-01 
     */
    public int DBConnect() throws SQLException{
    	return this.DBConnect(DBParam.HOST,DBParam.SID,DBParam.USER_ID,DBParam.PASSWORD);
    }
    
    /**
 
      描述：   抽象方法，由于数据库的连接。
      @param   host -- 数据库服务器名称<br> sid -- 数据库实例<br>userName -- 用户名<br> password -- 用户密码<br>
      @return   0  -- 连接成功<br> -1 -- 连接失败<br>
      @author        Huaquan.Chueng
      @version 1.0   
      @since 2001-07-01 
      */
    public int DBConnect(String host,String sid,String username,String password)throws SQLException
    {
    	
		try {
		    System.out.println("m_connectionPool : " + m_connectionPool );
			if(m_connectionPool==null){
			System.out.println("In create pool"); 
				OracleConnectionPoolDataSource l_ocpds =
	                                          new OracleConnectionPoolDataSource();
	
	        
	         String l_url = "jdbc:oracle:thin:@" + host + ":" + sid ;
	         l_ocpds.setURL(l_url);
	         l_ocpds.setUser(username);
	
	        
	         l_ocpds.setPassword(password);
	         m_connectionPool = l_ocpds.getPooledConnection();
         }
         if (m_connectionPool != null )
            System.out.println("Connection Pool Created");
            
         super.thisConn = m_connectionPool.getConnection();
         super.thisConn.setAutoCommit(false);
         super.thisState = super.thisConn.createStatement();
         System.out.println(super.thisConn);
      }catch(Exception e){
      	e.printStackTrace();
      	return super.CM_ERROR;
   	  }finally {
       		
      }
      return super.CM_OK;
    }
    
    
   
}
