/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:\\workproject\\mBSS\\src\\cm\\mbss\\business\\domain\\conf\\FeeItems.java

package cm.mbss.business.domain.conf;
import java.util.*;
import java.sql.*;
import cm.mbss.util.*;
import cm.util.*;
import cm.exception.*;

/**
 */
public class FeeItems
{

   public FeeItems()
   {
   }

   public FeeItems(String fee_type)
   {
        this.fee_type = fee_type ;
   }

   //====attribute define begin=====
  public String fee_type;
  public String service_id;
  public String company_id;
  public String invoice_code;
  public Float price;
  public String fee_name;

  //====attribute's get set method Begin=====
  public String getFee_type(){
    return this.fee_type;
  }
  public void setFee_type(String input){
    this.fee_type = input;
  }
  public String getService_id(){
    return this.service_id;
  }
  public void setService_id(String input){
    this.service_id = input;
  }
  public String getCompany_id(){
    return this.company_id;
  }
  public void setCompany_id(String input){
    this.company_id = input;
  }
  public String getInvoice_code(){
    return this.invoice_code;
  }
  public void setInvoice_code(String input){
    this.invoice_code = input;
  }
  public Float getPrice(){
    return this.price;
  }
  public void setPrice(Float input){
    this.price = input;
  }
  public String getFee_name(){
    return this.fee_name;
  }
  public void setFee_name(String input){
    this.fee_name = input;
  }
  //====attribute's get set method End=====

   /**
    @roseuid 3DF47D73037F
    */
   public void insert() throws CMException
   {
   }

   /**
    @roseuid 3DF47D770046
    */
   public void update() throws CMException
   {
   }

   /**
    @roseuid 3DF47D780372
    */
   public void delete() throws CMException
   {
   }

   /**
    @roseuid 3DF47D7B006A
    */
   public void getDetail() throws CMException
   {
        FeeItemsDAO dao = new FeeItemsDAO();
        Resultobj result = dao.getDetail(this.fee_type) ;

        this.fee_type = result.getCell(0,1);
        this.service_id = result.getCell(1,1);
        this.company_id = result.getCell(2,1);
        this.invoice_code = result.getCell(3,1);
        
        this.price = Tools.convertStrToFloat(result.getCell(4,1));
        this.fee_name = result.getCell(5,1);

   }
}
