/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmcbusobj;
import cm.ebms.cmc.cmcbusobj.partner.*;
import  cm.ebms.cmc.cmcbusobj.*;
import cm.*;
import java.util.*;
import java.sql.*;
import com.cm.*;
import com.cm.db.* ;

public class CommInfo extends CMObj{
	
	public String	ST_Billid;	//定单编号
	public String	ST_OrderDate;	//应到货时间；
	public String	ST_Maker;	//制表人
	public String	ST_Invoiceid;	//合同编号
	//public Float		L_Quantity;	//商品数量
	public Long		L_Quantity;	//商品数量
	public Float		F_Payment;	//付款金额
	public String  ST_BillDate;//定单日期
	public String	ST_SupplyId;	//供应商编号
	public String	ST_SupplyName; //供应商名称
	public Supply	Supplyer_Supply;	//供应商
	public String	ST_Remark;	//备注信息
	public Vector	V_OrderDetail;//	定单明细
	public	Integer	I_Delete;	//是否删除标志；
	public String	ST_CancelReson;	//作废原因
	public String	ST_Store_Date;    //到货日期
  public String	ST_Store_ID;  //店面编号
  public String	ST_Stor_ID_Name;    //到货仓库名称
  public String ST_ModelName;//品类名称
  public String ST_ModelCode;//品类编号
 	public String ST_ModelType;//品类
 	public String ST_RecType;//入库类型 
 	public String ST_BarCode;//商品外码
 	public String ST_ModelUnit;//商品外码
 	public Double F_InPrice;//商品外码
 	public String ST_BatchCode;//商品外码
 	public Integer I_Valid;//商品外码
 	public String ST_InId;//商品外码
 	public String ST_BatId;//商品外码
}
