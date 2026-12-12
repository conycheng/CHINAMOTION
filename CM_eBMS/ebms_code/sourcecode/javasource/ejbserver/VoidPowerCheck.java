/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm;
import cm.*;
import java.sql.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import java.util.*;
/**
 * Descripe ： 该类用于检查用户是否有某项操作权限。
 * @author  ： Huaquan.Chueng.
 * @version ： Version 0.1a
 * History  ：
 *       　    １. Created by Huaquan.Chueng at 2002-01-28 09:24am.
 */
public class VoidPowerCheck extends CMObj{
   /**
    * Descripe ：　缺省构造函数。
    */
   public VoidPowerCheck() {
   }
   
   
   /**
    *    Description : 用于判断用户使用功能权限的合法性。
    *    @param        user_id    -- 营业员名称
    *                  password   -- 营业员登录密码
    *                  functionID -- 功能编号
    *                  orderID    -- 特殊功能需提交定单号（若需检念特殊功能如红单处理，需传入该数据）
    *                  sys_id     -- 系统标志
    *    @author       Huaquan.Chueng
    *    @return       ctResult <br>
    *    Change History  :
    *                  1. Created by Huaquan.Chueng at 2001-04-20 17:10pm.
    */
   public ctResult checkVoidPrivilege(CMData data,String user_id,String actor_id,int user_level,int func_level,String orderID) 
   {
      
      
      ctResult result = new ctResult();
      try {
	      Vector v_retail_info = this.getRetailInfoByReatil_id(data,orderID);
	      if(v_retail_info.size()<1){
	      	
	      	result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg = "没有该交易信息！！";//super.CM_getSysMsg("PE01");
	         return result;
	      }
	      String retail_tran_date =(String) v_retail_info.get(1);
	      
	super.CM_Log(" Retail_tran_date = " + retail_tran_date + " retail_tran_sn = " + orderID);
			       
	      java.text.SimpleDateFormat text_format = new java.text.SimpleDateFormat("yyyy-MM-dd");
	      String today = text_format.format(new java.util.Date());
	      
	super.CM_Log(" today = " + today + " user_id = " + user_id);      
	super.CM_Log(" Actor_id = " + actor_id );      
	super.CM_Log(" Func_level = " + func_level + " User_level = " + user_level);      
	
	   	java.util.Date input_date = text_format.parse(retail_tran_date);
	   	java.util.Date d_today = text_format.parse(today);
	   	
	   	
	   	
	   	if(input_date.compareTo(d_today)<0){
	   		if(user_level<2){
	   			result.i_result = super.CM_ERROR;
	   			result.ST_ErrorMsg = "您没有足够的级别对该交易冲红！";//super.CM_getSysMsg("PE01");
	   			return result;
	   		}
	   	}
	   	
	      result.i_result = super.CM_OK;
   	}catch(Exception e) {
   		e.printStackTrace();
   		result.i_result = super.CM_ERROR;
   		result.ST_ErrorMsg = "发生错误！";
   	}
      
      return  result;
   }
   private Vector getRetailInfoByReatil_id(CMData data,String retail_tran_sn) 
   {
   	Vector v_return = new Vector();
   	String sql = " SELECT ";
   	sql += " STOR_ID,TO_CHAR(RETAIL_TRAN_TIME,'yyyy-mm-dd'),PERS_USERNAME ";	
   	sql += " FROM RETAIL_TRAN ";
   	sql += " WHERE RETAIL_TRAN_SN = " + super.CM_setSQLString(retail_tran_sn);
   	try {
   		
	   	ResultSet res = data.DBSelect(sql);
	   	if(res.next()){
	   		String temp = res.getString(1);
	   		v_return.addElement(temp);
	   		
	   		temp = res.getString(2);
	   		v_return.addElement(temp);
	   		
	   		temp = res.getString(3);
	   		v_return.addElement(temp);
	   	}
   	}catch(Exception e) {
   		e.printStackTrace();
   	}
   	return v_return;
   	
   		
   }
   
   
}