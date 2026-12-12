package cm.ebms.cmc.cmcejb;
import java.sql.*;
import java.util.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
//==================================================================
//                                                                                             
//      Class IDCard    : ejbModelCode.class   			            
//      Parent Class    : CMCEjb	                                
//      Related Class   :                                           
//      Creator         : liangchengguo                                                         
//      Create Date     : 2001-03-21                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel       : This Class for ModelCode Management 		                     			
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
public class ejbModelCode extends CMCEjb {
	
//Error_Code Map Begin
	//This Code is in the DataBase 's table:SysMessage
	final String CM_MSG_DELERROR 			= "E7";
	final String CM_MSG_NOTINPUT 			= "E8";
	final String CM_MSG_DATACONNECTERROR 	= "F1";
	final String CM_MSG_UPDATEERROR			= "E9";
	final String CM_MSG_INSERTERROR			= "E10";
	final String CM_MSG_SYSTEMERROR			= "E1";
//Error_Code Map End		



//==========================================================================
//Name:insModelCode(ModelCode modelcode)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an ModelCode
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult insModelCode(ModelCode modelcode){
		ctResult result = new ctResult();
		result.i_result = CM_OK;
		//Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBClose();
			return result;
		}	
		//Begin Trans
		result.i_result = modelcode.Insert(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			data.DBClose();
		}
		
		data.DBCommit();
		data.DBClose();
		return result;
	}
//==========================================================================
//Name:updModelCode(ModelCode modelcode)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an ModelCode
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult updModelCode(ModelCode modelcode){
		ctResult result = new ctResult();
		result.i_result = CM_OK;
		//Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}	
		//Begin Trnas
		result.i_result = modelcode.Update(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_UPDATEERROR); 
			data.DBRollback();
			data.DBClose();
			return result;
		}		
		data.DBCommit();
		data.DBClose();
		return result;
	}
	
	
//==========================================================================
//Name:delModelCode(ModelCode modelcode)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Delete an ModelCode
//ReturnValue:ctResult
//			  ctResult.i_result : CM_OK--------successful
//			  			 		  Other--------unsuccessful
//==========================================================================		
	public ctResult delModelCode(Vector V_StringID){		
		ModelCode modelcode = new ModelCode();
		ctResult result = new ctResult();
		result.i_result = CM_OK;
		String ST_ID;
		
		//If an Empty Vector
		if(V_StringID.size() <1) {
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_NOTINPUT);
		}
		
		//Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		//Begin Trans
		for(int i = 0;i < V_StringID.size();i++)
		{
			ST_ID = (String) V_StringID.elementAt(i);
			result.i_result = modelcode.Delete(data,ST_ID);
			if(result.i_result != CM_OK){
				result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DELERROR);
				data.DBRollback();
				data.DBClose();
				return result;
			}
		}
		//Commit Trans
		data.DBCommit();
		data.DBClose();
		return result;
	}
//==========================================================================
//Name:qryModelCode(String ST_QryName,String ST_Logical,String ST_Input)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Select an ModelCode
//ReturnValue:ctQryModelCode
//	ctQryModelCode.i_result : CM_OK--------successful
//			  		  	Other--------unsuccessful
//	ctQryModelCode.ST_ErrorMsg :Error Message
//			  		  	
//	ctQryModelCode.V_ModelCode: Select Result;
//							
//==========================================================================		
	public ctQryModelCode qryModelCode(String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQryModelCode result = new ctQryModelCode();
		result.i_result = CM_OK;
		String ST_ColumnName;
		
		ST_ColumnName = CM_getColumnName(CM_MODEL_MODELCODE,ST_QryName);
		
		if(ST_ColumnName.equals(""))	
		{
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
			return result;
		}
							
		//Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			return result;
		}
		
		//Make SQL String
		String ST_Sql="SELECT MODEL_CODE,MODEL_NAME,MODEL_SPEC,MODEL_PRODUCER,MODEL_LARGE," + 
    	"MODEL_MIDDLE,MODEL_SMALL,MODEL_PROD_PLACE,MODEL_TYPE,MODEL_OUT_CODE," +
    	"MODEL_DESC,MODEL_UNIT,MODEL_BAK FROM MODEL WHERE  ";
    	ST_Sql = ST_Sql + ST_ColumnName + ST_Logical + "'"+ST_Input+"'"+"AND IF_DELETE !="+CM_DELETE;
    	
    	CM_Log("ejbModelCode qryModelCode sql is:"+ST_Sql);
    	
    	result.V_ModelCode = new Vector();
    	
    	ModelCode modelcode;
    	
    	int i_Count = 0;
    	ResultSet   resSet;
    	String  s1;
    	Integer s2;
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	//If SQL has Error
	    	if(resSet==null) {
	    		 result.i_result = CM_ERROR;
	    		 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
	    		 data.DBRollback();
	    		 data.DBClose();
				 return result;
			}
			
			while(resSet.next())
			{
				modelcode = new ModelCode();
					modelcode.setModelID		( resSet.getString("MODEL_CODE"));							
		 	    modelcode.setName		( resSet.getString("MODEL_NAME"));         
		 	    modelcode.setSpec		( resSet.getString("MODEL_SPEC"));         
                modelcode.setProductor	( resSet.getString("MODEL_PRODUCER"));       
                modelcode.setLargeCode	( resSet.getString("MODEL_LARGE"));        
                modelcode.setMiddleCode	( resSet.getString("MODEL_MIDDLE"));        
                modelcode.setSmallCode	( resSet.getString("MODEL_SMALL"));         
                modelcode.setProductPlace( resSet.getString("MODEL_PROD_PLACE"));   
                modelcode.setTypeCode	( resSet.getString("MODEL_TYPE"));         
                modelcode.setBarCode	( resSet.getString("MODEL_OUT_CODE"));     
                modelcode.setDetail		( resSet.getString("MODEL_DESC"));         
                modelcode.setUnit		( resSet.getString("MODEL_UNIT"));         
                modelcode.setBak		( resSet.getString("MODEL_BAK")); 
               
				//Add to Vector 
				result.V_ModelCode.addElement(modelcode);
			}
			
		}
		catch (SQLException e)
		{
			result.i_result = CM_SYSERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		data.DBCommit();
		data.DBClose();
		return result;			
	}	
	
}