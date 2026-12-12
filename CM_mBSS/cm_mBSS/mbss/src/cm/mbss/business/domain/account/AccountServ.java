/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:\\workproject\\mBSS\\src\\cm\\mbss\\business\\domain\\account\\AccountServ.java

package cm.mbss.business.domain.account;


import cm.ejb.controller.action.*;
import cm.exception.*;
import cm.util.*;
import cm.ejb.controller.*;
import cm.web.controller.event.*;
import java.util.*;
import cm.mbss.util.*;
//import cm.mbss.business.domain.customer.*;
import cm.mbss.business.domain.trade.*;
import cm.mbss.business.domain.conf.*;
import cm.mbss.business.domain.customer.*;


/**
 */
public class AccountServ extends EJBActionSupport
{

   public AccountServ()
   {
   }

   public Resultobj qry_AccountByNo(String service_no,String account_date) throws CMException{
        Resultobj result = new Resultobj();
        Due due = new Due(service_no);
        //due.getDetailByAccountDate(account_date);
        due.getDueDetialByAccount();

        Resultobj feeDetail = new Resultobj();
        Vector v_detail = due.theDueDetail;
        int v_size = v_detail.size();
        for(int i = 0 ; i<v_size;i++) {
            DueDetail aDetail = (DueDetail)v_detail.get(i);
            //feeDetail.put(aDetail.fee_item, aDetail.fee_amount);
            String[] row_11 = new String[2];
            //row_11[0]=aDetail.fee_item;
            //row_11[1]=aDetail.fee_amount.toString();
            feeDetail.add(row_11);
        }
        feeDetail.setRows(v_size);
        feeDetail.setStatus(CM_Key.CM_OK);

        result.add(2,feeDetail);
        result.setStatus(CM_Key.CM_OK);

        return result;

   }

   /**
    帐单查询

    */
   public Resultobj qry_AccountByNo(String service_no) throws CMException
   {

        Due due = new Due(service_no);
        return due.getAllDueByAccount();


   }

   public Resultobj qry_AccountDetailByNo(String service_no) throws CMException
   {


        Due due = new Due(service_no);
        Resultobj result = due.getAllDueByAccount();
        int size = result.getRows()-1;
        String debit_id = "";
        for(int i = 0 ;i <size ; i++ ) {
            if(i!=0){
                debit_id += ",";
            }
            debit_id +=  result.getCell(0,i);
        }

        DueDetailDAO dueDAO = new DueDetailDAO();

        Vector v_condition = new Vector();
        String debit_id_str = "(" + debit_id + ")";
        ConditionObj obj = new ConditionObj("debit_id","in",debit_id_str);

        v_condition.addElement(obj);

        return dueDAO.query(v_condition);

   }

   /**
    销帐过程
    @roseuid 3DF47B7A03BF
    */
   public Resultobj pay_Account(Trade trade,HashMap tran_data) throws CMException
   {
   	Resultobj result = new Resultobj();
   	//1.根据交易类型，判断是否生成应付款信息。
	String tran_type = trade.getTran_type() ;
	String cust_id = trade.getCust_id();
   	String tran_sn = trade.getTran_sn();
    String cust_service_sn = trade.getCust_service_sn();

	TransType aTransType = new TransType(tran_type);
	//该交易的费用项目
	Due dueObj = new Due();

        if(aTransType.isCreateDebit())
        {
          Resultobj robj = new Resultobj();
          robj = (Resultobj)tran_data.get("discfee");//得到折扣后应收
          robj = (Resultobj)robj.get(0);
          int size = robj.size();
          dueObj.setCust_id(cust_id) ;
          dueObj.setCust_service_sn(cust_service_sn) ;
          dueObj.setTran_sn(tran_sn);
          float due_Amount = 0.00f ;
          DebitDiscDet[] debit = new DebitDiscDet[size];
          for(int i = 0 ; i<size;i++)
          {
            debit[i] = new DebitDiscDet();
            debit[i] = (DebitDiscDet)robj.get(i);

            Float amount = debit[i].amount;
            due_Amount+= amount.floatValue();

            DueDetail aDetail = new DueDetail();
            aDetail.setFee_type(debit[i].fee_type);
                aDetail.setAmount(debit[i].amount);
                aDetail.setDisc_amount(debit[i].disc_amount);
                aDetail.setQuantity(debit[i].quantity);
                aDetail.setUnit_price(debit[i].unit_price);
                aDetail.setUnits(debit[i].unit);
                aDetail.setDisc_man(debit[i].disc_man);
                aDetail.setMemo(debit[i].memo);

                aDetail.setOpr_id(trade.getOpr_id());

                dueObj.theDueDetail.addElement(aDetail);
             }

             dueObj.setAmount(due_Amount+"");
             dueObj.createDue();
	}
        else {
   	    dueObj.setDebit_id("001");
   	    dueObj.getAllDetailByID();
   	}

   		//2.得到该笔交易相关的应付款信息结果集。

   		Vector v_all_due = new Vector();
   		v_all_due.addElement(dueObj);

   		//3.根据交易类型，判断是否取得客户的余额。


   		Float balance = new Float(0.00f);
   		if(aTransType.isPayAccount()){
   		    balance = new Float(12.00f);
   		}

   		// 4.取得该笔交易的实付情况。

   		Float pay_amount = trade.getTotal_amount();

   		// 5.根据应付款、余额、交易类型、付款情况等生成实收款信息。
   		boolean useBalance = false;
   		int v_due_size = v_all_due.size() ;
   		Vector v_receipt = new Vector();
   		  //该笔交易的付款额 + 用户余额
   		float have_amount = pay_amount.floatValue() + balance.floatValue() ;
   		float all_have_amount = have_amount ;

   		    //该笔交易的应付款
   		float all_due_amount = 0.00f;

   		for(int i = 0;i<v_due_size;i++){

   		    //时间最早的一条应付款记录。
   		    Due aDue = (Due)v_all_due.get(i);

   		    //aDue.theDueDetail;

   		    Float dueAmount = new Float(aDue.getAmount());
   		    //总共应付款
   		    all_due_amount += dueAmount.floatValue();

   		    //实付款余饿。
   		    have_amount = have_amount - dueAmount.floatValue();
   		    // 若实付款<0 ，则退出该循环。
   		    if(have_amount <0){
   		        break;
   		    }
   		    //生成一笔实收记录。
   		    Receipt aReceipt = new Receipt();
   		    aReceipt.setAmount(dueAmount.toString());
                    aReceipt.setCust_id(trade.getCust_id());
                    aReceipt.setCust_service_sn(trade.getCust_service_sn());
                    aReceipt.setTran_sn(trade.getTran_sn());
                    aReceipt.theReceipt_Detail = this.getReceiptDetByDue(aDue);
   		    aReceipt.addReceipt();

   		    v_receipt.addElement(aReceipt);
   		}

   		//6.应付和应收对冲

   		this.write_off(v_all_due,v_receipt );

   		//7.余额处理。
   		float left_amount = all_have_amount - all_due_amount ;

   		float balance_change = 0.00f;

   		if(v_receipt.size()>0){
   		    if(left_amount<0){
   		        balance_change  = 0- balance.floatValue() ;
   		    }else{
   		        balance_change = left_amount - balance.floatValue() ;
   		    }
   		}else {
   		    balance_change = pay_amount.floatValue();
   		}
   		this.balanceDeal(new Float(balance_change),trade);
   		


        result.setStatus(CM_Key.CM_OK);
        return result ;




   }
   /**
    余额处理
    */
   private void balanceDeal(Float balance_change,Trade trade) throws CMException
   {
        if(balance_change != null && balance_change.floatValue()!=0.00f)
        {
   		    Receipt aReceipt = new Receipt();
   		    aReceipt.setAmount(balance_change.toString());
   		    aReceipt.setCust_id(trade.getCust_id());
            aReceipt.setCust_service_sn(trade.getCust_service_sn());
            aReceipt.setTran_sn(trade.getTran_sn());

   		    Receipt_Detail aFeeItems = new Receipt_Detail();
   		    aFeeItems.setFee_type("YE");
   		    aFeeItems.setAmount(balance_change);
   		    
   		    aFeeItems.setQuantity(new Integer(1));
   		    
            aFeeItems.setUnit_price(balance_change);
            aFeeItems.setUnits("个");
            
   		    aReceipt.theReceipt_Detail = new Receipt_Detail[1];
   		    aReceipt.theReceipt_Detail[0]=aFeeItems;
   	        aReceipt.addReceipt();
        }
   }

   /**
    应付和应收对冲过程。
    @roseuid 3DF47B8100D0
    */
   public void write_off(Vector v_due,Vector v_receipt) throws CMException
   {
        int v_rec_size = v_receipt.size();
        for(int i = 0 ;i < v_rec_size ; i++ ){
            Receipt aReceipt = (Receipt) v_receipt.get(i);
            Due aDue = (Due)v_due.get(i);
            aReceipt.writeOff(aDue);
        }
   }

   /**
    反销帐
    @roseuid 3DF47B8100D0
    */
   /**
    反销帐
    @roseuid 3DF47B8100D0
    */
   public void cancle_AccountByTrade(Trade aTrade) throws CMException
   {
         Receipt receipt = new Receipt();
         Resultobj result = receipt.qryReceiptByTranSN(aTrade.getTran_sn());
         if(result.getStatus()==CM_Key.CM_OK){
            int size = result.size();
            
         }
   }

   /**
    帐单定制
    @roseuid 3DF47B8B028D
    */
   public void setting_Account() throws CMException
   {
   }

   /**
    @roseuid 3DF47B940055
    */
   public void print_Account() throws CMException
   {
   }

   /**
    @roseuid 3DF47B9802BE
    */
   public void bill_Print_Account() throws CMException
   {
   }

   /**
    @roseuid 3DF47B9F0250
    */
   public void account_Mail() throws CMException
   {
   }

   /**
    @roseuid 3DF47BA5001E
    */
   public void bill_NOINFO_Mesg() throws CMException
   {
   }

   /**
    @roseuid 3DF47BAE01C5
    */
   public void no_INFO_Service_Limited() throws CMException
   {
   }

   /**
    @roseuid 3DF47BBE010A
    */
   public void account_Checkup() throws CMException
   {
   }

   /**
    帐务调帐
    @roseuid 3DF47BC5015A
    */
   public Resultobj account_Adjust(HashMap data) throws CMException
   {
        String debit_id = (String) data.get("debit_id");
        //取得该帐单的明细。
        Due aDue = new Due(debit_id);
        aDue.getAllDetailByID();
        //判断该帐单是否可减免。
        Integer due_flag = aDue.getSettle_flag();
        
        if(due_flag.intValue() != Integer.parseInt(MBSS_Key.CM_ACCOUNT_CHECKED)){
            throw new CMException(651);    
        }
        
        //生成调帐单
        
        
        // 减免应付款中的费用项目。
        
        
        String fee_type = (String) data.get("fee_type");
        String fee_amount = (String) data.get("fee_amount");
        String disc_man = (String) data.get("disc_man");
        Float disc_amount = Tools.convertStrToFloat((String)data.get("disc_amount"));
        Float unit_price = Tools.convertStrToFloat((String)data.get("unit_price"));
        String units = (String)data.get("units");
        Integer quantity = Tools.convertStrToInteger((String)data.get("quantity"));
        
        DueDetail aDueDetail = new DueDetail(debit_id);
        aDueDetail.setAmount(Tools.convertStrToFloat(fee_amount));
        aDueDetail.setFee_type(fee_type);
        aDueDetail.setDisc_man(disc_man);
        aDueDetail.setDisc_amount(disc_amount);
        aDueDetail.setUnit_price(unit_price);
        aDueDetail.setUnits(units);
        aDueDetail.setQuantity(quantity);
        Vector v_Detail = new Vector();
        v_Detail.addElement(aDueDetail);
        
        //修改明细
        aDue.updateItem(v_Detail);
        
        return new Resultobj();     
    
   }

   /**
    帐务减免
    @roseuid 3DF47BCD0206
    */
   public Resultobj account_Derate(HashMap data) throws CMException
   {
        String debit_id = (String) data.get("debit_id");
        //取得该帐单的明细。
        Due aDue = new Due(debit_id);
        aDue.getAllDetailByID();
        //判断该帐单是否可减免。
        Integer due_flag = aDue.getSettle_flag();
        
        if(due_flag.intValue() != Integer.parseInt(MBSS_Key.CM_ACCOUNT_NORMAL)){
            throw new CMException(650);    
        }
        
        //生成调帐单
        
        
        // 减免应付款中的费用项目。
        
        
        String fee_type = (String) data.get("fee_type");
        String fee_amount = (String) data.get("fee_amount");
        String disc_man = (String) data.get("disc_man");
        Float disc_amount = Tools.convertStrToFloat((String)data.get("disc_amount"));
        Float unit_price = Tools.convertStrToFloat((String)data.get("unit_price"));
        String units = (String)data.get("units");
        Integer quantity = Tools.convertStrToInteger((String)data.get("quantity"));
        
        DueDetail aDueDetail = new DueDetail(debit_id);
        aDueDetail.setAmount(Tools.convertStrToFloat(fee_amount));
        aDueDetail.setFee_type(fee_type);
        aDueDetail.setDisc_man(disc_man);
        aDueDetail.setDisc_amount(disc_amount);
        aDueDetail.setUnit_price(unit_price);
        aDueDetail.setUnits(units);
        aDueDetail.setQuantity(quantity);
        Vector v_Detail = new Vector();
        v_Detail.addElement(aDueDetail);
        
        //修改明细
        aDue.updateItem(v_Detail);
        
        return new Resultobj();
        
   }

   /**
    @roseuid 3DF47BD60173
    */
   public void bad_Debt() throws CMException
   {
   }

   /**
    @roseuid 3DF47BD9028F
    */
   public void account_Hangup() throws CMException
   {
   }

   /**
    @roseuid 3DF6A6D002B5
    */
   public Resultobj computeLateFee(HashMap data) throws CMException
   {
        String debit_id = (String) data.get("debit_id");
        Due aDue =new Due(debit_id);
        aDue.computeDelayFee();
        return new Resultobj();

   }

   /**
    @roseuid 3DF7F3EE0010
    */
   public void init(StateMachine urc)
   {
   }

   /**
    @roseuid 3DF7F3EE00A6
    */
   public void doStart()
   {
   }

   /**
    @roseuid 3DF7F3EE00E2
    */
   public Resultobj perform(Event ev) throws CMException
   {
    return null;
   }

   /**
    @roseuid 3DF7F3EE0179
    */
   public void doEnd()
   {
   }

   private Receipt_Detail[] getReceiptDetByDue(Due aDue) throws CMException
   {
        Receipt_Detail[] theReceiptDet ;
        Vector v_due_det = aDue.theDueDetail;
        int v_size = v_due_det.size();
        theReceiptDet = new Receipt_Detail[v_size];
        for(int i =0;i<v_size;i++){
            Receipt_Detail rec_temp = new Receipt_Detail();
            DueDetail aDueDet = (DueDetail) v_due_det.get(i);
            rec_temp.setAmount(aDueDet.getAmount());
            rec_temp.setFee_type(aDueDet.getFee_type());
            rec_temp.setQuantity(aDueDet.getQuantity());
            rec_temp.setUnit_price(aDueDet.getUnit_price());
            rec_temp.setUnits(aDueDet.getUnits());
            theReceiptDet[i] = rec_temp;
        }
        return theReceiptDet;
   }
}
