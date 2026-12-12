/** 
 
       Class Name      				 :ejbCommQueryNew.class<br>
       Parent Class    				 :CMCEjb.class<br>
       Related Class   				 :ctQueryCommNew.class
                                ctResult.class
       Description    				 :这是一个库存商品的Bean对象<br>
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
                                                                                           
	描述           ejbCommQueryNew.class<br>  			                                       
								 这是一个库存商品的Bean对象<br>
	@author        Michael<br>                                                        
	@since     		 2001-03-30<br>       															         
	@version       1.0<br>                                                                                        
 */

public class ejbCommQueryNew extends CMCEjb {
						 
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
    描述             :querycommnewStat(方法名称)<br>
                      根据前台选中的品类和店面，得到历史价格<br>
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Code
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Code
    @return           ctQueryCommNew(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctQueryCommNew querycommnewStat(String ST_Code)
	{
		String s;
		ctQueryCommNew result = new ctQueryCommNew();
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
		ST_Sql = " SELECT a.STORE_SUM,a.ONROAD_SUM,a.MEMO, b.MODEL_CODE,b.MODEL_NAME, c.STOR_NAME "
           + " FROM   STORE_SUM a, MODEL b, STORE c "
           + " where  (b.MODEL_CODE like '%"+ST_Code+"%' "
           + " OR      b.MODEL_NAME like '%"+ST_Code+"%') "
           + " and    a.stor_id=c.stor_id "
           + " and a.stor_id not in ('C101','C201','C301','C401','C501','C601','C701','C801')"
           + " and    a.model_code=b.model_code "
           + " order  by a.MODEL_CODE ";

		CM_Log("hehe2"+ST_Sql);
    ResultSet   resSet;
    result.VCommNew = new Vector();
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
			  	CommNew commnew = new CommNew();
			    commnew.setSTOR_NAME    (resSet.getString("STOR_NAME"));
			    commnew.setMODEL_CODE   (resSet.getString("MODEL_CODE"));
			    commnew.setMODEL_NAME   (resSet.getString("MODEL_NAME"));
			    commnew.setMEMO         (resSet.getString("MEMO"));
			    
			    String st_tmp1 = resSet.getString("STORE_SUM");
			    if(st_tmp1 == null) st_tmp1= "0";
			    commnew.setSTORE_SUM  (new Long(st_tmp1));
			    
			    String in_store_sum = st_tmp1;
			    
			    st_tmp1 = resSet.getString("ONROAD_SUM");
			    if(st_tmp1 == null) st_tmp1= "0";
			    commnew.setONROAD_SUM  (new Long(st_tmp1));
			    
			    if(Long.parseLong(in_store_sum)<=0 && Long.parseLong(st_tmp1)<=0){
			    	 continue;
			    	}
			    
			    result.VCommNew.addElement(commnew);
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
}