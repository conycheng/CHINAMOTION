/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.business.domain.conf;

import java.util.*;
import java.sql.*;
import cm.mbss.util.*;
import cm.util.*;
import cm.exception.*;
import cm.debug.*;

/**
@author Author
@see TransFeeItems
@since 2003-01-03
@version 0.0.1
*/


public class TransFeeItems extends java.lang.Object
{
  public TransFeeItems()
  {
  }

  public FeeItems aFeeItems;

  public TransFeeItems(String tran_type)
  {
    this.tran_type = tran_type ;
  }

  //====attribute define begin=====
  public String fee_type;
  public String tran_type;

  private String table_pk = "pk_column_name";

  //====attribute define End=====

  //====attribute's get set method Begin=====
  public String getFee_type(){
    return this.fee_type;
  }
  public void setFee_type(String input){
    this.fee_type = input;
  }
  public String getTran_type(){
    return this.tran_type;
  }
  public void setTran_type(String input){
    this.tran_type = input;
  }
  //====attribute's get set method End=====


/**
描述：在数据库中插入一个关于tran_type_det的记录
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
    Debugger.enter(this,"insert()");
    try {
    String sql = "insert into TRAN_TYPE_DET (";
    sql += "FEE_TYPE,TRAN_TYPE) values (";
    sql += Tools.CM_setSQLString(this.fee_type);
    sql += "," + Tools.CM_setSQLString(this.tran_type);
    sql += ")";
    data.DBConnect();
    result.setStatus(data.DBExecute(sql));
    return result;
    } catch (Exception ee) {
    Debugger.write(ee,ee.getMessage());
    throw new CMException(-1,ee.getMessage());
    } finally {
     data.DBClose();
     Debugger.exit(this);
    }
  }

/**
描述：在数据库中UPDATE 一个关于tran_type_det的记录
@param CMData ---- datahandle ,input_pk ----table_pk value
@return Resultobj status = CM_Key.CM_OK or CM_Key.CM_ERROR
@version 0.0.1
@author Author
@since 2003-01-03
*/
  public Resultobj  update()
      throws CMException
  {
    Resultobj result = new Resultobj();
    CMData data = new CMData();
    Debugger.enter(this,"insert()");
    try {
    String sql = "update tran_type_det";
    sql += " set FEE_TYPE = " + Tools.CM_setSQLString(this.fee_type);
    sql += "," + " set TRAN_TYPE = " + Tools.CM_setSQLString(this.tran_type);
    /**注意:这里可能要做一些调整！！
            这里假设Table的主键是第一个列名：fee_type
            如果不是则需要改为正确的主键*/
    sql += " where " + this.table_pk  + " = "+ Tools.CM_setSQLString(this.fee_type);
    data.DBConnect();
    result.setStatus(data.DBExecute(sql));
    return result;
    } catch (Exception ee) {
    Debugger.write(ee,ee.getMessage());
    throw new CMException(-1,ee.getMessage());
    } finally {
     data.DBClose();
     Debugger.exit(this);
    }
  }

/**
描述：在数据库中删除一个关于tran_type_det的记录
@param CMData ---- datahandle ,input_pk----主键的值
@return Resultobj status = CM_Key.CM_OK or CM_Key.CM_ERROR
@version 0.0.1
@author Author
@since 2003-01-03
*/
  public Resultobj  delete(String input_pk)
      throws CMException
  {
    Resultobj result = new Resultobj();
    CMData data = new CMData();
    Debugger.enter(this,"insert()");
    try {
    String sql = "delete from TRAN_TYPE_DET";
    sql += " where " +  this.table_pk  + " = " + Tools.CM_setSQLString(input_pk);
    data.DBConnect();
    result.setStatus(data.DBExecute(sql));
    return result;
    } catch (Exception ee) {
    Debugger.write(ee,ee.getMessage());
    throw new CMException(-1,ee.getMessage());
    } finally {
     data.DBClose();
     Debugger.exit(this);
    }
  }

/**
描述：通过表的PK从数据库中取出tran_type_det的一个记录
@param CMData ---- datahandle ,input_pk----主键的值
@return Resultobj status = CM_Key.CM_OK or CM_Key.CM_ERROR
@version 0.0.1
@author Author
@since 2003-01-03
*/
  public Resultobj getDetail(String input_pk)
      throws CMException
  {
    Resultobj result = new Resultobj();
    CMData data = new CMData();
    Debugger.enter(this,"insert()");
    try {
    String sql = "select A.FEE_TYPE,A.TRAN_TYPE from tran_type_det A  where ";
    sql +=  this.table_pk  + " = " + Tools.CM_setSQLString(input_pk);
    data.DBConnect();
    result = data.DBSelect(sql,1);
    if(result.getStatus() != CM_Key.CM_OK)
      throw new CMException(10);
    if(result.getRows() < 2)
    {
    	throw new CMException(11);
    }
    this.fee_type = result.getCell(0,1);
    this.tran_type = result.getCell(1,1);
    this.aFeeItems = new FeeItems(this.fee_type);
    aFeeItems.getDetail();

    return result;
    } catch (Exception ee) {
    Debugger.write(ee,ee.getMessage());
    throw new CMException(-1,ee.getMessage());
    } finally {
     data.DBClose();
     Debugger.exit(this);
    }
  }

/**
描述：条件查询tran_type_det的多个记录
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
    Resultobj res = new Resultobj();
    CMData data = new CMData();
    Debugger.enter(this,"query()");
    try {
        String sql = "select A.FEE_TYPE,A.TRAN_TYPE from tran_type_det A where ";
        sql += condition_str;
        data.DBConnect();
        Debugger.write(sql);
        result = data.DBSelect(sql,1);
        if(result.getStatus() != CM_Key.CM_OK)
        throw new CMException(10);
        if(result.getRows() < 2)
        {
    	    throw new CMException(11);
        }

        res.setStatus(CM_Key.CM_OK);

        for(int i = 0;i < result.getRows() - 1; i++)
        {
    	    TransFeeItems newclass = new TransFeeItems();
    	    newclass.fee_type = result.getCell(0,i+1);
    	    newclass.tran_type = result.getCell(1,i+1);
            res.addElement(newclass);
        }

    } catch (Exception ee) {
    Debugger.write(ee,ee.getMessage());
    throw new CMException(-1,ee.getMessage());
    } finally {
     data.DBClose();
     Debugger.exit(this);
    }
    return res;
  }
}
