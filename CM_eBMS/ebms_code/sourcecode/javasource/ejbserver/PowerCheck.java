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
 *       　    １. Created by Huaquan.Chueng at 2001-04-19 09:24am.
 */
public class PowerCheck extends CMObj {
   /**
    * Descripe ：　缺省构造函数。
    */
   public PowerCheck() {
   }
   
   /**
    * 描述：该方法用于检查某用户是否存在。
    * @param  : 1. userName -- 用户登录编号。
    *           2. password -- 该用户的密码。
    * @return : true -- 该用户存在。
    *           false -- 该用户不存在。
    * @author : Huaquan.Chueng 
    * @version: v 0.1a
    * History : 
    *           1. Created by Huaquan.Chueng at 2001-04-19 09:30 am.
    *
    *
    *
    */
    
   boolean checkUserExist(CMData data,String user_id,String password) {
      boolean returnValue = false ;
      if(user_id == null)user_id = "";
      if(password == null) password = "";
      if(findUserInHash(user_id,password)){
         return true;
      }
      try {
         String sql = "";
         sql += " select " ;
         sql += " COUNT(*) ";
         sql += " from EMPLOYEE ";
         sql += " where PERS_USERNAME  = '" + user_id + "'";
         if(password.equals("")){
            sql += " and   PERS_PASSWD is null";
         }else {
            sql += " and   PERS_PASSWD = '" + password + "'";
         }
         
         ResultSet res = data.DBSelect(sql);
         
         if(res.next()){
            int count = res.getInt(1);

            if(count>=1){
               returnValue = true;
            }
         }
         res.close();
         
         /*
          * Add user info into hastable.
          */
          if(returnValue){
            user_id = user_id.trim();
            password = password.trim();
            super.USER_INFO.put(user_id,password);
          }
         
      } catch (Exception e) {
         e.printStackTrace();
         returnValue = false;
      }
      return returnValue;
   }
   
   /**
    *  描述:      检查用户时，首先在CMObj中的USERINFO Hashtable 中
    *             寻找。
    */
    
   boolean findUserInHash(String userName,String password){
//System.out.println("Find in user Hashtable " + userName + " : " +  password);      
      Enumeration key_Enu = super.USER_INFO.keys();
		while(key_Enu.hasMoreElements()){
		   String key = (String)key_Enu.nextElement();
		   if(key==null)key="";
		   key = key.trim();
		   if(key.equals(userName)){
		      String passwd = (String)super.USER_INFO.get(key);
		      if(passwd==null)passwd = "";
		      passwd = passwd.trim();
		      if(passwd.equals(password)){
		         return true;
		      }
		      
		   }
		}
		return false;
   }
   /*
      Delete user password.
   */
   public boolean deleteUserInHashTable(String userName){
      Enumeration key_Enu = super.USER_INFO.keys();
		while(key_Enu.hasMoreElements()){
		   String key = (String)key_Enu.nextElement();
		   if(key==null)key="";
		   key = key.trim();
		   if(key.equals(userName)){
            super.USER_INFO.remove(key);
            return true;
		   }
		}
		return false;
   }
   /*
      Change user password.
   */
   public boolean changeUserInHashTable(String userName,String newPasswd){
      Enumeration key_Enu = super.USER_INFO.keys();
		while(key_Enu.hasMoreElements()){
		   String key = (String)key_Enu.nextElement();
		   if(key==null)key="";
		   key = key.trim();
		   if(key.equals(userName)){
		      if(newPasswd==null)newPasswd = "";
		      newPasswd= newPasswd.trim();
		      super.USER_INFO.put(key, newPasswd);
		      return true;
		   }
		}
		return false;
   }
    
   public void clearAllUserInHashTable(){
      super.USER_INFO.clear();
   }
   /**
    * 描述    ：该方法用于判断指定用户是否有相应的权限。
    * @param  : 1. user_id -- 用户名称。
    *           2. password -- 用户密码。  
    *           3. functionID -- 功能编号。
    *           4. sys_id     -- 系统标志
    *           
    * @return : true -- 该用户能使用该功能。
    *           false -- 该用户不能使用该功能。
    * @author : Huaquan.Chueng 
    * @version: v 0.1a<br>
    * History : 
    *           1. Created by Huaquan.Chueng at 2001-04-19 09:30 am.
    *
    *
    *
    */
   
   
   
   public ctResult checkPrivilege(String user_id,String password,String functionID,String sys_id) {
      return checkPrivilege(user_id,password,functionID,"",sys_id);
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
   public ctResult checkPrivilege(String user_id,String password,
                                 String functionID,String orderID,String sys_id) {
      
      
      ctResult result = new ctResult();
      if((user_id ==null)||(user_id.equals(""))  ){
         result.i_result = super.CM_ERROR;
         result.ST_ErrorMsg = super.CM_getSysMsg("PE01");//"没有输入用户编号！！";
         return result;
      }
      if((functionID==null)||(functionID.equals(""))){
         
         result.i_result = super.CM_ERROR;
         result.ST_ErrorMsg = super.CM_getSysMsg("PE02");//"没有确定功能编号！！";
         return result;
      }
      CMData data = new CMData();
      if(data.DBConnect()!=super.CM_OK){
         result.i_result = super.CM_ERROR;
         result.ST_ErrorMsg = super.CM_getSysMsg("PE03");//" 连接数据库失败！！请稍后再试";
         return result;
      }
      /*
       * 检查该用户是否存在。
       */
       
      if(!this.checkUserExist(data, user_id, password)){
         result.i_result = super.CM_ERROR;
         result.ST_ErrorMsg =super.CM_getSysMsg("PE04"); //"该用户名不存在或用户名和密码不对！！";
         return result;
      }
      
      this.User_id = user_id;
      
      
      /*
       * 取得该用户的角色编号
       */
       
      String actor_id = getActorIDByUser_Id(user_id,data);
      this.Actor_id = actor_id;
      if(actor_id.equals("")){
         //result.i_result = super.CM_OK;
         result.i_result = super.CM_ERROR;
         result.ST_ErrorMsg =super.CM_getSysMsg("PE05");// "找不到该用户的角色！！";
         return result;
      }
      
       
      /*
       * 普通权限判断（大众）
       */
       
      if(!checkNormal(data,actor_id,functionID)){
         result.i_result = super.CM_ERROR;
         result.ST_ErrorMsg = super.CM_getSysMsg("PE06");//"该用户没有该功能权限！";
         return result;
      }
      
      /*
       * 对特殊功能使用的判断
       */
       
      if(functionID.equals("xs001_05")){//冲红单。
         VoidPowerCheck void_check = new VoidPowerCheck();
         return void_check.checkVoidPrivilege(data,this.User_id,this.Actor_id,(this.User_Level).intValue(),(this.Func_Level).intValue(),orderID);
         
      }else if(functionID.equals("1000")){
         // do something here ...
      }else {
         
      }
      data.DBClose();
      
      result.i_result = super.CM_OK;
      
      return  result;
   }
   
   
   
   /**
    *    Description : 对一般功能权限进行检查
    *    @param        actor_id    -- 角色编号
    *                  data       -- CMData
    *                  functionID -- 功能编号
    *                  
    *    @author       Huaquan.Chueng
    *    @return       boolean   true  -- 可以使用该功能
    *                            false -- 不能使用该功能                
    *    Change History  :
    *                  1. Created by Huaquan.Chueng at 2001-04-20 17:10pm.
    */
    
   private boolean checkNormal(CMData data,String actor_id,String functionID){
      boolean returnValue = false;
      try {
         String sql = "";
         sql += " select " ;
         sql += " FUNC_LEVEL";
         sql += " from RIGHTS";
         sql += " where ROLE_ID = '" + actor_id + "'";
         sql += " and FUNC_CODE = '" + functionID + "'";
         ResultSet res = data.DBSelect(sql);
         int func_level = -1;   
         if(res.next()){
            func_level = res.getInt("FUNC_LEVEL");
         }else{
            return false;
         }
         this.Func_Level = new Integer(func_level);
         res.close();
         int user_level = getActor_Level(actor_id,data);
         this.User_Level = new Integer(user_level);
         
         // for test .
         /*if(user_level!=0){
            returnValue = true;
         }else {
            returnValue = false;
         }*/
         
         if(func_level > user_level){
            returnValue = false;
         }else {
            returnValue = true;
         }
         
      } catch ( Exception e ) {
         returnValue = false;
      } finally {
      }
      return returnValue;
   }
   /**
    *    Description : 根据用户名取得该用户的角色
    *    @param        user_id    -- 用户名
    *                  data       -- CMData
    *                  
    *                  
    *    @author       Huaquan.Chueng
    *    @return       String 角色编号
    *    Change History  :
    *                  1. Created by Huaquan.Chueng at 2001-04-20 17:10pm.
    */
   private String getActorIDByUser_Id(String user_id,CMData data){
      String returnValue = "";
      try {
         String sql = "";
         sql += " select " ;
         sql += " ROLE_ID ";
         sql += " from EMPLOYEE ";
         sql += " where PERS_USERNAME = '" + user_id + "'" ;
         ResultSet res = data.DBSelect(sql);
         
         if(res.next()){
            String temp = res.getString("ROLE_ID");
            if(temp == null) temp = "";
            returnValue = temp;
         }
         res.close();
         
      } catch (Exception e) {
         returnValue = "";
      } finally {
      }
      return returnValue;
   }
   
   /**
    *    Description : 根据角色编号取得角色级别
    *    @param        actor_id   -- 角色编号
    *                  data       -- CMData
    *                  
    *                  
    *    @author       Huaquan.Chueng
    *    @return       int 该角色的级别
    *    Change History  :
    *                  1. Created by Huaquan.Chueng at 2001-04-20 17:10pm.
    */
   
   private int getActor_Level(String actor_id,CMData data ) {
      int returnValue = -1;
      try {
         String sql = "";
         sql += " select " ;
         sql += " ROLE_LEVEL" ;
         sql += " from ROLE ";
         sql += " where ROLE_ID = '" + actor_id + "'";
         ResultSet res  = data.DBSelect(sql);
         if(res.next()){
            String temp = res.getString("ROLE_LEVEL");
            if(temp == null) temp = "-1";
            returnValue = Integer.parseInt(temp);
         }
         res.close();
      } catch (Exception e ) {
         returnValue = -1;
      } finally {
      } 
      return returnValue ; 
      
   }
   
   protected Integer User_Level;
   protected Integer Func_Level;
   protected String Actor_id;
   protected String User_id;
   
   
   
   
   
}