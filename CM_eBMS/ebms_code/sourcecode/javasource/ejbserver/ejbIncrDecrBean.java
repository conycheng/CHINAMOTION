/**
 
       Class Name      				 :ejbIncrDecrBean.class<br>
       Parent Class    				 :CMCEjb.class<br>
       Related Class   				 :ctQryIncrDecr.class<br>
 															 CMData.class<br>
 															 CommOne.class<br>
 															 CommSet.class<br>
       Description    				 :这是一个商品损益管理的Bean对象，其中包括商品损益的几个处理过程<br>
       Methods        				 :delIncrDecr(Vector V_Id) return ctResult.<br>
																insIncrDecr(IncrDecrBill incrdecrbill) return ctQryIncrDecr.<br>
																qryIncrDecr(String ST_QryName,String ST_Logical,String ST_Input) return ctQryIncrDecr.<br> 
																qryIncrDecrDet(String ST_Id) return  ctQryIncrDecr.<br> 
       Creator        				 :Wang Yue<br>
       Create Date    				 :2001-05-11<br>
       Last Update    				 :<br>
       Programming Language		 :Java<br>
       compiler       				 :JDK1.3<br>
       Version       		  		 :1.0<br>
       Package       				   :<br>
       Remarks      				   :<br>
 
       Modification History<br>
               Programmer    Date              Amendments<br>
               Wang Yue     2001-05-11        

 
 
               .....
       Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.<br>
 */

package cm.ebms.cmc.cmcejb;
import server.cm.ebms.cmc.share.*;
import java.sql.*;
import java.util.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.billdetail.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;

import javax.ejb.*;
import cm.ebms.cmc.cmctransobj.*;


//==================================================================
//                                                                                           
//      Class IDCard    : ejbIncrDecrBean.class   			            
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
public class ejbIncrDecrBean extends CMCEjb implements javax.ejb.SessionBean{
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

	public ejbIncrDecrBean(){
		}
			
//Error_Code Map Begin
	//This Code is in the DataBase 's table:SysMessage
	final String CM_MSG_DELERROR 			= "ECK07";
	final String CM_MSG_NOTINPUT 			= "ECK08";
	final String CM_MSG_DATACONNECTERROR 	= "F1";
	final String CM_MSG_UPDATEERROR			= "ECK09";
	final String CM_MSG_INSERTERROR			= "ECK10";
	final String CM_MSG_SYSTEMERROR			= "ECK01";
	
//Error_Code Map End		

  /**
    描述             : delIncrDecr<br>
    				          损益单作废<br>
		@param						Vector(调拨单号)<br>       
											V_Id                          
	  @return           ctResult(CM_OK--成功，Other---失败：)<br>       
	  @author           Wang Yue<br>                      
	  @since            2001-4-18 17:30           
    */
	
	public ctResult delIncrDecr(Vector V_Id){		

		ctResult result = new ctResult();
		result.i_result = CM_OK;
		
		IncrDecrBill incrdecrbill;
		StoreLevel storelevel;
		IncrDecrBillDetail incrdecrbilldetail;
        
    //Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		CM_Log("Connect the Data Pool");
		//Begin Trans	
		String ST_Id;	
		for (int i=0;i<V_Id.size();i++) {
			incrdecrbill = new IncrDecrBill();
			ST_Id = (String)V_Id.elementAt(i);
			incrdecrbill.setRecordnum(ST_Id);  //损益单号
			result.i_result = incrdecrbill.getAllDetail(data);   
	    if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
		   CM_Log("incrdecrbill.getAllDetail Error");    
		   data.DBRollback(); 
		   data.DBClose();
		   return result;
	    }		 
	   	
	   	Vector V_Detail = new Vector();
	   	String ST_ModelCode;
	   	String ST_BatchCode;
	   	String ST_GoodsNo;
	   	String ST_TranSite;
	   	Long L_Qty;
	   	V_Detail = 	incrdecrbill.getIndepotDetail();
	   	//IncrDecrBillDetail incrdecrbilldetail;
	   	for (int j=0;j<V_Detail.size();j++) {

				    //调库存
				    storelevel = new StoreLevel();
				    //incrdecrbill = new IncrDecrBill() ;
				    String ST_TranType = CM_TRANTYPE_INCRDECRDEL;
			      incrdecrbilldetail = new IncrDecrBillDetail();
			      incrdecrbilldetail = (IncrDecrBillDetail)V_Detail.elementAt(j);
			      ST_ModelCode = (String)incrdecrbilldetail.getProductcode();
			      ST_BatchCode = (String)incrdecrbilldetail.getBatchcode();
			      ST_GoodsNo = (String)incrdecrbilldetail.getGoodsn();
			      ST_TranSite = (String)incrdecrbill.getShopid();
			      L_Qty = (Long)incrdecrbilldetail.getQuantity();
			      if (L_Qty == null)
			      {
			      	 L_Qty = new Long(0);
			      }  
			    	storelevel.setBillId(ST_Id);
			      storelevel.setModelCode(ST_ModelCode);
			      storelevel.setBatchCode(ST_BatchCode);
			      storelevel.setGoodsNO(ST_GoodsNo);
			      storelevel.setTranSite(ST_TranSite);
			      storelevel.setQty(L_Qty);
			
				    result.i_result = storelevel.StoreLevelCtrl(data,ST_TranType);
				    if(result.i_result != CM_OK){
					   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
					   data.DBClose();
					   return result;
				    }		    
			
						result.i_result = incrdecrbill.Delete(data);
				    if(result.i_result != CM_OK){
					   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
					   data.DBClose();
					   return result;
				    }		    
      }
		}	
	    
	//Commit Trans
		data.DBCommit();
		data.DBClose();
		return result;
	}

  /**
    描述             : insIncrDecr<br>
    				          损益单录入<br>
		@param						IncrDecrBill(损益单对象)<br>       
											incrdecrbill                          
	  @return           ctQryIncrDecr(CM_OK--成功，Other---失败：)<br>       
	  @author           Wang Yue<br>                      
	  @since            2001-4-18 17:30           
    */
	
	public ctQryIncrDecr insIncrDecr(IncrDecrBill incrdecrbill){
		ctQryIncrDecr result = new ctQryIncrDecr();
		result.i_result = CM_OK;
			
    //Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBClose();
			return result;
		}	
		CM_Log("Connect the Data Pool:OK");
		
		//add commset
		Long   L_Qty; 
  	String ST_BarCode;
	  String ST_GoodsFirstCode;
		String ST_ModelCode;
		String ST_BatchID;
		String ID;
		String ST_Memo;
		String ST_TranSiteBegin;
		String ST_TranType;
		Vector V_Detail = new Vector();
		
    
		ID = incrdecrbill.getRecordnum();
		ST_TranType = incrdecrbill.getTranType();
		ST_TranSiteBegin = incrdecrbill.getShopid();
		IncrDecrBillDetail I_Detail = new IncrDecrBillDetail();
		Vector V_CommOne = new Vector();
		V_CommOne = incrdecrbill.getCommoditySet();
		CommSet commset = new CommSet();
		commset.VCommOne = new Vector();
		commset.VCommTwo = new Vector();
		commset.VCommThr = new Vector();
    for (int i=0;i<V_CommOne.size(); i++)
		{		
		   CommOne comm1=new CommOne();
		   comm1 = (CommOne)V_CommOne.elementAt(i);
		   ST_BarCode = comm1.getBarCode();
		   L_Qty = comm1.getQty();
		   ST_Memo = comm1.getMemo();
		   CM_Log("AddinByBarCode:i=" +i+"-->" +L_Qty.intValue());
		   //AddinByBarCode(CMData data,String ST_BarCode,int i_Count)
		   result.i_result = commset.AddinByBarCode(data,ST_BarCode,L_Qty.intValue(),ST_Memo);
			 if(result.i_result != CM_OK){
				  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
				  data.DBRollback();
				  data.DBClose();
				  return result;
			 }			
		}		
		int n=0;
		
    CM_Log("sortVCommOne:begin"); 
	  result.i_result = commset.sortVCommOne();
	  if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg("ECK23"); 
		   data.DBRollback();
		   data.DBClose();
		   return result;
	  }	
	  
	    incrdecrbill.setIfdelete(new Integer(CM_UNDELETED));
	  	result.i_result = incrdecrbill.Insert(data);
	    if(result.i_result != CM_OK){
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }	
	    		 
		  CM_Log("VCommOne size:"+commset.VCommOne.size());		  
		  for (int i=0;i<commset.VCommOne.size(); i++)
		  {	  	
		  	n = n +1;
		  	int i_qty;
		  	CommOne comm1 = new CommOne();
		  	comm1 = (CommOne)commset.VCommOne.elementAt(i);
		  	ST_ModelCode = (String)(comm1.getModelCode());
		  	ST_BarCode = (String)(comm1.getBarCode());
		  	ST_BatchID = null;
		  	
		  	I_Detail = new IncrDecrBillDetail();
				V_Detail = new Vector();		  	
        //(损益记录号,损益商品序列号,批次码,品类编号,数量,备注,商品外码)		   
		  	I_Detail.setRecordnum(ID);
		    I_Detail.setProductid(new Integer(n));
		    I_Detail.setBarCode(ST_BarCode);//三码合一前台用
		    I_Detail.setBatchcode(ST_BatchID);//批次码
		  	I_Detail.setProductcode(ST_ModelCode);
		  	I_Detail.setQuantity(new Long(comm1.getCount()));
		  	I_Detail.setRemarks(comm1.ST_Data);//get备注
		  	I_Detail.setGoodsn(ST_BarCode);
		  	CM_Log("Add CommOne V_Detail:barcode="+ST_BarCode);
		  	V_Detail.addElement(I_Detail);
        incrdecrbill.setIndepotDetail(V_Detail);	  	
        
		  	result.i_result = incrdecrbill.InsertDetail(data);
		    if(result.i_result != CM_OK){
			     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			     data.DBRollback();
			     data.DBClose();
			     return result;
		    }	
		  }		  
/*
		  CM_Log("VCommTwo size:"+commset.VCommTwo.size());	
		  for (int i=0;i<commset.VCommTwo.size(); i++)
		  {
		  	CommTwo comm2 = new CommTwo();
		  	comm2 = (CommTwo)commset.VCommTwo.elementAt(i);
		  	L_Qty = new Long((long)(comm2.getCount()));
        CM_Log("VCommTwo:i=" +i+"-->" +L_Qty.intValue());
      }
*/		
		  Vector V_inCommTwo = new Vector();
		  if(commset.VCommTwo.size() == CM_OK){
         result.i_result = CM_OK;
			}	
      else{				  
				  V_inCommTwo = commset.getVCommTwoSort();
		  }
		  /*
		  if(V_inCommTwo.size() == CM_OK){
			   result.ST_ErrorMsg = CM_getSysMsg("ECK23"); 
			   data.DBRollback();
			   data.DBClose();
			   return result;
			}	
			*/	  
		  CM_Log("VCommTwo size:"+V_inCommTwo.size());	
		  for (int i=0;i<V_inCommTwo.size(); i++)
		  {
		  	V_Detail = new Vector();
		  	n = n +1;
		  	I_Detail = new IncrDecrBillDetail();
		  	CommTwo comm2 = new CommTwo();
		  	comm2 = (CommTwo)V_inCommTwo.elementAt(i);
		  	ST_ModelCode = (String)(comm2.getModelCode());
		  	ST_BatchID = (String)(comm2.getBatchID());
		  	L_Qty = (Long)(comm2.getQty());
		  	
		  	//ST_ModelCode = (CommTwo)(commset.elementAt(i)).getModelCode();
		  	//ST_BatchID = (CommTwo)(commset.elementAt(i)).getBatchID();
        //(损益记录号,损益商品序列号,批次码,品类编号,数量,备注,商品外码		  	)		  	

		  	I_Detail.setRecordnum(ID);
		    I_Detail.setProductid(new Integer(n));
		    I_Detail.setBarCode(ST_BatchID);//三码合一前台用
		    I_Detail.setBatchcode(ST_BatchID);//批次码
		  	I_Detail.setProductcode(ST_ModelCode);
		  	I_Detail.setQuantity(L_Qty);
		  	I_Detail.setRemarks(comm2.ST_Data);//get备注
		  	I_Detail.setGoodsn(null);//商品外码=null
		  	CM_Log("Add CommTwo V_Detail");
		  	V_Detail.addElement(I_Detail);
        incrdecrbill.setIndepotDetail(V_Detail);	  
        //incrdecrbill.setIfdelete(new Integer(CM_UNDELETED));	
		  	result.i_result = incrdecrbill.InsertDetail(data);
		    if(result.i_result != CM_OK){
			     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			     data.DBRollback();
			     data.DBClose();
			     return result;
		    }	
		  }
		  for (int i=0;i<commset.VCommThr.size(); i++)
		  {
		  	V_Detail = new Vector();
		  	I_Detail = new IncrDecrBillDetail();
		  	n = n +1;
		  	CommThr comm3 = new CommThr();
		  	comm3 = (CommThr)commset.VCommThr.elementAt(i);
		  	ST_ModelCode = (String)(comm3.getModelCode());
		  	ST_BarCode = (String)(comm3.getBarCode());
        //(损益记录号,损益商品序列号,批次码,品类编号,数量,备注,商品外码		  	)
		  	I_Detail.setRecordnum(ID);
		    I_Detail.setProductid(new Integer(n));
		    I_Detail.setBarCode(ST_BarCode);//三码合一前台用
		    I_Detail.setBatchcode(null);//批次码=null
		  	I_Detail.setProductcode(ST_ModelCode);
		  	I_Detail.setQuantity(new Long(comm3.getCount()));
		  	I_Detail.setRemarks(comm3.ST_Data);//get备注
		  	I_Detail.setGoodsn(comm3.getBarCode());
		  	CM_Log("Add CommThr V_Detail");
		  	V_Detail.addElement(I_Detail);
		  	//incrdecrbill.setIfdelete(new Integer(CM_UNDELETED));
        incrdecrbill.setIndepotDetail(V_Detail);
		  	result.i_result = incrdecrbill.InsertDetail(data);
		    if(result.i_result != CM_OK){
			     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			     data.DBRollback();
			     data.DBClose();
			     return result;
		    }	
		  }
		  
    if (ST_TranType == CM_TRANTYPE_INCRDECRINS)
    {
		    //调库存
		    //数据,交易类型,商品集，单号，交易点,目的交易点
		    StoreLevel storelevel = new StoreLevel();
		    ST_TranType = CM_TRANTYPE_INCRDECRINS;
		    
		    String ST_TranSiteEnd="";
		    CM_Log("CtrlFromCommset ID:"+ID);
		    result.i_result = storelevel.CtrlFromCommset(data,ST_TranType,commset,ID,ST_TranSiteBegin,ST_TranSiteEnd);        
		    if(result.i_result != CM_OK){
			   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
			   data.DBRollback(); 
			   data.DBClose();
			   return result;
		    }
		    data.DBCommit();
		}		

		CM_Log("incrdecrbill.getAllDetail Begin ID:"+ID);    
		result.i_result = incrdecrbill.getAllDetail(data);   
    if(result.i_result != CM_OK){
	   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
	   CM_Log("incrdecrbill.getAllDetail Error");    
	   data.DBRollback(); 
	   data.DBClose();
	   return result;
    }		 
    
		CM_Log("result.incrdecrbill!!!");    
		result.incrdecrbill = incrdecrbill;
		
		data.DBClose();
		return result;
	}

  /**
    描述             : qryIncrDecr<br>
    				          损益单查询(条件查询)<br>
		@param						String(查询条件)<br>       
											ST_QryName                          
		@param						String(查询逻辑条件)<br>       
											ST_Logical                          
		@param						String(查询内容)<br>       
											ST_Input                          
	  @return           ctQryIncrDecr(CM_OK--成功，Other---失败：)<br>       
	  @author           Wang Yue<br>                      
	  @since            2001-4-18 17:30           
    */

	public ctQryIncrDecr qryIncrDecr(String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQryIncrDecr result = new ctQryIncrDecr();
		result.i_result = CM_OK;
		String ST_ColumnName;
		
		ST_ColumnName = CM_getColumnName(CM_MODEL_INCRDECR,ST_QryName);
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
		CM_Log("Connect Data:OK");
	//Make SQL String
		String ST_Sql;
		ST_Sql = "SELECT SN,LOST_REC.STOR_ID,store.stor_name,"+
		         "LOST_NUM,LOST_DESC,LOST_REC.PERS_USERNAME,"+
		         "EMPLOYEE.PERS_NAME,LOST_REC.IF_DELETE "+
             "FROM LOST_REC ,EMPLOYEE,store "+
             "where LOST_REC.PERS_USERNAME = EMPLOYEE.PERS_USERNAME "+
             "AND LOST_REC.STOR_ID = store.STOR_ID "+
             "AND LOST_REC.IF_DELETE = " + CM_UNDELETED + " and ";

/*
		ST_Sql = "SELECT SN,STOR_ID,LOST_NUM,LOST_DESC,PERS_USERNAME,IF_DELETE" +
    	   " FROM LOST_REC WHERE ";
*/    	   
    	ST_Sql = ST_Sql + ST_ColumnName + ST_Logical + CM_setSQLString(ST_Input);
    	result.V_QryIncrDecr = new Vector();
    	CM_Log("ST_Sql:"+ST_Sql);
    	IncrDecrBill incrdecrbill;
    	
    	int i_Count = 0;
    	String s;
    	ResultSet   resSet;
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
				incrdecrbill = new IncrDecrBill();
				
				incrdecrbill.setRecordnum(resSet.getString("SN"));
				incrdecrbill.setShopid(resSet.getString("STOR_ID"));
				incrdecrbill.setShopName(resSet.getString("STOR_NAME"));
				s = resSet.getString("LOST_NUM");
				incrdecrbill.setQuantity((s != null) ? new Long(s) : null);
				
				incrdecrbill.setRemarks(resSet.getString("LOST_DESC"));
				incrdecrbill.setUsername(resSet.getString("PERS_USERNAME"));
				incrdecrbill.setPersName(resSet.getString("PERS_NAME"));
				incrdecrbill.setIfdelete(new Integer(resSet.getString("IF_DELETE")));							
				
			//Add to Vector 
				result.V_QryIncrDecr.addElement(incrdecrbill);
				CM_Log("Add to Vector:OK");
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
		//data.DBCommit();
		data.DBClose();
		return result;			
	}	
	
  /**
    描述             : qryIncrDecrDet<br>
    				          损益单查询明细<br>
		@param						String(损益单号)<br>       
											ST_Id                          
	  @return           ctQryIncrDecr(CM_OK--成功，Other---失败：)<br>       
	  @author           Wang Yue<br>                      
	  @since            2001-4-18 17:30           
    */
	public ctQryIncrDecr qryIncrDecrDet(String ST_Id){		
		ctQryIncrDecr result = new ctQryIncrDecr();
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
		CM_Log("Connect the Data Pool:OK");
		IncrDecrBill incrdecrbill = new IncrDecrBill();
		//Begin Trans	
		incrdecrbill.setRecordnum(ST_Id);
		incrdecrbill.setIfdelete(new Integer(CM_UNDELETED));
		CM_Log("incrdecrbill.getAllDetail Begin ST_Id:"+ST_Id);    
		result.i_result = incrdecrbill.getAllDetail(data);   
    if(result.i_result != CM_OK){
	   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
	   CM_Log("incrdecrbill.getAllDetail Error");    
	   data.DBRollback(); 
	   data.DBClose();
	   return result;
    }		 		

		result.incrdecrbill = incrdecrbill;
		data.DBClose();
		return result;
	}

}