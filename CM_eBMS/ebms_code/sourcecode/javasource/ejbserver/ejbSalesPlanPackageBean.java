/**
 
       Class Name      				 :ejbSalesPlanPackageBean.class<br>
       Parent Class    				 :CMCEjb.class<br>
       Related Class   				 :ctQrySalesPlan.class
                                ctResult.class
       Description    				 :这是一个销售计划打包的Bean对象<br>
       Methods        				 :querySalesPlan
                                querySalesPlanOne
                                insertSalesPlan
                                updateSelfSalesPlan
                                updateAllSalesPlan
                                deleteSalesPlan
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

import server.cm.ebms.cmc.share.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import javax.ejb.*;
import java.sql.*;
import java.util.*;
/**
                                                                                           
	描述           ejbSalesPlanBeanPackage.class<br>  			                                       
								 这是一个销售计划打包的Bean对象<br>
	@author        Michael<br>                                                        
	@since     		 2001-03-30<br>       															         
	@version       1.0<br>                                                                                        
 */
public class ejbSalesPlanPackageBean extends CMCEjb// implements javax.ejb.SessionBean
{
	//This Code is in the DataBase 's table:SysMessage
	final String CM_MSG_DELERROR 			    = "E7";
	final String CM_MSG_NOTINPUT 			    = "E8";
	final String CM_MSG_DATACONNECTERROR 	= "F1";
	final String CM_MSG_UPDATEERROR		  	= "E9";
	final String CM_MSG_INSERTERROR		  	= "E10";
	final String CM_MSG_SYSTEMERROR		  	= "E1";

	/**
    描述             :querySalesPlan(方法名称)<br>
                      根据前台输入的条件，得到销售计划打包<br>
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_QryName
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Logical
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Input
    @return           ctQrySalesPlan(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctQrySalesPlan querySalesPlan(String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQrySalesPlan result = new ctQrySalesPlan();
		result.i_result = CM_OK;
		CM_Log("Michael*0");
		ST_QryName="1";//just fortest
		String ST_ColumnName;
		ST_ColumnName = CM_getColumnName("SALE_PLAN",ST_QryName);
		CM_Log("Michael*1"+ST_ColumnName);
		if(ST_ColumnName.equals(""))	
		{
			CM_Log("Michael*2");
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = 
			CM_getSysMsg(CM_MSG_SYSTEMERROR);
			return result;
		}					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		CM_Log("Michael*3");
		if(result.i_result != CM_OK){
			CM_Log("Michael*4");
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			data.DBRollback();
		  data.DBClose();
		  return result;
		}
		String ST_Sql = "SELECT SALE_PLAN_SN,PERS_USERNAME,SALE_PLAN_BIULD_DATE,"
               + "SALE_PLAN_START_DATE,SALE_PLAN_END_DATE,SALE_PLAN_ATTRI,"
               + "SALE_PLAN_DISCOUNT_MONEY,SALE_PLAN_DISCOUNT_RATE,"
               + "SALE_PLAN_UNITPRICE,SALE_PLAN_HIGH_PRICE,"
               + "SALE_PLAN_LOW_PRICE,SALE_PLAN_HIGH_DISCOUNT,"
               + "SALE_PLAN_DESC ,SALE_PLAN_ALLPOSITION,SALE_PLAN_ACCOUNT_PRICE,"
               + "SALE_PLAN_ISBATCH,SALE_PLAN_ALLMODEL,SALE_PLAN_ALLACTOR"
               + " FROM SALE_PLAN WHERE SALE_PLAN_ISBATCH= '1' and "
               + ST_ColumnName + ST_Logical + "'" + ST_Input + "'";
           ST_Sql=ST_Sql + " order by SALE_PLAN_SN";
    result.V_SalesPlan = new Vector();
    SalesPlan salesplan;
    CM_Log("Michael*5");
    int i_Count = 0;
    ResultSet   resSet;
    try{
      CM_Log("Michael*6");
      CM_Log(ST_Sql);
	  	resSet = data.DBSelect(ST_Sql);
	  	CM_Log("Michael*7");
		  if(resSet==null) {
		  	CM_Log("Michael*8");
	  	  result.i_result = CM_ERROR;
	  		result.ST_ErrorMsg = CM_getSysMsg("PE18");
	  		data.DBRollback();
	  		data.DBClose();
		    return result;
	    }
		  while(resSet.next())
		  {
		  	CM_Log("Michael*9");
			  salesplan = new SalesPlan();
			  CM_Log("Michael*11");
		    salesplan.setPersName 	    (resSet.getString("PERS_USERNAME"));
		    CM_Log("Michael*22");
			  salesplan.setPlanName 	    (resSet.getString("SALE_PLAN_DESC"));
		    CM_Log("Michael*22");
			  String s = resSet.getString("SALE_PLAN_UNITPRICE");
        Float  f= (s != null) ? new Float(s) : null;
        salesplan.setPlanPrice  		(f);
        CM_Log("Michael*12");
        s=resSet.getString("SALE_PLAN_START_DATE");
        //if (!s.trim().equals("")){
        if (s==null){
        	s="2000-01-01";
				}
				else
				if (!s.trim().equals("")){
						int i=0;
						i=s.indexOf(" ");
						s=s.substring(0,i);
				}
				CM_Log("Michael*13");
			  salesplan.setBeginTime		  (s);
			  s=resSet.getString("SALE_PLAN_END_DATE");
			  if (s==null){
        	s="2000-01-01";
				}
				else
        if (!s.trim().equals("")){
					int i=0;
					i=s.indexOf(" ");
					s=s.substring(0,i);
				}
				CM_Log("Michael*13"+s);
			  salesplan.setEndTime			  (s);
			  salesplan.setRemark	        (resSet.getString("SALE_PLAN_ATTRI"));
			  s = resSet.getString("SALE_PLAN_HIGH_PRICE");
        f= (s != null) ? new Float(s) : null;
        salesplan.setHighPrice(f);
        s = resSet.getString("SALE_PLAN_ACCOUNT_PRICE");
        f= (s != null) ? new Float(s) : null;
        salesplan.setAccount_Price(f);
        CM_Log("Michael*13");
			  s = resSet.getString("SALE_PLAN_LOW_PRICE");
        f= (s != null) ? new Float(s) : null;
        salesplan.setLowPrice(f);
        CM_Log("Michael*14");
        s = resSet.getString("SALE_PLAN_DISCOUNT_MONEY");
        f= (s != null) ? new Float(s) : null;
        salesplan.setDiscount_Money(f);
        CM_Log("Michael*15");
        s = resSet.getString("SALE_PLAN_DISCOUNT_RATE");
        f= (s != null) ? new Float(s) : null;
        salesplan.setDiscount_Rate(f);
        CM_Log("Michael*16");
        s = resSet.getString("SALE_PLAN_HIGH_DISCOUNT");
        f= (s != null) ? new Float(s) : null;
        salesplan.setHigh_Discount(f);
        CM_Log("Michael*17");
        s = resSet.getString("SALE_PLAN_ALLPOSITION");
        CM_Log("====1===="+s);
        Integer i= (s != null) ? new Integer(s) : null;
        salesplan.setAllPosition  		(i);
        s = resSet.getString("SALE_PLAN_ISBATCH");
        i= (s != null) ? new Integer(s) : null;
        salesplan.setIsBatch  		(i);
        CM_Log("Michael*18");
			  s = resSet.getString("SALE_PLAN_ALLMODEL");
			  CM_Log("====1===="+s);
        i= (s != null) ? new Integer(s) : null;
        salesplan.setAllModel  		(i);
        CM_Log("Michael*19");
			  s = resSet.getString("SALE_PLAN_ALLACTOR");
			  CM_Log("====1===="+s);
        i= (s != null) ? new Integer(s) : null;
        salesplan.setAllActor  		(i);
        CM_Log("Michael*20");
			  salesplan.setPlanID	  (resSet.getString("SALE_PLAN_SN"));
			  
			  s=salesplan.getPlanID();
			  CM_Log("Michael*22222221-----------------");
			  CM_Log("Michael21_________"+s);
			  //salesplan.getAllDetail(data); all
			  result.V_SalesPlan.addElement(salesplan);
			  
			  CM_Log("Michael*22222221");
		  }
	  }
	  catch (SQLException e)
	  {
	  	CM_Log("Michael*10");
	  	result.i_result = CM_SYSERROR;
		  result.ST_ErrorMsg = CM_getSysMsg("E15");
		  data.DBRollback();
		  data.DBClose();
		  return result;
	  }
	  CM_Log("Michael*END");
	  result.i_result = CM_OK;
	  data.DBCommit();
	  data.DBClose();
	  return result;			
  }	
	/**
    描述             :querySalesPlanOne(方法名称)<br>
                      根据前台输入的条件，得到销售计划打包<br>
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_QryName
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Logical
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Input
    @return           ctQrySalesPlan(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctQrySalesPlan querySalesPlanOne(String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQrySalesPlan result = new ctQrySalesPlan();
		result.i_result = CM_OK;
		CM_Log("Michael*0");
		ST_QryName="1";//just fortest
		String ST_ColumnName;
		ST_ColumnName = CM_getColumnName("SALE_PLAN",ST_QryName);
		CM_Log("Michael*1"+ST_ColumnName);
		if(ST_ColumnName.equals(""))	
		{
			CM_Log("Michael*2");
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = 
			CM_getSysMsg(CM_MSG_SYSTEMERROR);
			return result;
		}					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		CM_Log("Michael*3");
		if(result.i_result != CM_OK){
			CM_Log("Michael*4");
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			data.DBRollback();
		  data.DBClose();
		  return result;
		}
		String ST_Sql = "SELECT SALE_PLAN_SN,PERS_USERNAME,SALE_PLAN_BIULD_DATE,"
               + "SALE_PLAN_START_DATE,SALE_PLAN_END_DATE,SALE_PLAN_ATTRI,"
               + "SALE_PLAN_DISCOUNT_MONEY,SALE_PLAN_DISCOUNT_RATE,"
               + "SALE_PLAN_UNITPRICE,SALE_PLAN_HIGH_PRICE,"
               + "SALE_PLAN_LOW_PRICE,SALE_PLAN_HIGH_DISCOUNT,"
               + "SALE_PLAN_DESC ,SALE_PLAN_ALLPOSITION,SALE_PLAN_ACCOUNT_PRICE,"
               + "SALE_PLAN_ISBATCH,SALE_PLAN_ALLMODEL,SALE_PLAN_ALLACTOR"
               + " FROM SALE_PLAN WHERE SALE_PLAN_ISBATCH= '1' and "
               + ST_ColumnName + ST_Logical + "'" + ST_Input + "'";
           ST_Sql=ST_Sql + " order by SALE_PLAN_SN";
    result.V_SalesPlan = new Vector();
    SalesPlan salesplan;
    CM_Log("Michael*5");
    int i_Count = 0;
    ResultSet   resSet;
    try{
      CM_Log("Michael*6");
      CM_Log(ST_Sql);
	  	resSet = data.DBSelect(ST_Sql);
	  	CM_Log("Michael*7");
		  if(resSet==null) {
		  	CM_Log("Michael*8");
	  	  result.i_result = CM_ERROR;
	  		result.ST_ErrorMsg = CM_getSysMsg("PE18");
	  		data.DBRollback();
	  		data.DBClose();
		    return result;
	    }
		  while(resSet.next())
		  {
		  	CM_Log("Michael*9");
			  salesplan = new SalesPlan();
			  CM_Log("Michael*11");
		    salesplan.setPersName 	    (resSet.getString("PERS_USERNAME"));
		    CM_Log("Michael*22");
			  salesplan.setPlanName 	    (resSet.getString("SALE_PLAN_DESC"));
		    CM_Log("Michael*22");
			  String s = resSet.getString("SALE_PLAN_UNITPRICE");
        Float  f= (s != null) ? new Float(s) : null;
        salesplan.setPlanPrice  		(f);
        CM_Log("Michael*12");
        s=resSet.getString("SALE_PLAN_START_DATE");
        //if (!s.trim().equals("")){
        if (s==null){
        	s="2000-01-01";
				}
				else
				if (!s.trim().equals("")){
						int i=0;
						i=s.indexOf(" ");
						s=s.substring(0,i);
				}
				CM_Log("Michael*13");
			  salesplan.setBeginTime		  (s);
			  s=resSet.getString("SALE_PLAN_END_DATE");
			  if (s==null){
        	s="2000-01-01";
				}
				else
        if (!s.trim().equals("")){
					int i=0;
					i=s.indexOf(" ");
					s=s.substring(0,i);
				}
				CM_Log("Michael*13"+s);
			  salesplan.setEndTime			  (s);
			  salesplan.setRemark	        (resSet.getString("SALE_PLAN_ATTRI"));
			  s = resSet.getString("SALE_PLAN_HIGH_PRICE");
        f= (s != null) ? new Float(s) : null;
        salesplan.setHighPrice(f);
        s = resSet.getString("SALE_PLAN_ACCOUNT_PRICE");
        f= (s != null) ? new Float(s) : null;
        salesplan.setAccount_Price(f);
        CM_Log("Michael*13");
			  s = resSet.getString("SALE_PLAN_LOW_PRICE");
        f= (s != null) ? new Float(s) : null;
        salesplan.setLowPrice(f);
        CM_Log("Michael*14");
        s = resSet.getString("SALE_PLAN_DISCOUNT_MONEY");
        f= (s != null) ? new Float(s) : null;
        salesplan.setDiscount_Money(f);
        CM_Log("Michael*15");
        s = resSet.getString("SALE_PLAN_DISCOUNT_RATE");
        f= (s != null) ? new Float(s) : null;
        salesplan.setDiscount_Rate(f);
        CM_Log("Michael*16");
        s = resSet.getString("SALE_PLAN_HIGH_DISCOUNT");
        f= (s != null) ? new Float(s) : null;
        salesplan.setHigh_Discount(f);
        CM_Log("Michael*17");
        s = resSet.getString("SALE_PLAN_ALLPOSITION");
        CM_Log("====1===="+s);
        Integer i= (s != null) ? new Integer(s) : null;
        salesplan.setAllPosition  		(i);
        s = resSet.getString("SALE_PLAN_ISBATCH");
        i= (s != null) ? new Integer(s) : null;
        salesplan.setIsBatch  		(i);
        CM_Log("Michael*18");
			  s = resSet.getString("SALE_PLAN_ALLMODEL");
			  CM_Log("====1===="+s);
        i= (s != null) ? new Integer(s) : null;
        salesplan.setAllModel  		(i);
        CM_Log("Michael*19");
			  s = resSet.getString("SALE_PLAN_ALLACTOR");
			  CM_Log("====1===="+s);
        i= (s != null) ? new Integer(s) : null;
        salesplan.setAllActor  		(i);
        CM_Log("Michael*20");
			  salesplan.setPlanID	  (resSet.getString("SALE_PLAN_SN"));
			  
			  s=salesplan.getPlanID();
			  CM_Log("Michael21_________"+s);
			  salesplan.getAllDetail(data);
			  result.V_SalesPlan.addElement(salesplan);
			  
			  CM_Log("Michael*21");
		  }
	  }
	  catch (SQLException e)
	  {
	  	CM_Log("Michael*10");
	  	result.i_result = CM_SYSERROR;
		  result.ST_ErrorMsg = CM_getSysMsg("E15");
		  data.DBRollback();
		  data.DBClose();
		  return result;
	  }
	  CM_Log("Michael*END");
	  result.i_result = CM_OK;
	  data.DBCommit();
	  data.DBClose();
	  return result;			
  }	

	/**
    描述             :insertSalesPlan(方法名称)<br>
                      根据前台输入的条件，增加销售计划打包<br>
    @param		        SalesPlan(数据传输通道对象，用于与前台程序传输数据)<br>
                      salesplan
    @return           ctResult(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctResult insertSalesPlan(SalesPlan salesplan){
		CM_Log("Michael*1");
		ctResult result = new ctResult();
		result.i_result = CM_OK;
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		CM_Log("Michael*2");
		if(result.i_result != CM_OK){
			CM_Log("Michael*3");
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			data.DBRollback();
			data.DBClose();
			return result;
		}	
		CM_Log("Michael*4");
		salesplan.setIsBatch(new Integer(1));
		result.i_result = salesplan.Insert(data);
		CM_Log("Michael*5");
		if(result.i_result != CM_OK){
			CM_Log("Michael*6");
			result.ST_ErrorMsg = CM_getSysMsg("PE18"); 
			
      String ST_SQL="select * from sale_plan where SALE_PLAN_SN="+ CM_setSQLString(salesplan.getPlanID());
      CM_Log(ST_SQL);
      if (data.DBExecute(ST_SQL)==CM_OK){
        result.ST_ErrorMsg = CM_getSysMsg("ECK05");
      }
						
			data.DBRollback();
		  data.DBClose();
		  return result;
		}
		CM_Log("Michael*7");
		data.DBCommit();
		data.DBClose();
		return result;
	}
	/**
    描述             :updateSelfSalesPlan(方法名称)<br>
                      根据前台输入的条件，修改销售计划打包<br>
    @param		        SalesPlan(数据传输通道对象，用于与前台程序传输数据)<br>
                      salesplan
    @return           ctResult(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctResult updateSelfSalesPlan(SalesPlan salesplan){
		ctResult result = new ctResult();
		result.i_result = CM_OK;
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			data.DBRollback();
			data.DBClose();
			return result;
		}	
		CM_Log("Michael*1");
		result.i_result = salesplan.UpdateSelf(data);
		if(result.i_result != CM_OK){
			CM_Log("Michael*2");
			result.ST_ErrorMsg = CM_getSysMsg("PE18"); 
			data.DBRollback();
			data.DBClose();
			return result;
		}
		CM_Log("Michael*3");
		data.DBCommit();
		data.DBClose();
		return result;
	}
	/**
    描述             :updateAllSalesPlan(方法名称)<br>
                      根据前台输入的条件，修改销售计划打包<br>
    @param		        SalesPlan(数据传输通道对象，用于与前台程序传输数据)<br>
                      salesplan
    @return           ctResult(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctResult updateAllSalesPlan(SalesPlan salesplan){
		ctResult result = new ctResult();
		result.i_result = CM_OK;
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			data.DBRollback();
			data.DBClose();
			return result;
		}	
		CM_Log("Michael*1");
		result.i_result = salesplan.UpdateAll(data);
		if(result.i_result != CM_OK){
			CM_Log("Michael*2");
			result.ST_ErrorMsg = CM_getSysMsg("PE18"); 
			data.DBRollback();
			data.DBClose();
			return result;
		}
		CM_Log("Michael*3");
		data.DBCommit();
		data.DBClose();
		return result;
	}
	/**
    描述             :deleteSalesPlan(方法名称)<br>
                      根据前台输入的条件，删除销售计划打包<br>
    @param		        Vector(数据传输通道对象，用于与前台程序传输数据)<br>
                      V_StringID
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Type
    @return           ctResult(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctResult deleteSalesPlan(Vector V_StringID,String ST_Type){		
		SalesPlan salesplan = new SalesPlan();
		ctResult result = new ctResult();
		result.i_result = CM_OK;
		String ST_ID;
		CM_Log("Michael*1");
		if(V_StringID.size() <1) {
			CM_Log("Michael*2");
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_NOTINPUT);
			return result;
		}
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		CM_Log("Michael*3");
		if(result.i_result != CM_OK){
			CM_Log("Michael*4");
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			data.DBRollback();
			data.DBClose();
			return result;
		}
		CM_Log("Michael*5");
		for(int i = 0;i < V_StringID.size();i++)
		{
			ST_ID = (String) V_StringID.elementAt(i);
			CM_Log("Michael*6");
			result.i_result = salesplan.Delete(data,ST_ID);
			if(result.i_result != CM_OK){
				CM_Log("Michael*7");
				result.ST_ErrorMsg = CM_getSysMsg("PE18");
				data.DBRollback();
				data.DBClose();
				return result;
			}
			CM_Log("Michael*9");
		}
		CM_Log("Michael*8");
		data.DBCommit();
		data.DBClose();
		return result;
	}
}