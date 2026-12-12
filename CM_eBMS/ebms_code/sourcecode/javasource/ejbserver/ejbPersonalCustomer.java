package cm.ebms.cmc.cmcejb;
import java.sql.*;
import java.util.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.customer.*;
//==================================================================
//                                                                                           
//      Class IDCard    : ejbPersonalCustomer.class   			            
//      Parent Class    : CMCEjb	                                
//      Related Class   :                                           
//      Creator         : liangchengguo                                                         
//      Create Date     : 2001-03-21                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel       : This Class for PersonalCustomer Management 		                     			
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
public class ejbPersonalCustomer extends CMCEjb {
	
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
//Name:insPersonalCustomer(PersonalCustomer personalcustomer)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an PersonalCustomer
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult insPersonalCustomer(PersonalCustomer personalcustomer,String ST_Type){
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
		
		//store type
		personalcustomer.setType(ST_Type);
		
		//Begin Trans
		result.i_result = personalcustomer.Insert(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			data.DBClose();
		}
		
		data.DBCommit();
		data.DBClose();
		return result;
	}
//==========================================================================
//Name:updPersonalCustomer(PersonalCustomer personalcustomer)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an PersonalCustomer
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult updPersonalCustomer(PersonalCustomer personalcustomer,String ST_Type){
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
		
		//store type
		personalcustomer.setType(ST_Type);
		
		
		
		//Begin Trnas
		result.i_result = personalcustomer.Update(data);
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
//Name:delPersonalCustomer(PersonalCustomer personalcustomer)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Delete an PersonalCustomer
//ReturnValue:ctResult
//			  ctResult.i_result : CM_OK--------successful
//			  			 		  Other--------unsuccessful
//==========================================================================		
	public ctResult delPersonalCustomer(Vector V_StringID,String ST_Type){		
		PersonalCustomer personalcustomer = new PersonalCustomer();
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
		
		//store type
		personalcustomer.setType(ST_Type);
		
		
		//Begin Trans
		for(int i = 0;i < V_StringID.size();i++)
		{
			ST_ID = (String) V_StringID.elementAt(i);
			result.i_result = personalcustomer.Delete(data,ST_ID);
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
//Name:qryPersonalCustomer(String ST_QryName,String ST_Logical,String ST_Input)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Select an PersonalCustomer
//ReturnValue:ctQryPersonalCustomer
//	ctQryPersonalCustomer.i_result : CM_OK--------successful
//			  		  	Other--------unsuccessful
//	ctQryPersonalCustomer.ST_ErrorMsg :Error Message
//			  		  	
//	ctQryPersonalCustomer.V_PersonalCustomer: Select Result;
//							
//==========================================================================		
	public ctQryPersonalCustomer qryPersonalCustomer(String ST_QryName,
				String ST_Logical,String ST_Input,String ST_Type)
	{
		ctQryPersonalCustomer result = new ctQryPersonalCustomer();
		result.i_result = CM_OK;
		String ST_ColumnName;
		
		ST_ColumnName = CM_getColumnName(CM_MODEL_PERSONALCUSTOMER,ST_QryName);
		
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
		String ST_Sql= "SELECT CUST_ID,CUST_MEMB_ID,CUST_NAME,CUST_SEX,"
		       + "CUST_AGE,CUST_TELE,CUST_TRAN_TYPE,CUST_TRAN_BILL,"
		       + "CUST_TRAN_COUNT,CUST_TRAN_AMOUNT,TO_CHAR(CUST_MEM_DATE,'YYYY-MM-DD') CUST_MEM_DATEa,"
		       + "CUST_ADDRESS,CUST_MARK,CUST_IDCARD,CUST_CAREER,"
		       + "CUST_MARRIED,CUST_TYPE "
		       + " FROM CUSTOMER WHERE ";
    	ST_Sql = ST_Sql + ST_ColumnName + ST_Logical + "'"+ST_Input+"'  AND  CUST_TYPE='"+ST_Type+"'"+"AND IF_DELETE !="+CM_DELETE;
    	
    	CM_Log("ejbPersonalCustomer qryPersonalCustomer sql is:"+ST_Sql);
    	
    	result.V_PersonalCustomer = new Vector();
    	
    	PersonalCustomer personalcustomer;
    	
    	int i_Count = 0;
    	ResultSet   resSet;
    	String  s1;
    	String  s3;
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
				personalcustomer = new PersonalCustomer();
												
		 	    personalcustomer.setID(resSet.getString("CUST_ID"));                    
		 	    personalcustomer.setName(resSet.getString("CUST_NAME"));                      
                personalcustomer.setIDCard(resSet.getString("CUST_IDCARD"));                       
                personalcustomer.setTelNo(resSet.getString("CUST_TELE"));                      
                personalcustomer.setAddress(resSet.getString("CUST_ADDRESS"));                     
                personalcustomer.setCareer(resSet.getString("CUST_CAREER"));                  
                personalcustomer.setMarried(resSet.getString("CUST_MARRIED"));             
                personalcustomer.setSex(resSet.getString("CUST_SEX"));                 
                personalcustomer.setRemark(resSet.getString("CUST_MARK"));                
                
                CM_Log("you  hhhhhhhhhhhhhhhhhhhhh++++++++++aaa");
                s1	=	resSet.getString("CUST_AGE");
                s2 = (s1 != null) ? new Integer(s1) : new Integer(0);	
                personalcustomer.setAge(s2);	       		  //年龄i
                CM_Log("you  hhhhhhhhhhhhhhhhhhhhh++++++++++bbb");
                
             
                personalcustomer.setMembID(resSet.getString("CUST_MEMB_ID"));             
                
                
                /*s1 =	resSet.getString("CUST_MEM_DATE");
                s3 =    CM_setSQLStringDate(s1);	
                personalcustomer.setMemDate(s3);	       		  //时间格式YYYY-MM-DD */
               
                
                
                
                
                personalcustomer.setMemDate(resSet.getString("CUST_MEM_DATEa"));            
							
				personalcustomer.setType(resSet.getString("CUST_TYPE"));
				
				
				//Add to Vector 
				result.V_PersonalCustomer.addElement(personalcustomer);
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