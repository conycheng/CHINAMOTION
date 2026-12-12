/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm;
import cm.CMObj;
import cm.CMData;
import java.util.*;
//import weblogic.common.*;
import java.io.*;
import java.sql.*;
import javax.naming.*;
import oracle.jdbc.pool.*;
//import cm.ebms.*;
/*
 * Descripe: This class is used for init arg data in CMObj.
 * @Author:
 * 
 */
public class CMCStartup extends CMObj //implements T3StartupDef 
{
   
  /**
   *  A public default Constructor.
   *
   */
  public CMCStartup() {
  }
  

  //public void StartupTest() {}
  
  //private T3ServicesDef services;

  //public void setServices(T3ServicesDef services) {
  //  this.services = services;
 // }
  /**
   * Description: do parameter init. read data from ini file.
   * @param String name,Hashtable args
   * @exception Exception 
   * @return String 
   */
  public String startup(String name, Hashtable args) throws Exception {
      
      
      System.out.println("************ Begin initialize ************");
      
      
      
      //CMObj thiscm = new CMObj();

  	   String ST_FileName = new String();
  	   ST_FileName = (String)args.get("INIFILE");
  	   System.out.println("CMC Startup Information:");
  	   System.out.println("System Config INI File:" + ST_FileName);
  	   
  	 	int ST_return =this.CM_Init(ST_FileName);
  	 	if ( ST_return == super.CM_OK ) {
  	 	   System.out.println("************ Initialize OK ************");
  	 	} else if( ST_return == super.CM_ERROR ){
  	 	   System.out.println("************ Initialize failed ************");
  	 	}
      return "ok";
  }
  
  /**
   *  Description : Init System Parameter.
   *  @param String [ini_file_name]
   *  @author: Huaquan.Chueng
   *  @version : v0.1
   *  @return int
   *  History:
   *     1. Create by Huaquan.Chueng at 2001-04-17 16:30
   */
   
  public int CM_Init(String ST_IniFile)
  {
  	 //return "CM Ini Files Load OK......";
      int returnValue = super.CM_ERROR ;
      try{
         /**
          * Step 1. get parameter value from ini file.
          */
          
         System.out.println("\t Step 1: Initialize Parameter .");
         returnValue = cm_Read_Ini_File(ST_IniFile);
         if(returnValue==this.CM_OK){
            System.out.println("\t\tInitialize Parameter OK!");
         }else {
            System.out.println("\t\tInitialize Parameter failed!");
         }
         
         System.out.println("\t ========= End of Step 1 =========");
         /**
          * Step 2. Init DataSource Object.
          */
         System.out.println("\t Step 2: Initialize DataSource Object.");
         returnValue = init_DataSource();
         if(returnValue==this.CM_OK){
            System.out.println("\t\tInit DataSource OK!");
         }else {
            System.out.println("\t\tInit DataSource Failed!");
         }
         System.out.println("\t ========= End of Step 2 =========");
         
         /**
          * Step 3. get error message from database.
          */
         System.out.println("\t Step 3: Initialize Error Message Information.");
         returnValue = cm_Init_Msg();
         
         if(returnValue==super.CM_OK){
            System.out.println("\t\tRead Error Messge OK!");
         }else {
            System.out.println("\t\tRead Error Messge Failed!");
         }
         
         System.out.println("\t ========= End of Step 3 =========");
         
         /**
          * Step 4. get field name from database.
          */
         
         System.out.println("\t Step 4: Initialize Field Name Infomation.");
         returnValue = cm_Init_FieldName();
         
         if(returnValue==super.CM_OK){
            System.out.println("\t\tRead Field Name OK!");
         }else {
            System.out.println("\t\tRead Field Name Failed!");
         }
         
         System.out.println("\t ========= End of Step 4 =========");
         
         
         /**
          * Step 5. get System parameter from database.
          */
         
         System.out.println("\t Step 5: Get System Paramter Infomation.");
         returnValue = cm_Init_SystemPara();
         
         if(returnValue==super.CM_OK){
            System.out.println("\t\t Get System Paramter OK!");
         }else {
            System.out.println("\t\t Get System Paramter Failed!");
         }
         
         System.out.println("\t ========= End of Step 5 =========");
         
         returnValue = super.CM_OK;
         
      }catch(Exception e){
         
         returnValue = this.CM_ERROR;
      }
      return returnValue;
  }
  
  /**
   *  Description : get error message from database.
   *  @author: Huaquan.Chueng
   *  @version : v0.1
   *  @return int
   *  History:
   *     1. Create by Huaquan.Chueng at 2001-04-17 16:30
   */
   
  private int cm_Read_Ini_File(String fileName)
  {
      int returnValue = super.CM_ERROR;
      FileInputStream in = null;
      try {
         in = new FileInputStream(new File(fileName));
         Properties prop = new Properties();
         prop.load(in);
         
         String t3server =  prop.getProperty("T3SERVER");
         if ((t3server!=null) && (!t3server.equals("")) ){
            this.ST_PortNumber = t3server.trim();
            System.out.println("\t\t* Weblogic Server = " + super.ST_PortNumber + " *");
         }
         
         String poolName = prop.getProperty("POOLNAME");
         if ((poolName!=null) && (!poolName.equals("")) ){
            super.ST_Poolname = poolName.trim();
            System.out.println("\t\t* Connection Pool = " + super.ST_Poolname + " *");
         }
         
         String factoryName = prop.getProperty("CTX");
         if((factoryName!=null)&&(!factoryName.equals(""))){
            super.ST_Ctx = factoryName.trim();
            System.out.println("\t\t* Context Factory = " + super.ST_Ctx + " *");
         }
         
         String remoteIP = prop.getProperty("REMOTEIP");
         if((remoteIP!=null)&&(!remoteIP.equals(""))){
            
            super.REMOTE_IP = remoteIP.trim();
            System.out.println("\t\t* Remote IP = " + super.REMOTE_IP + " *");
         }
         
         
         String localIP = prop.getProperty("LOCALIP");
         if((localIP!=null)&&(!localIP.equals(""))){
            
            super.LOCAL_IP = localIP.trim();
            System.out.println("\t\t* Local IP = " + super.LOCAL_IP+ " *");
         }
         
         String DB_HOST = prop.getProperty("DB_HOST");
         if((DB_HOST!=null)&&(!DB_HOST.equals(""))){
            
            DBParams.DB_HOST = DB_HOST.trim();
            System.out.println("\t\t*DB_HOST= " + DB_HOST+ " *");
         }
         String DB_PORT = prop.getProperty("DB_PORT");
         if((DB_PORT!=null)&&(!DB_PORT.equals(""))){
            
            DBParams.DB_PORT = DB_PORT.trim();
            System.out.println("\t\t* DB_PORT = " + DB_PORT+ " *");
         }
         String DB_SID = prop.getProperty("DB_SID");
         if((DB_SID!=null)&&(!DB_SID.equals(""))){
            
            DBParams.DB_SID = DB_SID.trim();
            System.out.println("\t\t* DB_SID = " + DB_SID+ " *");
         }
         String DB_USER = prop.getProperty("DB_USER");
         if((DB_USER!=null)&&(!DB_USER.equals(""))){
            
            DBParams.DB_USER = DB_USER.trim();
            System.out.println("\t\t* DB_USER = " + DB_USER+ " *");
         }
         
         String DB_PSWD = prop.getProperty("DB_PSWD");
         if((DB_PSWD!=null)&&(!DB_PSWD.equals(""))){
            
            DBParams.DB_PSWD = DB_PSWD.trim();
            System.out.println("\t\t* DB_PSWD = " + DB_PSWD+ " *");
         }
         returnValue = super.CM_OK;
      } catch (Exception e) {
      	e.printStackTrace();
         returnValue = super.CM_ERROR;
      } finally {
         if(in!= null){
            try {
               in.close();
            }catch(Exception ee){}
         }
      }
      return returnValue ;
  }
  
  /**
   *  Description : get error message from database.
   *  @author: Huaquan.Chueng
   *  @version : v0.1
   *  @return int
   *  History:
   *     1. Create by Huaquan.Chueng at 2001-04-17 16:30
   */
   
  private int cm_Init_Msg(){
     int returnValue = this.CM_ERROR;
     CMData dbObj = new CMData();

     try {
        if(dbObj.DBConnect()==super.CM_OK){
            String sql = " select " ;
            sql += " MSG_ID,MSG_DETAIL " ;
            sql += " from SYS_MSG ";
            ResultSet res = dbObj.DBSelect(sql);
            while(res.next()){
               String msg_id = res.getString("MSG_ID");
               String msg_detail = res.getString("MSG_DETAIL");
               super.SYS_MSG.put(msg_id,msg_detail);
            }
            res.close();
            returnValue = super.CM_OK;
            dbObj.DBClose();
        }
     }catch(Exception e){}
     return returnValue;
  }
  
  
  /**
   *  Description : get Field Information from database.
   *  @author: Huaquan.Chueng
   *  @version : v0.1
   *  @return int
   *  History:
   *     1. Create by Huaquan.Chueng at 2001-04-17 16:30
   */
  private int cm_Init_FieldName(){
     int returnValue = super.CM_ERROR;
     CMData dbObj = new CMData();

     try{
         if(dbObj.DBConnect()==super.CM_OK){
            String sql = " select " ;
            sql += " MODULE_NAME,FIELD_NO,FIELD_NAME " ;
            sql += " from MODULE_FIELD";
            ResultSet res = dbObj.DBSelect(sql);
         
            while(res.next()){
            
               String [] temp = new String[3];
               String module_name = res.getString("MODULE_NAME");
               if(module_name==null)module_name= "";
               String field_no = res.getString("FIELD_NO");
            
               String field_name = res.getString("FIELD_NAME");
               if(field_name==null)field_name="";
               temp[0] = module_name;
               temp[1] = field_no;
               temp[2] = field_name;
            
               super.SYS_FIELD.add(temp);
            }
            res.close();
     
            returnValue = super.CM_OK;
            dbObj.DBClose();

         }
     }catch(Exception e){}
     return returnValue;
  }
  
  /**
   *  Description : Init DataSource Object.
   *  @author: Huaquan.Chueng
   *  @version : v0.1
   *  @return int
   *  History:
   *     1. Create by Huaquan.Chueng at 2001-04-17 16:30
   */
   
  private int init_DataSource(){
      int returnValue = super.CM_ERROR;
      try {
         /*Hashtable ht = new Hashtable();
         ht.put(Context.INITIAL_CONTEXT_FACTORY,super.ST_Ctx);  

    	   ht.put(Context.PROVIDER_URL,super.ST_PortNumber);
    	   Context ctx = new InitialContext(ht);    
			*/
			
			/*oracle.jdbc.pool.OracleDataSource ods = new oracle.jdbc.pool.OracleDataSource();
			
			ods.setDriverType("thin");
			ods.setServerName("__SET_AT_DEPLOY_IP__");
			
			ods.setDatabaseName("cmcdevp");
			ods.setPortNumber(1521);
			ods.setUser("__SET_AT_DEPLOY__");
			ods.setPassword("__SET_AT_DEPLOY__");
			super.dataSource = ods;
			java.sql.Connection conn = ods.getConnection();
			System.out.println("first getConnection : " + conn);
			*/
			OracleConnectionPoolDataSource ocpds = new OracleConnectionPoolDataSource();
			String db_url = "jdbc:oracle:thin:@" + DBParams.DB_HOST + ":" + DBParams.DB_PORT + ":" + DBParams.DB_SID ;
			ocpds.setURL(db_url);
         ocpds.setUser(DBParams.DB_USER);
 	      ocpds.setPassword(DBParams.DB_PSWD);
         super.connectionPool = ocpds.getPooledConnection();
         if (super.connectionPool != null) {
 
        		System.out.println("Connection pool created");
 
      	}
 
         
         
  			//super.dataSource = (javax.sql.DataSource) ctx.lookup (super.ST_Poolname);
  			
////////////////////////////////////////////////////////////////////////////////
// Added by LiFuxiong on NOV 29, 2001
				//super.whDataSource = (javax.sql.DataSource) ctx.lookup ("whPool");  
//////////////////////////////////////////////////////////////////////////////// 	
  			
  			returnValue = super.CM_OK;
      }catch (Exception e) {
         returnValue = super.CM_ERROR;
      }
      return returnValue;
  }
  
  private int cm_Init_SystemPara(){
      int returnValue = super.CM_ERROR;
      CMData dbObj = new CMData();
      Hashtable sys_para = new Hashtable();
      
      try{
         if(dbObj.DBConnect()==super.CM_OK){
            String sql = " select  ";
            sql += "  PARA_ENAME,PARA_VALUE " ;
            sql += " from sys_parameter ";
            
            ResultSet res = dbObj.DBSelect(sql);
            while(res.next()){
               String para_name = res.getString(1);
               if(para_name==null)para_name = "";
               String para_value = res.getString(2);
               if(para_value==null)para_value = "";
               sys_para.put(para_name,para_value);
            }
            res.close();
            super.SYS_PARA = sys_para;     
            returnValue = super.CM_OK;
            dbObj.DBClose();
         }   
      }catch (Exception e) {
      }finally {
      }
      return returnValue;
  }


}
