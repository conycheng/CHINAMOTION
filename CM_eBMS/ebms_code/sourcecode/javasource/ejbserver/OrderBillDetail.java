/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : OrderBillDetail .class  			                                   			     */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a OrderBillDetail  class extends from BillObj									     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     */
/*                       Insert(CMData data)																				         */
/*                       Update(CMData data)					 															         */
/*                       Delete(CMData data)																				         */
/*                       Delete(CMData data,String ST_ID)														         */
/*                       Valid()																										         */
/*                                																									         */
/*      Creator         : Qinjunjun                                                          */
/*      Create Date     : 2001-03-16                                                         */
/*      Last Update     :  				                                                           */
/*      Programming Language    : Java                                                       */
/*      compiler        : JDK1.3					          															           */
/*      Version         : 1.0                                                                */
/*      Package         : 		                     					                                 */
/*      Remarks         :                                                                    */
/*                                                                                           */
/*      Modification History                                                                 */
/*              Programmer    Date      Amendments                                           */
/*              																			                                       */
/*                                 																						               */
/*                                																									         */
/*                                																						               */
/*              .....                                                                        */
/*      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.                              */
/*********************************************************************************************/

package cm.ebms.cmc.cmcbusobj.billobj;
import cm.ebms.cmc.cmcbusobj.partner.*;
import  cm.ebms.cmc.cmcbusobj.*;
import cm.*;
import java.util.*;

public class OrderBillDetail extends BillObj{
	

	private String	ST_Billid;	//定单编号
	private	Integer	I_SerialNo;//明细序列号
	private String	ST_Modelcode;	//品类编码
	private String	ST_ModelName;	//品类编码名称
	private String	ST_ModelUnit;	//单位
	
	private String	ST_InvoiceDate;//帐期时间
	//private Float		L_Quantity;	//商品数量
	private Long		L_Quantity;	//商品数量
	private Float		F_Price;		//商品单价
	private Float		F_Protected;	//价格保护
	private String	ST_Validate;	//有效日期
	private Float		F_AlreadyIn;	//已入库数量
	private	String	ST_ArriveTime;//应到货时间
	private String 	ST_ModelType;//商品类型，一类、二类、三类
	
  private String	ST_RecType; //入库类型

	//set and get ST_RecType method
	public void setRecType(String RecType){
		ST_RecType=RecType;
	}
	public String getRecType(){
		return ST_RecType;
	}
	
	public void setModelType(String ST_Input)
	{
		this.ST_ModelType = ST_Input;
	}
	public String getModelType()
	{
		return this.ST_ModelType;
	}
	
	//set and get ST_Billid method	
	public void setBillid(String Billid){
		ST_Billid=Billid;
	}
	
	
	public String getBillid(){
		return ST_Billid;
	}
	
	
//set and get ST_SerialNo method	
	public void setSerialNo(Integer SerialNo){
		I_SerialNo=SerialNo;
	}
	
	
	public Integer getSerialNo(){
		return I_SerialNo;
	}


//set and get ST_Modelcode method	
	public void setModelcode(String Modelcode){
		ST_Modelcode=Modelcode;
	}
	public String getModelcode(){
		return ST_Modelcode;
	}

	public void setModelName(String ModelName){
		ST_ModelName=ModelName;
	}
	public String getModelName(){
		return ST_ModelName;
	}

	public void setModelUnit(String ModelUnit){
		ST_ModelUnit=ModelUnit;
	}
	public String getModelUnit(){
		return ST_ModelUnit;
	}

//set and get ST_InvoiceDate method	
	public void setInvoiceDate(String InvoiceDate){
		ST_InvoiceDate=InvoiceDate;
	}
	
	
	public String getInvoiceDate(){
		return ST_InvoiceDate;
	}
	
	//set and get ST_Validate method	
	public void setValidate(String Validate){
		ST_Validate=Validate;
	}
	
	
	public String getValidate(){
		return ST_Validate;
	}

	//set and get L_Quantity method
	public void setQuantity(Long Quantity){
		L_Quantity=Quantity;
	}
	
	public Long getQuantity(){
		return L_Quantity;
	}

	//set and get ST_price method
	public void setPrice(Float Price){
		F_Price=Price;
	}
	
	
	public Float getPrice(){
		return F_Price;
	}
	
	
	
	//set and get ST_Protected method
	public void setProtected(Float Protected){
		F_Protected=Protected;
	}
	
	
	public Float getProtected(){
		return F_Protected;
	}
	
	

	
	//set and get F_AlreadyIn method
	public void setAlreadyIn(Float AlreadyIn){
		F_AlreadyIn=AlreadyIn;
	}
	
	
	public Float getAlreadyIn(){
		return F_AlreadyIn;
	}
	
	//set and get ST_ArriveTime method	
	public void setArriveTime(String ArriveTime){
		ST_ArriveTime=ArriveTime;
	}
	
	
	public String getArriveTime(){
		return ST_ArriveTime;
	}
	
	
}
