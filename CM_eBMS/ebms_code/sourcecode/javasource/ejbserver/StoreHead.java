/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/**
 * Descripe ： 该类用于盘点时表头。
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
public class StoreHead  
		implements java.io.Serializable
{	
	
	private String store_id ;   // 营业点编号
	private String store_name ; // 营业点名称
	private String print_date ; // 打印时间
	private String operator_id ; // 操作员编码。
	
	public void setStore_Id(String store_id){
	   this.store_id = store_id;
	}
	public String getStore_Id(){
	   return this.store_id;
	}
	
	public void setStore_Name (String store_name){
	   this.store_name = store_name;
	}
	public String getStore_Name () {
	   return this.store_name;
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