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
public class ejbGoodsDetail extends CMCEjb {
	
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
//Name:qryTransSite(String ST_QryName,String ST_Logical,String ST_Input)
//Author:	liangchengguo
//Date:		2001-03-21
//Discribtion:EJB's Romote Interface of Select an TransSite
//ReturnValue:ctQryGoodsDetail
//	ctQryGoodsDetail.i_result : CM_OK--------successful
//			  		  	Other--------unsuccessful
//	ctQryGoodsDetail.ST_ErrorMsg :Error Message
//			  		  	
//	ctQryGoodsDetail.V_TransSite: Select Result;
//							
//==========================================================================		
	public ctQryGoodsDetail qryGoodsDetail(String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		
		CM_Log("ctQryGoodsDetail condition st_type is: "+ST_QryName+ST_Logical+ST_Input);//+ST_Type
		
		//if(ST_Type == null || ST_Type.trim()=="") return null;
		
		ctQryGoodsDetail result = new ctQryGoodsDetail();
		result.i_result = CM_OK;
		
				
		String ST_ColumnName="RETAIL_GOODS_DETAIL.GOODS_SN";		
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
		String ST_Sql="SELECT RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN  tran_sn,"+ 
         "RETAIL_GOODS_DETAIL.GOODS_SN		goods_sn,"+    
         "RETAIL_TRAN.RETAIL_TRAN_TIME		tran_time,"+    
         "RETAIL_TRAN.STOR_ID					store_id,"+    
         "RETAIL_TRAN.PERS_USERNAME			employee,"+    
         "RETAIL_TRAN.RETAIL_TRAN_AMOUNT	amount,"+    
         "RETAIL_TRAN.IF_DELETE 				flag   "+ 
    		 "FROM RETAIL_GOODS_DETAIL,RETAIL_TRAN  "+ 
   			 "WHERE  RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN = RETAIL_TRAN.RETAIL_TRAN_SN  AND ";
    		 ST_Sql = ST_Sql + ST_ColumnName + ST_Logical + "'"+ST_Input+"'";
    	
    	CM_Log("ejbGoodsDetail qryGoodsDetail sql is:"+ST_Sql);
    	
    	result.V_GoodsDetail = new Vector();
    	GoodsDetail goodsdetail;
    	
    	ResultSet   resSet;
    	    
    	try{
	    	CM_Log("you  hhhhhhhhhhhhhhhhhhhhh++++++++++1");
	    	resSet = data.DBSelect(ST_Sql);
	    	//If SQL has Error
	    	if(resSet==null) {
	    		 result.i_result = CM_ERROR;
	    		 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
	    		 data.DBRollback();
	    		 data.DBClose();
	    		 CM_Log("resSet==null");
				 return result;
				}
				while(resSet.next())
				{
					goodsdetail = new GoodsDetail();
												
		 	    goodsdetail.ST_RETAIL_TRAN_SN=(String)(resSet.getString("tran_sn"));	               		  //IDºÅ        
		 	    goodsdetail.ST_GoodsSn=(String)( resSet.getString("goods_sn"));                             //²Ö¿âÃû³Æ                       
		 	    goodsdetail.ST_RETAIL_TRAN_TIME=(String)( resSet.getString("tran_time"));                             //²Ö¿âÃû³Æ                       
		 	    goodsdetail.ST_StorName=(String)( resSet.getString("store_id"));                             //²Ö¿âÃû³Æ                       
          goodsdetail.ST_PersName=(String)( resSet.getString("employee"));                             //²Ö¿âÃû³Æ                       
		 	    goodsdetail.ST_RETAIL_TRAN_AMOUNT=(String)( resSet.getString("amount"));                             //²Ö¿âÃû³Æ                       
		 	    goodsdetail.ST_IF_DELETE=(String)( resSet.getString("flag"));      
					
					//Add to Vector 
					result.V_GoodsDetail.addElement(goodsdetail);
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
		CM_Log("you  hhhhhhhhhhhhhhhhhhhhh++++++++++5");
		return result;			
	}	
	
}