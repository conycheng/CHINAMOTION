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
import cm.ejb.controller.*;
import cm.web.controller.event.*;
import cm.ejb.controller.action.*;
import java.util.*;
import cm.mbss.business.domain.conf.*;
import cm.mbss.business.domain.customer.*;
import cm.mbss.util.*;
/**
 */
public class TradeServ extends EJBActionSupport implements EJBAction
{

   public TradeServ()
   {
   }
    /**
        根据交易类型得到该交易详细费用信息。
    */
   public Resultobj getFeeItemsByTranType(String tran_type,HashMap tran_data) throws CMException
   {

        Resultobj result = new Resultobj();

        TransType aTranstype = new TransType(tran_type);
        aTranstype.getDetail();
        TransFeeItems[] feeItems = aTranstype.theTransFeeItems ;
        int length = feeItems.length;
        DebitDiscDet[] debit = new DebitDiscDet[length];

        for (int i = 0 ; i < length ; i++ ) {
            TransFeeItems tmp_Fee = feeItems[i];
            FeeItems aFeeItem = tmp_Fee.aFeeItems;
            Float tmp_price = aFeeItem.getPrice();
            if(tmp_price == null) tmp_price = new Float("0.00");
            String tmp_fee_type = aFeeItem.getFee_type();

            debit[i] = new DebitDiscDet();
            debit[i].fee_type = tmp_fee_type;
            debit[i].amount = tmp_price;
            debit[i].unit_price = tmp_price;
            debit[i].unit = "个";
            debit[i].quantity = new Integer(1);
            result.add(debit[i]);
        }

        result.setStatus(CM_Key.CM_OK);

        return result;
   }
   public Resultobj qryDiscountPackage() throws CMException
   {
        return null;
   }


   /**
    @roseuid 3DF6A75E01A1
    */
   public Resultobj submiteTrade(HashMap trade_data) throws CMException
   {
      Resultobj result = new Resultobj();

      Trade trade = new Trade();
      trade.setCompany_id((String)trade_data.get("company_id"));
      trade.setOpr_id((String)trade_data.get("operator"));
      trade.setMemo((String)trade_data.get("memo")) ;
      trade.setSite_id((String)trade_data.get("site_id")) ;
      //trade.setTran_date((String)trade_data.get("company_id")) ;
      //trade.setStatus((String)trade_data.get("company_id")) ;
      trade.setTran_type((String)trade_data.get("trade_type")) ;
      trade.setTotal_amount(new Float((String)trade_data.get("amount"))) ;



      Vector pay_detail = (Vector)trade_data.get("PAY_DETAIL");
      if(pay_detail != null){
            int size = pay_detail.size();
            trade.theTradePaymentDet = new TradePaymentDet[size];

            for(int i = 0 ;i <size; i++) {
            trade.theTradePaymentDet[i] = (TradePaymentDet) pay_detail.get(i);
            //trade.theTradePaymentDet[i].setTran_sn(String);
            }
      }
      trade.addNew();





      //1.生成新的交易类型。
      //2.生成交易付款明细
      //3.生成交易类型，判断是否生成应付款明细。
      //4.生成实付信息
      //5.应付和实付对冲
      //6.生成交易LOG
      //7.检查是否修改客户余额
      //8.检查是否对客户的服务状态进行更改
      //9.修该信用读
      result.setStatus(CM_Key.CM_OK) ;
      result.addElement(trade) ;
      return result;

   }

   /**
    @roseuid 3DF6A7630022
    */
   public Resultobj cancelTrade(HashMap data) throws CMException
   {
     Resultobj result = new Resultobj();

     Trade trade = new Trade();
     trade.setTran_sn((String)data.get("tran_sn"));
     trade.getDetail();
     
     if(trade.getStatus().intValue() == Integer.parseInt(MBSS_Key.CM_DELETE)){
        throw new CMException(701);
     }
     
     
     Trade aNewTrade = new Trade();
     
     
     aNewTrade.setCust_id(trade.getCust_id());
     aNewTrade.setCust_service_sn(trade.getCust_service_sn());
     aNewTrade.setService_no(trade.getService_no());
     aNewTrade.setSite_id("001");
     aNewTrade.setOpr_id("001");
     aNewTrade.setCompany_id("001");
     aNewTrade.setTran_type(trade.getTran_type());
     
     aNewTrade.setTotal_amount(new Float(0-Tools.getWarpValue(trade.getTotal_amount())));
     aNewTrade.cancleTrade(trade.getTran_sn());
     
     trade.setStatus(new Integer(MBSS_Key.CM_DELETE));
     trade.changeStatus();






     return result;
   }

   /**
    @roseuid 3DF6A76902BF
    */
   public void getChangeInfoByTrade()
   {
   }

   /**
    @roseuid 3DF7F3EE020F
    */
   public void init(StateMachine urc)
   {
   }

   /**
    @roseuid 3DF7F3EE0287
    */
   public void doStart()
   {
   }

   /**
    @roseuid 3DF7F3EE02AF
    */
   public Resultobj perform(Event ev) throws CMException
   {
    return null;
   }

   /**
    @roseuid 3DF7F3EE0327
    */
   public void doEnd()
   {
   }
}
