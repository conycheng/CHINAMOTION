/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmcbusobj;
import cm.ebms.cmc.*;
public class StoreCheckDetail extends CMCBusObj implements java.io.Serializable{
   /**
    *    Properties.
    */
   private String product_sn ;      // 序列号 
	private String product_code;       // 商品编码
	private String product_name;       // 商品名称
	private String product_unit;       // 单位
	private long product_quantity;     // 数量
	private long product_real_quantity;// 实际数量
	private String product_category;   // 商品类型
	private String remark;             // 备注
	
	/**
	 *    Properties Set & Get.
	 */
	public void setProduct_SN(String product_sn){
	   this.product_sn = product_sn;
	}
	public String getProduct_SN() {
	   return this.product_sn ;
	}
	public String getProduct_Code() {
	   return this.product_code;
	}
	public void setProduct_Code( String product_code ) {
	   this.product_code = product_code;
	}
	
	public String getProduct_Name() {
	   return this.product_name ;
	}
	public void setProduct_Name( String product_name ) {
	   this.product_name = product_name;
	}
	
	public String getProduct_Unit() {
	   return this.product_unit ;
	}
	public void setProduct_Unit( String product_unit ) {
	   this.product_unit = product_unit;
	}
	
	public long getProduct_Quantity() {
	   return this.product_quantity ;
	}
	public void setProduct_Quantity( long product_quantity ) {
	   this.product_quantity = product_quantity;
	}
	
	public long getProduct_Real_Quantity() {
	   return this.product_real_quantity ;
	}
	public void setProduct_Real_Quantity( long product_real_quantity ) {
	   this.product_real_quantity = product_real_quantity;
	}
	
	
	public String getProduct_Category() {
	   return this.product_category ;
	}
	public void setProduct_Category( String product_category ) {
	   this.product_category = product_category;
	}
	
	public String getRemark() {
	   return this.remark ;
	}
	public void setRemark( String remark ) {
	   this.remark = remark;
	}

}