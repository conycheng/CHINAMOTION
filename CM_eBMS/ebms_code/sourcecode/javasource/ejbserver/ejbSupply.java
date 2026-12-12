package cm.ebms.cmc.cmcejb;
import java.sql.*;
import java.util.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmcbusobj.partner.*;
import cm.ebms.cmc.cmctransobj.*;

//==================================================================
//                                                                                           
//      Class IDCard    : ejbSupply.class   			            
//      Parent Class    : CMCEjb	                                
//      Related Class   :                                           
//      Creator         : liangchengguo                                                         
//      Create Date     : 2001-03-21                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel       : This Class for Supply Management 		                     			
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
public class ejbSupply extends CMCEjb {
	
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
//Name:insSupply(Supply supply)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an Supply
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult insSupply(Supply supply){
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
		result.i_result = supply.Insert(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			data.DBClose();
		}
		
		data.DBCommit();
		data.DBClose();
		return result;
	}
//==========================================================================
//Name:updSupply(Supply supply)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an Supply
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult updSupply(Supply supply){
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
		result.i_result = supply.Update(data);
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
//Name:delSupply(Supply supply)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Delete an Supply
//ReturnValue:ctResult
//			  ctResult.i_result : CM_OK--------successful
//			  			 		  Other--------unsuccessful
//==========================================================================		
	public ctResult delSupply(Vector V_StringID){		
		Supply supply = new Supply();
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
			result.i_result = supply.Delete(data,ST_ID);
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
//Name:qrySupply(String ST_QryName,String ST_Logical,String ST_Input)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Select an Supply
//ReturnValue:ctQrySupply
//	ctQrySupply.i_result : CM_OK--------successful
//			  		  	Other--------unsuccessful
//	ctQrySupply.ST_ErrorMsg :Error Message
//			  		  	
//	ctQrySupply.V_Supply: Select Result;
//							
//==========================================================================		
	public ctQrySupply qrySupply(String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQrySupply result = new ctQrySupply();
		result.i_result = CM_OK;
		String ST_ColumnName;
		
		ST_ColumnName = CM_getColumnName(CM_MODEL_SUPPLY,ST_QryName);
		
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
		String ST_Sql;
        ST_Sql = "SELECT SUPPLY_ID,SUPPLY_LEVEL,SUPPLY_NAME,"
               + "SUPPLY_ADDRESS,SUPPLY_CORPORATION,SUPPLY_HUMAN,"
               + "SUPPLY_TELE,SUPPLY_FAX,SUPPLY_EMAIL,SUPPLY_MARK " 
               + " FROM SUPPLIER WHERE  ";
    	ST_Sql = ST_Sql + ST_ColumnName + ST_Logical + "'"+ST_Input+"'"+"AND IF_DELETE !="+CM_DELETE;
    	
    	CM_Log("ejbSupply qrySupply sql is:"+ST_Sql);
    	
    	result.V_Supply = new Vector();
    	
    	Supply supply;
    	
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
				supply = new Supply();
												
		 	    supply.setNo  		( resSet.getString("SUPPLY_ID"));           
		 	    supply.setName    	( resSet.getString("SUPPLY_NAME"));             
                supply.setLevel		( resSet.getString("SUPPLY_LEVEL"));               
                supply.setAddress   ( resSet.getString("SUPPLY_ADDRESS"));          
                supply.setContact   ( resSet.getString("SUPPLY_CORPORATION"));        
                supply.setLegal		( resSet.getString("SUPPLY_HUMAN"));          
                supply.setPhone     ( resSet.getString("SUPPLY_TELE"));         
                supply.setRemark    ( resSet.getString("SUPPLY_MARK"));         
				//Add to Vector 
				result.V_Supply.addElement(supply);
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