/**
 
       Class Name      				 :ejbModelCodeSelectBean.class<br>
       Parent Class    				 :CMCEjb.class<br>
       Related Class   				 :ctQryModelCode.class
       Description    				 :这是一个品类价格查询的Bean对象<br>
       Methods        				 :qryModelCodePrice<br>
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
                                                                                           
	描述           ejbModelCodeSelectBean.class<br>  			                                       
								 这是一个品类价格查询的Bean对象<br>
	@author        Michael<br>                                                        
	@since     		 2001-03-30<br>       															         
	@version       1.0<br>                                                                                        
 */
public class ejbModelCodeSelectBean extends CMCEjb {
	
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
    描述             :qryModelCodePrice(方法名称)<br>
                      根据前台输入的条件，得到品类码<br>
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Input[]
    @param						String(数据传输通道对象，用于与前台程序传输数据)<br>
    									SalePlanID
    @return           ctQryModelCode(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctQryModelCode qryModelCodePrice(String ST_Input[],String SalePlanID)
	{
		ctQryModelCode result = new ctQryModelCode();
		result.i_result = CM_OK;
		//Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			return result;
		}
		//Make SQL String used by Price
		String ST_Sql="SELECT a.MODEL_CODE,a.MODEL_NAME,a.MODEL_SPEC,a.MODEL_PRODUCER,a.MODEL_LARGE," + 
    	"a.MODEL_MIDDLE,a.MODEL_SMALL,a.MODEL_PROD_PLACE,a.MODEL_TYPE,a.MODEL_OUT_CODE," +
    	"a.MODEL_DESC,a.MODEL_UNIT ,b.CODE_UNIT_PRICE "+ 
    	"FROM MODEL a,SALE_PLAN_GOODS b " +
    	"WHERE a.MODEL_CODE=b.MODEL_CODE(+) " +
    	"AND b.SALE_PLAN_SN="+"'"+SalePlanID+"' ";
    if(ST_Input[0].equals("")){
    	ST_Sql=ST_Sql+ " AND SUBSTR(a.MODEL_CODE,1,3) LIKE '%%%'";
    }
    else{
      ST_Sql=ST_Sql+ " AND SUBSTR(a.MODEL_CODE,1,3) ='"+ST_Input[0]+"'";
    }

    if(ST_Input[1].equals("")){
    	ST_Sql=ST_Sql+ " and SUBSTR(a.MODEL_CODE,4,3) LIKE '%%%'";
    }
    else{
      ST_Sql=ST_Sql+ " and SUBSTR(a.MODEL_CODE,4,3) ='"+ST_Input[1]+"'";
    }

    if(ST_Input[2].equals("")){
    	ST_Sql=ST_Sql+ " and SUBSTR(a.MODEL_CODE,7,3) LIKE '%%%'";
    }
    else{
      ST_Sql=ST_Sql+ " and SUBSTR(a.MODEL_CODE,7,3) ='"+ST_Input[2]+"'";
    }

    if(ST_Input[3].equals("")){
    	ST_Sql=ST_Sql+ " and SUBSTR(a.MODEL_CODE,10,3) LIKE '%%%'";
    }
    else{
      ST_Sql=ST_Sql+ " and SUBSTR(a.MODEL_CODE,10,3) ='"+ST_Input[3]+"'";
    }

    if(ST_Input[4].equals("")){
    	ST_Sql=ST_Sql+ " and SUBSTR(a.MODEL_CODE,13,3) LIKE '%%%'";
    }
    else{
      ST_Sql=ST_Sql+ " and SUBSTR(a.MODEL_CODE,13,3) ='"+ST_Input[4]+"'";
    }
    /*
    if(ST_Input[5].equals("")){
    	ST_Sql=ST_Sql+ " and SUBSTR(a.MODEL_CODE,16,3) LIKE '%%%'";
    }
    else{
      ST_Sql=ST_Sql+ " and SUBSTR(a.MODEL_CODE,16,3) ='"+ST_Input[5]+"'";
    }

    if(ST_Input[6].equals("")){
    	ST_Sql=ST_Sql+ " and SUBSTR(a.MODEL_CODE,19,3) LIKE '%%%'";
    }
    else{
      ST_Sql=ST_Sql+ " and SUBSTR(a.MODEL_CODE,19,3) ='"+ST_Input[6]+"'";
    }
    */
    
		CM_Log("ejbModelCodeSelectBean qryModelCodePrice sql is:"+ST_Sql);
    result.V_ModelCode = new Vector();
    ModelCode modelcode;
    int i_Count = 0;
    ResultSet   resSet;
    String  s1;
    Integer s2;
    try{
	  	resSet = data.DBSelect(ST_Sql);
	  	//If SQL has Error
	  	if(resSet==null) {
	  		CM_Log("Michael0");
	  		result.i_result = CM_ERROR;
	  		result.ST_ErrorMsg = CM_getSysMsg("PE18");
	  		data.DBRollback();
	  		data.DBClose();
			  return result;
		  }
			while(resSet.next())
			{
				CM_Log("Michael1");
				modelcode = new ModelCode();
				modelcode.setModelID		( resSet.getString("MODEL_CODE"));         
			  modelcode.setName		( resSet.getString("MODEL_NAME"));         
			  modelcode.setSpec		( resSet.getString("MODEL_SPEC"));         
	      modelcode.setProductor	( resSet.getString("MODEL_PRODUCER"));       
	      modelcode.setLargeCode	( resSet.getString("MODEL_LARGE"));        
	      modelcode.setMiddleCode	( resSet.getString("MODEL_MIDDLE"));        
	      modelcode.setSmallCode	( resSet.getString("MODEL_SMALL"));         
	      modelcode.setProductPlace( resSet.getString("MODEL_PROD_PLACE"));   
	      modelcode.setTypeCode	( resSet.getString("MODEL_TYPE"));         
	      modelcode.setBarCode	( resSet.getString("MODEL_OUT_CODE"));     
	      modelcode.setDetail		( resSet.getString("MODEL_DESC"));         
	      modelcode.setUnit		( resSet.getString("MODEL_UNIT"));
	      modelcode.setUnit_Price(resSet.getString("CODE_UNIT_PRICE"));         
	      //Add to Vector 
				result.V_ModelCode.addElement(modelcode);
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
}