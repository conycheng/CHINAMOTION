/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:\\workproject\\mBSS\\src\\cm\\mbss\\business\\domain\\account\\DueDetail.java

package cm.mbss.business.domain.account;

import cm.util.*;
import cm.mbss.util.*;

/**
 */
public class DueDetail
{

   public String debit_id;
   public String fee_type;
   public String opr_id;
   public Float disc_amount;
   public Float amount;
   public Float unit_price;
   public String units;
   public Integer quantity;
   public String memo;
   public String disc_man;

   //====attribute's get set method Begin=====
  public String getDebit_id(){
    return this.debit_id;
  }
  public void setDebit_id(String input){
    this.debit_id = input;
  }
  public String getFee_type(){
    return this.fee_type;
  }
  public void setFee_type(String input){
    this.fee_type = input;
  }
  public String getOpr_id(){
    return this.opr_id;
  }
  public void setOpr_id(String input){
    this.opr_id = input;
  }
  public Float getDisc_amount(){
    return this.disc_amount;
  }
  public void setDisc_amount(Float input){
    this.disc_amount = input;
  }
  public Float getAmount(){
    return this.amount;
  }
  public void setAmount(Float input){
    this.amount = input;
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
  public Integer getQuantity(){
    return this.quantity;
  }
  public void setQuantity(Integer input){
    this.quantity = input;
  }
  public String getMemo(){
    return this.memo;
  }
  public void setMemo(String input){
    this.memo = input;
  }

  public String getDisc_man(){
    return this.disc_man;
  }
  public void setDisc_man(String input){
    this.disc_man = input;
  }

  //====attribute's get set method End=====


   public DueDetail()
   {
   }

   public DueDetail(String debit_id)
   {
        this.debit_id = debit_id ; 
   }

   public Resultobj getAllDetail(String debit_id) throws cm.exception.CMException{
     DueDetailDAO dao = new DueDetailDAO();
     return dao.qryDueDetailByID(debit_id);

   }
   public Resultobj getAllDetail() throws cm.exception.CMException{
     DueDetailDAO dao = new DueDetailDAO();
     return dao.qryDueDetailByID(this.debit_id);
     
   }
   public void insert() throws cm.exception.CMException{
        DueDetailDAO dao = new DueDetailDAO();
        dao.insert(this);
   }

   public void update() throws cm.exception.CMException{
        DueDetailDAO dao = new DueDetailDAO();
        dao.update(this);
   }

   public void delete() throws cm.exception.CMException{
   }

   public void getDetail()throws cm.exception.CMException{
    
        
   }
   
   public boolean equals(Object obj){
        boolean retValue = false; 

        
        if(obj instanceof DueDetail){
            
            DueDetail aDetail = (DueDetail) obj; 
            String aFee_type = aDetail.getFee_type();
            String aDue_id = aDetail.getDebit_id();
            if(aDue_id != null && aDue_id.equals(this.debit_id)){
                if(aFee_type != null && aFee_type.equals(this.fee_type)){
                    return true; 
                }
            }
        }
        return retValue; 
   }
   
   public int hashCode(){
        return this.debit_id.hashCode() ^ this.fee_type.hashCode();
   }

}
