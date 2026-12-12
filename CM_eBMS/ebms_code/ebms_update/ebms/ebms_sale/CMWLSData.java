/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:/workproject/PRM/Java/com/cm/db/CMOraData.java

package com.cm.db;
import java.util.*;
import java.sql.*;
import javax.sql.*;        // Package for JDBC extension API
import javax.naming.*;

/**
 
  描述：   实现CMData 的抽象方法。处理与应用服务器数据源的连接。<br>
  Copyright:     深圳润迅信息技术有限公司 Copyright (c) 2001
  @author        Huaquan.Chueng
  @version 1.0   
  @since 2001-07-01 
 */
public class CMWLSData extends CMData 
{
	
   
    
    public CMWLSData() 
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
        try {
            if(super.dataSource == null){
                Hashtable ht = new Hashtable();
                ht.put(Context.INITIAL_CONTEXT_FACTORY,DBParam.ST_Ctx);  
                ht.put(Context.PROVIDER_URL,DBParam.ST_PortNumber);
    	        Context ctx = new InitialContext(ht);    
                super.dataSource = (javax.sql.DataSource) ctx.lookup (DBParam.ST_Poolname);   
            }
            super.thisConn = super.dataSource.getConnection();
            super.thisState = super.thisConn.createStatement();
        }catch(NamingException ee ) {
            ee.printStackTrace();
            return CM_ERROR;    
        }
        return CM_OK;
    }
}
