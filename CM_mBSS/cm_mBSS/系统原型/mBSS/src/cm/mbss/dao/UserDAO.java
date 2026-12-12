/*﻿/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */


package cm.mbss.dao;


import java.util.Collection;
import java.util.Iterator;
import java.util.Date;
import java.util.Locale;
import java.sql.*;



public class UserDAO {

    public boolean insert(String user,String password) throws Exception {
        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		  String urlstr = "jdbc:oracle:thin:@[REDACTED_IP]:1521:[REDACTED_SID]";
		  Connection conn =DriverManager.getConnection (urlstr,__SET_AT_DEPLOY__, __SET_AT_DEPLOY__);
		  Statement stmt  = conn.createStatement();
		  stmt.executeUpdate("insert into mBSS values('" + user + "','" + password + "')");
		  return true;
     }
}
