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
import cm.exception.*;
import cm.mbss.util.*;
//import cm.mbss.business.domain.conf.*;
import java.util.*;
import cm.mbss.business.domain.customer.*;

/**
 */
public class Trade
{
    public TradePaymentDet theTradePaymentDet[];
    public TranChange theTradeChange[];

    public String tran_sn;
    public String tran_type;
    public String opr_id;
    public String company_id;
    public String site_id;
    public String tran_date;
    public Integer status;
    public String memo;
    public Float total_amount ;

    public String cust_id;
    public String cust_service_sn;
    public String service_no;


    public String getCust_id(){
    return this.cust_id;
    }
    public void setCust_id(String input){
        this.cust_id = input;
    }

    public String getCust_service_sn(){
    return this.cust_service_sn;
    }
    public void setCust_service_sn(String input){
        this.cust_service_sn = input;
    }

    public String getService_no(){
    return this.service_no;
    }
    public void setService_no(String input){
        this.service_no = input;
    }


   public Float getTotal_amount(){
    return this.total_amount;
  }
  public void setTotal_amount(Float input){
    this.total_amount = input;
  }

  public String getTran_sn(){
    return this.tran_sn;
  }
  public void setTran_sn(String input){
    this.tran_sn = input;
  }
  public String getTran_type(){
    return this.tran_type;
  }
  public void setTran_type(String input){
    this.tran_type = input;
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
  public String getTran_date(){
    return this.tran_date;
  }
  public void setTran_date(String input){
    this.tran_date = input;
  }
  public Integer getStatus(){
    return this.status;
  }
  public void setStatus(Integer input){
    this.status = input;
  }
  public String getMemo(){
    return this.memo;
  }
  public void setMemo(String input){
    this.memo = input;
  }

   public Trade()
   {
   }

   /**
    @roseuid 3DCF561E031E
    */

//根据输入参数给交易赋植
   public void setTrade(HashMap tran_data) throws CMException
      {
      Resultobj result = new Resultobj();
      //trade.setTran_type((String)tran_data.get("tran_type")) ;
      this.setTran_type("001") ;
      this.setCompany_id((String)tran_data.get("company_id"));
      this.setOpr_id((String)tran_data.get("operator"));
      this.setMemo((String)tran_data.get("memo")) ;
      this.setSite_id((String)tran_data.get("site_id")) ;
      this.setService_no((String)tran_data.get("service_no"));
      //get cust_id,cust_service_sn
//      this.setCust_id((String)tran_data.get("cust_id"));
//      this.setCust_service_sn((String)tran_data.get("cust_service_sn"));
      //需要从客户中取出。
      this.setCust_id("CM00000013");
      this.setCust_service_sn("1");

      Resultobj pay_detail = (Resultobj)tran_data.get("pay_detail");
      float total_amount = 0.0f;

      if(pay_detail != null){
         int size = pay_detail.size();
         this.theTradePaymentDet = new TradePaymentDet[size];
         for(int i = 0 ;i <size; i++) {
           TranPayDet obj = (TranPayDet) pay_detail.get(i);
           this.theTradePaymentDet[i] = new TradePaymentDet();
           this.theTradePaymentDet[i].setAmount(obj.amount.toString());
           this.theTradePaymentDet[i].setPaytype_code(obj.paytype_code);
           this.theTradePaymentDet[i].setMemo(obj.memo);

           total_amount+= obj.amount.floatValue();
          }
          this.setTotal_amount(new Float(total_amount)) ;
      }
   }


   public void addNew() throws CMException
   {
        cm.mbss.util.CommonDAO co = new CommonDAO();
        String tran_sn_temp = co.getSequeByName("SEQ_CM_TRAN");

        this.setTran_sn(tran_sn_temp);
        this.setTran_date(co.getDateFromDB());
        this.setStatus(new Integer(MBSS_Key.CM_NORMAL));

        TradeDAO dao = new TradeDAO();
        dao.insert(this);

        if(this.theTradePaymentDet != null){
            int size = this.theTradePaymentDet.length;
            for(int i = 0 ; i<size;i++){
                theTradePaymentDet[i].setTran_sn(tran_sn_temp);
                theTradePaymentDet[i].insert();
            }
        }

        if(this.theTradeChange != null) {
            int size = this.theTradeChange.length;
            for (int i = 0; i<size;i++){
                theTradeChange[i].setTran_sn(tran_sn_temp);
                this.theTradeChange[i].insert();
            }
        }
   }

   public void cancleTrade(String voidSn) throws CMException
   {
        
        cm.mbss.util.CommonDAO co = new CommonDAO();
        String tran_sn_temp = co.getSequeByName("SEQ_CM_TRAN");

        this.setTran_sn(tran_sn_temp);
        this.setTran_date(co.getDateFromDB());
        this.setStatus(new Integer(MBSS_Key.CM_VOID));

        TradeDAO dao = new TradeDAO();
        dao.insert(this);
        
        VoidTran voidTran = new VoidTran();
        voidTran.setTran_sn(tran_sn_temp);
        voidTran.setCompany_id(this.getCompany_id());
        voidTran.setOpr_id(this.getOpr_id());
        
        voidTran.setVoid_sn(voidSn);
        voidTran.setSite_id(this.getSite_id());
        voidTran.insert();
             
        
        
   }
   
   public void changeStatus() throws CMException
   {
        TradeDAO dao = new TradeDAO();
        dao.updateStatus(this);
   }
   /**
    @roseuid 3DCF561E031E
    */
   public void removeTrade() throws CMException
   {
        //TradeDAO dao = new TradeDAO();
        //dao.delete(this.tran_sn);
        //int size = this.theTradePaymentDet.length;
        //for(int i = 0 ; i<size;i++){
        //    theTradePaymentDet[i].delete();
        //}
   }

   /**
    @roseuid 3DDAEEED0113
    */
   public void changeInfo() throws CMException
   {
        TradeDAO dao = new TradeDAO();
        dao.update(this);
        int size = this.theTradePaymentDet.length;
        for(int i = 0 ; i<size;i++){
            theTradePaymentDet[i].update();
        }

   }

   /**
    @roseuid 3DDAEEF50092
    */
   public Resultobj query(String service_no) throws CMException
   {
     Resultobj result = new Resultobj();
     TradeDAO dao = new TradeDAO();
     result = dao.queryTranByService_no(service_no);
     return result;
   }

   public void getDetail() throws CMException
   {
        Resultobj result = new Resultobj();
        TradeDAO dao = new TradeDAO();
        result = dao.queryTranBySN(this.tran_sn);
        if(result.getStatus()== CM_Key.CM_OK && result.getRows()>1){
            this.tran_sn = result.getCell(0,1);
            this.tran_type = result.getCell(1,1);
            this.opr_id = result.getCell(2,1);
            this.company_id = result.getCell(3,1);
            this.site_id = result.getCell(4,1);
            this.tran_date = result.getCell(5,1);
            this.status = new Integer(result.getCell(6,1));
            this.memo = result.getCell(7,1);

            this.cust_id = result.getCell(8,1);
            this.cust_service_sn = result.getCell(9,1);
            this.service_no  = result.getCell(10,1);
            this.total_amount = Tools.convertStrToFloat(result.getCell(11,1));
        }

         // trade payment detail;
        TradePaymentDet payment_det = new TradePaymentDet();
        payment_det.setTran_sn(this.tran_sn);
        result = payment_det.query();
        if(result.getStatus()==CM_Key.CM_OK && result.size()>0){
            int r_size = result.size();
            theTradePaymentDet = new TradePaymentDet[r_size] ;
            for(int i=0;i<r_size;i++){
                theTradePaymentDet[i] = (TradePaymentDet) result.get(i);
            }
        }

        // tran change info


        TranChange tran_change = new TranChange();
        tran_change.setTran_sn(this.tran_sn);
        result = tran_change.query("TRAN_SN = " + Tools.CM_setSQLString(this.tran_sn));
        if(result.getRows()>1){
            int size = result.getRows()-1 ;
            this.theTradeChange = new TranChange[size];

            for(int i = 1;i<= size ;i++){
                TranChange tmp_change = new TranChange();
                tmp_change.setTran_sn(result.getCell(0,i ));
                tmp_change.setColumn_name(result.getCell("column_name",i));
                tmp_change.setTable_name(result.getCell("table_name",i));
                tmp_change.setSource_value(result.getCell("source_value",i));
                tmp_change.setTarget_value(result.getCell("target_value",i));
                this.theTradeChange[i-1] = tmp_change;
            }
        }
   }
}
