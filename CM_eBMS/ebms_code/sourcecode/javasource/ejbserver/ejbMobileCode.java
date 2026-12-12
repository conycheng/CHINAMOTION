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
//      Class IDCard    : ejbMobileCode.class   			            
//      Parent Class    : CMCEjb	                                
//      Related Class   :                                           
//      Creator         : Leon Shi                                                         
//      Create Date     : 2001-03-21                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel       : This Class for Employee Management 		                     			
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
public class ejbMobileCode extends CMCEjb {
	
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
//Name:qryMobileCode(String ST_QryValue)
//Author:	zhang guihua
//Date:		2002-07-21
//Discribtion:EJB's Romote Interface of Select an Mobile's modelcode
//ReturnValue:String (all modelcode)
//	ctQryMobileCode.i_result : 
//  								CM_OK--------successful
//			  		  		Other--------unsuccessful
//	ctQryMobileCode.ST_ErrorMsg:Error Message
//			  		  	
//	ctQryMobileCode.V_ModelCodes: Select Result;
//							
//==========================================================================		
	public ctQryMobileCode qryMobileCode(String ST_QryValue){
		ctQryMobileCode result = new ctQryMobileCode();
		result.i_result = CM_OK;
		//Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			return result;
		}
		
		//Make SQL String
		String strFieldName = "GOODS_SN";
		String ST_Sql="select " + strFieldName + " from RETAIL_GOODS_DETAIL where RETAIL_TRAN_SN=";
		ST_Sql += "'" + ST_QryValue + "'";
    result.V_ModelCodes = new Vector();
    ResultSet   resSet;

    int i_Count = 0;
    try{
	  	resSet = data.DBSelect(ST_Sql);
	  	//If SQL has Error
	  	if(resSet==null) {
	  		result.i_result = CM_ERROR;
	  		result.ST_ErrorMsg = CM_getSysMsg("PE18");
	  		data.DBRollback();
	  		data.DBClose();
			  return result;
		  }
			while(resSet.next())
			{
				String strTrmp1="";
				strTrmp1=resSet.getString(strFieldName);
				result.V_ModelCodes.addElement(strTrmp1);
		  }		
		}
		catch (SQLException e)
		{
			result.i_result = CM_SYSERROR;
			result.ST_ErrorMsg = CM_getSysMsg("E15");
			data.DBRollback();
			data.DBClose();
			return result;
		}
		data.DBCommit();
		data.DBClose();
		return result;			
		}

//==========================================================================
//Name:qryInvoicePrintState(String ST_AccountId)//ST_AccountId--½»Ò×±àºÅ
//Author:	zhang guihua
//Date:		2002-07-21
//Discribtion:EJB's Romote Interface of Select an Mobile's modelcode
//ReturnValue:String (all modelcode)
//	ctQryMobileCode.i_result : 
//  								false------no  printed
//			  		  		true-------had printed
//							
//==========================================================================		
	public boolean qryInvoicePrintState(String ST_AccountId){
		boolean bRtn = true;
		//Connect Data					
		CMData data = new CMData();
		if(data.DBConnect() != CM_OK)
			return false;
		
		//Make SQL String
		String ST_Sql="select * from INVOICE where RETAIL_TRAN_NO=";
		ST_Sql += "'" + ST_AccountId + "'";
		//System.out.println(ST_Sql);
    ResultSet   resSet;
    try{
	  	resSet = data.DBSelect(ST_Sql);
	  	//If SQL has Error
	  	if(resSet==null) {
	  		data.DBRollback();
	  		data.DBClose();
			  return bRtn ;
		  }
			if(resSet.next())	bRtn = false;
		}
		catch (SQLException e)
		{
			data.DBRollback();
			data.DBClose();
			return bRtn ;
		}
		data.DBCommit();
		data.DBClose();
		return bRtn ;			
		}
}
