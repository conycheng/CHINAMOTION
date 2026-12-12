/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:\\workproject\\mBSS\\src\\cm\\mbss\\business\\domain\\customer\\ChangeServiceInfoServ.java

package cm.mbss.business.domain.customer;

import cm.ejb.controller.action.EJBActionSupport;
import cm.exception.*;
import cm.util.*;
import cm.ejb.controller.*;
import cm.web.controller.event.*;
import java.util.*;
import cm.mbss.util.*;
import cm.debug.*;
import cm.mbss.business.domain.trade.*;
import cm.mbss.business.domain.account.*;
import cm.mbss.business.domain.conf.*;

/**
 */
public class ChangeServiceInfoServ extends EJBActionSupport
{

   public ChangeServiceInfoServ()
   {
   }

   /**
    @roseuid 3DF82C2F03AA
    */

//密码验证
   public Resultobj verifyPasswd(HashMap map) throws CMException
   {
     String serviceNo = (String)map.get("service_no");
     String passwd = (String)map.get("password");
     Resultobj result = new Resultobj();
     GsmServiceObj obj = new GsmServiceObj();
     obj.setService_no(serviceNo);
     result = obj.getPassWord(); //get old password
     String passwd1 = result.getCell("password",1);
     if (passwd.equals(passwd1))
     {
         //get user_name
         String cust_name = "name_test";
         String pack_id = "1";
         String status = "a";
         result.add(0,cust_name);
         result.add(1,pack_id);
         result.add(2,status);
     }
     else
     {
        throw new cm.exception.CMException(201);
     }
     result.setStatus(CM_Key.CM_OK);
     return result;
   }

//得到应收明细
   public Resultobj getFeeItems(HashMap tran_data) throws CMException
      {
      String tran_type = (String)tran_data.get("tran_type");
      tran_type = "001";
      Resultobj result = new Resultobj();
      TradeServ tradeserv = new TradeServ();
      result = tradeserv.getFeeItemsByTranType(tran_type,tran_data);

      result.setStatus(CM_Key.CM_OK);
      return result;
   }

//输入费用折扣明细。验证。返回总额、余额
   public Resultobj getDiscFeeItems(HashMap tran_data) throws CMException
      {
      String tran_type = (String)tran_data.get("tran_type");
      tran_type = "001";
      Resultobj result = new Resultobj();
      Resultobj discFee = (Resultobj)tran_data.get("discfee");
       if(discFee != null)
      {
          int size = discFee.size();
//          Float debitAmount = new Float(0.0f);
          float debit_amount = 0.0f;
          float all_unit_price = 0.0f;
          float all_disc_amount = 0.0f;
          //get balance
          float balance = 0.0f;
          for(int i = 0 ;i <size; i++)
          {
            DebitDiscDet obj = (DebitDiscDet) discFee.get(i);
            debit_amount =  debit_amount + obj.amount.floatValue();
            all_unit_price =  all_unit_price + obj.unit_price.floatValue();
            all_disc_amount =  all_disc_amount + obj.disc_amount.floatValue();
          }
          Float debitAmount = new Float(debit_amount);
          Float aBalance = new Float(balance);
          Float allUnitPrice = new Float(all_unit_price);
          Float allDiscAmount = new Float(all_disc_amount);

          float amount1 =  debit_amount - balance;
          if (amount1 < 0.0f)
          {
            amount1 = 0.0f;
          }
          Float defaultAmount = new Float(amount1);

         //get data to check
          tran_data.put("debit_amount",debitAmount);
          tran_data.put("balance",aBalance);
          tran_data.put("unit_price",allUnitPrice);
          tran_data.put("disc_amount",allDiscAmount);
          tran_data.put("default_amount",defaultAmount);

          //checkFlag =tran_data
          result.add(0,discFee);//折扣明细
          result.add(1,debitAmount);//折后总额
          result.add(2,aBalance);//帐户余额
          result.add(3,allUnitPrice);//折前总额
          result.add(4,allDiscAmount);//折扣总额
          result.add(5,defaultAmount);//默认应收金额

         }
      result.setStatus(CM_Key.CM_OK);
      return result;
   }

//异动
   public Resultobj changeFunc(HashMap tran_data) throws CMException
   {
     String tran_type = (String)tran_data.get("tran_type");
     tran_type = "001";
     Resultobj result = new Resultobj();
     Trade trade = new Trade();
     if (tran_type == "001")//change password
     {
       result = this.changePasswdFunc(tran_data,trade);
     }

     if (result.getStatus() == CM_Key.CM_OK)
     {
       trade.setTrade(tran_data);
       trade.addNew();

       AccountServ obj = new AccountServ();
       result = obj.pay_Account(trade,tran_data);

     }
     return result;
   }

//改密码
   public Resultobj changePasswdFunc(HashMap tran_data,Trade trade) throws CMException
   {
     String serviceNo = (String)tran_data.get("service_no");
     String newPasswd = (String)tran_data.get("password");
     Resultobj result = new Resultobj();
     GsmServiceObj obj = new GsmServiceObj();
     obj.setService_no(serviceNo);
     result = obj.getPassWord(); //get old password
     String oldPasswd = result.getCell("password",1);

     obj.setPassword(newPasswd);
     result = obj.changePassWord();

     TranChange theTradeChange[] = new TranChange[1];
     theTradeChange[0] = new TranChange();
     theTradeChange[0].column_name = "password";
     theTradeChange[0].table_name = "gsm_cust";
     theTradeChange[0].source_value = oldPasswd;
     theTradeChange[0].target_value = newPasswd;

     trade.theTradeChange = theTradeChange;

     return result;
   }

   /**
    @roseuid 3DF82C2F03AB
    */
   public void changeOpenServiceFunc()
   {
   }

   /**
    @roseuid 3DF82C2F03AC
    */
   public void changeStopServiceFunc()
   {
   }

   /**
    @roseuid 3DF82C2F03AD
    */
   public void changeDetailFunc()
   {
   }

   /**
    @roseuid 3DF82C2F03AE
    */
   public void changeIddRoamingFunc()
   {
   }

   /**
    @roseuid 3DF82C2F03AF
    */
   public void changeNormalFunc()
   {
   }

   /**
    @roseuid 3DF82C2F03B0
    */
   public void changeAdvanceFunc()
   {
   }

   /**
    @roseuid 3DF82C2F03B1
    */
   public void changeServiceNoFunc()
   {
   }

   /**
    @roseuid 3DF82C2F03B2
    */
   public void changeMobileCardFunc()
   {
   }

   /**
    @roseuid 3DF82C2F03B3
    */
   public void deleteServiceFunc()
   {
   }
}
