/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.util;
import cm.exception.*;
import java.util.*;

/**
 
  描述：   用来保存结果集。
  Copyright:     深圳润迅信息技术有限公司 Copyright (c) 2001
  @author        Huaquan.Chan
  @version 1.0   
  @since 2001-07-01 
 */

public class Resultobj extends Vector
{
    /**
     缺省构造函数
    */
    public Resultobj()
    {
        errorMessage = null;
    }
    /**
      取指定单元的值。
      @param   col -- 列数（从0开始）
               row -- 行数（从1开始）
      @return cellValue -- String
    */
    public String getCell(int col, int row)
    {
        String s[] = (String[])get(row);
        
        return s[col];
    }
    /**
      取指定单元的值。
      @param   col -- 字段名
               row -- 行数（从1开始）
      @return cellValue -- String
    */

    public String getCell(String colName, int Row)
    {
        for(int i = 0; i < Cols; i++)
        {
            String s[] = (String[])get(0);
            if(!colName.equalsIgnoreCase(s[i].trim()))
                continue;
            index = i;
            break;
        }

        String r[] = (String[])get(Row);
        return r[index];
    }
    /**
      取得结果集的列数。
      @return colCount -- int
    */
    public int getCols()
    {
        return Cols;
    }
    /**
      取得错误代码
      @return ErrorCode -- int
    */
    public int getErrCode()
    {
        return errorCode;
    }
    /**
      取得错误信息。
      @return errorMessage -- String
    */
    public String getErrMessage()
    {
        return errorMessage;
    }
    /**
      取得结果集的行数。
      @return rowCount -- int
    */
    public int getRows()
    {
        return Rows;
    }
    /**
      取得结果集当前状态。
      @return status -- int
    */
    public int getStatus()
    {
        return status;
    }

    public int getUserInt()
    {
        return userInt1;
    }

    public long getUserLong()
    {
        return userlong1;
    }

    public String getUserString1()
    {
        return userString1;
    }

    public String getUserString2()
    {
        return userString2;
    }

    public void setCols(int col)
    {
        Cols = col;
    }

    public void setErrCode(int ec)
    {
        errorCode = ec;
    }

    public void setErrMessage(String em)
    {
        errorMessage = em;
    }

    public void setRows(int row)
    {
        Rows = row;
    }
    /**
      设置结果集当前状态。
      @param stat int
    */
    public void setStatus(int stat)
    {
        status = stat;
    }

    public void setUserInt(int ui1)
    {
        userInt1 = ui1;
    }

    public void setUserLong(long ul)
    {
        userlong1 = ul;
    }

    public void setUserString1(String us1)
    {
        userString1 = us1;
    }

    public void setUserString2(String us2)
    {
        userString2 = us2;
    }
    public void setUserArray1(String[] us2)
    {
        this.userArray1= us2;
    }
    public String[] getUserArray1(){
    	return this.userArray1 ; 
    }
   
    
    private String[] userArray1;

    public int Rows;
    public int Cols;
    private int index;
    public int status;
    public String errorMessage;
    public int errorCode;
    public String userString1;
    public String userString2;
    public int userInt1;
    public long userlong1;
}