/**
 
       Class Name      				 :ejbOrderBillBean.class<br>
       Parent Class    				 :CMCEjb.class<br>
       Related Class   				 :ctQryOrderBill.class
                                ctResult.class
       Description    				 :这是一个定单的Bean对象<br>
       Methods        				 :queryOrderBill
                                queryOrderBillOne
                                insertOrderBill
                                updateOrderBill
                                deleteOrderBill
                                cancelOrderBill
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
import javax.ejb.*;
import javax.naming.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import server.cm.ebms.cmc.share.*;
/**
                                                                                           
	描述           ejbOrderBillBean.class<br>  			                                       
								 这是一个定单的Bean对象<br>
	@author        Michael<br>                                                        
	@since     		 2001-03-30<br>       															         
	@version       1.0<br>                                                                                        
 */
public class ejbOrderBillBean extends CMCEjb 
//implements javax.ejb.SessionBean, javax.ejb.SessionSynchronization
{
	//This Code is in the DataBase 's table:SysMessage
	final String CM_MSG_DELERROR 			    = "E7";
	final String CM_MSG_NOTINPUT 			    = "E8";
	final String CM_MSG_DATACONNECTERROR 	= "F1";
	final String CM_MSG_UPDATEERROR		  	= "E9";
	final String CM_MSG_INSERTERROR		  	= "E10";
	final String CM_MSG_SYSTEMERROR		  	= "E1";

	/**
    描述             :queryOrderBill(方法名称)<br>
                      根据前台输入的条件，得到定单<br>
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_QryName
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Logical
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Input
    @return           ctQryOrderBill(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctQryOrderBill queryOrderBill(String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQryOrderBill result = new ctQryOrderBill();
		result.i_result = CM_OK;
		String ST_ColumnName;
		ST_ColumnName = CM_getColumnName("STOCK_REC",ST_QryName);
		CM_Log(ST_QryName);
		CM_Log(ST_Logical);
		CM_Log(ST_Input);
		
		CM_Log("column is :"+ST_ColumnName);
		if(ST_ColumnName.equals(""))	
		{
		  CM_Log(ST_QryName);
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
			return result;
		}					
		CMData data = new CMData();
		CM_Log("Michael3_________");
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
		  CM_Log("Michael4_________");
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			return result;
		}
		String ST_Sql;
		if(ST_ColumnName.equals("STOC_ARRIVE_DATE")){
		  ST_Sql ="SELECT a.STOC_NO,a.SUPPLY_ID,a.STOC_GOODS_NUM,"     
		  + "a.STOC_GOODS_AMOUNT,a.STOC_DATE,a.STOC_MARK,"       
		  + "a.PERS_USERNAME,a.STOC_BARGAIN_NO,a.STOR_ID,a.IF_DELETE, "
		  + "TO_CHAR(a.STOC_ARRIVE_DATE,'YYYY-MM-DD') STOCARRIVEDATE,"
		  + "b.SUPPLY_NAME,"                                     
		  + "c.STOR_NAME "                                       
		  + " FROM STOCK_REC a,SUPPLIER b,STORE c WHERE a.IF_DELETE=0 and"        
		  + " a.SUPPLY_ID=b.SUPPLY_ID and "                      
		  + " a.STOR_ID  =c.STOR_ID and a."  
		  + ST_ColumnName + ST_Logical ;
      ST_Sql =ST_Sql+CM_setSQLStringDate(ST_Input);
    }
    else{
      ST_Sql ="SELECT a.STOC_NO,a.SUPPLY_ID,a.STOC_GOODS_NUM,"     
		  + "a.STOC_GOODS_AMOUNT,a.STOC_DATE,a.STOC_MARK,"       
		  + "a.PERS_USERNAME,a.STOC_BARGAIN_NO,a.STOR_ID,a.IF_DELETE, "
		  + "TO_CHAR(a.STOC_ARRIVE_DATE,'YYYY-MM-DD') STOCARRIVEDATE,"
		  + "b.SUPPLY_NAME,"                                     
		  + "c.STOR_NAME "                                       
		  + " FROM STOCK_REC a,SUPPLIER b,STORE c WHERE a.IF_DELETE=0 and"        
		  + " a.SUPPLY_ID=b.SUPPLY_ID and "                      
		  + " a.STOR_ID  =c.STOR_ID and a."  
		  + ST_ColumnName + ST_Logical + "'"+ST_Input+"'";
    }
    result.V_OrderBill = new Vector();
    OrderBill orderbill;
    int i_Count = 0;
    ResultSet   resSet1;
    try{
      CM_Log("Michael5_________");
      CM_Log("Michae24_________:"+ST_Sql);
	  	resSet1 = data.DBSelect(ST_Sql);
		  if(resSet1==null) {
		  	CM_Log("Michael6_________");
	  	  result.i_result = CM_ERROR;
	  		result.ST_ErrorMsg = CM_getSysMsg("PE18");
	  		data.DBRollback();
	  		data.DBClose();
		    return result;
	    }
	    int i1=0;
	    while(resSet1.next())
		  {
		  	i1+=1;
		  	CM_Log("i1 is "+i1);
		  	CM_Log("Michael8_________");
			  orderbill = new OrderBill();
			  orderbill.setBillid 	  (resSet1.getString("STOC_NO"));
			  CM_Log("Michael8111_________");
			  orderbill.setSupplyId 	(resSet1.getString("SUPPLY_ID"));
			  CM_Log("Michael8112_________");
			  String st_tmp1=resSet1.getString("STOC_GOODS_NUM");
			  if(st_tmp1==null) st_tmp1="0";
			  orderbill.setQuantity 	(new Long(st_tmp1));
			  CM_Log("Michael8113_________");
			  st_tmp1=resSet1.getString("STOC_GOODS_AMOUNT");
			  if(st_tmp1==null) st_tmp1="0";
			  orderbill.setPayment 	  (new Float(st_tmp1));
			  CM_Log("Michael8114_________");
			  String s=resSet1.getString("STOC_DATE");
			  if (s==null){
        	s="2000-01-01";
				}
				else
				if (!s.trim().equals("")){ 
						int i=0;
						i=s.indexOf(" ");
						s=s.substring(0,i);
				}
				orderbill.setBillDate(s);
			  orderbill.setRemark 	  (resSet1.getString("STOC_MARK"));
			  CM_Log("Michael8115_________");
			  orderbill.setMaker 	    (resSet1.getString("PERS_USERNAME"));
			  CM_Log("Michael8116_________");
			  orderbill.setInvoiceid 	(resSet1.getString("STOC_BARGAIN_NO"));
			  CM_Log("Michael8117_________");
			  orderbill.setStore_ID 	(resSet1.getString("STOR_ID"));
			  CM_Log("Michael8118_________");
			  
			  orderbill.setStor_ID_Name(resSet1.getString("STOR_NAME"));
			  orderbill.setSupply_ID_Name(resSet1.getString("SUPPLY_NAME"));
			  			  
			  s=resSet1.getString("IF_DELETE");
			  if(s==null) s="0";
			  orderbill.setDelete 	  (new Integer(s));
			  CM_Log("Michael8119_________");
			  s=resSet1.getString("STOCARRIVEDATE");
			  orderbill.setStore_Date(s);
			  CM_Log("Michael8119_________");
			  s=orderbill.getSupplyId();
			  CM_Log("Michael12,_________"+s);
			  result.V_OrderBill.addElement(orderbill);
		  }
	  }
	  catch (SQLException e)
	  {
	  	CM_Log("Michael13_________");
	  	result.i_result = CM_SYSERROR;
		  result.ST_ErrorMsg = CM_getSysMsg("E15");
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
    描述             :queryOrderBillOne(方法名称)<br>
                      根据前台输入的条件，得到定单<br>
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_QryName
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Logical
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Input
    @return           ctQryOrderBill(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctQryOrderBill queryOrderBillOne(String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQryOrderBill result = new ctQryOrderBill();
		result.i_result = CM_OK;
		String ST_ColumnName;
		ST_ColumnName = CM_getColumnName("STOCK_REC",ST_QryName);
		CM_Log(ST_QryName);
		CM_Log(ST_Logical);
		CM_Log(ST_Input);
		
		CM_Log("column is :"+ST_ColumnName);
		if(ST_ColumnName.equals(""))	
		{
		  CM_Log(ST_QryName);
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
			return result;
		}					
		CMData data = new CMData();
		CM_Log("Michael3_________");
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
		  CM_Log("Michael4_________");
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			return result;
		}
		String ST_Sql;
		if(ST_ColumnName.equals("STOC_ARRIVE_DATE")){
		  ST_Sql ="SELECT a.STOC_NO,a.SUPPLY_ID,a.STOC_GOODS_NUM,"     
		  + "a.STOC_GOODS_AMOUNT,a.STOC_DATE,a.STOC_MARK,"       
		  + "a.PERS_USERNAME,a.STOC_BARGAIN_NO,a.STOR_ID,a.IF_DELETE, "
		  + "TO_CHAR(a.STOC_ARRIVE_DATE,'YYYY-MM-DD') STOCARRIVEDATE,"
		  + "b.SUPPLY_NAME,"                                     
		  + "c.STOR_NAME "                                       
		  + " FROM STOCK_REC a,SUPPLIER b,STORE c WHERE a.IF_DELETE=0 and"        
		  + " a.SUPPLY_ID=b.SUPPLY_ID and "                      
		  + " a.STOR_ID  =c.STOR_ID and a."  
		  + ST_ColumnName + ST_Logical ;
      ST_Sql =ST_Sql+CM_setSQLStringDate(ST_Input);
    }
    else{
      ST_Sql ="SELECT a.STOC_NO,a.SUPPLY_ID,a.STOC_GOODS_NUM,"     
		  + "a.STOC_GOODS_AMOUNT,a.STOC_DATE,a.STOC_MARK,"       
		  + "a.PERS_USERNAME,a.STOC_BARGAIN_NO,a.STOR_ID,a.IF_DELETE,"
		  + "TO_CHAR(a.STOC_ARRIVE_DATE,'YYYY-MM-DD') STOCARRIVEDATE,"
		  + "b.SUPPLY_NAME,"                                     
		  + "c.STOR_NAME "                                       
		  + " FROM STOCK_REC a,SUPPLIER b,STORE c WHERE a.IF_DELETE=0 and"        
		  + " a.SUPPLY_ID=b.SUPPLY_ID and "                      
		  + " a.STOR_ID  =c.STOR_ID and a."  
		  + ST_ColumnName + ST_Logical + "'"+ST_Input+"'";
    }
    result.V_OrderBill = new Vector();
    OrderBill orderbill;
    int i_Count = 0;
    ResultSet   resSet1;
    try{
      CM_Log("Michael5_________");
      CM_Log("Michae24_________:"+ST_Sql);
	  	resSet1 = data.DBSelect(ST_Sql);
		  if(resSet1==null) {
		  	CM_Log("Michael6_________");
	  	  result.i_result = CM_ERROR;
	  		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
	  		data.DBRollback();
	  		data.DBClose();
		    return result;
	    }
	    int i1=0;
	    while(resSet1.next())
		  {
		  	i1+=1;
		  	CM_Log("i1 is "+i1);
		  	CM_Log("Michael8_________");
			  orderbill = new OrderBill();
			  orderbill.setBillid 	  (resSet1.getString("STOC_NO"));
			  CM_Log("Michael8111_________");
			  orderbill.setSupplyId 	(resSet1.getString("SUPPLY_ID"));
			  CM_Log("Michael8112_________");
			  orderbill.setQuantity 	(new Long(resSet1.getString("STOC_GOODS_NUM")));
			  CM_Log("Michael8113_________");
			  
			  // start Modified by Huaquan.Chen at 2002/01/24 14:00.
			  //orderbill.setPayment   (new Float(resSet1.getString("STOC_GOODS_AMOUNT")));
			  String temp = resSet1.getString("STOC_GOODS_AMOUNT");
			  if(temp !=null && !temp.equals("")){
			  	   orderbill.setPayment (new Float(temp.trim()));
			  }else {
			  		orderbill.setPayment (null);
			  }
			  // end modify
			  
			  CM_Log("Michael8114_________");
			  String s=resSet1.getString("STOC_DATE");
			  if (s==null){
        	s="2000-01-01";
				}
				else
				if (!s.trim().equals("")){
						int i=0;
						i=s.indexOf(" ");
						s=s.substring(0,i);
				}
				orderbill.setBillDate(s);
			  orderbill.setRemark 	  (resSet1.getString("STOC_MARK"));
			  CM_Log("Michael8115_________");
			  orderbill.setMaker 	    (resSet1.getString("PERS_USERNAME"));
			  CM_Log("Michael8116_________");
			  orderbill.setInvoiceid 	(resSet1.getString("STOC_BARGAIN_NO"));
			  CM_Log("Michael8117_________");
			  orderbill.setStore_ID 	(resSet1.getString("STOR_ID"));
			  CM_Log("Michael8118_________");
			  s=resSet1.getString("IF_DELETE");
			  if(s==null) s="0";
			  orderbill.setDelete 	  (new Integer(s));
			  
			  orderbill.setStor_ID_Name(resSet1.getString("STOR_NAME"));
			  orderbill.setSupply_ID_Name(resSet1.getString("SUPPLY_NAME"));
			  CM_Log("Michael8119_________");
			  s=resSet1.getString("STOCARRIVEDATE");
			  orderbill.setStore_Date(s);
			  CM_Log("Michael8119_________");
			  orderbill.getOrderDetail(data); //query one
			  s=orderbill.getSupplyId();
			  CM_Log("Michael12,_________"+s);
			  result.V_OrderBill.addElement(orderbill);
		  }
	  }
	  catch (SQLException e)
	  {
	  	CM_Log("Michael13_________");
	  	result.i_result = CM_SYSERROR;
		  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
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
    描述             :insertOrderBill(方法名称)<br>
                      根据前台输入，增加定单<br>
    @param		        OrderBill(数据传输通道对象，用于与前台程序传输数据)<br>
                      orderbill
    @return           ctResult(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctResult insertOrderBill(OrderBill orderbill){
		ctResult result = new ctResult();
		result.i_result = CM_OK;
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			CM_Log("Michael13_________");
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}	
		CM_Log("Michael17_________到货日期"+orderbill.getStore_Date());
		orderbill.setDelete(new Integer(CM_UNDELETED));
		result.i_result = orderbill.Insert(data);
		CM_Log("Michael14_________");
		if(result.i_result != CM_OK){
			CM_Log("Michael15_________");
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			
			String ST_SQL="select * from stock_rec where STOCK_NO="+"'"+ CM_setSQLString(orderbill.getBillid())+"'";
      CM_Log(ST_SQL);
      if (data.DBExecute(ST_SQL)==CM_OK){
        result.ST_ErrorMsg = CM_getSysMsg("ECK05");
      }

			data.DBRollback();
			data.DBClose();
			return result;
		}
		data.DBCommit();
		data.DBClose();
		return result;
	}
	/**
    描述             :updateOrderBill(方法名称)<br>
                      根据前台输入，修改定单<br>
    @param		        OrderBill(数据传输通道对象，用于与前台程序传输数据)<br>
                      orderbill
    @return           ctResult(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctResult updateOrderBill(OrderBill orderbill){
		ctResult result = new ctResult();
		result.i_result = CM_OK;
		CMData data = new CMData();
		CM_Log("Michael__1_________");
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			CM_Log("Michael__2_________");
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		CM_Log("Michael__3_________");
		//result.i_result = orderbill.UpdateOne(data);
		result.i_result = orderbill.Update(data);
		if(result.i_result != CM_OK){
			CM_Log("Michael__4_________");
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			data.DBRollback();
			data.DBClose();
		}
		CM_Log("Michael__5_________");
		data.DBCommit();
		data.DBClose();
		return result;
	}
	/**
    描述             :deleteOrderBill(方法名称)<br>
                      根据前台输入，删除定单<br>
    @param		        OrderBill(数据传输通道对象，用于与前台程序传输数据)<br>
                      orderbill
    @return           ctResult(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctResult deleteOrderBill(Vector V_StringID,String ST_Type){
		String ST_ID;
		OrderBill orderbill = new OrderBill();
		ctResult result = new ctResult();
		result.i_result = CM_OK;
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		CM_Log("Michael2_________");
		if(result.i_result != CM_OK){
			CM_Log("Michael3_________");
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		for(int i = 0;i < V_StringID.size();i++)
		{
			CM_Log("Michael4_________");
			ST_ID = (String) V_StringID.elementAt(i);
			result.i_result = orderbill.Delete(data,ST_ID);
		  if(result.i_result != CM_OK){
			  CM_Log("Michael5_________");
			  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			  data.DBRollback();
			  data.DBClose();
			  return result;
		  }
		}
		CM_Log("Michael6_________");
		data.DBCommit();
		data.DBClose();
		return result;
	}
	/**
    描述             :deleteOrderBill(方法名称)<br>
                      根据前台输入，作废定单<br>
    @param		        OrderBill(数据传输通道对象，用于与前台程序传输数据)<br>
                      orderbill
    @return           ctResult(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctResult cancelOrderBill(Vector V_StringID,String ST_Type){
		String ST_ID;
		OrderBill orderbill = new OrderBill();
		ctResult result = new ctResult();
		result.i_result = CM_OK;
		CMData data = new CMData();
		//orderbill.setDelete(new Integer(1));
		result.i_result = data.DBConnect();
		CM_Log("Michael2_________");
		if(result.i_result != CM_OK){
			CM_Log("Michael3_________");
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		for(int i = 0;i < V_StringID.size();i++)
		{
			CM_Log("Michael4_________");
			ST_ID = (String) V_StringID.elementAt(i);
			//result.i_result = orderbill.Delete(data,ST_ID);
			String ST_SQL="UPDATE STOCK_REC "
			  +" SET  IF_DELETE="+CM_setSQLString(new Integer(CM_DELETED))+","
			  +" STOC_CANCEL_RESON=" + "'" + ST_Type + "'"
			  +" WHERE STOC_NO='"+ST_ID+"'";
			CM_Log(ST_SQL);
			if (data.DBExecute(ST_SQL)==CM_OK){
				result.i_result = CM_OK;
			}
			else{
			  result.i_result = CM_ERROR;
			  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
				data.DBRollback();
			  data.DBClose();
			  return result;
			}
	  }
	  data.DBCommit();
		data.DBClose();
		return result;
  }
}
