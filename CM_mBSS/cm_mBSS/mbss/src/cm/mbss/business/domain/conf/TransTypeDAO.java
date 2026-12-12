/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:\\workproject\\mBSS\\src\\cm\\mbss\\business\\domain\\conf\\TransType.java

package cm.mbss.business.domain.conf;

import cm.mbss.util.*;
import cm.util.*;
import cm.exception.*;
import cm.debug.*;

import java.util.*;


/**
 */
public class TransTypeDAO
{
    public TransTypeDAO(){}
    private String table_pk = "TRAN_TYPE";
    public Resultobj insert(TransType aTransType) throws CMException
    {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this, "insert ()" );
        try{
            String sql = "insert into TRAN_TYPE (";
            sql += "TRAN_TYPE,PACK_ID,TRAN_TYPE_DESC,MEMO,FLAG) values (";
            sql += Tools.CM_setSQLString(aTransType.tran_type);
            sql += "," + Tools.CM_setSQLString(aTransType.pack_id);
            sql += "," + Tools.CM_setSQLString(aTransType.tran_type_desc);
            sql += "," + Tools.CM_setSQLString(aTransType.memo);
            sql += "," + Tools.CM_setSQLString(aTransType.flag);
            sql += ")";
            data.DBConnect();
            result.setStatus(data.DBExecute(sql));
            
        }catch (Exception ee) {
            Debugger.write(ee, ee.getMessage());
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }
        } finally {
            data.DBClose();
            Debugger.exit(this);
        }
        return result ; 
        
    }
    
    public Resultobj update(TransType aTransType) throws CMException
    {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this, "insert ()" );
        try{
            
            String sql = "update tran_type";
            sql += " set TRAN_TYPE = " + Tools.CM_setSQLString(aTransType.tran_type);
            sql += "," + " set PACK_ID = " + Tools.CM_setSQLString(aTransType.pack_id);
            sql += "," + " set TRAN_TYPE_DESC = " + Tools.CM_setSQLString(aTransType.tran_type_desc);
            sql += "," + " set MEMO = " + Tools.CM_setSQLString(aTransType.memo);
            sql += "," + " set FLAG = " + Tools.CM_setSQLString(aTransType.flag);
            
            sql += " where " + this.table_pk  + " = "+ Tools.CM_setSQLString(aTransType.tran_type);
            data.DBConnect();
            result.setStatus(data.DBExecute(sql));
            
        }catch (Exception ee) {
            Debugger.write(ee, ee.getMessage());
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }
        } finally {
            data.DBClose();
            Debugger.exit(this);
        }
        return result ; 
        
    }
    
    public Resultobj delete(String input_pk) throws CMException
    {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this, "insert ()" );
        try{
            data.DBConnect();
            String sql = "delete from TRAN_TYPE";
            sql += " where TRAN_TYPE = " + Tools.CM_setSQLString(input_pk);
            result.setStatus(data.DBExecute(sql));
        }catch (Exception ee) {
            Debugger.write(ee, ee.getMessage());
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }
        } finally {
            data.DBClose();
            Debugger.exit(this);
        }
        return result ; 
        
    }
    
    public Resultobj query(Vector v_Condition) throws CMException
    {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this, "insert ()" );
        Resultobj res = new Resultobj();
        try{
            data.DBConnect();
            String sql = "select A.TRAN_TYPE,A.PACK_ID,A.TRAN_TYPE_DESC,A.MEMO,A.FLAG from tran_type A ";
            sql += Tools.getConditionStr(v_Condition);
            
            result = data.DBSelect(sql,1);
            if(result.getStatus() != CM_Key.CM_OK)
                throw new CMException(-1);
            if(result.getRows() < 2)
            {
    	        throw new CMException(10);
            }
    
            
            res.setStatus(CM_Key.CM_OK);
            
            for(int i = 0;i < result.getRows() - 1; i++)
            {
    	        TransType newclass = new TransType();
    	        newclass.tran_type = result.getCell(0,i+1); 
    	        newclass.pack_id = result.getCell(1,i+1); 
    	        newclass.tran_type_desc = result.getCell(2,i+1); 
    	        newclass.memo = result.getCell(3,i+1); 
    	        newclass.flag = result.getCell(4,i+1); 
                res.addElement(newclass);
            }
    
   

        }catch (Exception ee) {
            Debugger.write(ee, ee.getMessage());
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }
        } finally {
            data.DBClose();
            Debugger.exit(this);
        }
        return res ; 
        
    }
    /**
        取得某交易类型的信息信息。
     */
    public Resultobj getDetail(String tran_type) throws CMException
    {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this, "insert ()" );
        try{
            String sql = "select A.TRAN_TYPE,A.PACK_ID,A.TRAN_TYPE_DESC,A.MEMO,A.FLAG from tran_type A";
            sql +=  " where A.tran_type = " + Tools.CM_setSQLString(tran_type);
            data.DBConnect();
            Debugger.write(sql);
            result = data.DBSelect(sql,1);
            if(result.getStatus() != CM_Key.CM_OK)
                throw new CMException(-1);
            if(result.getRows() < 2)
            {
            
                throw new CMException(-1,"Data not found!");
            
            }
        }catch (Exception ee) {
            Debugger.write(ee, ee.getMessage());
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }
        } finally {
            data.DBClose();
            Debugger.exit(this);
        }
        return result ; 
        
    }
    /**
        取得某交易类型的费用明细信息。
     */
     public Vector getAllFeeItems(TransType aTransType ) throws CMException
     {
     
        /*CMData data = new CMData();
        Debugger.enter(this, "getAllFeeItems()" );
        Vector  res = new Vector();
        try{
            data.DBConnect();
            String sql = "select A.TRAN_TYPE,A.PACK_ID,A.TRAN_TYPE_DESC,A.MEMO,A.FLAG from tran_type A ";
            sql += Tools.getConditionStr(v_Condition);
            
            result = data.DBSelect(sql,1);
            if(result.getStatus() != CM_Key.CM_OK)
                throw new CMException(-1);
            if(result.getRows() < 2)
            {
    	        throw new CMException(10);
            }
    
            
            res.setStatus(CM_Key.CM_OK);
            
            for(int i = 0;i < result.getRows() - 1; i++)
            {
    	        TransType newclass = new TransType();
    	        newclass.tran_type = result.getCell(0,i+1); 
    	        newclass.pack_id = result.getCell(1,i+1); 
    	        newclass.tran_type_desc = result.getCell(2,i+1); 
    	        newclass.memo = result.getCell(3,i+1); 
    	        newclass.flag = result.getCell(4,i+1); 
                res.addElement(newclass);
            }
    
   

        }catch (Exception ee) {
            Debugger.write(ee, ee.getMessage());
            throw new CMException(-1,ee.getMessage());
        } finally {
            data.DBClose();
            Debugger.exit(this);
        }
        return res ; 
        */
        return null;
     }
}