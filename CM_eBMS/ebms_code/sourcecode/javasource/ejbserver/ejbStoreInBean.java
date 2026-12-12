package cm.ebms.cmc.cmcejb;
import java.sql.*;
import java.util.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.billdetail.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;

import server.cm.ebms.cmc.share.*;

import cm.ebms.cmc.cmctransobj.*;
import javax.ejb.*;

//==================================================================
//                                                                                           
//      Class IDCard    : ejbStoreInBean.class   			            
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
public class ejbStoreInBean extends CMCEjb  implements javax.ejb.SessionBean {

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

	public ejbStoreInBean(){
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
	final String CM_MSG_DATAFOUNDERROR 	= "ECK05";	
	final String CM_MSG_BILLDELETEOK    = "ECK19";

//Error_Code Map End		


//==========================================================================
//Name:inpOrderBill(String ST_OrderBill)<br>
//Author:	Wang Yue<br>
//Date:		2001-03-31<br>
//Discribtion:输入定单编号，取定单明细<br>
//ReturnValue:ctResult<br>
//			  i_result : CM_OK--------successful<br>
//			  			 Other--------unsuccessful<br>
//==========================================================================	
	public ctQryStoreLevel inpOrderBill(String ST_OrderBillID,String ST_InBill){       
        ctQryStoreLevel result = new ctQryStoreLevel();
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

        //Make SQL String
        String ST_thisdate;
        String ST_Sql="SELECT to_char(sysdate,'yyyymmdd') thisdate,to_char(sysdate,'yyyy-mm-dd') this_date from dual";
	    	ResultSet   resSet;
	    	try{
		    	resSet = data.DBSelect(ST_Sql);
		    	if(resSet==null)
		    	{
		    		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
		    		return result;
		    	} 
		    	if(!resSet.next()){
		    		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
		    		return result;
		    	}
					ST_thisdate 	= resSet.getString("thisdate");
					result.ST_ThisDate   = resSet.getString("this_date");
				}
				catch (SQLException e)
				{
					CM_Log("SQLException:" +e);
					result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
					return result;
				}        
        //入库单号
        result.ST_InBill = ST_thisdate + ST_InBill;
        CM_Log("Bill:" + result.ST_InBill);
		    OrderBill  orderbill = new OrderBill();
		    orderbill.setDelete(new Integer(CM_DELETED));
		    CM_Log("orderbill.getAllDetail begin");
		    result.i_result = orderbill.getAllDetail(data,ST_OrderBillID);
        CM_Log("orderbill.getAllDetail end");
		    if(result.i_result != CM_OK)
		    {
			    if(result.i_result == CM_NOTFIND)
				    result.ST_ErrorMsg = CM_getSysMsg("ECK13");//查不到此记录
			    else
				    result.ST_ErrorMsg = CM_getSysMsg("ECK02");
			      data.DBRollback();
			      data.DBClose();
			      return result;
		    }       
		    CM_Log("判断IF_DELETE");
		    Integer I_Delete;
		    I_Delete = orderbill.getDelete();
		    if (I_Delete==null){
			    	result.i_result = CM_ERROR;
			    	result.ST_ErrorMsg = CM_getSysMsg("ECK02");
						data.DBRollback();
						data.DBClose();
						return result;        	  
		    	 
		    }
		    CM_Log("IF_DELETE不为空:"+I_Delete.intValue()+"====="+CM_ORDERBILL_OK);
        if (I_Delete.intValue() == CM_ORDERBILL_OK){
        	  result.i_result = CM_ERROR;
        	  CM_Log("ERROR:"+result.i_result);        	  
        	  result.ST_ErrorMsg = CM_getSysMsg("ECK24"); 
			      data.DBRollback();
			      data.DBClose();
			      return result;        	  
        };
		    
		    result.orderbill = orderbill;
		    data.DBClose();
        return result;
	}

//==========================================================================
//Name:delStorelevel(Storelevel storelevel)<br>
//Author:	Wang Yue<br>
//Date:		2001-04-03<br>
//Discribtion:入库单作废<br>
//            交易类型---"05"<br>
//ReturnValue:ctResult<br>
//			  ctResult.i_result : CM_OK--------successful<br>
//			  			 		  Other--------unsuccessful<br>
//==========================================================================		

	public ctResult delStorelevel(String ST_Id,String ST_Remark){		
		ctResult result = new ctResult();
		result.i_result = CM_OK;
		String ST_ID;
	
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
 //Begin Trans
    InDepotBill indepotbill;
    indepotbill = new InDepotBill();
    InDepotBillDetail IDD_Detail;
 // StoreLevel storelevel = new StoreLevel();
    indepotbill.setInId(ST_Id);
    indepotbill.setDelete(new Integer(CM_DELETED));
 		result.i_result = indepotbill.getDepotDetail(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("ECK03"); 
			data.DBRollback();
			data.DBClose();
			return result;
		}

    CM_Log("getSelfDetail:OK");      
    
    //old 方法   
    indepotbill.setRemark(ST_Remark);
    //indepotbill.setDelete(new Integer(CM_DELETED));
    result.i_result = indepotbill.Delete(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("ECK07"); 
			CM_Log("Delete Error");
			data.DBRollback();
			data.DBClose();
			return result;
		}
		String ST_OrderBill,ST_TranSite;
		ST_OrderBill = indepotbill.getOrderId();
		ST_TranSite = indepotbill.getDepotId();
		CM_Log("营业点代码："+ST_TranSite);
    OrderBill orderbill = new OrderBill();		
    orderbill.setDelete(new Integer(CM_UNDELETED));
    orderbill.setBillid(ST_OrderBill);
    result.i_result = orderbill.StoreInDelete(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("ECK11"); 
			data.DBRollback();
			data.DBClose();
			return result;
		}		

		/*new 方法
		//调库存
		InDepotBillDetail indepotbilldetail = new InDepotBillDetail();
		CommSet commset = new CommSet();
    StoreLevel storelevel = new StoreLevel();
    String ST_TranType = CM_ST_COMMIN_CANCEL;
    //String ST_BillId = indepotbill.getInId(); 
    String ST_TranSiteEnd="";
    String ST_ModelCode;
    String ST_TranSiteBegin = indepotbill.getDepotId();
    Long L_Qty = indepotbilldetail.getQty(); 
    
    result.i_result = indepotbilldetail.getAllDetail(data,ST_Id);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			data.DBClose();
			return result;
		}
		Vector V_CommOne = (Vector)indepotbilldetail.getCommOne();
    commset.VCommOne = (Vector)V_CommOne.clone();

    Vector V_Detail = indepotbill.getInDepotDetail();
        
		for (int i=0;i<V_Detail.size(); i++)
		{
      InDepotBillDetail modelcode = new InDepotBillDetail();
	    modelcode = (InDepotBillDetail)V_Detail.elementAt(i);
	    ST_ModelCode = (String)modelcode.getModelCode();
	    L_Qty = (Long)modelcode.getQty();

			result.i_result = commset.AddinByModelCode(data,ST_ModelCode,L_Qty.intValue());
		  if(result.i_result != CM_OK){
			   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			   data.DBClose();
			   return result;
		  }	
		}  		
    //DELETE Bill
    indepotbill.setInId(ST_Id);
    result.i_result = indepotbill.Delete(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
    //in		    
    result.i_result = storelevel.CtrlFromCommset(data,ST_TranType,commset,ST_Id,ST_TranSiteBegin,ST_TranSiteEnd);        
		if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
		   data.DBClose();
		}		
*/
     //调库存
    CM_Log("调库存");
    StoreLevel storelevel = new StoreLevel();
    Vector V_inDetail = new Vector();
    V_inDetail = indepotbill.getInDepotDetail();
    String ST_TranType = CM_ST_COMMIN_CANCEL;
            
    for (int i =0;i < V_inDetail.size(); i++)
    {
    	CM_Log("i:"+i);
    	//InDepotBillDetail IDD_Detail;
    	IDD_Detail = new InDepotBillDetail();
    	IDD_Detail = (InDepotBillDetail)V_inDetail.elementAt(i);
    	result.i_result = IDD_Detail.getAllDetail(data,ST_Id);
			if(result.i_result != CM_OK){
				result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR); 
				data.DBRollback();
				data.DBClose();
				return result;
			}
    	
 			Vector VStorinComm1 = new Vector();
      VStorinComm1  = IDD_Detail.getCommOne();

    	storelevel.setBillId(ST_Id);   	
      storelevel.setModelCode(IDD_Detail.getModelCode());
      storelevel.setBatchCode(IDD_Detail.getBatId());
      storelevel.setTranSite(indepotbill.getDepotId());
      storelevel.setQty(IDD_Detail.getQty());
      CM_Log("IDD_Detail.getQty():"+IDD_Detail.getCommOne().size());
      
			for(int ii=0;ii<VStorinComm1.size();ii++)
				{
					String ST_SerialNo;
					CommOne	CO_One=new CommOne();
					CO_One=(CommOne)VStorinComm1.elementAt(ii);
					ST_SerialNo = CO_One.getSerialNo();
					storelevel.setGoodsNO(ST_SerialNo);
   		    result.i_result = storelevel.StoreLevelCtrl(data,ST_TranType);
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
				}		      
      if (VStorinComm1.size()==0){
      	  CM_Log("VStorinComm1=0");
   		    result.i_result = storelevel.StoreLevelCtrl(data,ST_TranType);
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
      }
		}
/*
        //调库存
       
        //indepotbill.setInId(ST_Id);
        Vector V_inDetail = indepotbill.getInDepotDetail();
        String ST_TranType=CM_ST_COMMIN_CANCEL;

        for (int i =0;i < V_inDetail.size(); i++)
        {
        	CM_Log("Begin:"+i);
        	IDD_Detail = new InDepotBillDetail();
        	IDD_Detail = (InDepotBillDetail)V_inDetail.elementAt(i);
        	       	
          storelevel.setModelCode(IDD_Detail.getModelCode());
          storelevel.setBatchCode(IDD_Detail.getBatId());
          storelevel.setTranSite(indepotbill.getDepotId());
          storelevel.setQty(IDD_Detail.getQty());
          storelevel.setTranSite(ST_TranSite);
		
   		    result.i_result = storelevel.StoreLevelCtrl(data,ST_TranType);
			    if(result.i_result != CM_OK){
				     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
				     data.DBRollback();
				     data.DBClose();
				     return result;
			    }			    			    
		}
*/
	//Commit Trans
		data.DBCommit();
		data.DBClose();
		return result;
	}
	
//==========================================================================
//Name:qryStorelevel(String ST_QryName,String ST_Logical,String ST_Input)<br>
//Author:	Wang Yue<br>
//Date:		2001-04-03<br>
//Discribtion:根据条件查询入库单主表<br>
//ReturnValue:ctQryEmployee
//	ctQryEmployee.i_result : CM_OK--------successful
//			  		  	Other--------unsuccessful
//	ctQryEmployee.ST_ErrorMsg :Error Message
//			  		  	
//	ctQryEmployee.V_Employee: Select Result;
//							
//==========================================================================		

	public ctQryStoreLevel qryStoreLevel(String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQryStoreLevel result = new ctQryStoreLevel();
		result.i_result = CM_OK;
		String ST_ColumnName;
		
		ST_ColumnName = CM_getColumnName(CM_MODEL_STORELEVEL,ST_QryName);
		if(ST_ColumnName.equals(""))	
		{
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SYSTEMERROR);
			//data.DBRollback();
			return result;
		}					
    //Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			return result;
		}
	//Make SQL String
	//入库单号  仓库名称  入库时间  制单人  采购单号  供应商  
		String ST_Sql;
		ST_Sql = "SELECT STOR_REC_NO, STORE_IN_REC.STOR_ID,STORE.STOR_NAME,to_char(STOR_REC_TIME,'yyyy-mm-dd') billdate, STORE_IN_REC.STOC_NO,"+
             "STORE_IN_REC.PERS_USERNAME,EMPLOYEE.PERS_NAME,STOCK_REC.SUPPLY_ID,SUPPLIER.SUPPLY_NAME,"+
             "STORE_IN_REC.IF_DELETE "+
             "FROM STORE_IN_REC,STOCK_REC,EMPLOYEE,STORE,SUPPLIER "+
             "WHERE STORE_IN_REC.STOC_NO = STOCK_REC.STOC_NO "+
             "AND STORE_IN_REC.STOR_ID = STORE.STOR_ID "+
             "AND STORE_IN_REC.PERS_USERNAME = EMPLOYEE.PERS_USERNAME "+
             "AND STOCK_REC.SUPPLY_ID = SUPPLIER.SUPPLY_ID "+
             "AND STORE_IN_REC.IF_DELETE = " + CM_UNDELETED +" AND " ;
/*
		ST_Sql = "SELECT STOR_REC_NO,STOR_ID,STOC_NO,STOR_REC_TIME," +
		   "STOR_REC_COUNT,STOR_REC_IFVALID,STOR_REC_AMOUNT," +
		   "STOR_REC_MARK,STOR_REC_IF_PRINT,PERS_USERNAME," +
		   "STOR_IN_TIME,STOR_REC_TYPE,IF_DELETE" +		
    	   " FROM STORE_IN_REC WHERE ";
*/    	   
    	ST_Sql = ST_Sql + ST_ColumnName + ST_Logical + CM_setSQLString(ST_Input);
      CM_Log("ST_Sql:"+ST_Sql);
    	result.V_OrderBill = new Vector();
    	//StoreLevel storelevel;
    	InDepotBill indepotbill;
    	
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
				indepotbill = new InDepotBill();
	
		
				indepotbill.setInId(resSet.getString("STOR_REC_NO"));
				indepotbill.setDepotId(resSet.getString("STOR_ID"));
				indepotbill.setStorName(resSet.getString("STOR_NAME"));
				indepotbill.setOrderId(resSet.getString("STOC_NO"));
				indepotbill.setInTime(resSet.getString("billdate"));
				indepotbill.setPerson(resSet.getString("PERS_USERNAME"));
				indepotbill.setPersName(resSet.getString("PERS_NAME"));
				indepotbill.setSupplyId(resSet.getString("SUPPLY_ID"));
				indepotbill.setSupplyName(resSet.getString("SUPPLY_NAME"));
				
				indepotbill.setDelete(new Integer(resSet.getString("IF_DELETE")));
				
			//Add to Vector 
				result.V_OrderBill.addElement(indepotbill);
				CM_Log("Add to Vector:OK");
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
//Name:qryStorelevel(String ST_QryName,String ST_Logical,String ST_Input)<br>
//Author:	Wang Yue<br>
//Date:		2001-04-03<br>
//Discribtion:根据单号取入库单明细表(打印)<br>
//ReturnValue:ctQryStoreLevel<br>
//	ctQryEmployee.i_result : CM_OK--------successful<br>
//			  		  	Other--------unsuccessful				<br>			
//==========================================================================		

	public ctQryStoreLevel qryStoreLevelDet(String ST_Id)
	{
		ctQryStoreLevel result = new ctQryStoreLevel();
		result.i_result = CM_OK;
		
    //Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			return result;
		}
    CM_Log("Connect Data:OK");
    InDepotBill indepotbill;
    InDepotBillDetail IDD_Detail;
        
    indepotbill = new InDepotBill();
    IDD_Detail = new InDepotBillDetail();
    result.V_InDepotBillDetail =new Vector();
    
    indepotbill.setInId(ST_Id);  
    indepotbill.setDelete(new Integer(CM_DELETED));
    
    /*
    result.i_result = indepotbill.ChkBillId(data);
    if(result.i_result != CM_OK){
	    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATAFOUNDERROR);
	    data.DBRollback();
	    data.DBClose();
	    return result;
    }
		*/    
		result.i_result = indepotbill.getDepotDetail(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("ECK03"); 
			data.DBRollback();
			data.DBClose();
			return result;
		}
		indepotbill.setDelete(new Integer(CM_DELETED));
		result.i_result = indepotbill.getSelfDetail(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("ECK03"); 
			data.DBRollback();
			data.DBClose();
			return result;
		}
	    
    if (indepotbill.getValid()==new Integer(CM_Valid)){
    	result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg("ECK14"); 
			data.DBRollback();
			data.DBClose();    	  
    }
    
    OrderBill orderbill = new OrderBill();
    orderbill.setDelete(new Integer(CM_DELETED));
    orderbill.setBillid(indepotbill.getOrderId());
    result.i_result = orderbill.getAllDetail(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("ECK03"); 
			data.DBRollback();
			data.DBClose();
			return result;
		}    
		indepotbill.setSupplyName(orderbill.getSupplyName());
		indepotbill.setSupplyId(orderbill.getSupplyId());
    
    CM_Log("getSelfDetail:OK");    

    Vector V_inDetail = indepotbill.getInDepotDetail();
     
    result.V_InDepotBillDetail =  (Vector)V_inDetail.clone();
    result.indepotbill = indepotbill;
		data.DBClose();
		return result;			
	}	
	/*
	public static void main(String args[]){
		ejbStoreInBean ejbStoreInBean_Tmp=new ejbStoreInBean();
    String id="111";
		ejbStoreInBean_Tmp.inpOrderBill(id);
		}
	*/
	
//==========================================================================
//Name:insStoreLevel(ctinStoDetail ctinstodetail,String ST_Id,String ST_TranType)<br>
//                   传入入库单,交易类型<br>
//Author:	Wang Yue<br>
//Date:		2001-04-19<br>
//Discribtion:对入库单处理<br>
//            ST_TranType:交易类型(2位) <br> 
//             普通入库--------"01"
//         
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			     Other--------unsuccessful
//==========================================================================	
	public ctQryStoreLevel insStoreLevel(InDepotBill indepotbill){
		ctQryStoreLevel result = new ctQryStoreLevel();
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
		CM_Log("Connect Data:OK");
		//Begin Trans
		result.i_result = indepotbill.ChkBillId(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("ECK05"); 
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
		indepotbill.setDelete(new Integer(CM_UNDELETED));
		indepotbill.setValid(new Integer(CM_Valid));
		
		result.i_result = indepotbill.Insert(data);
		//新方法
		//result.i_result = indepotbill.Insert(data,ST_InputStoreID);
		CM_Log("indepotbill.Insert:begin");
		if(result.i_result != CM_OK){
			if (result.i_result == CM_QtyError){
				 result.ST_ErrorMsg = CM_getSysMsg("ECK12");
			}else{
			   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			}
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
		result.i_result = indepotbill.getSelfDetail(data);
		CM_Log("indepotbill.getSelfDetail:begin");
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR); 
			data.DBRollback();
			data.DBClose();
			return result;
		}

		result.i_result = indepotbill.getDepotDetail(data);
		CM_Log("indepotbill.getDepotDetail:begin");
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR); 
			data.DBRollback();
			data.DBClose();
			return result;
		}
    CM_Log("getDepotDetail:OK");

    String ST_Id,ST_OrderBill;
    ST_Id = indepotbill.getInId();
    ST_OrderBill = indepotbill.getOrderId();
    OrderBill orderbill = new OrderBill();
    orderbill.setDelete(new Integer(CM_ORDERBILL_OK));
    orderbill.setBillid(ST_OrderBill);
    result.i_result = orderbill.StoreInDelete(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("ECK11"); 
			data.DBRollback();
			data.DBClose();
			return result;
		}
    
    result.indepotbill = indepotbill;
     //调库存
    StoreLevel storelevel = new StoreLevel();
    String ST_TranType = CM_ST_COMMIN;
    Vector V_inDetail = new Vector();
    V_inDetail = indepotbill.getInDepotDetail();
            
    for (int i =0;i < V_inDetail.size(); i++)
    {
    	CM_Log("i:"+i);
    	InDepotBillDetail IDD_Detail;
    	IDD_Detail = new InDepotBillDetail();
    	IDD_Detail = (InDepotBillDetail)V_inDetail.elementAt(i);
    	result.i_result = IDD_Detail.getAllDetail(data,ST_Id);
			if(result.i_result != CM_OK){
				result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR); 
				data.DBRollback();
				data.DBClose();
				return result;
			}
    	
 			Vector VStorinComm1 = new Vector();
      VStorinComm1  = IDD_Detail.getCommOne();

    	storelevel.setBillId(ST_Id);   	
      storelevel.setModelCode(IDD_Detail.getModelCode());
      storelevel.setBatchCode(IDD_Detail.getBatId());
      storelevel.setTranSite(indepotbill.getDepotId());
      storelevel.setQty(IDD_Detail.getQty());
      CM_Log("IDD_Detail.getQty():"+IDD_Detail.getCommOne().size());
      
			for(int ii=0;ii<VStorinComm1.size();ii++)
				{
					String ST_SerialNo;
					CommOne	CO_One=new CommOne();
					CO_One=(CommOne)VStorinComm1.elementAt(ii);
					ST_SerialNo = CO_One.getSerialNo();
					storelevel.setGoodsNO(ST_SerialNo);
   		    result.i_result = storelevel.StoreLevelCtrl(data,ST_TranType);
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
				}		      
      if (VStorinComm1.size()==0){
      	  CM_Log("VStorinComm1=0");
   		    result.i_result = storelevel.StoreLevelCtrl(data,ST_TranType);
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
      }
		}
  	data.DBCommit();
		data.DBClose();
		return result;
	}

	
//==========================================================================
//Name:updStoreLevel(InDepotBill indepotbill)<br>
//Author:	Wang Yue<br>
//Date:		2001-04-22<br>
//Discribtion:对入库单修改<br>
//            ST_TranType:交易类型(2位) <br> 
//             普通入库--------"01"
//         
//ReturnValue:ctResult
//			  i_result : CM_OK--------successful
//			  			     Other--------unsuccessful
//==========================================================================	
	public ctQryStoreLevel updStoreLevel(InDepotBill indepotbill){
		ctQryStoreLevel result = new ctQryStoreLevel();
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
		//Begin Trans
		indepotbill.setDelete(new Integer(CM_UNDELETED));
		result.i_result = indepotbill.Update(data);
		//新方法
		//result.i_result = indepotbill.Insert(data,ST_InputStoreID);
		
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			data.DBRollback();
			data.DBClose();
			return result;
		}
		indepotbill.setDelete(new Integer(CM_DELETED));
		//result.i_result = indepotbill.getSelfDetail(data);
		result.i_result = indepotbill.getDepotDetail(data);
		
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			data.DBRollback();
			data.DBClose();
			return result;
		}
    CM_Log("getSelfDetail:OK");
    /*
        //调库存
        InDepotBillDetail IDD_Detail;
        StoreLevel storelevel = new StoreLevel();
        Vector V_inDetail = indepotbill.getInDepotDetail();
        String ST_TranType = CM_ST_COMMIN;
        //Vector V_inDetail_Detail = indepotbill.getInDepotDetail_Detail();
        
        for (int i =0;i < V_inDetail.size(); i++)
        {
        	CM_Log("i:"+i);
        	IDD_Detail = new InDepotBillDetail();
        	IDD_Detail = (InDepotBillDetail)V_inDetail.elementAt(i);
        	       	
          storelevel.setModelCode(IDD_Detail.getModelCode());
          storelevel.setBatchCode(IDD_Detail.getBatId());
          storelevel.setTranSite(indepotbill.getDepotId());
          storelevel.setQty(IDD_Detail.getQty());
		      CM_Log("IDD_Detail.getQty():"+IDD_Detail.getQty());
   		    result.i_result = storelevel.StoreLevelCtrl(data,ST_TranType);
		      if(result.i_result != CM_OK){
			       result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR); 
			       data.DBRollback();
			       data.DBClose();
		      }
		    
		}
		*/
	  result.indepotbill = indepotbill;
  	data.DBCommit();
		data.DBClose();
		return result;
	}

			
}