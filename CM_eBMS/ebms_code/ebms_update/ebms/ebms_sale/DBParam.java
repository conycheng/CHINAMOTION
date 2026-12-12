/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package com.cm.db;
import java.sql.*;
import java.math.BigDecimal;
import java.io.*;
public class DBParam extends CMDBObj {
     //定义数据库的连接方式。
    public static String CONNECTION_TYPE = "CM.ORACLE";
    
    //以下针对JDBC DRVIER
    public static String HOST = "__SET_AT_DEPLOY_IP__:1521";// 对ORACLE 数据库有用
    public static String SID = "cmcdevp";// 对ORACLE 数据库有用
    public static String USER_ID = "__SET_AT_DEPLOY__";
    public static String PASSWORD = "__SET_AT_DEPLOY__";
    
    
    //以下针对应用服务器
    public static String ST_PortNumber = "t3://__SET_AT_DEPLOY_IP__:8001";
    /**连接池定义*/
    public static String ST_Poolname = "gsmServicePool";
    public static String ST_Ctx="weblogic.jndi.WLInitialContextFactory";

}