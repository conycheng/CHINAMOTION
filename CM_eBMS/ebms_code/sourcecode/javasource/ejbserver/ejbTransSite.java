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
//      Class IDCard    : ejbTransSite.class   			            
//      Parent Class    : CMCEjb	                                
//      Related Class   :                                           
//      Creator         : liangchengguo                                                         
//      Create Date     : 2001-03-21                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel       : This Class for TransSite Management 		                     			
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
public class ejbTransSite extends CMCEjb {
	
//Error_Code Map Begin
	//This Code is in the DataBase 's table:SysMessage
	final String CM_MSG_DELERROR 			= "E7";
	final String CM_MSG_NOTINPUT 			= "E8";
	final String CM_MSG_DATACONNECTERROR 	= "F1";
	final String CM_MSG_UPDATEERROR			= "E9";
	final String CM_MSG_INSERTERROR			= "E10";
	final String CM_MSG_SYSTEMERROR			= "E1";
//Error_Code Map End		

//====This Method will Move to CMObj.class====
//============Begin===========================
/*
	private String CM_getSysMsg(String ST_Input){
		String ST_MsgMap [] = {
			"F1","Connect Error",
			"E7","Delete Error",
			"E8","Not Find Object"
			};
		for(int i = 0;i < 5; i+=2)
			if(ST_MsgMap[i] == ST_Input)
				return ST_MsgMap[i+1];
		return "Not Find Error";
	}
	
*/	
	
	
//==============End===========================
//====This Method will Move to CMObj.class====
//============Begin===========================
/*
	private String CM_getColumnName(String ST_FunctionName,
			String ST_ColumnCount){
		
	String[][] ST_ColumnMap = {{"EMPLOYEE","1","PERS_NAME"},
				{"EMPLOYEE","2","PERS_USERNAME"},
				{"EMPLOYEE","3","PERS_CODE"},
				{"EMPLOYEE","4","PERS_DEPART"}};
		
		for(int i = 0;i < 4; i++)
			if(ST_ColumnMap[i][0].equals(ST_FunctionName))
				if(ST_ColumnMap[i][1].equals(ST_ColumnCount))
					return ST_ColumnMap[i][2];
		return "";
	}
*/	
//==============End===========================





//==========================================================================
//Name:insTransSite(TransSite storesite)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an TransSite
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult insTransSite(TransSite storesite,String ST_Type){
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
		
		//company id
		storesite.setCompany(CM_COMPID);
		
		//store type
		storesite.setType(ST_Type);
		
		//Begin Trans
		result.i_result = storesite.Insert(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			data.DBClose();
		}
		
		data.DBCommit();
		data.DBClose();
		return result;
	}
//==========================================================================
//Name:updTransSite(TransSite storesite)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Insert an TransSite
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			 Other--------unsuccessful
//==========================================================================	
	public ctResult updTransSite(TransSite storesite,String ST_Type){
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
		
		//company id
		storesite.setCompany(CM_COMPID);
		
		//store type
		storesite.setType(ST_Type);
		
		//Begin Trnas
		result.i_result = storesite.Update(data);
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
//Name:delTransSite(TransSite storesite)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Delete an TransSite
//ReturnValue:ctResult
//			  ctResult.i_result : CM_OK--------successful
//			  			 		  Other--------unsuccessful
//==========================================================================		
	public ctResult delTransSite(Vector V_StringID,String ST_Type){		
		TransSite storesite = new TransSite();
		
		//store type
		storesite.setType(ST_Type);
		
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
			result.i_result = storesite.Delete(data,ST_ID);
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
//Name:qryTransSite(String ST_QryName,String ST_Logical,String ST_Input)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Select an TransSite
//ReturnValue:ctQryTransSite
//	ctQryTransSite.i_result : CM_OK--------successful
//			  		  	Other--------unsuccessful
//	ctQryTransSite.ST_ErrorMsg :Error Message
//			  		  	
//	ctQryTransSite.V_TransSite: Select Result;
//							
//==========================================================================		
	public ctQryTransSite qryTransSite(String ST_QryName,
				String ST_Logical,String ST_Input,String ST_Type)
	{
		CM_Log("ctQryTransSite condition st_type is: "+ST_QryName+ST_Logical+ST_Input+ST_Type);
		
		//if(ST_Type == null || ST_Type.trim()=="") return null;
		
		ctQryTransSite result = new ctQryTransSite();
		result.i_result = CM_OK;
		String ST_ColumnName;
		
		ST_ColumnName = CM_getColumnName(CM_MODEL_TRANSSITE,ST_QryName);
		
		CM_Log("column is :"+ST_ColumnName);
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
		String ST_Sql="SELECT COMP_ID,STOR_ID,STOR_NAME,"+
            "STOR_TYPE,STOR_LEVEL,STOR_ADDRESS,STOR_TELE,STOR_ATTR,"+
            "TO_CHAR(STOR_BIULD_DATE,'YYYY-MM-DD') STOR_BIULD_DATEa,STOR_CLERK_COUNT,STOR_MARK,STOR_WARE_ATTR,IF_DELETE,PERS_USERNAME,STOR_CITY,STOR_OWNER_NAME"+
            " FROM STORE WHERE ";
    	ST_Sql = ST_Sql + ST_ColumnName + ST_Logical + "'"+ST_Input+"'  AND  STOR_TYPE='"+ST_Type+"'"+"AND IF_DELETE !="+CM_DELETE;
    	
    	CM_Log("ejbTransSite qryTransSite sql is:"+ST_Sql);
    	result.V_TransSite = new Vector();
    	TransSite storesite;
    	
    	int i_Count = 0;
    	ResultSet   resSet;
    	String  s1;
    	String  s3;
    	Integer s2;
    	try{
	    	CM_Log("you  hhhhhhhhhhhhhhhhhhhhh++++++++++1");
	    	resSet = data.DBSelect(ST_Sql);
	    	CM_Log("you  hhhhhhhhhhhhhhhhhhhhh++++++++++a");
	    	//If SQL has Error
	    	if(resSet==null) {
	    		 result.i_result = CM_ERROR;
	    		 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
	    		 data.DBRollback();
	    		 data.DBClose();
	    		 CM_Log("resSet==null");
				 return result;
			}
			  CM_Log("you  hhhhhhhhhhhhhhhhhhhhh++++++++++b");
			while(resSet.next())
			{
				storesite = new TransSite();
												
		 	    //storesite.setCompany	(resSet.getString("COMP_ID"));                        //公司编号                          
		 	    storesite.setTransSiteID	(resSet.getString("STOR_ID"));	               		  //ID号        
		 	    storesite.setName ( resSet.getString("STOR_NAME"));                             //仓库名称                       
                storesite.setType	( resSet.getString("STOR_TYPE"));                             //1：仓库2：店面、专柜i           
                storesite.setLevel ( resSet.getString("STOR_LEVEL"));                           //级别i                          
                storesite.setAddress	( resSet.getString("STOR_ADDRESS"));	                  //地点                           
                storesite.setPhone	( resSet.getString("STOR_TELE"));	                      //电话                           
                storesite.setAttribute	( resSet.getString("STOR_ATTR"));	                  //仓库属性                       
               
                /*s1 =	resSet.getString("STOR_BIULD_DATE");
                s3 =    CM_setSQLStringDate(s1);	
                storesite.setBuildDate(s3);	       		  //时间格式YYYY-MM-DD */
               
               
               
                storesite.setBuildDate ( resSet.getString("STOR_BIULD_DATEa"));                  //建仓时间                       
                
                
                
                
                CM_Log("you  hhhhhhhhhhhhhhhhhhhhh++++++++++c");
                
                s1	=	resSet.getString("STOR_CLERK_COUNT");
                s2 = (s1 != null) ? new Integer(s1) : new Integer(0);	
                storesite.setClerkCount (s2);	       		  //员工数i                             
                
                storesite.setRemark ( resSet.getString("STOR_MARK"));					   		  //备注  
                
                s1	=	resSet.getString("STOR_WARE_ATTR");
                s2 = (s1 != null) ? new Integer(s1) : new Integer(0);                                                    
                storesite.setWareAttr (s2);	               	  //仓库性质i                                  
                
                
                CM_Log("you  hhhhhhhhhhhhhhhhhhhhh++++++++++d");
                //storesite.setIFDELETE ( resSet.getString("IF_DELETE"));                       //是否已删                                   
                storesite.setManager(resSet.getString("PERS_USERNAME")); 
                //storesite.setemployee_menager((Employee)resSet.getString("PERS_USERNAME"));   //负责人              
                storesite.setAreaID ( resSet.getString("STOR_CITY"));                           //所属地区 
                storesite.setOwnerName(resSet.getString("STOR_OWNER_NAME"));                    //业主姓名     
                 
                 
				//Add to Vector 
				result.V_TransSite.addElement(storesite);
				CM_Log("you  hhhhhhhhhhhhhhhhhhhhh++++++++++2");
			}
			CM_Log("you  hhhhhhhhhhhhhhhhhhhhh++++++++++3");
		}
		catch (SQLException e)
		{
			result.i_result = CM_SYSERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
			data.DBRollback();
			data.DBClose();
			CM_Log("you  hhhhhhhhhhhhhhhhhhhhh++++++++++4");
			return result;
		}
		data.DBCommit();
		data.DBClose();
		CM_Log("you  hhhhhhhhhhhhhhhhhhhhh++++++++++5");
		return result;			
	}	
	
}