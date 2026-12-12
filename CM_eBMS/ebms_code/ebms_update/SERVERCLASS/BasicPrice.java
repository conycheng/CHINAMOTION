//==================================================================
//                                                                                           
//      Class IDCard      : ctAllShop.class   			            
//      Parent Class    : CMC	                                
//      Related Class   :                                           
//      Creator         : WanZhong                                                         
//      Create Date     : 2001-03-16                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel         : 		                     			
//      Remarks         :This is a Comm Class for Trans Data from 
//						EJB to Servlet.                                            
//                                                                  
//      Modification History                                        
//              Programmer    Date      Amendments                  
//              													
//                                 									
//                                									
//                                									
//              .....                                               
//      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.     
//==================================================================
package cm.ebms.cmc.cmcbusobj;
import java.io.*;
import cm.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.*;
import java.util.*;
public class BasicPrice  extends CMCBusObj 
		implements java.io.Serializable
{	
	public String  ST_StoreID;               //店面ID
	public String  ST_ModelCode;             //品类码
	public String  ST_ModelName;             //品类描述
	public Float   F_AccountPrice;           //结算价         
	public Float   F_BasicPrice;             //基本价格
	public String  ST_StoreName;             //店面名称
	public Boolean b_IsNew = new Boolean(true);           //是否是新的
	public String  ST_BeginDate;                //开始时间
	public String  ST_EndDate;                  //结束时间
	
	public  void setBeginDate(String ST_Input){
    this.ST_BeginDate=ST_Input;
  }
  public  String getBeginDate(){
    return this.ST_BeginDate;
  }
  public  void setEndDate(String ST_Input){
    this.ST_EndDate=ST_Input;
  }
  public  String getEndDate(){
    return this.ST_EndDate;
  }

	public  void setStoreID(String ST_Input){
    this.ST_StoreID=ST_Input;
  }
  public  void setModelCode(String ST_Input){
    this.ST_ModelCode=ST_Input;
  }
  public  void setModelName(String ST_Input){
    this.ST_ModelName=ST_Input;
  }
  public  void setAccountPrice(Float F_Input){
    this.F_AccountPrice = F_Input;
  }
  public  void setBasicPrice(Float F_Input){
    this.F_BasicPrice = F_Input;
  }
  public  void setStoreName(String ST_Input){
    this.ST_StoreName=ST_Input;
  }
  public  void setIsNew(Boolean ST_Input){
  	this.b_IsNew=ST_Input;
  }
  
  public  String getStoreID(){
    return this.ST_StoreID;
  }
  public  String getModelCode(){
    return this.ST_ModelCode;
  }
  public  String getModelName(){
    return this.ST_ModelName;
  }
  public Float getAccountPrice(){
    return this.F_AccountPrice;
  }
  public Float getBasicPrice(){
    return this.F_BasicPrice;
  }
  public  String getStoreName(){
    return this.ST_StoreName;
  }
  public Boolean getIsNew(){
    return this.b_IsNew;
  }
  
//==========================================================================
//Name:selectModelForPrice()
//Author:	WanZhong
//Date:		2001-04-05
//Discribtion:EJB's Romote Interface of Insert an Employee
//ReturnValue:ctSelectModel
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public int saveData(CMData data)
	{
		String ST_Sql;
		if(this.b_IsNew.booleanValue())
		{
			//INSERT一条新记录
			ST_Sql = "INSERT INTO BASIC_PRICE (MODEL_CODE,STOR_ID,"+
				"BASIC_UNITPRICE,ACCOUNT_UNITPRICE,BASIC_PRICE_BDATE) VALUES(" +
				CM_setSQLString(this.ST_ModelCode) + "," +
				CM_setSQLString(this.ST_StoreID) +"," +
				CM_setSQLString(this.F_BasicPrice) + "," +
				CM_setSQLString(this.F_AccountPrice) + ",SYSDATE)";
			CM_Log("In class"+ST_Sql);
			return data.DBExecute(ST_Sql) ;
		}
		else
		{
			//UPDATE原有的记录
			//如果UPDATE成功，将会有触发器对价格进行历史保存
			ST_Sql = "UPDATE BASIC_PRICE SET BASIC_UNITPRICE=" + CM_setSQLString(this.F_BasicPrice) 
			       + ",ACCOUNT_UNITPRICE=" +CM_setSQLString(this.F_AccountPrice) 
			       + ",BASIC_PRICE_BDATE=SYSDATE"+
					" WHERE STOR_ID = " + CM_setSQLString(this.ST_StoreID) +
					" AND MODEL_CODE = " + CM_setSQLString(this.ST_ModelCode);
			CM_Log("In class"+ST_Sql);
			return data.DBExecute(ST_Sql);
		}
		
	}
	
}