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
//      Class IDCard    : ejbCompany.class   			            
//      Parent Class    : CMCEjb	                                
//      Related Class   :                                           
//      Creator         : liangchengguo                                                         
//      Create Date     : 2001-03-21                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel       : This Class for Company Management 		                     			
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
public class ejbCompany extends CMCEjb {
	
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
//Name:insCompany(Company company)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an Company
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult insCompany(Company company){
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
		result.i_result = company.Insert(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			data.DBClose();
		}
		
		data.DBCommit();
		data.DBClose();
		return result;
	}
//==========================================================================
//Name:updCompany(Company company)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an Company
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult updCompany(Company company){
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
		result.i_result = company.Update(data);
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
//Name:delCompany(Company company)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Delete an Company
//ReturnValue:ctResult
//			  ctResult.i_result : CM_OK--------successful
//			  			 		  Other--------unsuccessful
//==========================================================================		
	public ctResult delCompany(Vector V_StringID){		
		Company company = new Company();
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
			result.i_result = company.Delete(data,ST_ID);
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
//Name:qryCompany(String ST_QryName,String ST_Logical,String ST_Input)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Select an Company
//ReturnValue:ctQryCompany
//	ctQryCompany.i_result : CM_OK--------successful
//			  		  	Other--------unsuccessful
//	ctQryCompany.ST_ErrorMsg :Error Message
//			  		  	
//	ctQryCompany.V_Company: Select Result;
//							
//==========================================================================		
	public ctQryCompany qryCompany(String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQryCompany result = new ctQryCompany();
		result.i_result = CM_OK;
		String ST_ColumnName;
		
		ST_ColumnName = CM_getColumnName(CM_MODEL_COMPANY,ST_QryName);
		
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
		String ST_Sql="SELECT COMP_ID,COM_COMP_ID,COMP_NAME,COMP_LEVEL,COMP_ADDRESS"
				+",COMP_TELE,COMP_FAX,COMP_EMAIL,COMP_MARK "
				+" FROM COMPANY WHERE  ";
    	ST_Sql = ST_Sql + ST_ColumnName + ST_Logical + "'"+ST_Input+"'"+"AND IF_DELETE !="+CM_DELETE;
    	
    	CM_Log("ejbCompany qryCompany sql is:"+ST_Sql);
    	
    	result.V_Company = new Vector();
    	
    	Company company;
    	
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
				company = new Company();
												
		 	    company.setNo( resSet.getString("COMP_ID"));                         
		 	    company.setUpNo( resSet.getString("COM_COMP_ID"));                         
                company.setName( resSet.getString("COMP_NAME"));                              
                company.setLevel( resSet.getString("COMP_LEVEL"));                           
                company.setAddress( resSet.getString("COMP_ADDRESS"));               
                company.setPhone( resSet.getString("COMP_TELE"));    
                company.setFax( resSet.getString("COMP_FAX"));
                company.setEmail( resSet.getString("COMP_EMAIL"));
                company.setRemark( resSet.getString("COMP_MARK"));
               
               
               
				//Add to Vector 
				result.V_Company.addElement(company);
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