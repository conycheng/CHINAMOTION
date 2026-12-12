/** 
 
       Class Name      				 :ejbSendBack.class<br>
       Parent Class    				 :CMCEjb.class<br>
       Related Class   				 :ctinExchange.class<br>
 															 CMData.class<br>
 															 CommOne.class<br>
 															 CommSet.class<br>
       Description    				 :这是一个商品调拨管理的Bean对象，其中包括商品调拨的几个处理过程<br>
       Methods        				 :delSendBack(Vector V_Id).<br>
																qrySendBack(String ST_QryName,String ST_Logical,String ST_Input).<br>
																qrySendBackAll(Vector V_Id).<br>
																setSendBack(ctinSendBack ctinsendback).<br>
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
import java.lang.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.billdetail.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;


import cm.ebms.cmc.cmctransobj.*;
import javax.ejb.*;

//==================================================================
//                                                                                           
//      Class IDCard    : ejbSendBack.class   			            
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
//              .....                                               
//      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.     
//==================================================================
public class ejbSendBackBean extends CMCEjb  implements javax.ejb.SessionBean{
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

	public ejbSendBackBean(){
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
	final String CM_MSG_DATANOTFOUND		= "ECK03";
	final String CM_MSG_SELEBARCODEERR	= "ECK18";
	final String CM_MSG_BILLMOVEOK      = "ECK21";	
  final String CM_MSG_DATAFOUNDERROR 	= "ECK05";		
	
	
//Error_Code Map End		


//==========================================================================
//Name:delSendBack(Vector V_Id)<br>
//Author:	Wang Yue<br>
//Date:		2001-04-05<br>
//Discribtion:退厂单作废<br>
//            交易类型---CM_ST_BACKCANCEL<br>
//ReturnValue:ctResult<br>
//			  ctResult.i_result : CM_OK--------successful<br>
//			  			 		  Other--------unsuccessful<br>
//==========================================================================		

	public ctResult delSendBack(Vector V_Id){		

		ctResult result = new ctResult();
		result.i_result = CM_OK;
		
		SendBackBill sendbackbill;
    SendBackDetail S_Detail;
    String ST_TranType = CM_ST_BACKCANCEL;    
//Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			CM_Log("Connect the Data Pool:Error");
			data.DBRollback();
			data.DBClose();
			return result;
		}
		//Begin Trans	
		String ST_Id;	
		String ST_ModelCode;
		String ST_BarCode=null;
		Long   L_Qty;
		
		for (int i=0;i<V_Id.size();i++) {
			sendbackbill = new SendBackBill();
		
			Vector V_SDetail = new Vector();
			String ST_TranSiteBegin=null;
  		String ST_TranSiteEnd=null;

			ST_Id = (String)V_Id.elementAt(i);
			sendbackbill.setBillid(ST_Id);
			
			result.i_result = sendbackbill.getSendBackDetail(data);
      if(result.i_result != CM_OK){
			   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR); 
			   CM_Log("sendbackbill.Update_Delete Error");
			   data.DBRollback();
			   data.DBClose();
			   return result;
      }
      ST_TranSiteBegin = sendbackbill.getShopid();
      V_SDetail = sendbackbill.getSendBacKDetail();
      //add commset
      CM_Log("V_SDetail"+V_SDetail.size());
      CommSet commset = new CommSet();
      /*
      for (int j=0;j<V_SDetail.size();j++) {
      	  S_Detail = new SendBackDetail();
      	  S_Detail = (SendBackDetail)V_SDetail.elementAt(i);
          ST_ModelCode = (String)S_Detail.getModelCode();
          L_Qty = (Long)S_Detail.getQty();
          CM_Log("AddinByModelCode Begin");
          result.i_result = commset.AddinByModelCode(data,ST_ModelCode,L_Qty.intValue());         
          if(result.i_result != CM_OK){
			       result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			       data.DBRollback();
			       data.DBClose();
			       return result;
          }
      }
      */
      for (int j=0;j<V_SDetail.size();j++) {
      	  S_Detail = new SendBackDetail();
      	  S_Detail = (SendBackDetail)V_SDetail.elementAt(j);
          ST_ModelCode = (String)S_Detail.getModelCode();
          L_Qty = (Long)S_Detail.getQty();
          
          String ST_Batid = (String)S_Detail.getBatid();
          String ST_Goodsid = (String)S_Detail.getGoodsid();
          CM_Log("ST_Batid:"+ST_Batid);
          CM_Log("ST_Goodsid:"+ST_Goodsid);
          ModelCode modelcode = new ModelCode();
          modelcode.setModelID(ST_ModelCode);
          modelcode.getDetail(data);
          ST_BarCode = "";
          if (modelcode.getTypeCode().equals(CM_ST_COMTYPE1)){
          	  ST_BarCode = ST_Goodsid;
          }
          if (modelcode.getTypeCode().equals(CM_ST_COMTYPE2)){
          	  ST_BarCode = ST_Batid;
          }
          if (modelcode.getTypeCode().equals(CM_ST_COMTYPE3)){
          	  ST_BarCode = modelcode.getBarCode();
          }
          
          CM_Log("AddinByBarCode Begin:Barcode="+ST_BarCode);          
          result.i_result = commset.AddinByBarCode(data,ST_BarCode,L_Qty.intValue());         
          if(result.i_result != CM_OK){
			       result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			       data.DBRollback();
			       data.DBClose();
			       return result;
          }
      }      
      
      
			sendbackbill.setDelete(new Integer(CM_DELETED));
      result.i_result = sendbackbill.Update_Delete(data);
      if(result.i_result != CM_OK){
			   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			   CM_Log("sendbackbill.Update_Delete Error");
			   data.DBRollback();
			   data.DBClose();
			   return result;
      } 
      
      //调库存
      //数据,交易类型,商品集，单号，交易点,目的交易点
      StoreLevel storelevel = new StoreLevel();
      ST_TranType = CM_ST_BACKCANCEL;
      String ST_BillId = ST_Id; 
      String  ST_RespText; 
      result.i_result = storelevel.CtrlFromCommset(data,ST_TranType,commset,ST_BillId,ST_TranSiteBegin,ST_TranSiteEnd);        
/*      
      ST_RespText = storelevel.getRespText();
      if (CM_TrimStr(ST_RespText).length()==0){
      	  ST_RespText = "SP No Msg";
      }
*/      
      if(result.i_result != CM_OK){
	    	 if (storelevel.getRespCode() != CM_OK){
			      result.ST_ErrorMsg = storelevel.getRespText();
	       }else{
			      result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
			   }
      	
			   //result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR+"SP:"+ST_RespText); 
			   //CM_Log("CtrlFromCommset Error");
			   data.DBRollback();
			   data.DBClose();
			   return result;
      } 
/*
		    //调库存
		    storelevel = new StoreLevel();
		    sendbackdetail = new SendBackDetail() ;
		    String ST_TranType = CM_TRANTYPE_BACK;
        	storelevel.setBillId(sendbackbill.getBillid());
            storelevel.setModelCode(sendbackdetail.getModelCode());
            storelevel.setBatchCode(sendbackdetail.getBatid());
            //storelevel.setGoodsNO(sendbackdetail.getCommCode());
            storelevel.setTranSite(sendbackbill.getShopid());
            storelevel.setQty(sendbackdetail.getQty());
		
   		    result.i_result = storelevel.StoreLevelCtrl(data,ST_TranType);
		    if(result.i_result != CM_OK){
			   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			   data.DBRollback();
			   data.DBClose();
		    }		    
*/
		}	
	    
	//Commit Trans
		data.DBCommit();
		data.DBClose();
		return result;
	}

//==========================================================================
//Name:delSendBack(Vector V_Id)<br>
//Author:	Wang Yue<br>
//Date:		2001-04-05<br>
//Discribtion:退厂单保存<br>
//            交易类型---CM_TRANTYPE_BACK<br>
//ReturnValue:ctResult<br>
//			  ctResult.i_result : CM_OK--------successful<br>
//			  			 		  Other--------unsuccessful<br>
//==========================================================================		
/*
	public ctResult insSendBack(SendBackBill sendbackbill){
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
		//Begin Trans
		result.i_result = sendbackbill.Insert(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			data.DBRollback();
			data.DBClose();
		}
        
        
        //调库存
        //单号,品类码,批次码,商品内码,交易点,目的交易点,品类数量,
        //数据类型,交易类型
        
        Vector V_SendBack = sendbackbill.getSendBacKDetail();
        StoreLevel storelevel = new StoreLevel();
        String ST_TranType = CM_TRANTYPE_BACK;
        
        for (int i =0;i < V_SendBack.size(); i++)
        {        
        	SendBackDetail S_Detail =  new SendBackDetail();

        	storelevel.setBillId(sendbackbill.getBillid());
            storelevel.setModelCode(S_Detail.getModelCode());
            storelevel.setBatchCode(S_Detail.getBatid());
            storelevel.setGoodsNO(S_Detail.getGoodsid());
            storelevel.setTranSite(sendbackbill.getShopid());
            storelevel.setQty(S_Detail.getQty());
		
   		    result.i_result = storelevel.StoreLevelCtrl(data,ST_TranType);
		    if(result.i_result != CM_OK){
			   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			   data.DBRollback();
			   data.DBClose();
		    }
		}
		data.DBCommit();
		data.DBClose();
		return result;
	}
*/	
//==========================================================================
//Name:qrySendBack(String ST_QryName,String ST_Logical,String ST_Input)<br>
//Author:	Wang Yue<br>
//Date:		2001-04-17<br>
//Discribtion:退厂单查询(条件查询)<br>
//ReturnValue:ctResult<br>
//			  ctResult.i_result : CM_OK--------successful<br>
//			  			 		  Other--------unsuccessful<br>
//==========================================================================		

	public ctQrySendBack qrySendBack(String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQrySendBack result = new ctQrySendBack();
		result.i_result = CM_OK;
		String ST_ColumnName;
		
		ST_ColumnName = CM_getColumnName(CM_MODEL_SENDBACK,ST_QryName);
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
		CM_Log("Connect the Data Pool:OK");
	//Make SQL String
		String ST_Sql ;
		
		ST_Sql = "SELECT RETURN_SN,STORE_RETURN.STOR_ID,STORE.STOR_NAME," + 
		         "STOC_NO,STORE_RETURN.SUPPLY_ID,SUPPLIER.SUPPLY_NAME," +
		         "STORE_RETURN.PERS_USERNAME,EMPLOYEE.PERS_NAME," +
		         "RETURN_DESC,STORE_RETURN.IF_DELETE " +		
		         //Michael one line below
		         ",TO_CHAR(STORE_RETURN.RETURN_DATE,'YYYY-MM-DD') BACKDATE " +
    	       "FROM STORE_RETURN,SUPPLIER,EMPLOYEE,STORE " +
    	       "WHERE STORE_RETURN.STOR_ID = STORE.STOR_ID " +
             "AND STORE_RETURN.SUPPLY_ID = SUPPLIER.SUPPLY_ID "+
             "AND STORE_RETURN.PERS_USERNAME = EMPLOYEE.PERS_USERNAME "+
             "AND STORE_RETURN.IF_DELETE = " + CM_UNDELETED+
             " AND ";
    	//Michael of if else below
    	if(ST_ColumnName.equals("RETURN_DATE")){
    	  //ST_Sql = ST_Sql + ST_ColumnName + ST_Logical ;
    	  //ST_Sql =ST_Sql+CM_setSQLStringDate(ST_Input);
    	  ST_Sql=ST_Sql+" trunc("+ST_ColumnName+",'dd')"+ST_Logical+CM_setSQLStringDate(ST_Input);
    	  CM_Log("22222222222222222222222");
    	}
    	else{
    		ST_Sql = ST_Sql + ST_ColumnName + ST_Logical + CM_setSQLString(ST_Input);	
    	}
    	  
    	CM_Log("ST_Sql:"+ST_Sql);
    	result.V_QrySendBack = new Vector();
    	//StoreLevel storelevel;
    	SendBackBill sendbackbill;
    	
    	int i_Count = 0;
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
				CM_Log("while:begin");
				sendbackbill = new SendBackBill();
										
				sendbackbill.setBillid(resSet.getString("RETURN_SN"));
				sendbackbill.setShopid(resSet.getString("STOR_ID"));
				sendbackbill.setShopName(resSet.getString("STOR_NAME"));
				sendbackbill.setOrderid(resSet.getString("STOC_NO"));
				sendbackbill.setSupplyid(resSet.getString("SUPPLY_ID"));
				sendbackbill.setSupplyName(resSet.getString("SUPPLY_NAME"));
				sendbackbill.setMaker(resSet.getString("PERS_USERNAME"));
				sendbackbill.setMakerName(resSet.getString("PERS_NAME"));
				sendbackbill.setRemark(resSet.getString("RETURN_DESC"));
				sendbackbill.setDelete(new Integer(resSet.getString("IF_DELETE")));							
				//Michael below one line
				sendbackbill.setBack(resSet.getString("BACKDATE"));
				
			//Add to Vector 
				result.V_QrySendBack.addElement(sendbackbill);
				CM_Log("while:end");
			}
			
		}
		catch (SQLException e)
		{
			result.i_result = CM_SYSERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
			CM_Log("SQLException:"+e);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		//data.DBCommit();
		data.DBClose();
		return result;			
	}	
	
//==========================================================================
//Name:qrySendBackAll(Vector V_Id)<br>
//Author:	Wang Yue<br>
//Date:		2001-04-17<br>
//Discribtion:退厂单查询(包括明细)按单号<br>
//            作废查询功能<br>
//ReturnValue:ctResult<br>
//			  ctResult.i_result : CM_OK--------successful<br>
//                            CM_DATANOTFOUND-successful<br>
//			  			 		          Other--------unsuccessful<br>
//==========================================================================		
	public ctQrySendBack qrySendBackAll(Vector V_Id){		
		ctQrySendBack result = new ctQrySendBack();
		result.i_result = CM_OK;
		
		SendBackBill sendbackbill;
		SendBackDetail sendbackdetail;
        
    //Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			CM_Log("Connect the Data Pool:Error");
			data.DBRollback();
			data.DBClose();
			return result;
		}
		CM_Log("Connect the Data Pool:OK");
		//Begin Trans	
		String ST_Id;	
		for (int i=0;i<V_Id.size();i++) {
			sendbackbill = new SendBackBill();
			ST_Id = (String)V_Id.elementAt(i);
			sendbackbill.setBillid(ST_Id);
			sendbackbill.setDelete(new Integer(CM_UNDELETED));
			result.i_result = sendbackbill.getSendBackDetail(data,ST_Id);
		  if(result.i_result != CM_OK){
	  	   CM_Log("getSendBackDetail(data,ST_Id):"+ST_Id);
	       result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR); 
	       data.DBRollback();
	       data.DBClose();
				return result;		  	
   		}
   		int i_IfDelete;
   		i_IfDelete = sendbackbill.getDelete().intValue();
  
   		if (i_IfDelete != CM_UNDELETED)
   		{
   		   	result.i_result = CM_ERROR ;
   		   	CM_Log("Bill is delete");
   		   	result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_BILLMOVEOK); 
   		} 
   		//add obj to vector
   		CM_Log("add Vector");
   		result.sendbackbill = sendbackbill;
			//result.V_QrySendBack.addElement(sendbackbill);
		}	
		    
		data.DBClose();
		return result;
	}
//==========================================================================
//Name:setSendBack(ctinSendBack ctinsendback)<br>
//Author:	Wang Yue<br>
//Date:		2001-04-05<br>
//Discribtion:退厂单整理(整理输入内容)ST_TranType="SELE"<br>
//            退厂单保存ST_TranType="51"<br>
//            退厂换入整理(整理输入内容)ST_TranType="INSELE"--CM_ST_BACKSTORIN<br>
//            退厂换入保存ST_TranType="53"<br>
//ReturnValue:ctResult<br>
//			  ctResult.i_result : CM_OK--------successful<br>
//			  			 		          Other--------unsuccessful<br>
//==========================================================================		
	//public ctQrySendBack setSendBack(SendBackBill sendbackbill){
	//public ctQrySendBack setSendBack(Vector V_CommSet,String ST_Id,String ST_reason,String ST_TranSiteBegin,String ST_TranType){
  public ctQrySendBack setSendBack(ctinSendBack ctinsendback){
		ctQrySendBack result = new ctQrySendBack();
		result.i_result = CM_OK;
	  
    //Connect the Data Pool
		CMData data = new CMData();		
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBClose();
			return result;
		}	
    CM_Log("Connect Pool:OK");
    //Make SQL String
    String ST_this_date;
    String ST_Sql="SELECT to_char(sysdate,'yyyy-mm-dd') this_date  from dual";
  	ResultSet   resSet;
  	try{
    	resSet = data.DBSelect(ST_Sql);
    	if(resSet==null)
    	{
    		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
  	    data.DBRollback();
  	    data.DBClose();
    		return result;
    	} 
    	if(!resSet.next()){
    		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
  	    data.DBRollback();
  	    data.DBClose();
    		return result;
    	}
			ST_this_date 	= resSet.getString("this_date");
		}
		catch (SQLException e)
		{
			CM_Log("SQLException:" +e);
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
	    data.DBRollback();
	    data.DBClose();
			return result;
		}        

		//Begin Trans		
		String ST_Id=null;
		String ST_Maker=null;
		String ST_reason=null;
		String ST_TranSiteBegin=null;
		String ST_TranSiteEnd=null;
		String ST_TranType=null;
		
		ST_Id = ctinsendback.getBillid();
		SendBackBill  sendbackbill = new SendBackBill();
		sendbackbill.setBillid(ST_Id);
    result.i_result = sendbackbill.ChkBillId(data);
    if(result.i_result != CM_OK){
	    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATAFOUNDERROR);
	    data.DBRollback();
	    data.DBClose();
	    return result;
    }
		    		
		ST_Maker = ctinsendback.getMaker();
		ST_reason = ctinsendback.getRemark();
		ST_TranSiteBegin = ctinsendback.getLocationin();
		ST_TranType = ctinsendback.getTranType();
		
		CM_Log("ST_Id:"+ST_Id+"ST_TranSiteBegin:"+ST_TranSiteBegin); 
		String ST_BarCode=null;
		Long L_Qty=null;
		String ST_Memo=null;   
    String ST_ModelCode=null;
    String ST_ModelName;
    String ST_ModelUnit;
    String ST_BatchID=null;
		String ST_BarCode1=null;

		CommSet commset = new CommSet();
		commset.VCommOne = new Vector();
		commset.VCommTwo = new Vector();
		commset.VCommThr = new Vector();
		
		int n = 0;
		//insert商品集
		Vector V_Detail = new Vector();
		String ST_SupplyID_o="";

		V_Detail = ctinsendback.getVCommSet();
		CM_Log("V_Detail size:"+V_Detail.size());
    for (int i =0;i < V_Detail.size(); i++)
    {
	  	ctinDetail ctindetail = new ctinDetail();
		  ctindetail = (ctinDetail)V_Detail.elementAt(i);
    	ST_BarCode = (String)ctindetail.getBarCode();
    	ST_BarCode1 = ST_BarCode;
      L_Qty = (Long)ctindetail.getQty();
      int test;
      test=L_Qty.intValue();
      ST_Memo = (String)ctindetail.getMemo();
      CM_Log("AddinByBarCode:ST_BarCode:"+i+"--"+ST_BarCode+"---"+test+"---"+ST_Memo);
      result.i_result = commset.AddinByBarCode(data,ST_BarCode,test,ST_Memo);
      
		  if(result.i_result != CM_OK){
			   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
			   CM_Log("Bean:AddinByBarCode:Error");
			   data.DBRollback();
			   data.DBClose();
			   return result;
		  }	      

	 		//set供应商ID 		
	 		Vector V_Supply = new Vector();
	 		V_Supply = commset.getCommFrom(data,ST_BarCode);
	 		if (V_Supply ==null){
	 			 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELEBARCODEERR); 
	 			 CM_Log("getCommFrom Error!");
				 data.DBRollback();
				 data.DBClose();
				 return result; 			 
	 		}	
			String ST_SupplyID_v="";
					
			ST_SupplyID_v = (String)V_Supply.elementAt(0);
			if (i==0){
				 ST_SupplyID_o = ST_SupplyID_v;
			}else{
			   if (ST_SupplyID_v.equals(ST_SupplyID_o)){
				    ST_SupplyID_o = ST_SupplyID_v;
			   }else{
			      result.ST_ErrorMsg = CM_getSysMsg("ECK26"); 
	 			    CM_Log("equals: Error!");
				    data.DBRollback();
				    data.DBClose();
				    return result; 			 			   
				 }   
			}	  
			CM_Log("SupplyID_v=="+ST_SupplyID_v+"SupplyID_o=="+ST_SupplyID_o);
		  		  
    } 

    //insert 退厂单
 		Vector V_SendBackBillDetail = new Vector();
 		Vector V_BillDisp = new Vector(); 
    sendbackbill = new SendBackBill();
    SendBackDetail E_Detail = new SendBackDetail();   
    
    sendbackbill.setMaker(ST_Maker);
    sendbackbill.setBillid(ST_Id);
    sendbackbill.setRemark(ST_reason);
    sendbackbill.setShopid(ST_TranSiteBegin);  
    sendbackbill.setBack(ST_this_date);
    //sendbackbill.Delete(data);
    sendbackbill.setDelete(new Integer(CM_UNDELETED));
    
 		//set供应商ID 		
 		Vector V_Supply = new Vector();
 		V_Supply = commset.getCommFrom(data,ST_BarCode1);
 		if (V_Supply ==null){
 			 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELEBARCODEERR); 
 			 CM_Log("getCommFrom Error!");
			 data.DBRollback();
			 data.DBClose();
			 return result; 			 
 		}	
		String ST_SupplyID;
		String ST_SupplyName;
		String ST_OrderID;				
		ST_SupplyID = (String)V_Supply.elementAt(0);
    ST_SupplyName =(String)V_Supply.elementAt(1);
    ST_OrderID =(String)V_Supply.elementAt(2);    
  	sendbackbill.setSupplyid(ST_SupplyID);
		sendbackbill.setOrderid(ST_OrderID);

    if (ST_TranType == CM_ST_BACKFACTORY){
		  	result.i_result = sendbackbill.Insert(data);
		    if(result.i_result != CM_OK){
			     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			     CM_Log("sendbackbill.Insert:error");
			     data.DBRollback();
			     data.DBClose();
			     return result;
		    }	
		}

    //sort
    /*
	  result.i_result = commset.sortVCommOne();
	  CM_Log("sortVCommOne");
	  if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
		   data.DBRollback();
		   data.DBClose();
		   return result;
	  }	
		*/
		
    CM_Log("111111111111111111===="+commset.VCommOne.size());
		for (int i=0;i<commset.VCommOne.size(); i++)
		{
			  CM_Log("CommOne:11111111111111111111111111");
		  	n = n +1;
		  	int i_qty;
		  	
		  	V_SendBackBillDetail = new Vector();
		  	E_Detail = new SendBackDetail();   
		  	CommOne comm1 = new CommOne();
		  	comm1 = (CommOne)commset.VCommOne.elementAt(i);
		  	ST_ModelCode = (String)(comm1.getModelCode());
		  	ST_BarCode = (String)(comm1.getBarCode());
		  	ST_ModelName = (String)(comm1.getModelName());
		  	i_qty = comm1.getCount();
		  	//L_Qty = comm1.getQty();
		  	ModelCode modelcode = new ModelCode();
		  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
		    if(result.i_result != CM_OK){
			     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND); 
			     CM_Log("ModelCode not found");
			     data.DBRollback();
			     data.DBClose();
			     return result;
		    }	
	      ST_ModelUnit = modelcode.getUnit();
		    	  	
		    E_Detail.setBillid(ST_Id);
		    E_Detail.setModelCode(ST_ModelCode);
		    E_Detail.setModelName(ST_ModelName);
		    E_Detail.setModelUnit(ST_ModelUnit);
        E_Detail.setBatid(ST_BatchID);		    
		    E_Detail.setSerial(new Integer(n));
		    E_Detail.setQty(new Long(i_qty));
		    E_Detail.setBarCode(ST_BarCode);
		  	E_Detail.setGoodsid(ST_BarCode);
		  	CM_Log("SendBack:ST_BarCode==="+ST_BarCode);
        sendbackbill.setSupplyName(ST_SupplyName);
        V_SendBackBillDetail.addElement(E_Detail);
        V_BillDisp.addElement(E_Detail);
        sendbackbill.setSendBacKDetail(V_SendBackBillDetail);
        if (ST_TranType == CM_ST_BACKFACTORY){
				  	result.i_result = sendbackbill.InsertDetail(data);
				    if(result.i_result != CM_OK){
					     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
					     CM_Log("sendbackbill.Insert:error");
					     data.DBRollback();
					     data.DBClose();
					     return result;
				    }	
				}
		}		  
		
		CM_Log("22222222222222222===="+commset.VCommTwo.size());      
	  for (int i=0;i<commset.VCommTwo.size(); i++)
	  {
	  	  CM_Log("CommTwo:222222222222222222222222");
		  	n = n +1;
		  	V_SendBackBillDetail = new Vector();
		  	E_Detail = new SendBackDetail();
		  	CommTwo comm2 = new CommTwo();
		  	comm2 = (CommTwo)commset.VCommTwo.elementAt(i);
		  	ST_ModelCode = (String)(comm2.getModelCode());
		  	ST_ModelName = (String)(comm2.getModelName());
		  	ST_BatchID = (String)(comm2.getBatchID());
		  	
		  	ModelCode modelcode = new ModelCode();
		  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
		    if(result.i_result != CM_OK){
			     //result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			     result.ST_ErrorMsg = CM_getSysMsg("E13");//查不到此记录
			     CM_Log("ModelCode not found");
			     data.DBRollback();
			     data.DBClose();
			     return result;
		    }	
	      ST_ModelUnit = modelcode.getUnit();
		    E_Detail.setBillid(ST_Id);
		    E_Detail.setModelCode(ST_ModelCode);
		    E_Detail.setModelName(ST_ModelName);
		    E_Detail.setModelUnit(ST_ModelUnit);
		    CM_Log("n:" + n);
	  	  E_Detail.setBatid(ST_BatchID);
	  	  E_Detail.setBarCode(ST_BatchID);
	  	  CM_Log("Batch Code:="+ST_BatchID);
		    
		    E_Detail.setSerial(new Integer(n));
		    //E_Detail.setQty(new Long(i_qty));
		    E_Detail.setQty(new Long(comm2.getCount()));
		  	E_Detail.setGoodsid("");
        sendbackbill.setSupplyName(ST_SupplyName);
		  	V_SendBackBillDetail.addElement(E_Detail);
		  	V_BillDisp.addElement(E_Detail);
		  	
		  	sendbackbill.setSendBacKDetail(V_SendBackBillDetail);
        if (ST_TranType == CM_ST_BACKFACTORY){
				  	result.i_result = sendbackbill.InsertDetail(data);
				    if(result.i_result != CM_OK){
					     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
					     CM_Log("444444444444444444444444444");
					     data.DBRollback();
					     data.DBClose();
					     return result;
				    }	
				}
	  }

    CM_Log("333333333333333333333===="+commset.VCommThr.size());   
	  for (int i=0;i<commset.VCommThr.size(); i++)
	  {
	  	  CM_Log("CommThr:33333333333333333333333");
		  	n = n +1;
		  	V_SendBackBillDetail = new Vector();
		  	E_Detail = new SendBackDetail();
		  	CommThr comm3 = new CommThr();
		  	comm3 = (CommThr)commset.VCommThr.elementAt(i);
		  	ST_ModelCode = (String)(comm3.getModelCode());
		  	ModelCode modelcode = new ModelCode();
		  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
		    if(result.i_result != CM_OK){
			     //result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			     result.ST_ErrorMsg = CM_getSysMsg("E13");//查不到此记录
			     CM_Log("ModelCode not found");
			     data.DBRollback();
			     data.DBClose();
			     return result;
		    }	
	      ST_ModelUnit = modelcode.getUnit();
		  	
		  	ST_ModelCode = (String)(comm3.getModelCode());
		  	ST_ModelName = (String)(comm3.getModelName());
		  	ST_BarCode = (String)(comm3.getBarCode());
		    E_Detail.setModelUnit(ST_ModelUnit);
        E_Detail.setBarCode(ST_BarCode);
		    E_Detail.setBillid(ST_Id);
		    E_Detail.setModelCode(ST_ModelCode);
		    E_Detail.setModelName(ST_ModelName);
		    
	  	  E_Detail.setBatid("");
		    E_Detail.setSerial(new Integer(n));
		    //E_Detail.setQty(new Long(i_qty));
		  	E_Detail.setQty(new Long(comm3.getCount()));
		  	E_Detail.setGoodsid("");
		  	sendbackbill.setSupplyName(ST_SupplyName);
		  	V_SendBackBillDetail.addElement(E_Detail);
		  	V_BillDisp.addElement(E_Detail);
        sendbackbill.setSendBacKDetail(V_SendBackBillDetail);
        if (ST_TranType == CM_ST_BACKFACTORY){
				  	result.i_result = sendbackbill.InsertDetail(data);
				    if(result.i_result != CM_OK){
					     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
					     CM_Log("55555555555555555555555555");
					     data.DBRollback();
					     data.DBClose();
					     return result;
				    }	
        }
	  }

/* TEST Vector
    Vector V_SB = new Vector();
    V_SB=sendbackbill.getSendBacKDetail();
    System.out.println("V_SB.size()="+V_SB.size());
*/    
    //传到前台
    /*
    result.i_result = sendbackbill.getSendBackDetail(data,ST_Id);   		
		if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR); 
		   CM_Log("getSendBackDetail(data,ST_Id):"+ST_Id);
		   data.DBRollback();
		   data.DBClose();
		}
    */
    
    result.sendbackbill = new SendBackBill();     
    result.sendbackbill = sendbackbill;
    result.sendbackbill.setSendBacKDetail(V_BillDisp); 
    
    
    if (ST_TranType == CM_ST_BACKFACTORY){
        //调库存
        //数据,交易类型,商品集，单号，交易点,目的交易点
        StoreLevel storelevel = new StoreLevel();
        ST_TranType = CM_ST_BACKFACTORY;
        //String ST_BillId = ""; 
        CM_Log("Run CtrlFromCommset");
        result.i_result = storelevel.CtrlFromCommset(data,ST_TranType,commset,ST_Id,ST_TranSiteBegin,ST_TranSiteEnd);        
/*
        int  i_RespCode;
        String ST_RespText;
        i_RespCode = storelevel.getRespCode();
        ST_RespText = storelevel.getRespText();
        if (i_RespCode != CM_OK){
        	 result.ST_ErrorMsg = ST_RespText;
				   data.DBRollback();
				   data.DBClose();
				   return result;        	 
        }
        CM_Log("CtrlFromCommset i_result:"+ result.i_result);
*/        
		    if(result.i_result != CM_OK){
	    	 if (storelevel.getRespCode() != CM_OK){
			      result.ST_ErrorMsg = storelevel.getRespText();
	       }else{
			      result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
			   }
			   data.DBRollback();
			   data.DBClose();
			   return result;
		    }    
		    CM_Log("DBCommit"+ result.i_result);
		    data.DBCommit();
		 }   
		else{
				data.DBRollback();
				CM_Log("DBRollback");
		}
   
		data.DBClose();
		return result;
	}	    

//==========================================================================
//Name:setSendBackIn(ctinSendBack ctinsendback)<br>
//Author:	Wang Yue<br>
//Date:		2001-04-05<br>
//Discribtion:
//            退厂换入整理(整理输入内容)ST_TranType="INSELE"--CM_ST_BACKSTORIN<br>
//            退厂换入保存ST_TranType="53"<br>
//ReturnValue:ctResult<br>
//			  ctResult.i_result : CM_OK--------successful<br>
//			  			 		          Other--------unsuccessful<br>
//==========================================================================		
  public ctQrySendBack setSendBackIn(ctinSendBack ctinsendback){
		ctQrySendBack result = new ctQrySendBack();
		result.i_result = CM_OK;
	  
    //Connect the Data Pool
		CMData data = new CMData();		
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBClose();
			return result;
		}	
    CM_Log("Connect Pool:OK");
    //Make SQL String
    String ST_this_date;
    String ST_Sql="SELECT to_char(sysdate,'yyyy-mm-dd') this_date  from dual";
  	ResultSet   resSet;
  	try{
    	resSet = data.DBSelect(ST_Sql);
    	if(resSet==null)
    	{
    		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
  	    data.DBRollback();
  	    data.DBClose();
    		return result;
    	} 
    	if(!resSet.next()){
    		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
  	    data.DBRollback();
  	    data.DBClose();
    		return result;
    	}
			ST_this_date 	= resSet.getString("this_date");
		}
		catch (SQLException e)
		{
			CM_Log("SQLException:" +e);
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
	    data.DBRollback();
	    data.DBClose();
			return result;
		}        

		//Begin Trans		
		String ST_Id=null;
		String ST_Maker=null;
		String ST_reason=null;
		String ST_TranSiteBegin=null;
		String ST_TranSiteEnd=null;
		String ST_TranType=null;
		
		ST_Id = ctinsendback.getBillid();
		SendBackBill  sendbackbill = new SendBackBill();
		sendbackbill.setBillid(ST_Id);
		/*
    result.i_result = sendbackbill.ChkBillId(data);
    if(result.i_result != CM_OK){
	    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATAFOUNDERROR);
	    data.DBRollback();
	    data.DBClose();
	    return result;
    }
		*/   		
		ST_Maker = ctinsendback.getMaker();
		ST_reason = ctinsendback.getRemark();
		ST_TranSiteBegin = ctinsendback.getLocationin();
		ST_TranType = ctinsendback.getTranType();
		
		CM_Log("ST_Id:"+ST_Id+"ST_TranSiteBegin:"+ST_TranSiteBegin); 
		String ST_BarCode=null;
		Long L_Qty=null;
		String ST_Memo=null;   
    String ST_ModelCode=null;
    String ST_ModelName;
    String ST_ModelUnit;
    String ST_BatchID=null;
		String ST_BarCode1=null;

		CommSet commset = new CommSet();
		commset.VCommOne = new Vector();
		commset.VCommTwo = new Vector();
		commset.VCommThr = new Vector();
		
		int n = 0;
		//inster商品集
		Vector V_Detail = new Vector();
		V_Detail = ctinsendback.getVCommSet();
		CM_Log("V_Detail size:"+V_Detail.size());
    for (int i =0;i < V_Detail.size(); i++)
    {
	  	ctinDetail ctindetail = new ctinDetail();
		  ctindetail = (ctinDetail)V_Detail.elementAt(i);
    	ST_BarCode = (String)ctindetail.getBarCode();
    	ST_BarCode1 = ST_BarCode;
      L_Qty = (Long)ctindetail.getQty();
      int test;
      test=L_Qty.intValue();
      ST_Memo = (String)ctindetail.getMemo();
      CM_Log("AddinByBarCode:ST_BarCode:"+i+"--"+ST_BarCode+"---"+test+"---"+ST_Memo);
      result.i_result = commset.AddinByBarCode(data,ST_BarCode,test,ST_Memo);
      
		  if(result.i_result != CM_OK){
			   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
			   CM_Log("Bean:AddinByBarCode:Error");
			   data.DBRollback();
			   data.DBClose();
			   return result;
		  }	      
    } 

    //insert 退厂单
 		Vector V_SendBackBillDetail = new Vector();
 		Vector V_BillDisp = new Vector(); 
    sendbackbill = new SendBackBill();
    SendBackDetail E_Detail = new SendBackDetail();   
    
    sendbackbill.setMaker(ST_Maker);
    sendbackbill.setBillid(ST_Id);
    sendbackbill.setRemark(ST_reason);
    sendbackbill.setShopid(ST_TranSiteBegin);  
    sendbackbill.setBack(ST_this_date);
    //sendbackbill.Delete(data);
    sendbackbill.setDelete(new Integer(CM_UNDELETED));
    
 		//set供应商ID 		
 		Vector V_Supply = new Vector();
 		V_Supply = commset.getCommFrom(data,ST_BarCode1);
 		if (V_Supply ==null){
 			 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELEBARCODEERR); 
 			 CM_Log("getCommFrom Error!");
			 data.DBRollback();
			 data.DBClose();
			 return result; 			 
 		}	
		String ST_SupplyID;
		String ST_SupplyName;
		String ST_OrderID;				
		ST_SupplyID = (String)V_Supply.elementAt(0);
    ST_SupplyName =(String)V_Supply.elementAt(1);
    ST_OrderID =(String)V_Supply.elementAt(2);    
  	sendbackbill.setSupplyid(ST_SupplyID);
		sendbackbill.setOrderid(ST_OrderID);
    //sort
    /*
	  result.i_result = commset.sortVCommOne();
	  CM_Log("sortVCommOne");
	  if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
		   data.DBRollback();
		   data.DBClose();
		   return result;
	  }	
		*/
		
    CM_Log("111111111111111111===="+commset.VCommOne.size());
		for (int i=0;i<commset.VCommOne.size(); i++)
		{
			  CM_Log("CommOne:11111111111111111111111111");
		  	n = n +1;
		  	int i_qty;
		  	
		  	V_SendBackBillDetail = new Vector();
		  	E_Detail = new SendBackDetail();   
		  	CommOne comm1 = new CommOne();
		  	comm1 = (CommOne)commset.VCommOne.elementAt(i);
		  	ST_ModelCode = (String)(comm1.getModelCode());
		  	ST_BarCode = (String)(comm1.getBarCode());
		  	ST_ModelName = (String)(comm1.getModelName());
		  	i_qty = comm1.getCount();
		  	//L_Qty = comm1.getQty();
		  	ModelCode modelcode = new ModelCode();
		  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
		    if(result.i_result != CM_OK){
			     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND); 
			     CM_Log("ModelCode not found");
			     data.DBRollback();
			     data.DBClose();
			     return result;
		    }	
	      ST_ModelUnit = modelcode.getUnit();
		    	  	
		    E_Detail.setBillid(ST_Id);
		    E_Detail.setModelCode(ST_ModelCode);
		    E_Detail.setModelName(ST_ModelName);
		    E_Detail.setModelUnit(ST_ModelUnit);
        E_Detail.setBatid(ST_BatchID);		    
		    E_Detail.setSerial(new Integer(n));
		    E_Detail.setQty(new Long(i_qty));
		    E_Detail.setBarCode(ST_BarCode);
		  	E_Detail.setGoodsid(ST_BarCode);
		  	CM_Log("SendBack:ST_BarCode==="+ST_BarCode);
        sendbackbill.setSupplyName(ST_SupplyName);
        V_SendBackBillDetail.addElement(E_Detail);
        V_BillDisp.addElement(E_Detail);
        sendbackbill.setSendBacKDetail(V_SendBackBillDetail);
        if (ST_TranType == CM_ST_BACKFACTORY){
				  	result.i_result = sendbackbill.Insert(data);
				    if(result.i_result != CM_OK){
					     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
					     CM_Log("sendbackbill.Insert:error");
					     data.DBRollback();
					     data.DBClose();
					     return result;
				    }	
				}
		}		  
		
		CM_Log("22222222222222222===="+commset.VCommTwo.size());      
	  for (int i=0;i<commset.VCommTwo.size(); i++)
	  {
	  	  CM_Log("CommTwo:222222222222222222222222");
		  	n = n +1;
		  	//V_SendBackBillDetail = new Vector();
		  	E_Detail = new SendBackDetail();
		  	CommTwo comm2 = new CommTwo();
		  	comm2 = (CommTwo)commset.VCommTwo.elementAt(i);
		  	ST_ModelCode = (String)(comm2.getModelCode());
		  	ST_ModelName = (String)(comm2.getModelName());
		  	ST_BatchID = (String)(comm2.getBatchID());

		  	ModelCode modelcode = new ModelCode();
		  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
		    if(result.i_result != CM_OK){
			     //result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			     result.ST_ErrorMsg = CM_getSysMsg("E13");//查不到此记录
			     CM_Log("ModelCode not found");
			     data.DBRollback();
			     data.DBClose();
			     return result;
		    }	
	      ST_ModelUnit = modelcode.getUnit();
		    E_Detail.setBillid(ST_Id);
		    E_Detail.setModelCode(ST_ModelCode);
		    E_Detail.setModelName(ST_ModelName);
		    E_Detail.setModelUnit(ST_ModelUnit);
		    CM_Log("n:" + n);
	  	  E_Detail.setBatid(ST_BatchID);
	  	  E_Detail.setBarCode(ST_BatchID);
		    E_Detail.setSerial(new Integer(n));
		    //E_Detail.setQty(new Long(i_qty));
		    E_Detail.setQty(new Long(comm2.getCount()));
		  	E_Detail.setGoodsid("");
        sendbackbill.setSupplyName(ST_SupplyName);
		  	V_SendBackBillDetail.addElement(E_Detail);
		  	V_BillDisp.addElement(E_Detail);
		  	sendbackbill.setSendBacKDetail(V_SendBackBillDetail);
        if (ST_TranType == CM_ST_BACKFACTORY){
				  	result.i_result = sendbackbill.Insert(data);
				    if(result.i_result != CM_OK){
					     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
					     CM_Log("444444444444444444444444444");
					     data.DBRollback();
					     data.DBClose();
					     return result;
				    }	
				}
	  }

    CM_Log("333333333333333333333===="+commset.VCommThr.size());   
	  for (int i=0;i<commset.VCommThr.size(); i++)
	  {
	  	  CM_Log("CommThr:33333333333333333333333");
		  	n = n +1;
		  	V_SendBackBillDetail = new Vector();
		  	E_Detail = new SendBackDetail();
		  	CommThr comm3 = new CommThr();
		  	comm3 = (CommThr)commset.VCommThr.elementAt(i);
		  	ModelCode modelcode = new ModelCode();
		  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
		    if(result.i_result != CM_OK){
			     //result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			     result.ST_ErrorMsg = CM_getSysMsg("E13");//查不到此记录
			     CM_Log("ModelCode not found");
			     data.DBRollback();
			     data.DBClose();
			     return result;
		    }	
	      ST_ModelUnit = modelcode.getUnit();
		  	
		  	ST_ModelCode = (String)(comm3.getModelCode());
		  	ST_ModelName = (String)(comm3.getModelName());
		  	ST_BarCode = (String)(comm3.getBarCode());
		    E_Detail.setModelUnit(ST_ModelUnit);
        E_Detail.setBarCode(ST_BarCode);
		    E_Detail.setBillid(ST_Id);
		    E_Detail.setModelCode(ST_ModelCode);
		    E_Detail.setModelName(ST_ModelName);
		    
	  	  E_Detail.setBatid("");
		    E_Detail.setSerial(new Integer(n));
		    //E_Detail.setQty(new Long(i_qty));
		  	E_Detail.setQty(new Long(comm3.getCount()));
		  	E_Detail.setGoodsid(ST_BarCode);
		  	sendbackbill.setSupplyName(ST_SupplyName);
		  	V_SendBackBillDetail.addElement(E_Detail);
		  	V_BillDisp.addElement(E_Detail);
        sendbackbill.setSendBacKDetail(V_SendBackBillDetail);
        if (ST_TranType == CM_ST_BACKFACTORY){
				  	result.i_result = sendbackbill.Insert(data);
				    if(result.i_result != CM_OK){
					     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
					     CM_Log("55555555555555555555555555");
					     data.DBRollback();
					     data.DBClose();
					     return result;
				    }	
        }
	  }

   
    result.sendbackbill = new SendBackBill();     
    result.sendbackbill = sendbackbill;
    result.sendbackbill.setSendBacKDetail(V_BillDisp); 
    
    
    if (ST_TranType == CM_ST_BACKSTORIN){
        //调库存
        //数据,交易类型,商品集，单号，交易点,目的交易点
        StoreLevel storelevel = new StoreLevel();
        ST_TranType = CM_ST_BACKFACTORY;
        //String ST_BillId = ""; 
        CM_Log("Run CtrlFromCommset");
        result.i_result = storelevel.CtrlFromCommset(data,ST_TranType,commset,ST_Id,ST_TranSiteBegin,ST_TranSiteEnd);        
      
		    if(result.i_result != CM_OK){
	    	 if (storelevel.getRespCode() != CM_OK){
			      result.ST_ErrorMsg = storelevel.getRespText();
	       }else{
			      result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
			   }
			   data.DBRollback();
			   data.DBClose();
			   return result;
		    }    
		    CM_Log("DBCommit"+ result.i_result);
		    data.DBCommit();
		 }   
		else{
				data.DBRollback();
				CM_Log("DBRollback");
		}
   
		data.DBClose();
		return result;
	}	    
	
//Added by Michael
//==========================================================================
//Name:setSendBackMobile(ctinSendBack ctinsendback)<br>
//Author:	Wang Yue<br>
//Date:		2001-04-05<br>
//Discribtion:先自动调拨，再退厂
//						退厂单整理(整理输入内容)ST_TranType="SELE"<br>
//            退厂单保存ST_TranType="51"<br>
//            退厂换入整理(整理输入内容)ST_TranType="INSELE"--CM_ST_BACKSTORIN<br>
//            退厂换入保存ST_TranType="53"<br>
//ReturnValue:ctResult<br>
//			  ctResult.i_result : CM_OK--------successful<br>
//			  			 		          Other--------unsuccessful<br>
//==========================================================================		
	public ctQrySendBack setSendBackMobile(ctinSendBack ctinsendback){
		ctQrySendBack result = new ctQrySendBack();
		result.i_result = CM_OK;
	  
    //Connect the Data Pool
		CMData data = new CMData();		
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBClose();
			return result;
		}	
    System.out.println("Connect Pool:OK");
    
    //先做调拨 insExchangeMobile
    String ST_BarCode=null;
		Long   L_Qty=null;
		String ST_Memo=null;   
    String ST_ModelCode=null;
    String ST_ModelName;
    String ST_ModelUnit;
    String ST_BatchID=null;
		String ST_BarCode1=null;
		String ST_Id=null;
		String ST_Maker=null;
		String ST_reason=null;
		String ST_TranSiteBegin=null;
		String ST_TranSiteEnd=null;
		String ST_TranType=null;
		String ST_this_date;
    Integer Result=new Integer(0);
    ResultSet   resSet;
    
		CommSet commset = new CommSet();
		commset.VCommOne = new Vector();
		commset.VCommTwo = new Vector();
		commset.VCommThr = new Vector();
		
		int n = 0;
		Vector V_Detail = new Vector();
		String ST_SupplyID_o="";

    ctinExchange ctinExchange_Temp =new ctinExchange();
    ctinExchange_Temp.setLocationin(ctinsendback.getLocationin());
    ctinExchange_Temp.setLocationout(ctinsendback.getLocationout());
    ctinExchange_Temp.setExchange(ctinsendback.getDate());
    ctinExchange_Temp.setMaker(ctinsendback.getMaker());
    ctinExchange_Temp.setRemark(ctinsendback.getRemark());
    ctinExchange_Temp.setBillid(ctinsendback.getBillid());//
    ctinExchange_Temp.setLocationinName(ctinsendback.getLocationinName());
    ctinExchange_Temp.setLocationoutName(ctinsendback.getLocationoutName());
    ctinExchange_Temp.setMakerName(ctinsendback.getMakerName());
    ctinExchange_Temp.setBarCodeName(ctinsendback.getBarCodeName());
    ctinExchange_Temp.setUnit(ctinsendback.getUnit());
    ctinExchange_Temp.setTranType("41");  // 调出标志
    
    CM_Log("Begin");
    CM_Log("//"+ctinsendback.getLocationin());
    CM_Log("//"+ctinsendback.getLocationout());
    CM_Log("/exchange/"+ctinsendback.getRemark());
    CM_Log("//"+ctinsendback.getMaker());
    CM_Log("//"+ctinsendback.getRemark());
    CM_Log("//"+ctinsendback.getBillid());
    CM_Log(ctinsendback.getLocationinName());
    CM_Log(ctinsendback.getLocationoutName());
    CM_Log(ctinsendback.getMakerName());
    CM_Log(ctinsendback.getBarCodeName());
    CM_Log(ctinsendback.getUnit());
    CM_Log("End");
    
    V_Detail = new Vector();
    int test;
    ctinDetail ctindetail = new ctinDetail();
    CommOne CommOne_Temp = new CommOne();
    V_Detail = ctinsendback.getVCommSet();
    String ST_Sql_1;
    ResultSet   resSet_1;
    Vector Vector_Detail = new Vector();  //调拨用vector,每个号码做一次调拨
    for (int i=0;i<V_Detail.size();i++) {
    	Vector_Detail = new Vector();
    	ctindetail = new ctinDetail();
		  ctindetail = (ctinDetail)V_Detail.elementAt(i);
    	ST_BarCode = (String)ctindetail.getBarCode();
    	ST_BarCode1 = ST_BarCode;
    	ctinExchange_Temp.setBillid(ctinsendback.getBillid()+i);//used for distribute_detail
    	//根据ST_BarCode取出moviout.
    	ST_Sql_1 = "SELECT STOR_ID FROM GOODS_FIRST WHERE GOODS_SN="+ CM_setSQLString(ST_BarCode);
    	CM_Log("0000000"+ST_Sql_1); 
    	try{
	  	  resSet_1 = data.DBSelect(ST_Sql_1);
	  	  if(resSet_1==null) {
	  	  	 CM_Log("Michael Jack's ejb logs..........4");
	  	  	 result.i_result = CM_ERROR;
	  	  	 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
	  	  	 System.out.println(data.getDBError());
	  	  	 data.DBRollback();
	  	  	 data.DBClose();
			     return result;
			  }
			  while(resSet_1.next())
			  {
			  	 ctinExchange_Temp.setLocationout(resSet_1.getString("STOR_ID"));
			  	 CM_Log("haha_______"+ctinExchange_Temp.getLocationout());
			  }
			}
			catch (SQLException e)
			{
			  result.i_result = CM_SYSERROR;
			  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
			  System.out.println("Michael Jack's ejb logs..........5");
			  CM_Log("SQLException:"+e);
			  data.DBRollback();
			  data.DBClose();
			  return result;
		  }
      L_Qty = (Long)ctindetail.getQty();
      
      test=L_Qty.intValue();
      CommOne_Temp = new CommOne();
      CommOne_Temp.setBarCode( ST_BarCode );
      CommOne_Temp.setQty ( L_Qty );
      Vector_Detail.add((Object)CommOne_Temp);
    
      ctinExchange_Temp.setCommOne(Vector_Detail);
      ejbExchangeBean ejbExchangeBean_in = new ejbExchangeBean();
    
      result.i_result = ejbExchangeBean_in.insExchangeMobile(data,ctinExchange_Temp);
      if(result.i_result != CM_OK){
    	  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			  System.out.println("sendbackbill.Insert:error");
			  data.DBRollback();
			  data.DBClose();
			  return result;
      }
      
    }
    //调拨完成 insExchangeMobile
    
    //Make SQL String
    String ST_Sql="SELECT to_char(sysdate,'yyyy-mm-dd') this_date  from dual";
  	try{
    	resSet = data.DBSelect(ST_Sql);
    	if(resSet==null)
    	{
    		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
  	    data.DBRollback();
  	    data.DBClose();
    		return result;
    	} 
    	if(!resSet.next()){
    		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
  	    data.DBRollback();
  	    data.DBClose();
    		return result;
    	}
			ST_this_date 	= resSet.getString("this_date");
		}
		catch (SQLException e)
		{
			CM_Log("SQLException:" +e);
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
	    data.DBRollback();
	    data.DBClose();
			return result;
		}        

		//Begin Trans		
		
		ST_Id = ctinsendback.getBillid();
		SendBackBill  sendbackbill = new SendBackBill();
		sendbackbill.setBillid(ST_Id);
    result.i_result = sendbackbill.ChkBillId(data);
    if(result.i_result != CM_OK){
	    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATAFOUNDERROR);
	    data.DBRollback();
	    data.DBClose();
	    return result;
    }
		    		
		ST_Maker = ctinsendback.getMaker();
		ST_reason = ctinsendback.getRemark();
		ST_TranSiteBegin = ctinsendback.getLocationin();
		ST_TranType = ctinsendback.getTranType();
		
		CM_Log("ST_Id:"+ST_Id+"ST_TranSiteBegin:"+ST_TranSiteBegin); 
		
		//insert商品集
		V_Detail = ctinsendback.getVCommSet();
		CM_Log("V_Detail size:"+V_Detail.size());
    for (int i =0;i < V_Detail.size(); i++)
    {
	  	ctindetail = new ctinDetail();
		  ctindetail = (ctinDetail)V_Detail.elementAt(i);
    	ST_BarCode = (String)ctindetail.getBarCode();
    	ST_BarCode1 = ST_BarCode;
      L_Qty = (Long)ctindetail.getQty();
      test=L_Qty.intValue();
      ST_Memo = (String)ctindetail.getMemo();
      CM_Log("AddinByBarCode:ST_BarCode:"+i+"--"+ST_BarCode+"---"+test+"---"+ST_Memo);
      result.i_result = commset.AddinByBarCode(data,ST_BarCode,test,ST_Memo);
      
		  if(result.i_result != CM_OK){
			   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
			   CM_Log("Bean:AddinByBarCode:Error");
			   data.DBRollback();
			   data.DBClose();
			   return result;
		  }	      

	 		//set供应商ID 		
	 		Vector V_Supply = new Vector();
	 		V_Supply = commset.getCommFrom(data,ST_BarCode);
	 		if (V_Supply ==null){
	 			 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELEBARCODEERR); 
	 			 CM_Log("getCommFrom Error!");
				 data.DBRollback();
				 data.DBClose();
				 return result; 			 
	 		}	
			String ST_SupplyID_v="";
					
			ST_SupplyID_v = (String)V_Supply.elementAt(0);
			if (i==0){
				 ST_SupplyID_o = ST_SupplyID_v;
			}else{
			   if (ST_SupplyID_v.equals(ST_SupplyID_o)){
				    ST_SupplyID_o = ST_SupplyID_v;
			   }else{
			      result.ST_ErrorMsg = CM_getSysMsg("ECK26"); 
	 			    CM_Log("equals: Error!");
				    data.DBRollback();
				    data.DBClose();
				    return result; 			 			   
				 }   
			}	  
			CM_Log("SupplyID_v=="+ST_SupplyID_v+"SupplyID_o=="+ST_SupplyID_o);
		  		  
    } 

    //insert 退厂单
 		Vector V_SendBackBillDetail = new Vector();
 		Vector V_BillDisp = new Vector(); 
    sendbackbill = new SendBackBill();
    SendBackDetail E_Detail = new SendBackDetail();   
    
    sendbackbill.setMaker(ST_Maker);
    sendbackbill.setBillid(ST_Id);
    sendbackbill.setRemark(ST_reason);
    sendbackbill.setShopid(ST_TranSiteBegin);  
    sendbackbill.setBack(ST_this_date);
    //sendbackbill.Delete(data);
    sendbackbill.setDelete(new Integer(CM_UNDELETED));
    
 		//set供应商ID 		
 		Vector V_Supply = new Vector();
 		V_Supply = commset.getCommFrom(data,ST_BarCode1);
 		if (V_Supply ==null){
 			 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELEBARCODEERR); 
 			 CM_Log("getCommFrom Error!");
			 data.DBRollback();
			 data.DBClose();
			 return result; 			 
 		}	
		String ST_SupplyID;
		String ST_SupplyName;
		String ST_OrderID;				
		ST_SupplyID = (String)V_Supply.elementAt(0);
    ST_SupplyName =(String)V_Supply.elementAt(1);
    ST_OrderID =(String)V_Supply.elementAt(2);    
  	sendbackbill.setSupplyid(ST_SupplyID);
		sendbackbill.setOrderid(ST_OrderID);

    if (ST_TranType == CM_ST_BACKFACTORY){
		  	result.i_result = sendbackbill.Insert(data);
		    if(result.i_result != CM_OK){
			     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			     CM_Log("sendbackbill.Insert:error");
			     data.DBRollback();
			     data.DBClose();
			     return result;
		    }	
		}

    //sort
    /*
	  result.i_result = commset.sortVCommOne();
	  CM_Log("sortVCommOne");
	  if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
		   data.DBRollback();
		   data.DBClose();
		   return result;
	  }	
		*/
		
    CM_Log("111111111111111111===="+commset.VCommOne.size());
		for (int i=0;i<commset.VCommOne.size(); i++)
		{
			  CM_Log("CommOne:11111111111111111111111111");
		  	n = n +1;
		  	int i_qty;
		  	
		  	V_SendBackBillDetail = new Vector();
		  	E_Detail = new SendBackDetail();   
		  	CommOne comm1 = new CommOne();
		  	comm1 = (CommOne)commset.VCommOne.elementAt(i);
		  	ST_ModelCode = (String)(comm1.getModelCode());
		  	ST_BarCode = (String)(comm1.getBarCode());
		  	ST_ModelName = (String)(comm1.getModelName());
		  	i_qty = comm1.getCount();
		  	//L_Qty = comm1.getQty();
		  	ModelCode modelcode = new ModelCode();
		  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
		    if(result.i_result != CM_OK){
			     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND); 
			     CM_Log("ModelCode not found");
			     data.DBRollback();
			     data.DBClose();
			     return result;
		    }	
	      ST_ModelUnit = modelcode.getUnit();
		    	  	
		    E_Detail.setBillid(ST_Id);
		    E_Detail.setModelCode(ST_ModelCode);
		    E_Detail.setModelName(ST_ModelName);
		    E_Detail.setModelUnit(ST_ModelUnit);
        E_Detail.setBatid(ST_BatchID);		    
		    E_Detail.setSerial(new Integer(n));
		    E_Detail.setQty(new Long(i_qty));
		    E_Detail.setBarCode(ST_BarCode);
		  	E_Detail.setGoodsid(ST_BarCode);
		  	CM_Log("SendBack:ST_BarCode==="+ST_BarCode);
        sendbackbill.setSupplyName(ST_SupplyName);
        V_SendBackBillDetail.addElement(E_Detail);
        V_BillDisp.addElement(E_Detail);
        sendbackbill.setSendBacKDetail(V_SendBackBillDetail);
        if (ST_TranType == CM_ST_BACKFACTORY){
				  	result.i_result = sendbackbill.InsertDetail(data);
				    if(result.i_result != CM_OK){
					     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
					     CM_Log("sendbackbill.Insert:error");
					     data.DBRollback();
					     data.DBClose();
					     return result;
				    }	
				}
		}		  
		
		CM_Log("22222222222222222===="+commset.VCommTwo.size());      
	  for (int i=0;i<commset.VCommTwo.size(); i++)
	  {
	  	  CM_Log("CommTwo:222222222222222222222222");
		  	n = n +1;
		  	V_SendBackBillDetail = new Vector();
		  	E_Detail = new SendBackDetail();
		  	CommTwo comm2 = new CommTwo();
		  	comm2 = (CommTwo)commset.VCommTwo.elementAt(i);
		  	ST_ModelCode = (String)(comm2.getModelCode());
		  	ST_ModelName = (String)(comm2.getModelName());
		  	ST_BatchID = (String)(comm2.getBatchID());
		  	
		  	ModelCode modelcode = new ModelCode();
		  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
		    if(result.i_result != CM_OK){
			     //result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			     result.ST_ErrorMsg = CM_getSysMsg("E13");//查不到此记录
			     CM_Log("ModelCode not found");
			     data.DBRollback();
			     data.DBClose();
			     return result;
		    }	
	      ST_ModelUnit = modelcode.getUnit();
		    E_Detail.setBillid(ST_Id);
		    E_Detail.setModelCode(ST_ModelCode);
		    E_Detail.setModelName(ST_ModelName);
		    E_Detail.setModelUnit(ST_ModelUnit);
		    CM_Log("n:" + n);
	  	  E_Detail.setBatid(ST_BatchID);
	  	  E_Detail.setBarCode(ST_BatchID);
	  	  CM_Log("Batch Code:="+ST_BatchID);
		    
		    E_Detail.setSerial(new Integer(n));
		    //E_Detail.setQty(new Long(i_qty));
		    E_Detail.setQty(new Long(comm2.getCount()));
		  	E_Detail.setGoodsid("");
        sendbackbill.setSupplyName(ST_SupplyName);
		  	V_SendBackBillDetail.addElement(E_Detail);
		  	V_BillDisp.addElement(E_Detail);
		  	
		  	sendbackbill.setSendBacKDetail(V_SendBackBillDetail);
        if (ST_TranType == CM_ST_BACKFACTORY){
				  	result.i_result = sendbackbill.InsertDetail(data);
				    if(result.i_result != CM_OK){
					     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
					     CM_Log("444444444444444444444444444");
					     data.DBRollback();
					     data.DBClose();
					     return result;
				    }	
				}
	  }

    CM_Log("333333333333333333333===="+commset.VCommThr.size());   
	  for (int i=0;i<commset.VCommThr.size(); i++)
	  {
	  	  CM_Log("CommThr:33333333333333333333333");
		  	n = n +1;
		  	V_SendBackBillDetail = new Vector();
		  	E_Detail = new SendBackDetail();
		  	CommThr comm3 = new CommThr();
		  	comm3 = (CommThr)commset.VCommThr.elementAt(i);
		  	ST_ModelCode = (String)(comm3.getModelCode());
		  	ModelCode modelcode = new ModelCode();
		  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
		    if(result.i_result != CM_OK){
			     //result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			     result.ST_ErrorMsg = CM_getSysMsg("E13");//查不到此记录
			     CM_Log("ModelCode not found");
			     data.DBRollback();
			     data.DBClose();
			     return result;
		    }	
	      ST_ModelUnit = modelcode.getUnit();
		  	
		  	ST_ModelCode = (String)(comm3.getModelCode());
		  	ST_ModelName = (String)(comm3.getModelName());
		  	ST_BarCode = (String)(comm3.getBarCode());
		    E_Detail.setModelUnit(ST_ModelUnit);
        E_Detail.setBarCode(ST_BarCode);
		    E_Detail.setBillid(ST_Id);
		    E_Detail.setModelCode(ST_ModelCode);
		    E_Detail.setModelName(ST_ModelName);
		    
	  	  E_Detail.setBatid("");
		    E_Detail.setSerial(new Integer(n));
		    //E_Detail.setQty(new Long(i_qty));
		  	E_Detail.setQty(new Long(comm3.getCount()));
		  	E_Detail.setGoodsid("");
		  	sendbackbill.setSupplyName(ST_SupplyName);
		  	V_SendBackBillDetail.addElement(E_Detail);
		  	V_BillDisp.addElement(E_Detail);
        sendbackbill.setSendBacKDetail(V_SendBackBillDetail);
        if (ST_TranType == CM_ST_BACKFACTORY){
				  	result.i_result = sendbackbill.InsertDetail(data);
				    if(result.i_result != CM_OK){
					     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
					     CM_Log("55555555555555555555555555");
					     data.DBRollback();
					     data.DBClose();
					     return result;
				    }	
        }
	  }

/* TEST Vector
    Vector V_SB = new Vector();
    V_SB=sendbackbill.getSendBacKDetail();
    System.out.println("V_SB.size()="+V_SB.size());
*/    
    //传到前台
    /*
    result.i_result = sendbackbill.getSendBackDetail(data,ST_Id);   		
		if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR); 
		   CM_Log("getSendBackDetail(data,ST_Id):"+ST_Id);
		   data.DBRollback();
		   data.DBClose();
		}
    */
    
    result.sendbackbill = new SendBackBill();     
    result.sendbackbill = sendbackbill;
    result.sendbackbill.setSendBacKDetail(V_BillDisp); 
    
    
    if (ST_TranType == CM_ST_BACKFACTORY){
        //调库存
        //数据,交易类型,商品集，单号，交易点,目的交易点
        StoreLevel storelevel = new StoreLevel();
        ST_TranType = CM_ST_BACKFACTORY;
        //String ST_BillId = ""; 
        CM_Log("Run CtrlFromCommset");
        result.i_result = storelevel.CtrlFromCommset(data,ST_TranType,commset,ST_Id,ST_TranSiteBegin,ST_TranSiteEnd);        
/*
        int  i_RespCode;
        String ST_RespText;
        i_RespCode = storelevel.getRespCode();
        ST_RespText = storelevel.getRespText();
        if (i_RespCode != CM_OK){
        	 result.ST_ErrorMsg = ST_RespText;
				   data.DBRollback();
				   data.DBClose();
				   return result;        	 
        }
        CM_Log("CtrlFromCommset i_result:"+ result.i_result);
*/        
		    if(result.i_result != CM_OK){
	    	 if (storelevel.getRespCode() != CM_OK){
			      result.ST_ErrorMsg = storelevel.getRespText();
	       }else{
			      result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
			   }
			   data.DBRollback();
			   data.DBClose();
			   return result;
		    }    
		    CM_Log("DBCommit"+ result.i_result);
		    data.DBCommit();
		 }   
		else{
				data.DBRollback();
				CM_Log("DBRollback");
		}
   
		data.DBClose();
		return result;
	}
	//Added by Michael
}