package cm.ebms.cmc.cmcejb;
import java.sql.*;
import java.util.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.billdetail.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;

import server.cm.ebms.cmc.share.*;

import cm.ebms.cmc.cmctransobj.*;
import javax.ejb.*;

//==================================================================
//                                                                                           
//      Class IDCard    : ejbMobileNumberBean.class   			            
//      Parent Class    : CMCEjb	                                
//      Related Class   :                                           
//      Creator         : Wang Yue                                                  
//      Create Date     : 2001-04-03                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel       : This Class for Storelevel Management 		                     			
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
public class ejbMobileNumberBean extends CMCEjb  implements javax.ejb.SessionBean {

	private SessionContext ctx;
	private CACheck CACheck_User;
	// ---------------------------------------------------------------
	// SessionBean interface implementation
	public void ejbActivate()
	{
		// to do: code goes here.

	}

	public void ejbPassivate()
	{
		// to do: code goes here.

	}

	public void ejbRemove()
	{
		// to do: code goes here.

	}

	public void setSessionContext(SessionContext ctx)
	{
		this.ctx = ctx;

		// to do: code goes here.

	}

	// ---------------------------------------------------------------
	// create methods
	public void ejbCreate()
	{
		//CACheck_User=new CACheck("","","");
		this.CACheck_User=null;
	}

	public void ejbCreate(CACheck CACheck_User1)
	{
		this.CACheck_User=CACheck_User1;
	}

	public ejbMobileNumberBean(){
		}
	
	//Error_Code Map Begin
	//This Code is in the DataBase 's table:SysMessage
	final String CM_MSG_DELERROR 			= "ECK07";
	final String CM_MSG_NOTINPUT 			= "ECK08";
	final String CM_MSG_DATACONNECTERROR 	= "F1";
	final String CM_MSG_UPDATEERROR			= "ECK09";
	final String CM_MSG_INSERTERROR			= "ECK10";
	final String CM_MSG_SYSTEMERROR			= "ECK01";
	final String CM_MSG_SELECTERROR			= "ECK02";
	final String CM_MSG_DATAFOUNDERROR 	= "ECK05";	
	final String CM_MSG_BILLDELETEOK    = "ECK19";

	//Error_Code Map End	

	
//==========================================================================
//Name:qryMobileNumber(String ST_QryName,String ST_Logical,String ST_Input)
//Author:	Wang Yue<br>
//Date:		2001-04-03<br>
//Discribtion:根据条件查询入库单主表<br>
//ReturnValue:ctQryEmployee
//	ctQryEmployee.i_result : 
//								CM_OK--------successful
//			  		  	Other--------unsuccessful
//	ctQryEmployee.ST_ErrorMsg :Error Message
//			  		  	
//	ctQryEmployee.V_Employee: Select Result;
//							
//==========================================================================		

	public ctQryMobileNumber qryMobileNumber (String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQryMobileNumber result = new ctQryMobileNumber();
		result.i_result = CM_OK;
		System.out.println("Michael Jack's ejb logs..........0"+ST_QryName+ST_Logical+ST_Input);
		//Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		System.out.println("Michael Jack's ejb logs..........1");
		if(result.i_result != CM_OK){
			System.out.println("Michael Jack's ejb logs..........2");
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			return result;
		}
	  //Make SQL String
	  //
		String ST_Sql;
		ST_Sql = "SELECT a.GSM_NO,a.CHOOSE_PRICE,a.MEMO,b.STOR_ID "
						+"FROM GSM_NO a,GOODS_FIRST b "
						+" WHERE SUBSTR(a.GSM_NO,1,"+ST_Input.length()+") LIKE "
            + CM_setSQLString(ST_Input) 
            + " AND b.GOODS_SN = a.GSM_NO "
            + " AND (b.STOR_ID = '0' OR b.STOR_ID = "
            + CM_setSQLString(ST_QryName) + ")"
            + " AND b.GOODS_STATUS = 0";
    System.out.println(ST_Sql);
    result.V_MobileNumber = new Vector();
    MobileNumber mobilenumber;
    
    int i_Count = 0;
    ResultSet   resSet;
    try{
	  	resSet = data.DBSelect(ST_Sql);
	  	if(resSet==null) {
	  		 System.out.println("Michael Jack's ejb logs..........3");
	  		 result.i_result = CM_ERROR;
	  		 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
	  		 System.out.println(data.getDBError());
	  		 data.DBRollback();
	  		 data.DBClose();
			   return result;
			}
			while(resSet.next())
			{
				 mobilenumber = new MobileNumber();
				 mobilenumber.setMobileNumber(resSet.getString("GSM_NO"));
				 mobilenumber.setCharge(resSet.getString("CHOOSE_PRICE"));
				 mobilenumber.setCommen(resSet.getString("MEMO"));
				 mobilenumber.setStockID(resSet.getString("STOR_ID"));
				 System.out.println("testtest"+mobilenumber.getStockID());
				 result.V_MobileNumber.addElement(mobilenumber);
			}
		}
		catch (SQLException e)
		{
			result.i_result = CM_SYSERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
			System.out.println("Michael Jack's ejb logs..........7");
			CM_Log("SQLException:"+e);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		data.DBClose();
		return result;			
	}	

//==========================================================================
//Name:qryMobileBack(String ST_QryName,String ST_Logical,String ST_Input)
//Author:	Wang Yue<br>
//Date:		2001-04-03<br>
//Discribtion:根据条件查询入库单主表<br>
//ReturnValue:ctQryEmployee
//	ctQryEmployee.i_result : 
//								CM_OK--------successful
//			  		  	Other--------unsuccessful
//	ctQryEmployee.ST_ErrorMsg :Error Message
//			  		  	
//	ctQryEmployee.V_Employee: Select Result;
//							
//==========================================================================		

	public ctQryMobileNumber qryMobileBack (String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQryMobileNumber result = new ctQryMobileNumber();
		result.i_result = CM_OK;
		System.out.println("Michael Jack's ejb logs..........0"+ST_QryName+ST_Logical+ST_Input);
		//Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		System.out.println("Michael Jack's ejb logs..........1");
		if(result.i_result != CM_OK){
			System.out.println("Michael Jack's ejb logs..........2");
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			return result;
		}
	  //Make SQL String
	  //
		String ST_Sql;
		ST_Sql = "SELECT a.GSM_NO,a.CHOOSE_PRICE,a.MEMO,b.STOR_ID "
						+"FROM GSM_NO a,GOODS_FIRST b "
						+" WHERE SUBSTR(a.GSM_NO,1,"+ST_Input.length()+") LIKE "
            + CM_setSQLString(ST_Input) 
            + " AND b.GOODS_SN = a.GSM_NO "
            + " AND b.GOODS_STATUS = 0";
    System.out.println(ST_Sql);
    result.V_MobileNumber = new Vector();
    MobileNumber mobilenumber;
    
    int i_Count = 0;
    ResultSet   resSet;
    try{
	  	resSet = data.DBSelect(ST_Sql);
	  	if(resSet==null) {
	  		 System.out.println("Michael Jack's ejb logs..........3");
	  		 result.i_result = CM_ERROR;
	  		 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
	  		 System.out.println(data.getDBError());
	  		 data.DBRollback();
	  		 data.DBClose();
			   return result;
			}
			while(resSet.next())
			{
				 mobilenumber = new MobileNumber();
				 mobilenumber.setMobileNumber(resSet.getString("GSM_NO"));
				 mobilenumber.setCharge(resSet.getString("CHOOSE_PRICE"));
				 mobilenumber.setCommen(resSet.getString("MEMO"));
				 mobilenumber.setStockID(resSet.getString("STOR_ID"));
				 System.out.println("testtest"+mobilenumber.getStockID());
				 result.V_MobileNumber.addElement(mobilenumber);
			}
		}
		catch (SQLException e)
		{
			result.i_result = CM_SYSERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
			System.out.println("Michael Jack's ejb logs..........7");
			CM_Log("SQLException:"+e);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		data.DBClose();
		return result;			
	}

//==========================================================================
//Name:qrySelfNumber(String ST_QryName,String ST_Logical,String ST_Input)
//Author:	Wang Yue<br>
//Date:		2001-04-03<br>
//Discribtion:根据条件查询入库单主表,只查本网点的号码<br>
//ReturnValue:ctQryEmployee
//	ctQryEmployee.i_result : 
//								CM_OK--------successful
//			  		  	Other--------unsuccessful
//	ctQryEmployee.ST_ErrorMsg :Error Message
//			  		  	
//	ctQryEmployee.V_Employee: Select Result;
//							
//==========================================================================		

	public ctQryMobileNumber qrySelfNumber (String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQryMobileNumber result = new ctQryMobileNumber();
		result.i_result = CM_OK;
		System.out.println("Michael Jack's ejb logs..........0"+ST_QryName+ST_Logical+ST_Input);
		//Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		System.out.println("Michael Jack's ejb logs..........1");
		if(result.i_result != CM_OK){
			System.out.println("Michael Jack's ejb logs..........2");
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			return result;
		}
	  //Make SQL String
	  //
		String ST_Sql;
		ST_Sql = "SELECT a.GSM_NO,a.CHOOSE_PRICE,a.MEMO,b.STOR_ID "
						+"FROM GSM_NO a,GOODS_FIRST b "
						+" WHERE SUBSTR(a.GSM_NO,1,"+ST_Input.length()+") LIKE "
            + CM_setSQLString(ST_Input) 
            + " AND b.GOODS_SN = a.GSM_NO "
            + " AND (b.STOR_ID = '0' OR b.STOR_ID = "
            + CM_setSQLString(ST_QryName) + ")";
    System.out.println(ST_Sql);
    result.V_MobileNumber = new Vector();
    MobileNumber mobilenumber;
    
    int i_Count = 0;
    ResultSet   resSet;
    try{
	  	resSet = data.DBSelect(ST_Sql);
	  	if(resSet==null) {
	  		 System.out.println("Michael Jack's ejb logs..........3");
	  		 result.i_result = CM_ERROR;
	  		 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
	  		 System.out.println(data.getDBError());
	  		 data.DBRollback();
	  		 data.DBClose();
			   return result;
			}
			while(resSet.next())
			{
				 mobilenumber = new MobileNumber();
				 mobilenumber.setMobileNumber(resSet.getString("GSM_NO"));
				 mobilenumber.setCharge(resSet.getString("CHOOSE_PRICE"));
				 mobilenumber.setCommen(resSet.getString("MEMO"));
				 mobilenumber.setStockID(resSet.getString("STOR_ID"));
				 System.out.println("testtest"+mobilenumber.getStockID());
				 result.V_MobileNumber.addElement(mobilenumber);
			}
		}
		catch (SQLException e)
		{
			result.i_result = CM_SYSERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
			System.out.println("Michael Jack's ejb logs..........7");
			CM_Log("SQLException:"+e);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		data.DBClose();
		return result;			
	}

}