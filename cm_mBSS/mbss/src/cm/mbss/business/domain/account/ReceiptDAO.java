/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.business.domain.account;

import cm.util.*;
import cm.mbss.util.*;
import cm.exception.*;
import cm.debug.*;
import java.util.*;
import java.math.BigDecimal ;

public class ReceiptDAO {
    public ReceiptDAO(){}
    public Resultobj insert(Receipt receipt) throws CMException
    {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this,"insert()");
        try {

            String sql = "insert into RECEIPT (";
            sql += "RECEIPT_SN,DEBIT_ID,CUST_ID,CUST_SERVICE_SN,TRAN_SN,AMOUNT,MEMO) values (";
            sql += Tools.CM_setSQLString((receipt.receipt_sn==null)? null :new BigDecimal(receipt.receipt_sn));
            sql += "," + Tools.CM_setSQLString((receipt.debit_id==null)? null :new BigDecimal(receipt.debit_id));
            sql += "," + Tools.CM_setSQLString(receipt.cust_id);
            sql += "," + Tools.CM_setSQLString((receipt.cust_service_sn==null)? null :new BigDecimal(receipt.cust_service_sn));
            sql += "," + Tools.CM_setSQLString((receipt.tran_sn==null)? null :new BigDecimal(receipt.tran_sn));
            sql += "," + Tools.CM_setSQLString((receipt.amount==null)? null :new BigDecimal(receipt.amount));
            sql += "," + Tools.CM_setSQLString(receipt.memo);
            sql += ")";
            Debugger.write(sql);
            data.DBConnect();

            result.setStatus(data.DBExecute(sql));

        } catch(Exception ee) {
            //ee.printStackTrace();
            Debugger.write(ee,ee.getMessage());
            result.setStatus(CM_Key.CM_ERROR);
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }

        } finally {
            data.DBClose();
            Debugger.exit(this);
        }
        return result;
    }

    public Resultobj update(Receipt receipt) throws CMException
    {
        Resultobj result = new Resultobj();
        Debugger.enter(this, "");
        CMData data = new CMData();
        try {
            String sql = "update Receipt";
            sql += " set RECEIPT_SN = " + Tools.CM_setSQLString((receipt.receipt_sn==null)? null :new BigDecimal(receipt.receipt_sn));
            sql += "," + " set DEBIT_ID = " + Tools.CM_setSQLString((receipt.debit_id==null)? null :new BigDecimal(receipt.debit_id));
            sql += "," + " set CUST_ID = " + Tools.CM_setSQLString(receipt.cust_id);
            sql += "," + " set CUST_SERVICE_SN = " + Tools.CM_setSQLString((receipt.cust_service_sn==null)? null :new BigDecimal(receipt.cust_service_sn));
            sql += "," + " set TRAN_SN = " + Tools.CM_setSQLString((receipt.tran_sn==null)? null :new BigDecimal(receipt.tran_sn));
            sql += "," + " set AMOUNT = " + Tools.CM_setSQLString((receipt.amount==null)? null :new BigDecimal(receipt.amount));
            sql += "," + " set MEMO = " + Tools.CM_setSQLString(receipt.memo);
            sql += " where RECEIPT_SN   = "+ Tools.CM_setSQLString((receipt.receipt_sn==null)? null :new BigDecimal(receipt.receipt_sn));

            data.DBConnect();
            result.setStatus(data.DBExecute(sql));
        } catch(Exception ee) {
            //ee.printStackTrace();
            Debugger.write(ee,ee.getMessage());
            result.setStatus(CM_Key.CM_ERROR);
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


    public Resultobj delete(String receipt_sn) throws CMException
    {
        Resultobj result = new Resultobj();
        Debugger.enter(this, "");
        CMData data = new CMData();
        try {
            String sql = "delete from RECEIPT";
            sql += " where RECEIPT_SN = " + Tools.CM_setSQLString(receipt_sn);

            data.DBConnect();
            result.setStatus(data.DBExecute(sql));

        } catch(Exception ee) {
            //ee.printStackTrace();
            Debugger.write(ee,ee.getMessage());
            result.setStatus(CM_Key.CM_ERROR);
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

    public Resultobj query(Vector condition) throws CMException
    {
        Resultobj result = new Resultobj();
        Resultobj res = new Resultobj();
        Debugger.enter(this, "");
        CMData data = new CMData();
        try {
            String sql = "select RECEIPT_SN,DEBIT_ID,CUST_ID,CUST_SERVICE_SN,TRAN_SN,AMOUNT,MEMO from Receipt ";
            sql += Tools.getConditionStr(condition);
            //sql +=  " RECEIPT_SN  = " + Tools.CM_setSQLString(input_pk);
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
    	        Receipt newclass = new Receipt();
    	        newclass.receipt_sn = result.getCell(0,i + 1); 
    	        newclass.debit_id = result.getCell(1,i + 1); 
    	        newclass.cust_id = result.getCell(2,i + 1); 
    	        newclass.cust_service_sn = result.getCell(3,i + 1); 
    	        newclass.tran_sn = result.getCell(4,i + 1); 
    	        newclass.amount = result.getCell(5,i + 1); 
    	        newclass.memo = result.getCell(6,i + 1); 
    	        
                res.addElement(newclass);
            }

        } catch(Exception ee) {
            //ee.printStackTrace();
            Debugger.write(ee,ee.getMessage());
            res.setStatus(CM_Key.CM_ERROR);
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


    public Resultobj template() throws CMException
    {
        Resultobj result = new Resultobj();
        Debugger.enter(this, "");
        CMData data = new CMData();
        try {
            data.DBConnect();
        } catch(Exception ee) {
            //ee.printStackTrace();
            Debugger.write(ee,ee.getMessage());
            result.setStatus(CM_Key.CM_ERROR);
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
    
    
    public Resultobj updDebitId(Receipt receipt) throws CMException
    {
        Resultobj result = new Resultobj();
        Debugger.enter(this, "");
        CMData data = new CMData();
        try {
            String sql = " update receipt " ; 
            sql += " set debit_id = " + Tools.CM_setSQLString(receipt.getDebit_id());
            sql += " where receipt_sn = " + Tools.CM_setSQLString(receipt.getReceipt_sn());
            Debugger.write(sql);
            data.DBConnect();
            data.DBExecute(sql);
        } catch(Exception ee) {
            //ee.printStackTrace();
            Debugger.write(ee,ee.getMessage());
            result.setStatus(CM_Key.CM_ERROR);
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
}