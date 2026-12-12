/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/**
 * Descripe ： 该类用于调拨时表头。
 * @author  ： Huaquan.Chueng.
 * @version ： Version 0.1a
 * History  ：
 *       　    １. Created by Huaquan.Chueng at 2001-04-19 09:24am.
 */
package cm.ebms.cmc.cmctransobj;
import java.io.*;
import cm.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.*;
import java.util.*;
import cm.ebms.cmc.cmctransobj.*;
//import cm.ebms.cmc.cmcbusobj.billobj.*;
public class DisplaceHead
		implements java.io.Serializable
{	
	
	private String from_store_id ;   // 营业点编号
	private String from_store_name ; // 营业点名称
	
	private String to_store_id ;   // 营业点编号
	private String to_store_name ; // 营业点名称
	
	private String print_date ; // 打印时间
	private String operator_id ; // 操作员编码。
	
	private int displace_no ; // 调拨单号
	
	public void setDisplace_No(int displace_no){
	   this.displace_no = displace_no;
	}
	public int getDisplace_No(){
	   return this.displace_no;
	}
	public void setFrom_Store_Id(String from_store_id){
	   this.from_store_id = from_store_id;
	}
	public String getFrom_Store_Id(){
	   return this.from_store_id;
	}
	
	public void setFrom_Store_Name (String from_store_name){
	   this.from_store_name = from_store_name;
	}
	public String getFrom_Store_Name () {
	   return this.from_store_name;
	}
	
	public void setTo_Store_Id(String to_store_id){
	   this.to_store_id = to_store_id;
	}
	public String getTo_Store_Id(){
	   return this.to_store_id;
	}
	
	public void setTo_Store_Name (String to_store_name){
	   this.to_store_name = to_store_name;
	}
	public String getTo_Store_Name () {
	   return this.to_store_name;
	}
	
	public void setPrint_Date(String print_date){
	   this.print_date = print_date;
	}
	public String getPrint_Date() {
	   return this.print_date;
	}
	
	public void setOperator_Id(String operator_id){
	   this.operator_id = operator_id;
	}
	public String getOperator_Id() {
	   return this.operator_id;
	}

	
}