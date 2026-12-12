/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmctransobj;
import java.io.*;
import cm.ebms.cmc.*;
public class ctLoginInfo extends CMCTransObj 
			implements java.io.Serializable{
	
	public String ST_ErrorMsg; // 出错信息
	public int i_result;   // 成功标志
	
	private String userName; // 用户名
	private String password; // 用户密码
	private String store_id; // 营业点编号
	private String sys_id;  // 系统编号
	private String sys_name; //系统名称
	private String userName_CN ; //  用户中文名
	private String store_name ; // 店面中文名称
	
	// Add 2001.4.15 for Zhangguihua.
	private String remote_ip ;// 远程IP
	private String local_ip ;// 本地IP
	
	/*
	 *  properties Set.
	 */
	 
	 
	public String getUserNameCN(){
	   return this.userName_CN;
	}
	public void setUserNameCN(String userName_CN){
	   this.userName_CN = userName_CN;
	}
	
	public String getStoreName(){
	   return this.store_name;
	}
	public void setStoreName(String store_name){
	   this.store_name = store_name;
	}
		
		
	public String getUserName(){
	   return this.userName;
	}
	public void setUserName(String userName){
	   this.userName = userName;
	}
	
	public String getPassword(){
	   return this.password;
	}
	public void setPassword(String password){
	   this.password = password;
	}
   
   public String getStoreId(){
      return this.store_id;
   }
   public void setStoreId(String store_id ){
      this.store_id = store_id;
   }
   
   public String getSysId(){
      return this.sys_id;
   }
   public void setSysId(String sys_id){
      this.sys_id = sys_id ;
   }
   
   public String getSysName (){
      return this.sys_name;
   }
   public void setSysName(String sys_name){
      this.sys_name = sys_name;
   }
   public String getRemoteIP(){
      return this.remote_ip;   
   }
   public void setRemoteIP(String remote_ip){
      this.remote_ip = remote_ip;
   }
   public String getLocalIP(){
      return this.local_ip;
   }
   public void setLocalIP(String local_ip){
      this.local_ip = local_ip;
   }
   

}