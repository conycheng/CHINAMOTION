/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmcejb;
import java.sql.*;
import java.util.*;
import java.lang.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;

/**
 * Descripe ： 该类用于修改单品序列号的后台数据操作。
 * @author  ： Huaquan.Chueng.
 * @version ： Version 0.1a
 * History  ：
 *       　    １. Created by Huaquan.Chueng at 2001-04-19 09:24am.
 */
public class ModeMaintenance extends CMObj {
    /**
     *   缺省构造函数
     */
    public ModeMaintenance(){
    }
    /**
     *   描述      ：    根据入库单号查询一类产品清单
     *   @param          String order_num -- 入库单号
     *   @return         ctModeQuery 
     *                        只有当ctModeQuery.i_result == CM_OK 时，才可访问ctModeQuery.v_Mode_Detail
     *                        ,其中v_Mode_Detail 中保存的是 ModeQueryDetail 对象。
     *   @author         Huaquan.Chueng.
     *   History   :
     *                   1.Created by Huaquan.chueng at 2001-04-22 13:00.
     */
    public ctModeQuery qryMode(String order_num){
       ctModeQuery result = new ctModeQuery();
       
       if(order_num==null|| order_num.equals("")){
         result.i_result = super.CM_ERROR;
         result.ST_ErrorMsg = super.CM_getSysMsg("PE12");//" 没有输入入库单号！！！";
         return result;
       }
       CMData dbObj = new CMData();
       if(dbObj.DBConnect() != super.CM_OK){
         result.i_result = super.CM_ERROR;
         result.ST_ErrorMsg = super.CM_getSysMsg("PE03");//" 数据库连接失败，请稍后再试！";
         return result;
       }
       if(getOrderStatus(dbObj,order_num)==1){
         result.i_result = super.CM_ERROR;
         result.ST_ErrorMsg = super.CM_getSysMsg("PE13");//" 该入库单已经生效，你不能修改";
         return result;
       }
       try {
         String sql = "";
         sql += " select " ;
         /* field */
         
         sql += " a.GOODS_SN,b.MODEL_NAME" ;
         
         /* table */
         
         sql += " from GOODS_FIRST a,MODEL b " ;
         
         /* condition */
         
         sql += " where a.STOR_REC_NO = '" + order_num + "'";
         sql += " and b.MODEL_CODE = a.MODEL_CODE ";
         ResultSet res = dbObj.DBSelect(sql);
         Vector v_Model_Detail = new Vector();
         int count = 0;
         while(res.next()){
            count ++;
            ModeQueryDetail detail = new ModeQueryDetail();
            String goods_sn = res.getString("GOODS_SN");
            if(goods_sn==null)goods_sn = "";
            String mode_code = res.getString("MODEL_NAME");
            if(mode_code==null)mode_code = "";
            
            detail.setProduct_Name(mode_code);
            detail.setProduct_SN(goods_sn);
            v_Model_Detail.addElement(detail);
            
         }
         result.i_result = super.CM_OK;
         result.v_Mode_Detail = v_Model_Detail;
         //result.ST_ErrorMsg = " 成功返回 ";
         return result;
         
       } catch (Exception e) {
         e.printStackTrace();
         result.i_result = super.CM_ERROR;
         result.ST_ErrorMsg = super.CM_getSysMsg("PE14");//" 发生错误";
         
       } finally {
         dbObj.DBClose();
       }
       return result;
    }
    /**
     *    描述：        判断入库单是否已经生效。
     */
    private int getOrderStatus(CMData dbObj,String order_num){
       int returnValue = 1;
       try {
         String sql = "";
         sql += " select " ;
         sql += " STOR_REC_IFVALID ";
         sql += " from STORE_IN_REC ";
         sql += " where STOR_REC_NO = '" + order_num + "'";
         ResultSet res = dbObj.DBSelect(sql);
         if(res.next()){
            returnValue = res.getInt("STOR_REC_IFVALID");
         }
       } catch (Exception e) {
         returnValue = 1;
       } finally {
         
       } 
       return returnValue;
    }
    
    /**
     *   描述      ：    修改单品序列号
     *   @param          String order_num -- 入库单号
     *                   ctModeQuery      data.
     *   @return         ctResult 
     *   @author         Huaquan.Chueng.
     *   History   :
     *                   1.Created by Huaquan.chueng at 2001-04-22 13:00.
     */
    public ctResult updateMode(ctModeQuery data,String order_num) {
      ctResult result = new ctResult();
      
      if(order_num==null|| order_num.equals("")){
        result.i_result = super.CM_ERROR;
        result.ST_ErrorMsg = super.CM_getSysMsg("PE12");//" 没有输入入库单号！！！";
        return result;
      }
      if(data==null||data.v_Mode_Detail.size()==0){
        result.i_result = super.CM_ERROR;
        result.ST_ErrorMsg = super.CM_getSysMsg("PE15");//" 没有输入数据！！";
        return result; 
      }
      CMData dbObj = new CMData();
      if(dbObj.DBConnect() != super.CM_OK){
        result.i_result = super.CM_ERROR;
        result.ST_ErrorMsg =super.CM_getSysMsg("PE03");// " 数据库连接失败，请稍后再试！";
        return result;
      }
      if(getOrderStatus(dbObj,order_num)==1){
         result.i_result = super.CM_ERROR;
         result.ST_ErrorMsg = super.CM_getSysMsg("PE13");//" 该入库单已经生效，你不能修改";
         return result;
      }
      
      try {
         Vector v_Mode_Detail = data.v_Mode_Detail;
         for(int i=0;i< v_Mode_Detail.size(); i++){
            Object obj = v_Mode_Detail.get(i);
            if(obj instanceof ModeQueryDetail){
               ModeQueryDetail detail = (ModeQueryDetail) obj;
               String old_goods_sn = detail.getProduct_SN();
               String new_goods_sn = detail.getProduct_SN_New();
               if(old_goods_sn == null || old_goods_sn.equals("")){
                  result.i_result = super.CM_ERROR;
                  result.ST_ErrorMsg =super.CM_getSysMsg("PE15");// " 没有输入数据！！";
                  return result; 
               }
               if(new_goods_sn == null || new_goods_sn.equals("")){
                  result.i_result = super.CM_ERROR;
                  result.ST_ErrorMsg = super.CM_getSysMsg("PE16");//" 没有输入新的序列号！！";
                  return result; 
               }
               if(isSNUsed(dbObj,new_goods_sn)){
                  result.i_result = super.CM_ERROR;
                  result.ST_ErrorMsg =super.CM_getSysMsg("PE17");// " 序列号重复！！";
                  return result;
               }
               if(!doUpdate(dbObj,old_goods_sn,new_goods_sn,order_num)){
                  dbObj.DBRollback();
                  result.i_result = super.CM_ERROR;
                  result.ST_ErrorMsg = super.CM_getSysMsg("PE18");//" 修改失败";
                  return result;    
               }
            }
         }
         dbObj.DBCommit();
         result.i_result = super.CM_OK;
         //result.ST_ErrorMsg = " 修改成功";
         return result;    
      }catch (Exception e){
         result.i_result = super.CM_OK;
         result.ST_ErrorMsg =super.CM_getSysMsg("PE14");// e.getMessage();
      } finally {
         dbObj.DBClose();
      }
      return result;
      
    }
    /**
     *   描述     ：       判断一个序列号是否被使用。
     */
    public boolean isSNUsed(CMData dbObj,String sn){
       boolean returnValue = false;
       try {
          String sql = "";
          sql += " select " ;
          sql += " count(*) ";
          sql += " from GOODS_FIRST "; 
          sql += " where GOODS_SN = '" + sn + "'";
          ResultSet res = dbObj.DBSelect(sql);
          if(res.next()){
             int count = res.getInt(1);
             if(count>=1){
                returnValue = true;
             }
          }
       } catch (Exception e) {
          returnValue = false;
       } finally {
       }
       return returnValue;
    }
    
    /**
     *   描述     ：    修改商品序列好
     *   
     */
     
    
    private boolean doUpdate(CMData dbObj, String old_goods_sn,
                              String new_goods_sn,String order_num){
       boolean returnValue = false;
       try {
          String sql = "";
          sql += " update GOODS_FIRST set ";
          sql += " GOODS_SN = '" + new_goods_sn +"'";
          sql += " where GOODS_SN = '" + old_goods_sn + "'";
          sql += " and STOR_REC_NO = '" + order_num + "'";
          if(dbObj.DBExecute(sql)==super.CM_OK){
            return true;
          }
       } catch(Exception e) {
            returnValue = false;
       } finally {
       }
       return returnValue;
    }
   
}