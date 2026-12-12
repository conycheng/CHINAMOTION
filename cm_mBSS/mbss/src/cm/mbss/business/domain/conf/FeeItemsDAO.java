/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:\\workproject\\mBSS\\src\\cm\\mbss\\business\\domain\\conf\\FeeItems.java

package cm.mbss.business.domain.conf;

import java.util.*;
import java.sql.*;
import cm.mbss.util.*;
import cm.util.*;
import cm.exception.*;
import cm.debug.*;
import java.math.BigDecimal;


/**
 */
public class FeeItemsDAO 
{
    private String table_pk = "fee_type";
    
    public FeeItemsDAO(){}
    
    public Resultobj insert(FeeItems aFeeItems) throws CMException
    {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this,"insert()");
        try {
            String sql = "insert into FEE_ITEMS (";
            sql += "FEE_TYPE,SERVICE_ID,COMPANY_ID,INVOICE_CODE,PRICE,FEE_NAME) values (";
            sql += Tools.CM_setSQLString(aFeeItems.fee_type);
            sql += "," + Tools.CM_setSQLString(aFeeItems.service_id);
            sql += "," + Tools.CM_setSQLString(aFeeItems.company_id);
            sql += "," + Tools.CM_setSQLString(aFeeItems.invoice_code);
            sql += "," + Tools.CM_setSQLString((aFeeItems.price==null)? null :aFeeItems.price);
            sql += "," + Tools.CM_setSQLString(aFeeItems.fee_name);
            sql += ")";
            Debugger.write(sql);
            data.DBConnect();
            result.setStatus(data.DBExecute(sql));
            return result;
        } catch (Exception ee) {
            Debugger.write(ee,ee.getMessage());
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }
        } finally {
            data.DBClose(); 
            Debugger.exit(this); 
        } 
    }
    
    public Resultobj  update(FeeItems aFeeItems)
    throws CMException 
    {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this,"update()");
        try {
            String sql = "update FEE_ITEMS";
            sql += " set FEE_TYPE = " + Tools.CM_setSQLString(aFeeItems.fee_type);
            sql += "," + " set SERVICE_ID = " + Tools.CM_setSQLString(aFeeItems.service_id);
            sql += "," + " set COMPANY_ID = " + Tools.CM_setSQLString(aFeeItems.company_id);
            sql += "," + " set INVOICE_CODE = " + Tools.CM_setSQLString(aFeeItems.invoice_code);
            sql += "," + " set PRICE = " + Tools.CM_setSQLString((aFeeItems.price==null)? null :aFeeItems.price);
            sql += "," + " set FEE_NAME = " + Tools.CM_setSQLString(aFeeItems.fee_name);
            /**注意:这里可能要做一些调整！！
            这里假设Table的主键是第一个列名：fee_type
            如果不是则需要改为正确的主键*/
            sql += " where " + this.table_pk  + " = "+ Tools.CM_setSQLString(aFeeItems.fee_type);
            Debugger.write(sql);
            data.DBConnect();
            result.setStatus(data.DBExecute(sql));
            return result;
        } catch (Exception ee) {
            Debugger.write(ee,ee.getMessage());
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }
        } finally {
            data.DBClose(); 
            Debugger.exit(this); 
        } 
     }
     
    public Resultobj  delete(String input_pk)
    throws CMException 
    {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this,"delete()");
        try {
            String sql = "delete from FEE_ITEMS";
            sql += " where " +  this.table_pk  + " = " + Tools.CM_setSQLString(input_pk);
            Debugger.write(sql);
            data.DBConnect();
            result.setStatus(data.DBExecute(sql));
            return result;
        } catch (Exception ee) {
            Debugger.write(ee,ee.getMessage());
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }
        } finally {
            data.DBClose(); 
            Debugger.exit(this); 
        } 
    }
    
    public Resultobj getDetail(String input_pk)
    throws CMException 
    {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this,"getDetail()");
        try {
            String sql = "select A.FEE_TYPE,A.SERVICE_ID,A.COMPANY_ID,A.INVOICE_CODE,A.PRICE,A.FEE_NAME from FEE_ITEMS A  where ";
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
            
            return result;
        } catch (Exception ee) {
            Debugger.write(ee,ee.getMessage());
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }
        } finally {
            data.DBClose(); 
            Debugger.exit(this); 
        } 
    }
}