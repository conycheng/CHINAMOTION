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
//      Class IDCard    : ejbModelDesc.class   			            
//      Parent Class    : CMCEjb	                                
//      Related Class   :                                           
//      Creator         : liangchengguo                                                         
//      Create Date     : 2001-03-21                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel       : This Class for ModelDesc Management 		                     			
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
public class ejbModelDesc extends CMCEjb {
	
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
//Name:insModelDesc(ModelDesc modeldesc)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an ModelDesc
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult insModelDesc(ModelDesc modeldesc){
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
		result.i_result = modeldesc.Insert(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			data.DBClose();
		}
		
		data.DBCommit();
		data.DBClose();
		return result;
	}
//==========================================================================
//Name:updModelDesc(ModelDesc modeldesc)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an ModelDesc
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult updModelDesc(ModelDesc modeldesc){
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
		result.i_result = modeldesc.Update(data);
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
//Name:delModelDesc(ModelDesc modeldesc)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Delete an ModelDesc
//ReturnValue:ctResult
//			  ctResult.i_result : CM_OK--------successful
//			  			 		  Other--------unsuccessful
//==========================================================================		
	public ctResult delModelDesc(Vector V_StringID){		
		ModelDesc modeldesc = new ModelDesc();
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
			result.i_result = modeldesc.Delete(data,ST_ID);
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
	//Name:qryModelDesc(String ST_QryName,String ST_Logical,String ST_Input)
	//Author:	liangchengguo
	//Date:		2001-03-21
	//Discribtion:EJB's Romote Interface of Select an ModelDesc
	//ReturnValue:ctQryModelDesc
	//	ctQryModelDesc.i_result : CM_OK--------successful
	//			  		  	Other--------unsuccessful
	//	ctQryModelDesc.ST_ErrorMsg :Error Message
	//			  		  	
	//	ctQryModelDesc.V_ModelDesc: Select Result;
	//							
	//==========================================================================		
	public ctQryModelDesc qryModelDesc(String ST_QryName,String ST_Logical,String ST_Input){
		
		ctQryModelDesc result = new ctQryModelDesc();
		result.i_result = CM_OK;
		String ST_ColumnName;
		
		/*ST_ColumnName = CM_getColumnName(CM_MODEL_MODELDESC,ST_QryName);
		
		if(ST_ColumnName.equals(""))	
		{
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
			return result;
		}*/
							
		//Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			return result;
		}
		
		//Make SQL String
		String ST_Sql = "SELECT  MODEL_CODE_BIG,MODEL_CODE_BIG_DESC FROM MODEL_CODE_DESC";
    	//ST_Sql =" WHERE "+ST_Sql + ST_ColumnName + ST_Logical + "'"+ST_Input+"'";
    	
    	CM_Log("ejbModelDesc qryModelDesc sql is:"+ST_Sql);
    	
    	result.V_ModelDesc = new Vector();
    	
    	ModelDesc modeldesc;
    	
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
				modeldesc = new ModelDesc();
		 	    modeldesc.setModelCodeBig( resSet.getString("MODEL_CODE_BIG"));                         
		 	    modeldesc.setModelCodeBigDesc( resSet.getString("MODEL_CODE_BIG_DESC"));                         
              	//Add to Vector 
				result.V_ModelDesc.addElement(modeldesc);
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