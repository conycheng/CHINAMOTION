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
//      Class IDCard    : ejbFunction.class   			            
//      Parent Class    : CMCEjb	                                
//      Related Class   :                                           
//      Creator         : liangchengguo                                                         
//      Create Date     : 2001-03-21                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel       : This Class for Function Management 		                     			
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
public class ejbFunction extends CMCEjb {
	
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
//Name:insFunction(Function function)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an Function
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult insFunction(Function function){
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
		result.i_result = function.Insert(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			data.DBClose();
		}
		
		data.DBCommit();
		data.DBClose();
		return result;
	}
//==========================================================================
//Name:updFunction(Function function)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an Function
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult updFunction(Function function){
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
		result.i_result = function.Update(data);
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
//Name:delFunction(Function function)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Delete an Function
//ReturnValue:ctResult
//			  ctResult.i_result : CM_OK--------successful
//			  			 		  Other--------unsuccessful
//==========================================================================		
	public ctResult delFunction(Hashtable  Hs_Function){
		
		Vector  V_StringID=new  Vector();
		Function function = new Function();
		ctResult result = new ctResult();
		CMData data = new CMData();
		
		
		result.i_result = CM_OK;
		
		String ST_ID,ST_Func;
	
		
		//Connect the Data Pool
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
				
	for (int j=0;j<Hs_Function.size();j++){
		
		V_StringID=(Vector)Hs_Function.get(new Integer(j));	
			 
			
		//If an Empty Vector
		if(V_StringID.size() <1) {
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_NOTINPUT);
		}
		
		
		ST_ID = (String) V_StringID.elementAt(0);
		ST_Func = (String) V_StringID.elementAt(1);
		
		
		//Begin Trans
		function.setFuncCode(ST_Func);
		result.i_result = function.Delete(data,ST_ID);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DELERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
	
		
		
		//for(int i = 0;i < V_StringID.size();i++)
		//{
		//}	
	}	
	  
		//Commit Trans
		data.DBCommit();
		data.DBClose();
		return result;
	}
//==========================================================================
//Name:qryFunction(String ST_QryName,String ST_Logical,String ST_Input)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Select an Function
//ReturnValue:ctQryFunction
//	ctQryFunction.i_result : CM_OK--------successful
//			  		  	Other--------unsuccessful
//	ctQryFunction.ST_ErrorMsg :Error Message
//			  		  	
//	ctQryFunction.V_Function: Select Result;
//							
//==========================================================================		
	public ctQryFunction qryFunction(String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQryFunction result = new ctQryFunction();
		result.i_result = CM_OK;
		String ST_ColumnName;
		
		ST_ColumnName = CM_getColumnName(CM_MODEL_FUNCTION,ST_QryName);
		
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
    	ST_Sql = "SELECT  RIGHTS.ROLE_ID,RIGHTS.FUNC_CODE,FUNCTION.FUNC_TYPE,"+   
    		     "FUNCTION.FUNC_DESC,FUNCTION.FUNC_TEAM,RIGHTS.FUNC_LEVEL "+  
   				 "FROM FUNCTION,RIGHTS  "+ 
                 "WHERE ( rights.func_code = function.func_code (+))  and  ";
    	
    	ST_Sql = ST_Sql + ST_ColumnName + ST_Logical + "'"+ST_Input+"'";
    	
    	CM_Log("ejbFunction qryFunction sql is:"+ST_Sql);
    	
    	result.V_Function = new Vector();
    	
    	Function function;
    	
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
				function = new Function();
												
		 	    function.setRoleID     	( resSet.getString("ROLE_ID"));                         
		 	    function.setFuncCode    ( resSet.getString("FUNC_CODE"));                         
                
                s1	=	resSet.getString("FUNC_TYPE");
                s2 = (s1 != null) ? new Integer(s1) : new Integer(0);	
                function.setFuncType(s2);
                           
                                           
                function.setFuncName	( resSet.getString("FUNC_DESC"));                           
                function.setFuncTeam	(resSet.getString("FUNC_TEAM"));               
                
                s1	=	resSet.getString("FUNC_LEVEL");
                s2 = (s1 != null) ? new Integer(s1) : new Integer(0);	
                function.setFuncLevel(s2);
                
                               
				//Add to Vector 
				result.V_Function.addElement(function);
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
	
	
	
	
	
	
	public ctQryFunction getTeam(){
		
		ctQryFunction result = new ctQryFunction();
		result.i_result = CM_OK;
		String ST_ColumnName;
		
					
		//Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			return result;
		}
		
		//Make SQL String
		String ST_Sql;
    	ST_Sql = "SELECT DISTINCT FUNC_TEAM "+  
   				 "FROM FUNCTION  ORDER BY FUNC_TEAM ";
                 
    	
    	CM_Log("ejbFunction getTeam sql is:"+ST_Sql);
    	
    	result.V_Function = new Vector();
    	
    	//Function function;
    	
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
				
                
                s1	=	resSet.getString("FUNC_TEAM");
                               
                               
				//Add to Vector 
				result.V_Function.addElement(s1);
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
	
	
	
	
	
	
	
	
	
	
	public ctQryFunction getCode(String ST_Input){
		
		String ST_Logical="=";
		
		ctQryFunction result = new ctQryFunction();
		result.i_result = CM_OK;
		String ST_ColumnName;
		
		ST_ColumnName ="FUNC_TEAM";
		
					
		//Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			return result;
		}
		
		//Make SQL String
		String ST_Sql;
    	ST_Sql = "SELECT DISTINCT FUNC_CODE FROM FUNCTION "+ 
                 "WHERE  ";
    	ST_Sql = ST_Sql + ST_ColumnName + ST_Logical + "'"+ST_Input+"'";
    	ST_Sql = ST_Sql+" ORDER BY FUNC_CODE";
    	
    	CM_Log("ejbFunction getCode sql is:"+ST_Sql);
    	
    	
    	result.V_Function = new Vector();
    	
    	    	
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
				
                
                s1	=	resSet.getString("FUNC_CODE");
                            
               
				result.V_Function.addElement(s1);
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
	
	
	
	
	
	
	
	public ctQryFunction getDesc(String ST_Input){
		
		String ST_Logical="=";
		
		ctQryFunction result = new ctQryFunction();
		result.i_result = CM_OK;
		String ST_ColumnName;
		
		ST_ColumnName ="FUNC_CODE";
		
					
		//Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			return result;
		}
		
		//Make SQL String
		String ST_Sql;
    	ST_Sql = "SELECT FUNC_DESC FROM FUNCTION "+ 
                 "WHERE  ";
    	ST_Sql = ST_Sql + ST_ColumnName + ST_Logical + "'"+ST_Input+"'";
    	CM_Log("ejbFunction getDesc sql is:"+ST_Sql);
    	
    	
    	result.V_Function = new Vector();
    	
    	    	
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
				
                
                s1	=	resSet.getString("FUNC_DESC");
                            
               
				result.V_Function.addElement(s1);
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