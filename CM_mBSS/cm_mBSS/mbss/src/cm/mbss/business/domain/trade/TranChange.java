/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.business.domain.trade;

import java.util.*;
import java.sql.*;
import cm.mbss.util.*;
import cm.util.*;
import cm.debug.*;
import cm.exception.*;

import java.math.*;

/**
@author Author
@see TranChange
@since 2003-01-03
@version 0.0.1
*/

public class TranChange extends java.lang.Object
{
  public TranChange() 
  {
  }

  //====attribute define begin=====
  public String tran_sn;
  public String table_name;
  public String column_name;
  public String source_value;
  public String target_value;

  
  

  //====attribute define End=====

  //====attribute's get set method Begin=====
  public String getTran_sn(){
    return this.tran_sn;
  }
  public void setTran_sn(String input){
    this.tran_sn = input;
  }
  public String getTable_name(){
    return this.table_name;
  }
  public void setTable_name(String input){
    this.table_name = input;
  }
  public String getColumn_name(){
    return this.column_name;
  }
  public void setColumn_name(String input){
    this.column_name = input;
  }
  public String getSource_value(){
    return this.source_value;
  }
  public void setSource_value(String input){
    this.source_value = input;
  }
  public String getTarget_value(){
    return this.target_value;
  }
  public void setTarget_value(String input){
    this.target_value = input;
  }
  //====attribute's get set method End=====


/**
描述：在数据库中插入一个关于tran_change的记录
@param CMData ---- datahandle 
@return Resultobj status = CM_Key.CM_OK or CM_Key.CM_ERROR
@version 0.0.1
@author Author
@since 2003-01-03
*/
  public Resultobj insert() throws CMException
  {
    Resultobj result = new Resultobj();
    CMData data = new CMData();
    Debugger.enter(this, "tran change insert .");
    try {
        data.DBConnect();
        String sql = "insert into TRAN_CHANGE (";
        sql += "TRAN_SN,TABLE_NAME,COLUMN_NAME,SOURCE_VALUE,TARGET_VALUE) values (";
        sql += Tools.CM_setSQLString((this.tran_sn==null)? null :new BigDecimal(this.tran_sn));
        sql += "," + Tools.CM_setSQLString(this.table_name);
        sql += "," + Tools.CM_setSQLString(this.column_name);
        sql += "," + Tools.CM_setSQLString(this.source_value);
        sql += "," + Tools.CM_setSQLString(this.target_value);
        sql += ")";
        result.setStatus(data.DBExecute(sql));
        
    } catch(Exception ee) {
        Debugger.write(ee, ee.getMessage()) ;
        throw new cm.exception.CMException(-1,ee.getMessage());
    } finally {
        data.DBClose();
        Debugger.exit(this) ;
    }
    
    return result;
  } 

/**
描述：在数据库中UPDATE 一个关于tran_change的记录
@param CMData ---- datahandle ,input_pk ----table_pk value
@return Resultobj status = CM_Key.CM_OK or CM_Key.CM_ERROR
@version 0.0.1
@author Author
@since 2003-01-03
*/
  /*public Resultobj  update(CMData data)
      throws SQLException 
  {
    Resultobj result = new Resultobj();
    String sql = "update tran_change";
    sql += " set TRAN_SN = " + Tools.CM_setSQLString((this.tran_sn==null)? null :new BigDecimal(this.tran_sn));
    sql += "," + " set TABLE_NAME = " + Tools.CM_setSQLString(this.table_name);
    sql += "," + " set COLUMN_NAME = " + Tools.CM_setSQLString(this.column_name);
    sql += "," + " set SOURCE_VALUE = " + Tools.CM_setSQLString(this.source_value);
    sql += "," + " set TARGET_VALUE = " + Tools.CM_setSQLString(this.target_value);
    sql += " where " + this.table_pk  + " = "+ Tools.CM_setSQLString((this.tran_sn==null)? null :new BigDecimal(this.tran_sn));
    result.setStatus(data.DBExecute(sql));
    return result;
  }
  */

/**
描述：在数据库中删除一个关于tran_change的记录
@param CMData ---- datahandle ,input_pk----主键的值
@return Resultobj status = CM_Key.CM_OK or CM_Key.CM_ERROR
@version 0.0.1
@author Author
@since 2003-01-03
*/
/*  public Resultobj  delete(CMData data,String input_pk)
      throws SQLException 
  {
    Resultobj result = new Resultobj();
    String sql = "delete from TRAN_CHANGE";
    sql += " where " +  this.table_pk  + " = " + Tools.CM_setSQLString(input_pk);
    result.setStatus(data.DBExecute(sql));
    return result;
  }
*/
/**
描述：通过表的PK从数据库中取出tran_change的一个记录
@param CMData ---- datahandle ,input_pk----主键的值
@return Resultobj status = CM_Key.CM_OK or CM_Key.CM_ERROR
@version 0.0.1
@author Author
@since 2003-01-03
*/
  public Resultobj getDetail(String tran_sn )
      throws CMException 
  {
    
    Resultobj result = new Resultobj();
    CMData data = new CMData();
    Debugger.enter(this, "getDetail ");
    try {
        data.DBConnect();
        String sql = "select A.TRAN_SN,A.TABLE_NAME,A.COLUMN_NAME,A.SOURCE_VALUE,A.TARGET_VALUE from tran_change A  where ";
        sql +=  " tran_sn = " + Tools.CM_setSQLString(this.tran_sn);
        result = data.DBSelect(sql,1);
    } catch (Exception e) {
        Debugger.write(e, e.getMessage());
        throw new cm.exception.CMException(-1,e.getMessage());
    } finally {
        
        data.DBClose();
        Debugger.exit(this);
        
    }
    return result;
  }

/**
描述：条件查询tran_change的多个记录
@param CMData ---- datahandle ,condition_str----查询条件
@return Resultobj 查询的结果，从Vector中可能取出
@version 0.0.1
@author Author
@since 2003-01-03
*/
  public Resultobj query(String condition_str)
      throws CMException 
  {
    Resultobj result = new Resultobj();
    CMData data = new CMData();
    Debugger.enter(this, "getDetail ");
    try {
        data.DBConnect();
        String sql = "select TRAN_SN,TABLE_NAME,COLUMN_NAME,SOURCE_VALUE,TARGET_VALUE from tran_change  where ";
        sql += condition_str;
        Debugger.write(sql);
        result = data.DBSelect(sql,1);
    } catch (Exception e) {
        Debugger.write(e, e.getMessage());
        throw new cm.exception.CMException(-1,e.getMessage());
    } finally {
        
        data.DBClose();
        Debugger.exit(this);
        
    }
    
    return result;
  }
}
