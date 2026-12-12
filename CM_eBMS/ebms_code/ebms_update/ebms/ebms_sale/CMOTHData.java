/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:/workproject/PRM/Java/com/cm/db/CMOTHData.java

package com.cm.db;
import java.util.*;
import java.sql.*;

/**
 * @author 
 * @see 
 * @since 
 * @version 
 */
public class CMOTHData extends CMData 
{
   
   public CMOTHData() 
   {
	}
	public int DBConnect() throws SQLException{
		return super.CM_OK;
	}
	public int DBConnect(String host,String sid,String username,String password)throws SQLException
	{
		return super.CM_OK;
	}

}
