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
 * Descripe ： 该类用于调拨单申请的后台数据操作。
 * @author  ： Huaquan.Chueng.
 * @version ： Version 0.1a
 * History  ：
 *       　    １. Created by Huaquan.Chueng at 2001-04-19 09:24am.
 */

public class Displace extends CMObj{
   
    public Displace(){
    }
    /**
     *   描述  ：    取得调拨申请的表头数据
     *   @param      from_store_id --- 调出地营业点编号
     *               to_store_id   --- 调入地营业点编号
     *   @return     ctDisplaceQuery 
     *   @author     Huaquan.chueng 
     *   History     :
     *               1.Created by Huaquan.Chueng at 2001-04-23 14:00.
     */
    
    public ctDisplaceQuery qryHead(String from_store_id,String to_store_id,String apprive_date) {
      return qryHead(new CMData(),from_store_id,to_store_id,apprive_date);
      
    }
    
    private ctDisplaceQuery qryHead(CMData dbObj,String from_store_id,String to_store_id,String apprive_date) {
      ctDisplaceQuery data = new ctDisplaceQuery();
      try {
         if(dbObj.DBConnect() != super.CM_OK){
            data.i_result = super.CM_ERROR;
            data.ST_ErrorMsg = super.CM_getSysMsg("PE03");//" 连接数据库失败，请稍后再试！";
            return data;
         }
         data = qryHead(data,dbObj,from_store_id,to_store_id,apprive_date);
      } catch (Exception e) {
         data.i_result = super.CM_ERROR;
         data.ST_ErrorMsg = super.CM_getSysMsg("PE014");//"Error:" + e.getMessage();
         //data.ST_ErrorMsg = "Error:"　+ e.getMessage();
         return data;
      } finally {
         dbObj.DBClose();
      }
      return data;
    }
    
    private ctDisplaceQuery qryHead(ctDisplaceQuery data, CMData dbObj,String from_store_id,String to_store_id,String apprive_date) 
    {
      
      DisplaceHead head = new DisplaceHead();
      if(from_store_id==null||from_store_id.equals("")){
         data.i_result = super.CM_ERROR;
         data.ST_ErrorMsg = super.CM_getSysMsg("PE20");//" 没有输入调出地的营业点编号！";
         return data;
      }
      if(to_store_id==null||to_store_id.equals("")){
         data.i_result = super.CM_ERROR;
         data.ST_ErrorMsg =super.CM_getSysMsg("PE21");// " 没有输入调入地的营业点编号！";
         return data;
      }
      try {
         String temp = getStoreName(from_store_id,dbObj);
         if(temp.equals("-1")){
            data.i_result = super.CM_ERROR;
            data.ST_ErrorMsg = super.CM_getSysMsg("PE22");//" 未找到相应的调出营业点";
            return data;
         }else {
            head.setFrom_Store_Id(from_store_id);
            head.setFrom_Store_Name(temp);
         }
         temp = getStoreName(to_store_id,dbObj);
         if(temp.equals("-1")){
            data.i_result = super.CM_ERROR;
            data.ST_ErrorMsg = super.CM_getSysMsg("PE23");//" 未找到相应的调入营业点";
            return data;
         }else {
            head.setTo_Store_Id(to_store_id);
            head.setTo_Store_Name(temp);
         }
         head.setPrint_Date(apprive_date);
         data.displace_head = head;
         data.i_result = super.CM_OK;
         return data;
      } catch (Exception e) {
          data.i_result = super.CM_ERROR;
          data.ST_ErrorMsg = super.CM_getSysMsg("PE14");//" 发生错误：" + e.getMessage();;
          
      } finally {
      }
      return data;
      
    }
    
    /**
     *   描述  ：       根据营业点编号取得营业点名称
     */
     
    private String getStoreName(String store_id,CMData dbObj){
      String returnValue = "-1";
      try {
         String sql = "";
         sql += " select " ;
         sql += " STOR_NAME ";
         sql += " from STORE";
         sql += " where STOR_ID = '" + store_id + "'";
         ResultSet res = dbObj.DBSelect(sql);
         if(res.next()){
            String temp = res.getString(1);
            if(temp==null)temp= "-1";
            returnValue = temp;
         }
         res.close();
      }catch (Exception e) {
         returnValue = "-1";
      } 
      return returnValue;
    }
    public ctResult approveApply(int displace_no){
        return updateStatus(displace_no,1);
    }
    public ctResult notApproveApply(int displace_no){
       return updateStatus(displace_no,0);
    }
    
    private ctResult updateStatus (int displace_no,int status){
      ctResult result = new ctResult();
      
      CMData dbObj = new CMData();
      if(displace_no ==0){
	      result.i_result = super.CM_ERROR;
	      result.ST_ErrorMsg =super.CM_getSysMsg("PE15"); //" 没有输入数据　";
	      return result;
	   }
	   if(dbObj.DBConnect()!=super.CM_OK){
	      result.i_result = super.CM_ERROR;
	      result.ST_ErrorMsg=super.CM_getSysMsg("PE03");//"连接数据库失败！！！" ;// May get from sys error message.
	      return result;
	   }
	   try {
	      String sql = "";
	      sql += " update DISTRIBUTE_APPLY set  ";
	      sql += " DIS_APPLY_IF_APPROVE = " + status ;
	      sql += " where DIS_APPLY_SN = " + displace_no ;
	      
	      if(dbObj.DBExecute(sql)!=super.CM_OK){
	         dbObj.DBRollback();
	         result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg = super.CM_getSysMsg("PE18");//" 操作数据失败　　";
	         return result;
	      }else {
	         dbObj.DBCommit();
	         result.i_result = super.CM_OK;
	         //result.ST_ErrorMsg = " 审批成功　　";
	         return result;
	      }
	      
	   }catch (Exception e){
	      result.i_result = super.CM_ERROR;
	      result.ST_ErrorMsg = super.CM_getSysMsg("PE18");//" 操作数据失败　　";
	      return result;
	   } finally {
	      dbObj.DBClose();
	   }
	   
      
      
    }
    /**
     *  描述： 该方法用于处理调拨申请前端截面的数据请求。
     *  参数： String displace_num -- 调拨号
     *  返回： ctDisplaceQuery
     *  @author Huaquan.Chueng
     *  @version v0.1a
     *  History :
     *            1. Created by Huaquan.Chueng at 2001-04-20 18:00pm.
     */
    public ctDisplaceQuery qryDisplace(int displace_no) {
	   ctDisplaceQuery result = new ctDisplaceQuery();
	   CMData dbObj = new CMData();
	   if(displace_no==0){
	      result.i_result = super.CM_ERROR;
	      result.ST_ErrorMsg=super.CM_getSysMsg("PE24");//"没有输入调拨单编号！！！" ;// May get from sys error message.
	      return result;
	   }
	   if(dbObj.DBConnect()!=super.CM_OK){
	      result.i_result = super.CM_ERROR;
	      result.ST_ErrorMsg=super.CM_getSysMsg("PE03");//"连接数据库失败！！！" ;// May get from sys error message.
	      return result;
	   }
	   
	   try {
	      String sql = "";
	      sql += " select ";
	      sql += " DIS_SOURCE_ID,DIS_DEST_ID,to_char(DIS_APPLY_TIME,'YYYY-MM-DD') as Apply_Time";
	      sql += ",DIS_DEST_ID,to_char(DIS_APPLY_ARRIVE_DATE,'YYYY-MM-DD') as apprive_date";
	      sql += " ,PERS_USERNAME";
	      sql += " from DISTRIBUTE_APPLY";
	      sql += " where DIS_APPLY_SN = '" + displace_no  + "'";
	      
	      ResultSet res = dbObj.DBSelect(sql);
	      if(!res.next()){
	         result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg=super.CM_getSysMsg("PE25");//"没有找到该调拨单编号！" ;
	         return result;
	      }else {
	         String from_store_id = res.getString("DIS_SOURCE_ID");
	         String to_store_id = res.getString("DIS_DEST_ID");
	         String print_date = res.getString("apprive_date");
	         if(print_date == null)print_date = "";
	         String operator = res.getString("PERS_USERNAME");
	         
	         
	         if( (operator == null) ){
	            operator = "";
	         }
	         res.close();
	         
	         /*
	            * Set Head Data.
	         */
	         result = qryHead(result,dbObj,from_store_id,to_store_id,"");
	         if(result.i_result != super.CM_OK){
	            return result;
	         }
	         DisplaceHead head = result.displace_head;
	         head.setPrint_Date(print_date);
	         head.setOperator_Id(operator);
	         head.setDisplace_No(displace_no);
	         
	         /*
	          *    Set Product Detail.
	          */
	         
	         sql = " select ";
	         sql += " a.MODEL_CODE,a.APPLY_GOODS_COUNT,b.MODEL_NAME,b.MODEL_UNIT";
	         sql += " from DISTRIBUTE_APPLY_DET a,MODEL b";
	         sql += " where a.MODEL_CODE = b.MODEL_CODE ";
	         sql += " and a.DIS_APPLY_SN = " + displace_no + "";
	         
	         
	         res = dbObj.DBSelect(sql);
	         int detail_count = 0;
	         Vector v_Detail = new Vector();
	         while(res.next()){
	            detail_count++;
	            DisplaceDetail detail = new DisplaceDetail();
	            String model_code = res.getString("MODEL_CODE");
	            if(model_code == null)model_code = "";
	            String model_name = res.getString("MODEL_NAME");
	            if(model_name==null)model_name= "";
	            int model_sum = res.getInt("APPLY_GOODS_COUNT");
	            String model_unit = res.getString("MODEL_UNIT");
	            if(model_unit==null)model_unit="";
	            detail.setProduct_Code(model_code);
	            detail.setProduct_Name(model_name);
	            detail.setProduct_Unit(model_unit);
	            detail.setProduct_Quantity(model_sum);
	            v_Detail.addElement(detail);
	            
	         }
	         if(detail_count==0){
	            
	            result.i_result = super.CM_ERROR;
	            result.ST_ErrorMsg = super.CM_getSysMsg("PE19");//" 没有发现记录";
	            return result;

	         }else {
	         
	            result.v_Displace_Detail = v_Detail;
	            result.i_result = super.CM_OK;
	            return result;
	         }
	         
	      }
	      
	   } catch (Exception e) {
	      result.i_result = super.CM_ERROR;
	      result.ST_ErrorMsg =super.CM_getSysMsg("PE14");// "Error: " + e.getMessage();
	      return result;
	   } finally {
	      dbObj.DBClose();
	   }
	}
	/**
	 *       描述 ：    用于修改(新增)调拨单
	 *       @param     ctDisplaceQuery data -- 传入的数据
	 *                  int mode -- 0  Add New , 1-- Update.
	 *       @return    ctDisplaceQuery ;
	 *       @author    Huaquan.Chueng.
	 *       History    
	 *                  1. Created By HuquanChueng at 2001-04-23 16:00.
	 */
	public ctDisplaceQuery updateDisplace(ctDisplaceQuery data,int mode) {
	   ctDisplaceQuery result = new ctDisplaceQuery();
	   CMData dbObj = new CMData();
	   if(data==null){
	      result.i_result = super.CM_ERROR;
	      result.ST_ErrorMsg = super.CM_getSysMsg("PE15");//" 没有输入数据　";
	      return result;
	   }
	   if(dbObj.DBConnect()!=super.CM_OK){
	      result.i_result = super.CM_ERROR;
	      result.ST_ErrorMsg=super.CM_getSysMsg("PE03");//"连接数据库失败！！！" ;// May get from sys error message.
	      return result;
	   }
	   try {
	      String sql = "";
	      DisplaceHead head = data.displace_head;
	      
	      /* Head Data */
	      
	      String from_store_id = head.getFrom_Store_Id();
	      String to_store_id = head.getTo_Store_Id();
	      String arrive_date  = head.getPrint_Date() ;
	      String operator = head.getOperator_Id();
	      String today = dbObj.CM_DatetoString(new java.util.Date(), 9);
	      int displace_no = head.getDisplace_No();
	      /* Detail Data */
	      Vector v_Detail = data.v_Displace_Detail;
	      int displace_sn = displace_no;
	      //seq_distribute_apply
	      if(mode==0){ // do Add New .
	         displace_sn = getApplySN(dbObj);
	         sql = " insert into DISTRIBUTE_APPLY ";
	         sql += " (";
	         sql += " DIS_APPLY_SN,DIS_SOURCE_ID";
	         sql += " ,DIS_DEST_ID,PERS_USERNAME";
	         sql += " ,DIS_APPLY_TIME,DIS_APPLY_ARRIVE_DATE ";
	         sql += " ,DIS_APPLY_IF_APPROVE " ;
	         sql += " )";
	         
	         sql += " values ";
	         sql += " ( ";
	         sql += displace_sn;
	         sql += " ,'" + from_store_id + "'";
	         sql += " ,'" + to_store_id + "'";
	         sql += " ,'" + operator + "'";
	         sql += " ,to_date('" + today + "','YYYY-MM-DD')";
	         sql += " ,to_date('" + arrive_date + "','YYYY-MM-DD')";
	         sql += ",0";
	         sql += ")";
	         super.CM_Log(sql);
	         
	      }else if(mode==1){ // do Update
	         sql = " update DISTRIBUTE_APPLY set " ;
	         sql += " DIS_SOURCE_ID = '" + from_store_id + "'";
	         sql += ",DIS_DEST_ID = '" + to_store_id + "'";
	         sql += ",PERS_USERNAME = '" + operator + "'";
	         sql += ",DIS_APPLY_ARRIVE_DATE  = to_date ('" + arrive_date + "','YYYY-MM-DD')";
	         sql += ",DIS_APPLY_TIME = to_date( '" + today + "','YYYY-MM-DD')";
	         sql += " where DIS_APPLY_SN = '" + displace_no + "'";
	         
	      }
	      if(dbObj.DBExecute(sql)!=super.CM_OK){
	         dbObj.DBRollback();
	         result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg = super.CM_getSysMsg("PE18");//" 数据操作失败　";
	         return result;
	      }
	      result = doUpdate(result,dbObj,v_Detail,displace_sn,mode);
	      if(result.i_result!=super.CM_OK){
	         dbObj.DBRollback();
	         result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg = super.CM_getSysMsg("PE18");//" 数据操作失败　";
	         return result;
	      }else {
	        
	        dbObj.DBCommit();
	        result = qryDisplace(displace_sn);
           result.i_result = super.CM_OK;
           //result.ST_ErrorMsg = " 修改成功！";
	        return result;
	      }
	   } catch (Exception e) {
	       result.i_result = super.CM_ERROR;
	       result.ST_ErrorMsg = super.CM_getSysMsg("PE14");//" 失败　" + e.getMessage();
	       return result;
	   } finally {
	   }
//	   return result;
	}
	/**
	 *           描述  ： 修改数据。
	 */
	private ctDisplaceQuery doUpdate(ctDisplaceQuery result,CMData dbObj,Vector v_Detail,int displace_sn,int mode){
	   try{
	      String sql = "";
	      if(mode==1){
	         sql += " delete from DISTRIBUTE_APPLY_DET ";
	         sql += " where DIS_APPLY_SN = " + displace_sn ;
	         if(dbObj.DBExecute(sql)!=super.CM_OK){
	             result.i_result = super.CM_ERROR;
	             result.ST_ErrorMsg =super.CM_getSysMsg("PE18");// " 操作数据失败！";
	             return result;
	         }
	      }
	      for(int i=0;i<v_Detail.size();i++){
	         Object obj = v_Detail.get(i);
	         if(obj instanceof DisplaceDetail){
	            DisplaceDetail detail = (DisplaceDetail) obj;
	            String model_code = detail.getProduct_Code();
	            long model_quantity = detail.getProduct_Quantity();
	            
	            sql = " insert into DISTRIBUTE_APPLY_DET ";
	            sql += "(DIS_APPLY_SN,MODEL_CODE,APPLY_GOODS_COUNT)";
	            sql += " values (";
	            sql += displace_sn ;
	            sql += " ,'" + model_code + "'";
	            sql += "," + model_quantity;
	            sql += ")";
	            super.CM_Log(sql);
	            if(dbObj.DBExecute(sql)!=super.CM_OK){
	               result.i_result = super.CM_ERROR;
	               result.ST_ErrorMsg = super.CM_getSysMsg("PE18");//" 操作数据失败！";
	               return result;
	            }
	         }
	      }
	      result.i_result = super.CM_OK;
	      return result;
	   } catch (Exception e) {
	      result.i_result = super.CM_ERROR;
	      result.ST_ErrorMsg = super.CM_getSysMsg("PE18");//" 操作数据失败！" + e.getMessage();
	      return result;
	   } finally {
	   }
//	   return result;
	}
	
	/**
	 *       描述：　取得当前调拨单号。
	 */
	private int getApplySN(CMData dbObj){
	   int returnValue = 1;
	   try {
	      String sql = " select seq_distribute_apply.nextVal from dual";
	      ResultSet res = dbObj.DBSelect(sql);
	      if(res.next()){
	         returnValue = res.getInt(1);
	      }
	      res.close();
	   }catch (Exception e) {
	   }
	   return returnValue;
	   
	}
    
}