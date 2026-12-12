/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : Commodity.class   			                                       */
/*      Parent Class    : CMCBusObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a basic class of commodity																     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     */
/*                       Insert(CMData)																			         */
/*                       Update(CMData)																			         */
/*                       Delete(CMData)																			         */
/*                       Valid(CMData)																				         */
/*                                																									         */
/*      Creator         : liangchengguo                                                          */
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
import java.sql.*;
import java.util.*;


public  abstract class Commodity extends CMCBusObj  {
	protected String 	ST_ModelCode;  //品类编号
	protected String 	ST_ModelName;	 //品类名称
	public 	  String	ST_Data;			 //暂存字符型数据
	public 	  Float		F_Data;  			 //暂存数字型数据
	public 	  Vector   V_Data;				 //矢量表对象	
	

	
	public String getModelName(CMData data){
		
		if((this.ST_ModelCode.trim() =="") || this.ST_ModelCode == null)
			return null;
			
		ResultSet resSet;
		String ST_Sql = "SELECT MODEL_NAME FROM MODEL WHERE MODEL_CODE='" + 
					this.ST_ModelCode + "'";
	
		try{
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return null;
	    	if(!resSet.next()){
	    		return null;
	    	}
			this.ST_ModelName	= resSet.getString("MODEL_NAME");
		}
		catch (SQLException e)
		{
			//加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
			//CM_ERRORMSG = CM_GetMessage(ERROR_ID);
			return null;
		}	
		return this.ST_ModelName;
	}
	
	
		
	
}
