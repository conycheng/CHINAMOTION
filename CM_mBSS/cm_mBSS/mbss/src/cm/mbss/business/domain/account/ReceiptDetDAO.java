/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.business.domain.account;

import java.util.*;
import java.sql.*;
import cm.exception.*;
import cm.debug.*;
import cm.mbss.util.*;
import cm.util.*;
import java.math.BigDecimal;

public class ReceiptDetDAO
{
    public ReceiptDetDAO(){}

    public Resultobj insert(Receipt_Detail aReceipt_Detail) throws CMException
    {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this,"insert()");
        try {
            String sql = "insert into RECEIPT_DET (";
            sql += "FEE_TYPE,RECEIPT_SN,AMOUNT,QUANTITY,UNIT_PRICE,UNITS) values (";
            sql += Tools.CM_setSQLString(aReceipt_Detail.fee_type);
            sql += "," + Tools.CM_setSQLString((aReceipt_Detail.receipt_sn==null)? null :new BigDecimal(aReceipt_Detail.receipt_sn));
            sql += "," + Tools.CM_setSQLString((aReceipt_Detail.amount==null)? null :aReceipt_Detail.amount);
            sql += "," + Tools.CM_setSQLString((aReceipt_Detail.quantity==null)? null :aReceipt_Detail.quantity);
            sql += "," + Tools.CM_setSQLString((aReceipt_Detail.unit_price==null)? null :aReceipt_Detail.unit_price);
            sql += "," + Tools.CM_setSQLString(aReceipt_Detail.units);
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



    public Resultobj  update(Receipt_Detail aReceipt_Detail)
    throws CMException
    {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this,"update()");
        try {
            String sql = "update receipt_det";
            sql += " set FEE_TYPE = " + Tools.CM_setSQLString(aReceipt_Detail.fee_type);
            sql += "," + " set RECEIPT_SN = " + Tools.CM_setSQLString((aReceipt_Detail.receipt_sn==null)? null :new BigDecimal(aReceipt_Detail.receipt_sn));
            sql += "," + " set AMOUNT = " + Tools.CM_setSQLString((aReceipt_Detail.amount==null)? null :aReceipt_Detail.amount);
            sql += "," + " set QUANTITY = " + Tools.CM_setSQLString((aReceipt_Detail.quantity==null)? null :aReceipt_Detail.quantity);
            sql += "," + " set UNIT_PRICE = " + Tools.CM_setSQLString((aReceipt_Detail.unit_price==null)? null :aReceipt_Detail.unit_price);
            sql += "," + " set UNITS = " + Tools.CM_setSQLString(aReceipt_Detail.units);
            /**注意:这里可能要做一些调整！！
            这里假设Table的主键是第一个列名：fee_type
            如果不是则需要改为正确的主键*/
            sql += " where FEE_TYPE = "+ Tools.CM_setSQLString(aReceipt_Detail.fee_type);
            sql += " and RECEIPT_SN  = " + Tools.CM_setSQLString((aReceipt_Detail.receipt_sn==null)? null :new BigDecimal(aReceipt_Detail.receipt_sn));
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

     public Resultobj  delete(Receipt_Detail aReceipt_Detail)
      throws CMException
     {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this,"delete()");
        try {
            String sql = "delete from RECEIPT_DET";
            sql += " where FEE_TYPE = "+ Tools.CM_setSQLString(aReceipt_Detail.fee_type);
            sql += " and RECEIPT_SN  = " + Tools.CM_setSQLString((aReceipt_Detail.receipt_sn==null)? null :new BigDecimal(aReceipt_Detail.receipt_sn));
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

    public Resultobj getDetail(String receipt_sn,String fee_type)
      throws CMException
      {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this,"getDetail()");
        try {
            String sql = "select A.FEE_TYPE,A.RECEIPT_SN,A.AMOUNT,A.QUANTITY,A.UNIT_PRICE,A.UNITS from receipt_det A  where ";
            sql +=   " A.RECEIPT_SN = " + Tools.CM_setSQLString(receipt_sn);
            sql +=   " A.FEE_TYPE = " + Tools.CM_setSQLString(fee_type);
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

    public Resultobj query(String condition_str)
      throws CMException
  {
    Resultobj result = new Resultobj();
    Resultobj res = new Resultobj();
    CMData data = new CMData();
    Debugger.enter(this,"query()");
    try {
    String sql = "select A.FEE_TYPE,A.RECEIPT_SN,A.AMOUNT,A.QUANTITY,A.UNIT_PRICE,A.UNITS from receipt_det A where ";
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
    	Receipt_Detail newclass = new Receipt_Detail();
    	newclass.fee_type = result.getCell(0,i + 1);
    	newclass.receipt_sn = result.getCell(1,i + 1);
    	newclass.amount = Tools.convertStrToFloat(result.getCell(2,i + 1));
    	newclass.quantity = Tools.convertStrToInteger(result.getCell(3,i + 1));
    	newclass.unit_price = Tools.convertStrToFloat(result.getCell(4,i + 1));
    	newclass.units = result.getCell(5,i + 1);
        res.addElement(newclass);
    }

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
    return res;
  }

}