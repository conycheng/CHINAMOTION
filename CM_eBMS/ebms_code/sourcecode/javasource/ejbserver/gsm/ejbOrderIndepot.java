/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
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
import client.cm.ebms.cmc.share.*;
import cm.ebms.cmc.cmcbusobj.commodity.*; 
import cm.ebms.cmc.cmcbusobj.billdetail.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
public class ejbOrderIndepot extends CMCEjb  implements javax.ejb.SessionBean {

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

	public ejbOrderIndepot(){
		}
	
//Error_Code Map Begin
	//This Code is in the DataBase 's table:SysMessage
	//final String CM_MSG_DELERROR 			= "ECK07";
	//final String CM_MSG_NOTINPUT 			= "ECK08";
	//final String CM_MSG_DATACONNECTERROR 	= "F1";
	//final String CM_MSG_UPDATEERROR			= "ECK09";
	//final String CM_MSG_INSERTERROR			= "ECK10";
	//final String CM_MSG_SYSTEMERROR			= "ECK01";
	final String CM_MSG_SELECTERROR			= "ECK02";
	final String CM_MSG_DATAFOUNDERROR 	= "ECK05";	
	final String CM_MSG_BILLDELETEOK    = "ECK19";
	final String CM_MSG_DELERROR 			    = "E7";
	final String CM_MSG_NOTINPUT 			    = "E8";
	final String CM_MSG_DATACONNECTERROR 	= "F1";
	final String CM_MSG_UPDATEERROR		  	= "E9";
	final String CM_MSG_INSERTERROR		  	= "E10";
	final String CM_MSG_SYSTEMERROR		  	= "E1";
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
	public ctQryStoreLevel insertOrderBill(CMData data,OrderBill orderbill){
		ctQryStoreLevel result = new ctQryStoreLevel();
		result.i_result = CM_OK;
		//CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			CM_Log("Michael13_________");
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			//data.DBRollback();
			//data.DBClose();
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

			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		//data.DBCommit();
		//data.DBClose();
		return result;
	}
	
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
	public ctQryStoreLevel insStoreLevel(CMData data,InDepotBill indepotbill){
		ctQryStoreLevel result = new ctQryStoreLevel();
		result.i_result = CM_OK;
		
    //Connect the Data Pool
		//CMData data = new CMData();
		//result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}	
		CM_Log("Connect Data:OK");
		//Begin Trans
		result.i_result = indepotbill.ChkBillId(data);
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("ECK05"); 
			//data.DBRollback();
			//data.DBClose();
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
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		
		result.i_result = indepotbill.getSelfDetail(data);
		CM_Log("indepotbill.getSelfDetail:begin");
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR); 
			//data.DBRollback();
			//data.DBClose();
			return result;
		}

		result.i_result = indepotbill.getDepotDetail(data);
		CM_Log("indepotbill.getDepotDetail:begin");
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR); 
			//data.DBRollback();
			//data.DBClose();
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
			//data.DBRollback();
			//data.DBClose();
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
				//data.DBRollback();
				//data.DBClose();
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
			       //data.DBRollback();
			       //data.DBClose();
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
			       //data.DBRollback();
			       //data.DBClose();
			       return result;
		      }
      }
		}
  	//data.DBCommit();
		//data.DBClose();
		return result;
	}
	
	public ctQryStoreLevel insertAll(CMData data,OrderBill orderbill,InDepotBill indepotbill){
		ctQryStoreLevel result = new ctQryStoreLevel();
		result.i_result = CM_OK;
		
    //Connect the Data Pool
		/*CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}*/
		
		//
		CM_Log("before orderbill");
		result = insertOrderBill(data,orderbill);
		if(result.i_result != CM_OK){
			//result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			//data.DBClose();
			return result;
		}
		CM_Log("before indepotbill");
		result = insStoreLevel(data,indepotbill);
		if(result.i_result != CM_OK){
			//result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			//data.DBClose();
			return result;
		}
		
		data.DBCommit();
		//data.DBClose();
		return result;
			
	}
	
	public ctQryStoreLevel insertAllGsm(CMData data,OrderBill orderbill,InDepotBill indepotbill){
		ctQryStoreLevel result = new ctQryStoreLevel();
		result.i_result = CM_OK;
		
    //Connect the Data Pool
		/*CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}*/
		
		//
		CM_Log("before orderbill");
		result = insertOrderBill(data,orderbill);
		if(result.i_result != CM_OK){
			//result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			//data.DBClose();
			return result;
		}
		CM_Log("before indepotbill");
		result = insStoreLevel(data,indepotbill);
		if(result.i_result != CM_OK){
			//result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			//data.DBClose();
			return result;
		}
		
		//data.DBClose();
		return result;
			
	}	
	
	public ctQryStoreLevel getBasicInfo(ctQryStoreLevel ctLevel){
		ctQryStoreLevel result = new ctQryStoreLevel();
		result.i_result = CM_OK;
		ResultSet resSet;
		String ST_Sql;
		Vector V_temp = new Vector();
		boolean b_flag=true;
    //Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		
		CommInfo CI_Info = new CommInfo();
		CI_Info = (CommInfo)ctLevel.V_OrderBill.elementAt(0);
		ST_Sql="select model_name,model_type from model where model_code="+CM_setSQLString(CI_Info.ST_ModelCode);
		CM_Log(ST_Sql);
		resSet = data.DBSelect(ST_Sql);
		try{
			while(resSet.next()){
				b_flag=false;
				CI_Info.ST_ModelName=resSet.getString("model_name");
				CI_Info.ST_ModelType = resSet.getString("model_type");
			}
		}catch(SQLException e){
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		
		
		
		if (b_flag) {
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
	
		b_flag=true;
		ST_Sql="select supply_name from supplier where supply_id ="+CM_setSQLString(CI_Info.ST_SupplyId);
		CM_Log(ST_Sql);
		resSet = data.DBSelect(ST_Sql);
		try{
			while(resSet.next()){
				CI_Info.ST_SupplyName = resSet.getString("supply_name");
				b_flag=false;
			}
		}catch(SQLException e){
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		
		if (b_flag) {
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		
		V_temp.addElement(CI_Info);
		//result.V_OrderBill.clear();
		result.V_OrderBill = V_temp;
		data.DBClose();
		CM_Log("to return back to jsp");
		return result;
	}
	
	public ctQryStoreLevel updateGsmData(ctQryStoreLevel ctLevel){
		ctQryStoreLevel result = new ctQryStoreLevel();
		result.i_result = CM_OK;
		ResultSet resSet;
		String ST_Sql;
		int    newcur = 0;
		boolean b_flag=true;
    //Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		CM_Log("to this Michael");
		//changed by Michael
	for(newcur=0; newcur<ctLevel.V_OrderBill.size(); newcur++){
		System.out.println("in ejbOrderIndepot Michael Jack-------1");		
		CommInfo CI_Info = new CommInfo();
		CI_Info = (CommInfo)ctLevel.V_OrderBill.elementAt(newcur);
		ST_Sql="select model_name,model_type from model where model_code="+CM_setSQLString(CI_Info.ST_ModelCode);
		resSet = data.DBSelect(ST_Sql);
		try{
			while(resSet.next()){
				b_flag=false;
				CI_Info.ST_ModelName=resSet.getString("model_name");
				CI_Info.ST_ModelType = resSet.getString("model_type");
			}
		}catch(SQLException e){
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		
		CM_Log("to this 2"+ST_Sql);
		
		if (b_flag) {
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
	CM_Log("to this 3");
		b_flag=true;
		ST_Sql="select supply_name from supplier where supply_id ="+CM_setSQLString(CI_Info.ST_SupplyId);
		resSet = data.DBSelect(ST_Sql);
		try{
			while(resSet.next()){
				CI_Info.ST_SupplyName = resSet.getString("supply_name");
				b_flag=false;
			}
		}catch(SQLException e){
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		CM_Log("to this 4");
		if (b_flag) {
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		CM_Log("to this 5");
		ST_Sql="SELECT SEQ_OLDORDER.NEXTVAL FROM DUAL";
			CM_Log(ST_Sql);
			resSet = data.DBSelect(ST_Sql);
			try{
				if (resSet == null) {
					result.i_result=CM_ERROR;
					result.ST_ErrorMsg=CM_getSysMsg("E51");
					return result;
				}
				while(resSet.next()){
					CI_Info.ST_Billid ="X" + resSet.getString("NEXTVAL");
				}
			}catch(SQLException e){
				data.DBClose();
				result.i_result = CM_ERROR;
				result.ST_ErrorMsg=CM_getSysMsg("E51");
				return result;
			}
		
		CM_Log("to this 6");
		ST_Sql="SELECT SEQ_OLDINDEPOT.NEXTVAL FROM DUAL";
			CM_Log(ST_Sql);
			resSet = data.DBSelect(ST_Sql);
			try{
				if (resSet == null) {
					result.i_result=CM_ERROR;
					result.ST_ErrorMsg=CM_getSysMsg("E51");
					return result;
				}
				while(resSet.next()){
					CI_Info.ST_InId ="Z" + resSet.getString("NEXTVAL");
				}
			}catch(SQLException e){
				data.DBClose();
				result.i_result = CM_ERROR;
				result.ST_ErrorMsg=CM_getSysMsg("E51");
				return result;
			}
		
		if(CI_Info.L_Quantity== null){
			CI_Info.L_Quantity= new Long(1); 
		}
		CM_Log("to this 7"+ CI_Info.L_Quantity);		
		
		OrderBill OB_Bill = new OrderBill();
		OrderBillDetail ODB_Detail = new OrderBillDetail();
		CM_Log(CI_Info.ST_Billid);
		OB_Bill.setBillid( CI_Info.ST_Billid);	//定单编号        
		OB_Bill.setOrderDate( CI_Info.ST_OrderDate);	//应到货时间；  
		OB_Bill.setMaker( CI_Info.ST_Maker);	//制表人            
		OB_Bill.setInvoiceid( CI_Info.ST_Invoiceid);	//合同编号           
		OB_Bill.setQuantity( CI_Info.L_Quantity);	//商品数量        
		OB_Bill.setPayment( CI_Info.F_Payment);	//付款金额        
		OB_Bill.setBillDate( CI_Info.ST_BillDate);//定单日期        
		OB_Bill.setSupplyId( CI_Info.ST_SupplyId);	//供应商编号    
		OB_Bill.setSupplyName( CI_Info.ST_SupplyName); //供应商名称   
		//OB_Bill.Supplyer_Supply( CI_Info.Supplyer_Supply;	//供应商    
		OB_Bill.setRemark( CI_Info.ST_Remark);	//备注信息            
		OB_Bill.setDelete( CI_Info.I_Delete);	//是否删除标志；    
		OB_Bill.setCancelReson( CI_Info.ST_Remark);	//作废原因    
		OB_Bill.setStore_Date( CI_Info.ST_BillDate);    //到货日期  
		OB_Bill.setStore_ID( CI_Info.ST_Store_ID);  //店面编号      
		CM_Log("to this 8");
		        
		ODB_Detail.setBillid ( CI_Info.ST_Billid);	//定单编号                             
		ODB_Detail.setSerialNo(new Integer(1));//明细序列号                            
		ODB_Detail.setModelcode(CI_Info.ST_ModelCode);	//品类编码                           
		ODB_Detail.setModelName(CI_Info.ST_ModelName);	//品类编码名称                       
		ODB_Detail.setModelUnit(CI_Info.ST_ModelUnit);	//单位                                                                                 
		ODB_Detail.setInvoiceDate(CI_Info.ST_BillDate);//帐期时间                                                    
		ODB_Detail.setQuantity(CI_Info.L_Quantity);	//商品数量                             
		ODB_Detail.setPrice(new Float(CI_Info.F_InPrice.floatValue()));		//商品单价                 
		//ODB_Detail.setProtected(CI_Info.F_Protected);	//价格保护                           
		//ODB_Detail.setValidate(CI_Info.ST_Validate);	//有效日期                           
		//ODB_Detail.setAlreadyIn(CI_Info.F_AlreadyIn;	//已入库数量                         
		ODB_Detail.setArriveTime(CI_Info.ST_BillDate);//应到货时间                         
		ODB_Detail.setModelType(CI_Info.ST_ModelType);//商品类型，一类、二类、三类
		CM_Log("to this 9");
		Vector V_OD = new Vector();
		V_OD.addElement(ODB_Detail);
		OB_Bill.setOrderDetail(V_OD);
		CommOne CO_One = new CommOne();
			//CO_One.setSerialNo(CI_Info. ;		//序列号                                             
		 	CO_One.setModelCode(CI_Info.ST_ModelCode);   	//品类编号                                         
		 	CO_One.setModelName(CI_Info.ST_ModelName);   	//品类名称    #(in object not in database)         
		 	CO_One.setModelUnit(CI_Info.ST_ModelUnit);   	//品类单位                                         
		 	CO_One.setTransSite(CI_Info.ST_Store_ID);   	//营业点仓库编号                                   
		 	CO_One.setInNo(CI_Info.ST_InId);    		//入库单号                                           
		 	//CO_One.setExchangeId(CI_Info.;	//调拨单号                                           
			CO_One.setBatchCode(CI_Info.ST_BatchCode);		//批次码                                             
			CO_One.setBarCode(CI_Info.ST_BarCode); 	  	//外码                                             
		  CO_One.setQty(CI_Info.L_Quantity);			    //数量(三码合一数量不一定为 1)                       
			CO_One.setMemo(CI_Info.ST_Remark); 	  	//备注                                                 
			CO_One.setStatue(new Integer(0))	  ;   	//状态：1:在厍，2:....                             
			CO_One.setDesc(CI_Info.ST_Remark);		  	//说明                                               
		  //CO_One.I_Backup;			//是否备机                                             
		  //CO_One.setCount(new Integer(1));			//数量                                                 
		Vector V_COne = new Vector();
		V_COne.addElement(CO_One);
		CM_Log("to this 10");
		
		
		
		InDepotBill IDB_Bill = new InDepotBill();
		
		InDepotBillDetail IDBD_Bill = new InDepotBillDetail();
		IDB_Bill.setInId(CI_Info.ST_InId);	//入库单编号                          
		IDB_Bill.setDepotId(CI_Info.ST_Store_ID);//营业点仓库编号                     
		IDB_Bill.setStorName(CI_Info.ST_Stor_ID_Name); //营业点仓库名称                   
		IDB_Bill.setOrderId(CI_Info.ST_Billid);	//采购单号                          
		IDB_Bill.setInTime(CI_Info.ST_BillDate);	//入库时间                          
		IDB_Bill.setQuantity(CI_Info.L_Quantity);	//商品总数                          
		IDB_Bill.setValid(CI_Info.I_Valid);//是否有效                              
		IDB_Bill.setPayment(CI_Info.F_Payment);	//商品总金额                        
		IDB_Bill.setRemark(CI_Info.ST_Remark);	//备注                              
		//IDB_Bill.setPrinted = CI_Info.I_Printed;	//是否打印                          
		IDB_Bill.setPerson(CI_Info.ST_Maker);	//制单人ID                          
		IDB_Bill.setPersName(CI_Info.ST_Maker); //制单人姓名                       
		IDB_Bill.setArriveTime(CI_Info.ST_BillDate);//到货时间                        
		IDB_Bill.setType(CI_Info.ST_RecType);	//入库类型                            
		IDB_Bill.setDelete(CI_Info.I_Delete);	//删除标志  
		                          
		CM_Log("to this 11");                                               
		IDB_Bill.setSupplyId(CI_Info.ST_SupplyId);	//供应商编号                      
		IDB_Bill.setSupplyName(CI_Info.ST_SupplyName); //供应商名称                     
		IDB_Bill.setModelType(CI_Info.ST_ModelType); //品类 
		CM_Log("to this 12");
		                           
		IDBD_Bill.setBatId(CI_Info.ST_BatId);//批次码                        
		IDBD_Bill.setInId(CI_Info.ST_InId);	//入库单号                     
		IDBD_Bill.setModelCode(CI_Info.ST_ModelCode);	//品类代码                 
		IDBD_Bill.setModelName(CI_Info.ST_ModelName); //品类名称                 
		IDBD_Bill.setModelType(CI_Info.ST_ModelType); //品类                     
		//IDBD_Bill.ST_ValidDate = CI_Info.ST_ValidDate;	//有效期
		CM_Log("to this 13");                   
		IDBD_Bill.setQty(CI_Info.L_Quantity);	//商品数量(计划数量)             
		IDBD_Bill.setInQty(CI_Info.L_Quantity);	//商品数量(实际数量)           
		IDBD_Bill.ST_StoreID = "";                         
		IDBD_Bill.setSinPrice(CI_Info.F_InPrice);	//商品入库单价               
		//IDBD_Bill.ST_AccountDate = CI_Info.ST_AccountDate;	//帐期                   
		//IDBD_Bill.D_SettlePrice = CI_Info.D_SettlePrice;	//结算单价  
		CM_Log("to this 14"); 
		IDBD_Bill.setCommOne(V_COne);//一类商品                                                
		//IDBD_Bill.V_CommThr;//3类商品                                                                                                                     
		IDBD_Bill.setInTime(CI_Info.ST_BillDate);	//入库时间                                                                                                                 
		IDBD_Bill.ST_RecType = CI_Info.ST_RecType; //入库类型                                              
		IDBD_Bill.ST_RecMark = CI_Info.ST_Remark;	//备注                                                                                                                      
		//IDBD_Bill.ST_ModelUnit = CI_Info.ST_ModelUnit;     
		CM_Log("to this 15");
		Vector V_Itmp = new Vector();
		V_Itmp.addElement(IDBD_Bill);    
		IDB_Bill.V_InDepotDetail=V_Itmp; 
		CM_Log("to this 16");                                  
		result = insertAllGsm(data,OB_Bill,IDB_Bill); 
		if(result.i_result != CM_OK){
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
		String temp_gsm_no  = CI_Info.ST_BarCode;
		String prix_no = temp_gsm_no.substring(0,temp_gsm_no.length()-4);
		CM_Log("kkkkkkkskk " + prix_no);
		String extends_no = temp_gsm_no.substring(temp_gsm_no.length()-4);
		CM_Log("kkkkkkkskk " + extends_no);
		Long extends_long = new Long(extends_no);
		for (int kk = 0;kk<CI_Info.L_Quantity.intValue();kk++){
			
			String gsm_num_no = prix_no + extends_long;
			CM_Log(gsm_num_no);
			
			extends_long = new Long(extends_long.intValue()+1);
			ST_Sql = "DELETE FROM GSM_NO WHERE GSM_NO="+CM_setSQLString(gsm_num_no);
			data.DBExecute(ST_Sql);
			ST_Sql = "INSERT INTO GSM_NO(GSM_NO,CHOOSE_PRICE,MEMO) VALUES ("
							+ CM_setSQLString(gsm_num_no) +","
							+ CI_Info.F_InPrice + ","
							+ CM_setSQLString(CI_Info.ST_Remark) +")";
			System.out.println(ST_Sql);
			if(data.DBExecute(ST_Sql) != CM_OK) {
			
				result.i_result = CM_ERROR;
				data.DBRollback();
				data.DBClose();
				return result;
			}
			
			
		}
		//insert into GSM_NO;
		/*ST_Sql = "DELETE FROM GSM_NO WHERE GSM_NO="+CM_setSQLString(CI_Info.ST_BarCode);
		data.DBExecute(ST_Sql);
		ST_Sql = "INSERT INTO GSM_NO(GSM_NO,CHOOSE_PRICE,MEMO) VALUES ("
						+ CM_setSQLString(CI_Info.ST_BarCode) +","
						+ CI_Info.F_InPrice + ","
						+ CM_setSQLString(CI_Info.ST_Remark) +")";
		System.out.println(ST_Sql);
		if(data.DBExecute(ST_Sql) != CM_OK) {
			result.i_result = CM_ERROR;
			data.DBRollback();
			data.DBClose();
			return result;
		}
		else {
			result.i_result = CM_OK;
			data.DBCommit();
			System.out.println("ejb===========");
		}*/
		data.DBCommit();
		System.out.println("ejb===========");
		System.out.println("ejb-----------"+CI_Info.ST_ModelCode);
		
		
	}//changed by michael
		data.DBClose(); 
		CM_Log("to this 17");                        
		return result;
}
	
	public ctQryStoreLevel updateData(ctQryStoreLevel ctLevel){
		ctQryStoreLevel result = new ctQryStoreLevel();
		result.i_result = CM_OK;
		ResultSet resSet;
		String ST_Sql;
		boolean b_flag=true;
    //Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		CM_Log("to this 1");
		CommInfo CI_Info = new CommInfo();
		
			
		CI_Info = (CommInfo)ctLevel.V_OrderBill.elementAt(0);
		ST_Sql="select model_name,model_type from model where model_code="+CM_setSQLString(CI_Info.ST_ModelCode);
		resSet = data.DBSelect(ST_Sql);
		try{
			while(resSet.next()){
				b_flag=false;
				CI_Info.ST_ModelName=resSet.getString("model_name");
				CI_Info.ST_ModelType = resSet.getString("model_type");
			}
		}catch(SQLException e){
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		
		CM_Log("to this 2");
		
		if (b_flag) {
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
	CM_Log("to this 3");
		b_flag=true;
		ST_Sql="select supply_name from supplier where supply_id ="+CM_setSQLString(CI_Info.ST_SupplyId);
		resSet = data.DBSelect(ST_Sql);
		try{
			while(resSet.next()){
				CI_Info.ST_SupplyName = resSet.getString("supply_name");
				b_flag=false;
			}
		}catch(SQLException e){
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		CM_Log("to this 4");
		if (b_flag) {
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		CM_Log("to this 5");
		ST_Sql="SELECT SEQ_OLDORDER.NEXTVAL FROM DUAL";
			CM_Log(ST_Sql);
			resSet = data.DBSelect(ST_Sql);
			try{
				if (resSet == null) {
					result.i_result=CM_ERROR;
					result.ST_ErrorMsg=CM_getSysMsg("E51");
					return result;
				}
				while(resSet.next()){
					CI_Info.ST_Billid ="X" + resSet.getString("NEXTVAL");
				}
			}catch(SQLException e){
				data.DBClose();
				result.i_result = CM_ERROR;
				result.ST_ErrorMsg=CM_getSysMsg("E51");
				return result;
			}
		
		CM_Log("to this 6");
		ST_Sql="SELECT SEQ_OLDINDEPOT.NEXTVAL FROM DUAL";
			CM_Log(ST_Sql);
			resSet = data.DBSelect(ST_Sql);
			try{
				if (resSet == null) {
					result.i_result=CM_ERROR;
					result.ST_ErrorMsg=CM_getSysMsg("E51");
					return result;
				}
				while(resSet.next()){
					CI_Info.ST_InId ="Z" + resSet.getString("NEXTVAL");
				}
			}catch(SQLException e){
				data.DBClose();
				result.i_result = CM_ERROR;
				result.ST_ErrorMsg=CM_getSysMsg("E51");
				return result;
			}
		
		CI_Info.L_Quantity= new Long(1); 
		CM_Log("to this 7");
		OrderBill OB_Bill = new OrderBill();
		OrderBillDetail ODB_Detail = new OrderBillDetail();
		CM_Log(CI_Info.ST_Billid);
		OB_Bill.setBillid( CI_Info.ST_Billid);	//定单编号        
		OB_Bill.setOrderDate( CI_Info.ST_OrderDate);	//应到货时间；  
		OB_Bill.setMaker( CI_Info.ST_Maker);	//制表人            
		OB_Bill.setInvoiceid( CI_Info.ST_Invoiceid);	//合同编号           
		OB_Bill.setQuantity( CI_Info.L_Quantity);	//商品数量        
		OB_Bill.setPayment( CI_Info.F_Payment);	//付款金额        
		OB_Bill.setBillDate( CI_Info.ST_BillDate);//定单日期        
		OB_Bill.setSupplyId( CI_Info.ST_SupplyId);	//供应商编号    
		OB_Bill.setSupplyName( CI_Info.ST_SupplyName); //供应商名称   
		//OB_Bill.Supplyer_Supply( CI_Info.Supplyer_Supply;	//供应商    
		OB_Bill.setRemark( CI_Info.ST_Remark);	//备注信息            
		OB_Bill.setDelete( CI_Info.I_Delete);	//是否删除标志；    
		OB_Bill.setCancelReson( CI_Info.ST_Remark);	//作废原因    
		OB_Bill.setStore_Date( CI_Info.ST_BillDate);    //到货日期  
		OB_Bill.setStore_ID( CI_Info.ST_Store_ID);  //店面编号      
		CM_Log("to this 8");
		        
		ODB_Detail.setBillid ( CI_Info.ST_Billid);	//定单编号                             
		ODB_Detail.setSerialNo(new Integer(1));//明细序列号                            
		ODB_Detail.setModelcode(CI_Info.ST_ModelCode);	//品类编码                           
		ODB_Detail.setModelName(CI_Info.ST_ModelName);	//品类编码名称                       
		ODB_Detail.setModelUnit(CI_Info.ST_ModelUnit);	//单位                                                                                 
		ODB_Detail.setInvoiceDate(CI_Info.ST_BillDate);//帐期时间                                                    
		ODB_Detail.setQuantity(CI_Info.L_Quantity);	//商品数量                             
		ODB_Detail.setPrice(new Float(CI_Info.F_InPrice.floatValue()));		//商品单价                 
		//ODB_Detail.setProtected(CI_Info.F_Protected);	//价格保护                           
		//ODB_Detail.setValidate(CI_Info.ST_Validate);	//有效日期                           
		//ODB_Detail.setAlreadyIn(CI_Info.F_AlreadyIn;	//已入库数量                         
		ODB_Detail.setArriveTime(CI_Info.ST_BillDate);//应到货时间                         
		ODB_Detail.setModelType(CI_Info.ST_ModelType);//商品类型，一类、二类、三类
		CM_Log("to this 9");
		Vector V_OD = new Vector();
		V_OD.addElement(ODB_Detail);
		OB_Bill.setOrderDetail(V_OD);
		CommOne CO_One = new CommOne();
			//CO_One.setSerialNo(CI_Info. ;		//序列号                                             
		 	CO_One.setModelCode(CI_Info.ST_ModelCode);   	//品类编号                                         
		 	CO_One.setModelName(CI_Info.ST_ModelName);   	//品类名称    #(in object not in database)         
		 	CO_One.setModelUnit(CI_Info.ST_ModelUnit);   	//品类单位                                         
		 	CO_One.setTransSite(CI_Info.ST_Store_ID);   	//营业点仓库编号                                   
		 	CO_One.setInNo(CI_Info.ST_InId);    		//入库单号                                           
		 	//CO_One.setExchangeId(CI_Info.;	//调拨单号                                           
			CO_One.setBatchCode(CI_Info.ST_BatchCode);		//批次码                                             
			CO_One.setBarCode(CI_Info.ST_BarCode); 	  	//外码                                             
		  CO_One.setQty(new Long(1));			    //数量(三码合一数量不一定为 1)                       
			CO_One.setMemo(CI_Info.ST_Remark); 	  	//备注                                                 
			CO_One.setStatue(new Integer(0))	  ;   	//状态：1:在厍，2:....                             
			CO_One.setDesc(CI_Info.ST_Remark);		  	//说明                                               
		  //CO_One.I_Backup;			//是否备机                                             
		  //CO_One.setCount(new Integer(1));			//数量                                                 
		Vector V_COne = new Vector();
		V_COne.addElement(CO_One);
		CM_Log("to this 10");
		
		
		
		InDepotBill IDB_Bill = new InDepotBill();
		
		InDepotBillDetail IDBD_Bill = new InDepotBillDetail();
		IDB_Bill.setInId(CI_Info.ST_InId);	//入库单编号                          
		IDB_Bill.setDepotId(CI_Info.ST_Store_ID);//营业点仓库编号                     
		IDB_Bill.setStorName(CI_Info.ST_Stor_ID_Name); //营业点仓库名称                   
		IDB_Bill.setOrderId(CI_Info.ST_Billid);	//采购单号                          
		IDB_Bill.setInTime(CI_Info.ST_BillDate);	//入库时间                          
		IDB_Bill.setQuantity(CI_Info.L_Quantity);	//商品总数                          
		IDB_Bill.setValid(CI_Info.I_Valid);//是否有效                              
		IDB_Bill.setPayment(CI_Info.F_Payment);	//商品总金额                        
		IDB_Bill.setRemark(CI_Info.ST_Remark);	//备注                              
		//IDB_Bill.setPrinted = CI_Info.I_Printed;	//是否打印                          
		IDB_Bill.setPerson(CI_Info.ST_Maker);	//制单人ID                          
		IDB_Bill.setPersName(CI_Info.ST_Maker); //制单人姓名                       
		IDB_Bill.setArriveTime(CI_Info.ST_BillDate);//到货时间                        
		IDB_Bill.setType(CI_Info.ST_RecType);	//入库类型                            
		IDB_Bill.setDelete(CI_Info.I_Delete);	//删除标志  
		                          
		CM_Log("to this 11");                                               
		IDB_Bill.setSupplyId(CI_Info.ST_SupplyId);	//供应商编号                      
		IDB_Bill.setSupplyName(CI_Info.ST_SupplyName); //供应商名称                     
		IDB_Bill.setModelType(CI_Info.ST_ModelType); //品类 
		CM_Log("to this 12");
		                           
		IDBD_Bill.setBatId(CI_Info.ST_BatId);//批次码                        
		IDBD_Bill.setInId(CI_Info.ST_InId);	//入库单号                     
		IDBD_Bill.setModelCode(CI_Info.ST_ModelCode);	//品类代码                 
		IDBD_Bill.setModelName(CI_Info.ST_ModelName); //品类名称                 
		IDBD_Bill.setModelType(CI_Info.ST_ModelType); //品类                     
		//IDBD_Bill.ST_ValidDate = CI_Info.ST_ValidDate;	//有效期
		CM_Log("to this 13");                   
		IDBD_Bill.setQty(CI_Info.L_Quantity);	//商品数量(计划数量)             
		IDBD_Bill.setInQty(CI_Info.L_Quantity);	//商品数量(实际数量)           
		IDBD_Bill.ST_StoreID = "";                         
		IDBD_Bill.setSinPrice(CI_Info.F_InPrice);	//商品入库单价               
		//IDBD_Bill.ST_AccountDate = CI_Info.ST_AccountDate;	//帐期                   
		//IDBD_Bill.D_SettlePrice = CI_Info.D_SettlePrice;	//结算单价  
		CM_Log("to this 14"); 
		IDBD_Bill.setCommOne(V_COne);//一类商品                                                
		//IDBD_Bill.V_CommThr;//3类商品                                                                                                                     
		IDBD_Bill.setInTime(CI_Info.ST_BillDate);	//入库时间                                                                                                                 
		IDBD_Bill.ST_RecType = CI_Info.ST_RecType; //入库类型                                              
		IDBD_Bill.ST_RecMark = CI_Info.ST_Remark;	//备注                                                                                                                      
		//IDBD_Bill.ST_ModelUnit = CI_Info.ST_ModelUnit;     
		CM_Log("to this 15");
		Vector V_Itmp = new Vector();
		V_Itmp.addElement(IDBD_Bill);    
		IDB_Bill.V_InDepotDetail=V_Itmp; 
		CM_Log("to this 16");                                  
		result = insertAll(data,OB_Bill,IDB_Bill); 
		data.DBClose(); 
		CM_Log("to this 17");                        
		return result;
	}
		
	//Michael
	public ctQryStoreLevel updateNumberCharge(ctQryStoreLevel ctLevel){
		ctQryStoreLevel result = new ctQryStoreLevel();
		result.i_result = CM_OK;
		ResultSet resSet;
		String ST_Sql;
		boolean b_flag=true;
		int newcur = 0;
		
    //Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		CM_Log("to this 1");
		
		System.out.println("in ejbOrderIndepot:..........0"+ctLevel.V_OrderBill.size());
				
		System.out.println("in ejbOrderIndepot Michael Jack-------1");
		CommInfo CI_Info = new CommInfo();
		CI_Info = (CommInfo)ctLevel.V_OrderBill.elementAt(0);
		System.out.println(CM_setSQLString(CI_Info.ST_BarCode));
		System.out.println(CI_Info.F_InPrice);
		System.out.println(CM_setSQLString(CI_Info.ST_Remark));
		//insert into GSM_NO;
		ST_Sql = "UPDATE GSM_NO SET CHOOSE_PRICE = " + CI_Info.F_InPrice 
		      + " WHERE GSM_NO = " + CM_setSQLString(CI_Info.ST_BarCode) ;
		System.out.println("in ejbOrderIndepot Michael Jack-------2");
		if(data.DBExecute(ST_Sql) != CM_OK) {
			result.i_result = CM_ERROR;
		}
		data.DBCommit();
		
		
		data.DBClose(); 
		CM_Log("to this 111");                        
		return result;
	}
	
	//Michael
	public ctQryStoreLevel updateNumberStock(ctQryStoreLevel ctLevel){
		ctQryStoreLevel result = new ctQryStoreLevel();
		result.i_result = CM_OK;
		ResultSet resSet;
		String ST_Sql;
		boolean b_flag=true;
		int newcur = 0;
		int i=0;
		
    //changed by Michael
		
		System.out.println("in ejbOrderIndepot Michael Jack-------1"+ctLevel.V_OrderBill.size());
		//调拨
		String ST_Temp=new String("");
		String ST_Stono				= new String("111");
		String ST_Moveout			= new String("");
		String ST_Movein			= new String("");
		String ST_Userid			= new String("");
		String ST_Trandate		= new String("");
		String ST_Movememo	  = new String("");
		Vector Vector_Detail	= new Vector();
		String ST_Goodno			= new String("");
		String ST_Goodqty			= new String("");
		
		ejbExchangeBean ejbExchangeBean_in = new ejbExchangeBean();
		ctinExchange ctinExchange_Temp =new ctinExchange();
		CommInfo CI_Info1 = new CommInfo();
		CI_Info1 = (CommInfo)ctLevel.V_OrderBill.elementAt(0);
		ST_Moveout = CI_Info1.ST_Store_ID;
		ST_Movein = CI_Info1.ST_SupplyId;
		ST_Userid = CI_Info1.ST_Maker;
		//ST_Trandate = CI_Info1.ST_BillDate;
		SLWFDate SLWFDate_tmp1 = new SLWFDate();
		ST_Trandate = SLWFDate_tmp1.getStrSysDate();
		System.out.println("okok"+ST_Moveout);
		System.out.println("okok"+ST_Movein);
		System.out.println("okok"+ST_Userid);
		System.out.println("okok"+ST_Trandate);
		System.out.println("okok"+ST_Stono);
		//主表
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			//data.DBRollback();
			//data.DBClose();
			return result;
		}
		CM_Log("to this 1");
		ST_Sql="SELECT seq_distribute.NEXTVAL FROM DUAL";
			CM_Log(ST_Sql);
			resSet = data.DBSelect(ST_Sql);
			try{
				if (resSet == null) {
					result.i_result=CM_ERROR;
					result.ST_ErrorMsg=CM_getSysMsg("E51");
					return result;
				}
				while(resSet.next()){
					ST_Stono ="W" + resSet.getString("NEXTVAL");
				}
			}catch(SQLException e){
				data.DBClose();
				result.i_result = CM_ERROR;
				result.ST_ErrorMsg=CM_getSysMsg("E51");
				return result;
			}
		
		ctinExchange_Temp.setBillid(ST_Stono);  //需要添加如何生成
		ctinExchange_Temp.setLocationout(ST_Moveout);
		ctinExchange_Temp.setLocationin(ST_Movein);
		ctinExchange_Temp.setMaker(ST_Userid);
		ctinExchange_Temp.setExchange(ST_Trandate);
		ctinExchange_Temp.setRemark(ST_Movememo);
		ctinExchange_Temp.setTranType("41");		// 调出标志
		//子表
		Vector_Detail = new Vector();
		if (ctLevel.V_OrderBill!=null && ctLevel.V_OrderBill.size()>=1 )
		  for (i=0; i<ctLevel.V_OrderBill.size(); i++) {
		  	CommInfo CI_Info = new CommInfo();
		  	CI_Info = (CommInfo)ctLevel.V_OrderBill.elementAt(i);
				CommOne CommOne_Temp = new CommOne();

				CommOne_Temp.setBarCode(CI_Info.ST_BarCode);
				System.out.println("log for Michael"+CI_Info.ST_BarCode);
				CommOne_Temp.setQty ( new Long(1) );

				Vector_Detail.add((Object)CommOne_Temp);
		  }
		ctinExchange_Temp.setCommOne(Vector_Detail);

///////////////////////////////////////////////////////////////////////////////////////
    System.out.println("in Ejb now.");
    ctQryExchange ctResult_Rst=ejbExchangeBean_in.gsmExchangeAll(ctinExchange_Temp);
///////////////////////////////////////////////////////////////////////////////////////
		if (ctResult_Rst == null){
			result.i_result = CM_ERROR;
			System.out.println("okok");
		}
		else {
			System.out.println("in Ejb Return."+ctResult_Rst.i_result);
			System.out.println("in Ejb Return."+ctResult_Rst.ST_ErrorMsg);
			if(ctResult_Rst.i_result != 0) result.i_result = CM_ERROR;
			else result.i_result = CM_OK;
		}
		CM_Log("to this 111");      
		result.ST_ErrorMsg =  ctResult_Rst.ST_ErrorMsg;                 
		return result;
		
		//changed by Michael
		
	}	
}
