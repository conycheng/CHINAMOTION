/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : IncrDecrBill.class  			                                   	     */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a IncrDecrBill class extends from BillObj								     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     */
/*                       Insert(CMData data)																				         */
/*                       Update(CMData data)					 															         */
/*                       Delete(CMData data)																				         */
/*                       Delete(CMData data,String ST_ID)														         */
/*                       Valid()																										         */
/*                       getSelfDetail(CMData data)															         */
/*                       getSelfDetail(CMData data,String ST_ID)								         */
/*                       getDetDetail(CMData data)								         */
/*                       getDetDetail(CMData data,String ST_ID)								         */
/*                       getAllDetail(CMData data)																	         */
/*                       getAllDetail(CMData data,String ST_ID)										         */
/*      Creator         : Qinjunjun                                                          */
/*      Create Date     : 2001-03-23                                                         */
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
import cm.ebms.cmc.cmcbusobj.billdetail.*;
import  cm.ebms.cmc.cmcbusobj.*;
import cm.*;
import java.sql.*;
import java.util.*;
import java.lang.*;

public class IncrDecrBill extends BillObj{
	
	private	String	ST_Recordnum;	//损益记录号
	//private Integer	I_Quantity;	//商品数量
	private Long	L_Quantity;	//商品数量
	private	String	ST_Remarks;	//备注
	private	String	ST_Username;	//用户代码
	private	String	ST_PersName;  //用户名
	private	Integer	B_Ifdelete;	//是否已删除
	private Vector	V_IndepotDetail;	//损益单明细
	private String	ST_Shopid;	//营业点编号
	private String	ST_ShopName;	//营业点名称
	private String	ST_TranType;	//交易类型
	private Vector V_CommoditySet = new Vector();	//商品集
	
	private String	ST_BillDate;	//填单日期时间
	private String	ST_AccountDate;	//记帐时间

	//private String	ST_Reason;	//损益原因		
	//private String	ST_Productsn;	//商品序列号
	//private String	ST_Productid;	//商品品批次码
	//private String	ST_Productcode;	//商品品类编码
	//private String	ST_Productincode;	//商品内码
	//private String	ST_Productname;	//商品名称
	//private String	ST_Unit;	//单位
	//private String	ST_Indepot;	//入库时间
	//private String	ST_Maker;	//制表人
	//private String	ST_Supply;	//供应商
	//private String	ST_Buyid;	//采购单号
	
	//set and get ST_AccountDate method
	public void setAccountDate(String AccountDate){
		ST_AccountDate=AccountDate;
	}
	public String getAccountDate(){
		return ST_AccountDate;
	}

	//set and get ST_BillDate method
	public void setBillDate(String BillDate){
		ST_BillDate=BillDate;
	}
	public String getBillDate(){
		return ST_BillDate;
	}

	//set and get ST_Shopid method
	public void setTranType(String TranType){
		ST_TranType=TranType;
	}
	public String getTranType(){
		return ST_TranType;
	}
	
	//set and get V_CommoditySet method	
	public void setCommoditySet(Vector CommoditySet){
		V_CommoditySet=CommoditySet;
	}
	public Vector getCommoditySet(){
		return V_CommoditySet;
	}
		
	//set and get ST_Shopid method
	public void setShopid(String Shopid){
		ST_Shopid=Shopid;
	}
	public String getShopid(){
		return ST_Shopid;
	}

	//set and get ST_Shopid method
	public void setShopName(String ShopName){
		ST_ShopName=ShopName;
	}
	public String getShopName(){
		return ST_ShopName;
	}	
	//set and get ST_Recordnum method	
	public void setRecordnum(String Recordnum){
		ST_Recordnum=Recordnum;
	}	
	public String getRecordnum(){
		return ST_Recordnum;
	}
	
	//set and get L_Quantity method	
	public void setQuantity(Long Quantity){
		L_Quantity=Quantity;
	}	
	public Long getQuantity(){
		return L_Quantity;
	}
	
	//set and get ST_Remarks method	
	public void setRemarks(String Remarks){
		ST_Remarks=Remarks;
	}	
	public String getRemarks(){
		return ST_Remarks;
	}
	
	
	//set and get ST_Username method	
	public void setUsername(String Productname){
		ST_Username=Productname;
	}
	public String getUsername(){
		return ST_Username;
	}
	
	public void setPersName(String PersName){
		ST_PersName=PersName;
	}
	public String getPersName(){
		return ST_PersName;
	}
	
	public void setIfdelete(Integer i){
		B_Ifdelete=i;
	}
	public Integer getIfdelete(){
		return B_Ifdelete;
	}
	
	//set and get ST_IndepotDetail method
	public void setIndepotDetail(Vector IndepotDetail){
		V_IndepotDetail=IndepotDetail;
	}	
	public Vector getIndepotDetail(){
		return V_IndepotDetail;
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
    Last Update Date : 20001-3-16 11:40
    */
	public int Insert(CMData data){
		//if(this.Valid()) return CM_VALIDERROR;
		//将来改为调用Store Produce
		IncrDecrBillDetail VECTOR_Detail ;
		if(this.ST_Recordnum== null) return CM_IDEMPTY;
		if(this.ST_Recordnum.trim() == "") return CM_IDEMPTY;
		 
		
		String ST_Sql = "INSERT INTO LOST_REC (SN,STOR_ID,LOST_NUM,LOST_DESC,PERS_USERNAME,IF_DELETE,ACCOUNT_DATE,LOST_DATE) VALUES(";
    	ST_Sql = ST_Sql + 	CM_setSQLString(this.ST_Recordnum);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Shopid);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.L_Quantity);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Remarks);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Username);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.B_Ifdelete);
    	ST_Sql = ST_Sql + "," + CM_setSQLStringDate(this.ST_AccountDate);
    	ST_Sql = ST_Sql + "," + CM_setSQLStringDate(this.ST_BillDate);
    	ST_Sql = ST_Sql + ")";
    	CM_Log(ST_Sql);
		if (data.DBExecute(ST_Sql) != DB_OK)
		{
			CM_Log("insert rec error");
			return DB_ERROR;
		}
		/*
		else	{		
  	 for(int i=0;i<V_IndepotDetail.size();i++){ 
  	 	VECTOR_Detail = (IncrDecrBillDetail)V_IndepotDetail.elementAt(i);
  	 	ST_Sql = "INSERT INTO LOST_DET(SN,LOST_DET_SN,STORE_BATCH_CODE,"+
  	 	         "MODEL_CODE,GOODS_SN," +
							 "LOST_GOODS_SUM,LOST_DET_DESC) VALUES(";	  	 
  	 	ST_Sql = ST_Sql + 		CM_setSQLString(VECTOR_Detail.getRecordnum()); 	 	
  	 	ST_Sql = ST_Sql + "," + CM_setSQLString(VECTOR_Detail.getProductid());
  	 	ST_Sql = ST_Sql + "," + CM_setSQLString(VECTOR_Detail.getBatchcode()) ;
  	 	ST_Sql = ST_Sql + "," + CM_setSQLString(VECTOR_Detail.getProductcode()) ;
  	 	ST_Sql = ST_Sql + "," + CM_setSQLString(VECTOR_Detail.getGoodsn()) ;
  	 	ST_Sql = ST_Sql + "," + CM_setSQLString(VECTOR_Detail.getQuantity()) ;
  	 	ST_Sql = ST_Sql + "," + CM_setSQLString(VECTOR_Detail.getRemarks()) ;
			ST_Sql = ST_Sql + ")";
			CM_Log(ST_Sql);
			if (data.DBExecute(ST_Sql) != DB_OK)
			return DB_ERROR;
				}
	}
	*/
			return DB_OK;
	}
	
/**
    Name             : InsertDetail
    Function         : Process the Insert SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : WangYue
    Last Update Date : 2001-5-15 01:40
    */
	public int InsertDetail(CMData data){
		//if(this.Valid()) return CM_VALIDERROR;
		//将来改为调用Store Produce
		IncrDecrBillDetail VECTOR_Detail ;
		if(this.ST_Recordnum== null) return CM_IDEMPTY;
		if(this.ST_Recordnum.trim() == "") return CM_IDEMPTY;
	
  	 for(int i=0;i<V_IndepotDetail.size();i++){ 
  	 	VECTOR_Detail = (IncrDecrBillDetail)V_IndepotDetail.elementAt(i);
  	 	String ST_Sql = "INSERT INTO LOST_DET(SN,LOST_DET_SN,STORE_BATCH_CODE,"+
  	 	         "MODEL_CODE,GOODS_SN," +
							 "LOST_GOODS_SUM,LOST_DET_DESC) VALUES(";	  	 
  	 	ST_Sql = ST_Sql + 		CM_setSQLString(VECTOR_Detail.getRecordnum()); 	 	
  	 	ST_Sql = ST_Sql + "," + CM_setSQLString(VECTOR_Detail.getProductid());
  	 	ST_Sql = ST_Sql + "," + CM_setSQLString(VECTOR_Detail.getBatchcode()) ;
  	 	ST_Sql = ST_Sql + "," + CM_setSQLString(VECTOR_Detail.getProductcode()) ;
  	 	ST_Sql = ST_Sql + "," + CM_setSQLString(VECTOR_Detail.getGoodsn()) ;
  	 	ST_Sql = ST_Sql + "," + CM_setSQLString(VECTOR_Detail.getQuantity()) ;
  	 	ST_Sql = ST_Sql + "," + CM_setSQLString(VECTOR_Detail.getRemarks()) ;
			ST_Sql = ST_Sql + ")";
			CM_Log(ST_Sql);
			if (data.DBExecute(ST_Sql) != DB_OK)
			return DB_ERROR;
			}		
	
			return DB_OK;
	}
	
	/**
    Name             : Update
    Function         : Process the Update SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 2001-03-23 11:40
    */
	public int Update(CMData data){
		IncrDecrBillDetail VECTOR_Detail ;
		
		if(this.ST_Recordnum == null) return CM_IDEMPTY;
		if(this.ST_Recordnum.trim() == "") return CM_IDEMPTY;
		 
		  		
		  String ST_Sql="delete from LOST_DET where SN='" + this.ST_Recordnum +"'";
		  CM_Log(ST_Sql);
		  if (data.DBExecute(ST_Sql) != DB_OK) {
						return DB_ERROR;
			}
		  else  {
		  			CM_Log("delete det ok!");
						ST_Sql="delete from LOST_REC where SN='" + this.ST_Recordnum +"'";
						CM_Log(ST_Sql);
						if (data.DBExecute(ST_Sql) != DB_OK) {
							return DB_ERROR;
							}
						else  {
										CM_Log("delete rec ok!");
										return Insert(data);
									}
									}
			//return DB_OK;
		}
	
	/**
    Name             : Delete
    Function         : Process the Delete SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 11:40
    */
	public int Delete(CMData data){
		String						 ST_Sql;
		if(this.ST_Recordnum== null) return CM_IDEMPTY;
		if(this.ST_Recordnum.trim() == "") return CM_IDEMPTY;
		 	
		ST_Sql = "UPDATE LOST_REC SET IF_DELETE=1 WHERE SN = '";
		ST_Sql = ST_Sql + this.ST_Recordnum + "'";	
		CM_Log(ST_Sql);
		if (data.DBExecute(ST_Sql) != DB_OK)
			return DB_ERROR;
		return DB_OK;
	}
	
	
	/**
    Name             : Valid
    Function         : Process the Class Validate
    Parameter        : CMData
    								 : ST_ID
    Return           : boolean;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 2001-03-23 11:40
    */
    
    public int Delete(CMData data,String ST_ID){
		this.ST_Recordnum = ST_ID;
		return Delete(data);
	}
	
	
	/**
    Name             : Valid
    Function         : Process the Class Validate
    Parameter        : null
    Return           : boolean      success return CHECK_PASS, failed return false;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 11:40
    */
    
	public boolean Valid(){
		return CHECK_PASS;
	}
	
	/**
    Name             : getSelfDetail
    Function         : get the detail information of self
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 11:40
    */
	
	public int getSelfDetail(CMData data){
	//	String ST_SQLOrder="select SN,LOST_NUM,LOST_DESC,PERS_USERNAME,IF_DELETE"+
	//		" FROM LOST_REC WHERE SN='"+ST_Recordnum+"'";
		String ST_SQLOrder="select SN, LOST_NUM,LOST_DESC,LOST_REC.PERS_USERNAME,PERS_NAME,LOST_REC.IF_DELETE,ACCOUNT_DATE,LOST_DATE"+
				" FROM LOST_REC,EMPLOYEE where LOST_REC.PERS_USERNAME=EMPLOYEE.PERS_USERNAME and SN="+CM_setSQLString(this.ST_Recordnum);
				CM_Log(ST_SQLOrder);
		try{
			ResultSet resSet=data.DBSelect(ST_SQLOrder);
							if(resSet == null){
					return CM_DATANOTFOUND;
				}
				else{
					while(resSet.next()){
					  CM_Log("select self ok!");
						//this.ST_Recordnum=resSet.getString("SN");
						
						this.L_Quantity=new Long(resSet.getString("LOST_NUM"));
						this.ST_Remarks=resSet.getString("LOST_DESC");				
						this.ST_Username=resSet.getString("PERS_USERNAME");
						this.ST_PersName=resSet.getString("PERS_NAME");						
						this.B_Ifdelete=new Integer(resSet.getString("IF_DELETE"));
						this.ST_AccountDate=resSet.getString("ACCOUNT_DATE");
						this.ST_BillDate=resSet.getString("LOST_DATE");
					}
					return DB_OK;
				}
			}
			catch(SQLException e){
				CM_Log("SQL ERROR!");
				return DB_ERROR;
			}
		}
	/**
    Name             : getSelfDetail
    Function         : get the detail information of self
    Parameter        : ST_ID;   The serial No. of self
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 11:40
    */
	public int getSelfDetail(CMData data,String ST_ID){
		ST_Recordnum=ST_ID;
		return getSelfDetail(data);
		}
	/**
    Name             : getDetDetail
    Function         : get the detail information of self
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 11:40
    */
    
	public int getDetDetail(CMData data){
		IncrDecrBillDetail OBD_Detail ;
		String ST_Sql;
		V_IndepotDetail=new Vector();
		try{
//			ST_Sql = "select SN,LOST_DET_SN,STORE_BATCH_CODE,MODEL_CODE,GOODS_SN,LOST_GOODS_SUM,LOST_DET_DESC FROM LOST_DET"+
//							  " WHERE SN="+CM_setSQLString(ST_Recordnum);
			ST_Sql = "select SN,LOST_DET_SN,STORE_BATCH_CODE,LOST_DET.MODEL_CODE,"+
			         "MODEL_NAME,MODEL.MODEL_UNIT,GOODS_SN,LOST_GOODS_SUM,LOST_DET_DESC," +
			         "MODEL_TYPE,MODEL_OUT_CODE "+
			         "FROM LOST_DET,MODEL "+
							 "WHERE LOST_DET.MODEL_CODE=MODEL.MODEL_CODE AND SN="+CM_setSQLString(ST_Recordnum);
							  CM_Log(ST_Sql);
			ResultSet RS_Detail = data.DBSelect(ST_Sql);
			while(RS_Detail.next()){
				CM_Log("RS_Detail:while Begin");
				OBD_Detail = new IncrDecrBillDetail();
				OBD_Detail.setRecordnum( RS_Detail.getString("SN"));
				OBD_Detail.setProductid( new Integer(RS_Detail.getString("LOST_DET_SN")));
				OBD_Detail.setBatchcode( RS_Detail.getString("STORE_BATCH_CODE"));
				OBD_Detail.setProductcode( RS_Detail.getString("MODEL_CODE"));
				OBD_Detail.setModelName( RS_Detail.getString("MODEL_NAME"));
				OBD_Detail.setModelUnit( RS_Detail.getString("MODEL_UNIT"));
				OBD_Detail.setGoodsn( RS_Detail.getString("GOODS_SN"));
				OBD_Detail.setQuantity( new Long(RS_Detail.getString("LOST_GOODS_SUM")));
				OBD_Detail.setRemarks( RS_Detail.getString("LOST_DET_DESC"));	
        OBD_Detail.setModelType( RS_Detail.getString("MODEL_TYPE"));	
        CM_Log("ModelType:"+RS_Detail.getString("MODEL_TYPE"));
        if (RS_Detail.getString("MODEL_TYPE").equals(CM_ST_COMTYPE1)){
        	  CM_Log("GOODS_SN:"+RS_Detail.getString("GOODS_SN"));
        	  OBD_Detail.setBarCode(RS_Detail.getString("GOODS_SN"));
        	  CM_Log("BarCode:"+OBD_Detail.getBarCode());	
        }
        if (RS_Detail.getString("MODEL_TYPE").equals(CM_ST_COMTYPE2)){
        	  OBD_Detail.setBarCode( RS_Detail.getString("STORE_BATCH_CODE"));
        }        	
        if (RS_Detail.getString("MODEL_TYPE").equals(CM_ST_COMTYPE3)){
        	  OBD_Detail.setBarCode( RS_Detail.getString("MODEL_OUT_CODE"));
        }
      	CM_Log("BarCode:"+OBD_Detail.getBarCode());					
				CM_Log("V_IndepotDetail:Begin");
				V_IndepotDetail.addElement(OBD_Detail);
			}
		}
		catch(SQLException e){
			CM_Log("SQL Execute Error!"+e);
			return DB_ERROR;
		}
		return DB_OK;
	}
	
	
	/**
    Name             : getDetDetail
    Function         : get the detail information of self
    Parameter        : ST_ID;   The serial No. of self
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 11:40
    */
	public int getDetDetail(CMData data,String ST_ID){
		ST_Recordnum=ST_ID;
		return getDetDetail(data);
	}
	
	/**
    Name             : GetAllDetail
    Function         : get the detail infomation of SendBack
    Parameter        : null
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 11:40
    */
	public int getAllDetail(CMData data){
		String ST_SQLOrder="select SN,LOST_NUM,LOST_DESC,LOST_REC.PERS_USERNAME,EMPLOYEE.PERS_NAME,LOST_REC.IF_DELETE,LOST_REC.STOR_ID,ACCOUNT_DATE,LOST_DATE"+
				" FROM LOST_REC,EMPLOYEE WHERE LOST_REC.PERS_USERNAME=EMPLOYEE.PERS_USERNAME and SN='"+ST_Recordnum+"'";
				CM_Log(ST_SQLOrder);
		String s;
		try{
			ResultSet resSet;
			resSet=data.DBSelect(ST_SQLOrder);
				if(resSet == null){
					return CM_DATANOTFOUND;
				}
				else{
				while(resSet.next()){
					CM_Log("while:");
					this.ST_Recordnum=resSet.getString("SN");				
					s = resSet.getString("LOST_NUM");
					this.L_Quantity=((s != null) ? new Long(s) : null);
					this.ST_Remarks=resSet.getString("LOST_DESC");
					this.ST_Username=resSet.getString("PERS_USERNAME");
					this.ST_PersName=resSet.getString("PERS_NAME");
					this.B_Ifdelete=new Integer(resSet.getString("IF_DELETE"));
					this.ST_Shopid=resSet.getString("STOR_ID");
					this.ST_AccountDate=resSet.getString("ACCOUNT_DATE");
					this.ST_BillDate=resSet.getString("LOST_DATE");
					CM_Log("getDetDetail:Begin");
					getDetDetail(data);
					}
					return DB_OK;
				}
			}
			catch(SQLException e){
				CM_Log("SQL ERROR!");
				return DB_ERROR;
			}
	}
	
	
	/**
    Name             : getAllDetail
    Function         : get the detail information of self
    Parameter        : CMData
    								 : ST_ID
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 11:40
    */
    
    public int getAllDetail(CMData data,String ST_ID){
		ST_Recordnum=ST_ID;
		return getAllDetail(data);
		
	}
}