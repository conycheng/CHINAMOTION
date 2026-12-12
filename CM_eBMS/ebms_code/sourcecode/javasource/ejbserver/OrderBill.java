/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : OrderBill.class  			                                   			     */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a OrderBill class extends from BillObj									     */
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
import java.sql.*;

public class OrderBill extends BillObj{
	
	private String	ST_Billid;	//定单编号
	private String	ST_OrderDate;	//应到货时间；
	private String	ST_Maker;	//制表人
	private String	ST_Invoiceid;	//合同编号
	//private Float		L_Quantity;	//商品数量
	private Long		L_Quantity;	//商品数量
	private Float		F_Payment;	//付款金额
	private String  ST_BillDate;//定单日期
	private String	ST_SupplyId;	//供应商编号
	private String	ST_SupplyName; //供应商名称
	private Supply	Supplyer_Supply;	//供应商
	private String	ST_Remark;	//备注信息
	private Vector	V_OrderDetail;//	定单明细
	private	Integer	I_Delete;	//是否删除标志；
	private String	ST_CancelReson;	//作废原因
	private String	ST_Store_Date;    //到货日期
  private String	ST_Store_ID;  //店面编号
  private Integer  I_SaleType; //销售类型
  
  private String	ST_Stor_ID_Name;    //到货仓库名称
  private String	ST_Supply_ID_Name;  //供货商名称

  public void setStor_ID_Name(String Store_ID){
		this.ST_Stor_ID_Name=Store_ID;
	}
	public String getStor_ID_Name(){
		return this.ST_Stor_ID_Name;
	}
	public void setSupply_ID_Name(String Store_ID){
		this.ST_Supply_ID_Name=Store_ID;
	}
	public String getSupply_ID_Name(){
		return this.ST_Supply_ID_Name;
	}
	//set and get ST_CancelReson method
	public void setStore_ID(String Store_ID){
		ST_Store_ID=Store_ID;
	}
	public String getStore_ID(){
		return ST_Store_ID;
	}
	
	//set and get ST_CancelReson method
	public void setStore_Date(String Store_Date){
		ST_Store_Date=Store_Date;
	}
	public String getStore_Date(){
		return ST_Store_Date;
	}
	public void setCancelReson(String CancelReson){
		ST_CancelReson=CancelReson;
	}
	public String getCancelReson(){
		return ST_CancelReson;
	}	
	//set and get ST_Billid method
	public void setBillid(String Billid){
		ST_Billid=Billid;
	}
	public String getBillid(){
		return ST_Billid;
	}
	
	//set and get ST_OrderDate method
	public void setOrderDate(String OrderDate){
		ST_OrderDate=OrderDate;
	}
		
	public String getOrderDate(){
		return ST_OrderDate;
	}
	
	//set and get ST_Maker method
	public void setMaker(String Maker){
		ST_Maker=Maker;
	}
	
	
	public String getMaker(){
		return ST_Maker;
	}
	
	//set and get ST_Invoiceid method
	public void setInvoiceid(String Invoiceid){
		ST_Invoiceid=Invoiceid;
	}
	
	
	public String getInvoiceid(){
		return ST_Invoiceid;
	}
	
	
	//set and get ST_BillDate method
	public void setBillDate(String BillDate){
		ST_BillDate=BillDate;
	}
	
	
	public String getBillDate(){
		return ST_BillDate;
	}

//set and get ST_SupplyName method
	public void setSupplyName(String SupplyName){
		ST_SupplyName=SupplyName;
	}
	
	public String getSupplyName(){
		return ST_SupplyName;
	}
	
//set and get ST_SupplyId method
	public void setSupplyId(String SupplyId){
		ST_SupplyId=SupplyId;
	}
	
	public String getSupplyId(){
		return ST_SupplyId;
	}
	
	//set and get L_Quantity method
	public void setQuantity(Long Quantity){
		L_Quantity=Quantity;
	}
		
	public Long getQuantity(){
		return L_Quantity;
	}
	
	
		//set and get I_Payment method
	public void setPayment(Float Payment){
		F_Payment=Payment;
	}
	
	
	public Float getPayment(){
		return F_Payment;
	}
	

	//set and get ST_Remark method
	public void setRemark(String Remark){
		ST_Remark=Remark;
	}
	
	
	public String getRemark(){
		return ST_Remark;
	}
	
	
	
	//set and get I_Delete method
	public void setDelete(Integer Delete){
		I_Delete=Delete;
	}
	
	
	public Integer getSaleType(){
		return I_SaleType;
	}
	//set and get I_Delete method
	public void setSaleType(Integer saletype){
		I_SaleType=saletype;
	}
	
	
	public Integer getDelete(){
		return I_Delete;
	}
	
	//set and get ST_OrderDateDetail method
	public void setOrderDetail(Vector OrderDetail){
		V_OrderDetail=OrderDetail;
	}
	
/*	public int getDetail(CMData data){}
		public int getDetail(CMData data, String ST_InputID){}
	*/
	public Vector getOrderDetail(){
		return V_OrderDetail;
	}
	
	public int getOrderDetail(CMData data){
		OrderBillDetail  OBD_Detail ;
		String ST_Sql;
		String 			 s1;
		CM_Log("Class:0");
		V_OrderDetail=new Vector();
		try{
			ST_Sql = "SELECT STOC_NO,STOCK_DETAIL_SN,STOCK_DETAIL.MODEL_CODE,STOCK_DETAIL_COUNT,"+
               "STOCK_DETAIL_PRICE,STOCK_DETAIL_PRICE_PROTECT,to_char(trunc(sysdate)-STOCK_DETAIL_PAY_DATE) BBB,"+
               "to_char(trunc(sysdate)-STOCK_DETAIL_VALIDDATE) AAA,STOCK_DETAIL_IN_COUNT,STOCK_SHOULD_IN_DATE,"+
               "MODEL_NAME,MODEL_UNIT,MODEL_TYPE FROM STOCK_DETAIL ,MODEL "+
               "WHERE STOC_NO=" +CM_setSQLString(ST_Billid)+
               " AND STOCK_DETAIL.MODEL_CODE = MODEL.MODEL_CODE";
			CM_Log("Michael Class:1"+ST_Sql);
			ResultSet RS_Detail = data.DBSelect(ST_Sql);
			while(RS_Detail.next()){
			  CM_Log("Michael Class:2");
				OBD_Detail = new OrderBillDetail();
				OBD_Detail.setBillid( RS_Detail.getString("STOC_NO"));
				OBD_Detail.setSerialNo( new Integer(RS_Detail.getString("STOCK_DETAIL_SN")));
				CM_Log("I_SerialNo:"+OBD_Detail.getSerialNo());
				OBD_Detail.setModelcode( RS_Detail.getString("MODEL_CODE"));
				CM_Log("Michael Class:4");
				OBD_Detail.setModelType( RS_Detail.getString("MODEL_TYPE"));
				CM_Log("Michael Class:5");
        s1 = RS_Detail.getString("STOCK_DETAIL_COUNT");
				OBD_Detail.setQuantity((s1 != null) ? new Long(s1) : null);
				CM_Log("Michael Class:6");
				s1 = RS_Detail.getString("STOCK_DETAIL_PRICE");
				OBD_Detail.setPrice((s1 != null) ? new Float(s1) : null);
				CM_Log("Michael Class:7");
				s1 = RS_Detail.getString("STOCK_DETAIL_PRICE_PROTECT");
				OBD_Detail.setProtected((s1 != null) ? new Float(s1) : null);
				//OBD_Detail.setInvoiceDate( RS_Detail.getString("STOCK_DETAIL_PAY_DATE"));
				String s=new String();
				CM_Log("Michael Class:3");
				s=RS_Detail.getString("BBB");
				/*if (!s.trim().equals("")){
					int i=0;
					i=s.indexOf(" ");
					s=s.substring(0,i);
				}*/
				OBD_Detail.setInvoiceDate(s);
				CM_Log("Michael's test!!1!!!!"+s);
				
				s=RS_Detail.getString("AAA");
				/*if (!s.trim().equals("")){
					int i=0;
					i=s.indexOf(" ");
					s=s.substring(0,i);
				}*/
				OBD_Detail.setValidate(s);
				CM_Log("Michael's test!!!2!!!"+s);
				s1 = RS_Detail.getString("STOCK_DETAIL_IN_COUNT");
				OBD_Detail.setAlreadyIn((s1 != null) ? new Float(s1) : null);
				OBD_Detail.setArriveTime(RS_Detail.getString("STOCK_SHOULD_IN_DATE"));
				OBD_Detail.setModelName(RS_Detail.getString("MODEL_NAME"));
				OBD_Detail.setModelUnit(RS_Detail.getString("MODEL_UNIT"));
				
				V_OrderDetail.addElement(OBD_Detail);
			}
		}
		catch(SQLException e){
			CM_Log("SQL Execute Error!");
			return DB_ERROR;
		}
		
		
		return DB_OK;
	}
	
	public int getAllDetail(CMData data){
		//ST_Billid=ST_Id;
		String 			 s;
		String ST_SQLOrder="SELECT STOC_NO,STOCK_REC.SUPPLY_ID,SUPPLIER.SUPPLY_NAME,"+
		                   "STOC_GOODS_NUM,STOC_GOODS_AMOUNT,STOC_DATE,STOC_MARK,"+
		                   "PERS_USERNAME,STOC_BARGAIN_NO,STOCK_REC.IF_DELETE,STOC_CANCEL_RESON, "+
											 "TO_CHAR(STOC_ARRIVE_DATE,'YYYY-MM-DD') STOCARRIVEDATE,SALE_TYPE FROM STOCK_REC ,SUPPLIER "+
											 "WHERE STOCK_REC.SUPPLY_ID = SUPPLIER.SUPPLY_ID "+
											 "and STOC_NO= "+CM_setSQLString(ST_Billid)+
											 " and STOCK_REC.IF_DELETE <>" + CM_setSQLString(I_Delete)+
											 " order by stoc_no";
		CM_Log(ST_SQLOrder);		
		try{
			ResultSet resSet;
			resSet=data.DBSelect(ST_SQLOrder);
			CM_Log("ResultSet");
				if(resSet == null){
					return CM_DATANOTFOUND;
				}
				else{
				  CM_Log("getAllDetail else");
					while(resSet.next()){
						
						this.ST_Billid=resSet.getString("STOC_NO");
						CM_Log("ST_Billid:"+this.ST_Billid);
						this.ST_SupplyId=resSet.getString("SUPPLY_ID");
						System.out.println("ST_SupplyId "+this.ST_SupplyId);
						this.ST_SupplyName=resSet.getString("SUPPLY_NAME");
						System.out.println("ST_SupplyName "+this.ST_SupplyName);
						
						s = resSet.getString("STOC_GOODS_NUM");
						this.L_Quantity=(s != null) ? new Long(s) : null;
            s = resSet.getString("STOC_GOODS_AMOUNT");
						this.F_Payment=(s != null) ? new Float(s) : null;
						this.ST_BillDate=resSet.getString("STOC_DATE");
						this.ST_Remark=resSet.getString("STOC_MARK");
						this.ST_Maker=resSet.getString("PERS_USERNAME");
						this.ST_Invoiceid=resSet.getString("STOC_BARGAIN_NO");
						this.I_Delete=new Integer(resSet.getString("IF_DELETE"));
						this.ST_CancelReson=resSet.getString("STOC_CANCEL_RESON");
						this.ST_Store_Date=resSet.getString("STOCARRIVEDATE");
						s = resSet.getString("SALE_TYPE");
						this.I_SaleType=(s != null) ? new Integer(s) : null;
						return getOrderDetail(data);
					}
				return DB_ERROR;
				}
			}
			catch(SQLException e){
				CM_Log("SQL ERROR!");
				return DB_ERROR;
			}
		}
				
			
	
	public int getAllDetail(CMData data,String ST_Id){
		ST_Billid=ST_Id;
		return getAllDetail(data);
		}
	
	
	/*//set and get Customer_Customer method
	public void setCustomer( Customer	customer){
		Customer_Customer=customer;
	}
	
	
	public Customer getCustomer(){
		return Customer_Customer;
	}
	
	//set and get Comm_Communacate method
	public void setCommunacation(Communacation	comm_communacate){
		Comm_Communacate=comm_communacate;
	}
	
	
	public Communacation getCommunacation(){
		return Comm_Communacate;
	}
	*/
/**
    Name             : Insert
    Function         : Process the Insert SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int Insert(CMData data){
		OrderBillDetail OBD_Detail=new OrderBillDetail();
		String ST_SQL="INSERT INTO STOCK_REC (STOC_NO,SUPPLY_ID,STOC_GOODS_NUM,"+
		              "STOC_GOODS_AMOUNT,STOC_DATE,STOC_MARK,"+
		              "PERS_USERNAME,STOC_BARGAIN_NO,IF_DELETE,STOR_ID,STOC_ARRIVE_DATE,STOC_CANCEL_RESON,SALE_TYPE)";
    
    String ST_VALUE=" values (";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Billid)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_SupplyId)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.L_Quantity)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.F_Payment)+",";
		ST_VALUE=ST_VALUE+CM_setSQLStringDate(this.ST_BillDate)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Remark)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Maker)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Invoiceid)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.I_Delete)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Store_ID)+",";
		ST_VALUE=ST_VALUE+CM_setSQLStringDate(this.ST_Store_Date)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_CancelReson)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.I_SaleType)+")";
		ST_SQL=ST_SQL+ST_VALUE;
		CM_Log(ST_SQL);	
		if (data.DBExecute(ST_SQL)==DB_OK){
			CM_Log("size:"+V_OrderDetail.size());
			for(int i=0;i<V_OrderDetail.size();i++){
				ST_SQL="";
				CM_Log("A"+i);
				OBD_Detail=(OrderBillDetail)V_OrderDetail.elementAt(i);
				CM_Log("帐期"+OBD_Detail.getInvoiceDate());
				int i_InvoiceDate;//帐期
				String InvoiceDate;
				if (CM_TrimStr(OBD_Detail.getInvoiceDate()).length() ==0){
					  InvoiceDate = null;
				}else{
				   if (OBD_Detail.getInvoiceDate().equals("0")){
				   	  InvoiceDate = null;
				   }else{
						  i_InvoiceDate = new Integer(OBD_Detail.getInvoiceDate()).intValue();
						  CM_Log("days:" + i_InvoiceDate);
						  InvoiceDate = "trunc(sysdate) - " +i_InvoiceDate;
					 }
				}
				CM_Log("有效日期"+OBD_Detail.getValidate());
				int i_Validate;  //有效日期
				String Validate;  
				if (CM_TrimStr(OBD_Detail.getValidate()).length() ==0){
					  Validate = null;
				}else{
				   if (OBD_Detail.getValidate().equals("0")){
				   	  Validate = null;
				   }else{
						  i_Validate = new Integer(OBD_Detail.getValidate()).intValue();
						  CM_Log("days:" + i_Validate);
						  Validate = "trunc(sysdate) - " +i_Validate;
					 }
				}
				
				ST_SQL="INSERT INTO STOCK_DETAIL ( STOC_NO,STOCK_DETAIL_SN,MODEL_CODE,STOCK_DETAIL_COUNT,"+
				"STOCK_DETAIL_PRICE,STOCK_DETAIL_PRICE_PROTECT,STOCK_DETAIL_PAY_DATE,STOCK_DETAIL_VALIDDATE,STOCK_DETAIL_IN_COUNT,STOCK_SHOULD_IN_DATE) VALUES("+
				CM_setSQLString(OBD_Detail.getBillid())+","+		
				CM_setSQLString(OBD_Detail.getSerialNo())+","+
				CM_setSQLString(OBD_Detail.getModelcode())+","+	
				CM_setSQLString(OBD_Detail.getQuantity())+","+
				CM_setSQLString(OBD_Detail.getPrice())+","+			
				CM_setSQLString(OBD_Detail.getProtected())+","+
				InvoiceDate + "," +	
				Validate + ",0," +
				CM_setSQLStringDate(OBD_Detail.getArriveTime())+")";
				CM_Log(ST_SQL);
				if(data.DBExecute(ST_SQL) == DB_ERROR){
					return DB_ERROR;
				}
			}
			return DB_OK;
		}
		else{
		  return DB_ERROR;
		}
	}
	
	
	/**
    Name             : Update
    Function         : Process the Update SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int Update(CMData data){
		OrderBillDetail OBD_Detail=new OrderBillDetail();
		CM_Log("是否"+this.I_Delete);
		String ST_SQL="Update STOCK_REC SET "+
		"SUPPLY_ID="+					CM_setSQLString(this.ST_SupplyId)+","+
		"STOC_GOODS_NUM="+		CM_setSQLString(this.L_Quantity)+","+
		"STOC_GOODS_AMOUNT="+	CM_setSQLString(this.F_Payment)+","+
		"STOC_DATE="+					CM_setSQLStringDate(this.ST_BillDate)+","+
		"STOC_ARRIVE_DATE="+	CM_setSQLStringDate(this.ST_Store_Date)+","+
		"STOC_MARK="+					CM_setSQLString(this.ST_Remark)+","+
		"PERS_USERNAME="+			CM_setSQLString(this.ST_Maker)+","+
		"STOC_BARGAIN_NO="+		CM_setSQLString(this.ST_Invoiceid)+","+
		"STOR_ID="+		CM_setSQLString(this.ST_Store_ID)+","+
		"IF_DELETE="+					CM_setSQLString(this.I_Delete)+","+
		"SALE_TYPE="+					CM_setSQLString(this.I_SaleType)+" "+
		"WHERE STOC_NO="+			CM_setSQLString(this.ST_Billid);
		//CM_Log(ST_SQL);
		String ST_SQLDel="DELETE FROM STOCK_DETAIL WHERE STOC_NO='"+this.ST_Billid+"'";
		CM_Log(ST_SQLDel);
		if (data.DBExecute(ST_SQL)==DB_OK){
			CM_Log(ST_SQL);	
			if (data.DBExecute(ST_SQLDel)==DB_OK){
				CM_Log("size:"+V_OrderDetail.size());
				for(int i=0;i<V_OrderDetail.size();i++){
					ST_SQL="";
					CM_Log("A"+i);
					OBD_Detail=(OrderBillDetail)V_OrderDetail.elementAt(i);
					
					int i_InvoiceDate;//帐期
				String InvoiceDate;
				if (CM_TrimStr(OBD_Detail.getInvoiceDate()).length() ==0){
					  InvoiceDate = null;
				}else{
				   if (OBD_Detail.getInvoiceDate().equals("0")){
				   	  InvoiceDate = null;
				   }else{
						  i_InvoiceDate = new Integer(OBD_Detail.getInvoiceDate()).intValue();
						  CM_Log("days:" + i_InvoiceDate);
						  InvoiceDate = "trunc(sysdate) - " +i_InvoiceDate;
					 }
				}
				int i_Validate;  //有效日期
				String Validate;  
				if (CM_TrimStr(OBD_Detail.getValidate()).length() ==0){
					  Validate = null;
				}else{
				   if (OBD_Detail.getValidate().equals("0")){
				   	  Validate = null;
				   }else{
						  i_Validate = new Integer(OBD_Detail.getValidate()).intValue();
						  CM_Log("days:" + i_Validate);
						  Validate = "trunc(sysdate) - " +i_Validate;
					 }
				}
					ST_SQL="INSERT INTO STOCK_DETAIL ( STOC_NO,STOCK_DETAIL_SN,MODEL_CODE,STOCK_DETAIL_COUNT,"+
					"STOCK_DETAIL_PRICE,STOCK_DETAIL_PRICE_PROTECT,STOCK_DETAIL_PAY_DATE,STOCK_DETAIL_VALIDDATE,STOCK_DETAIL_IN_COUNT,STOCK_SHOULD_IN_DATE) VALUES("+
					CM_setSQLString(OBD_Detail.getBillid())+","+					
					CM_setSQLString(OBD_Detail.getSerialNo())+","+
					CM_setSQLString(OBD_Detail.getModelcode())+","+				
					CM_setSQLString(OBD_Detail.getQuantity())+","+
					CM_setSQLString(OBD_Detail.getPrice())+","+						
					CM_setSQLString(OBD_Detail.getProtected())+","+
					InvoiceDate + "," +	
				  Validate + ",0," +
				  CM_setSQLStringDate(OBD_Detail.getArriveTime())+")";
					CM_Log(ST_SQL);
					if(data.DBExecute(ST_SQL) == DB_ERROR){
						return DB_ERROR;
					}
				}
				return DB_OK;
			}
			else{
				return DB_ERROR;
		}
		}
		else{
			return DB_ERROR;
		}
		
	}
	public int UpdateOne(CMData data){
		OrderBillDetail OBD_Detail=new OrderBillDetail();
		String ST_SQL=new String();
		String s=CM_setSQLString(OBD_Detail.getBillid());
		for(int i=0;i<V_OrderDetail.size();i++){
			ST_SQL="";
			CM_Log("A"+i);
			OBD_Detail=(OrderBillDetail)V_OrderDetail.elementAt(i);
			ST_SQL="UPDATE STOCK_DETAIL "
		     + "SET MODEL_CODE =" + CM_setSQLString(OBD_Detail.getModelcode())
		     + ",   STOCK_DETAIL_COUNT =" + CM_setSQLString(OBD_Detail.getQuantity())
		     + ",   STOCK_DETAIL_PRICE =" + CM_setSQLString(OBD_Detail.getPrice())
		     + ",   STOCK_DETAIL_PRICE_PROTECT =" + CM_setSQLString(OBD_Detail.getProtected())
		     + ",   STOCK_DETAIL_PAY_DATE =" + CM_setSQLStringDate(OBD_Detail.getInvoiceDate())
		     + ",   STOCK_DETAIL_VALIDDATE =" + CM_setSQLStringDate(OBD_Detail.getValidate())
		     + ",   STOCK_SHOULD_IN_DATE =" + CM_setSQLStringDate(OBD_Detail.getArriveTime())
		     + "  WHERE STOC_NO=" + CM_setSQLString(OBD_Detail.getBillid())
		     + "  AND   STOCK_DETAIL_SN =" + CM_setSQLString(OBD_Detail.getSerialNo());
			CM_Log(ST_SQL);
			if(data.DBExecute(ST_SQL) == DB_ERROR){
				return DB_ERROR;
			}
		}
		return DB_OK;
	}
	
	/**
    Name             : Delete
    Function         : Process the Delete SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int Delete(CMData data){
		String ST_SQL="UPDATE STOCK_REC SET  IF_DELETE="+CM_setSQLString(new Integer(CM_DELETED))+" WHERE STOC_NO='"+this.ST_Billid+"'";
			if (data.DBExecute(ST_SQL)==DB_OK){
				CM_Log(ST_SQL);
				return DB_OK;
			}
			else{
				return DB_ERROR;
			}
	}
	

	/**
    Name             : Valid
    Function         : Process the Class Validate
    Parameter        : CMData
    								 : ST_ID
    Return           : boolean;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
    
    public int Delete(CMData data,String ST_ID){
    	this.ST_Billid=ST_ID;
			return Delete(data);
	}
	
	/**
    Name             : StoreInDelete
    Function         : Process the Delete SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int StoreInDelete(CMData data){
		String ST_SQL="UPDATE STOCK_REC SET  IF_DELETE="+CM_setSQLString(this.I_Delete)+" WHERE STOC_NO='"+this.ST_Billid+"'";
		CM_Log(ST_SQL);
			if (data.DBExecute(ST_SQL)==DB_OK){
				CM_Log(ST_SQL);
				return DB_OK;
			}
			else{
				return DB_ERROR;
			}
	}
	
	/**
    Name             : Valid
    Function         : Process the Class Validate
    Parameter        : null
    Return           : boolean      success return CHECK_PASS, failed return false;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
    
	public boolean Valid(){
		return CHECK_PASS;
	}
}
