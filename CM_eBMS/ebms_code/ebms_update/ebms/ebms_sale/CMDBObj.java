/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:/workproject/PRM/Java/com/cm/db/CMDBObj.java

package com.cm.db;

import com.cm.CMObj;
//import java.util.*;
import java.sql.*;
import java.math.BigDecimal;
import java.io.*;
/**
 * @author 
 * @see 
 * @since 
 * @version 
 */
public class CMDBObj extends CMObj 
{
   
   public CMDBObj() 
   {
   }
	/**
      把java.sql.ResultSet 结果集 转换为cm.Resultobj 结果集
      @param java.sql.ResultSet res
      @return cm.Resultobj result
      @exception java.sql.SQLException
   */
   public Resultobj convertRes(ResultSet rs) throws SQLException
   {

      Resultobj result = new Resultobj();
      try {
      ResultSetMetaData rsmd = rs.getMetaData();
      int rows= 0 ;
      int cols = rsmd.getColumnCount();
      String s[] = new String[cols];
      for(int i = 1; i <= cols; i++)
      {
         s[i - 1] = rsmd.getColumnLabel(i);
      }

      result.addElement(s);
      for(rows++; rs.next(); rows++)
      {
         s = new String[cols];
         for(int i = 1; i <= cols; i++)
         {
             s[i - 1] = helper(rs, rsmd.getColumnType(i), i);
         }

         result.addElement(s);
      }

      result.setCols(cols);
      result.setRows(rows);
      }catch (Exception e) {
         throw new SQLException(e.getMessage());
      }

      return result;
   }
   
   private String helper(ResultSet rs, int dataType, int col)
        throws SQLException
   {
        String retValue = null;
        switch(dataType)
        {
        default:
            break;

        case 91: // '['
            Date date = rs.getDate(col);
            if(date != null)
                retValue = date.toString();
            break;

        case 92: // '\\'
            Time time = rs.getTime(col);
            if(time != null)
                retValue = time.toString();
            break;

        case 93: // ']'
            Timestamp timestamp = rs.getTimestamp(col);
            if(timestamp != null)
                retValue = timestamp.toString();
            break;

        case -1:
        case 1: // '\001'
        case 12: // '\f'
            retValue = rs.getString(col);
            break;

        case 2: // '\002'
        case 3: // '\003'
            BigDecimal numeric = rs.getBigDecimal(col, 10);
            if(numeric != null)
                retValue = numeric.toString();
            break;

        case -7:
            boolean bit = rs.getBoolean(col);
            Boolean boolObj = new Boolean(bit);
            retValue = boolObj.toString();
            break;

        case -6:
            byte tinyint = rs.getByte(col);
            Integer intObj = new Integer(tinyint);
            retValue = intObj.toString();
            break;

        case 5: // '\005'
            short smallint = rs.getShort(col);
            intObj = new Integer(smallint);
            retValue = intObj.toString();
            break;

        case 4: // '\004'
            int integer = rs.getInt(col);
            intObj = new Integer(integer);
            retValue = intObj.toString();
            break;

        case -5:
            long bigint = rs.getLong(col);
            Long longObj = new Long(bigint);
            retValue = longObj.toString();
            break;

        case 7: // '\007'
            float real = rs.getFloat(col);
            Float floatObj = new Float(real);
            retValue = floatObj.toString();
            break;

        case 6: // '\006'
        case 8: // '\b'
            double longreal = rs.getDouble(col);
            Double doubleObj = new Double(longreal);
            retValue = doubleObj.toString();
            break;

        case -4:
        case -3:
        case -2:
            byte binary[] = rs.getBytes(col);
            if(binary != null)
                retValue = new String(binary);
            break;
        }
        return retValue;
    }
    
       
    
}
