/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:\\workproject\\mBSS\\src\\cm\\mbss\\business\\domain\\account\\Receipt.java

package cm.mbss.business.domain.account;
import cm.exception.CMException;
import cm.debug.*;
import cm.util.*;
import cm.mbss.util.*;
import cm.mbss.business.domain.trade.*;

import java.util.*;

public class Receipt 
{
   public Trade theTrade;
   public Receipt_Detail theReceipt_Detail[];
   
   //====attribute define begin=====
  public String receipt_sn;
  public String debit_id;
  public String cust_id;
  public String cust_service_sn;
  public String tran_sn;
  public String amount;
  public String memo;
  
  //====attribute's get set method Begin=====
  public String getReceipt_sn(){
    return this.receipt_sn;
  }
  public void setReceipt_sn(String input){
    this.receipt_sn = input;
  }
  public String getDebit_id(){
    return this.debit_id;
  }
  public void setDebit_id(String input){
    this.debit_id = input;
  }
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
  public String getTran_sn(){
    return this.tran_sn;
  }
  public void setTran_sn(String input){
    this.tran_sn = input;
  }
  public String getAmount(){
    return this.amount;
  }
  public void setAmount(String input){
    this.amount = input;
  }
  public String getMemo(){
    return this.memo;
  }
  public void setMemo(String input){
    this.memo = input;
  }
  //====attribute's get set method End=====
   
   public Receipt() 
   {
    
   }
   
   /**
   @roseuid 3DDAF0C902D0
   新增实收款记录。
   */
   public void addReceipt() throws CMException
   {
        ReceiptDAO dao = new ReceiptDAO();
        CommonObj comobj = new CommonObj();
        String receipt_id= comobj.getSequence("SEQ_RECEIPT");
        this.setReceipt_sn(receipt_id);
        dao.insert(this);
        
        if(theReceipt_Detail !=null){
            int det_size = theReceipt_Detail.length;
            for(int i = 0;i<det_size;i++){
                Receipt_Detail aDetail = theReceipt_Detail[i];
                aDetail.setReceipt_sn(this.receipt_sn);
                aDetail.addNew();
            }
        }
   }
   
   /**
   @roseuid 3DDAF42B0113
   */
   public void writeOff(Due aDue) throws CMException
   {
      
      float due_Amount = Float.parseFloat(aDue.getAmount());
      float receipt_Amount = Float.parseFloat(this.getAmount());
      if(receipt_Amount == due_Amount){
          aDue.setSettle_flag(new Integer(MBSS_Key.CM_ACCOUNT_CHECKED))  ;
          aDue.updateSettle_flag();
          this.setDebit_id(aDue.getDebit_id());
          ReceiptDAO dao = new ReceiptDAO();
          dao.updDebitId(this);
          
      }else{
        throw new CMException(-1,"对冲失败：实收和应付不一致！");
      }
      
   }
   /**
    根据条件查询实收款的情况。
   */
   public Resultobj qryReceiptByTranSN(String tran_sn) throws CMException
   {
        ReceiptDAO dao = new ReceiptDAO();
        return dao.query(new Vector());
        
   }
   /**
    取得实收款的明细。
   */
   public void getDetail() throws cm.exception.CMException
   {
        ReceiptDAO dao = new ReceiptDAO();
        Vector v= new Vector();
        ConditionObj condition = new ConditionObj("RECEIPT_SN","=",this.receipt_sn);
        v.addElement(condition);
        Resultobj result = dao.query(v);
        if(result.getStatus()== CM_Key.CM_OK && result.getRows()>1){
            this.receipt_sn = result.getCell("RECEIPT_SN",1);
            this.debit_id = result.getCell("DEBIT_ID",1);
            this.cust_id = result.getCell("CUST_ID",1);
            this.cust_service_sn = result.getCell("CUST_SERVICE_SN",1);
            this.tran_sn = result.getCell("TRAN_SN",1);
            this.amount = result.getCell("AMOUNT",1);
            this.memo = result.getCell("MEMO",1);
        }else {
            throw new CMException(-1,"没有找到相关的数据!");
        }
        
   }
}
