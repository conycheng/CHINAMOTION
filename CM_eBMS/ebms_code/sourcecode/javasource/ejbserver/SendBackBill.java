/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                            */
/*      Class Name      : SendBackBill.class  			                        	               */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a SendBackBill class extends from BillObj								     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     */
/*                       Insert(CMData data)																				         */
/*                       Update(CMData data)					 															         */
/*                       Delete(CMData data)																				         */
/*                       Delete(CMData data,String ST_ID)														         */
/*                       Valid()																										         */
/*                       getSelfDetail(CMData data)									      					         */
/*                       getSelfDetail(CMData data,String ST_ID)										         */
/*                       getSendBackDetail(CMData data)									   					         */
/*                       getSendBackDetail(CMData data,String ST_ID)								         */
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
import  cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmcbusobj.billdetail.*;
import cm.*;
import java.util.*;
import java.sql.*;

public class SendBackBill extends BillObj{
	
	private String	ST_Billid;	    //退厂单编号
	private String	ST_Shopid;	    //营业点编号
	private String	ST_ShopName;    //营业点名称
	private	String	ST_Orderid;	    //采购定单号
	private String	ST_Supplyid;	  //供应商编号；
	private String	ST_SupplyName;	//供应商名称；
	private String	ST_Maker;	      //制表人
	private String	ST_MakerName;   //制表人姓名
	private String	ST_Remark;	    //备注信息原因
	private Integer I_Delete;	      //是否删除标志

	private Vector	V_SendBacKDetail = new Vector();//	退厂单明细
	
	private String	ST_Productid;	//商品品类码/批次码
	private String	ST_Type;	//商品类型
	private String	ST_Unit;	//单位
	private String	ST_Back;	//退厂时间
	private String	ST_Reason;	//退厂原因
	private Long 	L_Quantity;	//商品数量

	
	//set and get ST_Billid method
	public void setBillid(String Billid){
		ST_Billid=Billid;
	}
	public String getBillid(){
		return ST_Billid;
	}


	//set and get ST_Shopid method
	public void setShopid(String Shopid){
		ST_Shopid=Shopid;
	}
	public String getShopid(){
		return ST_Shopid;
	}

	//set and get ST_ShopName method
	public void setShopName(String ShopName){
		ST_ShopName=ShopName;
	}
	public String getShopName(){
		return ST_ShopName;
	}
	
	//set and get ST_Orderid method
	public void setOrderid(String Orderid){
		ST_Orderid=Orderid;
	}
	public String getOrderid(){
		return ST_Orderid;
	}
	
	
	//set and get ST_SupplyName method
	public void setSupplyName(String SupplyName){
		ST_SupplyName=SupplyName;
	}
	public String getSupplyName(){
		return ST_SupplyName	;
	}
		
	//set and get ST_Supplyid method
	public void setSupplyid(String Supplyid){
		ST_Supplyid=Supplyid;
	}
	public String getSupplyid(){
		return ST_Supplyid	;
	}
	
	//set and get ST_Productid method	
	public void setProductid(String Productid){
		ST_Productid=Productid;
	}
	
	
	public String getProductid(){
		return ST_Productid;
	}
	
	
	
	////set and get ST_Type method
	public void setType(String Type){
		ST_Type=Type;
	}
	
	
	public String getType(){
		return ST_Type;
	}
	
	
	
	
	//set and get ST_Unit method
	public void setUnit(String Unit){
		ST_Unit=Unit;
	}
	
	
	public String getUnit(){
		return ST_Unit;
	}
	

	
	//set and get ST_Maker method
	public void setMaker(String Maker){
		ST_Maker=Maker;
	}
	public String getMaker(){
		return ST_Maker;
	}

	//set and get ST_MakerName method
	public void setMakerName(String MakerName){
		ST_MakerName=MakerName;
	}
	public String getMakerName(){
		return ST_MakerName;
	}
	
	
	//set and get ST_Back method
	public void setBack(String Back){
		ST_Back=Back;
	}
	
	
	public String getBack(){
		return ST_Back;
	}
	
	
	//set and get ST_Reason method
	public void setReason(String Reason){
		ST_Reason=Reason;
	}
	
	
	public String getReason(){
		return ST_Reason;
	}
	
	
	//set and get L_Quantity method
	public void setQuantity(Long Quantity){
		L_Quantity=Quantity;
	}
	
	
	public Long getQuantity(){
		return L_Quantity;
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
	
	
	public Integer getDelete(){
		return I_Delete;
	}
	
	//set and get ST_OrderDetail method
	public void setSendBacKDetail(Vector SendBacKDetail){
		V_SendBacKDetail=SendBacKDetail;
	}
	
	
	public Vector getSendBacKDetail(){
		return V_SendBacKDetail;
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
		SendBackDetail S_Detail=new SendBackDetail();
		String ST_SQLIns="INSERT INTO STORE_RETURN ( RETURN_SN,STOR_ID,STOC_NO,SUPPLY_ID,PERS_USERNAME,RETURN_DESC,IF_DELETE,return_date) VALUES ("+
										CM_setSQLString(this.ST_Billid)+","+	CM_setSQLString(this.ST_Shopid)+","+
										CM_setSQLString(this.ST_Orderid)+","+	CM_setSQLString(this.ST_Supplyid)+","+
										CM_setSQLString(this.ST_Maker)+","+CM_setSQLString(this.ST_Remark)+","+
										CM_setSQLString(this.I_Delete)+",sysdate)";
										CM_Log(ST_SQLIns);
		if(data.DBExecute(ST_SQLIns) == DB_OK){
/*
			for(int i=0; i<V_SendBacKDetail.size();i++){
				S_Detail=(SendBackDetail)V_SendBacKDetail.elementAt(i);
				ST_SQLIns="INSERT INTO STORE_RETURN_DET ( RETURN_SN,GOODS_SN,MODEL_CODE,STORE_BATCH_CODE,STORE_RETURN_SN,RETURN_GOODS_COUNT) VALUES ("+
									CM_setSQLString(S_Detail.getBillid())+","+CM_setSQLString(S_Detail.getGoodsid())+","+CM_setSQLString(S_Detail.getModelCode())+","+
									CM_setSQLString(S_Detail.getBatid())+","+CM_setSQLString(S_Detail.getSerial())+","+CM_setSQLString(S_Detail.getQty())+")";
									CM_Log(ST_SQLIns);
				if(data.DBExecute(ST_SQLIns) == DB_ERROR){
					return DB_ERROR;
				}	
			}
			*/
			CM_Log("Insert OK");
			
		}else{
			return DB_ERROR;
		}
		
		return DB_OK;
	}
	
/**
    Name             : InsertDetail
    Function         : Process the Insert SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int InsertDetail(CMData data){
		SendBackDetail S_Detail=new SendBackDetail();
    String ST_SQLIns="";
		for(int i=0; i<V_SendBacKDetail.size();i++){
			S_Detail=(SendBackDetail)V_SendBacKDetail.elementAt(i);
			ST_SQLIns="INSERT INTO STORE_RETURN_DET ( RETURN_SN,GOODS_SN,MODEL_CODE,STORE_BATCH_CODE,STORE_RETURN_SN,RETURN_GOODS_COUNT) VALUES ("+
								CM_setSQLString(S_Detail.getBillid())+","+CM_setSQLString(S_Detail.getGoodsid())+","+CM_setSQLString(S_Detail.getModelCode())+","+
								CM_setSQLString(S_Detail.getBatid())+","+CM_setSQLString(S_Detail.getSerial())+","+CM_setSQLString(S_Detail.getQty())+")";
								CM_Log(ST_SQLIns);
			if(data.DBExecute(ST_SQLIns) == DB_ERROR){
				return DB_ERROR;
			}	
		}
		
		return DB_OK;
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
		SendBackDetail S_Detail=new SendBackDetail();
		String ST_Sql="UPDATE STORE_RETURN SET "+
									"RETURN_SN="+CM_setSQLString(this.ST_Billid)+","+
									"STOR_ID="+CM_setSQLString(this.ST_Billid)+","+
									"STOC_NO="+CM_setSQLString(this.ST_Orderid)+","+
									"SUPPLY_ID="+CM_setSQLString(this.ST_Supplyid)+","+
									"PERS_USERNAME="+CM_setSQLString(this.ST_Maker)+","+
									"RETURN_DESC="+CM_setSQLString(this.ST_Remark)+","+
									"IF_DELETE="+CM_setSQLString(this.I_Delete)+
									" WHERE RETURN_SN="+CM_setSQLString(this.ST_Billid);
									CM_Log(ST_Sql);
		if(data.DBExecute(ST_Sql) == DB_OK){
			for(int i=0; i<V_SendBacKDetail.size();i++){
				S_Detail=(SendBackDetail)V_SendBacKDetail.elementAt(i);
				ST_Sql="INSERT INTO STORE_RETURN_DET ( RETURN_SN,GOODS_SN,MODEL_CODE,STORE_BATCH_CODE,STORE_RETURN_SN,RETURN_GOODS_COUNT) VALUES ("+
									CM_setSQLString(S_Detail.getBillid())+","+CM_setSQLString(S_Detail.getGoodsid())+","+CM_setSQLString(S_Detail.getModelCode())+","+
									CM_setSQLString(S_Detail.getBatid())+","+CM_setSQLString(S_Detail.getSerial())+","+CM_setSQLString(S_Detail.getQty())+")";
				CM_Log(ST_Sql);
				if(data.DBExecute(ST_Sql) == DB_ERROR){
					return DB_ERROR;
				}	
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
		String ST_Sql="DELETE FROM STORE_RETURN_DET WHERE RETURN_SN="+CM_setSQLString(this.ST_Billid);
		
		CM_Log(ST_Sql);
		if(data.DBExecute(ST_Sql) == DB_OK){
		  ST_Sql="DELETE FROM STORE_RETURN WHERE RETURN_SN="+CM_setSQLString(this.ST_Billid);	
			CM_Log(ST_Sql);
			if(data.DBExecute(ST_Sql) == DB_OK){
				return DB_OK;
			}else{
				return DB_ERROR;
			}
		}else{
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

	/**
    Name             : ChkBillId(CMData data)
    Function         : 检查单号是否存在
    Parameter        : null
    Return           : int      success return CM_OK , failed return DB_ERROR;
    Author           : Wang Yue
    Last Update Date : 2001-4-27 16:00
    */
    
	public int ChkBillId(CMData data){
        //Make SQL String
        int i_Count;
        String ST_Sql="SELECT count(*) ls_count from STORE_RETURN where RETURN_SN = " + CM_setSQLString(this.ST_Billid);
	    	ResultSet   resSet;
	    	CM_Log("ST_Sql:" + ST_Sql); 
	    	try{
		    	resSet = data.DBSelect(ST_Sql);
		    	if(resSet==null){
		    		return DB_ERROR;
		    	} 
		    	if(!resSet.next()){
		    		return DB_ERROR;
		    	}
					i_Count = resSet.getInt("ls_count");
					CM_Log("i_Count:"+i_Count);
					if (i_Count!=CM_OK){
						return  DB_ERROR;
					}
					return CM_OK;
				}
				catch (SQLException e)
				{
					CM_Log("SQLException:" +e);
					return DB_ERROR;
				}        
    
	}
	
	
	
	/**
    Name             : GetSendBackDetail
    Function         : get the detail infomation of SendBack
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : WangYue
    Last Update Date : 2001-4-16 16:00
    */
	public int getSendBackDetail(CMData data){
		CM_Log("begin getSendBackDetail");
		SendBackDetail S_Detail;
		//String ST_Sql="SELECT RETURN_SN,GOODS_SN,MODEL_CODE,STORE_BATCH_CODE,STORE_RETURN_SN,RETURN_GOODS_COUNT FROM STORE_RETURN_DET WHERE RETURN_SN="+CM_setSQLString(this.ST_Billid);
		String ST_Sql="SELECT RETURN_SN,GOODS_SN,"+
		              "STORE_RETURN_DET.MODEL_CODE,MODEL.MODEL_NAME,STORE_BATCH_CODE,"+
		              "STORE_RETURN_SN,RETURN_GOODS_COUNT "+
		              "FROM STORE_RETURN_DET,MODEL "+
		              "WHERE RETURN_SN="+CM_setSQLString(this.ST_Billid)+
		              " AND STORE_RETURN_DET.MODEL_CODE = MODEL.MODEL_CODE";
		              
		CM_Log("getSendBackDetail:"+ST_Sql);
		V_SendBacKDetail = new Vector();
		try{
		  int i_Return;
		  i_Return = getSelfDetail(data);
			CM_Log("getSelfDetail");
			if (i_Return == DB_ERROR){
				CM_Log("begin getSelfDetail Error:"+DB_ERROR);
			 	return DB_ERROR;
			}else{
			  CM_Log("begin1");
			  ResultSet resSet;
				resSet=data.DBSelect(ST_Sql);
		
				if(resSet == null ){
					CM_Log("begin2");
					return DB_ERROR;
				}else{
					while(resSet.next()){
						CM_Log("while begin5");
						S_Detail=new SendBackDetail();
						
						S_Detail.setBillid(resSet.getString("RETURN_SN"));
						CM_Log("getBillid:"+S_Detail.getBillid());
						S_Detail.setGoodsid(resSet.getString("GOODS_SN"));
						CM_Log("getGoodsid:"+S_Detail.getGoodsid());
						S_Detail.setModelCode(resSet.getString("MODEL_CODE"));
						CM_Log("getModelCode:"+S_Detail.getModelCode());
						S_Detail.setModelName(resSet.getString("MODEL_NAME"));
						CM_Log("getModelName:"+S_Detail.getModelName());
						S_Detail.setBatid(resSet.getString("STORE_BATCH_CODE"));
						CM_Log("getBatid:"+S_Detail.getBatid());
						S_Detail.setQty(new Long(resSet.getString("RETURN_GOODS_COUNT")));
						CM_Log("getQty:"+S_Detail.getQty());
						S_Detail.setSerial(new Integer (resSet.getString("STORE_RETURN_SN")));
						CM_Log("getSerial:"+S_Detail.getSerial());
						
						V_SendBacKDetail.addElement(S_Detail);
						CM_Log("add Vector OK");
					}
				  CM_Log("begin3 else end");
				}
				CM_Log("begin1 end");
			}	
			CM_Log("end:"+DB_OK);
		}catch(SQLException e){
			CM_Log("begin catch");
			return DB_ERROR;
		}		 
		return DB_OK;
	}  
	   
	   
	   
	/**
    Name             : GetSendBackDetail
    Function         : get the detail infomation of SendBack
    Parameter        : CMData
    									 ST_ID
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int getSendBackDetail(CMData data,String ST_ID){
		this.ST_Billid=ST_ID;
		return getSendBackDetail(data);
	}
	/**
    Name             : getSelfDetail
    Function         : get the detail information of self
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int getSelfDetail(CMData data){
		//String ST_Sql="SELECT RETURN_SN,STOR_ID,STOC_NO,SUPPLY_ID,PERS_USERNAME,RETURN_DESC,IF_DELETE FROM STORE_RETURN WHERE RETURN_SN="+CM_setSQLString(this.ST_Billid);
		//String ST_Sql="SELECT * FROM STORE_RETURN WHERE RETURN_SN="+CM_setSQLString(this.ST_Billid);
		String ST_Sql="SELECT RETURN_SN,STOR_ID,STOC_NO,"+
		              "STORE_RETURN.SUPPLY_ID,SUPPLIER.SUPPLY_NAME,"+
		              "PERS_USERNAME,RETURN_DESC,STORE_RETURN.IF_DELETE "+
		              //Michael one line below
		         			",TO_CHAR(RETURN_DATE,'YYYY-MM-DD') BACKDATE " +
		              "FROM STORE_RETURN,SUPPLIER "+
		              "WHERE RETURN_SN = "+CM_setSQLString(this.ST_Billid)+
		              " and STORE_RETURN.SUPPLY_ID=SUPPLIER.SUPPLY_ID";
		
		CM_Log(ST_Sql);
		try{
		  CM_Log("GetSelfDetail Try Begin");
			ResultSet resSet=data.DBSelect(ST_Sql);
			if(resSet == null ){
				CM_Log("DBSelect Null:"+DB_ERROR);
				return DB_ERROR;
			}else{
			  CM_Log("else:");
				while(resSet.next()){
					CM_Log("getSelfDetail while:");
					
					this.ST_Billid=resSet.getString("RETURN_SN");
               CM_Log("ST_Billid:"+this.ST_Billid);
					this.ST_Shopid=resSet.getString("STOR_ID");
					     CM_Log("ST_Shopid:"+this.ST_Shopid);
					this.ST_Orderid=resSet.getString("STOC_NO");
					     CM_Log("ST_Orderid:"+this.ST_Orderid);				     
					this.ST_Supplyid=resSet.getString("SUPPLY_ID");
					     CM_Log("ST_Supplyid:"+this.ST_Supplyid);
					this.ST_SupplyName=resSet.getString("SUPPLY_NAME");
					     CM_Log("ST_SupplyName:"+this.ST_SupplyName);
					this.ST_Maker=resSet.getString("PERS_USERNAME");
					     CM_Log("ST_Maker:"+this.ST_Maker);
					this.ST_Remark=resSet.getString("RETURN_DESC");
					     CM_Log("ST_Remark:"+this.ST_Remark);
					this.I_Delete=new Integer(resSet.getString("IF_DELETE"));
					     CM_Log("I_Delete:OK");
					//Michael below one line
				  this.setBack(resSet.getString("BACKDATE"));
				}
				CM_Log("getSelfDetail:OK");
				return DB_OK;
			}
		}catch(SQLException e){
			CM_Log("SQLException:"+e);
			return DB_ERROR;
		}	
	}
	
	
	/**
    Name             : getSelfDetail
    Function         : get the detail information of self
    Parameter        : CMData
    									 ST_ID
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int getSelfDetail(CMData data,String ST_ID){
		this.ST_Billid=ST_ID;
		return getSelfDetail(data);
	}
	
	/**
    Name             : Update_Delete<br>
    Function         : 作废退厂单<br>
    Parameter        : CMData<br>
    Return           : int;      success return DB_OK, failed return others;<br>
    Author           : Wang Yue<br>
    Last Update Date : 20001-04-05 16:00<br>
    */
	public int Update_Delete(CMData data){
		//SendBackDetail S_Detail=new SendBackDetail();
		String ST_Sql="UPDATE STORE_RETURN SET "+
									"IF_DELETE="+CM_setSQLString(this.I_Delete)+
									" WHERE RETURN_SN="+CM_setSQLString(this.ST_Billid);
									CM_Log(ST_Sql);
		if(data.DBExecute(ST_Sql) == DB_OK)	return DB_OK;
		
		return DB_ERROR;
	}	
	
}
