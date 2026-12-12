/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm;
import cm.*;
import java.sql.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
/**
 * Descripe ： 用于用户登录检查
 * @author  ： Huaquan.Chueng.
 * @version ： Version 0.1a
 * History  ：
 *       　    １. Created by Huaquan.Chueng at 2001-04-19 09:24am.
 */
public class Login extends CMObj{  
   /**
    *  缺省构造函数
    */
   public Login(){
   }
   /**
    *   描述：    用于检查该用户是否可用。
    *   @param    userName  --  用户登录名
    *             password  --  用户密码
    *             storeid   --  用户所在的营业点编号
    *   @return   ctLoginInfo 
    *   @author   Huaquan.Chueng
    *   History:
    *                      1. Created by Huaquan.chueng at 2001-04-22 09:30.
    */
    
   public ctLoginInfo doLogin(String userName,String password,String storeid){
      return doLogin(new CMData(),userName,password,storeid);
   }
   
   /**
    *   描述：    重载doLogin(userName,password,storeid)方法
    *   @param    ctLoginInfo userInfo
    *             
    *             
    *   @return   ctLoginInfo 
    *   @author   Huaquan.Chueng
    *   History:
    *                      1. Created by Huaquan.chueng at 2001-04-22 09:30.
    */
    
    
   public ctLoginInfo doLogin(ctLoginInfo userInfo){
      ctLoginInfo result = new ctLoginInfo();
      
      if(userInfo==null){
         result.i_result = super.CM_ERROR;
         result.ST_ErrorMsg = super.CM_getSysMsg("PE01");//"没有输入营业员名！！";
         return result;
      }
      CMData dbObj = new CMData();
      result = doLogin(dbObj,userInfo.getUserName(),userInfo.getPassword(),userInfo.getStoreId());
      
      return result ;
   }
   
   private boolean updateLoginTime(CMData dbobj,String userName){
      try {
         
            String sql = " insert into systemlog ";
            sql += " ( ";
            sql += " user_name,login_time " ;
            sql += " ) ";
            sql += " values " ;
            sql += " ( ";
            sql += " '" + userName + "'";
            sql += ",sysdate ";
            sql += " ) " ;
            super.CM_Log(" For Huaquan Test " + sql);
            if(dbobj.DBExecute(sql)==super.CM_OK){
               dbobj.DBCommit();
               return true;
            }else {
               dbobj.DBRollback();
               return false;
            }
         
      }catch (Exception e) {
         super.CM_Log(e.getMessage());
      } finally {
         //dbobj.DBClose();
      }
      return false;
   }
   
   /**
    *   描述：    重载doLogin方法
    *   
    *   @author   Huaquan.Chueng
    *   History:
    *                      1. Created by Huaquan.chueng at 2001-04-22 09:30.
    */
    
   public ctLoginInfo doLogin(CMData dbObj,String userName,String password,String storeid){
      ctLoginInfo result = new ctLoginInfo();
      
      result.setUserName(userName);
      result.setPassword(password);
      result.setSysId(super.getSys_Para("sys_id"));
      result.setSysName(super.getSys_Para("sys_name"));
      
      
      if(userName == null || userName.equals("")){
         result.i_result = super.CM_ERROR;
         result.ST_ErrorMsg = super.CM_getSysMsg("PE01");//"没有输入营业员名！！";
         return result;
      }
      if(storeid==null)storeid = "";
      try {
	      if(dbObj.DBConnect()!=super.CM_OK){
	         result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg = super.CM_getSysMsg("PE03");//"连接数据库失败，请稍后再试！";
	         return result;
	      }
	      String real_Store_id = getUserStoreID(dbObj,userName).trim();
	      
	      String input_Store_id = "";
	      /*
	       * 若营业点编号为'0'，特殊情况。
	       */
	      if(real_Store_id.equals("0")){
	         input_Store_id = storeid;
	         
	         
	      }else if(!real_Store_id.equals("-1")){
	         /*
	          * 判断是否已输入营业点编号。若有输入，则需判断是否
	          * 与该营业员所在的营业点相同。
	          */
	         if(storeid != null && !storeid.equals("")){
	            storeid = storeid.trim();
	            if(!storeid.equals(real_Store_id)){
	               result.i_result = super.CM_ERROR;
	               result.ST_ErrorMsg = super.CM_getSysMsg("PE07");//"营业员编号与营业点编号不符！！";
	               return result;
	            }
	         }
	         input_Store_id = real_Store_id;
	         
	         
	         
	      }else {
	         result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg =super.CM_getSysMsg("PE09");// "该用户名不存在！！";
	         return result;
	      }
	      /*
         *  判断营业点的状态。
         */
         if(!input_Store_id.equals("")){
	         if(getStoreStatus(dbObj,input_Store_id) == super.CM_DELETED){
	            result.i_result = super.CM_ERROR;
	            result.ST_ErrorMsg = super.CM_getSysMsg("PE08");//"该营业点已被停用或不存在！！";
	            return result;
	          }
	       }
	      /*
	       *  判断用户名和密码是否相符。
	       */
	       
	      PowerCheck pc = new PowerCheck();
	      if(!pc.checkUserExist(dbObj, userName, password)){
	         result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg =super.CM_getSysMsg("PE10");// "密码不正确！！";
	         return result;
	      }
	      
	      /*
	       *  判断营业员的状态。
	       */
	       
	      if(getUserStatus(dbObj,userName)== super.CM_DELETED){
	         result.i_result = super.CM_ERROR;
	         result.ST_ErrorMsg =super.CM_getSysMsg("PE11");// "该用户不可用！！";
	 
	      }else {
	         result.setStoreId(input_Store_id);
	         result.setLocalIP(super.LOCAL_IP);
	         result.setRemoteIP(super.REMOTE_IP);

	         String cn_info [] = getUserInfoCN(dbObj,userName);// 增加营业员的中文信息。
	         result.setUserNameCN(cn_info[1]);
	         result.setStoreName(cn_info[0]);
	         result.i_result = super.CM_OK;
	         //result.ST_ErrorMsg = "登录成功！！";
	         //result.userName = userName;
	         
	         //result.password = password;
	   
	         updateLoginTime(dbObj,userName);
	      }
      } catch(Exception e) {
      	e.printStackTrace();
      } finally {
      	dbObj.DBClose();
      }
      return result;
      
   }
   
   /**
    *  描述 ：    取得营业点当前的状态。
    *  @param     CMData dbObj
    *             String storeid  -- 营业点编号
    *  @return    int 营业点状态
    *  @author    Huaquan.Chueng
    *  History    :
    *             1.Created by Huaquan.Chueng at 2001-04-22 11:21.
    */
    
   private int getStoreStatus(CMData dbObj,String storeid) {
      int result = dbObj.CM_DELETED;
      
      try {
         String sql = "";
         sql += " select " ;
         sql += " IF_DELETE ";
         sql += " from STORE ";
         sql += " where STOR_ID = '" + storeid + "'";
         ResultSet res = dbObj.DBSelect(sql);
         if(res.next()){
            result = res.getInt("IF_DELETE");
         }
      } catch (Exception e) {
         result = dbObj.CM_DELETED;
      } finally {
      }
      return result;
   }
   /**
    *  描述 ：    取得营业员当前的状态。
    *  @param     CMData dbObj
    *             String userName  -- 营业员编号
    *  @return    int 营业员状态
    *  @author    Huaquan.Chueng
    *  History    :
    *             1.Created by Huaquan.Chueng at 2001-04-22 11:21.
    */
    
   private int getUserStatus (CMData dbObj,String userName){
      int result = dbObj.CM_DELETED;
      
      try {
         String sql = "";
         sql += " select " ;
         sql += " IF_DELETE ";
         sql += " from EMPLOYEE ";
         sql += " where PERS_USERNAME = '" + userName + "'";
         ResultSet res = dbObj.DBSelect(sql);
         if(res.next()){
            result = res.getInt("IF_DELETE");
         }
      } catch (Exception e) {
         result = dbObj.CM_DELETED;
      } finally {
      }
      return result;
   }
   
   /**
    *  描述 ：    取得营业员所在的营业点编号。
    *  @param     CMData dbObj
    *             String userName -- 营业员编号
    *  @return    String  营业点
    *  @author    Huaquan.Chueng
    *  History    :
    *             1.Created by Huaquan.Chueng at 2001-04-22 11:21.
    */
   
   private String getUserStoreID (CMData dbObj,String userName){
      String result = "-1";
      try {
         String sql = "";
         sql += " select " ;
         sql += " STOR_ID ";
         sql += " from EMPLOYEE ";
         sql += " where PERS_USERNAME = '" + userName + "'";
         ResultSet res = dbObj.DBSelect(sql);
         if(res.next()){
            String temp = res.getString("STOR_ID");
            if(temp == null)temp = "0";
            result = temp;
         }
      } catch (Exception e) {
         result = "-1";
      } finally {
      }
      return result;
      
   }
   
   /**
    *  描述 ：    取得营业员所在的营业中文名称，和营业员的中文名称。
    *  @param     CMData dbObj
    *             String userName -- 营业员编号
    *  @return    String[]  String[0]=营业点中文名称 String[1]=营业员的中文名称
    *  @author    Huaquan.Chueng
    *  History    :
    *             1.Created by Huaquan.Chueng at 2001-04-22 11:21.
    */
   
   private String[] getUserInfoCN (CMData dbObj,String userName){
      String[] result = new String [2];
      try {
         String sql = "";
         sql += " select a.pers_name,b.stor_name ";
	 sql += " from employee a,store b  ";
	 sql += " where a.stor_id = b.stor_id ";
	 sql += " and a.pers_username= '" + userName + "'";
         ResultSet res = dbObj.DBSelect(sql);
         if(res.next()){
            String temp = res.getString(2);
            if(temp == null)temp = "";
            result[0] = temp;
            temp = res.getString(1);
            if(temp == null)temp = "";
            result[1] = temp;
         }
      } catch (Exception e) {
         //result = "-1";
      } finally {
      }
      return result;
      
   }
   
   
   
   /**
    *    描述：        该方法用于取得系统参数信息。
    *    @param         CMData dbObj
    *                   String paraName  参数名称
    *    @return        String -- 参数值 
    */ 
    
   /*private String  getParaValue(CMData dbObj,String paraName){
      String str = "";
      try {
         String sql = " select  ";
         sql += "  PARA_VALUE " ;
         sql += " from sys_parameter ";
         sql += " where PARA_ENAME = '" + paraName + "'";
         ResultSet res = dbObj.DBSelect(sql);
         if(res.next()){
            str = res.getString(1);
            if(str==null)str = "";
            
         }
         res.close();
      }catch (Exception e) {
         str = "";
      } finally {
      }
      return str;
   }*/
}