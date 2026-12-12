/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                                                                        */
/*      Class Name      : ExchangeBill.class  			                               	         				  */
/*      Parent Class    : BillObj	                                                           								  */
/*      Related Class   :                                                                    									  */
/*      Description     : It is a WholeSaleDetail class extends from BillObj						  */
/*      Fields          : 			                          								                   						  */
/*      Methods         :    																                   					  */
/*                       Insert(CMData data)																				  */
/*                       Update(CMData data)					 															  */
/*                       Delete(CMData data)																				  */
/*                       Delete(CMData data,String ST_ID)														  */
/*                       Valid()																										  */
/*                       getExchangeDetail(CMData data)															  */
/*                       getExchangeDetail(CMData data,String ST_ID)								      */
/*                       getSelfDetail(CMData data)																	  */
/*                       getSelfDetail(CMData data,String ST_ID)										          */
/*      Creator         : Qinjunjun                                                          								  */
/*      Create Date     : 2001-03-16                                                         							  */
/*      Last Update     :  				                                                           							  */
/*      Programming Language    : Java                                                       					  */
/*      compiler        : JDK1.3					          															      */
/*      Version         : 1.0                                                                									  */
/*      Package         : 		                     					                                 						  */
/*      Remarks         :                                                                    									  */
/*                                                                                           											  */
/*      Modification History                                                                 								  */
/*              Programmer    Date      Amendments                                           					  */
/*              																			                                       		  */
/*                                 																						                  */
/*                                																									      */
/*                                																						                  */
/*              .....                                                                        											  */
/*      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.                                     */
/*********************************************************************************************/

package cm.ebms.cmc.cmcbusobj.billobj;
import cm.ebms.cmc.cmcbusobj.billdetail.*;
import  cm.ebms.cmc.cmcbusobj.*;
import cm.*;
import java.util.*;
import java.sql.*;

public class ExchangeBill extends BillObj{
	
	private String	ST_Billid;	//调拨单编号
	private String	ST_Locationin;	//调入地点
	private String	ST_LocationinName;	//调入地点名称
	private String	ST_Locationout;	//调出地点
	private String	ST_LocationoutName;	//调出地点名称
	private String	ST_Productid;	//商品品类码/批次码
	private String	ST_RetialTranSN; //单号
	private String	ST_Type;	//商品类型
	private String	ST_Unit;//单位
	private String	ST_Exchange;	//调拨时间
	private String	ST_Maker;	//制表人
	private String	ST_EnterMaker;	//确认人
	private String	ST_MakerName;	//制表人名称
	private Long	 	L_Quantity;	//商品数量
	private String	ST_Remark;	//备注信息
	private Integer	I_Flag;			//在途标志
	private Integer	I_Delete;	//删除标志
	private Vector	V_ExchangeDetail = new Vector();//交易明细
	private Vector	V_CommOneDisp =new Vector();//前台商品明细显示用
	private String ST_ConfirmDate;//调拨确认时间
	private ExchangeBillDetail E_Detail;	

	//set and get V_CommOneDisp method	
	public void setCommOneDisp(Vector CommOneDisp){
		V_CommOneDisp=CommOneDisp;
	}
	public Vector getCommOneDisp(){
		return V_CommOneDisp;
	}
	public void setRetialTranSN(String RetialTranSN){
		this.ST_RetialTranSN=RetialTranSN;
	}
	public String getRetialTranSN(){
		return ST_RetialTranSN;
	}	
	//set and get ST_Delete method
	public void setDelete(Integer Delete){
		this.I_Delete=Delete;
	}

	public Integer getDelete(){
		return I_Delete;
	}	
	
	//set and get I_Flag method
	public void setFlag(Integer Flag){
		this.I_Flag=Flag;
	}

	public Integer getFlag(){
		return I_Flag;
	}
	
	//set and get ST_Billid method
	public void setBillid(String Billid){
		this.ST_Billid=Billid;
	}
	
	
	public String getBillid(){
		return ST_Billid;
	}

	
	//set and get ST_Productid method	
	public void setProductid(String Productid){
		this.ST_Productid=Productid;
	}
	
	
	public String getProductid(){
		return ST_Productid;
	}
	
	
	
	////set and get ST_Type method
	public void setType(String Type){
		this.ST_Type=Type;
	}
	
	
	public String getType(){
		return ST_Type;
	}
	
	
	
	
	//set and get ST_Unit method
	public void setUnit(String Unit){
		this.ST_Unit=Unit;
	}
	
	
	public String getUnit(){
		return ST_Unit;
	}
	
	//set and get ST_Locationin method
	public void setLocationin(String Locationin){
		this.ST_Locationin=Locationin;
	}
	
	
	public String getLocationin(){
		return ST_Locationin;
	}

	//set and get ST_Locationin method
	public void setLocationinName(String LocationinName){
		this.ST_LocationinName=LocationinName;
	}
	public String getLocationinName(){
		return ST_LocationinName;
	}
		
	//set and get ST_EnterMaker method
	public void setEnterMaker(String EnterMaker){
		this.ST_EnterMaker=EnterMaker;
	}
	public String getEnterMaker(){
		return ST_EnterMaker;
	}

	//set and get ST_Maker method
	public void setMaker(String Maker){
		this.ST_Maker=Maker;
	}
	public String getMaker(){
		return ST_Maker;
	}

	//set and get ST_Maker method
	public void setMakerName(String MakerName){
		this.ST_MakerName=MakerName;
	}
	public String getMakerName(){
		return ST_MakerName;
	}	
	//set and get ST_Locationout method
	public void setLocationout(String Locationout){
		this.ST_Locationout=Locationout;
	}
	public String getLocationout(){
		return ST_Locationout;
	}
	
	//set and get ST_LocationoutName method
	public void setLocationoutName(String LocationoutName){
		this.ST_LocationoutName=LocationoutName;
	}
	public String getLocationoutName(){
		return ST_LocationoutName;
	}
	
	//set and get ST_Exchange method
	public void setExchange(String Exchange){
		this.ST_Exchange=Exchange;
	}
	
	
	public String getExchange(){
		return ST_Exchange;
	}
	
	
	//set and get I_Quantity method
	public void setQuantity(Long Quantity){
		this.L_Quantity=Quantity;
	}
	
	public Long getQuantity(){
		return L_Quantity;
	}
	
	//set and get ST_Remark method
	public void setRemark(String Remark){
		this.ST_Remark=Remark;
	}
	
	
	public String getRemark(){
		return ST_Remark;
	}
	
	
	
	//set and get ST_Productid method	
	public void setConfirmDate(String confirmdate){
		this.ST_ConfirmDate=confirmdate;
	}
	
	
	public String getConfirmDate(){
		return ST_ConfirmDate;
	}
	
	//set and get ST_ExchangeDetail method
	public void setExchangeDetail(Vector ExchangeDetail){
		V_ExchangeDetail=ExchangeDetail;
	}
	
	
	public Vector getExchangeDetail(){
		return V_ExchangeDetail;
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
    Name             : selectSeq<br>
    Function         : 生成调拨单号<br>
    Parameter        : CMData<br>
    Return           : int;    success return DB_OK, failed return others;<br>
    Author           : WangYue<br>
    Last Update Date : 2001-3-30<br>
    */	
    public String selectSeq(CMData data){
    	String ST_Sql;
    	//
    	ST_Sql = "SELECT seq_warehouse.NEXTVAL FROM dual";
    	ResultSet   resSet;
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return null;
	    	if(!resSet.next()){
	    		return null;
	    	}
			this.ST_RetialTranSN = resSet.getString(1).toString();

			// sequence Waiting DBA...
		}
		catch (SQLException e)
		{

			return null;
		}
		return this.ST_RetialTranSN;
	}
				
	/**
    Name             : Insert
    Function         : Process the Insert SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int Insert(CMData data){
		String ST_SQL="Insert into DISTRIBUTE  (DIST_NO,STOR_ID,STO_STOR_ID,DIST_DATE,DIST_DESC,PERS_USERNAME,DIST_ROAD_FLAG,IF_DELETE) ";
		String ST_VALUE=" values (";
		String ST_SQLIns="";
		
		//this.ST_Billid = this.selectSeq(data);
		
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Billid)+",";    
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Locationout)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Locationin)+",";
		ST_VALUE=ST_VALUE+"sysdate"+",";  
		//ST_VALUE=ST_VALUE+CM_setSQLStringDate(this.ST_Exchange)+",";  
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Remark)+",";    
		ST_VALUE=ST_VALUE+CM_setSQLString(this.ST_Maker)+",";  
		ST_VALUE=ST_VALUE+CM_setSQLString(this.I_Flag)+",";
		ST_VALUE=ST_VALUE+CM_setSQLString(this.I_Delete)+")";
		ST_SQL=ST_SQL+ST_VALUE;
		
		CM_Log("InsertSQL:"+ST_SQL);
		if (data.DBExecute(ST_SQL) == DB_OK){
		}
		return DB_OK;
	}
	
	
	/**
    Name             : Update
    Function         : Process the Update SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Wangyue
    Last Update Date : 2001-4-26 16:00
    */
	public int Update(CMData data){
		String						 ST_Sql;
		ST_Sql = "UPDATE distribute SET DIST_ROAD_FLAG=" + this.I_Flag +","+
						"dist_confirm_date = sysdate,"+
		        "dist_desc=dist_desc||'确认人:" +this.ST_EnterMaker+"'"+
		         "  WHERE DIST_NO = " +CM_setSQLString(this.ST_Billid);
		
		CM_Log(ST_Sql);
		if (data.DBExecute(ST_Sql) == DB_OK){
		}
		return DB_OK;
		
	}
	
	/**
    Name             : UpdateSelf
    Function         : Process the Update SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Wangyue
    Last Update Date : 2001-4-26 16:00
    */
	public int UpdateSelf(CMData data){
		String						 ST_Sql;
		ST_Sql = "UPDATE distribute SET DIST_ROAD_FLAG=" + CM_setSQLString(this.I_Flag) +
		         ",DIST_NO = " + CM_setSQLString(this.ST_Billid) +
						 ",STOR_ID = " + CM_setSQLString(this.ST_Locationout) +
						 ",STO_STOR_ID = " + CM_setSQLString(this.ST_Locationin)+
						 ",DIST_DATE = " + CM_setSQLStringDate(this.ST_Exchange)+
						 ",DIST_DESC = " + CM_setSQLString(this.ST_Remark)+
						 ",PERS_USERNAME = " + CM_setSQLString(this.ST_Maker)+
						 ",IF_DELETE = " + CM_setSQLString(this.I_Delete)+	 	         
		         " WHERE DIST_NO = " +CM_setSQLString(this.ST_Billid);


		CM_Log(ST_Sql);
		if (data.DBExecute(ST_Sql) == DB_OK){
			 return DB_OK;
		}
		return DB_ERROR;
		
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
		String ST_SQLDel="DELETE FROM DISTRIBUTE_GOODS_DET WHERE DIST_NO="+CM_setSQLString(this.ST_Billid);
		if(data.DBExecute(ST_SQLDel) == DB_OK){
			ST_SQLDel="DELETE FROM DISTRIBUTE_DETAIL WHERE DIST_NO="+CM_setSQLString(this.ST_Billid);
			if(data.DBExecute(ST_SQLDel) == DB_OK){
				ST_SQLDel="DELETE FROM DISTRIBUTE_DETAIL WHERE DIST_NO="+CM_setSQLString(this.ST_Billid);
				if(data.DBExecute(ST_SQLDel) == DB_OK){
					ST_SQLDel="UPDATE distribute SET IF_DELETE =" + this.I_Delete +
		         " WHERE DIST_NO = " +CM_setSQLString(this.ST_Billid);
		      if(data.DBExecute(ST_SQLDel) == DB_OK){   
		      	 return DB_OK;
		      }else{
		         return DB_ERROR;
		      }
					
				}else{
					return DB_ERROR;
				}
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
    	if (Delete(data) == DB_OK){
    		return DB_OK;
    	}else{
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
        String ST_Sql="SELECT count(*) ls_count from distribute where dist_no = " + CM_setSQLString(this.ST_Billid);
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
    Name             : getExchangeDetail
    Function         : get the detail infomation of depot
    Parameter        : null
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    Note						 : Leon Shi ReWrite this function in 2001-04-25
    */
    public int getExchangeDetail(CMData data)
    {
    	String ST_Sql;
    	
    	//Get Detail from table distribute_detail 
    	ST_Sql = "SELECT DIST_NO,DIST_DET_SN,DISTRIBUTE_DETAIL.MODEL_CODE,STORE_BATCH_CODE,"+
				"DIST_DET_SUM,MODEL.MODEL_NAME,MODEL.MODEL_UNIT FROM DISTRIBUTE_DETAIL,MODEL"+
				" WHERE DISTRIBUTE_DETAIL.MODEL_CODE=MODEL.MODEL_CODE "+
				"AND DIST_NO="+CM_setSQLString(this.ST_Billid);
			CM_Log("======Begin Select======");
			CM_Log(ST_Sql);
			ExchangeBillDetail exb_this;
    	try{
				ResultSet resSet=data.DBSelect(ST_Sql);
				CM_Log("Data Error: "+data.getDBError()); 
				if(resSet == null) return DB_ERROR;
				CM_Log("======Select1======");
				while(resSet.next()){
					CM_Log("======Select2======");
					exb_this = new ExchangeBillDetail();
					exb_this.ST_ID=resSet.getString("DIST_NO");
					exb_this.ST_Serial=resSet.getString("DIST_DET_SN");
					exb_this.ST_ModelCode=resSet.getString("MODEL_CODE");
					exb_this.ST_Batid=resSet.getString("STORE_BATCH_CODE");
					exb_this.L_Qty=new Long(resSet.getString("DIST_DET_SUM"));
					
					exb_this.ST_ModelName = resSet.getString("MODEL_NAME");
					exb_this.ST_ModelUnit = resSet.getString("MODEL_UNIT");
					CM_Log("======Select3======");
					this.V_ExchangeDetail.addElement(exb_this);	
				}	
			//Get CommOne's Detail
			CM_Log("======Select4======");
				for(int i = 0; i < this.V_ExchangeDetail.size(); i++)
				{
					exb_this = new ExchangeBillDetail();
					CM_Log("======Select5======");
					exb_this = (ExchangeBillDetail)this.V_ExchangeDetail.elementAt(i);
					CM_Log("======Select6======");
					CM_Log(exb_this.getID());
					if(exb_this.getSelfDetail(data) != CM_OK)
						return CM_DBERROR;
					CM_Log("======Select7======");
				}
					
			}//End try
			catch(SQLException e){
				return DB_ERROR;
			}
			return CM_OK;    	
  }	
/*	public int getExchangeDetail(CMData data){
		//ExchangeBillDetail E_Detail;
		//String ST_SQLSelect="SELECT DIST_DET_SN FROM DISTRIBUTE WHERE DIST_NO="+CM_setSQLString(this.ST_Billid);
		 
		//String ST_SQLSelect="SELECT DIST_NO,STOR_ID,STO_STOR_ID,DIST_DATE,DIST_DESC,PERS_USERNAME,DIST_ROAD_FLAG,IF_DELETE FROM DISTRIBUTE WHERE DIST_NO="+CM_setSQLString(this.ST_Billid);
//		try{
			if (getSelfDetail(data) == DB_ERROR)
			{
				CM_Log("begin getSelfDetail Error:"+DB_ERROR);
			 	return DB_ERROR;
			}
			else
			{
			  CM_Log("begin1");
			  //ResultSet resSet;
				//resSet=data.DBSelect(ST_Sql);
				//if(resSet == null )
				//{
				//	CM_Log("begin2");
				//	return DB_ERROR;
				//}
				//else
				//{
		 			E_Detail= new ExchangeBillDetail();
		 			//E_Detail.getAllDetail(data,CM_setSQLString(this.ST_Billid),CM_setSQLString(resSet.getString("DIST_DET_SN")));
		 			E_Detail.getAllDetail(data,CM_setSQLString(this.ST_Billid));
		 			V_ExchangeDetail.addElement(E_Detail);

				//CM_Log("begin3");
				//}
				CM_Log("begin4");
			}	
			CM_Log("end");
//			return DB_OK;
			
//		}catch(SQLException e){
//			CM_Log("SQLException"+e);
//			return DB_ERROR;
//		}
		return DB_OK;			
	}				
	*/	
/*		
		 	ResultSet resSet=data.DBSelect(ST_SQLSelect);
		 	CM_Log(ST_SQLSelect);
		 	if (resSet == null ){
		 		CM_Log("Null Error");
		 		return DB_ERROR;
		 	}else{
		 		while(resSet.next()){
		 			E_Detail= new ExchangeBillDetail();
		 			//E_Detail.getAllDetail(data,CM_setSQLString(this.ST_Billid),CM_setSQLString(resSet.getString("DIST_DET_SN")));
		 			E_Detail.getAllDetail(data,CM_setSQLString(this.ST_Billid));
		 			V_ExchangeDetail.addElement(E_Detail);
		 		}
		 	}
		}catch(SQLException e){
			CM_Log("SQLException"+e);
			return DB_ERROR;
		}
		return DB_OK;
		 
	}
*/	
	
	/**
    Name             : getExchangeDetail
    Function         : get the detail infomation of depot
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int getExchangeDetail(CMData data,String ST_ID){
		this.ST_Billid=ST_ID;
		if(getExchangeDetail(data) == DB_OK){
			CM_Log("Base:getExchangeDetail:OK");
			return DB_OK;
		}else{
			return DB_ERROR;
		}
		
		
	}
	
	/**
    Name             : getSelfDetail
    Function         : get the detail information of self
    Parameter        : CMData
    								 : ST_ID
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int getSelfDetail(CMData data){
		String s;
		int i_IfNull;
		//String ST_SQLSelect="SELECT DIST_NO,STOR_ID,STO_STOR_ID,DIST_DATE,DIST_DESC,PERS_USERNAME,DIST_ROAD_FLAG,IF_DELETE FROM DISTRIBUTE WHERE DIST_NO="+CM_setSQLString(this.ST_Billid);
		String ST_SQLSelect="SELECT DISTRIBUTE.DIST_NO, DISTRIBUTE.STOR_ID,A.STOR_NAME IN_TRANSITE, DISTRIBUTE.STO_STOR_ID,B.STOR_NAME OUT_TRANSITE,"+
             "DISTRIBUTE.DIST_DATE,DIST_DESC,"+
             "DISTRIBUTE.PERS_USERNAME,EMPLOYEE.PERS_NAME, "+
             "DISTRIBUTE.DIST_ROAD_FLAG,DISTRIBUTE.IF_DELETE "+
             "FROM DISTRIBUTE,EMPLOYEE,STORE A,STORE B "+
             "WHERE DISTRIBUTE.PERS_USERNAME = EMPLOYEE.PERS_USERNAME "+
             "AND DISTRIBUTE.STOR_ID = A.STOR_ID "+
             "AND DISTRIBUTE.STO_STOR_ID = B.STOR_ID "+
             "AND DISTRIBUTE.IF_DELETE = " + CM_UNDELETED +" AND DIST_NO="+CM_setSQLString(this.ST_Billid);
		try{
			ResultSet resSet=data.DBSelect(ST_SQLSelect);
			CM_Log(ST_SQLSelect);
			if(resSet == null){
				CM_Log("Null:Error");
				return DB_ERROR;
			}else{
			  i_IfNull = CM_DATANOTFOUND;
			  while(resSet.next()){
			    CM_Log("Self:Begin");
				  this.ST_Billid=resSet.getString("DIST_NO");
				  CM_Log("Self:Begin 1");
				  this.ST_Locationout=resSet.getString("STOR_ID"); 
				  this.ST_LocationoutName=resSet.getString("IN_TRANSITE"); 
				  CM_Log("Self:Begin 2");
				  this.ST_Locationin=resSet.getString("STO_STOR_ID");
				  this.ST_LocationinName=resSet.getString("OUT_TRANSITE");
				  CM_Log("Self:Begin 3");
				  this.ST_Exchange=resSet.getString("DIST_DATE");    
				  CM_Log("Self:Begin 4");
				  this.ST_Maker=resSet.getString("PERS_USERNAME");	 
				  this.ST_MakerName=resSet.getString("PERS_NAME");	 
					
					//	IDD_Detail.setSinPrice((s != null) ? new Double(s) : null);				         
				  this.ST_Remark=resSet.getString("DIST_DESC");	
				  this.I_Flag=new Integer(resSet.getString("DIST_ROAD_FLAG"));	
				  this.I_Flag = (this.I_Flag != null) ? this.I_Flag : null;
				  this.I_Delete=new Integer(resSet.getString("IF_DELETE"));	
				  CM_Log("Self:END");
				  i_IfNull = DB_OK;
				}
				
			}
		}catch(SQLException e){
			CM_Log("SQLException"+e);
			return DB_ERROR;
		}
		
		if (i_IfNull==CM_DATANOTFOUND)
		{
			 CM_Log("null error");
			 return CM_DATANOTFOUND;
		} 
		
		return DB_OK;
	}
	
	
	/**
    Name             : getSelfDetail
    Function         : get the detail information of self
    Parameter        : ST_ID;   The serial No. of self
    Return           : int;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int getSelfDetail(CMData data,String ST_ID){
		this.ST_Billid=ST_ID;
		if(getSelfDetail(data)== DB_OK){
			return DB_OK;
		}else{
			return DB_ERROR;
		}
	}
	/**
    Name             : CompareTotal(CMData data,String ST_ID,Long L_inQty)
    Function         : 对比单品总数
    Parameter        : ST_ID;   The serial No. of self
    Return           : int;      success return DB_OK, failed return others;
    Author           : WangYue
    Last Update Date : 2001-4-29 16:00
    */
	public int CompareTotal(CMData data,String ST_ID,Long L_inQty){
    	String ST_Sql;
      long   l_Qty=0;
      long   l_retrun=0;
      /*
    	ST_Sql = "SELECT sum(DIST_DET_SUM) model_sum "+
				         "FROM DISTRIBUTE_DETAIL "+
				         "WHERE DIST_NO="+CM_setSQLString(ST_ID)+
							"and (DIST_NO, DIST_DET_SN) not in "+
							"(select DIST_NO, DIST_DET_SN from DISTRIBUTE_GOODS_DET "+
							"where DIST_NO="+CM_setSQLString(ST_ID) + ")";
			*/	         
    	ST_Sql = "SELECT sum(DIST_DET_SUM) model_sum "+
				         "FROM DISTRIBUTE_DETAIL "+
				         "WHERE DIST_NO="+CM_setSQLString(ST_ID);
							

			try{
			  ResultSet resSet = null;
	      resSet=data.DBSelect(ST_Sql);	
	      CM_Log("ST_Sql:"+ST_Sql);
				
				if(resSet == null)
				{
					CM_Log("Null:Error");
					return DB_ERROR;
				}
				else
				{
				   while(resSet.next())
				   {	
			   	   CM_Log("while begin");
			   	   l_Qty=resSet.getLong("model_sum");
			   	   l_retrun = L_inQty.longValue();
			   	   CM_Log("l_Qty:"+l_Qty+"<===>l_retrun:"+l_retrun);
		    	   if (l_Qty==l_retrun)
		    	   {
		    	      return DB_OK;
		    	   }
		    	   else{
		    	      return DB_ERROR; 
		    	   }				    	
				   }   		     
		    } 
		} 
		  catch(SQLException e){
		  	CM_Log("SQLException:"+e);
			return DB_ERROR;
		}      
			return DB_OK;
	}
 

	/**
    Name             : CompareDetail(CMData data,String ST_ID,String ST_ModelCode,Long L_Qty,String ST_ModelType)
    Function         : get the detail information of self
    Parameter        : ST_ID;   The serial No. of self
    Return           : int;      success return DB_OK, failed return others;
    Author           : WangYue
    Last Update Date : 2001-4-26 16:00
    */
	public int CompareDetail(CMData data,String ST_ID,String ST_ModelCode,String ST_BatchCode,Long L_inQty,String ST_ModelType){
    	String ST_Sql01;
    	String ST_Sql0101;
    	String ST_Sql02;
    	String ST_Sql03;
      long   l_Qty=0;
      long   l_retrun=0;
      String ST_Null="0";
      String ST_GoodsSn;
    	ST_Sql01 = "SELECT MODEL_CODE,STORE_BATCH_CODE,DIST_DET_SUM "+
				         "FROM DISTRIBUTE_DETAIL "+
				         "WHERE MODEL_CODE="+CM_setSQLString(ST_ModelCode) ;
				        
    	ST_Sql0101 = "SELECT DIST_NO,DIST_DET_SN,GOODS_SN "+
				         "FROM DISTRIBUTE_GOODS_DET "+
				         "WHERE DIST_NO = "+CM_setSQLString(ST_ID)+
				         " AND GOODS_SN = "+CM_setSQLString(ST_BatchCode);
				       
    	ST_Sql02 = "SELECT MODEL_CODE,STORE_BATCH_CODE,DIST_DET_SUM "+
				         "FROM DISTRIBUTE_DETAIL "+
				         "WHERE MODEL_CODE="+CM_setSQLString(ST_ModelCode) +
				         "and DIST_NO = "+CM_setSQLString(ST_ID)+
				         " AND STORE_BATCH_CODE = " +CM_setSQLString(ST_BatchCode) ;
				       
    	ST_Sql03 = "SELECT MODEL_CODE,STORE_BATCH_CODE,DIST_DET_SUM "+
				         "FROM DISTRIBUTE_DETAIL "+
				         "WHERE MODEL_CODE="+CM_setSQLString(ST_ModelCode)+
				         " and DIST_NO = "+CM_setSQLString(ST_ID);
				       
			try{
			  ResultSet resSet = null;
			  if (ST_ModelType==CM_ST_COMTYPE1){
			      resSet=data.DBSelect(ST_Sql0101);	
			      CM_Log("ST_Sql0101:"+ST_Sql0101);
			  }
			  if (ST_ModelType==CM_ST_COMTYPE2){
			  	  resSet=data.DBSelect(ST_Sql02);		
			  	  CM_Log("ST_Sql02:"+ST_Sql02);  	
			  }
			  if (ST_ModelType==CM_ST_COMTYPE3){
			  	  resSet=data.DBSelect(ST_Sql03);
			  	  CM_Log("ST_Sql03:"+ST_Sql03);
			  }
				
				if(resSet == null)
				{
					CM_Log("Null:Error");
					return DB_ERROR;
				}
				else
				{
				   while(resSet.next())
				   {	
				   	  ST_Null = "1";
				   	  CM_Log("while begin");
				   	  
				   	  if (ST_ModelType==CM_ST_COMTYPE1){			
				   	  	   ST_GoodsSn=resSet.getString("GOODS_SN");
				   	  	   CM_Log("GOODS_SN:"+ST_GoodsSn+"<===>"+ST_BatchCode);
	 				    	   if ( ST_GoodsSn.equals(ST_BatchCode))
					    	   {
					    	      return DB_OK;
					    	   }
					    	   else{
					    	      return DB_ERROR; 
					    	   }				    	
					   	  	  
				    	}   
	            //l_Qty=Long.parseLong(resSet.getString("DIST_DET_SUM"));
	            if (ST_ModelType==CM_ST_COMTYPE2){
		             l_Qty=resSet.getLong("DIST_DET_SUM");
		          }
	            if (ST_ModelType==CM_ST_COMTYPE3){
		             l_Qty=resSet.getLong("DIST_DET_SUM");
		          }		          
		          
  			    	l_retrun = L_inQty.longValue();
				    	CM_Log("l_Qty:"+l_Qty+"<===>"+l_retrun);
				   	  if (ST_ModelType==CM_ST_COMTYPE2){							   	  	
				    	   if (l_Qty==l_retrun)
				    	   {
				    	      return DB_OK;
				    	   }
				    	   else{
				    	      //l_retrun =l_Qty - L_inQty.longValue();
				    	      return DB_ERROR; 
				    	   }				    	
				    	}   
				   	  if (ST_ModelType==CM_ST_COMTYPE3){			
				    	   if (l_Qty==l_retrun)
				    	   {
				    	      return DB_OK;
				    	   }
				    	   else{
				    	      //l_retrun =l_Qty - L_inQty.longValue();
				    	      return DB_ERROR; 
				    	   }
				    	}   

		       }
		     if (ST_Null.equals("0")){
		         return DB_ERROR;  	
		     }
		    } 
		} 
		  catch(SQLException e){
		  	CM_Log("SQLException:"+e);
			return DB_ERROR;
		}      
			return DB_OK;
	}

	/**
    Name             : DispBarCode
    Function         : Process the Update SQL Statement
    Parameter        : CMData
    Return           : int;      success return DB_OK, failed return others;
    Author           : Wangyue
    Last Update Date : 2001-4-26 16:00
    */

	public int DispBarCode(CMData data){
		String		ST_Sql;
    ST_Sql = "select distribute_detail.dist_no billno,  distribute_detail.model_code modelcode,"+
       "model.model_name modelname,model.model_unit modelunit,  dist_det_sum qty ,store_batch_code barcode "+
       "from distribute_detail,model "+
       "where distribute_detail.model_code = model.model_code " +
       "and model.model_type= "+CM_setSQLString(CM_ST_TYPE2)+
       " and dist_no = " +CM_setSQLString(this.ST_Billid)+
       " union "+
       "select distribute_detail.dist_no billno,  distribute_detail.model_code modelcode,"+
       "model.model_name modelname,model.model_unit modelunit,  dist_det_sum qty ,model_out_code barcode "+
       "from distribute_detail,model "+
       "where distribute_detail.model_code = model.model_code "+
       "and model.model_type= "+CM_setSQLString(CM_ST_TYPE3)+
       "and dist_no = "+CM_setSQLString(this.ST_Billid)+
       " union "+
       "select distribute_goods_det.dist_no billno,  distribute_detail.model_code modelcode,"+
       "model.model_name modelname ,model.model_unit modelunit,1 qty ,distribute_goods_det.goods_sn barcode "+
       "from distribute_goods_det,model,distribute_detail "+
       "where distribute_detail.model_code = model.model_code "+
       "and model.model_type="+CM_setSQLString(CM_ST_TYPE1)+
       " and distribute_detail.dist_det_sn = distribute_goods_det.dist_det_sn "+
       "and distribute_detail.dist_no = distribute_goods_det.dist_no "+
       "and distribute_detail.dist_no = "+CM_setSQLString(this.ST_Billid);
		
		CM_Log(ST_Sql);
		ExchangeBillDetail E_Detail= new ExchangeBillDetail();
    
		//E_Detail.V_CommOne = new Vector();
		String ST_ModelCode;
		String ST_ModelName;
		String ST_ModelUnit;
		String ST_BarCode;
		Long   L_Qty;
		Vector  V_DispCode = new Vector();
		try{
			  ResultSet resSet = null;
			  resSet=data.DBSelect(ST_Sql);	
				if(resSet == null)
				{
					CM_Log("Null:Error");
					return DB_ERROR;
				}
				else
				{		
			    while(resSet.next())
			    {
			    	 CM_Log("while begin");
			    	 E_Detail= new ExchangeBillDetail();
			    	 ST_ModelCode = resSet.getString("modelcode");
			    	 ST_ModelName = resSet.getString("modelname");
			    	 ST_ModelUnit = resSet.getString("modelunit");
			    	 ST_BarCode = resSet.getString("barcode");
			    	 L_Qty = new Long(resSet.getString("qty"));
			    	 CM_Log(ST_ModelCode + "="+ST_ModelName+"="+ST_ModelUnit+"="+ST_BarCode+"="+resSet.getString("qty"));
			    	 
						 E_Detail.setModelCode(ST_ModelCode);
						 E_Detail.setModelName(ST_ModelName);
						 E_Detail.setModelUnit(ST_ModelUnit);
						 E_Detail.setQty(L_Qty);
						 E_Detail.setBarCode(ST_BarCode);
						 V_DispCode.addElement(E_Detail);
						 CM_Log("while end");
			    }
		    }
		} 
		catch(SQLException e){
		   	CM_Log("SQLException:"+e);
		    return DB_ERROR;
    }
    
    if (V_DispCode == null)
    {
    	  CM_Log("V_DispCode:Null");
    	  return CM_DATANOTFOUND;
    }
    
    this.V_CommOneDisp =new Vector();
    this.V_CommOneDisp = (Vector)V_DispCode.clone();
    
   
		//test		
		/*
		//E_Detail= new ExchangeBillDetail();
		for (int i=0;i< V_DispCode.size();i++)
		{
			 E_Detail = (ExchangeBillDetail)V_DispCode.elementAt(i);
			 String md;
			 md = E_Detail.getModelCode();
			 CM_Log("i:"+i +"--modelcode:"+md);
		}    
    */
    return CM_OK;
		
	}
	
}
