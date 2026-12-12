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
 * Descripe ： 该类用于盘点的后台数据操作。
 * @author  ： Huaquan.Chueng.
 * @version ： Version 0.1a
 * History  ：
 *       　    １. Created by Huaquan.Chueng at 2001-04-19 09:24am.
 */

public class StoreCheck extends CMObj {
   
    public StoreCheck(){
    }
    /**
     *  描述： 该方法用于处理盘点前端截面的数据请求。
     *  参数： boolean blank： true  --  输出空白表格（未输入盘点数据）
	  *	                      false --  输出已输入盘点数据，此时需加上日期即date.
	  *      	String store_id -- 营业点编号               
     *         String data  -- 盘点的时间(当blank 为 false时需输入）格式:YYYY-MM-DD
     *  返回： ctStoreQuery
     *  @author Huaquan.Chueng
     *  @version v0.1a
     *  History :
     *            1. Created by Huaquan.Chueng at 2001-04-20 18:00pm.
     */
    public ctStoreQuery qryStore(String store_id,boolean blank,String date) {
	   ctStoreQuery result = new ctStoreQuery();
	   
	   if(store_id==null||store_id.equals("")){
	      result.i_result = super.CM_ERROR;
	      result.ST_ErrorMsg=super.CM_getSysMsg("PE26");//"没有输入营业点编号！！！" ;// May get from sys error message.
	      return result;
	   }
	   CMData dbObj = new CMData();
	   if(dbObj.DBConnect()!=super.CM_OK){
	      result.i_result = super.CM_ERROR;
	      result.ST_ErrorMsg=super.CM_getSysMsg("PE03");//"连接数据库失败！！！" ;// May get from sys error message.
	      return result;
	   }
	   /*
	    * Set Head Data.
	    */
	   StoreHead head = new StoreHead();
	   String sql = "";
	   sql += " select " ;
	   
	   
	   sql += " STOR_NAME " ;
	   sql += " from STORE ";
	   sql += " where STOR_ID = '" + store_id  + "'";
	   ResultSet res = dbObj.DBSelect(sql);
	   if(res==null){
	         dbObj.DBClose();
	         result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg=super.CM_getSysMsg("PE18");//"操作失败！！！" ;// May get from sys error message.
	         return result;
	   }
	   try{
	      if(!res.next()){
	         dbObj.DBClose();
	         result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg=super.CM_getSysMsg("PE19");//"Data Not Found!" ;// May get from sys error message.
	         return result; 
   	       
	      }else {
   	      
	         result.i_result = super.CM_OK;
	         String store_name = res.getString("STOR_NAME");
	         if(store_name==null)store_name = "";
	         
	         head.setStore_Id(store_id);
	         head.setStore_Name(store_name);
	         java.text.SimpleDateFormat formater = new java.text.SimpleDateFormat("yyyy-MM-dd");
	         head.setPrint_Date(formater.format(new java.util.Date()));
	         result.store_head = head;
	      }
	   }catch(Exception e) {
	      dbObj.DBClose();
	      result.i_result = super.CM_ERROR;
	      result.ST_ErrorMsg=super.CM_getSysMsg("PE14");//"操作失败！！！" ;// May get from sys error message.
	      return result;
	   }
	   /*
	    * Set detail Data.
	    */
	   if(blank){
	      
	      
	      result = getStoreInfoFromDB(result,dbObj,store_id);
	      
	   }else {
	      sql = "select ";
	      sql += " STORE_CHECK_TIME,PERS_USERNAME" ;
	      sql += " from STORE_CHECK";
	      sql += " where stor_id = '" + store_id + "'";
	      res = dbObj.DBSelect(sql);
	      if(res==null){
	            dbObj.DBClose();
	            result.i_result = super.CM_ERROR;
	            result.ST_ErrorMsg=super.CM_getSysMsg("PE14");//"操作失败！！！" ;// May get from sys error message.
	            return result;
	      }
	      try{
	         if(!res.next()){
	            dbObj.DBClose();
	            result.i_result = super.CM_ERROR;
	            result.ST_ErrorMsg=super.CM_getSysMsg("PE19");//"Data Not Found!" ;// May get from sys error message.
	            return result; 
      	       
	         }else {
      	      
	            result.i_result = super.CM_OK;
	            
	            String print_date = res.getString("STORE_CHECK_TIME");
	            if(print_date==null)print_date = "";
	            String user_name = res.getString("PERS_USERNAME");
	            if(user_name ==null)user_name = "";
	            head.setOperator_Id(user_name);
	            head.setPrint_Date(print_date);
	            //result.store_head = head;
	         }
	      }catch(Exception e) {
	         dbObj.DBClose();
	         result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg=super.CM_getSysMsg("PE14");//"操作失败！！！" ;// May get from sys error message.
	         return result;
	      }
   	      
	         result = getStoreCheckInfoFromDB(result,dbObj,store_id,date);
	      }
	   dbObj.DBClose();
	   return result;
	}
	
	/**
     *  描述： 该方法用于把前台的数据入库
     *  参数： ctStoreQuery ： 前台传入的数据
	  *      	mode  -- 1 修改资料
	                  -- 0 新增资料
     *         
     *  返回： ctResult
     *  @author Huaquan.Chueng
     *  @version v0.1a
     *  History :
     *            1. Created by Huaquan.Chueng at 2001-04-20 18:00pm.
     */
     
	public ctResult updateStore(ctStoreQuery data,int mode) {
	   ctResult returnValue = new ctResult();
	     CMData dbObj = new CMData();
	     returnValue.ST_ErrorMsg = "错误！"; // May get from system error message.
	     returnValue.ST_ReturnMsg = " 错误！";
	     returnValue.i_result = super.CM_ERROR;
	     if(dbObj.DBConnect()!=super.CM_OK){
	         returnValue.ST_ErrorMsg =super.CM_getSysMsg("PE14");// "错误！"; // May get from system error message.
	         returnValue.ST_ReturnMsg = super.CM_getSysMsg("PE03");//" 连接数据库失败！！请稍后再试！";
	         returnValue.i_result = super.CM_ERROR;
	         return returnValue;
	     }
	     StoreHead head = data.store_head;
	     Vector v_Detail = data.v_Store_Detail;
	     
	     /**
	      * Make Sql String.
	      */
	     String sql = "";
	     if(mode==0){ // Add New.
	        if(doAddStoreCheck(head,v_Detail,dbObj)!= super.CM_OK){
	            returnValue.ST_ErrorMsg = super.CM_getSysMsg("PE14");//"错误！"; // May get from system error message.
	            returnValue.ST_ReturnMsg = super.CM_getSysMsg("PE03");//"添加数据失败！！请稍后再试！";
	            returnValue.i_result = super.CM_ERROR;
	            dbObj.DBRollback();
	            return returnValue;
	        }
	        returnValue.ST_ReturnMsg = "添加数据成功！";
	        dbObj.DBCommit();
	   
	     }else if(mode==1){// Update .
	        if(doUpdateStoreCheck(head,v_Detail,dbObj)!=super.CM_OK){
               returnValue.ST_ErrorMsg = super.CM_getSysMsg("PE14");//"错误！"; // May get from system error message.
	            returnValue.ST_ReturnMsg = super.CM_getSysMsg("PE03");//"修改数据失败！！请稍后再试！";
	            returnValue.i_result = super.CM_ERROR;
	            dbObj.DBRollback();
	            return returnValue;	         
	        }
	        returnValue.ST_ReturnMsg = "修改数据成功！";
	        dbObj.DBCommit();
	     }
	     returnValue.ST_ErrorMsg = "正确！";
	     returnValue.i_result = super.CM_OK;
	     return returnValue;
	}
	
	
	
	
	/**
     *  描述： 取得空白盘点表
     *  参数：  ctStoreQuery --  返回给前端的结果集
	  *
	  *      	
     *         
     *  返回： ctStoreQuery
     *  @author Huaquan.Chueng
     *  @version v0.1a
     *  History :
     *            1. Created by Huaquan.Chueng at 2001-04-20 18:00pm.
     */
	private ctStoreQuery getStoreInfoFromDB(ctStoreQuery result,CMData dbObj,String store_id)
	{
	   /*
	    * Make Sql String.
	    */
	   String sql = "";
	   sql += " select " ;
	   // Field Name.
	   sql += " a.STOR_ID,a.MODEL_CODE,a.STORE_SUM";
	   sql += " ,b.MODEL_NAME,b.MODEL_UNIT  ";
	   
	   // Table name.
	   sql += " from STORE_SUM a,MODEL b";
	   // condition String.
	   sql += " where a.STOR_ID = '"  + store_id + "'" ;
	   sql += " and b.MODEL_CODE = a.MODEL_CODE ";
	   
	   try {   
	      ResultSet res = dbObj.DBSelect(sql);
   	   
	      if(res==null){
	         result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg=super.CM_getSysMsg("PE14");//"操作失败！！！" ;// May get from sys error message.
	         return result;
	      }
	      int count = 0;
   	   
	      Vector v_Detail = result.v_Store_Detail;
   	   
	      while(res.next()){
	         count ++;
	         StoreCheckDetail detail = new StoreCheckDetail();
	         String mode_code = res.getString("MODEL_CODE");
	         if(mode_code==null)mode_code = "";
	         String mode_name = res.getString("MODEL_NAME");
	         if(mode_name==null)mode_name= "";
	         long mode_quantity = res.getLong("STORE_SUM");
	         String mode_unit = res.getString("MODEL_UNIT");
	         if(mode_unit==null)mode_unit="";
	         detail.setProduct_Code(mode_code);
	         detail.setProduct_Name(mode_name);
	         detail.setProduct_Quantity(mode_quantity);
	         detail.setProduct_Unit(mode_unit);
	         detail.setProduct_SN("" + count + "");
	         v_Detail.addElement(detail);
   	      
   	      
	      }
	      res.close();
	      if(count>=1){
	         result.i_result = super.CM_OK;
	         //result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
	         
	      }else {
	         result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg=super.CM_getSysMsg("PE19");//"Data Not Found!" ;// May get from sys error message.
	      
	      }
	   } catch (Exception e) {
	      result.i_result = super.CM_ERROR;
	      result.ST_ErrorMsg = super.CM_getSysMsg("PE14");//e.getMessage();
	   } finally {
	   }
	   return result;
	}
	
	
	/**
     *  描述： 取得已录入的盘点信息
     *  参数：  ctStoreQuery --  返回给前端的结果集
	  *          String date  --  指定的日期
	  *      	
     *         
     *  返回： ctStoreQuery
     *  @author Huaquan.Chueng
     *  @version v0.1a
     *  History :
     *            1. Created by Huaquan.Chueng at 2001-04-20 18:00pm.
     */
	private ctStoreQuery getStoreCheckInfoFromDB(ctStoreQuery result,CMData dbObj,String store_id,String date)
	{
	   /*
	    * Make Sql String.
	    */
	   String sql = "";
	   sql += " select " ;
	   // Field Name.
	   sql += " a.STOR_ID,a.STORE_CHECK_TIME";
	   sql += " ,b.MODEL_NAME,b.MODEL_UNIT  ";
	   sql += " ,c.CHECK_DET_SN,c.MODEL_CODE,c.CHECK_GOODS_SUM";
	   sql += " ,c.CHECK_REAL_SUM,c.CHECK_DET_DESC";
	   
	   // Table name.
	   sql += " from STORE_CHECK a,MODEL b,STORE_CHECK_DET c";
	   // condition String.
	   sql += " where a.STOR_ID = '"  + store_id + "'" ;
	   sql += " and a.STOR_ID = c.STOR_ID ";
	   sql += " and b.MODEL_CODE = c.MODEL_CODE ";
	   sql += " and a.STORE_CHECK_TIME = c.STORE_CHECK_TIME ";
	   sql += " and a.STORE_CHECK_TIME = to_date('" + date + "','YYYY-MM-DD')";
	   
	   try {   
	      ResultSet res = dbObj.DBSelect(sql);
   	   
	      if(res==null){
	         result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg=super.CM_getSysMsg("PE14");//"操作失败！！！" ;// May get from sys error message.
	         return result;
	      }
	      int count = 0;
   	   
	      Vector v_Detail = result.v_Store_Detail;
   	   
	      while(res.next()){
	         count ++;
	         StoreCheckDetail detail = new StoreCheckDetail();
	         
	   
	         String mode_code = res.getString("MODEL_CODE");
	         if(mode_code==null)mode_code = "";
	         String mode_name = res.getString("MODEL_NAME");
	         if(mode_name == null) mode_name = "";
	         long mode_quantity = res.getLong("CHECK_GOODS_SUM");
	         String mode_unit = res.getString("MODEL_UNIT");
	         if(mode_unit==null)mode_unit= "";
	         long mode_real_quantity = res.getLong("CHECK_REAL_SUM");
	         String remark = res.getString("CHECK_DET_DESC");
	         if(remark==null)remark = "";
	         String sn = res.getString("CHECK_DET_SN");
	         if(sn==null)sn="";
	         detail.setProduct_SN(sn);
	         detail.setProduct_Code(mode_code);
	         detail.setProduct_Name(mode_name);
	         detail.setProduct_Quantity(mode_quantity);
	         detail.setProduct_Unit(mode_unit);
	         detail.setProduct_Real_Quantity(mode_real_quantity);
	         detail.setRemark(remark);
	         
	         v_Detail.addElement(detail);
	      }
	      res.close();
	      if(count>=1){
	         result.i_result = super.CM_OK;
	         //result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
	         
	      }else {
	         result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg=super.CM_getSysMsg("PE19");//"Data Not Found!" ;// May get from sys error message.
	      
	      }
	   } catch (Exception e) {
	      result.i_result = super.CM_ERROR;
	      result.ST_ErrorMsg = super.CM_getSysMsg("PE14");//e.getMessage();
	   } finally {
	   }
	   return result;
	}
	
	
	/**
     *  描述： 新增录入的盘点信息
     *  参数：  
	  *          StoreHead head 表头信息
	  *          Vector v_Detail 商品信息。
	  *      	
     *         
     *  返回： int
     *  @author Huaquan.Chueng
     *  @version v0.1a
     *  History :
     *            1. Created by Huaquan.Chueng at 2001-04-20 18:00pm.
     */
	
	private int doAddStoreCheck(StoreHead head,Vector v_Detail,CMData dbObj){
	   int sucess = super.CM_ERROR;
	   String sql = "";
	   String today = dbObj.CM_DatetoString(new java.util.Date(),9) ; // ??????
	   sql += " insert into " ;
	   sql += " STORE_CHECK ";
	   sql += " (STOR_ID,STORE_CHECK_TIME,PERS_USERNAME) ";
	   sql += " values ";
	   sql += " ( ";
	   sql += "'" + head.getStore_Id() + "'";
	   sql += ",to_date('" + today + "','YYYY-MM-DD')";
	   sql += ",'" + head.getOperator_Id() + "'";
	   sql += " ) ";
	   sucess = dbObj.DBExecute(sql);
	   if(sucess!=super.CM_OK){
	      return super.CM_ERROR;
	   }
	   for(int i = 0 ;i<v_Detail.size() ;i++){
	      StoreCheckDetail detail = (StoreCheckDetail) v_Detail.get(i);
	      sql = " insert into ";
	      sql += " STORE_CHECK_DET (";
	      sql += "STOR_ID,STORE_CHECK_TIME,MODEL_CODE ";
	      sql += ",CHECK_GOODS_SUM,CHECK_REAL_SUM,CHECK_DET_DESC,CHECK_DET_SN";
	      sql += ") ";
	      sql += " values ";
	      sql += " ( ";
	      sql += " '" + head.getStore_Id() + "'";
	      sql += ",to_date('" + today + "','YYYY-MM-DD')";
	      sql += ",'" + detail.getProduct_Code() + "'";
	      sql += ",'" + detail.getProduct_Quantity() + "'";
	      sql += ",'" + detail.getProduct_Real_Quantity() + "'";
	      sql += ",'" + detail.getRemark() + "'" ;
	      sql += ","  + detail.getProduct_SN() ;
	      sql += " ) ";
	      if(dbObj.DBExecute(sql)!=super.CM_OK){
	         return super.CM_ERROR;
	      }
	   }
	   return super.CM_OK;
	}
	/**
     *  描述： 修改录入的盘点信息
     *  参数：  
	  *          StoreHead head 表头信息
	  *          Vector v_Detail 商品信息。
	  *      	
     *         
     *  返回： int
     *  @author Huaquan.Chueng
     *  @version v0.1a
     *  History :
     *            1. Created by Huaquan.Chueng at 2001-04-20 18:00pm.
     */
	private int doUpdateStoreCheck(StoreHead head,Vector v_Detail,CMData dbObj){
      int sucess = super.CM_ERROR;
	   String sql = "";
	   
	   for(int i = 0 ;i<v_Detail.size() ;i++){
	      StoreCheckDetail detail = (StoreCheckDetail) v_Detail.get(i);
	      sql = " update ";
	      sql += " STORE_CHECK_DET set";
	      sql += " CHECK_REAL_SUM = " + detail.getProduct_Real_Quantity() ;
	      sql += ",CHECK_DET_DESC = '" + detail.getRemark() + "'";
	      sql += " where STOR_ID = '" + head.getStore_Id() + "'";
	      sql += " and STORE_CHECK_TIME = to_date('" + head.getPrint_Date() + "','YYYY-MM-DD')";
	      sql += " and MODEL_CODE = '" + detail.getProduct_Code() + "'";
	      if(dbObj.DBExecute(sql)!=super.CM_OK){
	         return super.CM_ERROR;
	      }
	   }
	   return super.CM_OK;	   
	}
    
}