/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:/workproject/PRM/Java/com/cm/db/DBConnectFactory.java

package com.cm.db;

import java.util.*;
import java.sql.*;
/**
 * @author 
 * @see 
 * @since 
 * @version 
 */
public class DBConnectFactory extends CMDBObj 
{
   private CMData dbobj;
   
   public DBConnectFactory() 
   {
        
   }
   
   /**
    * @param db_name
    * @return CMData
    * @exception 
    * @author 
    * @deprecated 
    * @see 
    * @since 
    * @version 
    * @roseuid 3C4258100210
    */
   public CMData createCMData() 
   {
   	    String db_name = DBParam.CONNECTION_TYPE;
		if(db_name == null || db_name.equals("")){
			 dbobj = new CMOraData();
			
		}else if(db_name.equals("CM.ORACLE")){
		    dbobj = new CMOraData();
		}else if(db_name.equals("CM.ODBC")){
			dbobj = new CMODBCData();
		}else if(db_name.equals("CM.OTHERS")){
			dbobj = new CMOTHData();
		}else if(db_name.equals("CM.APPSERV")){
			dbobj = new CMWLSData();
		}
		return  dbobj;
   }
}
