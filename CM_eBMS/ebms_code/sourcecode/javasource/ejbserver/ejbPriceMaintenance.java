/**
 
       Class Name      				 :ejbPriceMaintenance.class<br>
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
                                                                                           
	描述           ejbPriceMaintenance.class<br>  			                                       
								 这是一个基本价格的Bean对象<br>
	@author        Michael<br>                                                        
	@since     		 2001-03-30<br>       															         
	@version       1.0<br>                                                                                        
 */

public class ejbPriceMaintenance extends CMCEjb {
						 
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
		ST_Sql ="SELECT MODEL_CODE,STOR_ID,PRICE_EDATE,HIST_BASIC_P,HIST_ACCOUNT_P,PRICE_BDATE"                                    
		  + " FROM PRICE_HISTORY WHERE MODEL_CODE ='" + ST_Code[0] +"'" 
		  + " and  STOR_ID='" + ST_Code[1] +"' order by PRICE_BDATE ";
    CM_Log("hehe2"+ST_Sql);
    ResultSet   resSet;
    result.VBasicPrice = new Vector();
    try{
        resSet = data.DBSelect(ST_Sql);
        if(resSet==null) {
		  		result.i_result = CM_ERROR;
		  		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
		  		data.DBRollback();
		  		data.DBClose();
		  		CM_Log("resSet==null");
				  return result;
			  }
			  while(resSet.next()){
			  	BasicPrice basicPrice = new BasicPrice();
			    basicPrice.setModelCode   (resSet.getString("MODEL_CODE"));
			    basicPrice.setStoreID     (resSet.getString("STOR_ID"));
			    basicPrice.setEndDate     (resSet.getString("PRICE_EDATE"));
			    String st_tmp1 = resSet.getString("HIST_BASIC_P");
			    if(st_tmp1 == null) st_tmp1= "0";
			    basicPrice.setBasicPrice  (new Float(st_tmp1));
			    st_tmp1 = resSet.getString("HIST_ACCOUNT_P");
			    if(st_tmp1 == null) st_tmp1= "0";
			    basicPrice.setAccountPrice(new Float(st_tmp1));
			    basicPrice.setBeginDate   (resSet.getString("PRICE_BDATE"));
			    CM_Log(" 1111111111111111110");
			    result.VBasicPrice.addElement(basicPrice);
			    CM_Log(" 1111111111111111111");
			  }
  	}
  	catch (SQLException e)
		{
				result.i_result = CM_SYSERROR;
				result.ST_ErrorMsg = CM_getSysMsg("PE18");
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
	public ctSelectedModel selectModelForPrice(String ST_Code[],
							Vector V_StoreID)
	{
		String s;   //Temp String for Convert to a Float
  	ResultSet   resSet;
		String ST_SubString = " SUBSTR(MODEL_CODE,";
		String ST_Sql;
		Vector V_ModelCode = new Vector();
		Vector V_ModelName = new Vector();
		Vector V_StoreName = new Vector();
		int 	 i_count = 0;
    
		final int CODE_STATEMENT_LENGTH = 7;//编段的长度，目前为7，以后为5
		ctSelectedModel result = new ctSelectedModel();
		if(ST_Code.length != CODE_STATEMENT_LENGTH)
		{
			result.i_result = CM_SYSTEMERROR;
			CM_Log("1---");
			result.ST_ErrorMsg = CM_getSysMsg("E2");//系统错误
			return result;
		}
		
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK)
		{
			result.ST_ErrorMsg = CM_getSysMsg("E1");
			data.DBRollback();
    	data.DBClose();
			return result;
		}
  	
  	if(V_StoreID.size() == 0 ) {
  	  ST_Sql="SELECT COMP_ID,STOR_ID,STOR_NAME,"+
            "STOR_TYPE,STOR_LEVEL,STOR_ADDRESS,STOR_TELE,STOR_ATTR,"+
            "STOR_BIULD_DATE,STOR_CLERK_COUNT,STOR_MARK,STOR_WARE_ATTR,IF_DELETE,PERS_USERNAME,STOR_CITY,STOR_OWNER_NAME"+
            " FROM STORE WHERE STOR_TYPE!='1' AND STOR_ID='0'";
      CM_Log("hehe1"+ST_Sql);
      try{
        resSet = data.DBSelect(ST_Sql);
        if(resSet==null) {
		  		result.i_result = CM_ERROR;
		  		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
		  		data.DBRollback();
		  		data.DBClose();
		  		CM_Log("resSet==null");
				  return result;
			  }
			  while(resSet.next()){
			  	V_StoreID.addElement(resSet.getString("STOR_ID"));
			  	V_StoreName.addElement(resSet.getString("STOR_NAME"));
			  }
  	  }
  	  catch (SQLException e)
		  {
				result.i_result = CM_SYSERROR;
				result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
				CM_Log(" hhhhhhhhhhhhhhhhhh2");
				data.DBRollback();
				data.DBClose();
				return result;
		  }
  	}
  	else
  	{ 
  	  for(int j = 0;j < V_StoreID.size(); j++)
  	  {
  	  	s=(String)V_StoreID.elementAt(j);
	  	  ST_Sql="SELECT COMP_ID,STOR_ID,STOR_NAME,"+
	            "STOR_TYPE,STOR_LEVEL,STOR_ADDRESS,STOR_TELE,STOR_ATTR,"+
	            "STOR_BIULD_DATE,STOR_CLERK_COUNT,STOR_MARK,STOR_WARE_ATTR,IF_DELETE,PERS_USERNAME,STOR_CITY,STOR_OWNER_NAME"+
	            " FROM STORE WHERE STOR_TYPE!='1' AND STOR_ID='"+ s +"'";
	      CM_Log("Michael-------1"+ST_Sql);
	      try{
	        resSet = data.DBSelect(ST_Sql);
	        if(resSet==null) {
			  		result.i_result = CM_ERROR;
			  		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
			  		data.DBRollback();
			  		data.DBClose();
			  		CM_Log("resSet==null");
					  return result;
				  }
				  while(resSet.next()){
				  	V_StoreName.addElement(resSet.getString("STOR_NAME"));
				  }
	  	  }
	  	  catch (SQLException e)
			  {
					result.i_result = CM_SYSERROR;
					result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
					CM_Log(" hhhhhhhhhhhhhhhhhh2");
					data.DBRollback();
					data.DBClose();
					return result;
			  }
			}
  	}
		ST_Sql="SELECT MODEL_CODE,MODEL_NAME FROM MODEL WHERE ";
		for(int i = 0;i < CODE_STATEMENT_LENGTH-2; i++)//prepair modelcode
		{
			//Check Code Length 是否为3
			if(ST_Code[i].length() != 3 && ST_Code[i].length() != 0) {
				result.i_result = CM_LENGTH_ERROR;
				CM_Log("3---");
				result.ST_ErrorMsg = CM_getSysMsg("E10");//Length Error
				return result;
			}
			if(ST_Code[i]!=null && ST_Code[i].trim().length() > 0){
				if(i_count != 0 ) ST_Sql += " AND ";
				ST_Sql = ST_Sql + ST_SubString + 
					new Integer(i * 3 + 1).toString() + "," +
					new Integer(3).toString() + ")='" +
					ST_Code[i] + "' ";  
				CM_Log("Michael========0"+ST_Code[i]);
				i_count ++;
			}
			else{
			  if(i_count != 0 ) ST_Sql += " AND ";
			  ST_Sql = ST_Sql + ST_SubString + 
					new Integer(i * 3 + 1).toString() + "," +
					new Integer(3).toString() + ")" +
					" LIKE '%%%'";  
				CM_Log("Michael========1"+ST_Code[i]);
				i_count ++;
			}
		}
		ST_Sql=ST_Sql+" order by MODEL_CODE";
		CM_Log(ST_Sql);
		try
  	{
  	 	resSet = data.DBSelect(ST_Sql);
    	//If SQL has Error
    	if(resSet==null) {
    		result.i_result = CM_ERROR;
    		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
    		data.DBRollback();
    		data.DBClose();
			 	return result;
			}
			CM_Log("4---");
			while(resSet.next())
			{
			 	CM_Log("5---");
				V_ModelCode.addElement(resSet.getString("MODEL_CODE"));
				V_ModelName.addElement(resSet.getString("MODEL_NAME"));
			}
		}
		catch (SQLException e)
		{
			result.i_result = CM_SYSERROR;
			result.ST_ErrorMsg = CM_getSysMsg("E2");
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
		BasicPrice basicPrice ;
		CM_Log("V_ModelCode.size()"+V_ModelCode.size());
		CM_Log("V_StoreID.size()"+V_StoreID.size());
		result.VBasicPrice = new Vector();
		for(int i =0 ;i < V_ModelCode.size();i++)//品类
		{
			CM_Log("Michael---3"+i);
		  for(int j = 0;j < V_StoreID.size(); j++) //店面
			{
				CM_Log("Michael---4"+j);
				basicPrice = new BasicPrice();
				basicPrice.ST_ModelCode = (String)V_ModelCode.elementAt(i);
			  basicPrice.ST_ModelName = (String)V_ModelName.elementAt(i);
			  
			  basicPrice.ST_StoreID = (String)V_StoreID.elementAt(j);
				basicPrice.ST_StoreName = (String)V_StoreName.elementAt(j);
				
				ST_Sql = "SELECT BASIC_UNITPRICE,ACCOUNT_UNITPRICE " 
				       + "FROM BASIC_PRICE  "
				       + "WHERE MODEL_CODE ='"+basicPrice.ST_ModelCode+"'"
				    	 + "AND STOR_ID='"+basicPrice.ST_StoreID +"'";
				CM_Log("Michae---2"+ST_Sql);
				try
		  	{
		  	 	resSet = data.DBSelect(ST_Sql);
		    	//If SQL has Error
		    	if(resSet==null) {
		    		basicPrice.b_IsNew = new Boolean(true);
		    		basicPrice.F_BasicPrice=new Float(0);
		    		basicPrice.F_AccountPrice =new Float(0); 
		    		CM_Log("14---");
					}
					while(resSet.next())
					{
						CM_Log("15---");
						basicPrice.b_IsNew = new Boolean(false);
					 	s = resSet.getString("BASIC_UNITPRICE");
					  basicPrice.F_BasicPrice = (s != null) ? new Float(s) : null;
					  
					  s = resSet.getString("ACCOUNT_UNITPRICE");
					  basicPrice.F_AccountPrice = (s != null) ? new Float(s) : null;
					  CM_Log("F_BasicPrice="+basicPrice.F_BasicPrice);
					  CM_Log("F_AccountPrice="+basicPrice.F_AccountPrice);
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
				
				result.VBasicPrice.addElement(basicPrice);
			  CM_Log("17---"+j);	
			}
		  CM_Log("18---"+i);	
		}
		CM_Log("19---OD");	
		data.DBCommit();
		data.DBClose();
		return result;
	}
	/**
    描述             :savePrice(方法名称)<br>
                      根据前台输入的条件，保存基本价格<br>
    @param		        BasicPrice(数据传输通道对象，用于与前台程序传输数据)<br>
                      basicPrice
    @return           ctResult(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
  
	public ctResult savePrice(BasicPrice basicPrice)
	{
		ctResult result = new ctResult();
		result.i_result = CM_OK;
		
		//Connect DataBase
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		
		if(result.i_result != CM_OK)
		{
			data.DBRollback();
			data.DBClose();
			result.ST_ErrorMsg = CM_getSysMsg("E1");
			return result;
		}
		result.i_result = basicPrice.saveData(data);
		if(result.i_result != CM_OK) 
		{
			data.DBRollback();
			data.DBClose();
			result.ST_ErrorMsg = CM_getSysMsg("E2");
			return result;
		}
		
		data.DBCommit();
		data.DBClose();
		return result;	
	}

  public ctResult savePriceNew(Vector V_BasicPrice)
	{
		BasicPrice basicPrice;
		ctResult result = new ctResult();
		result.i_result = CM_OK;
		
		if(V_BasicPrice.size() <1) {
			CM_Log("Michael*2");
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_NOTINPUT);
			return result;
		}
		//Connect DataBase
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK)
		{
			data.DBRollback();
			data.DBClose();
			result.ST_ErrorMsg = CM_getSysMsg("E1");
			return result;
		}
		
		for(int i = 0;i < V_BasicPrice.size();i++)
		{
			basicPrice = (BasicPrice) V_BasicPrice.elementAt(i);
			CM_Log("Michael*6");
			result.i_result = basicPrice.saveData(data);
			if(result.i_result != CM_OK){
				CM_Log("Michael*7");
				result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DELERROR);
				data.DBRollback();
				data.DBClose();
				return result;
			}
			CM_Log("Michael*9");
		}
		
		data.DBCommit();
		data.DBClose();
		return result;	
	}

}