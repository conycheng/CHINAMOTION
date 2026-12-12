/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.business.domain.account;
import cm.util.*;
import java.util.*;
import cm.mbss.util.*;
import cm.debug.*;
import java.sql.*;
import cm.exception.*;
import java.math.BigDecimal;

public class DueDAO{
    public DueDAO(){}
    
    

    public void updateField(String fieldName,String fieldValue,String pk_value) throws CMException
    {
        
         Resultobj result = new Resultobj();
         CMData dbobj = new CMData();
         Debugger.enter(this,"updateField()");
         try {

            String sql = "update DEBIT_NOTE set ";
            sql += fieldName + " = " + Tools.CM_setSQLString(fieldValue);
            sql += " where debit_id = " + Tools.CM_setSQLString(pk_value);
            Debugger.write(sql);
            dbobj.DBConnect();
            dbobj.DBExecute(sql);

         } catch(Exception ee ) {
            Debugger.write(ee, ee.getMessage());
            result.setStatus(CM_Key.CM_ERROR) ;
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }

        }finally {
            dbobj.DBClose();
            Debugger.exit(this);
         }
        //return result;        
        
    
    
    }
    
    public Resultobj query(String debit_id)throws cm.exception.CMException
    {
        Vector v_condition = new Vector();
        ConditionObj obj = new ConditionObj("debit_id","=",debit_id);
        v_condition.addElement(obj);
        return this.query(v_condition);
    }

    public Resultobj query(Due aDue)throws cm.exception.CMException
    {
        String cust_id = aDue.getCust_id();
        String cust_service_sn = aDue.getCust_service_sn();
        Vector v_condition = new Vector();
        ConditionObj obj = new ConditionObj("cust_id","=",cust_id);
        v_condition.addElement(obj);
        obj = new ConditionObj("cust_service_sn","=",cust_service_sn);
        v_condition.addElement(obj);
        obj = new ConditionObj("nvl(settle_flag,'N')","=","N");
        v_condition.addElement(obj);
        return this.query(v_condition);
    }


    /**
        该方法用于根据条件查询所有的应付款信息。
    */
    public Resultobj query(Vector condition) throws cm.exception.CMException
    {
        Resultobj result = new Resultobj();
        CMData dbobj = new CMData();
        try {
            String sql = "select ";
            sql += " debit_id,cust_id,cust_service_sn ";
            sql += " ,tran_sn ,debit_type,settle_flag ";
            sql += " ,to_char(settle_date,'yyyy/mm/dd') settle_date";
            sql += " ,amount,to_char(debit_date,'yyyy/mm/dd') debit_date ";
            sql += " ,memo " ;
            sql += " from debit_note ";
            sql += Tools.getConditionStr(condition);
            System.out.println("sql : " + sql);
            dbobj.DBConnect();
            result = dbobj.DBSelect(sql, 1);
            System.out.println("select sql ok ");
            result.setStatus(CM_Key.CM_OK);

        } catch(Exception ee ) {
            ee.printStackTrace();
            result.setStatus(CM_Key.CM_ERROR) ;
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }

        }finally{
            dbobj.DBClose();
        }
        return result;
    }


    public Resultobj queryAmount(Due aDue) throws cm.exception.CMException
    {
        String cust_id = aDue.getCust_id();
        String cust_service_sn = aDue.getCust_service_sn();
        Resultobj result = new Resultobj();
        CMData dbobj = new CMData();
        try {
            String sql = "select sum(amount) amount";
            sql += " from debit_note ";
            sql += " where cust_id = cust_id ";
            sql += " and cust_service_sn = cust_service_sn ";
            sql += " and nvl(settle_flag,'N') = 'N' ";
            System.out.println("sql : " + sql);
            dbobj.DBConnect();
            result = dbobj.DBSelect(sql, 1);
            System.out.println("select sql ok ");
            result.setStatus(CM_Key.CM_OK);


        } catch(Exception ee ) {
            ee.printStackTrace();
            result.setStatus(CM_Key.CM_ERROR) ;
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }

        }finally{
            dbobj.DBClose();
        }
        return result;
    }

    public Resultobj queryDetail(Due aDue)throws cm.exception.CMException
     {
         String cust_id = aDue.getCust_id();
         String cust_service_sn = aDue.getCust_service_sn();
         Vector v_condition = new Vector();
         ConditionObj obj = new ConditionObj("B.cust_id","=",cust_id);
         v_condition.addElement(obj);
         obj = new ConditionObj("B.cust_service_sn","=",cust_service_sn);
         v_condition.addElement(obj);
         obj = new ConditionObj("nvl(B.settle_flag,'N')","=","N");
         v_condition.addElement(obj);
         return this.queryDetail(v_condition);
     }
     /**
         该方法用于根据条件查询所有的应付款信息。
     */
     public Resultobj queryDetail(Vector condition) throws cm.exception.CMException
     {
         Resultobj result = new Resultobj();
         CMData dbobj = new CMData();
         try {
             String sql = "select ";
             sql += " A.DEBIT_ID,A.FEE_TYPE " ;
             sql += " ,A.OPR_ID,A.DISC_AMOUNT " ;
             sql += " ,A.AMOUNT,A.UNIT_PRICE ";
             sql += " ,A.UNITS,A.QUANTITY " ;
             sql += " ,A.MEMO ";
             sql += " ,TO_CHAR(B.DEBIT_DATE,'YYYY-MM-DD') DEBIT_DATE ";
             sql += " from debit_note_det A,debit_note B ";
             sql += Tools.getConditionStr(condition);
             sql += " AND A.DEBIT_ID = B.DEBIT_ID order by debit_date";

             /*
             sql += " where cust_id = '" + cust_id + "'";
             sql += " and cust_service_sn = '" + cust_service_sn + "'";
             */
             System.out.println("sql : " + sql);
             dbobj.DBConnect();
             result = dbobj.DBSelect(sql, 1);
             result.setStatus(CM_Key.CM_OK);


         } catch(Exception ee ) {
            ee.printStackTrace();
            result.setStatus(CM_Key.CM_ERROR) ;
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }

        }finally{
             dbobj.DBClose();
         }
         return result;
     }


    /**
    */
    public Resultobj insert(Due aDue) throws cm.exception.CMException{

         Resultobj result = new Resultobj();
         CMData dbobj = new CMData();
         Debugger.enter(this,"insert()");
         try {

            String sql = "insert into DEBIT_NOTE (";
            sql += "DEBIT_ID,CUST_ID,CUST_SERVICE_SN,TRAN_SN,DEBIT_TYPE,SETTLE_FLAG,SETTLE_DATE,AMOUNT,DEBIT_DATE,MEMO) values (";
            sql += Tools.CM_setSQLString((aDue.debit_id==null)? null :new BigDecimal(aDue.debit_id));
            sql += "," + Tools.CM_setSQLString(aDue.cust_id);
            sql += "," + Tools.CM_setSQLString((aDue.cust_service_sn==null)? null :new BigDecimal(aDue.cust_service_sn));
            sql += "," + Tools.CM_setSQLString((aDue==null)? null :new BigDecimal(aDue.tran_sn));
            sql += "," + Tools.CM_setSQLString(aDue.debit_type);
            sql += "," + Tools.CM_setSQLString(aDue.settle_flag);
            sql += "," + Tools.CM_setSQLString((aDue.settle_date==null)? null :new java.util.Date(aDue.settle_date));
            sql += "," + Tools.CM_setSQLString((aDue.amount==null)? null :new BigDecimal(aDue.amount));
            //sql += "," + Tools.CM_setSQLString((aDue.debit_date==null)? null :new java.util.Date(aDue.debit_date));
            sql += ",sysdate ";
            sql += "," + Tools.CM_setSQLString(aDue.memo);
            sql += ")";
            Debugger.write(sql);
            dbobj.DBConnect();
            dbobj.DBExecute(sql);

         } catch(Exception ee ) {
            Debugger.write(ee, ee.getMessage());
            result.setStatus(CM_Key.CM_ERROR) ;
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }

        }finally {
            dbobj.DBClose();
            Debugger.exit(this);
         }
        return result;

    }
    /**
    */
    public Resultobj update(Due aDue) throws cm.exception.CMException{
        Resultobj result = new Resultobj();
        CMData data = new CMData();
        try{
        String sql = "update debit_note";
        sql += " set DEBIT_ID = " + Tools.CM_setSQLString((aDue.debit_id==null)? null :new BigDecimal(aDue.debit_id));
        sql += "," + " set CUST_ID = " + Tools.CM_setSQLString(aDue.cust_id);
        sql += "," + " set CUST_SERVICE_SN = " + Tools.CM_setSQLString((aDue.cust_service_sn==null)? null :new BigDecimal(aDue.cust_service_sn));
        sql += "," + " set TRAN_SN = " + Tools.CM_setSQLString((aDue.tran_sn==null)? null :new BigDecimal(aDue.tran_sn));
        sql += "," + " set DEBIT_TYPE = " + Tools.CM_setSQLString(aDue.debit_type);
        sql += "," + " set SETTLE_FLAG = " + Tools.CM_setSQLString(aDue.settle_flag);
        sql += "," + " set SETTLE_DATE = " + Tools.CM_setSQLString((aDue.settle_date==null)? null :new java.util.Date(aDue.settle_date));
        sql += "," + " set AMOUNT = " + Tools.CM_setSQLString((aDue.amount==null)? null :new BigDecimal(aDue.amount));
        sql += "," + " set DEBIT_DATE = " + Tools.CM_setSQLString((aDue.debit_date==null)? null :new java.util.Date(aDue.debit_date));
        sql += "," + " set MEMO = " + Tools.CM_setSQLString(aDue.memo);
        sql += " where DEBIT_ID = "+ Tools.CM_setSQLString((aDue.debit_id==null)? null :new BigDecimal(aDue.debit_id));
        result.setStatus(data.DBExecute(sql));
        } catch(Exception ee ) {
            Debugger.write(ee, ee.getMessage());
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
    /**
        更改应付款的状态标志
         0 -- 正常（未结算）
         1 -- 已付
         2 -- 托收中
         3 -- 坏帐
         4 -- 呆帐
         5 -- 已挂起
     */

    public Resultobj updateSettle_flag(String debit_id,Integer newFlag) throws cm.exception.CMException
    {
      Resultobj result = new Resultobj();
      CMData dbobj = new CMData();
      Debugger.enter(this, "updateSettle_flag" ) ;
      try {
          String sql = "update debit_note ";
          sql += " set settle_flag = " + Tools.CM_setSQLString(newFlag);
          sql += " ,settle_date = sysdate " ;
          sql += " where debit_id = " + Tools.CM_setSQLString(debit_id);

          Debugger.write("sql : " + sql);
          dbobj.DBConnect();
          dbobj.DBExecute(sql);
          result.setStatus(CM_Key.CM_OK);

      } catch(Exception ee ) {
            Debugger.write(ee, ee.getMessage());
            result.setStatus(CM_Key.CM_ERROR) ;
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }

        }finally{
          dbobj.DBClose();
          Debugger.exit(this);
      }
      return result;

    }
    
    
    public Float getAmountByCondition(Vector v_condition) throws CMException
    {
         Resultobj result = new Resultobj();
         CMData dbobj = new CMData();
         Debugger.enter(this,"insert()");
         try {
            String sql = " select ";
            sql += " sum(amount) ";
            sql += " from debit_note_det " ;
            //sql += " where debit_id = " + Tools.CM_setSQLString(debit_id);
            //sql += " and fee_type = " + Tools.CM_setSQLString(fee_type);
            sql += Tools.getConditionStr(v_condition);

            Debugger.write(sql);
            dbobj.DBConnect();
            result = dbobj.DBSelect(sql,1);
            if(result.getStatus()==CM_Key.CM_OK){
                return Tools.convertStrToFloat(result.getCell(0, 1));
            }

         } catch(Exception ee ) {
            Debugger.write(ee, ee.getMessage());
            result.setStatus(CM_Key.CM_ERROR) ;
            if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }

        }finally {
            dbobj.DBClose();
            Debugger.exit(this);
         }
        return new Float("0.00");

    }

    /**
    */
    public Resultobj changeStatus(Due aDue) throws cm.exception.CMException{
        return null;
    }


}