/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmcbusobj;
import cm.ebms.cmc.*;
public class ModeQueryDetail extends CMCBusObj implements java.io.Serializable{
   /**
    *    Properties.
    */
   private String product_sn ;      // 序列号 
	private String product_name;       // 商品名称
	private String product_sn_new ;      // 新序列号 
	/**
	 *    Properties Set & Get.
	 */
	public void setProduct_SN(String product_sn){
	   this.product_sn = product_sn;
	}
	public String getProduct_SN() {
	   return this.product_sn ;
	}
	
	public void setProduct_SN_New(String product_sn_new){
	   this.product_sn_new = product_sn_new;
	}
	public String getProduct_SN_New() {
	   return this.product_sn_new ;
	}


	public String getProduct_Name() {
	   return this.product_name ;
	}
	public void setProduct_Name(String product_name){
	   this.product_name = product_name;
	}
	


}