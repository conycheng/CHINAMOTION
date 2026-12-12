/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : InDepotBillDetail.class  						                                   */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a InDepotBillDetail class extends from BillObj								     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																	                   				     */
/*                       Insert(CMData data)																				         */
/*                       Update(CMData data)					 															         */
/*                       Delete(CMData data)																				         */
/*                       Delete(CMData data,String ST_ID)														         */
/*                       Valid()																										         */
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

package cm.ebms.cmc.cmcbusobj.billdetail;
import cm.ebms.cmc.cmcbusobj.commodity.*;
import  cm.ebms.cmc.cmcbusobj.*;
import cm.*;

import java.util.*;
import java.sql.*;

import java.io.*;
public class InDepotBillDetail extends BillObj implements Serializable{
	
	public String	ST_BatId;//批次码
	public String	ST_InId;	//入库单号
	public String	ST_ModelCode;	//品类代码
	public String	ST_ModelName; //品类名称
	public String	ST_ModelType; //品类
	public String	ST_ValidDate;	//有效期
	public Long		L_Qty;	//商品数量(计划数量)
	public Long		L_InQty;	//商品数量(实际数量)
	public String ST_StoreID = "";
	public Double	D_SinPrice;	//商品入库单价
	public String	ST_AccountDate;	//帐期
	public Double	D_SettlePrice;	//结算单价
	public Vector	V_CommOne;//一类商品
	public Vector	V_CommThr;//3类商品
	
	private String	ST_InTime;	//入库时间
		
	public String	ST_RecType; //入库类型
  public String	ST_RecMark;	//备注
  
  public String ST_ModelUnit;

	////set and get ST_InTime method
	public void setInTime(String InTime){
		ST_InTime=InTime;
	}
	public String getInTime(){
		return ST_InTime;
	}
	
 
  public void setModelUnit(String ST_Input)
  {
  	this.ST_ModelUnit = ST_Input;
  }
	
	public String getModelUnit()
	{
		return this.ST_ModelUnit;
	}  

  public void setModelType(String ModelType)
  {
  	this.ST_ModelType = ModelType;
  }
	
	public String getModelType()
	{
		return this.ST_ModelType;
	} 
	//set and get ST_RecType method
	public void setRecType(String RecType){
		ST_RecType=RecType;
	}
	public String getRecType(){
		return ST_RecType;
	}
 
	//set and get ST_RecMark method
	public void setRecMark(String RecMark){
		ST_RecMark=RecMark;
	}
	public String getRecMark(){
		return ST_RecMark;
	}

	
	//set and get ST_BatId method
	public void setBatId(String BatId){
		ST_BatId=BatId;
	}
	
	public String getBatId(){
		return ST_BatId;
	}

	//set and get ST_InId method
	public void setInId(String InId){
		ST_InId=InId;
	}
	
	public String getInId(){
		return ST_InId;
	}
	
	
	//set and get ST_ModelCode method
	public void setModelCode(String ModelCode){
		ST_ModelCode=ModelCode;
	}
	public String getModelCode(){
		return ST_ModelCode;
	}
	
	public void setModelName(String ModelName){
		ST_ModelName=ModelName;
	}
	public String getModelName(){
		return ST_ModelName;
	}
	
	
	//set and get ST_ValidDate method	
	public void setValidDate(String ValidDate){
		ST_ValidDate=ValidDate;
	}
	
	
	public String getValidDate(){
		return ST_ValidDate;
	}
	
	
	
	////set and get L_Qty method
	public void setQty(Long Qty){
		L_Qty=Qty;
	}

	public Long  getQty(){
		return L_Qty;
	}
	////set and get L_InQty method
	public void setInQty(Long InQty){
		L_InQty=InQty;
	}

	public Long  getInQty(){
		return L_InQty;
	}
		
	
	//set and get d_SinPrice method
	public void setSinPrice(Double SinPrice){
		D_SinPrice=SinPrice;
	}
	
	
	public Double getSinPrice(){
		return D_SinPrice;
	}
	
	//set and get ST_AccountDate method
	public void setAccountDate(String AccountDate){
		ST_AccountDate=AccountDate;
	}
	
	
	public String getAccountDate(){
		return ST_AccountDate;
	}
	
	//set and get d_SettlePrice method
	public void setSettlePrice(Double SettlePrice){
		D_SettlePrice=SettlePrice;
	}
	
	
	public Double getSettlePrice(){
		return D_SettlePrice;
	}
	


//set and get d_SettlePrice method
	public void setCommOne(Vector CommOne){
		V_CommOne=CommOne;
	}	
	public Vector getCommOne(){
		return V_CommOne;
	}
	
//set and get V_CommThr method
	public void setCommThr(Vector CommThr){
		V_CommThr=CommThr;
	}	
	public Vector getCommThr(){
		return V_CommThr;
	}
	
/**
    Name             : Insert
    Function         : Process the Insert SQL Statement
    Parameter        : CMData
    Return           : Integer;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int Insert(CMData data){
		CommOne	CO_One=new CommOne();
		CommThr CO_Thr;
		V_CommThr = new Vector();
		String ST_SQLIns;
		this.ST_BatId = getNewBatchID(data);
		CM_Log(this.ST_BatId);
		int i_ValidDate;
		String ST_ValidDate;
		if (CM_TrimStr(this.ST_ValidDate).length() ==0){
			  ST_ValidDate = null;
		}else{
		   if (this.ST_ValidDate.equals("0")){
		   	  ST_ValidDate = null;
		   }else{
				  i_ValidDate = new Integer(this.ST_ValidDate).intValue();
				  CM_Log("days:" + i_ValidDate);
				  ST_ValidDate = "trunc(sysdate) - " +i_ValidDate;
			 }
		}	
		this.D_SettlePrice = this.D_SinPrice;
		if(this.ST_BatId == null) return CM_DBERROR;
		ST_SQLIns="INSERT INTO STORE_IN_DETAIL ( STORE_BATCH_CODE,STOR_REC_NO,MODEL_CODE,STORE_BATCH_VALIDDATE,STORE_IN_DET_COUNT,"+
		"STORE_IN_DET_PRICE,STORE_ACCOUNT_DATE,STORE_FOOT_PRICE,STOR_REC_MARK,STOR_REC_TYPE) VALUES ( "+
		CM_setSQLString(this.ST_BatId)+","+	CM_setSQLString(this.ST_InId)+","+
		CM_setSQLString(this.ST_ModelCode)+","+ST_ValidDate+","+
		//CM_setSQLString(ST_ModelCode)+","+"trunc(sysdate) - " +i_ValidDate+","+
		//CM_setSQLStringDate(ST_ValidDate)
		CM_setSQLString(this.L_Qty)+","+	CM_setSQLString(this.D_SinPrice)+","+
		CM_setSQLStringDate(this.ST_AccountDate)+	","+	CM_setSQLString(this.D_SettlePrice)+","+
		CM_setSQLString(this.ST_RecMark)+","+CM_setSQLString(this.ST_RecType)+")";
		CM_Log("DETAIL:"+ST_SQLIns);
    CM_Log("ST_RecMark=="+this.ST_RecMark);
    CM_Log("D_SinPrice=="+this.D_SinPrice);
    
    //一类
    CM_Log("计划："+this.L_Qty.longValue()+"实际:"+this.L_InQty.longValue());
    if (this.ST_ModelType==CM_ST_COMTYPE1) 
    { 
		    if (this.L_Qty.longValue()!=this.L_InQty.longValue()){
		    	  CM_Log("对比OK");
		    	  return CM_QtyError;
		    }
		}
    //三类
    if (this.ST_ModelType==CM_ST_COMTYPE3) 
    { 
    	  CO_Thr= new CommThr();
		    CO_Thr.setModelCode(this.ST_ModelCode);
		    CO_Thr.setinSinPrice(this.D_SinPrice);
		    CO_Thr.setThirdPrice(this.D_SettlePrice);
		    //CO_Thr.setDetno();		
				CO_Thr.setQty(this.L_Qty);
				V_CommThr.addElement(CO_Thr);
    }
    		
		if(data.DBExecute(ST_SQLIns)!=DB_OK){
			return DB_ERROR;
		}
		Long L_Seq;
		ST_SQLIns="";
		ST_SQLIns = "SELECT seq_commthr.NEXTVAL FROM dual";
		CM_Log(ST_SQLIns);
		ResultSet   resSet;
		try{
				resSet = data.DBSelect(ST_SQLIns);
		  	if(!resSet.next()){
		  		CM_Log("resSet is Null");
		  		return DB_ERROR;
		  	}		
				L_Seq = new Long(resSet.getString(1));
		}
		catch (SQLException e)
		{
			  CM_Log("SQLException:"+e);
        return DB_ERROR;
		}		
		
		for(int i=0;i<V_CommThr.size();i++)
		{
			 CO_Thr=(CommThr)V_CommThr.elementAt(i);
			 ST_SQLIns="";
			 ST_SQLIns="INSERT INTO STOCK_SUM_THIRD( MODEL_CODE,STOR_REC_NO,STOCK_THIRD_SN,STOCK_THIRD_IN_TIME,"+
			           "STOCK_THIRD_GOODS_SUM,STOCK_THIRD_IN_PRICE,STOCK_THIRD_PRICE,STOCK_THIRD_COUNT) "+
			           "VALUES ( "+
			           CM_setSQLString(CO_Thr.getModelCode())+","+CM_setSQLString(this.ST_InId) +","+ CM_setSQLString(L_Seq) +","+
			           //CM_setSQLStringDate(this.ST_InTime)+","+CM_setSQLString(CO_Thr.getQty())+","+
			           "sysdate"+","+CM_setSQLString(CO_Thr.getQty())+","+
			           CM_setSQLString(CO_Thr.getinSinPrice())+","+ CM_setSQLString(CO_Thr.getThirdPrice())+","+
			           CM_setSQLString(CO_Thr.getQty())+")";
			 CM_Log("CommThr:"+ST_SQLIns);
			 if(data.DBExecute(ST_SQLIns)!=DB_OK){
					return DB_ERROR;
			 }
			           
    }
    
		CM_Log("V_CommOne.size():"+V_CommOne.size());
		for(int i=0;i<V_CommOne.size();i++)
			{
				ST_SQLIns="";
				CO_One=(CommOne)V_CommOne.elementAt(i);
				CO_One.setBatchCode(this.ST_BatId);
				Long L_OneQty;
				L_OneQty = CO_One.getQty();
				long i_Count = L_OneQty.longValue();
				
        //long i_Count = this.L_Qty.longValue();
        
				//NEW
				Long L_BarCode;
				String ST_LastCode;
				String ST_FirstCode;
				String ST_BarCode = CO_One.getSerialNo();
				
        CM_Log("ST_BarCode=="+ST_BarCode+",Qty=="+i_Count);
				for(int ii = 0;ii < i_Count; ii++){
					  ST_FirstCode = ST_BarCode.substring(0,ST_BarCode.length()-CM_RIGHTLEN);
					  ST_LastCode = subStringFromEnd(ST_BarCode,CM_RIGHTLEN);
					  CM_Log("1="+ST_FirstCode+"2="+ST_LastCode);
						try{
						  // Update by Chuaquan at 20020924 for CDMA Serial No. 
						  try{
						  	L_BarCode = new Long(ST_LastCode);
						  	if (ii==0){
						     //ST_BarCode = ST_FirstCode + Long.toString(L_BarCode.longValue());
						    ST_BarCode = ST_BarCode ;
						  	}else{   
					         	ST_BarCode = ST_FirstCode + StringFull(Long.toString(L_BarCode.longValue() + 1),CM_RIGHTLEN,"0");
							}
						  } catch(NumberFormatException ee) {
						  	ST_BarCode = ST_BarCode ;
						  	//L_BarCode = 
						  	if(ii!=0){
						  		return CM_SYSERROR;
						  	}
						  	
						  }
						
						  
						}
						catch(Exception e) {
							e.printStackTrace();
				  	  return CM_SYSERROR;
						}    
						CM_Log("ST_BarCode"+ST_BarCode);
						
						String ST_GoodsFirstSql="";
						ST_GoodsFirstSql = "select count(*) a from goods_first where goods_sn="+CM_setSQLString(ST_BarCode);
						//ResultSet   resSet;
						int ls_count = 0;
						try{
								resSet = data.DBSelect(ST_GoodsFirstSql);
						  	if(!resSet.next()){
						  		CM_Log("resSet is Null");
						  		return DB_ERROR;
						  	}		
								ls_count = resSet.getInt(1);
						}
						catch (SQLException e)
						{
							  CM_Log("ST_GoodsFirstSql SQLException:"+e);
				        return DB_ERROR;
						}		

						if (ls_count!=0){
								ST_GoodsFirstSql="";
								ST_GoodsFirstSql = "select goods_status from goods_first where goods_sn="+CM_setSQLString(ST_BarCode)+"and goods_status in (5,6)";
								//ResultSet   resSet;
								CM_Log("ST_GoodsFirstSql:"+ST_GoodsFirstSql);
								int ls_status=0;
								try{
										resSet = data.DBSelect(ST_GoodsFirstSql);
								  	if(!resSet.next()){
								  		CM_Log("resSet is Null");
								  		return DB_ERROR;
								  	}		
										ls_status = resSet.getInt(1);
								}
								catch (SQLException e)
								{
									  CM_Log("ST_GoodsFirstSql SQLException:"+e);
						        return DB_ERROR;
								}		
								if (ls_status==5){
								    String ST_UpdateSql="";
								    ST_UpdateSql="update goods_first set stor_id="+CM_setSQLString(CO_One.getTransSite())+","+
								          "goods_status="+CM_INSTORE+","+
								          "goods_desc=goods_desc||'-'||stor_rec_no||'-'||store_batch_code,"+
								          "store_batch_code="+CM_setSQLString(CO_One.getBatchCode())+","+
								          "stor_rec_no="+CM_setSQLString(CO_One.getInNo())+
								          " where goods_sn="+CM_setSQLString(ST_BarCode);
								    CM_Log("ST_UpdateSql:"+ST_UpdateSql);      
								    if(data.DBExecute(ST_UpdateSql)!=DB_OK){
								    	  CM_Log("Update Good_First Error!");
								    	  return DB_ERROR;
								    }	
								    //return DB_OK; 
								}		  
								if (ls_status==6){
									  String ST_distributesql="";
									  ST_distributesql="select sto_stor_id from distribute where if_delete ="+CM_UNDELETED+" and dist_road_flag="+ CM_MOVE_ROAD +" and dist_no in "+
									       "(select dist_no from distribute_goods_det where goods_sn = "+CM_setSQLString(ST_BarCode)+
									       ")";
									  CM_Log("ST_distributesql:"+ST_distributesql);     
									  //ResultSet   resSet;
								    String ls_tostor_id="";     
										try{
												resSet = data.DBSelect(ST_distributesql);
										  	if(!resSet.next()){
										  		return DB_ERROR;
										  	}		
										  	if(resSet==null){
										  		return DB_ERROR;
										  	}		
										  	
												ls_tostor_id = resSet.getString(1);
										}
										catch (SQLException e)
										{
											  CM_Log("ST_distributesql SQLException:"+e);
								        return DB_ERROR;
										}		
								    String ST_transitesql="";
								    ST_transitesql="select count(*) a from goods_transite where stor_id='"+ls_tostor_id+"'";
								    //ResultSet   resSet;
								    CM_Log("ST_transitesql:"+ST_transitesql);     
								    int ls_storcount=0;
										try{
												resSet = data.DBSelect(ST_transitesql);
										  	if(!resSet.next()){
										  		CM_Log("resSet is Null");
										  		return DB_ERROR;
										  	}		
												ls_storcount = resSet.getInt(1);
										}
										catch (SQLException e)
										{
											  CM_Log("ST_transitesql SQLException:"+e);
								        return DB_ERROR;
										}		
								    if (ls_storcount!=0){
										    String ST_UpdateSql1="";
										    ST_UpdateSql1="update goods_first set stor_id="+CM_setSQLString(CO_One.getTransSite())+","+
										          "goods_status="+CM_INSTORE+","+
										          "goods_desc=goods_desc||'-'||stor_rec_no||'-'||store_batch_code,"+
										          "store_batch_code="+CM_setSQLString(CO_One.getBatchCode())+","+
										          "stor_rec_no="+CM_setSQLString(CO_One.getInNo())+
										          " where goods_sn="+CM_setSQLString(ST_BarCode);
										    CM_Log("ST_UpdateSql1:"+ST_UpdateSql1);           
										    if(data.DBExecute(ST_UpdateSql1)!=DB_OK){
										    	  CM_Log("Update Good_First Error!");
										    	  return DB_ERROR;
										    }									    	  
								    }else{	  
								       return DB_ERROR;
								    }
								} //else{
									// return DB_ERROR; 
								//}
  
						}else{	 
						//新SQL，处理单品数量>1
								ST_SQLIns="INSERT INTO GOODS_FIRST ( GOODS_SN,MODEL_CODE,STOR_ID,STOR_REC_NO,STORE_BATCH_CODE,GOODS_INNER_CODE,GOODS_STATUS,GOODS_DESC,"+
								"GOODS_IF_BAK) VALUES ( "+
								CM_setSQLString(ST_BarCode)+","+  CM_setSQLString(CO_One.getModelCode())+","+
								CM_setSQLString(CO_One.getTransSite())+","+	CM_setSQLString(CO_One.getInNo())+","+
								CM_setSQLString(CO_One.getBatchCode())+","+	CM_setSQLString(CO_One.getBarCode())+","+
								CM_setSQLString(CO_One.getStatue())+	","+  CM_setSQLString(CO_One.getDesc())+","+
								CM_setSQLString(CO_One.getBackup())+")";
								CM_Log("InDepotBillDetail:"+ST_SQLIns);
								if(data.DBExecute(ST_SQLIns)!=DB_OK){
									CM_Log("Insert Good_First Error!");
									return DB_ERROR;
								}
						//====================												
						}
												
						
				}
/*旧SQL只存1				
				ST_SQLIns="INSERT INTO GOODS_FIRST ( GOODS_SN,MODEL_CODE,STOR_ID,STOR_REC_NO,STORE_BATCH_CODE,GOODS_INNER_CODE,GOODS_STATUS,GOODS_DESC,"+
				"GOODS_IF_BAK) VALUES ( "+
				CM_setSQLString(CO_One.getSerialNo())+","+  CM_setSQLString(CO_One.getModelCode())+","+
				CM_setSQLString(CO_One.getTransSite())+","+	CM_setSQLString(CO_One.getInNo())+","+
				CM_setSQLString(CO_One.getBatchCode())+","+	CM_setSQLString(CO_One.getBarCode())+","+
				CM_setSQLString(CO_One.getStatue())+	","+  CM_setSQLString(CO_One.getDesc())+","+
				CM_setSQLString(CO_One.getBackup())+")";
*/				
			}
				
		return DB_OK;
	}
	
	
	/**
    Name             : Update
    Function         : Process the Update SQL Statement
    Parameter        : CMData
    Return           : Integer;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int Update(CMData data){
		String ST_Detail="DELETE FROM GOODS_FIRST WHERE STOR_REC_NO='"+this.ST_InId+"' AND STORE_BATCH_CODE='" +this.ST_BatId+"'";
		String ST_SQLDel="DELETE FROM STORE_IN_DETAIL WHERE STOR_REC_NO='"+this.ST_InId+"' AND STORE_BATCH_CODE='" +this.ST_BatId+"'";
		CommOne	CO_One=new CommOne();
		String ST_SQLIns;
		if(data.DBExecute(ST_Detail)==DB_OK){
			if(data.DBExecute(ST_SQLDel)==DB_OK){
				//把一类商品对象从矢量表中抽取出来，分析一类商品对象，抽取数据，把每个一类商品对象转换为一条一类商品的数据，插入到数据库中;	
				/*for(int i=0;i<V_CommOne.size();i++)
				{
					ST_SQLIns="";
					CO_One=(CommOne)V_CommOne.elementAt(i);
					ST_SQLIns="INSERT INTO GOODS_FIRST ( GOODS_SN,MODEL_CODE,STOR_ID,STOR_REC_NO,STORE_BATHC_CODE,GOODS_OUT_CODE,GOODS_STATUS,GOODS_DESC,"+
					"SN,GOODS_IF_BACK) VALUES ( "+
					CM_setSQLString(CO_One.getSerialNo())+","+					CM_setSQLString(CO_One.getModelCode())+","+
					CM_setSQLString(CO_One.getTransSite())+","+						CM_setSQLString(CO_One.getInId())+","+
					CM_setSQLString(CO_One.getBatchCode())+","+					CM_setSQLString(CO_One.getBarCode())+","+
					CM_setSQLString(CO_One.getStatue())+	","+					CM_setSQLString(CO_One.getDesc())+"'"+
					CM_setSQLString(CO_One.getSN())+"'"+								CM_setSQLString(CO_One.getBackup())+")";
					if(data.DBExecute(ST_SQLIns)!=DB_OK){
						return DB_ERROR;
					}	
				}*/
				return Insert(data);
			}else{
				return DB_ERROR;
			}
		}else{
			return DB_ERROR;
		}
		//return DB_OK;
	}
	
	/**
    Name             : Delete
    Function         : Process the Delete SQL Statement
    Parameter        : CMData
    Return           : Integer;      success return DB_OK, failed return others;
    Author           : Qinjunjun
    Last Update Date : 20001-3-16 16:00
    */
	public int Delete(CMData data){
		String ST_Detail="DELETE FROM GOODS_FIRST WHERE STOR_REC_NO='"+this.ST_InId+"' AND STORE_BATCH_CODE='" +this.ST_BatId+"'";
		if(data.DBExecute(ST_Detail) == DB_OK){
			ST_Detail="DELETE FROM STORE_IN_DETAIL WHERE STOC_REC_NO='"+this.ST_InId+"' AND STORE_BATCH_CODE='" +this.ST_BatId+"'";
			if(data.DBExecute(ST_Detail) == DB_OK){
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
			this.ST_BatId=ST_ID;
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
	
	
public int getAllDetail(CMData data,String ST_In){
	this.ST_InId=ST_In;
	this.ST_BatId=ST_BatId;
	CommOne CO_One;
	String 			 s;
	String ST_Sql="";
	try{
		ST_Sql="SELECT STORE_BATCH_CODE,STOR_REC_NO,MODEL_CODE,STORE_BATCH_VALIDDATE,STORE_IN_DET_COUNT,"+
		"STORE_IN_DET_PRICE,STORE_ACCOUNT_DATE,STORE_FOOT_PRICE,STOR_REC_MARK	FROM STORE_IN_DETAIL WHERE STOR_REC_NO='"+
		this.ST_InId+"' AND STORE_BATCH_CODE='"+this.ST_BatId+"'";
		CM_Log(ST_Sql);
		ResultSet resSet;//=data.DBSelect(ST_Sql);
		/*if(resSet == null){
			return DB_ERROR;
		}
		while(resSet.next()){
			CM_Log(ST_Sql);
			ST_BatId=resSet.getString("STORE_BATCH_CODE");
			CM_Log("aa"+2);
			ST_InId=resSet.getString("STOR_REC_NO");
			CM_Log("aa"+3);
			ST_ModelCode=resSet.getString("MODEL_CODE");
			CM_Log("aa"+4);
			ST_ValidDate=resSet.getString("STORE_BATCH_VALIDDATE");
			CM_Log("aa"+5);
			L_Qty=new Long(resSet.getString("STORE_IN_DET_COUNT"));
			CM_Log("aa"+6);
			D_SinPrice=new Double(resSet.getString("STORE_IN_DET_PRICE"));
			CM_Log("aa"+7);
			ST_AccountDate=resSet.getString("STORE_ACCOUNT_DATE");
			CM_Log("aa"+8);
			D_SettlePrice=new Double(resSet.getString("STORE_FOOT_PRICE"));
			CM_Log("aa"+9);
			//if(data.DBExecute(ST_Sql)!=DB_OK){
			//	return DB_ERROR;
			//}
		}*/
		
		ST_Sql="SELECT GOODS_SN,MODEL_CODE,STOR_ID,STOR_REC_NO,STORE_BATCH_CODE,GOODS_STATUS,GOODS_DESC,"+
				"GOODS_IF_BAK FROM GOODS_FIRST WHERE STOR_REC_NO='" +this.ST_InId+"' AND STORE_BATCH_CODE='"+this.ST_BatId+"'";
		CM_Log("DetailDetail::::::" + ST_Sql);
		resSet=data.DBSelect(ST_Sql);
		if(resSet == null){
			return CM_DATANOTFOUND;
		}else{
			V_CommOne=new Vector();
			while(resSet.next()){
				CM_Log(ST_Sql);
				CO_One = new CommOne();
				CO_One.setSerialNo(resSet.getString("GOODS_SN"));
				CO_One.setModelCode(resSet.getString("MODEL_CODE"));
				CO_One.setTransSite(resSet.getString("STOR_ID"));
				CO_One.setInNo(resSet.getString("STOR_REC_NO"));
				CO_One.setBatchCode(resSet.getString("STORE_BATCH_CODE"));
	//			CO_One.setBarCode(resSet.getString("GOODS_OUT_CODE"));
				s = resSet.getString("GOODS_STATUS");
			
				CO_One.setStatue((s != null) ? new Integer(s) : null);
				CO_One.setDesc(resSet.getString("GOODS_DESC"));
				
				s = resSet.getString("GOODS_IF_BAK");
				CO_One.setBackup((s != null) ? new Integer(s) : null);
				V_CommOne.addElement(CO_One);
			}
		}
	}catch(SQLException e){
		return DB_ERROR;
	}
	return DB_OK;
}
/**
    Name             : Insert
    Function         : Process the Insert SQL Statement
    Parameter        : CMData
    Return           : Integer;      success return DB_OK, failed return others;
    Author           : Leon
    Last Update Date : 20001-4-20 16:00
    */
	public String getNewBatchID(CMData data){
		String ST_Seq,ST_Date;
		String ST_Sql1 = "SELECT SEQ_BATCH_ID.NEXTVAL A FROM DUAL";
		String ST_Sql2 = "SELECT TO_CHAR(SYSDATE,'yyyymmdd') A FROM DUAL";
		ResultSet rs;
		
	//Get Sequance Number
		CM_Log("Leon2"+ST_Sql1);
		try{
			rs = data.DBSelect(ST_Sql1);
			if(!rs.next()){
				CM_Log("Null Select");
				return null;}
			else
				ST_Seq = rs.getString("A"); 
			
		}
		catch(SQLException e){
			CM_Log(e.toString());
			return null;
			
		}
		
	//Get System Date
		try{
			rs = data.DBSelect(ST_Sql2);
			if(rs.next())
				ST_Date = rs.getString("A");
			else
				return null; 
			
		}
		catch(SQLException e){
			CM_Log("Leon4");
			return null;
			
		}
		return this.ST_StoreID + ST_Date + ST_Seq;	
		
		
	}

		/**
    Name             : getPlanQty
    Function         : Process the Class Validate
    Parameter        : CMData
    									 ST_ID;
    Return           : int;      success return DB_OK, failed return others;
    Author           : WangYue
    Last Update Date : 20001-4-22 14:56
    */
	public int getPlanQty(CMData data){
    String ST_SelectSql="select STORE_IN_DET_COUNT a " +
                        "from STORE_IN_DETAIL " +
                        "where MODEL_CODE= "+ CM_setSQLString(this.ST_ModelCode)+
                        " and STOR_REC_NO= "+ CM_setSQLString(this.ST_InId)+
                        " and STORE_BATCH_CODE= "+ CM_setSQLString(this.ST_BatId);

		CM_Log("getPlanQty:" + ST_SelectSql);
		
		try{
			ResultSet resSet1=data.DBSelect(ST_SelectSql);
			CM_Log("DBSelect");
			if(resSet1 == null){
				CM_Log("null!");
				return CM_DATANOTFOUND;
			}
			else{
				while(resSet1.next()){
					this.L_InQty=new Long(resSet1.getString("a"));
					CM_Log("selecterror!1");
					
				}
				return DB_OK;
			}
		}
		catch(SQLException e){
			CM_Log("DB SELECT ERROR!");
			return DB_ERROR;
		}

		
	}


}
