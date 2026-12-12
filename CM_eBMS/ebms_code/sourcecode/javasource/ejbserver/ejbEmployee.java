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
//      Class IDCard    : ejbEmployee.class   			            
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
public class ejbEmployee extends CMCEjb {
	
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
//Name:insEmployee(Employee employee)
//Author:	Leon Shi
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an Employee
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult insEmployee(Employee employee){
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
		result.i_result = employee.Insert(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			data.DBClose();
		}
		
		data.DBCommit();
		data.DBClose();
		return result;
	}
//==========================================================================
//Name:updEmployee(Employee employee)
//Author:	Leon Shi
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an Employee
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult updEmployee(Employee employee){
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
		result.i_result = employee.Update(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
		employee.Update(data);
		data.DBCommit();
		data.DBClose();
		return result;
	}
	
	
//==========================================================================
//Name:delEmployee(Employee employee)
//Author:	Leon Shi
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Delete an Employee
//ReturnValue:ctResult
//			  ctResult.i_result : CM_OK--------successful
//			  			 		  Other--------unsuccessful
//==========================================================================		
	public ctResult delEmployee(Vector V_StringID){		
		Employee employee = new Employee();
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
		
		PowerCheck power = new PowerCheck();
		//Begin Trans
		for(int i = 0;i < V_StringID.size();i++)
		{
			ST_ID = (String) V_StringID.elementAt(i);
			
			
			
			result.i_result = employee.Delete(data,ST_ID);
			if(result.i_result != CM_OK){
				result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DELERROR);
				data.DBRollback();
				data.DBClose();
				return result;
			}
			
			power.deleteUserInHashTable(ST_ID);
		}
		//Commit Trans
		data.DBCommit();
		data.DBClose();
		return result;
	}


//==========================================================================
//Name:qryEmployee(String ST_QryName,String ST_Logical,String ST_Input)
//Author:	Leon Shi
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Select an Employee
//ReturnValue:ctQryEmployee
//	ctQryEmployee.i_result : CM_OK--------successful
//			  		  	Other--------unsuccessful
//	ctQryEmployee.ST_ErrorMsg :Error Message
//			  		  	
//	ctQryEmployee.V_Employee: Select Result;
//							
//==========================================================================		
	public ctQryEmployee qryEmployee(String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQryEmployee result = new ctQryEmployee();
		result.i_result = CM_OK;
		String ST_ColumnName;
		
		ST_ColumnName = CM_getColumnName(CM_MODEL_EMPLOYEE,ST_QryName);
		if(ST_ColumnName.equals(""))	
		{
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = 
			CM_getSysMsg(CM_MSG_SYSTEMERROR);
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
		String ST_Sql = 
		
		ST_Sql = "SELECT ROLE_ID,COMP_ID,PERS_NAME,PERS_SEX," + 
    	"PERS_BIRTH,PERS_CODE,PERS_ADDRESS,PERS_TELE,PERS_DEPART," +
    	"PERS_POSITION,PERS_MARK,STOR_ID,PERS_USERNAME,PERS_PASSWD,EDUCATION,DOMICILE " +
    	" FROM EMPLOYEE WHERE ";
    	
    	ST_Sql = ST_Sql + ST_ColumnName + ST_Logical + "'"+ST_Input+"'"+"AND IF_DELETE !="+CM_DELETE;
    	
    	CM_Log("ejbEmployee qryEmployee sql is:"+ST_Sql);

    	
    	result.V_Employee = new Vector();
    	
    	Employee employee;
    	
    	int i_Count = 0;
    	
    	ResultSet   resSet;
    	String s1,s3;
    	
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
				employee = new Employee();
				
				employee.setActorID 	(resSet.getString("ROLE_ID"));
				employee.setCompID		(resSet.getString("COMP_ID"));
				employee.setName		(resSet.getString("PERS_NAME"));
				employee.setSex			(resSet.getString("PERS_SEX"));
				
				/*s1 =	resSet.getString("PERS_BIRTH");
                s3 =    CM_setSQLStringDate(s1);	
                employee.setBirthday(s3);	       		  //时间格式YYYY-MM-DD */
				
				
				employee.setBirthday	(resSet.getString("PERS_BIRTH"));
				employee.setIDCard		(resSet.getString("PERS_CODE"));
				employee.setAddress		(resSet.getString("PERS_ADDRESS"));
				employee.setTelNo		(resSet.getString("PERS_TELE"));
				employee.setDepart		(resSet.getString("PERS_DEPART"));
				employee.setPosition	(resSet.getString("PERS_POSITION"));
				employee.setRemark		(resSet.getString("PERS_MARK"));
				employee.setTransitID	(resSet.getString("STOR_ID"));
				employee.setID			(resSet.getString("PERS_USERNAME"));
				employee.setPwd			(resSet.getString("PERS_PASSWD"));
				employee.setEducation	(resSet.getString("EDUCATION"));
				employee.setDomicile	(resSet.getString("DOMICILE"));
				
				
				
				//Add to Vector 
				result.V_Employee.addElement(employee);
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