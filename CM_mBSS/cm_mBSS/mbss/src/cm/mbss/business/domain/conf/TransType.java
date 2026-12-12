/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:\\workproject\\mBSS\\src\\cm\\mbss\\business\\domain\\conf\\TransType.java

package cm.mbss.business.domain.conf;

import cm.mbss.util.*;
import cm.util.*;
import cm.exception.*;
import cm.debug.*;

import java.util.*;


/**
 */
public class TransType
{
   public TransFeeItems[] theTransFeeItems;

   public String tran_type;
   public String pack_id;
   public String tran_type_desc;
   public String memo;
   public String flag;
    //====attribute's get set method Begin=====
    public String getTran_type(){
    return this.tran_type;
    }
    public void setTran_type(String input){
    this.tran_type = input;
    }
    public String getPack_id(){
    return this.pack_id;
    }
    public void setPack_id(String input){
    this.pack_id = input;
    }
    public String getTran_type_desc(){
    return this.tran_type_desc;
    }
    public void setTran_type_desc(String input){
    this.tran_type_desc = input;
    }
    public String getMemo(){
    return this.memo;
    }
    public void setMemo(String input){
    this.memo = input;
    }
    public String getFlag(){
    return this.flag;
    }
    public void setFlag(String input){
    this.flag = input;
    }
    //====attribute's get set method End=====

   public TransType()
   {
   }

   public TransType(String propValue)
   {
        this.tran_type = propValue ;
   }
   /**
    @roseuid 3DCF207C007C
    */
   public void getTransItem() throws CMException
   {
        TransFeeItems items = new TransFeeItems(this.tran_type);
        String conditionStr = " A.TRAN_TYPE = " + Tools.CM_setSQLString(this.tran_type);
        Resultobj result = items.query(conditionStr) ;
        if(result.getStatus() == CM_Key.CM_OK){
            int items_size = result.size();
            this.theTransFeeItems = new TransFeeItems[items_size];
            for(int i =0;i<items_size;i++){
                this.theTransFeeItems[i] = (TransFeeItems)result.get(i);
                FeeItems aItem = new FeeItems();
                aItem.setFee_type(this.theTransFeeItems[i].getFee_type());
                aItem.getDetail();
                this.theTransFeeItems[i].aFeeItems =aItem;


            }
        }


   }

   /**
    @roseuid 3DCF20820193
    */
   public void listFeeItems() throws CMException
   {
      this.getTransItem();
   }

   /**
    @roseuid 3DCF208A019F
    */
   public void addFeeItems() throws CMException
   {
   }

   /**
    @roseuid 3DCF208F007A
    */
   public void removeFeeItem() throws CMException
   {
   }

   /**
    @roseuid 3DCF209602FB
    */
   public void updateFeeItems() throws CMException
   {
   }

   /**
    @roseuid 3DF47CF6034D
    */
   public void insert() throws CMException
   {
        TransTypeDAO dao = new TransTypeDAO();
        dao.insert(this);
   }

   /**
    @roseuid 3DF47CFB019C
    */
   public void update() throws CMException
   {
        TransTypeDAO dao = new TransTypeDAO();
        dao.update(this);
   }

   /**
    @roseuid 3DF47CFC03C4
    */
   public void delete() throws CMException
   {
        TransTypeDAO dao = new TransTypeDAO();
        dao.delete(this.tran_type);
   }

   /**
    @roseuid 3DF47CFF02EC
    */
   public void getDetail() throws CMException
   {
        TransTypeDAO dao = new TransTypeDAO();
        Resultobj result = dao.getDetail(this.tran_type);
        //A.TRAN_TYPE,A.PACK_ID,A.TRAN_TYPE_DESC,A.MEMO,A.FLAG
        this.pack_id = result.getCell(1,1);
        this.tran_type_desc = result.getCell(2, 1) ;
        this.memo = result.getCell(3, 1) ;
        this.flag = result.getCell(4, 1) ;

        this.listFeeItems();

   }


   /**
        该方法用来判断该交易类型是否需要产生应付款信息。
    */
   public boolean isCreateDebit() throws CMException
   {
        return true;
   }
   /**
        检查该交易类型的办理方式是否符合业务规范的要求。
    */
   public boolean checkOperatorStyle() throws CMException
   {
        return true;
   }

   /**
        检查该交易类型是否需要做销帐处理。
    */
   public boolean isPayAccount() throws CMException
   {
        return true;
   }


}
