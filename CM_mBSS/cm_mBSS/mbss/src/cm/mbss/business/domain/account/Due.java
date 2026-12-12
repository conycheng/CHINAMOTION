/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.business.domain.account;

import cm.util.*;
import cm.exception.*;
import cm.mbss.util.*;
import cm.debug.*;
import java.util.Vector;
import java.util.*;

/**d
*/
public class Due
{

  //====attribute define begin=====
  public String debit_id;
  public String cust_id;
  public String cust_service_sn;
  public String tran_sn;
  public String debit_type;
  public Integer settle_flag;
  public String settle_date;
  public String amount;
  public String debit_date;
  public String memo;

  public Vector theDueDetail = new Vector();

  /*把Table的主键名称放在这里
    供getDetail,update,delete等函数使用
    注意:1.在使用本对象之前一定要把 pk_column_name替换成真实的ColumnName
         2.如果TABLE有多个主键则要对上述函数进行相应的改动*/
  private String table_pk = "pk_column_name";

  //====attribute define End=====

  //====attribute's get set method Begin=====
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
  public String getDebit_type(){
    return this.debit_type;
  }
  public void setDebit_type(String input){
    this.debit_type = input;
  }
  public Integer getSettle_flag(){
    return this.settle_flag;
  }
  public void setSettle_flag(Integer input){
    this.settle_flag = input;
  }
  public String getSettle_date(){
    return this.settle_date;
  }
  public void setSettle_date(String input){
    this.settle_date = input;
  }
  public String getAmount(){
    return this.amount;
  }
  public void setAmount(String input){
    this.amount = input;
  }
  public String getDebit_date(){
    return this.debit_date;
  }
  public void setDebit_date(String input){
    this.debit_date = input;
  }
  public String getMemo(){
    return this.memo;
  }
  public void setMemo(String input){
    this.memo = input;
  }
  //====attribute's get set method End=====


  public Due()
  {
  }
  public Due(String debit_id)
  {
    this.debit_id = debit_id ;
    //this.service_no = service_no ;
    //this.cust_id = "1";
    //this.cust_service_sn = "1";
    
  }

  /**
  @roseuid 3DDAF44D0202
  */

  public void query() throws CMException
  {
  }

  /**
   @roseuid 3DDAF45001AC
   */
  public void createDue()throws CMException
  {
        DueDAO dao = new DueDAO();
        CommonObj comobj = new CommonObj();
        String due_id = comobj.getSequence("SEQ_DEBIT_NOTE");
        this.setDebit_id(due_id);
        this.setSettle_flag(new Integer(MBSS_Key.CM_ACCOUNT_NORMAL));
        this.setDebit_type(MBSS_Key.CM_ACCOUNT_BUSINESS+"");
        dao.insert(this);
        int v_size = this.theDueDetail.size();
        Debugger.write("v_size : " + v_size );
        for (int i =0;i<v_size;i++) {
            DueDetail detail = (DueDetail) this.theDueDetail.get(i);
            detail.setDebit_id(this.debit_id) ;
            detail.insert();
        }

  }

  /**
   @roseuid 3DDAF4580140
   */

  public void update() throws CMException
  {

  }

  public Resultobj updateSettle_flag()  throws CMException
  {
    DueDAO dao = new DueDAO();
    Resultobj result = new Resultobj();
    result = dao.updateSettle_flag(this.debit_id,this.settle_flag);
    return result;

  }
  /**
    对应付款明细进行更改。
   */
  public void updateItem(Vector v_FeeItems) throws CMException
  {
        int size = v_FeeItems.size();
        float newAmount = Tools.convertStrToFloat(this.amount).floatValue();
        for(int i = 0 ;i < size; i++ ) {
            DueDetail aDetail = (DueDetail) v_FeeItems.get(i);
            int v_index = this.theDueDetail.indexOf(aDetail);
            System.out.println(" v_index : " + v_index);
            if(v_index == -1 ) continue;
            
            DueDetail oldDetail = (DueDetail)this.theDueDetail.get(v_index);
            Float old_Amount = new Float("0.00");
            
            if(oldDetail != null) {
                 old_Amount = oldDetail.getAmount();
            }
            newAmount = newAmount - (old_Amount.floatValue() - aDetail.getAmount().floatValue());
            aDetail.update();
            
            //this.theDueDetail.removeElementAt(v_index);
            this.theDueDetail.setElementAt(aDetail, v_index);
            
            
        }
        this.setAmount(newAmount+"");
        DueDAO dao = new DueDAO();
        dao.updateField("amount", this.getAmount(), this.getDebit_id());  
        
  }
  
  /**
    根据费用类型取得该笔应付款明细中的金额
   */
  private Float getAmountByFeeType(String fee_type) throws CMException
  {
        int size = this.theDueDetail.size();
        for(int i=0 ;i<size;i++){
            DueDetail aDueDetail = (DueDetail) this.theDueDetail.get(i);
            String old_fee_type = aDueDetail.getFee_type();
            if(fee_type.equals(old_fee_type )){
                return aDueDetail.getAmount();
            }
        }
        return new Float(0.00f);
  }


    /**
    新增费用项目。
  @roseuid 3DDAF46002A0
  */
  public void addItem(Vector v_FeeItems) throws CMException
  {
      
      
      int size = v_FeeItems.size();
      float newAmount = Tools.convertStrToFloat(this.amount).floatValue();
      for(int i = 0;i<size ;i++) {
        DueDetail aDetail = (DueDetail) v_FeeItems.get(i);
        aDetail.setDebit_id(this.getDebit_id());
        aDetail.insert();
          
        this.theDueDetail.addElement(aDetail);
          
        
        newAmount += aDetail.getAmount().floatValue();
      }
      this.setAmount(newAmount+ "");
      DueDAO dao = new DueDAO();
      dao.updateField("amount", this.getAmount(), this.getDebit_id());
  }
  
  
  
  public void getAllDetailByID() throws CMException
  {

    DueDAO dao = new DueDAO();
    Resultobj result = new Resultobj();
    result = dao.query(this.debit_id);
    if(result.getStatus() == CM_Key.CM_OK)
    {
      //this.account_month = result.getCell("debit_date",1);
      if(result.getRows()>1)
      {
        //应付主信息。

        this.debit_date = result.getCell(8,1);
        this.amount = result.getCell("amount",1);
        this.debit_id = result.getCell("debit_id", 1);
        this.debit_type = result.getCell("debit_type",1);
        
        this.settle_flag = Tools.convertStrToInteger(result.getCell("settle_flag",1));
        this.cust_id = result.getCell("cust_id",1);
        this.cust_service_sn = result.getCell("cust_service_sn",1);
        
        this.settle_date = result.getCell("settle_date",1);
        this.memo = result.getCell("memo",1);
        
        

        // 增加费用明细信息。
        this.addDueDetail();
      }else {
        throw new cm.exception.CMException(-1,"没有找到相应的记录!");
      }
    }

  }

  private void addDueDetail() throws CMException
  {

    DueDetail detail = new DueDetail();
    detail.setDebit_id(this.debit_id);
    Resultobj result = detail.getAllDetail();
    if(result.getStatus()== CM_Key.CM_OK) {
        int rows = result.getRows();
        for(int i = 1;i<rows;i++){
           DueDetail d_temp = new DueDetail();
           d_temp.setDebit_id(this.debit_id );
           
           
           d_temp.setFee_type(result.getCell("fee_type",i));
           d_temp.setOpr_id(result.getCell("opr_id",i));

           d_temp.setAmount(Tools.convertStrToFloat(result.getCell("amount",i)));
           d_temp.setDisc_amount(Tools.convertStrToFloat(result.getCell("disc_amount",i)));
           d_temp.setUnit_price(Tools.convertStrToFloat(result.getCell("unit_price",i)));
           d_temp.setUnits(result.getCell("units",i));
           d_temp.setQuantity(Tools.convertStrToInteger(result.getCell("quanity",i)));
           d_temp.setMemo(result.getCell("memo",i));

           this.theDueDetail.addElement(d_temp);
     System.out.println(" Debit : " + d_temp.getDebit_id()  ) ;
        }

    }

  }
  //public void getDetailByAccountDate(String months) throws CMException{}

  //得到帐户应付费主表信息。
  public Resultobj getAllDueByAccount()throws CMException
  {
    DueDAO dao = new DueDAO();
    return dao.query(this);

  }

  //得到帐户应付费主表信息。
  public Resultobj getDueById(String debit_id)throws CMException
  {
    DueDAO dao = new DueDAO();
    return dao.query(debit_id);


  }

  //得到帐户应付费金额。
  public Resultobj getDueAmountByAccount()throws CMException
  {
    DueDAO dao = new DueDAO();
    return dao.queryAmount(this);

  }
//得到帐户应付费主表月份和明细表信息。settle_flag：'0'时为未付，'1'为已付

  public Resultobj getDueDetialByAccount()throws CMException
   {
     DueDAO dao = new DueDAO();
     return dao.queryDetail(this);

   }
   
  //得到该应付的原始金额
  public Float getRealAmount() throws CMException
  {
        return new Float("0.00");
  }

 public Resultobj computeDelayFee() throws CMException
 {
    Debugger.enter(this, "computeDelayFee " );
    this.getAllDetailByID();
    float delay_amount = 0.00f ; 
    Calendar cal_debit = Calendar.getInstance();
    Debugger.write("debit date : " + debit_date); 
    cal_debit.setTime(new java.util.Date(this.debit_date));
    //cal_debit.add(Calendar.MONTH, 2);//需在参数表中设置。
    cal_debit.add(Calendar.DATE, 1);// 需在参数表中设置。
    
    java.util.Date today_date = new java.util.Date();
    Calendar cal_today = Calendar.getInstance();
    cal_today.setTime(today_date);
    Debugger.write(cal_today.getTime() + " || " + cal_debit.getTime());    
    
    if(cal_today.after(cal_debit)){
        long l_time = today_date.getTime();
        long d_time = cal_debit.getTime().getTime();
        
        int compute_day =(int)( (l_time - d_time)/(24*60*60*1000));
        
        Debugger.write(" Due Amount : " + this.getAmount() + " Late Fee Day : " + compute_day);
        
        delay_amount = Tools.convertStrToFloat(this.getAmount()).floatValue() * compute_day * 0.003f ;//滞纳金汇率。（需在参数表中设置）
        
        System.out.println(" Delay Amount : " + delay_amount);
        
        DueDetail aDetail = new DueDetail();
        aDetail.setDebit_id(this.debit_id);
        aDetail.setAmount(new Float(delay_amount));
        aDetail.setFee_type(MBSS_Key.CM_FEE_DELAY);
        Vector v_detail = new Vector();
        v_detail.addElement(aDetail);
        if(this.theDueDetail.contains(aDetail)){
            this.updateItem(v_detail);
        }else {
            this.addItem(v_detail);
        }
        
    }
    return new Resultobj();
    
    
 }
 private void setFeeDetail() throws CMException
 {
       
 }

}
