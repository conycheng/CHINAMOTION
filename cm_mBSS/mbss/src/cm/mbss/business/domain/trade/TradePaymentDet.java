/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:\\workproject\\mBSS\\src\\cm\\mbss\\business\\domain\\account\\TradePaymentDet.java

package cm.mbss.business.domain.trade;

import cm.util.*;
import cm.mbss.util.*;
import cm.exception.*;
import cm.debug.*;

import java.math.BigDecimal ; 
/**
 */
public class TradePaymentDet 
{
   
   //====attribute define begin=====
  public String tran_sn;
  public String paytype_code;
  public String amount;
  public String memo;
  
  //private String table_pk = "pk_column_name";

  //====attribute define End=====

  //====attribute's get set method Begin=====
  public String getTran_sn(){
    return this.tran_sn;
  }
  public void setTran_sn(String input){
    this.tran_sn = input;
  }
  public String getPaytype_code(){
    return this.paytype_code;
  }
  public void setPaytype_code(String input){
    this.paytype_code = input;
  }
  public String getAmount(){
    return this.amount;
  }
  public void setAmount(String input){
    this.amount = input;
  }
  public String getMemo(){
    return this.memo;
  }
  public void setMemo(String input){
    this.memo = input;
  }
  //====attribute's get set method End=====
   
   
   public TradePaymentDet() 
   {
   }
   
   
   public Resultobj insert() throws CMException
  {
    Resultobj result = new Resultobj();
    CMData data = new CMData();
    
    Debugger.enter(this, "payment detail insert");
    try {
        data.DBConnect();
        String sql = "insert into CM_TRAN_PAY_DET (";
        sql += "TRAN_SN,PAYTYPE_CODE,AMOUNT,MEMO) values (";
        sql += Tools.CM_setSQLString((this.tran_sn==null)? null :new BigDecimal(this.tran_sn));
        sql += "," + Tools.CM_setSQLString(this.paytype_code);
        sql += "," + Tools.CM_setSQLString((this.amount==null)? null :new BigDecimal(this.amount));
        sql += "," + Tools.CM_setSQLString(this.memo);
        sql += ")";
        result.setStatus(data.DBExecute(sql));
    } catch (Exception ee) { 
        Debugger.write(ee,ee.getMessage() );
        throw new CMException(200);
        
    } finally {
        data.DBClose();
    }
    
    return result;
  } 
  
  
  public Resultobj update() throws CMException
  {
    Resultobj result = new Resultobj();
    CMData data = new CMData();
    
    Debugger.enter(this, "payment detail update");
    try {
        data.DBConnect();
        String sql = "update cm_tran_pay_det";
        sql += " set TRAN_SN = " + Tools.CM_setSQLString((this.tran_sn==null)? null :new BigDecimal(this.tran_sn));
        sql += "," + " set PAYTYPE_CODE = " + Tools.CM_setSQLString(this.paytype_code);
        sql += "," + " set AMOUNT = " + Tools.CM_setSQLString((this.amount==null)? null :new BigDecimal(this.amount));
        sql += "," + " set MEMO = " + Tools.CM_setSQLString(this.memo);
        
        sql += " where tran_sn =  "+ Tools.CM_setSQLString((this.tran_sn==null)? null :new BigDecimal(this.tran_sn));
        result.setStatus(data.DBExecute(sql));
    } catch (Exception ee) { 
        Debugger.write(ee,ee.getMessage() );
        throw new CMException(200);
        
    } finally {
        data.DBClose();
        Debugger.exit(this) ; 
    }
    
    return result;
  } 
  
  public Resultobj delete() throws CMException
  {
    Resultobj result = new Resultobj();
    CMData data = new CMData();
    
    Debugger.enter(this, "payment detail delete");
    try {
        data.DBConnect();
        String sql = "delete from CM_TRAN_PAY_DET";
        sql += " where tran_sn = " + Tools.CM_setSQLString(tran_sn);
        result.setStatus(data.DBExecute(sql));
        
    } catch (Exception ee) { 
        Debugger.write(ee,ee.getMessage() );
        throw new CMException(200);
        
    } finally {
        data.DBClose();
        Debugger.exit(this) ; 
    }
    
    return result;
  } 
  
  
  public Resultobj getDetail() throws CMException
  {
    Resultobj result = new Resultobj();
    CMData data = new CMData();
    
    Debugger.enter(this, "payment detail insert");
    try {
        data.DBConnect();
        String sql = "select A.TRAN_SN,A.PAYTYPE_CODE,A.AMOUNT,A.MEMO from cm_tran_pay_det A  where ";
        sql +=  " tran_sn  = " + Tools.CM_setSQLString(this.tran_sn);
        result = data.DBSelect(sql,1);
        if(result.getStatus() != CM_Key.CM_OK)
            throw new CMException(10,"Data Retrieve Error!");
        if(result.getRows() < 2)
        {
            throw new CMException(10,"Data Not Found!");
        }
        this.tran_sn = result.getCell(0,1);
        this.paytype_code = result.getCell(1,1);
        this.amount = result.getCell(2,1);
        this.memo = result.getCell(3,1);
        
    } catch (Exception ee) { 
        Debugger.write(ee,ee.getMessage() );
        throw new CMException(200);
        
    } finally {
        data.DBClose();
        Debugger.exit(this) ; 
    }
    
    return result;
  } 
  
  
  public Resultobj query() throws CMException
  {
    Resultobj res = new Resultobj();
    CMData data = new CMData();
    
    Debugger.enter(this, "payment detail query");
    try {
        data.DBConnect();
        String sql = "select A.TRAN_SN,A.PAYTYPE_CODE,A.AMOUNT,A.MEMO from cm_tran_pay_det A ";
        Resultobj result = data.DBSelect(sql,1);
        
        if(result.getStatus() != CM_Key.CM_OK)
            throw new CMException(200);
        if(result.getRows() < 2)
        {
            throw new CMException(200);
        }
            

        res.setStatus(CM_Key.CM_OK);
            
        for(int i = 0;i < result.getRows() - 1; i++)
        {
            TradePaymentDet newclass = new TradePaymentDet();
            newclass.tran_sn = result.getCell(0,i); 
            newclass.paytype_code = result.getCell(1,i); 
            newclass.amount = result.getCell(2,i); 
            newclass.memo = result.getCell(3,i); 
            res.addElement(newclass);
        }
    
        
    } catch (Exception ee) { 
        Debugger.write(ee,ee.getMessage() );
        throw new CMException(200);
        
    } finally {
        data.DBClose();
        Debugger.exit(this) ; 
    }
    
    return res;
  } 
}
