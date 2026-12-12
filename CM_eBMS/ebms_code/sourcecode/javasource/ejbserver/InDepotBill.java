/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : IndepotBill.class  			                   		                     */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a IndepotBill class extends from BillObj								     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     */
/*                       Insert(CMData data)																				         */
/*                       Update(CMData data)					 															         */
/*                       Delete(CMData data)																				         */
/*                       Delete(CMData data,String ST_ID)														         */
/*                       Valid()																										         */
/*                       getDepotDetail(CMData data)																         */
/*                       getDepotDetail(CMData data,String ST_ID)										         */
/*                       getSelfDetail(CMData data)									      					         */
/*                       getSelfDetail(CMData data,String ST_ID)										         */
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
import	cm.ebms.cmc.cmcbusobj.billdetail.*;
import	cm.ebms.cmc.cmcbusobj.commodity.*;
import  cm.ebms.cmc.cmcbusobj.*;
import cm.*;
import java.lang.*;
import java.util.*;
import java.sql.*;

public class InDepotBill extends BillObj{
	
	private String	ST_InId;	//入库单编号
	private String	ST_DepotId;//营业点仓库编号
	private String	ST_StorName; //营业点仓库名称
	private String	ST_OrderId;	//采购单号
	private String	ST_InTime;	//入库时间
	private Long		L_Quantity;	//商品总数
	private Integer	I_Valid;//是否有效
	private Float		F_Payment;	//商品总金额
	private String	ST_Remark;	//备注
	private Integer	I_Printed;	//是否打印
	private String	ST_Person;	//制单人ID
	private String	ST_PersName; //制单人姓名
	private String	ST_ArriveTime;//到货时间
	private	String	ST_Type;	//入库类型
	private Integer	I_Delete;	//删除标志
	
	private String	ST_SupplyId;	//供应商编号
	private String	ST_SupplyName; //供应商名称
	private String	ST_ModelType; //品类

	
	public Vector	V_InDepotDetail,V_InDepotDetail_Detail;	//入库明细

  public void setModelType(String ModelType)
  {
  	this.ST_ModelType = ModelType;
  }
	
	public String getModelType()
	{
		return this.ST_ModelType;
	} 
//	private String 	ST_StoreID;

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
	
	//set and get ST_InId method
	public void setInId(String InId){
		ST_InId=InId;
	}
	
	
	public String getInId(){
		return ST_InId;
	}

	//set and get ST_DepotId method	
	public void setDepotId(String DepotId){
		ST_DepotId=DepotId;
	}
	public String getDepotId(){
		return ST_DepotId;
	}
	
	public void setStorName(String StorName){
		ST_StorName=StorName;
	}
	public String getStorName(){
		return ST_StorName;
	}
	
	
	////set and get ST_InTime method
	public void setInTime(String InTime){
		ST_InTime=InTime;
	}
	public String getInTime(){
		return ST_InTime;
	}
	
	
	
		//set and get ST_OrderId method
	public void setOrderId(String OrderId){
		ST_OrderId=OrderId;
	}
	
	
	public String getOrderId(){
		return ST_OrderId;
	}
	
	
	
			//set and get ST_Quantity method
	public void setQuantity(Long Quantity){
		L_Quantity=Quantity;
	}
	
	
	public Long getQuantity(){
		return L_Quantity;
	}
	
	
	
	//set and get I_Valid method
	public void setValid(Integer Valid){
		I_Valid=Valid;
	}
	
	
	public Integer getValid(){
		return I_Valid;
	}
	
	
			//set and get ST_Payment method
	public void setPayment(Float Payment){
		F_Payment=Payment;
	}
	
	
	public Float getPayment(){
		return F_Payment;
	}
	
	
	//set and get I_Printed method
	public void setPrinted(Integer Printed){
		I_Printed=Printed;
	}
	
	
	public Integer getPrinted(){
		return I_Printed;
	}
	
	
	//set and get ST_Remark method
	public void setRemark(String Remark){
		ST_Remark=Remark;
	}
	
	
	public String getRemark(){
		return ST_Remark;
	}	
	
	
	//set and get ST_ArriveTime method
	public void setArriveTime(String ArriveTime){
		ST_ArriveTime=ArriveTime;
	}
	
	
	public String getArriveTime(){
		return ST_ArriveTime;
	}	
	
	//set and get ST_Type method
	public void setType(String Type){
		ST_Type=Type;
	}
	
	
	public String getType(){
		return ST_Type;
	}
	
	
	//set and get ST_Delete method
	public void setDelete(Integer Delete){
		I_Delete=Delete;
	}
	
	
	public Integer getDelete(){
		return I_Delete;
	}	
		
		
		//set and get ST_Person method
	public void setPerson(String Person){
		ST_Person=Person;
	}
	public String getPerson(){
		return ST_Person;
	}
	
	public void setPersName(String PersName){
		ST_PersName=PersName;
	}
	public String getPersName(){
		return ST_PersName;
	}
	
	

	//set and get V_InDepotDetail method
	public void setInDepotDetail( Vector indepotdetail){
		V_InDepotDetail=indepotdetail;
	}
	
	
	public Vector getInDepotDetail(){
		return V_InDepotDetail;
	}
	
	//set and get V_InDepotDetail_Detail method
	public void setInDepotDetail_Detail( Vector indepotdetail_detail){
		V_InDepotDetail_Detail=indepotdetail_detail;
	}
	
	
	public Vector getInDepotDetail_Detail(){
		return V_InDepotDetail_Detail;
	}
	
/**
    Name             : Insert
    Function         : Process the Insert SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
  public int Insert(CMData data ,String ST_InputStoreID)
  {
  	this.ST_DepotId = ST_InputStoreID;
  	return this.Insert(data);
  }
  
	public int Insert(CMData data){	
		CM_Log("Begin insert:");
		//在入库输入的时候，先进行入库单的数据进行插入数据库的操作；
		String ST_SQL="Insert into STORE_IN_REC  (STOR_REC_NO,STOR_ID,STOC_NO,STOR_REC_TIME,STOR_REC_COUNT,STOR_REC_IFVALID,"+
												"STOR_REC_AMOUNT,STOR_REC_MARK,STOR_REC_IF_PRINT,PERS_USERNAME,STOR_IN_TIME,STOR_REC_TYPE,IF_DELETE) ";
		String ST_VALUE=" values (";
		String ST_SQLIns="";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_InId)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_DepotId)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_OrderId)+",";	
		ST_VALUE=ST_VALUE+"sysdate"+",";
//		ST_VALUE=ST_VALUE+CM_setSQLStringDate(this.ST_InTime)+",";
//		ST_VALUE=ST_VALUE+"trunc(sysdate) - " + i_InTime+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.L_Quantity)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.I_Valid)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.F_Payment)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Remark)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.I_Printed)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Person)+",";
		ST_VALUE=ST_VALUE+CM_setSQLStringDate(this.ST_ArriveTime)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Type)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.I_Delete)+")";
		//CM_Log(ST_SQL);
		InDepotBillDetail IDB_Detail=new InDepotBillDetail();
		CommOne			 CO_One=new CommOne();
		ST_SQL=ST_SQL+ST_VALUE;
		CM_Log(ST_SQL);
		if (data.DBExecute(ST_SQL) == DB_OK){
			CM_Log("into 1");
			CM_Log("Vector size:"+V_InDepotDetail.size());
			for(int i=0;i<V_InDepotDetail.size();i++){
				IDB_Detail=(InDepotBillDetail)V_InDepotDetail.elementAt(i);
				IDB_Detail.ST_StoreID = this.ST_DepotId;
				IDB_Detail.setInTime(this.ST_InTime);
				int i_result = IDB_Detail.Insert(data);
				if (i_result!= DB_OK ){
					return i_result;
				}
			}
			
		}else{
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
    Last Update Date : 20001-3-16 16:00
    */
	public int Update(CMData data,String ST_InputStoreID){
		this.ST_DepotId = ST_InputStoreID;
		return Update(data);
	}
	public int Update(CMData data){
		//更新入库单数据；
		String ST_SQL="Update STORE_IN_REC set "+
		"STOR_REC_NO="+							CM_setSQLString(this.ST_InId)+","+
		"STOR_ID="+									CM_setSQLString(this.ST_DepotId)+","+
		"STOC_NO="+									CM_setSQLString(this.ST_OrderId)+","+
		"STOR_REC_TIME="+						CM_setSQLStringDate(this.ST_InTime)+","+
		"STOR_REC_COUNT="+					CM_setSQLString(this.L_Quantity)+","+
		"STOR_REC_IFVALID="+				CM_setSQLString(this.I_Valid)+","+
		"STOR_REC_AMOUNT="+					CM_setSQLString(this.F_Payment)+","+
		"STOR_REC_MARK="+						CM_setSQLString(this.ST_Remark)+","+
		"STOR_REC_IF_PRINT="+				CM_setSQLString(this.I_Printed)+","+
		"STOR_IN_TIME="+						CM_setSQLStringDate(this.ST_ArriveTime)+","+
		"PERS_USERNAME="+						CM_setSQLString(this.ST_Person)+
		" WHERE STOC_NO="+					CM_setSQLString(this.ST_InId);
		CM_Log(ST_SQL);
		//把明细和一类商品
		String ST_Detail="DELETE FROM GOODS_FIRST WHERE STOR_REC_NO='"+this.ST_InId+"'";
		CM_Log(ST_Detail);
		String ST_SQLDel="DELETE FROM STORE_IN_DETAIL WHERE STOR_REC_NO='"+this.ST_InId+"'";
		CM_Log(ST_SQLDel);
		String ST_SQLIns="";
		InDepotBillDetail IDB_Detail=new InDepotBillDetail();
		CommOne			 CO_One=new CommOne();
		CM_Log("ASD");
		if (data.DBExecute(ST_SQL) == DB_OK){
			CM_Log("into 1");
			CM_Log("Vector size:"+V_InDepotDetail.size());
			for(int i=0;i<V_InDepotDetail.size();i++){
				CM_Log("the serial :"+i);
				IDB_Detail=(InDepotBillDetail)V_InDepotDetail.elementAt(i);
				IDB_Detail.ST_StoreID = this.ST_DepotId;
				if (IDB_Detail.Update(data) == DB_ERROR ){
					return DB_ERROR;
				}
			}
			
		}else{
			return DB_ERROR;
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
		String ST_SqlDel="UPDATE STORE_IN_REC SET IF_DELETE="+CM_setSQLString(this.I_Delete)+" WHERE STOR_REC_NO="+CM_setSQLString(this.ST_InId);
		CM_Log(ST_SqlDel);
		if(data.DBExecute(ST_SqlDel) == DB_OK){
				return DB_OK;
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
    	  this.ST_InId = ST_ID;
		return DB_OK;
	}
	
	/**
    Name             : ChkBillId(CMData data)
    Function         : 检查单号是否存在
    Parameter        : null
    Return           : int      存在 return CM_OK , failed return DB_ERROR;
    Author           : Wang Yue
    Last Update Date : 2001-4-29 16:00
    */
    
	public int ChkBillId(CMData data){
        //Make SQL String
        int i_Count;
        String ST_Sql="SELECT count(*) ls_count from STORE_IN_REC where STOR_REC_NO = " + CM_setSQLString(this.ST_InId);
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
    Name             : getDepotDetail
    Function         : Process the Class Validate
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int getDepotDetail(CMData data){
		String  ST_SelectSql="";
		InDepotBillDetail IDD_Detail;
		CommOne			 CO_One;
		String 			 s;
		int i_result;
		this.V_InDepotDetail =new Vector();
		this.V_InDepotDetail_Detail = new Vector();
		try{
			if (getSelfDetail(data) == DB_OK){
				/*
				ST_SelectSql="SELECT STORE_BATCH_CODE,STOR_REC_NO,MODEL_CODE,STORE_BATCH_VALIDDATE,STORE_IN_DET_COUNT,STORE_IN_DET_PRICE,"+
										 "STORE_ACCOUNT_DATE,STORE_FOOT_PRICE"+ 
										 " FROM STORE_IN_DETAIL  WHERE STOR_REC_NO='"+this.ST_InId+"'";
				*/
        ST_SelectSql="SELECT STORE_BATCH_CODE,STOR_REC_NO,"+
                     "STORE_IN_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,"+
                     "STORE_BATCH_VALIDDATE,STORE_IN_DET_COUNT,"+
                     "STORE_IN_DET_PRICE,STORE_ACCOUNT_DATE,STORE_FOOT_PRICE,"+
                     "MODEL.MODEL_UNIT,MODEL.MODEL_TYPE,STORE_IN_DETAIL.STOR_REC_MARK " +
                     "FROM STORE_IN_DETAIL ,MODEL "+
                     "WHERE STORE_IN_DETAIL.MODEL_CODE = MODEL.MODEL_CODE "+
                     "AND STOR_REC_NO=" + CM_setSQLString(this.ST_InId);			
				
				CM_Log(ST_SelectSql);
				ResultSet resSet=data.DBSelect(ST_SelectSql);
				ResultSet resSetold;
				//CM_Log(ST_SelectSql);
				CM_Log("ddddddddddddddd!");
				if(resSet == null){
					CM_Log("ASDF");
					return CM_DATANOTFOUND;
				}else{
				CM_Log("CCCCCCCCCCCC");
					while(resSet.next()){
						CM_Log("this is ok");
						IDD_Detail=new InDepotBillDetail();
						IDD_Detail.setBatId(resSet.getString("STORE_BATCH_CODE"));
						CM_Log("aa"+2);
						IDD_Detail.setInId(resSet.getString("STOR_REC_NO"));
						CM_Log("aa"+3);
						IDD_Detail.setModelCode(resSet.getString("MODEL_CODE"));
						IDD_Detail.setModelName(resSet.getString("MODEL_NAME"));
						IDD_Detail.setModelUnit(resSet.getString("MODEL_UNIT"));
						IDD_Detail.setModelType(resSet.getString("MODEL_TYPE"));
						IDD_Detail.setRecMark(resSet.getString("STOR_REC_MARK"));
						CM_Log("aa"+4);
						IDD_Detail.setValidDate(resSet.getString("STORE_BATCH_VALIDDATE"));
						
						CM_Log("aa"+5);
						s = resSet.getString("STORE_IN_DET_COUNT");
						IDD_Detail.setQty((s != null) ? new Long(s) : null);
						CM_Log("aa"+6);
						s = resSet.getString("STORE_IN_DET_PRICE");
						IDD_Detail.setSinPrice((s != null) ? new Double(s) : null);
						CM_Log("aa"+7);
						IDD_Detail.setAccountDate(resSet.getString("STORE_ACCOUNT_DATE"));
						CM_Log("aa"+8);
						s = resSet.getString("STORE_FOOT_PRICE");
						IDD_Detail.setSettlePrice((s != null) ? new Double(s) : null);
						CM_Log("aa"+9);

      
/*Qyy's Source Code
						if(IDD_Detail.getAllDetail(data,ST_InId) == DB_OK){
							//if (resSet.next()) CM_Log("yES!neXT");
							V_InDepotDetail.addElement(IDD_Detail);
							CM_Log("inside");
						}
						else
						{
							CM_Log("Just Retn");
							return DB_ERROR;
						}
End of Qyy's Source Code*/
//Begin of Leon's Code						
					 
						this.V_InDepotDetail.addElement(IDD_Detail);

					}//End While
					
					
				}
					
			}else
				return CM_ERROR;
	
		}
		catch(SQLException e)
		{
			return DB_ERROR;
		}

		for( int i=0 ;i < V_InDepotDetail.size(); i++)
		{
			IDD_Detail = new InDepotBillDetail();
			IDD_Detail = (InDepotBillDetail)V_InDepotDetail.elementAt(i);
		
		    if (IDD_Detail.getPlanQty(data) == DB_OK){
		       CM_Log("getPlanQty OK:" +IDD_Detail.getInQty()); 
		    }   	
		    else
		    {	
		    	 return DB_ERROR;
		    }	 
		}    
		for( int i=0 ;i < V_InDepotDetail.size(); i++)
		{
			IDD_Detail = new InDepotBillDetail();
			IDD_Detail = (InDepotBillDetail)V_InDepotDetail.elementAt(i);
			i_result = IDD_Detail.getAllDetail(data,ST_InId);
			if(i_result != CM_OK)
					return i_result;
		}

		return DB_OK;
	}
		
	/**
    Name             : getDepotDetail
    Function         : Process the Class Validate
    Parameter        : CMData
    									 ST_ID
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	/*public int getDepotDetail(CMData data,String ST_ID){
		this.ST_InId=ST_ID;
		if(getDepotDetail(data) == DB_OK){
		 	return DB_OK;
		}else{
			return DB_ERROR;
		}
		
	}
	*/
	
	/**
    Name             : getSelfDetail
    Function         : Process the Class Validate
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int getSelfDetail(CMData data){
/*
		String ST_SelectSql="SELECT STOR_REC_NO,STOR_ID,STOC_NO,STOR_REC_TIME,STOR_REC_COUNT,STOR_REC_IFVALID,"+
												"STOR_REC_AMOUNT,STOR_REC_MARK,STOR_REC_IF_PRINT,PERS_USERNAME,STOR_IN_TIME,STOR_REC_TYPE,IF_DELETE FROM STORE_IN_REC "+
												"WHERE STOR_REC_NO='"+this.ST_InId+"'";
*/
    String ST_SelectSql="SELECT STOR_REC_NO,STORE_IN_REC.STOR_ID,STORE.STOR_NAME,"+
                        "STOC_NO,STOR_REC_TIME,STOR_REC_COUNT,STOR_REC_IFVALID,"+
                        "STOR_REC_AMOUNT,STOR_REC_MARK,STOR_REC_IF_PRINT,"+
                        "STORE_IN_REC.PERS_USERNAME,STOR_IN_TIME,STOR_REC_TYPE,"+
                        "STORE_IN_REC.IF_DELETE,PERS_NAME "+
                        "FROM STORE_IN_REC,STORE,EMPLOYEE "+
                        "WHERE STORE_IN_REC.STOR_ID = STORE.STOR_ID "+
                        "AND STORE_IN_REC.PERS_USERNAME = EMPLOYEE.PERS_USERNAME "+
		                    "AND STOR_REC_NO="+CM_setSQLString(this.ST_InId) +
		                    " AND STORE_IN_REC.IF_DELETE <>" + CM_setSQLString(this.I_Delete);
		CM_Log("SelfDetailSQL:" + ST_SelectSql);
		String s;
		try{
			ResultSet resSet=data.DBSelect(ST_SelectSql);
			CM_Log("GetselfDetail");
			if(resSet == null){
				CM_Log("GetselfDetail Error:Null");
				return CM_DATANOTFOUND;
			}
			else{
			  CM_Log("GetselfDetail:while begin");
				while(resSet.next()){
					CM_Log("aaaselecterror!");
					this.ST_InId=resSet.getString("STOR_REC_NO");
					CM_Log("selecterror!1");
					this.ST_DepotId=resSet.getString("STOR_ID");
					CM_Log("营业点代码："+this.ST_DepotId);
					this.ST_StorName=resSet.getString("STOR_NAME");  //仓库名称
					CM_Log("selecterror!2");
					this.ST_OrderId=resSet.getString("STOC_NO");
			 		this.ST_InTime=resSet.getString("STOR_REC_TIME");
			 		CM_Log("selecterror!3");
					this.L_Quantity=(resSet.getString("STOR_REC_COUNT") != null) ? new Long(resSet.getString("STOR_REC_COUNT")) : null;
					CM_Log("selecterror!4");
					//this.I_Valid=new Integer(resSet.getString("STOR_REC_IFVALID"));
					this.I_Valid=(resSet.getString("STOR_REC_IFVALID") != null) ? new Integer(resSet.getString("STOR_REC_IFVALID")) : null;
					CM_Log("selecterror!5");
					//this.F_Payment=new Float(resSet.getString("STOR_REC_AMOUNT"));
					this.F_Payment=(resSet.getString("STOR_REC_AMOUNT") != null) ? new Float(resSet.getString("STOR_REC_AMOUNT")) : null;
					CM_Log("selecterror!6");
					this.ST_Remark=resSet.getString("STOR_REC_MARK");
					CM_Log("selecterror!7:"+this.ST_Remark);
					//this.I_Printed=new Integer(resSet.getString("STOR_REC_IF_PRINT"));
					this.I_Printed=(resSet.getString("STOR_REC_IF_PRINT") != null) ? new Integer(resSet.getString("STOR_REC_IF_PRINT")) : null;
					CM_Log("selecterror!8");
					this.ST_Person=resSet.getString("PERS_USERNAME");
					this.ST_ArriveTime=resSet.getString("STOR_IN_TIME");
					CM_Log("selecterror!9");
					this.ST_Type=resSet.getString("STOR_REC_TYPE");
					CM_Log("selecterror!10");
					//this.I_Delete=new Integer(resSet.getString("IF_DELETE"));
					this.I_Delete=(resSet.getString("IF_DELETE") != null) ? new Integer(resSet.getString("IF_DELETE")) : null;
					this.ST_PersName=resSet.getString("PERS_NAME");
					
				}
				return DB_OK;
			}
		}
		catch(SQLException e){
			CM_Log("DB SELECT ERROR!");
			return DB_ERROR;
		}
		
	}
	
	
		/**
    Name             : getSelfDetail
    Function         : Process the Class Validate
    Parameter        : CMData
    									 ST_ID;
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int getSelfDetail(CMData data,String ST_ID){
		this.ST_InId= ST_ID;
		if (getSelfDetail(data) == DB_OK){
			return DB_OK;
		}
		else{
			return DB_ERROR;
		}
		
	}
	

	
}
