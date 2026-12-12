//==================================================================
//                                                                                           
//      Class IDCard    : ModelCode.class   			            
//      Parent Class    : CMCBusObj	                                
//      Related Class   :                                           
//      Creator         : Leon Shi                                                         
//      Create Date     : 2001-03-26                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel         : 		                     			
//      Remarks         :                                           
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
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import java.sql.*;
import java.io.*;
public class ModelCode extends  CMCBusObj  {
	
	//Attribute
	private String ST_ModelID;
	private String ST_Name;
	private String ST_Spec;
	private String ST_Productor;
	private String ST_LargeCode;
	private String ST_MiddleCode;
	private String ST_SmallCode;
	private String ST_ProductPlace;
	private String ST_TypeCode;
	private String ST_BarCode;
	private String ST_Detail;
	private String ST_Unit;
	private String ST_Bak;
	private String Unit_Price;
  private Integer I_IfDelete;	
//===============================================================
//			Get&Set
//===============================================================
	//set and get I_IfDelete method
	public void setIfDelete(Integer IfDelete){
		I_IfDelete=IfDelete;
	}
	public Integer getIfDelete(){
		return I_IfDelete;
	}

  public String getUnit_Price(){
		return this.Unit_Price;
	}
	public void setUnit_Price(String ST_Input){
			this.Unit_Price = ST_Input;
	}

	public String getModelID(){
		return this.ST_ModelID;
	}
	public void setModelID(String ST_Input){
			this.ST_ModelID = ST_Input;
	}

	public String getName(){
		return this.ST_Name;
	}
	public void setName(String ST_Input){
			this.ST_Name = ST_Input;
	}
	
	public String getSpec(){
		return this.ST_Spec;
	}
	public void setSpec(String ST_Input){
			this.ST_Spec = ST_Input;
	}
	
	public String getProductor(){
		return this.ST_Productor;
	}
	public void setProductor(String ST_Input){
			this.ST_Productor = ST_Input;
	}
	
	public String getLargeCode(){
		return this.ST_LargeCode;
	}
	public void setLargeCode(String ST_Input){
			this.ST_LargeCode = ST_Input;
	}
	
	public String getMiddleCode(){
		return this.ST_MiddleCode;
	}
	public void setMiddleCode(String ST_Input){
			this.ST_MiddleCode = ST_Input;
	}
	
	public String getSmallCode(){
		return this.ST_SmallCode;
	}
	public void setSmallCode(String ST_Input){
			this.ST_SmallCode = ST_Input;
	}
	
	public String getProductPlace(){
		return this.ST_ProductPlace;
	}
	public void setProductPlace(String ST_Input){
			this.ST_ProductPlace = ST_Input;
	}
	
	public String getTypeCode(){
		return this.ST_TypeCode;
	}
	public void setTypeCode(String ST_Input){
			this.ST_TypeCode = ST_Input;
	}
	
	public String getBarCode(){
		return this.ST_BarCode;
	}
	public void setBarCode(String ST_Input){
			this.ST_BarCode = ST_Input;
	}
	
	public String getDetail(){
		return this.ST_Detail;
	}
	public void setDetail(String ST_Input){
			this.ST_Detail = ST_Input;
	}
	
	public String getUnit(){
		return this.ST_Unit;
	}
	public void setUnit(String ST_Input){
			this.ST_Unit = ST_Input;
	}
	
	public String getBak(){
		return this.ST_Bak;
	}
	public void setBak(String ST_Input){
			this.ST_Bak = ST_Input;
	}
//=============================================================================
//IDCard:ModelCode.getDetail(CMData data)
//Author:	Leon Shi
//Date:		2001-03-26
//Discribtion:
//			取品类编码详细信息
//ReturnValue:CM_OK---------successful
//			  CM_ERROR-----System ERROR
//==============================================================================		
    public int getDetail(CMData data){
    	String ST_Sql;
    	String s;
    	ST_Sql = "SELECT MODEL_NAME,MODEL_SPEC,MODEL_PRODUCER,MODEL_LARGE," + 
    	"MODEL_MIDDLE,MODEL_SMALL,MODEL_PROD_PLACE,MODEL_TYPE,MODEL_OUT_CODE," +
    	"MODEL_DESC,MODEL_UNIT,IF_DELETE,MODEL_BAK FROM MODEL WHERE MODEL_CODE='" + this.ST_ModelID + "'";
    	
    	CM_Log("ModelCode getdetail sql is:"+ST_Sql);
    	ResultSet   resSet;
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return CM_ERROR;
	    	if(!resSet.next()){
	    		return CM_NOTFIND;
	    	}
	    		    	
			this.ST_Name		= resSet.getString("MODEL_NAME");
			this.ST_Spec		= resSet.getString("MODEL_SPEC");
			this.ST_Productor	= resSet.getString("MODEL_PRODUCER");
			this.ST_LargeCode	= resSet.getString("MODEL_LARGE");
			this.ST_MiddleCode	= resSet.getString("MODEL_MIDDLE");
			this.ST_SmallCode	= resSet.getString("MODEL_SMALL");
			this.ST_ProductPlace= resSet.getString("MODEL_PROD_PLACE");
			this.ST_TypeCode	= resSet.getString("MODEL_TYPE");
			this.ST_BarCode		= resSet.getString("MODEL_OUT_CODE");
			this.ST_Detail		= resSet.getString("MODEL_DESC");
			this.ST_Unit		= resSet.getString("MODEL_UNIT");
			this.ST_Bak			= resSet.getString("MODEL_BAK");
			s = resSet.getString("IF_DELETE");
			//IDD_Detail.setQty((s != null) ? new Long(s) : null);
			this.I_IfDelete		= (s != null) ? new Integer(s) : null;
					}
		catch (SQLException e)
		{
			data.DBRollback();
			data.DBClose();
			return CM_ERROR;
		}
		return CM_OK;
	}
	
	
	public int getDetail(CMData data,String ST_ID){
		this.ST_ModelID = ST_ID;
		if(getDetail(data) != CM_OK)
			return CM_ERROR;
		return CM_OK;
	}
	
//=============================================================================
//Name:Insert(CMData data)
//		 Updata(CMData data)
//		 Delete(CMData data,String ST_ID)
//Author:	Leon Shi
//Date:		2001-03-07
//Discribtion:DataBase Operation :Update Delete Insert.
//ReturnValue:CM_OK---------successful
//			CM_ERROR-----System ERROR
//==============================================================================    
	public int Insert(CMData data){
		if(this.ST_ModelID == null) return CM_IDEMPTY;
		if(this.ST_ModelID.trim() == "") return CM_IDEMPTY;
		
		String ST_Sql = "INSERT INTO MODEL (MODEL_CODE,MODEL_NAME,MODEL_SPEC," + 
		"MODEL_PRODUCER,MODEL_LARGE,MODEL_MIDDLE,MODEL_SMALL,MODEL_PROD_PLACE," + 
		"MODEL_TYPE,MODEL_OUT_CODE,MODEL_DESC,MODEL_UNIT,MODEL_BAK ) VALUES(";
		
		
    	ST_Sql = ST_Sql  + CM_setSQLString(this.ST_ModelID);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Name);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Spec);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Productor);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_LargeCode);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_MiddleCode);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_SmallCode);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_ProductPlace);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_TypeCode);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_BarCode);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Detail);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Unit);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Bak);
		ST_Sql = ST_Sql + ")";
		
		CM_Log("ModelCode insert sql is:"+ST_Sql);
		
		if (data.DBExecute(ST_Sql) != CM_OK)
		{
			CM_Log(data.getDBError());
			data.DBRollback();
			data.DBClose();
			return CM_ERROR;
		}
		else
			return CM_OK;
	}
	
	public int Update(CMData data){
		
		if(this.ST_ModelID == null) return CM_IDEMPTY;
		if(this.ST_ModelID.trim() == "") return CM_IDEMPTY;
		 
		String ST_Sql = "UPDATE MODEL ";
		ST_Sql = ST_Sql + "SET MODEL_NAME=" +		CM_setSQLString(this.ST_Name);
		ST_Sql = ST_Sql + ",MODEL_SPEC=" + 			CM_setSQLString(this.ST_Spec);
		ST_Sql = ST_Sql + ",MODEL_PRODUCER=" + 		CM_setSQLString(this.ST_Productor);
		ST_Sql = ST_Sql + ",MODEL_LARGE=" + 		CM_setSQLString(this.ST_LargeCode);
		ST_Sql = ST_Sql + ",MODEL_MIDDLE=" + 		CM_setSQLString(this.ST_MiddleCode);
		ST_Sql = ST_Sql + ",MODEL_SMALL=" + 		CM_setSQLString(this.ST_SmallCode);
		ST_Sql = ST_Sql + ",MODEL_PROD_PLACE=" + 	CM_setSQLString(this.ST_ProductPlace);
		ST_Sql = ST_Sql + ",MODEL_TYPE=" + 			CM_setSQLString(this.ST_TypeCode);
		ST_Sql = ST_Sql + ",MODEL_OUT_CODE=" + 		CM_setSQLString(this.ST_BarCode);
		ST_Sql = ST_Sql + ",MODEL_DESC=" + 			CM_setSQLString(this.ST_Detail);
		ST_Sql = ST_Sql + ",MODEL_UNIT=" + 			CM_setSQLString(this.ST_Unit);
//		ST_Sql = ST_Sql + ",MODEL_BAK=" + 			CM_setSQLString(this.Bak);
		ST_Sql = ST_Sql + " WHERE MODEL_CODE=" + 	CM_setSQLString(this.ST_ModelID);
		
		CM_Log("ModelCode Update sql is:"+ST_Sql);
		
		if (data.DBExecute(ST_Sql) != CM_OK)
		{
			System.out.println(data.getDBError());
			data.DBRollback();
			data.DBClose();
			return CM_ERROR;
		}
		else
			return CM_OK;

		
	}
	
	public int Delete(CMData data){
		
		if(this.ST_ModelID == null) return CM_IDEMPTY;
		if(this.ST_ModelID.trim() == "") return CM_IDEMPTY;
		 
		String ST_Sql = "DELETE FROM MODEL WHERE MODEL_CODE = '";
		ST_Sql = ST_Sql + this.ST_ModelID + "'";
				
		CM_Log("ModelCode Delete sql is:"+ST_Sql);
		
		if (data.DBExecute(ST_Sql) != CM_OK){
			
			ST_Sql = "UPDATE MODEL SET IF_DELETE="+CM_DELETE+" WHERE MODEL_CODE = '";
			ST_Sql = ST_Sql + this.ST_ModelID + "'";
			
			CM_Log("ModelCode ifdelete  sql is:"+ST_Sql);
			
			if (data.DBExecute(ST_Sql) != CM_OK)
			{                                   
			data.DBRollback();                  
			return CM_ERROR;                    
			}           
			return CM_OK;
			}
		else{
			return CM_OK;}
	}
	
	public int Delete(CMData data, String ST_ID){
		this.ST_ModelID = ST_ID;
		return Delete(data);
	}
	
	
}
