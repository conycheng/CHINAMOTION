/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.business.domain.account;
import cm.util.*;
import java.util.*;
import cm.mbss.util.*;
import cm.debug.*;
import java.math.*;
import cm.exception.*;


public class DueDetailDAO{
    public DueDetailDAO(){}

    public Resultobj qryDueDetailByID(String debit_id,String fee_type) throws cm.exception.CMException
    {
        Vector v_condition = new Vector();
        ConditionObj obj = new ConditionObj("debit_id","=",debit_id);
        v_condition.addElement(obj);

        ConditionObj obj1 = new ConditionObj("fee_type","=",fee_type);
        v_condition.addElement(obj1);
        return this.query(v_condition);
    }

    public Resultobj qryDueDetailByID(String debit_id) throws cm.exception.CMException
    {
        Vector v_condition = new Vector();
        ConditionObj obj = new ConditionObj("debit_id","=",debit_id);
        v_condition.addElement(obj);
        return this.query(v_condition);
    }


       public  Resultobj query(Vector condition) throws cm.exception.CMException
    {

        Resultobj result = new Resultobj();
        CMData data = new CMData();
        try {

            String sql = "select ";
            sql += " A.DEBIT_ID,A.FEE_TYPE " ;
            sql += " ,A.OPR_ID,A.DISC_AMOUNT " ;
            sql += " ,A.AMOUNT,A.UNIT_PRICE ";
            sql += " ,A.UNITS,A.QUANTITY " ;
            sql += " ,A.MEMO,A.DISC_MAN ";
            sql += " from debit_note_det A ";
            sql += Tools.getConditionStr(condition);
            data.DBConnect();

            result = data.DBSelect(sql,1);
        } catch(Exception ee ) {
            ee.printStackTrace();
            result.setStatus(CM_Key.CM_ERROR) ;
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }

        } finally {
            data.DBClose();
        }
        return result ;
    }


    public Resultobj insert(DueDetail detail) throws cm.exception.CMException
    {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this, "insert()");
        try {
            String sql = "insert into DEBIT_NOTE_DET (";
            sql += "DEBIT_ID,FEE_TYPE,OPR_ID,DISC_AMOUNT,AMOUNT,UNIT_PRICE,UNITS,QUANTITY,MEMO,DISC_MAN) values (";
            sql += Tools.CM_setSQLString((detail.debit_id==null)? null :new BigDecimal(detail.debit_id));
            sql += "," + Tools.CM_setSQLString(detail.fee_type);
            sql += "," + Tools.CM_setSQLString(detail.opr_id);
            sql += "," + Tools.CM_setSQLString((detail.disc_amount==null)? null :detail.disc_amount);
            sql += "," + Tools.CM_setSQLString((detail.amount==null)? null :detail.amount);
            sql += "," + Tools.CM_setSQLString((detail.unit_price==null)? null :detail.unit_price);
            sql += "," + Tools.CM_setSQLString(detail.units);
            sql += "," + Tools.CM_setSQLString((detail.quantity==null)? null :detail.quantity);
            sql += "," + Tools.CM_setSQLString(detail.memo);
            sql += "," + Tools.CM_setSQLString(detail.disc_man);
            sql += ")";

            Debugger.write(sql);

            data.DBConnect();

            result.setStatus(data.DBExecute(sql));

        } catch(Exception ee ) {
            ee.printStackTrace();
            result.setStatus(CM_Key.CM_ERROR) ;
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }

        } finally {
            data.DBClose();
            Debugger.exit(this) ;
        }
        return result ;
    }

    public Resultobj  delete(String debit_id,String fee_type)
      throws cm.exception.CMException
    {

        Resultobj result = new Resultobj();
        CMData data = new CMData();
        try {


            String sql = "delete from DEBIT_NOTE_DET";
            sql += " where debit_id  = " + Tools.CM_setSQLString(debit_id);
            sql += " and fee_type = " + Tools.CM_setSQLString(fee_type);
            data.DBConnect();
            result.setStatus(data.DBExecute(sql));

        } catch(Exception ee ) {
            ee.printStackTrace();
            result.setStatus(CM_Key.CM_ERROR) ;
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }

        }finally {
            data.DBClose();
        }
        return result;
    }

    public Resultobj  update(DueDetail newDetail)
      throws cm.exception.CMException
    {
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        Debugger.enter(this, "update () ");
        try {
            String sql = "update debit_note_det";
            sql += " set DEBIT_ID = " + Tools.CM_setSQLString((newDetail.debit_id==null)? null :new BigDecimal(newDetail.debit_id));
            sql += "," + " FEE_TYPE = " + Tools.CM_setSQLString(newDetail.fee_type);
            sql += "," + " OPR_ID = " + Tools.CM_setSQLString(newDetail.opr_id);
            sql += "," + " DISC_AMOUNT = " + Tools.CM_setSQLString((newDetail.disc_amount==null)? null :newDetail.disc_amount);
            sql += "," + " AMOUNT = " + Tools.CM_setSQLString((newDetail.amount==null)? null :newDetail.amount);
            sql += "," + " UNIT_PRICE = " + Tools.CM_setSQLString((newDetail.unit_price==null)? null :newDetail.unit_price);
            sql += "," + " UNITS = " + Tools.CM_setSQLString(newDetail.units);
            sql += "," + " QUANTITY = " + Tools.CM_setSQLString(((newDetail.quantity==null)? null :newDetail.quantity));
            sql += "," + " MEMO = " + Tools.CM_setSQLString(newDetail.memo);
            sql += "," + " DISC_MAN = " + Tools.CM_setSQLString(newDetail.disc_man);
            sql += " where debit_id  = " + Tools.CM_setSQLString(newDetail.getDebit_id());
            sql += " and fee_type = " + Tools.CM_setSQLString(newDetail.getFee_type());
            
            
            Debugger.write(sql);

            data.DBConnect();
            result.setStatus(data.DBExecute(sql));

        } catch(Exception ee ) {
            //ee.printStackTrace();
            Debugger.write(ee, ee.getMessage());
            result.setStatus(CM_Key.CM_ERROR) ;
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

}