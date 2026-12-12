/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:/workproject/PRM/Java/com/cm/db/CMODBCData.java

package com.cm.db;
import java.util.*;
import java.sql.*;

/**
 * @author 
 * @see 
 * @since 
 * @version 
 */
public class CMODBCData extends CMData 
{
   
   public CMODBCData() 
   {
	}
	public int DBConnect() throws SQLException{
	    
		return this.DBConnect(DBParam.HOST,DBParam.SID, DBParam.USER_ID, DBParam.PASSWORD);
	}
	public int DBConnect(String host,String sid,String username,String password)throws SQLException
	{   
	    try {
	        Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
	        String url = "jdbc:odbc:" + host;
		    super.thisConn = DriverManager.getConnection(url,username,password);
		    super.thisState = super.thisConn.createStatement();
		} catch(ClassNotFoundException er) {
		    return super.CM_ERROR;    
		}
		return super.CM_OK;
	}

}
