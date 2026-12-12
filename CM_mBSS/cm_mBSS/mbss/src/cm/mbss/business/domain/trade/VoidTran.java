/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.business.domain.trade;

import java.util.*;
import java.sql.*;
import cm.exception.*;
import cm.debug.*;
import cm.mbss.util.*;
import cm.util.*;

import java.math.*;


/**
@author Author
@see VoidTran
@since 2003-01-07
@version 0.0.1
*/

public class VoidTran extends java.lang.Object
{
  public VoidTran() 
  {
  }

  //====attribute define begin=====
  public String tran_sn;
  public String opr_id;
  public String company_id;
  public String site_id;
  public String void_sn;
  public String memo;

  
  private String table_pk = "tran_sn";

  //====attribute define End=====

  //====attribute's get set method Begin=====
  public String getTran_sn(){
    return this.tran_sn;
  }
  public void setTran_sn(String input){
    this.tran_sn = input;
  }
  public String getOpr_id(){
    return this.opr_id;
  }
  public void setOpr_id(String input){
    this.opr_id = input;
  }
  public String getCompany_id(){
    return this.company_id;
  }
  public void setCompany_id(String input){
    this.company_id = input;
  }
  public String getSite_id(){
    return this.site_id;
  }
  public void setSite_id(String input){
    this.site_id = input;
  }
  public String getVoid_sn(){
    return this.void_sn;
  }
  public void setVoid_sn(String input){
    this.void_sn = input;
  }
  public String getMemo(){
    return this.memo;
  }
  public void setMemo(String input){
    this.memo = input;
  }
  //====attribute's get set method End=====


/**
描述：在数据库中插入一个关于void_trans的记录
@param CMData ---- datahandle 
@return Resultobj status = CM_Key.CM_OK or CM_Key.CM_ERROR
@version 0.0.1
@author Author
@since 2003-01-07
*/
  public Resultobj insert() throws CMException
  {
    Resultobj result = new Resultobj();
    CMData data = new CMData();
    Debugger.enter(this,"insert()");
    try {
        String sql = "insert into VOID_TRANS (";
        sql += "TRAN_SN,OPR_ID,COMPANY_ID,SITE_ID,VOID_SN,MEMO) values (";
        sql += Tools.CM_setSQLString((this.tran_sn==null)? null :new BigDecimal(this.tran_sn));
        sql += "," + Tools.CM_setSQLString(this.opr_id);
        sql += "," + Tools.CM_setSQLString(this.company_id);
        sql += "," + Tools.CM_setSQLString(this.site_id);
        sql += "," + Tools.CM_setSQLString((this.void_sn==null)? null :new BigDecimal(this.void_sn));
        sql += "," + Tools.CM_setSQLString(this.memo);
        sql += ")";
        Debugger.write(sql);
        data.DBConnect();
        result.setStatus(data.DBExecute(sql));
        return result;
    } catch (Exception ee) {
        Debugger.write(ee,ee.getMessage());
        if(ee instanceof cm.exception.CMException) {
        throw (CMException)ee;
        }else {
        throw new CMException(-1,ee.getMessage());
        }
    } finally {
        data.DBClose(); 
        Debugger.exit(this); 
    } 
  } 

/**
描述：在数据库中UPDATE 一个关于void_trans的记录
@param CMData ---- datahandle ,input_pk ----table_pk value
@return Resultobj status = CM_Key.CM_OK or CM_Key.CM_ERROR
@version 0.0.1
@author Author
@since 2003-01-07
*/
  public Resultobj  update(VoidTran aVoidTran)
      throws CMException 
  {
    Resultobj result = new Resultobj();
    CMData data = new CMData();
    Debugger.enter(this,"update()");
    try {
        String sql = "update void_trans";
        sql += " set TRAN_SN = " + Tools.CM_setSQLString((this.tran_sn==null)? null :new BigDecimal(this.tran_sn));
        sql += "," + " set OPR_ID = " + Tools.CM_setSQLString(this.opr_id);
        sql += "," + " set COMPANY_ID = " + Tools.CM_setSQLString(this.company_id);
        sql += "," + " set SITE_ID = " + Tools.CM_setSQLString(this.site_id);
        sql += "," + " set VOID_SN = " + Tools.CM_setSQLString((this.void_sn==null)? null :new BigDecimal(this.void_sn));
        sql += "," + " set MEMO = " + Tools.CM_setSQLString(this.memo);
        sql += " where " + this.table_pk  + " = "+ Tools.CM_setSQLString((this.tran_sn==null)? null :new BigDecimal(this.tran_sn));
        Debugger.write(sql);
        data.DBConnect();
        result.setStatus(data.DBExecute(sql));
        return result;
    } catch (Exception ee) {
        Debugger.write(ee,ee.getMessage());
        if(ee instanceof cm.exception.CMException) {
        throw (CMException)ee;
        }else {
        throw new CMException(-1,ee.getMessage());
        }
    } finally {
        data.DBClose(); 
        Debugger.exit(this); 
    } 
  }

/**
描述：在数据库中删除一个关于void_trans的记录
@param CMData ---- datahandle ,input_pk----主键的值
@return Resultobj status = CM_Key.CM_OK or CM_Key.CM_ERROR
@version 0.0.1
@author Author
@since 2003-01-07
*/
  public Resultobj  delete(String input_pk)
      throws CMException 
  {
    Resultobj result = new Resultobj();
    CMData data = new CMData();
    Debugger.enter(this,"delete()");
    try {
        String sql = "delete from VOID_TRANS";
        sql += " where " +  this.table_pk  + " = " + Tools.CM_setSQLString(this.tran_sn);
        Debugger.write(sql);
        data.DBConnect();
        result.setStatus(data.DBExecute(sql));
        return result;
    } catch (Exception ee) {
        Debugger.write(ee,ee.getMessage());
        if(ee instanceof cm.exception.CMException) {
        throw (CMException)ee;
        }else {
        throw new CMException(-1,ee.getMessage());
        }
    } finally {
        data.DBClose(); 
        Debugger.exit(this); 
    } 
  }

/**
描述：通过表的PK从数据库中取出void_trans的一个记录
@param CMData ---- datahandle ,input_pk----主键的值
@return Resultobj status = CM_Key.CM_OK or CM_Key.CM_ERROR
@version 0.0.1
@author Author
@since 2003-01-07
*/
  public Resultobj getDetail(String input_pk)
      throws CMException 
  {
    Resultobj result = new Resultobj();
    CMData data = new CMData();
    Debugger.enter(this,"getDetail()");
    try {
        String sql = "select A.TRAN_SN,A.OPR_ID,A.COMPANY_ID,A.SITE_ID,A.VOID_SN,A.MEMO from void_trans A  where ";
        sql +=  this.table_pk  + " = " + Tools.CM_setSQLString(input_pk);
        Debugger.write(sql);
        data.DBConnect();
        result = data.DBSelect(sql,1);
        if(result.getStatus() != CM_Key.CM_OK)
        throw new CMException(10);
        if(result.getRows() < 2)
        {
        throw new CMException(11);
        }
        this.tran_sn = result.getCell( 0,1);
        this.opr_id = result.getCell( 1,1);
        this.company_id = result.getCell( 2,1);
        this.site_id = result.getCell( 3,1);
        this.void_sn = result.getCell( 4,1);
        this.memo = result.getCell( 5,1);
        return result;
    } catch (Exception ee) {
        Debugger.write(ee,ee.getMessage());
        if(ee instanceof cm.exception.CMException) {
        throw (CMException)ee;
        }else {
        throw new CMException(-1,ee.getMessage());
        }
    } finally {
        data.DBClose(); 
        Debugger.exit(this); 
    } 
  }

/**
描述：条件查询void_trans的多个记录
@param CMData ---- datahandle ,condition_str----查询条件
@return Resultobj 查询的结果，从Vector中可能取出
@version 0.0.1
@author Author
@since 2003-01-07
*/
  public Resultobj query(String condition_str)
      throws CMException 
  {
    Resultobj result = new Resultobj();
    Resultobj res = new Resultobj();
    CMData data = new CMData();
    Debugger.enter(this,"insert()");
    try {
        String sql = "select A.TRAN_SN,A.OPR_ID,A.COMPANY_ID,A.SITE_ID,A.VOID_SN,A.MEMO from void_trans A where ";
        sql += condition_str;
        Debugger.write(sql);
        data.DBConnect();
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
    	    VoidTran newclass = new VoidTran();
    	    newclass.tran_sn = result.getCell(0,i + 1); 
    	    newclass.opr_id = result.getCell(1,i + 1); 
    	    newclass.company_id = result.getCell(2,i + 1); 
    	    newclass.site_id = result.getCell(3,i + 1); 
    	    newclass.void_sn = result.getCell(4,i + 1); 
    	    newclass.memo = result.getCell(5,i + 1); 
        res.addElement(newclass);
        }
    
    } catch (Exception ee) {
        Debugger.write(ee,ee.getMessage());
        if(ee instanceof cm.exception.CMException) {
        throw (CMException)ee;
        }else {
        throw new CMException(-1,ee.getMessage());
        }
    } finally {
         data.DBClose(); 
         Debugger.exit(this); 
    } 
    return res;
  }
}
