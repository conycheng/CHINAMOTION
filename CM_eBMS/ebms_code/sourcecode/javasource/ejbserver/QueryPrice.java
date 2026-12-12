/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*
/*      Class Name      : Price.class
/*      Parent Class    : CmcbusObj
/*      Related Class   :
/*      Description     : Price
/*      Fields          :
/*      Methods         :
		fitThisPrice (Float f_inPrice)
		calResult(Float f_inPrice)
		setMaxPrice(Float f_inprice)
		setMinPrice(Float f_inprice)
		setMinRebat(Float f_inprice)
		setDiscount(Float f_inprice)
		setMinDiscount(Float f_inprice)
		setRebat(Float f_inprice)
		setBasePrice (Float f_inprice)
		getMaxPrice(Float f_inprice)
		getMinPrice(Float f_inprice)
		getMinRebat(Float f_inprice)
		getDiscount(Float f_inprice)
		getMinDiscount(Float f_inprice)
		getRebat(Float f_inprice)
		getBasePrice (Float f_inprice)

/*
/*      Creator         : Wanzhong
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

package cm.ebms.cmc.cmcbusobj;
import cm.ebms.cmc.*;
import cm.*;
import cm.ebms.*;
import java.sql.*;
public class QueryPrice extends  CMCBusObj  {
	public Integer I_SerialNo;			//询价序列号；
	public String ST_ModelCode;			//品类码；
	public String ST_InputDate;			//登记日期；
	public String ST_StoreId;				//仓库编号
	public String ST_ModelName;			//商品名称；
	public String ST_ValiateDate;		//登记有效期
	public String ST_Person;				//登记人员；
	public Float	F_MaxPrice;				//最高价位；
	public Float	F_MinPrice;				//最低价位；
	public Float	F_ActualPrice;		//实际价格；
	public String ST_Remark;				//备注信息；
	public String ST_Address;				//登记地点；

	public void setSerialNo(Integer I_Input){
		I_SerialNo=I_Input;
	}

	public Integer getSerialNo(){
		return I_SerialNo;
	}


///////////////////////////
	public void setModelCode(String ST_Input){
		ST_ModelCode=ST_Input;
	}

	public String getModelCode(){
		return ST_ModelCode;
	}


	///////////////////////////
	public void setStoreId(String ST_Input){
		ST_StoreId=ST_Input;
	}

	public String getStoreId(){
		return ST_StoreId;
	}


	///////////////////////////
	public void setModelName(String ST_Input){
		ST_ModelName=ST_Input;
	}

	public String getModelName(){
		return ST_ModelName;
	}









///////////////////////////
	public void setInputDate(String ST_Input){
		ST_InputDate=ST_Input;
	}

	public String getInputDate(){
		return ST_InputDate;
	}
	///////////////////////////
	public void setValiateDate(String ST_Input){
		ST_ValiateDate=ST_Input;
	}

	public String getValiateDate(){
		return ST_ValiateDate;
	}











	///////////////////////////
	public void setPerson(String ST_Input){
		ST_Person=ST_Input;
	}

	public String getPerson(){
		return ST_Person;
	}



	///////////////////////////
	public void setMaxPrice(Float F_Input){
		F_MaxPrice=F_Input;
	}

	public Float getMaxPrice(){
		return F_MaxPrice;
	}
	///////////////////////////
	public void setMinPrice(Float F_Input){
		F_MinPrice=F_Input;
	}

	public Float getMinPrice(){
		return F_MinPrice;
	}





	///////////////////////////
	public void setActualPrice(Float F_Input){
		F_ActualPrice=F_Input;
	}

	public Float getActualPrice(){
		return F_ActualPrice;
	}



	///////////////////////////
	public void setRemark(String ST_Input){
		ST_Remark=ST_Input;
	}

	public String getRemark(){
		return ST_Remark;
	}
	///////////////////////////
	public void setAddress(String ST_Input){
		ST_Address=ST_Input;
	}

	public String getAddress(){
		return ST_Address;
	}
























	public int  Insert (CMData data){
		String ST_Sql="INSERT INTO QUERY_REG(QUERY_REG_SN,PERS_USERNAME,STOR_ID,QUERY_REG_REAL_PRICE,QUERY_REG_HIGH_PRICE,QUERY_REG_LOW_PRICE,QUERY_REG_DATE,QUERY_REG_VALID_DATE,QUERY_REG_MARK"+
		") VALUES ( "+
		CM_setSQLString(I_SerialNo)+","+
		CM_setSQLString(ST_Person)+","+
		CM_setSQLString(ST_StoreId)+","+
		CM_setSQLString(F_ActualPrice)+","+
		CM_setSQLString(F_MaxPrice)+","+
		CM_setSQLString(F_MinPrice)+","+
		CM_setSQLStringDate(ST_InputDate)+","+
		CM_setSQLStringDate(ST_ValiateDate)+","+
		CM_setSQLString(ST_Remark)+" )";
		CM_Log(ST_Sql);
		if(data.DBExecute(ST_Sql) == CM_OK){
			return CM_OK;
		}else {
			return CM_ERROR;
		}
	}


	public int Update(CMData data){
		String ST_Sql="UPDATE QUERY_REG"+
									"SET QUERY_REG_REAL_PRICE = "+CM_setSQLString(F_ActualPrice)+","+
									"QUERY_REG_HIGH_PRICE ="+CM_setSQLString(F_MaxPrice)+","+
									"QUERY_REG_LOW_PRICE = "+	CM_setSQLString(F_MinPrice)+","+
									"QUERY_REG_VALID_DATE = "+CM_setSQLStringDate(ST_ValiateDate)+","+
									"QUERY_REG_PLACE = "+			CM_setSQLString(ST_Address) +
									" WHERE QUERY_REG_SN = "+CM_setSQLString(I_SerialNo);
									CM_Log(ST_Sql);
		if(data.DBExecute(ST_Sql) == CM_OK){
			return CM_OK;
		} else{
			return CM_ERROR;
		}
	}

	public int Delete(CMData data ,Integer I_Input){
		I_SerialNo=I_Input;
		return Delete(data);
	}

	public int Delete(CMData data){
		String ST_Sql="UPDATE SET IF_DELETE = "+CM_setSQLString(new Integer(CM_DELETED))+
									" WHERE QUERY_REG_SN = "+CM_setSQLString(I_SerialNo);
									CM_Log(ST_Sql);
		if(data.DBExecute(ST_Sql) == CM_OK){
			return CM_OK;
		} else{
			return CM_ERROR;
		}
	}


}
