/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:\\workproject\\mBSS\\src\\cm\\mbss\\business\\domain\\account\\Receipt_Detail.java

package cm.mbss.business.domain.account;

import cm.util.*;
import cm.mbss.util.*;
import cm.debug.*;
import cm.exception.*;

/**
 */
public class Receipt_Detail
{

   //====attribute define begin=====
  public String fee_type;
  public String receipt_sn;
  public Float amount;
  public Integer quantity;
  public Float unit_price;
  public String units;

  /*把Table的主键名称放在这里
    供getDetail,update,delete等函数使用
    注意:1.在使用本对象之前一定要把 pk_column_name替换成真实的ColumnName
         2.如果TABLE有多个主键则要对上述函数进行相应的改动*/
  private String table_pk = "pk_column_name";

  //====attribute define End=====

  //====attribute's get set method Begin=====
  public String getFee_type(){
    return this.fee_type;
  }
  public void setFee_type(String input){
    this.fee_type = input;
  }
  public String getReceipt_sn(){
    return this.receipt_sn;
  }
  public void setReceipt_sn(String input){
    this.receipt_sn = input;
  }
  public Float getAmount(){
    return this.amount;
  }
  public void setAmount(Float input){
    this.amount = input;
  }
  public Integer getQuantity(){
    return this.quantity;
  }
  public void setQuantity(Integer input){
    this.quantity = input;
  }
  public Float getUnit_price(){
    return this.unit_price;
  }
  public void setUnit_price(Float input){
    this.unit_price = input;
  }
  public String getUnits(){
    return this.units;
  }
  public void setUnits(String input){
    this.units = input;
  }
  //====attribute's get set method End=====
   public Receipt_Detail()
   {
   }
   public void addNew() throws CMException
   {
       ReceiptDetDAO dao = new ReceiptDetDAO();
       dao.insert(this);
   }
   public void getDetail() throws CMException
   {
        ReceiptDetDAO dao = new ReceiptDetDAO();
        Resultobj result = dao.getDetail(this.receipt_sn, this.fee_type );

        this.fee_type = result.getCell( 0,1);
        this.receipt_sn = result.getCell( 1,1);

        this.amount = Tools.convertStrToFloat(result.getCell( 2,1));
        this.quantity = Tools.convertStrToInteger(result.getCell( 3,1));
        this.unit_price = Tools.convertStrToFloat(result.getCell( 4,1));
        this.units = result.getCell( 5,1);

   }
   
   public boolean equals(Object obj){
        boolean retValue = false; 

        
        if(obj instanceof Receipt_Detail){
            
            Receipt_Detail aDetail = (Receipt_Detail) obj; 
            String aFee_type = aDetail.getFee_type();
            String receipt_id = aDetail.getReceipt_sn();
            if(receipt_id  != null && receipt_id .equals(this.receipt_sn)){
                if(aFee_type != null && aFee_type.equals(this.fee_type)){
                    return true; 
                }
            }
        }
        return retValue; 
   }
   
   public int hashCode(){
        return this.receipt_sn.hashCode() ^ this.fee_type.hashCode();
        
   }
}
