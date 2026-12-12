/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/**
 * <p>Title: MBSS</p>
 * <p>Company: China Motion Telecom</p>
 * @author China Motion Telecom MBSS Team
 * @version 1.0
 */
package cm.mbss.business.domain.trade;

import cm.util.*;
import cm.debug.*;
import java.util.*;
import cm.mbss.util.*;
import cm.exception.*;
import java.math.BigDecimal;

public class TradeDAO
{
  public TradeDAO() { }

  /**
   * 由服务号码得到该号码的所有交易信息
   * @param mobile_no
   * @return Resultobj
   * @throws CMException
   */

  public Resultobj queryTranByService_no(String service_no) throws CMException
  {
      return null;
  }

  public Resultobj queryTranBySN(String tran_sn ) throws CMException{
    Vector v_condition = new Vector();
    ConditionObj conObj = new ConditionObj("TRAN_SN","=",tran_sn);
    v_condition.addElement(conObj);
    return this.query(v_condition);
  }



  /**
   * 该方法用于根据条件查询所有的应付款信息。
   * @param Vector
   * @throws CMException
   * @return Resultobj
   */
  private Resultobj query(Vector condition) throws CMException
  {
    Resultobj result = new Resultobj();
    CMData dbobj = new CMData();
    Debugger.enter(this, "TradeDAO query");
    try {
       String sql = "select ";
       sql += " TRAN_SN,TRAN_TYPE ";
       sql += " ,OPR_ID,COMPANY_ID ";
       sql += " ,SITE_ID,to_char(TRAN_DATE,'yyyy-mm-dd') ";
       sql += " ,STATUS,MEMO,CUST_ID,CUST_SERVICE_SN ";
       sql += " ,SERVICE_NO,TOTAL_AMOUNT ";
       sql += " from cm_tran ";
       sql += Tools.getConditionStr(condition);
      /*
      sql += " where cust_id = '" + cust_id + "'";
      sql += " and cust_service_sn = '" + cust_service_sn + "'";
      */
      Debugger.write("sql : " + sql);

      dbobj.DBConnect();
      result = dbobj.DBSelect(sql, 1);
      result.setStatus(CM_Key.CM_OK);
    }
    catch(Exception ee)
    {
      Debugger.write(ee, "a trade DAO Exception");
      if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }
    }
    finally
    {
      dbobj.DBClose();
      Debugger.exit(this);
    }
    return result;
  }

  /**
   *
   * @param trade
   * @return
   * @throws CMException
   */

  public Resultobj insert(Trade trade) throws CMException
  {
    Resultobj result = new Resultobj();
    CMData dbobj = new CMData();
    Debugger.enter(this, "insert");
    try
    {

        String sql = "insert into CM_TRAN (";
        sql += "TRAN_SN,TRAN_TYPE ";
        sql += " ,OPR_ID,COMPANY_ID ";
        sql += " ,SITE_ID,TRAN_DATE ";
        sql += " ,STATUS,MEMO ,CUST_ID,CUST_SERVICE_SN ";
        sql += " ,SERVICE_NO,TOTAL_AMOUNT" ;
        sql += " ) values ( ";

        sql += Tools.CM_setSQLString((trade.tran_sn==null)? null :new BigDecimal(trade.tran_sn));

        sql += "," + Tools.CM_setSQLString(trade.tran_type);
        sql += "," + Tools.CM_setSQLString(trade.opr_id);
        sql += "," + Tools.CM_setSQLString(trade.company_id);
        sql += "," + Tools.CM_setSQLString(trade.site_id);
        //sql += "," + Tools.CM_setSQLStringDate((trade.tran_date==null)? null :trade.tran_date);
        sql += ",sysdate ";
        sql += "," + Tools.CM_setSQLString(trade.status);
        sql += "," + Tools.CM_setSQLString(trade.memo);
        sql += "," + Tools.CM_setSQLString(trade.cust_id);
        sql += "," + Tools.CM_setSQLString((trade.cust_service_sn==null)? null :new BigDecimal(trade.cust_service_sn));
        sql += "," + Tools.CM_setSQLString(trade.service_no);
        sql += "," + Tools.CM_setSQLString(trade.total_amount);
        sql += ")";
        Debugger.write("sql : " + sql);
        dbobj.DBConnect();

        result.setStatus(dbobj.DBExecute(sql));

    }
    catch(Exception ee)
    {
      Debugger.write(ee, "a trade DAO Exception");
      if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }
    }
    finally
    {
      dbobj.DBClose();
      Debugger.exit(this);
    }

    return result;
  }

  /**
   *
   * @param trade
   * @return
   * @throws cm.exception.CMException
   */
  public Resultobj update(Trade aNewtrade) throws cm.exception.CMException
  {
    Resultobj result = new Resultobj();
    CMData dbobj = new CMData();
    Debugger.enter(this, "insert");
    try
    {

        String sql = "update cm_tran";
        sql += " set TRAN_SN = " + Tools.CM_setSQLString((aNewtrade.tran_sn==null)? null :new BigDecimal(aNewtrade.tran_sn));
        sql += "," + " set TRAN_TYPE = " + Tools.CM_setSQLString(aNewtrade.tran_type);
        sql += "," + " set OPR_ID = " + Tools.CM_setSQLString(aNewtrade.opr_id);
        sql += "," + " set COMPANY_ID = " + Tools.CM_setSQLString(aNewtrade.company_id);
        sql += "," + " set SITE_ID = " + Tools.CM_setSQLString(aNewtrade.site_id);
        //sql += "," + " set TRAN_DATE = " + Tools.CM_setSQLString((aNewtrade.tran_date==null)? null :new Date(aNewtrade.tran_date));
        sql += "," + " set STATUS = " + Tools.CM_setSQLString(aNewtrade.status);
        sql += "," + " set MEMO = " + Tools.CM_setSQLString(aNewtrade.memo);
        sql += "," + " set CUST_ID = " + Tools.CM_setSQLString(aNewtrade.cust_id);
        sql += "," + " set CUST_SERVICE_SN = " + Tools.CM_setSQLString((aNewtrade.cust_service_sn==null)? null :new BigDecimal(aNewtrade.cust_service_sn));
        sql += "," + " set SERVICE_NO = " + Tools.CM_setSQLString(aNewtrade.service_no);
        sql += "," + " set TOTAL_AMOUNT = " + Tools.CM_setSQLString((aNewtrade.total_amount==null)? null :aNewtrade.total_amount);
        sql += " where tran_sn = " + Tools.CM_setSQLString((aNewtrade.tran_sn==null)? null :new BigDecimal(aNewtrade.tran_sn)) ;

        Debugger.write("sql : " + sql);
        dbobj.DBConnect();

        result.setStatus(dbobj.DBExecute(sql));

    }
    catch(Exception ee)
    {
      Debugger.write(ee, "a trade DAO Exception");
      if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }
    }
    finally
    {
      dbobj.DBClose();
      Debugger.exit(this);
    }

    return result;
  }

  public void updateStatus(Trade aTrade) throws CMException
  {
    
    CMData dbobj = new CMData();
    Debugger.enter(this, "insert");
    try
    {

        String sql = " update  CM_TRAN";
        sql += " set status = " + Tools.CM_setSQLString(aTrade.getStatus());
        sql += " where tran_sn  = " + Tools.CM_setSQLString(aTrade.getTran_sn());

        Debugger.write("sql : " + sql);
        dbobj.DBConnect();
        //result =
        dbobj.DBExecute(sql);

    }
    catch(Exception ee)
    {
      Debugger.write(ee, "a trade DAO Exception");
      if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }
    }
    finally
    {
      dbobj.DBClose();
      Debugger.exit(this);
    }

           
    
  }
  public Resultobj delete(String tran_sn) throws CMException
  {
    Resultobj result = new Resultobj();
    CMData dbobj = new CMData();
    Debugger.enter(this, "insert");
    try
    {

        String sql = "delete from CM_TRAN";
        sql += " where tran_sn  = " + Tools.CM_setSQLString(tran_sn);

        Debugger.write("sql : " + sql);
        dbobj.DBConnect();
        //result =
        result.setStatus(dbobj.DBExecute(sql));

    }
    catch(Exception ee)
    {
      Debugger.write(ee, "a trade DAO Exception");
      if(ee instanceof cm.exception.CMException){
                throw (CMException) ee;
            }else {
                throw new CMException(-1,ee.getMessage());
            }
    }
    finally
    {
      dbobj.DBClose();
      Debugger.exit(this);
    }

    return result;
  }


}