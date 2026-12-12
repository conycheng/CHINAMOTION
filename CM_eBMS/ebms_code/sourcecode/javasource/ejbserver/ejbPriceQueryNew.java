/**
 
       Class Name      				 :ejbPriceQueryNew.class<br>
       Parent Class    				 :CMCEjb.class<br>
       Related Class   				 :ctSelectedModel.class
                                ctResult.class
       Description    				 :这是一个基本价格的Bean对象<br>
       Methods        				 :selectModelForPrice
                                savePrice
                                <br>
       Creator        				 :Michael<br>
       Create Date    				 :2001-03-30<br>
       Last Update    				 :<br>
       Programming Language		 :Java<br>
       compiler       				 :JDK1.3<br>
       Version       		  		 :1.0<br>
       Package       				   :<br>
       Remarks      				   :<br>
 
       Modification History<br>
               Programmer    Date              Amendments<br>
               Michael       2001-04-22        
               .....
       Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.<br>
 */
package cm.ebms.cmc.cmcejb;
import java.sql.*;
import java.util.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
/**
                                                                                           
	描述           ejbPriceQueryNew.class<br>  			                                       
								 这是一个基本价格的Bean对象<br>
	@author        Michael<br>                                                        
	@since     		 2001-03-30<br>       															         
	@version       1.0<br>                                                                                        
 */

public class ejbPriceQueryNew extends CMCEjb {
						 
//Error_Code Map Begin
	//This Code is in the DataBase 's table:SysMessage
	final String CM_MSG_DELERROR 			= "E7";
	final String CM_MSG_NOTINPUT 			= "E8";
	final String CM_MSG_DATACONNECTERROR 	= "F1";
	final String CM_MSG_UPDATEERROR			= "E9";
	final String CM_MSG_INSERTERROR			= "E10";
	final String CM_MSG_SYSTEMERROR			= "E1";
//Error_Code Map End		

	/**
    描述             :queryHistoryPrice(方法名称)<br>
                      根据前台选中的品类和店面，得到历史价格<br>
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Code
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Code
    @return           ctSelectedModel(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctSelectedModel queryHistoryPrice(String ST_Code[])
	{
		String s;
		ctSelectedModel result = new ctSelectedModel();
		result.i_result = CM_OK;
		
		CMData data = new CMData();
		CM_Log("Michael3_________");
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
		  CM_Log("Michael4_________");
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			return result;
		}
		String ST_Sql;
		if(ST_Code[1].length()==0) ST_Code[1]=new String("2000-01-01");
		ST_Sql = " SELECT b.MODEL_CODE,b.MODEL_NAME,a.HIST_BASIC_P,"
  	       + " a.HIST_ACCOUNT_P,a.PRICE_EDATE,a.PRICE_BDATE" 
		       + " FROM  PRICE_HISTORY a,MODEL b"
		       + " WHERE (b.MODEL_CODE like '%"+ST_Code[0]+"%'"
		       + " OR  b.MODEL_NAME like   '%"+ST_Code[0]+"%')"
		       + " AND a.MODEL_CODE=b.MODEL_CODE "
		       + " AND a.PRICE_EDATE>"+CM_setSQLStringDate(ST_Code[1])
		       + " AND a.PRICE_BDATE<"+CM_setSQLStringDate(ST_Code[2])
		    	 + " AND a.STOR_ID='0' order by b.MODEL_CODE,a.PRICE_EDATE ";
		CM_Log("hehe2"+ST_Sql);
    ResultSet   resSet;
    result.VBasicPrice = new Vector();
    try{
        resSet = data.DBSelect(ST_Sql);
        if(resSet==null) {
		  		result.i_result = CM_ERROR;
		  		result.ST_ErrorMsg = CM_getSysMsg("PE18");
		  		data.DBRollback();
		  		data.DBClose();
		  		CM_Log("resSet==null");
				  return result;
			  }
			  while(resSet.next()){
			  	CM_Log("1");
			  	BasicPrice basicPrice = new BasicPrice();
			    CM_Log("2");
			  	basicPrice.setModelCode   (resSet.getString("MODEL_CODE"));
			    CM_Log("3");
			  	basicPrice.setModelName   (resSet.getString("MODEL_NAME"));
			    CM_Log("4");
			  	//basicPrice.setStoreID     (resSet.getString("STOR_ID"));
			    CM_Log("5");
			  	basicPrice.setEndDate     (resSet.getString("PRICE_EDATE"));
			    String st_tmp1 = resSet.getString("HIST_BASIC_P");
			    if(st_tmp1 == null) st_tmp1= "0";
			    basicPrice.setBasicPrice  (new Float(st_tmp1));
			    st_tmp1 = resSet.getString("HIST_ACCOUNT_P");
			    if(st_tmp1 == null) st_tmp1= "0";
			    basicPrice.setAccountPrice(new Float(st_tmp1));
			    basicPrice.setBeginDate   (resSet.getString("PRICE_BDATE"));
			    
			    result.VBasicPrice.addElement(basicPrice);
			    CM_Log(" 1111111111111111111");
			  }
  	}
  	catch (SQLException e)
		{
				result.i_result = CM_SYSERROR;
				result.ST_ErrorMsg = CM_getSysMsg("E2");
				CM_Log(" hhhhhhhhhhhhhhhhhh2");
				data.DBRollback();
				data.DBClose();
				return result;
		}
	  data.DBCommit();
	  data.DBClose();
	  CM_Log("Michael11_________");
	  result.i_result = CM_OK;
	  return result;			
  }

	/**
    描述             :selectModelForPrice(方法名称)<br>
                      根据前台输入的条件，得到品类，价格<br>
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Code[]
    @param		        Vector(数据传输通道对象，用于与前台程序传输数据)<br>
                      V_StoreID
    @return           ctSelectedModel(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctSelectedModel selectModelForPrice(String ST_Code)
	{
		ctSelectedModel result = new ctSelectedModel();
		result.i_result = CM_OK;
		String s;   //Temp String for Convert to a Float
  	ResultSet   resSet;
    String      ST_Sql;
		int 	      i_count = 0;
    
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK)
		{
			result.ST_ErrorMsg = CM_getSysMsg("E1");
			data.DBRollback();
    	data.DBClose();
			return result;
		}
		
  	result.VBasicPrice = new Vector();
    ST_Sql = " SELECT b.MODEL_CODE,b.MODEL_NAME,a.BASIC_UNITPRICE,"
  	       + " a.ACCOUNT_UNITPRICE " 
		       + " FROM  BASIC_PRICE a,MODEL B"
		       + " WHERE (b.MODEL_CODE like '%"+ST_Code+"%'"
		       + " OR b.MODEL_NAME like   '%"+ST_Code+"%')"
		       + " AND a.MODEL_CODE=b.MODEL_CODE "
		    	 + " AND a.STOR_ID='0' order by MODEL_CODE ";
		CM_Log("Michae---2"+ST_Sql);
		try
		{
		 	resSet = data.DBSelect(ST_Sql);
			//If SQL has Error
			if(resSet==null) {
				result.i_result = CM_ERROR;
				result.ST_ErrorMsg = CM_getSysMsg("PE18");
				data.DBRollback();
				data.DBClose();
				CM_Log("resSet==null");
			  return result;
		  }
		  while(resSet.next())
			{
				CM_Log("15---");
				BasicPrice basicPrice = new BasicPrice();
			  basicPrice.setModelCode   (resSet.getString("MODEL_CODE"));
			  basicPrice.setModelName   (resSet.getString("MODEL_NAME"));
			  s = resSet.getString("BASIC_UNITPRICE");
			  basicPrice.F_BasicPrice = (s != null) ? new Float(s) : null;
			  
			  s = resSet.getString("ACCOUNT_UNITPRICE");
			  basicPrice.F_AccountPrice = (s != null) ? new Float(s) : null;
			  result.VBasicPrice.addElement(basicPrice);
			}
		}
		catch (Exception e)
		{
			CM_Log("454254");
			result.i_result = CM_SYSERROR;
			result.ST_ErrorMsg = CM_getSysMsg("E2");
			data.DBRollback();
			data.DBClose();
			return result;
		}
		CM_Log("了---");	
		data.DBCommit();
		data.DBClose();
		return result;
	}
}