/**

       Class Name      				 :ejbExchangeBean.class<br>
       Parent Class    				 :CMCEjb.class<br>
       Related Class   				 :ctinExchange.class<br>
 															 CMData.class<br>
 															 CommOne.class<br>
 															 CommSet.class<br>
       Description    				 :这是一个商品调拨管理的Bean对象，其中包括商品调拨的几个处理过程<br>
       Methods        				 :ExchangeOut(String ST_TranSiteIn,String ST_TranSiteOut,String ST_InBill) return ctQryExchange.<br>
																insExchange(ctinExchange ctinexchange) return ctQryExchange.<br>
																modExchange(ctinExchange ctinexchange) return ctQryExchange.<br>
																delExchange(Vector V_Id) return ctResult.<br>
																inpExchangeBill(String ST_Id) return ctQryExchange.<br>
																inpExchangeBill1(String ST_Id,String ST_TranSite) return ctQryExchange.<br>
																qryExchange(String ST_QryName,String ST_Logical,String ST_Input) return ctQryExchange.<br>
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
import java.sql.*;
import java.util.*;
import java.lang.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.billdetail.*;


import cm.ebms.cmc.cmcbusobj.commodity.CommOne;
import cm.ebms.cmc.cmcbusobj.Commodity;
import cm.ebms.cmc.cmcbusobj.commodity.CommTwo;
import cm.ebms.cmc.cmcbusobj.commodity.CommThr;
import cm.ebms.cmc.cmcbusobj.commodity.CommService;

import cm.ebms.cmc.cmctransobj.*;
import javax.ejb.*;
import server.cm.ebms.cmc.share.*;
/**

	描述             ejbExchangeBean.class<br>
								 这是一个商品调拨管理的Bean对象，其中包括商品调拨的几个处理过程<br>
	@author         Wang Yue<br>
	@since     		 2001-05-11<br>
	@version        1.0<br>
 */

 public class ejbExchangeBean extends CMCEjb  implements javax.ejb.SessionBean{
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

	public ejbExchangeBean(){
		}

//Error_Code Map Begin
	//This Code is in the DataBase 's table:SysMessage
	final String CM_MSG_DELERROR 			= "ECK07";
	final String CM_MSG_NOTINPUT 			= "ECK08";
	final String CM_MSG_DATACONNECTERROR 	= "F1";
	final String CM_MSG_UPDATEERROR			= "ECK9";
	final String CM_MSG_INSERTERROR			= "ECK10";
	final String CM_MSG_SYSTEMERROR			= "ECK01";
	final String CM_MSG_SELECTERROR			= "ECK02";
	final String CM_MSG_DATANOTFOUND		= "ECK03";
	final String CM_MSG_DATAFOUNDERROR 	= "ECK05";
	final String CM_MSG_DATANOTENOUGH   = "ECK15";
	final String CM_MSG_GOODSNOTENOUGH  = "ECK17";
	final String CM_MSG_BILLDELETEOK    = "ECK19";
	final String CM_MSG_MOVEINERROR     = "ECK20";
  final String CM_MSG_BILLMOVEOK      = "ECK21";
	final String CM_MSG_DETAILEMPTY     = "ECK22";


//Error_Code Map End

  /**
    描述             : ExchangeOut<br>
    				          调拨单调出--取调出调入营业点<br>
		@param						String(调出交易点编号)<br>
											ST_TranSiteIn
		@param		        String(调入交易点编号)<br>
											ST_TranSiteOut<br>
	  @return           String ST_TranSiteIn(调出交易点名称)，String ST_TranSiteOut(调入交易点名称)<br>
	  @author           Wang Yue<br>
	  @since            2001-4-18 17:30
    */
	public ctQryExchange ExchangeOut(String ST_TranSiteIn,String ST_TranSiteOut,String ST_InBill){
         ctQryExchange result = new ctQryExchange();
         result.i_result = CM_OK;

        //Connect the Data Pool
        CMData data = new CMData();
        result.i_result = data.DBConnect();
		    if(result.i_result != CM_OK){
		    	result.i_result = CM_IDEMPTY;
			    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			    data.DBRollback();
			    data.DBClose();
			    return result;
		    }
        CM_Log("Connect OK");
        //Make SQL String
        String ST_thisdate;
        String ST_this_date;
        String ST_Sql="SELECT to_char(sysdate,'yyyymmdd') thisdate,to_char(sysdate,'yyyy-mm-dd') this_date  from dual";
	    	ResultSet   resSet;

	    	try{
		    	resSet = data.DBSelect(ST_Sql);
		    	if(resSet==null)
		    	{
		    		result.i_result = CM_SELECTERROR;
		    		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
		    		return result;
		    	}
		    	if(!resSet.next()){
		    		result.i_result = CM_SELECTERROR;
		    		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
		    		return result;
		    	}
					ST_thisdate 	= resSet.getString("thisdate");
					ST_this_date 	= resSet.getString("this_date");

				}
				catch (SQLException e)
				{
					CM_Log("SQLException:" +e);
					result.i_result = CM_SELECTERROR;
					result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
					return result;
				}
        //单号
        result.ST_InBill = ST_TranSiteOut +ST_thisdate + ST_InBill;
        result.ST_this_date = ST_this_date;
        CM_Log("Bill:" + result.ST_InBill);

        ExchangeBill exchangebill = new ExchangeBill();
        exchangebill.setBillid(result.ST_InBill);
        result.i_result = exchangebill.ChkBillId(data);

		    if(result.i_result != CM_OK){
		    	result.i_result = CM_DATANOTFOUND;
			    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATAFOUNDERROR);
			    data.DBRollback();
			    data.DBClose();
			    return result;
		    }


        //transitein
        TransSite transite = new TransSite();

        result.i_result = transite.GetDetailW(data,ST_TranSiteIn);
		    if(result.i_result != CM_OK){
		    	result.i_result = CM_DATANOTFOUND;
			    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
			    data.DBRollback();
			    data.DBClose();
			    return result;
		    }

        result.ST_TranSiteIn  = transite.getName();
        CM_Log("ST_TranSiteIn:"+result.ST_TranSiteIn);
        //transiteout
        transite = new TransSite();

        result.i_result = transite.GetDetailW(data,ST_TranSiteOut);
		    if(result.i_result != CM_OK){
		    	result.i_result = CM_DATANOTFOUND;
			    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
			    data.DBRollback();
			    data.DBClose();
			    return result;
		    }
		    result.ST_TranSiteOut = transite.getName();
        CM_Log("ST_TranSiteIn:"+result.ST_TranSiteOut);
        if(result.i_result != CM_OK ){
        	result.i_result = CM_DATANOTFOUND;
			    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
			    data.DBRollback();
			    data.DBClose();
			  return result;
		    }
		data.DBClose();
		return result;
	}

  /**
    描述             : insExchange<br>
    				          调拨单调出--提交<br>
    				          调拨单确认<br>
    @param            ctinExchange(调拨数据传输通道对象，用于与前台程序传输数据)
                      ctinexchange
                      交易类型调出---CM_TRANTYPE_MOVEIN----"41"
                      调入确认---CM_ST_MOVESURE--------"42"
	  @return           exchangebill(调拨单对象)<br>
	  @author           Wang Yue<br>
	  @since            2001-4-18 17:30
    */

	public ctQryExchange insExchange(ctinExchange ctinexchange){
		ctQryExchange result = new ctQryExchange();
		result.i_result = CM_OK;

    //Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.i_result = CM_IDEMPTY;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		CM_Log("Connect the Data Pool:ok");
		//Begin Trans
		String ID;
		String ST_TranSiteBegin;
		String ST_TranSiteEnd;
    String ST_TranType ;
		Long   L_Qty;
  	String ST_BarCode;
	  String ST_GoodsFirstCode;
		String ST_ModelCode;
		String ST_ModelName;
		String ST_ModelUnit;
		String ST_BatchID;
		////////////////////////////////////////
		String ST_thisdate;
    String ST_this_date;
    String ST_Sql="SELECT to_char(sysdate,'yyyymmdd') thisdate,to_char(sysdate,'yyyy-mm-dd') this_date  from dual";
  	ResultSet   resSet;

  	try{
    	resSet = data.DBSelect(ST_Sql);
    	if(resSet==null)
    	{
    		result.i_result = CM_SELECTERROR;
    		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
    		return result;
    	}
    	if(!resSet.next()){
    		result.i_result = CM_SELECTERROR;
    		result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
    		return result;
    	}
			ST_thisdate 	= resSet.getString("thisdate");
			ST_this_date 	= resSet.getString("this_date");

		}
		catch (SQLException e)
		{
			CM_Log("SQLException:" +e);
			result.i_result = CM_SELECTERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
			return result;
		}
		///////////////////////////////////////add by Larry.Qin in 2001-07-31

		Vector V_ExchangeDetail=new Vector();
		Vector V_outEDetail=new Vector();

    ST_TranType = ctinexchange.getTranType();

		ID = ctinexchange.getBillid();
		ST_TranSiteEnd=ctinexchange.getLocationin();
		ST_TranSiteBegin=ctinexchange.getLocationout();

		//主
		ExchangeBill exchangebill = new ExchangeBill();
		exchangebill.setBillid(ID);
		exchangebill.setDelete(new Integer(CM_UNDELETED));

  	if (CM_ST_MOVESURE==ST_TranType)
		{
		    exchangebill.setEnterMaker(ctinexchange.getMaker());
		    CM_Log("EnterMaker:"+ctinexchange.getMaker());
		}

  	if (CM_ST_MOVESURE==ST_TranType)
  	{
  		 result.i_result = exchangebill.getSelfDetail(data);
			 if(result.i_result != CM_OK){
			 	  result.i_result = CM_ERROR;
					result.ST_ErrorMsg = CM_getSysMsg("ECK02");
					data.DBRollback();
					data.DBClose();
					return result;
			 }
			 ST_TranSiteEnd=exchangebill.getLocationin();
			 CM_Log("ST_TranSiteBegin:"+ST_TranSiteBegin);
			 ST_TranSiteBegin=exchangebill.getLocationout();

  	   exchangebill.setFlag(new Integer(CM_MOVE_OK));
  	   exchangebill.setConfirmDate(ST_this_date);
			 result.i_result = exchangebill.Update(data);
			 if(result.i_result != CM_OK){
			 	  result.i_result = CM_ERROR;
					result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_MOVEINERROR);
					data.DBRollback();
					data.DBClose();
					return result;
			 }
			 CM_Log("exchangebill.Update");
  	}

  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
		{
				exchangebill.setLocationin(ST_TranSiteEnd);
				exchangebill.setLocationout(ST_TranSiteBegin);
				exchangebill.setExchange(ctinexchange.getExchange());
				exchangebill.setRemark(ctinexchange.getRemark());
				exchangebill.setMaker(ctinexchange.getMaker());

			  exchangebill.setFlag(new Integer(CM_MOVE_ROAD));
				result.i_result = exchangebill.Insert(data);
				if(result.i_result != CM_OK){
					result.i_result = CM_DBERROR;
					result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
					CM_Log("exchangebill.Insert:Error");
					data.DBRollback();
					data.DBClose();
					return result;
				}
				CM_Log("exchangebill.Insert:OK");
		}


		Vector V_CommOne = new Vector();
		V_CommOne = ctinexchange.getCommOne();
		if (V_CommOne == null){
			result.i_result = CM_DATANOTFOUND;
		  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		  data.DBRollback();
		  data.DBClose();
		  return result;
		}

		long l_total;

		l_total = 0;
/*
  	if (CM_ST_MOVESURE==ST_TranType)
		{
				result.i_result = exchangebill.CompareTotal(data,ID,new Long(V_CommOne.size()));
				if(result.i_result != CM_OK){
						result.i_result = CM_DBERROR;
						result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_GOODSNOTENOUGH);
						CM_Log("CompareTotal:Error");
						data.DBRollback();
						data.DBClose();
						return result;
				}
	  }
*/
		CM_Log("V_CommOne Size:"+V_CommOne.size());
		CommSet commset = new CommSet();
		commset.VCommOne = new Vector();
		commset.VCommTwo = new Vector();
		commset.VCommThr = new Vector();
		commset.VGoodsFirst = new Vector();
		CommSet incommset = new CommSet();
		incommset.VCommOne = new Vector();
		incommset.VCommTwo = new Vector();
		incommset.VCommThr = new Vector();
		incommset.VGoodsFirst = new Vector();

		ExchangeBillDetail E_Detail=new ExchangeBillDetail();
    for (int i=0;i<V_CommOne.size(); i++)
		{
		   CommOne comm1=new CommOne();
		   comm1 = (CommOne)V_CommOne.elementAt(i);
		   ST_BarCode = comm1.getBarCode();
		   L_Qty = comm1.getQty();
		   l_total = l_total + L_Qty.longValue();
		   //AddinByBarCode(CMData data,String ST_BarCode,int i_Count)
		   CM_Log("AddinByBarCode:ST_BarCode:"+i+"-"+ST_BarCode+"L_Qty:"+L_Qty.intValue());
		   result.i_result = commset.AddinByBarCode(data,ST_BarCode,L_Qty.intValue());
		   result.i_result = incommset.AddinByBarCode(data,ST_BarCode,L_Qty.intValue());

			 if(result.i_result != CM_OK){
			  	result.i_result = CM_DBERROR;
				  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				  data.DBRollback();
				  data.DBClose();
				  return result;
			 }
		}

  	if (CM_ST_MOVESURE==ST_TranType)
		{
				result.i_result = exchangebill.CompareTotal(data,ID,new Long(l_total));
				if(result.i_result != CM_OK){
						result.i_result = CM_DBERROR;
						result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_GOODSNOTENOUGH);
						CM_Log("CompareTotal:Error");
						data.DBRollback();
						data.DBClose();
						return result;
				}
	  }

	  int n=0;
	  /*
	  result.i_result = commset.sortVCommOne();
	  CM_Log("sortVCommOne");
	  if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
		   data.DBRollback();
		   data.DBClose();
	  }
	  */

		CM_Log("Bean VCommOne Size:"+commset.VCommOne.size());
    //对CommOne处理
    Vector V_CommOneModel = new Vector();
		if (commset.VCommOne.size()!=CM_OK){
			  V_CommOneModel = commset.getVCommOneSort(commset.VCommOne);
			  CM_Log("Bean getVCommOneSort");
			  if(V_CommOneModel == null){
			  	 result.i_result = CM_DATANOTFOUND;
				   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
				   data.DBRollback();
				   data.DBClose();
				   return result;
			  }
	  }
	  CM_Log("Bean V_CommOneModel.size:"+V_CommOneModel.size());

	  Vector V_CommOneDetail = new Vector();
	  for (int i=0;i<V_CommOneModel.size(); i++)
	  {
	  	n = n +1;
	  	E_Detail=new ExchangeBillDetail();
	  	V_ExchangeDetail = new Vector();
	  	int i_qty = 0;
	  	CM_Log("Bean CommOne:111111111111111111111111111111111");

	  	CommOne comm1 = new CommOne();
	  	comm1 = (CommOne)V_CommOneModel.elementAt(i);
	  	ST_ModelCode = (String)(comm1.getModelCode());
	  	L_Qty = (Long)(comm1.getQty());
	  	E_Detail.setModelCode(ST_ModelCode);
	  	E_Detail.setBarCode(ST_ModelCode);
	  	E_Detail.setQty(L_Qty);
	  	E_Detail.setID(ID);
	  	E_Detail.setSerial(Integer.toString(n));
      E_Detail.setLocationin(ST_TranSiteEnd);
      E_Detail.setBarCode(ST_ModelCode);
      ModelCode modelcode = new ModelCode();
	  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
	    	 result.i_result = CM_DATANOTFOUND;
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     CM_Log("ModelCode not found");
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }
      ST_ModelName = modelcode.getName();
      ST_ModelUnit = modelcode.getUnit();
	  	E_Detail.setModelName(ST_ModelName);
	  	E_Detail.setUnit(ST_ModelUnit);

	    //E_Detail.setBarCode(ST_BarCode);
	    //处理BarCode
	    CM_Log("Bean getVCommOne");
	    commset.VGoodsFirst = new Vector();
	    result.i_result = commset.getVCommOne(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }
	    Vector V_GoodsFirst = new Vector();
	    V_GoodsFirst = commset.getGoodsFirst();
	    CM_Log("Bean V_GoodsFirst:"+V_GoodsFirst.size());
	    for (int j=0;j<V_GoodsFirst.size();j++)
	    {
	    	 ST_BarCode = (String)V_GoodsFirst.elementAt(j);
	    	 CommOne comm11 = new CommOne();
	    	 comm11.setBarCode(ST_BarCode);
	    	 comm11.setModelCode(ST_ModelCode);
	    	 comm11.setModelName(ST_ModelName);
	    	 comm11.setModelUnit(ST_ModelUnit);
	    	 CM_Log("V_GoodsFirst for j="+j+"BarCode:"+ST_BarCode);
	    	 V_CommOneDetail.addElement(comm11);


		  	 if (CM_ST_MOVESURE==ST_TranType)
			   {
			  	//CompareDetail(CMData data,String ST_ID,String ST_ModelCode,String ST_BatchCode,Long L_inQty,String ST_ModelType)
			  	   CM_Log("CompareDetail:Begin");
			  	   result.i_result = exchangebill.CompareDetail(data,ID,ST_ModelCode,ST_BarCode,new Long(0),CM_ST_COMTYPE1);
					   if(result.i_result != CM_OK){
					   	  result.i_result = CM_DATANOTFOUND;
						    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_GOODSNOTENOUGH);
						    CM_Log("调入商品数量不符！");
						    data.DBRollback();
						    data.DBClose();
						    return result;
					   }
		     }
	    }
 	  	E_Detail.V_CommoditySet = new Vector();
	    E_Detail.setCommoditySet(V_GoodsFirst);
	  	V_ExchangeDetail.addElement(E_Detail);
	  	V_outEDetail.addElement(E_Detail);
	  	exchangebill.setExchangeDetail(V_ExchangeDetail);
/*test
	    Vector V_ls = new Vector();
	    V_ls = E_Detail.getCommoditySet();
	    CM_Log("v:"+V_ls.size());
*/
	  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
			{
				 	result.i_result = E_Detail.Insert(data,new Integer(n));
			    if(result.i_result != CM_OK){
			    	 result.i_result = CM_DBERROR;
				     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				     CM_Log("E_Detail.Insert:Error");
				     data.DBRollback();
				     data.DBClose();
				     return result;
			    }
			}

	  }
	  CM_Log("VCommTwo Size:"+commset.VCommTwo.size());
	  Vector V_inCommTwo = new Vector();
	  if(commset.VCommTwo.size() == CM_OK){
       result.i_result = CM_OK;
		}
    else{
			  V_inCommTwo = commset.getVCommTwoSort();
	  }

	  for (int i=0;i<V_inCommTwo.size(); i++)
	  {
	  	CM_Log("CommTwo:22222222222222222222222222222222222");
	  	n = n +1;
	  	V_ExchangeDetail = new Vector();
	  	E_Detail.V_CommoditySet = new Vector();
	  	E_Detail=new ExchangeBillDetail();
	  	CommTwo comm2 = new CommTwo();
	  	comm2 = (CommTwo)V_inCommTwo.elementAt(i);
	  	ST_ModelCode = (String)(comm2.getModelCode());
	  	ST_BatchID = (String)(comm2.getBatchID());
      L_Qty = (Long)(comm2.getQty());
      CM_Log("Comm2 Qty="+comm2.getQty());
      ModelCode modelcode = new ModelCode();



	  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
	    	 result.i_result = CM_DATANOTFOUND;
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     CM_Log(data.getDBError());
		     CM_Log("ModelCode not found");
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }

      ST_ModelName = modelcode.getName();
      ST_ModelUnit = modelcode.getUnit();
      CM_Log(ST_ModelName +"-"+ ST_ModelUnit);

	  	E_Detail.setID(ID);
	    E_Detail.setSerial(Integer.toString(n));
	  	E_Detail.setModelCode(ST_ModelCode);
	  	E_Detail.setModelName(ST_ModelName);
	  	E_Detail.setUnit(ST_ModelUnit);
	  	E_Detail.setBatid(ST_BatchID);
	  	E_Detail.setBarCode(ST_BatchID);
	  	E_Detail.setQty(L_Qty);
	    E_Detail.setLocationin(ST_TranSiteEnd);

	  	V_ExchangeDetail.addElement(E_Detail);
	  	V_outEDetail.addElement(E_Detail);
	  	exchangebill.setExchangeDetail(V_ExchangeDetail);
	  	if (CM_ST_MOVESURE==ST_TranType)
	  	{
	  	//CompareDetail(CMData data,String ST_ID,String ST_ModelCode,String ST_BatchCode,Long L_inQty,String ST_ModelType)
	  	//   result.i_result = exchangebill.CompareDetail(data,ID,ST_ModelCode,ST_BatchID,new Long(comm2.getCount()),CM_ST_COMTYPE2);
	  	   result.i_result = exchangebill.CompareDetail(data,ID,ST_ModelCode,ST_BatchID,L_Qty,CM_ST_COMTYPE2);
			   if(result.i_result != CM_OK){
				    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTENOUGH);
				    data.DBRollback();
				    data.DBClose();
				    return result;
			   }
      }
	  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
	  	{
	  		  CM_Log("CommTwo:Insert");
			  	result.i_result = E_Detail.Insert(data,new Integer(n));
			    if(result.i_result != CM_OK){
				     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				     data.DBRollback();
				     data.DBClose();
				     return result;
			    }
	    }
	  }

	  CM_Log("VCommThr Size:"+commset.VCommThr.size());
	  Vector V_inCommThr = new Vector();
	  if(commset.VCommThr.size() == CM_OK){
       result.i_result = CM_OK;
		}
    else{
			  V_inCommThr = commset.getVCommThrSort();
	  }
	  for (int i=0;i<V_inCommThr.size(); i++)
	  {
	  	CM_Log("CommThr:33333333333333333333333333333");
	  	V_ExchangeDetail = new Vector();
	  	E_Detail.V_CommoditySet = new Vector();
	  	E_Detail=new ExchangeBillDetail();
	  	n = n +1;
	  	CommThr comm3 = new CommThr();
	  	comm3 = (CommThr)V_inCommThr.elementAt(i);
	  	ST_ModelCode = (String)(comm3.getModelCode());
	  	ST_BarCode = (String)(comm3.getBarCode());
      L_Qty = (Long)(comm3.getQty());



      ModelCode modelcode = new ModelCode();
	  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     CM_Log("ModelCode not found");
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }
      ST_ModelName = modelcode.getName();
      ST_ModelUnit = modelcode.getUnit();

	  	E_Detail.setID(ID);
	    E_Detail.setSerial(Integer.toString(n));
	  	E_Detail.setModelCode(ST_ModelCode);
	  	E_Detail.setModelName(ST_ModelName);
	  	E_Detail.setUnit(ST_ModelUnit);
      E_Detail.setBarCode(ST_BarCode);
	  	E_Detail.setQty(L_Qty);
	    E_Detail.setLocationin(ST_TranSiteEnd);
	  	V_ExchangeDetail.addElement(E_Detail);
	  	V_outEDetail.addElement(E_Detail);
	  	exchangebill.setExchangeDetail(V_ExchangeDetail);

	  	if (CM_ST_MOVESURE==ST_TranType)
	  	{
	  	//CompareDetail(CMData data,String ST_ID,String ST_ModelCode,String ST_BatchCode,Long L_inQty,String ST_ModelType)
	  	   result.i_result = exchangebill.CompareDetail(data,ID,ST_ModelCode,"",L_Qty,CM_ST_COMTYPE3);
			   if(result.i_result != CM_OK){
				    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTENOUGH);
				    data.DBRollback();
				    data.DBClose();
				    return result;
			   }
      }

	  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
	  	{
			  	result.i_result = E_Detail.Insert(data,new Integer(n));
			    if(result.i_result != CM_OK){
				     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				     data.DBRollback();
				     data.DBClose();
				     return result;
			    }
			}
	  }

    //E_Detail.setCommOne(V_CommOneDetail);
    //exchangebill.setCommOneDisp(V_CommOneDetail);
    //setCommOneDisp
    //test
    /*
	    Vector V_ls = new Vector();
	    V_ls = E_Detail.getCommOne();
	    CM_Log("v:"+V_ls.size());
    */

    result.exchangebill = exchangebill;
    result.exchangebill.setExchangeDetail(V_outEDetail);
    if (result.exchangebill.getExchangeDetail()==null){
		   data.DBRollback();
		   data.DBClose();
		   return result;
    }
    //调库存
    //数据,交易类型,商品集，单号，交易点,目的交易点

    StoreLevel storelevel = new StoreLevel();
    //ST_TranType = CM_ST_MOVEOUT;
    String ST_BillId = "";

    ST_BillId = ID;

    result.i_result = storelevel.CtrlFromCommset(data,ST_TranType,incommset,ST_BillId,ST_TranSiteBegin,ST_TranSiteEnd);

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

//Test
/*
    result.i_result = exchangebill.getExchangeDetail(data);
    if(result.i_result != CM_OK){
	   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
	   data.DBRollback();
	   data.DBClose();
    }
 */

		data.DBCommit();
		CM_Log("DBCommit:OK");

		data.DBClose();
		return result;
	}

  /**
    描述             : modExchange<br>
    				          调拨单调出修改---提交<br>
    				          调拨单确认<br>
    @param            ctinExchange(调拨数据传输通道对象，用于与前台程序传输数据)<br>
                      ctinexchange <br>
                      交易类型调出---CM_TRANTYPE_MOVEIN----"41"<br>
	  @return           exchangebill(调拨单对象)<br>
	  @author           Wang Yue<br>
	  @since            2001-4-18 17:30
    */

	public ctQryExchange modExchange(ctinExchange ctinexchange){
		ctQryExchange result = new ctQryExchange();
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
		CM_Log("Connect the Data Pool:ok");

		//Begin Trans	DEL
		ExchangeBill exchangebill = new ExchangeBill();
		ExchangeBillDetail E_Detail=new ExchangeBillDetail();

		String ST_Id;
   	String ST_ModelCode;
   	String ST_BatchCode;
   	String ST_GoodsNo=null;
   	String ST_TranSiteOut;
   	String ST_TranSite;
   	Long L_Qty;
   	String ST_TranType;
		Vector V_Detail = new Vector();

		ST_Id = ctinexchange.getBillid();
		CM_Log("BillId:"+ST_Id);
		E_Detail = new ExchangeBillDetail();
		result.i_result = E_Detail.getAllDetail(data,ST_Id);
    if(result.i_result != CM_OK){
			  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
			  CM_Log("getAllDetail:Error");
			  data.DBRollback();
			  data.DBClose();
			  return result;
    }
    CM_Log("getAllDetail:Ok");
    exchangebill.setBillid(ST_Id);
    result.i_result = exchangebill.getSelfDetail(data);
    if(result.i_result != CM_OK){
			  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
			  CM_Log("getSelfDetail:Error");
			  data.DBRollback();
			  data.DBClose();
			  return result;
    }
    Integer I_Delete;
		Integer I_Flag;
		I_Delete = exchangebill.getDelete();
		I_Delete = (I_Delete != null) ? I_Delete : null;
		I_Flag = exchangebill.getFlag();
		I_Flag = (I_Flag != null) ? I_Flag : null;
		CM_Log("CM_DELETED:"+I_Delete.intValue());
		if (I_Delete.intValue()==CM_DELETED)
		{
			 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_BILLDELETEOK);
			 return result;
		}
		CM_Log("CM_MOVE_OK:"+I_Flag.intValue()+"=="+CM_MOVE_OK);
		if (I_Flag.intValue()==CM_MOVE_OK)
		{
			 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_BILLMOVEOK);
			 return result;
		}

    V_Detail = exchangebill.getExchangeDetail();
    for (int j=0;j<V_Detail.size();j++) {
    	  E_Detail = new ExchangeBillDetail();
    	  E_Detail = (ExchangeBillDetail)V_Detail.elementAt(j);
	      ST_ModelCode = (String)E_Detail.getModelCode();
	      ST_BatchCode = (String)E_Detail.getBatid();
	      //ST_GoodsNo = (String)E_Detail.getGoodsn();
	      ST_TranSite = (String)exchangebill.getLocationin();
	      ST_TranSiteOut = (String)exchangebill.getLocationout();
	      L_Qty = (Long)E_Detail.getQty();
	      if (L_Qty == null)
	      {
	      	 L_Qty = new Long(0);
	      }

	      //调库存
	      StoreLevel storelevel = new StoreLevel();
      	storelevel = new StoreLevel();
      	storelevel.setBillId(exchangebill.getBillid());
        storelevel.setModelCode(ST_ModelCode);
        storelevel.setBatchCode(ST_BatchCode);
        //storelevel.setGoodsNO(E_Detail.getCommCode());
        storelevel.setTranSite(ST_TranSite);
        storelevel.settoTranSite(ST_TranSiteOut);
        storelevel.setQty(L_Qty);
        ST_TranType = CM_ST_MOVEOUTCANCEL;

   		  result.i_result = storelevel.StoreLevelCtrl(data,ST_TranType);
		    if(result.i_result != CM_OK){
			     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
			     data.DBClose();
			     return result;
		    }
    }
		exchangebill.setBillid(ST_Id);
		exchangebill.setDelete(new Integer(CM_UNDELETED));
		result.i_result = exchangebill.Delete(data);
    if(result.i_result != CM_OK){
			  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DELERROR);
			  data.DBRollback();
			  data.DBClose();
			  return result;
    }

		//Begin Trans	ADD
		String ID;
		String ST_TranSiteBegin;
		String ST_TranSiteEnd;
  	String ST_BarCode;
	  String ST_GoodsFirstCode;
		//String ST_ModelCode;
		String ST_ModelName;
		String ST_ModelUnit;
		String ST_BatchID;
		Vector V_ExchangeDetail=new Vector();
		//Begin Trans
    ST_TranType = ctinexchange.getTranType();

		ID = ctinexchange.getBillid();
		ST_TranSiteBegin=ctinexchange.getLocationout();
		ST_TranSiteEnd=ctinexchange.getLocationin();

//		ExchangeBill exchangebill = new ExchangeBill();
		exchangebill.setBillid(ID);
		exchangebill.setDelete(new Integer(CM_UNDELETED));
  	if (CM_ST_MOVESURE==ST_TranType)
  	{
  	   exchangebill.setFlag(new Integer(CM_MOVE_OK));
			 result.i_result = exchangebill.Update(data);
			 if(result.i_result != CM_OK){
					result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_MOVEINERROR);
					data.DBRollback();
					data.DBClose();
					return result;
			 }
			 CM_Log("exchangebill.Update");
  	}

  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
		{
				exchangebill.setLocationin(ST_TranSiteEnd);
				exchangebill.setLocationout(ST_TranSiteBegin);
				exchangebill.setExchange(ctinexchange.getExchange());
				exchangebill.setRemark(ctinexchange.getRemark());
				exchangebill.setMaker(ctinexchange.getMaker());
        CM_Log("getRemark:"+ctinexchange.getRemark());
			  exchangebill.setFlag(new Integer(CM_MOVE_ROAD));
				//result.i_result = exchangebill.Insert(data);
				result.i_result = exchangebill.UpdateSelf(data);
				if(result.i_result != CM_OK){
					result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
					CM_Log("exchangebill.Insert:Error");
					data.DBRollback();
					data.DBClose();
				}
				CM_Log("exchangebill.Insert:OK");
		}


		Vector V_CommOne = new Vector();
		V_CommOne = ctinexchange.getCommOne();
		if (V_CommOne == null){
		  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		  data.DBRollback();
		  data.DBClose();
		  return result;
		}
		CM_Log("V_CommOne Size:"+V_CommOne.size());
		CommSet commset = new CommSet();
		CommSet incommset = new CommSet();
		commset.VCommOne = new Vector();
		commset.VCommTwo = new Vector();
		commset.VCommThr = new Vector();

//		ExchangeBillDetail E_Detail=new ExchangeBillDetail();

    for (int i=0;i<V_CommOne.size(); i++)
		{
		   CommOne comm1=new CommOne();
		   comm1 = (CommOne)V_CommOne.elementAt(i);
		   ST_BarCode = comm1.getBarCode();
		   L_Qty = comm1.getQty();
		   //AddinByBarCode(CMData data,String ST_BarCode,int i_Count)
		   CM_Log("AddinByBarCode:ST_BarCode:"+i+"-"+ST_BarCode+"L_Qty:"+L_Qty.intValue());
		   result.i_result = commset.AddinByBarCode(data,ST_BarCode,L_Qty.intValue());
			 if(result.i_result != CM_OK){
				  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				  data.DBRollback();
				  data.DBClose();
				  return result;
			 }
		}
		incommset = commset;
	  //取model_code,batchcode,qty

	  int n=0;
	  /*
	  result.i_result = commset.sortVCommOne();
	  CM_Log("sortVCommOne");
	  if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
		   data.DBRollback();
		   data.DBClose();
	  }
	  */
		//CM_Log("VCommOne Size:"+commset.VCommOne.size());
    //对CommOne处理
    Vector V_CommOneModel = new Vector();
	  V_CommOneModel = commset.getVCommOneSort(commset.VCommOne);
	  CM_Log("getVCommOneSort");
	  if(V_CommOneModel == null){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		   data.DBRollback();
		   data.DBClose();
		   return result;
	  }
	  CM_Log("V_CommOneModel.size:"+V_CommOneModel.size());

	  Vector V_CommOneDetail = new Vector();
	  for (int i=0;i<V_CommOneModel.size(); i++)
	  {
	  	n = n +1;
	  	E_Detail=new ExchangeBillDetail();
	  	V_ExchangeDetail = new Vector();
	  	int i_qty = 0;
	  	CM_Log("CommOne:111111111111111111111111111111111");

	  	CommOne comm1 = new CommOne();
	  	comm1 = (CommOne)V_CommOneModel.elementAt(i);
	  	ST_ModelCode = (String)(comm1.getModelCode());
	  	L_Qty = (Long)(comm1.getQty());
	  	E_Detail.setModelCode(ST_ModelCode);
	  	E_Detail.setQty(L_Qty);
	  	E_Detail.setID(ID);
	  	E_Detail.setSerial(Integer.toString(n));
      E_Detail.setLocationin(ST_TranSiteEnd);

      ModelCode modelcode = new ModelCode();
	  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     CM_Log("ModelCode not found");
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }
      ST_ModelName = modelcode.getName();
      ST_ModelUnit = modelcode.getUnit();
	  	E_Detail.setModelName(ST_ModelName);
	  	E_Detail.setUnit(ST_ModelUnit);

	    //E_Detail.setBarCode(ST_BarCode);
	    //处理BarCode
	    CM_Log("getVCommOne");
	    result.i_result = commset.getVCommOne(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }
	    Vector V_GoodsFirst = new Vector();

	    V_GoodsFirst = commset.getGoodsFirst();
	    for (int j=0;j<V_GoodsFirst.size();j++)
	    {
	    	 CM_Log("V_GoodsFirst for j="+j);
	    	 CommOne comm11 = new CommOne();
	    	 ST_BarCode = (String)V_GoodsFirst.elementAt(i);
	    	 comm11.setBarCode(ST_BarCode);
	    	 comm11.setModelCode(ST_ModelCode);
	    	 comm11.setModelName(ST_ModelName);
	    	 comm11.setModelUnit(ST_ModelUnit);
	    	 V_CommOneDetail.addElement(comm11);
		  	 if (CM_ST_MOVESURE==ST_TranType)
			   {
			  	//CompareDetail(CMData data,String ST_ID,String ST_ModelCode,String ST_BatchCode,Long L_inQty,String ST_ModelType)
			  	   CM_Log("CompareDetail:Begin");
			  	   result.i_result = exchangebill.CompareDetail(data,ID,ST_ModelCode,ST_BarCode,new Long(0),CM_ST_COMTYPE1);
					   if(result.i_result != CM_OK){
						    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_GOODSNOTENOUGH);
						    CM_Log("调入商品数量不符！");
						    data.DBRollback();
						    data.DBClose();
						    return result;
					   }
		     }
	    }
 	  	E_Detail.V_CommoditySet = new Vector();
	    E_Detail.setCommoditySet(V_GoodsFirst);
	  	V_ExchangeDetail.addElement(E_Detail);
	  	exchangebill.setExchangeDetail(V_ExchangeDetail);
/*test
	    Vector V_ls = new Vector();
	    V_ls = E_Detail.getCommoditySet();
	    CM_Log("v:"+V_ls.size());
*/
	  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
			{
				 	result.i_result = E_Detail.Insert(data,new Integer(n));
			    if(result.i_result != CM_OK){
				     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				     CM_Log("E_Detail.Insert:Error");
				     data.DBRollback();
				     data.DBClose();
				     return result;
			    }
			}

	  }
	  CM_Log("VCommTwo Size:"+commset.VCommTwo.size()+"------"+data.getDBError());
	  for (int i=0;i<commset.VCommTwo.size(); i++)
	  {
	  	CM_Log("CommTwo:22222222222222222222222222222222222");
	  	n = n +1;
	  	V_ExchangeDetail = new Vector();
	  	E_Detail.V_CommoditySet = new Vector();
	  	E_Detail=new ExchangeBillDetail();
	  	CommTwo comm2 = new CommTwo();
	  	comm2 = (CommTwo)commset.VCommTwo.elementAt(i);
	  	ST_ModelCode = (String)(comm2.getModelCode());
	  	ST_BatchID = (String)(comm2.getBatchID());

      ModelCode modelcode = new ModelCode();

	  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     CM_Log(data.getDBError());
		     CM_Log("ModelCode not found");
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }

      ST_ModelName = modelcode.getName();
      ST_ModelUnit = modelcode.getUnit();
      CM_Log(ST_ModelName +"-"+ ST_ModelUnit);

	  	E_Detail.setID(ID);
	    E_Detail.setSerial(Integer.toString(n));
	  	E_Detail.setModelCode(ST_ModelCode);
	  	E_Detail.setModelName(ST_ModelName);
	  	E_Detail.setUnit(ST_ModelUnit);
	  	E_Detail.setBatid(ST_BatchID);
	  	E_Detail.setBarCode(ST_BatchID);
	  	E_Detail.setQty(new Long(comm2.getCount()));
	    E_Detail.setLocationin(ST_TranSiteEnd);

	  	V_ExchangeDetail.addElement(E_Detail);
	  	exchangebill.setExchangeDetail(V_ExchangeDetail);
	  	if (CM_ST_MOVESURE==ST_TranType)
	  	{
	  	//CompareDetail(CMData data,String ST_ID,String ST_ModelCode,String ST_BatchCode,Long L_inQty,String ST_ModelType)
	  	   result.i_result = exchangebill.CompareDetail(data,ID,ST_ModelCode,ST_BatchID,new Long(comm2.getCount()),CM_ST_COMTYPE2);
			   if(result.i_result != CM_OK){
				    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTENOUGH);
				    data.DBRollback();
				    data.DBClose();
				    return result;
			   }
      }
	  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
	  	{
	  		  CM_Log("CommTwo:Insert");
			  	result.i_result = E_Detail.Insert(data,new Integer(n));
			    if(result.i_result != CM_OK){
				     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				     data.DBRollback();
				     data.DBClose();
				     return result;
			    }
	    }
	  }
	  CM_Log("VCommThr Size:"+commset.VCommThr.size());
	  for (int i=0;i<commset.VCommThr.size(); i++)
	  {
	  	CM_Log("CommThr:33333333333333333333333333333");
	  	V_ExchangeDetail = new Vector();
	  	E_Detail.V_CommoditySet = new Vector();
	  	E_Detail=new ExchangeBillDetail();
	  	n = n +1;
	  	CommThr comm3 = new CommThr();
	  	comm3 = (CommThr)commset.VCommThr.elementAt(i);
	  	ST_ModelCode = (String)(comm3.getModelCode());
	  	ST_BarCode = (String)(comm3.getBarCode());

      ModelCode modelcode = new ModelCode();
	  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     CM_Log("ModelCode not found");
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }
      ST_ModelName = modelcode.getName();
      ST_ModelUnit = modelcode.getUnit();

	  	E_Detail.setID(ID);
	    E_Detail.setSerial(Integer.toString(n));
	  	E_Detail.setModelCode(ST_ModelCode);
	  	E_Detail.setModelName(ST_ModelName);
	  	E_Detail.setUnit(ST_ModelUnit);
      E_Detail.setBarCode(ST_BarCode);
	  	E_Detail.setQty(new Long(comm3.getCount()));
	    E_Detail.setLocationin(ST_TranSiteEnd);
	  	V_ExchangeDetail.addElement(E_Detail);
	  	exchangebill.setExchangeDetail(V_ExchangeDetail);

	  	if (CM_ST_MOVESURE==ST_TranType)
	  	{
	  	//CompareDetail(CMData data,String ST_ID,String ST_ModelCode,String ST_BatchCode,Long L_inQty,String ST_ModelType)
	  	   result.i_result = exchangebill.CompareDetail(data,ID,ST_ModelCode,"",new Long(comm3.getCount()),CM_ST_COMTYPE3);
			   if(result.i_result != CM_OK){
				    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTENOUGH);
				    data.DBRollback();
				    data.DBClose();
				    return result;
			   }
      }

	  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
	  	{
			  	result.i_result = E_Detail.Insert(data,new Integer(n));
			    if(result.i_result != CM_OK){
				     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				     data.DBRollback();
				     data.DBClose();
				     return result;
			    }
			}
	  }

    E_Detail.setCommOne(V_CommOneDetail);
    //test
	  //  Vector V_ls = new Vector();
	  //  V_ls = E_Detail.getCommOne();
	  //  CM_Log("v:"+V_ls.size());

    result.exchangebill = exchangebill;

    //调库存
    //数据,交易类型,商品集，单号，交易点,目的交易点

    StoreLevel storelevel = new StoreLevel();
    //ST_TranType = CM_ST_MOVEOUT;
    String ST_BillId = "";

    result.i_result = storelevel.CtrlFromCommset(data,ST_TranType,incommset,ST_BillId,ST_TranSiteBegin,ST_TranSiteEnd);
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

//Test
/*
    result.i_result = exchangebill.getExchangeDetail(data);
    if(result.i_result != CM_OK){
	   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
	   data.DBRollback();
	   data.DBClose();
    }
 */

		data.DBCommit();
		CM_Log("DBCommit:OK");

		data.DBClose();
		return result;
	}

  /**
    描述             : delExchange<br>
    				          调拨单作废<br>
		@param						Vector(调拨单号)<br>
											V_Id
	  @return           ctResult(CM_OK--成功，Other---失败：)<br>
	  @author           Wang Yue<br>
	  @since            2001-4-18 17:30
    */

	public ctResult delExchange(Vector V_Id){

		ctResult result = new ctResult();
		result.i_result = CM_OK;

		ExchangeBill exchangebill;
		StoreLevel storelevel;

    ExchangeBillDetail E_Detail;
    //Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		CM_Log("Connect the Data Pool:ok");
		//Begin Trans
		String ST_Id;
   	String ST_ModelCode;
   	String ST_BatchCode;
   	String ST_GoodsNo=null;
   	String ST_TranSiteOut;
   	String ST_TranSite;
   	Long L_Qty;
   	String ST_TranType;

		Vector V_Detail = new Vector();
		for (int i=0;i<V_Id.size();i++) {
				ST_Id = (String)V_Id.elementAt(i);
				exchangebill = new ExchangeBill();
				E_Detail = new ExchangeBillDetail();
				result.i_result = E_Detail.getAllDetail(data,ST_Id);
		    if(result.i_result != CM_OK){
					  result.ST_ErrorMsg = CM_getSysMsg("ECK03");
					  data.DBRollback();
					  data.DBClose();
					  return result;
		    }

				result.i_result = exchangebill.getExchangeDetail(data,ST_Id);
		    if(result.i_result != CM_OK){
					  result.ST_ErrorMsg = CM_getSysMsg("ECK03");
					  data.DBRollback();
					  data.DBClose();
					  return result;
		    }
				exchangebill.setBillid(ST_Id);
				result.i_result = exchangebill.getSelfDetail(data);
				if(result.i_result != CM_OK){
				   result.ST_ErrorMsg = CM_getSysMsg("ECK03");
				   CM_Log("getSelfDetail:Error");
			     data.DBRollback();
				   data.DBClose();
				   return result;
				}
		    Integer I_Flag;
		    Integer I_Delete;
				I_Flag = exchangebill.getFlag();
				I_Delete = exchangebill.getDelete();
				I_Flag = (I_Flag != null) ? I_Flag : null;
				I_Delete = (I_Delete != null) ? I_Delete : null;
				CM_Log("CM_MOVE_OK:"+I_Flag.intValue()+"=="+CM_MOVE_OK);
				if (I_Flag.intValue()==CM_MOVE_OK)
				{
					 result.i_result = CM_ERROR;
					 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_BILLMOVEOK);
					 data.DBRollback();
					 data.DBClose();
					 return result;
				}
				CM_Log("CM_DELETE_OK:"+I_Delete.intValue()+"=="+CM_DELETED);
				if (I_Delete.intValue()==CM_DELETED)
				{
					 result.i_result = CM_ERROR;
					 result.ST_ErrorMsg = CM_getSysMsg("ECK19");
					 data.DBRollback();
					 data.DBClose();
					 return result;
				}

        V_Detail = exchangebill.getExchangeDetail();
        CM_Log("V_Detail:" +V_Detail.size() );
 		    for (int j=0;j<V_Detail.size();j++) {
 		    	  Vector V_DetailOne = new Vector();
 		    	  E_Detail = new ExchangeBillDetail();
 		    	  E_Detail = (ExchangeBillDetail)V_Detail.elementAt(j);
			      ST_ModelCode = (String)E_Detail.getModelCode();
			      ST_BatchCode = (String)E_Detail.getBatid();
			      //ST_GoodsNo = (String)E_Detail.getGoodsn();
			      ST_TranSite = (String)exchangebill.getLocationin();
			      ST_TranSiteOut = (String)exchangebill.getLocationout();
			      L_Qty = (Long)E_Detail.getQty();
			      if (L_Qty == null)
			      {
			      	 L_Qty = new Long(0);
			      }

	 		    	V_DetailOne = (Vector)E_Detail.getCommOne();
	 		    	CM_Log("V_DetailOne:" +V_DetailOne.size() );
			      //调库存
	        	storelevel = new StoreLevel();
	        	storelevel.setBillId(exchangebill.getBillid());
	          storelevel.setModelCode(ST_ModelCode);
	          storelevel.setBatchCode(ST_BatchCode);
	          //storelevel.setGoodsNO(E_Detail.getCommCode());
	          storelevel.setTranSite(ST_TranSiteOut);
	          storelevel.settoTranSite(ST_TranSite);
	          storelevel.setQty(L_Qty);
	          ST_TranType = CM_ST_MOVEOUTCANCEL;

			      if (V_DetailOne.size()==0){
				   		  result.i_result = storelevel.StoreLevelCtrl(data,ST_TranType);
						    if(result.i_result != CM_OK){
						    	 if (storelevel.getRespCode() != CM_OK){
								      result.ST_ErrorMsg = storelevel.getRespText();
						       }else{
		   					      result.ST_ErrorMsg = CM_getSysMsg("ECK13");
		   					   }
							     data.DBClose();
							     return result;
						    }
						}else{
								for(int ii=0;ii<V_DetailOne.size();ii++)
								{
										String ST_SerialNo;
										ST_SerialNo=(String)V_DetailOne.elementAt(ii);
										storelevel.setGoodsNO(ST_SerialNo);
					   		    result.i_result = storelevel.StoreLevelCtrl(data,ST_TranType);
							      if(result.i_result != CM_OK){
							      	 if (storelevel.getRespCode() != CM_OK){
										      result.ST_ErrorMsg = storelevel.getRespText();
								       }else{
										      result.ST_ErrorMsg = CM_getSysMsg("ECK13");
										   }
								       data.DBRollback();
								       data.DBClose();
								       return result;
							      }
								}
						}
			  }
				exchangebill.setBillid(ST_Id);
				exchangebill.setDelete(new Integer(CM_DELETED));
				result.i_result = exchangebill.Delete(data);
		    if(result.i_result != CM_OK){
					  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DELERROR);
					  data.DBRollback();
					  data.DBClose();
					  return result;
		    }

		}

	//Commit Trans
		data.DBCommit();
		data.DBClose();
		return result;
	}

  /**
    描述             : inpExchangeBill<br>
    				          调拨单调入--取调拨单号<br>
		@param						String(调拨单号)<br>
											ST_Id
	  @return           ctQryExchange(CM_OK--成功，Other---失败：)<br>
	  @author           Wang Yue<br>
	  @since            2001-4-18 17:30
    */
	public ctQryExchange inpExchangeBill(String ST_Id){
		ctQryExchange result = new ctQryExchange();
		result.i_result = CM_OK;

    //Connect Data
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			CM_Log("Connect Data:Error");
			return result;
		}
		CM_Log("Connect Data:OK");
		//Begin Trans

		ExchangeBill exchangebill = new ExchangeBill();
		exchangebill.setBillid(ST_Id);
		result.i_result = exchangebill.getSelfDetail(data);
		if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
		   CM_Log("getSelfDetail:Error");
	     data.DBRollback();
		   data.DBClose();
		   return result;
		}

		Integer I_Delete;
		Integer I_Flag;
		I_Delete = exchangebill.getDelete();
		I_Delete = (I_Delete != null) ? I_Delete : null;
		I_Flag = exchangebill.getFlag();
		I_Flag = (I_Flag != null) ? I_Flag : null;
		CM_Log("CM_DELETED:"+I_Delete.intValue());
		if (I_Delete.intValue()==CM_DELETED)
		{
			 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_BILLDELETEOK);
	     data.DBRollback();
		   data.DBClose();
			 return result;
		}
		/*
		CM_Log("CM_MOVE_OK:"+I_Flag.intValue()+"=="+CM_MOVE_OK);
		if (I_Flag.intValue()==CM_MOVE_OK)
		{
			 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_BILLMOVEOK);
	     data.DBRollback();
		   data.DBClose();
			 return result;
		}
    */
		CM_Log("DispBarCode:Begin");
		result.i_result = exchangebill.DispBarCode(data);
		if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
		   CM_Log("getExchangeDetail:Error");
	     data.DBRollback();
		   data.DBClose();
		   return result;
		}
		CM_Log("getExchangeDetail:OK");
		Vector VCommOneDisp = new Vector();
		VCommOneDisp = exchangebill.getCommOneDisp();
		if (VCommOneDisp.size() == CM_OK)
		{
		   result.i_result = CM_DATANOTFOUND;
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DETAILEMPTY);
	     data.DBRollback();
		   data.DBClose();
		   CM_Log("getCommOneDisp:Error");
		   return result;
		}

		//test
		/*
		Vector ls_v=new Vector();
		ExchangeBillDetail E_Detail = new ExchangeBillDetail();
		ls_v = exchangebill.getCommOneDisp();
		for (int i=0;i<ls_v.size();i++)
		{
			 E_Detail = (ExchangeBillDetail)ls_v.elementAt(i);
			 String md;
			 md = E_Detail.getModelCode();
			 CM_Log("i:"+i +"--modelcode:"+md);
		}
		*/
		result.exchangebill = exchangebill;
    data.DBRollback();
    data.DBClose();
    return result;
	}
  /**
    描述             : inpExchangeBill1<br>
    				          调拨单调入--取调拨单号<br>
		@param						String(调拨单号,交易点)<br>
											ST_Id
	  @return           ctQryExchange(CM_OK--成功，Other---失败：)<br>
	  @author           Wang Yue<br>
	  @since            2001-4-18 17:30
    */
	public ctQryExchange inpExchangeBill1(String ST_Id,String ST_TranSite){
		ctQryExchange result = new ctQryExchange();
		result.i_result = CM_OK;

    //Connect Data
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			CM_Log("Connect Data:Error");
			return result;
		}
		CM_Log("Connect Data:OK");
		//Begin Trans

		ExchangeBill exchangebill = new ExchangeBill();
		exchangebill.setBillid(ST_Id);
		result.i_result = exchangebill.getSelfDetail(data);
		if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
		   CM_Log("getSelfDetail:Error");
	     data.DBRollback();
		   data.DBClose();
		   return result;
		}
		if (ST_TranSite.equals(exchangebill.getLocationin())){
			  CM_Log("TranSite:OK");
	  }else{
	     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
	     data.DBRollback();
		   data.DBClose();
		   return result;
		}
		Integer I_Delete;
		Integer I_Flag;
		I_Delete = exchangebill.getDelete();
		I_Delete = (I_Delete != null) ? I_Delete : null;
		I_Flag = exchangebill.getFlag();
		I_Flag = (I_Flag != null) ? I_Flag : null;
		CM_Log("CM_DELETED:"+I_Delete.intValue());
		if (I_Delete.intValue()==CM_DELETED)
		{
			 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_BILLDELETEOK);
	     data.DBRollback();
		   data.DBClose();
			 return result;
		}
		CM_Log("CM_MOVE_OK:"+I_Flag.intValue()+"=="+CM_MOVE_OK);
		if (I_Flag.intValue()==CM_MOVE_OK)
		{
			 result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_BILLMOVEOK);
	     data.DBRollback();
		   data.DBClose();
			 return result;
		}

		CM_Log("DispBarCode:Begin");
		result.i_result = exchangebill.DispBarCode(data);
		if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_SELECTERROR);
		   CM_Log("getExchangeDetail:Error");
	     data.DBRollback();
		   data.DBClose();
		   return result;
		}
		CM_Log("getExchangeDetail:OK");
		Vector VCommOneDisp = new Vector();
		VCommOneDisp = exchangebill.getCommOneDisp();
		if (VCommOneDisp.size() == CM_OK)
		{
		   result.i_result = CM_DATANOTFOUND;
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DETAILEMPTY);
	     data.DBRollback();
		   data.DBClose();
		   CM_Log("getCommOneDisp:Error");
		   return result;
		}

		//test
		/*
		Vector ls_v=new Vector();
		ExchangeBillDetail E_Detail = new ExchangeBillDetail();
		ls_v = exchangebill.getCommOneDisp();
		for (int i=0;i<ls_v.size();i++)
		{
			 E_Detail = (ExchangeBillDetail)ls_v.elementAt(i);
			 String md;
			 md = E_Detail.getModelCode();
			 CM_Log("i:"+i +"--modelcode:"+md);
		}
		*/
		result.exchangebill = exchangebill;
    data.DBRollback();
    data.DBClose();
    return result;
	}

  /**
    描述             : qryExchange<br>
    				          调拨单查询(按条件)<br>
		@param						String(查询条件)<br>
											ST_QryName
		@param						String(查询逻辑条件)<br>
											ST_Logical
		@param						String(查询内容)<br>
											ST_Input
	  @return           ctQryExchange(CM_OK--成功，Other---失败：)<br>
	  @author           Wang Yue<br>
	  @since            2001-4-18 17:30
    */
	public ctQryExchange qryExchange(String ST_QryName,String ST_Logical,String ST_Input)
	{
		ctQryExchange result = new ctQryExchange();
		result.i_result = CM_OK;
		String ST_ColumnName;

		ST_ColumnName = CM_getColumnName(CM_MODEL_EXCHANGE,ST_QryName);
		if(ST_ColumnName.equals(""))
		{
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg =CM_getSysMsg(CM_MSG_SYSTEMERROR);
			return result;
		}
    //Connect Data
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			return result;
		}
	//Make SQL String
		String ST_Sql;
    ST_Sql = "SELECT DISTRIBUTE.DIST_NO, DISTRIBUTE.STOR_ID,A.STOR_NAME OUT_TRANSITE, DISTRIBUTE.STO_STOR_ID,B.STOR_NAME IN_TRANSITE,"+
             "DISTRIBUTE.DIST_DATE,DIST_DESC,"+
             "DISTRIBUTE.PERS_USERNAME,EMPLOYEE.PERS_NAME, DISTRIBUTE.DIST_ROAD_FLAG,DISTRIBUTE.IF_DELETE "+
             "FROM DISTRIBUTE,EMPLOYEE,STORE A,STORE B "+
             "WHERE DISTRIBUTE.PERS_USERNAME = EMPLOYEE.PERS_USERNAME "+
             "AND DISTRIBUTE.STOR_ID = A.STOR_ID "+
             "AND DISTRIBUTE.STO_STOR_ID = B.STOR_ID "+ " AND ";
             //"AND DISTRIBUTE.DIST_ROAD_FLAG = " + CM_MOVE_ROAD + " AND ";
             //" AND DISTRIBUTE.IF_DELETE != " + CM_DELETED +" AND ";
/*
		ST_Sql = "SELECT DIST_NO,STOR_ID,STO_STOR_ID,DIST_DATE,DIST_DESC," +
		   "PERS_USERNAME,DIST_ROAD_FLAG,IF_DELETE" +
    	   " FROM DISTRIBUTE WHERE ";
*/
    	ST_Sql = ST_Sql + ST_ColumnName + ST_Logical + CM_setSQLString(ST_Input);

    	//result.V_ExchangeBill = new Vector();

    	ExchangeBill exchangebill;
    	CM_Log("Sql:"+ST_Sql);
    	int i_Count = 0;
    	result.V_ExchangeBill = new Vector();
    	ResultSet   resSet;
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

			  while(resSet.next())
			  {
						exchangebill = new ExchangeBill();

		        exchangebill.setBillid(resSet.getString("DIST_NO"));
						exchangebill.setLocationin(resSet.getString("STO_STOR_ID"));
						CM_Log("setLocationin");
						exchangebill.setLocationinName(resSet.getString("IN_TRANSITE"));
						exchangebill.setLocationout(resSet.getString("STOR_ID"));
						exchangebill.setLocationoutName(resSet.getString("OUT_TRANSITE"));
						exchangebill.setExchange(resSet.getString("DIST_DATE"));
						CM_Log("setExchange");
						exchangebill.setRemark(resSet.getString("DIST_DESC"));
						exchangebill.setMaker(resSet.getString("PERS_USERNAME"));
						exchangebill.setMakerName(resSet.getString("PERS_NAME"));
						exchangebill.setFlag(new Integer(resSet.getString("DIST_ROAD_FLAG")));
						CM_Log("setFlag");
						exchangebill.setDelete(new Integer(resSet.getString("IF_DELETE")));
						CM_Log("setDelete");
					//Add to Vector
						result.V_ExchangeBill.addElement(exchangebill);
						CM_Log("Add to Vector:OK");
			  }

		  }
			catch (SQLException e)
			{
				CM_Log("SQLException"+e);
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


	/////////////////////////////////////////////////////////
		public ctQryExchange insExchangeOne(CMData data,ctinExchange ctinexchange){
		ctQryExchange result = new ctQryExchange();
		result.i_result = CM_OK;

    //Connect the Data Pool
		//CMData data = new CMData();
		//result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.i_result = CM_IDEMPTY;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		CM_Log("Connect the Data Pool:ok");
		//Begin Trans
		String ID;
		String ST_TranSiteBegin;
		String ST_TranSiteEnd;
    String ST_TranType ;
		Long   L_Qty;
  	String ST_BarCode;
	  String ST_GoodsFirstCode;
		String ST_ModelCode;
		String ST_ModelName;
		String ST_ModelUnit;
		String ST_BatchID;

		Vector V_ExchangeDetail=new Vector();
		Vector V_outEDetail=new Vector();

    ST_TranType = ctinexchange.getTranType();

		ID = ctinexchange.getBillid();
		ST_TranSiteEnd=ctinexchange.getLocationin();
		ST_TranSiteBegin=ctinexchange.getLocationout();

		//主
		ExchangeBill exchangebill = new ExchangeBill();
		exchangebill.setBillid(ID);
		exchangebill.setDelete(new Integer(CM_UNDELETED));

  	if (CM_ST_MOVESURE==ST_TranType)
		{
		    exchangebill.setEnterMaker(ctinexchange.getMaker());
		    CM_Log("EnterMaker:"+ctinexchange.getMaker());
		}

  	if (CM_ST_MOVESURE==ST_TranType)
  	{
  		 result.i_result = exchangebill.getSelfDetail(data);
			 if(result.i_result != CM_OK){
			 	  result.i_result = CM_ERROR;
					result.ST_ErrorMsg = CM_getSysMsg("ECK02");
					data.DBRollback();
					data.DBClose();
					return result;
			 }
			 ST_TranSiteEnd=exchangebill.getLocationin();
			 CM_Log("ST_TranSiteBegin:"+ST_TranSiteBegin);
			 ST_TranSiteBegin=exchangebill.getLocationout();

  	   exchangebill.setFlag(new Integer(CM_MOVE_OK));
			 result.i_result = exchangebill.Update(data);
			 if(result.i_result != CM_OK){
			 	  result.i_result = CM_ERROR;
					result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_MOVEINERROR);
					data.DBRollback();
					data.DBClose();
					return result;
			 }
			 CM_Log("exchangebill.Update");
  	}

  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
		{
				exchangebill.setLocationin(ST_TranSiteEnd);
				exchangebill.setLocationout(ST_TranSiteBegin);
				exchangebill.setExchange(ctinexchange.getExchange());
				exchangebill.setRemark(ctinexchange.getRemark());
				exchangebill.setMaker(ctinexchange.getMaker());

			  exchangebill.setFlag(new Integer(CM_MOVE_ROAD));
				result.i_result = exchangebill.Insert(data);
				if(result.i_result != CM_OK){
					result.i_result = CM_DBERROR;
					result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
					CM_Log("exchangebill.Insert:Error");
					data.DBRollback();
					data.DBClose();
					return result;
				}
				CM_Log("exchangebill.Insert:OK");
		}


		Vector V_CommOne = new Vector();
		V_CommOne = ctinexchange.getCommOne();
		if (V_CommOne == null){
			result.i_result = CM_DATANOTFOUND;
		  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		  data.DBRollback();
		  data.DBClose();
		  return result;
		}

		long l_total;

		l_total = 0;
/*
  	if (CM_ST_MOVESURE==ST_TranType)
		{
				result.i_result = exchangebill.CompareTotal(data,ID,new Long(V_CommOne.size()));
				if(result.i_result != CM_OK){
						result.i_result = CM_DBERROR;
						result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_GOODSNOTENOUGH);
						CM_Log("CompareTotal:Error");
						data.DBRollback();
						data.DBClose();
						return result;
				}
	  }
*/
		CM_Log("V_CommOne Size:"+V_CommOne.size());
		CommSet commset = new CommSet();
		commset.VCommOne = new Vector();
		commset.VCommTwo = new Vector();
		commset.VCommThr = new Vector();
		commset.VGoodsFirst = new Vector();
		CommSet incommset = new CommSet();
		incommset.VCommOne = new Vector();
		incommset.VCommTwo = new Vector();
		incommset.VCommThr = new Vector();
		incommset.VGoodsFirst = new Vector();

		ExchangeBillDetail E_Detail=new ExchangeBillDetail();
    for (int i=0;i<V_CommOne.size(); i++)
		{
		   CommOne comm1=new CommOne();
		   comm1 = (CommOne)V_CommOne.elementAt(i);
		   ST_BarCode = comm1.getBarCode();
		   L_Qty = comm1.getQty();
		   l_total = l_total + L_Qty.longValue();
		   //AddinByBarCode(CMData data,String ST_BarCode,int i_Count)
		   CM_Log("AddinByBarCode:ST_BarCode:"+i+"-"+ST_BarCode+"L_Qty:"+L_Qty.intValue());
		   result.i_result = commset.AddinByBarCode(data,ST_BarCode,L_Qty.intValue());
		   result.i_result = incommset.AddinByBarCode(data,ST_BarCode,L_Qty.intValue());

			 if(result.i_result != CM_OK){
			  	result.i_result = CM_DBERROR;
				  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				  data.DBRollback();
				  data.DBClose();
				  return result;
			 }
		}

  	if (CM_ST_MOVESURE==ST_TranType)
		{
				result.i_result = exchangebill.CompareTotal(data,ID,new Long(l_total));
				if(result.i_result != CM_OK){
						result.i_result = CM_DBERROR;
						result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_GOODSNOTENOUGH);
						CM_Log("CompareTotal:Error");
						data.DBRollback();
						data.DBClose();
						return result;
				}
	  }

	  int n=0;
	  /*
	  result.i_result = commset.sortVCommOne();
	  CM_Log("sortVCommOne");
	  if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
		   data.DBRollback();
		   data.DBClose();
	  }
	  */

		CM_Log("Bean VCommOne Size:"+commset.VCommOne.size());
    //对CommOne处理
    Vector V_CommOneModel = new Vector();
		if (commset.VCommOne.size()!=CM_OK){
			  V_CommOneModel = commset.getVCommOneSort(commset.VCommOne);
			  CM_Log("Bean getVCommOneSort");
			  if(V_CommOneModel == null){
			  	 result.i_result = CM_DATANOTFOUND;
				   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
				   data.DBRollback();
				   data.DBClose();
				   return result;
			  }
	  }
	  CM_Log("Bean V_CommOneModel.size:"+V_CommOneModel.size());

	  Vector V_CommOneDetail = new Vector();
	  for (int i=0;i<V_CommOneModel.size(); i++)
	  {
	  	n = n +1;
	  	E_Detail=new ExchangeBillDetail();
	  	V_ExchangeDetail = new Vector();
	  	int i_qty = 0;
	  	CM_Log("Bean CommOne:111111111111111111111111111111111");

	  	CommOne comm1 = new CommOne();
	  	comm1 = (CommOne)V_CommOneModel.elementAt(i);
	  	ST_ModelCode = (String)(comm1.getModelCode());
	  	L_Qty = (Long)(comm1.getQty());
	  	E_Detail.setModelCode(ST_ModelCode);
	  	E_Detail.setBarCode(ST_ModelCode);
	  	E_Detail.setQty(L_Qty);
	  	E_Detail.setID(ID);
	  	E_Detail.setSerial(Integer.toString(n));
      E_Detail.setLocationin(ST_TranSiteEnd);
      E_Detail.setBarCode(ST_ModelCode);
      ModelCode modelcode = new ModelCode();
	  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
	    	 result.i_result = CM_DATANOTFOUND;
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     CM_Log("ModelCode not found");
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }
      ST_ModelName = modelcode.getName();
      ST_ModelUnit = modelcode.getUnit();
	  	E_Detail.setModelName(ST_ModelName);
	  	E_Detail.setUnit(ST_ModelUnit);

	    //E_Detail.setBarCode(ST_BarCode);
	    //处理BarCode
	    CM_Log("Bean getVCommOne");
	    commset.VGoodsFirst = new Vector();
	    result.i_result = commset.getVCommOne(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }
	    Vector V_GoodsFirst = new Vector();
	    V_GoodsFirst = commset.getGoodsFirst();
	    CM_Log("Bean V_GoodsFirst:"+V_GoodsFirst.size());
	    for (int j=0;j<V_GoodsFirst.size();j++)
	    {
	    	 ST_BarCode = (String)V_GoodsFirst.elementAt(j);
	    	 CommOne comm11 = new CommOne();
	    	 comm11.setBarCode(ST_BarCode);
	    	 comm11.setModelCode(ST_ModelCode);
	    	 comm11.setModelName(ST_ModelName);
	    	 comm11.setModelUnit(ST_ModelUnit);
	    	 CM_Log("V_GoodsFirst for j="+j+"BarCode:"+ST_BarCode);
	    	 V_CommOneDetail.addElement(comm11);


		  	 if (CM_ST_MOVESURE==ST_TranType)
			   {
			  	//CompareDetail(CMData data,String ST_ID,String ST_ModelCode,String ST_BatchCode,Long L_inQty,String ST_ModelType)
			  	   CM_Log("CompareDetail:Begin");
			  	   result.i_result = exchangebill.CompareDetail(data,ID,ST_ModelCode,ST_BarCode,new Long(0),CM_ST_COMTYPE1);
					   if(result.i_result != CM_OK){
					   	  result.i_result = CM_DATANOTFOUND;
						    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_GOODSNOTENOUGH);
						    CM_Log("调入商品数量不符！");
						    data.DBRollback();
						    data.DBClose();
						    return result;
					   }
		     }
	    }
 	  	E_Detail.V_CommoditySet = new Vector();
	    E_Detail.setCommoditySet(V_GoodsFirst);
	  	V_ExchangeDetail.addElement(E_Detail);
	  	V_outEDetail.addElement(E_Detail);
	  	exchangebill.setExchangeDetail(V_ExchangeDetail);
/*test
	    Vector V_ls = new Vector();
	    V_ls = E_Detail.getCommoditySet();
	    CM_Log("v:"+V_ls.size());
*/
	  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
			{
				 	result.i_result = E_Detail.Insert(data,new Integer(n));
			    if(result.i_result != CM_OK){
			    	 result.i_result = CM_DBERROR;
				     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				     CM_Log("E_Detail.Insert:Error");
				     data.DBRollback();
				     data.DBClose();
				     return result;
			    }
			}

	  }
	  CM_Log("VCommTwo Size:"+commset.VCommTwo.size());
	  Vector V_inCommTwo = new Vector();
	  if(commset.VCommTwo.size() == CM_OK){
       result.i_result = CM_OK;
		}
    else{
			  V_inCommTwo = commset.getVCommTwoSort();
	  }

	  for (int i=0;i<V_inCommTwo.size(); i++)
	  {
	  	CM_Log("CommTwo:22222222222222222222222222222222222");
	  	n = n +1;
	  	V_ExchangeDetail = new Vector();
	  	E_Detail.V_CommoditySet = new Vector();
	  	E_Detail=new ExchangeBillDetail();
	  	CommTwo comm2 = new CommTwo();
	  	comm2 = (CommTwo)V_inCommTwo.elementAt(i);
	  	ST_ModelCode = (String)(comm2.getModelCode());
	  	ST_BatchID = (String)(comm2.getBatchID());
      L_Qty = (Long)(comm2.getQty());
      CM_Log("Comm2 Qty="+comm2.getQty());
      ModelCode modelcode = new ModelCode();



	  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
	    	 result.i_result = CM_DATANOTFOUND;
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     CM_Log(data.getDBError());
		     CM_Log("ModelCode not found");
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }

      ST_ModelName = modelcode.getName();
      ST_ModelUnit = modelcode.getUnit();
      CM_Log(ST_ModelName +"-"+ ST_ModelUnit);

	  	E_Detail.setID(ID);
	    E_Detail.setSerial(Integer.toString(n));
	  	E_Detail.setModelCode(ST_ModelCode);
	  	E_Detail.setModelName(ST_ModelName);
	  	E_Detail.setUnit(ST_ModelUnit);
	  	E_Detail.setBatid(ST_BatchID);
	  	E_Detail.setBarCode(ST_BatchID);
	  	E_Detail.setQty(L_Qty);
	    E_Detail.setLocationin(ST_TranSiteEnd);

	  	V_ExchangeDetail.addElement(E_Detail);
	  	V_outEDetail.addElement(E_Detail);
	  	exchangebill.setExchangeDetail(V_ExchangeDetail);
	  	if (CM_ST_MOVESURE==ST_TranType)
	  	{
	  	//CompareDetail(CMData data,String ST_ID,String ST_ModelCode,String ST_BatchCode,Long L_inQty,String ST_ModelType)
	  	//   result.i_result = exchangebill.CompareDetail(data,ID,ST_ModelCode,ST_BatchID,new Long(comm2.getCount()),CM_ST_COMTYPE2);
	  	   result.i_result = exchangebill.CompareDetail(data,ID,ST_ModelCode,ST_BatchID,L_Qty,CM_ST_COMTYPE2);
			   if(result.i_result != CM_OK){
				    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTENOUGH);
				    data.DBRollback();
				    data.DBClose();
				    return result;
			   }
      }
	  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
	  	{
	  		  CM_Log("CommTwo:Insert");
			  	result.i_result = E_Detail.Insert(data,new Integer(n));
			    if(result.i_result != CM_OK){
				     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				     data.DBRollback();
				     data.DBClose();
				     return result;
			    }
	    }
	  }

	  CM_Log("VCommThr Size:"+commset.VCommThr.size());
	  Vector V_inCommThr = new Vector();
	  if(commset.VCommThr.size() == CM_OK){
       result.i_result = CM_OK;
		}
    else{
			  V_inCommThr = commset.getVCommThrSort();
	  }
	  for (int i=0;i<V_inCommThr.size(); i++)
	  {
	  	CM_Log("CommThr:33333333333333333333333333333");
	  	V_ExchangeDetail = new Vector();
	  	E_Detail.V_CommoditySet = new Vector();
	  	E_Detail=new ExchangeBillDetail();
	  	n = n +1;
	  	CommThr comm3 = new CommThr();
	  	comm3 = (CommThr)V_inCommThr.elementAt(i);
	  	ST_ModelCode = (String)(comm3.getModelCode());
	  	ST_BarCode = (String)(comm3.getBarCode());
      L_Qty = (Long)(comm3.getQty());



      ModelCode modelcode = new ModelCode();
	  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     CM_Log("ModelCode not found");
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }
      ST_ModelName = modelcode.getName();
      ST_ModelUnit = modelcode.getUnit();

	  	E_Detail.setID(ID);
	    E_Detail.setSerial(Integer.toString(n));
	  	E_Detail.setModelCode(ST_ModelCode);
	  	E_Detail.setModelName(ST_ModelName);
	  	E_Detail.setUnit(ST_ModelUnit);
      E_Detail.setBarCode(ST_BarCode);
	  	E_Detail.setQty(L_Qty);
	    E_Detail.setLocationin(ST_TranSiteEnd);
	  	V_ExchangeDetail.addElement(E_Detail);
	  	V_outEDetail.addElement(E_Detail);
	  	exchangebill.setExchangeDetail(V_ExchangeDetail);

	  	if (CM_ST_MOVESURE==ST_TranType)
	  	{
	  	//CompareDetail(CMData data,String ST_ID,String ST_ModelCode,String ST_BatchCode,Long L_inQty,String ST_ModelType)
	  	   result.i_result = exchangebill.CompareDetail(data,ID,ST_ModelCode,"",L_Qty,CM_ST_COMTYPE3);
			   if(result.i_result != CM_OK){
				    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTENOUGH);
				    data.DBRollback();
				    data.DBClose();
				    return result;
			   }
      }

	  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
	  	{
			  	result.i_result = E_Detail.Insert(data,new Integer(n));
			    if(result.i_result != CM_OK){
				     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				     data.DBRollback();
				     data.DBClose();
				     return result;
			    }
			}
	  }

    //E_Detail.setCommOne(V_CommOneDetail);
    //exchangebill.setCommOneDisp(V_CommOneDetail);
    //setCommOneDisp
    //test
    /*
	    Vector V_ls = new Vector();
	    V_ls = E_Detail.getCommOne();
	    CM_Log("v:"+V_ls.size());
    */

    result.exchangebill = exchangebill;
    result.exchangebill.setExchangeDetail(V_outEDetail);
    if (result.exchangebill.getExchangeDetail()==null){
		   data.DBRollback();
		   data.DBClose();
		   return result;
    }
    //调库存
    //数据,交易类型,商品集，单号，交易点,目的交易点

    StoreLevel storelevel = new StoreLevel();
    //ST_TranType = CM_ST_MOVEOUT;
    String ST_BillId = "";

    ST_BillId = ID;

    result.i_result = storelevel.CtrlFromCommset(data,ST_TranType,incommset,ST_BillId,ST_TranSiteBegin,ST_TranSiteEnd);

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

//Test
/*
    result.i_result = exchangebill.getExchangeDetail(data);
    if(result.i_result != CM_OK){
	   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
	   data.DBRollback();
	   data.DBClose();
    }
 */

		//data.DBCommit();
		CM_Log("DBCommit:OK");

		//data.DBClose();
		return result;
	}



		public ctQryExchange insExchangeTwo(CMData data,ctinExchange ctinexchange){
		ctQryExchange result = new ctQryExchange();
		result.i_result = CM_OK;

    //Connect the Data Pool
		//CMData data = new CMData();
		//result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.i_result = CM_IDEMPTY;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		CM_Log("Connect the Data Pool:ok");
		//Begin Trans
		String ID;
		String ST_TranSiteBegin;
		String ST_TranSiteEnd;
    String ST_TranType ;
		Long   L_Qty;
  	String ST_BarCode;
	  String ST_GoodsFirstCode;
		String ST_ModelCode;
		String ST_ModelName;
		String ST_ModelUnit;
		String ST_BatchID;

		Vector V_ExchangeDetail=new Vector();
		Vector V_outEDetail=new Vector();

    ST_TranType = ctinexchange.getTranType();

		ID = ctinexchange.getBillid();
		ST_TranSiteEnd=ctinexchange.getLocationin();
		ST_TranSiteBegin=ctinexchange.getLocationout();

		//主
		ExchangeBill exchangebill = new ExchangeBill();
		exchangebill.setBillid(ID);
		exchangebill.setDelete(new Integer(CM_UNDELETED));

  	if (CM_ST_MOVESURE==ST_TranType)
		{
		    exchangebill.setEnterMaker(ctinexchange.getMaker());
		    CM_Log("EnterMaker:"+ctinexchange.getMaker());
		}

  	if (CM_ST_MOVESURE==ST_TranType)
  	{
  		 result.i_result = exchangebill.getSelfDetail(data);
			 if(result.i_result != CM_OK){
			 	  result.i_result = CM_ERROR;
					result.ST_ErrorMsg = CM_getSysMsg("ECK02");
					data.DBRollback();
					data.DBClose();
					return result;
			 }
			 ST_TranSiteEnd=exchangebill.getLocationin();
			 CM_Log("ST_TranSiteBegin:"+ST_TranSiteBegin);
			 ST_TranSiteBegin=exchangebill.getLocationout();

  	   exchangebill.setFlag(new Integer(CM_MOVE_OK));
			 result.i_result = exchangebill.Update(data);
			 if(result.i_result != CM_OK){
			 	  result.i_result = CM_ERROR;
					result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_MOVEINERROR);
					data.DBRollback();
					data.DBClose();
					return result;
			 }
			 CM_Log("exchangebill.Update");
  	}

  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
		{
				exchangebill.setLocationin(ST_TranSiteEnd);
				exchangebill.setLocationout(ST_TranSiteBegin);
				exchangebill.setExchange(ctinexchange.getExchange());
				exchangebill.setRemark(ctinexchange.getRemark());
				exchangebill.setMaker(ctinexchange.getMaker());

			  exchangebill.setFlag(new Integer(CM_MOVE_ROAD));
				result.i_result = exchangebill.Insert(data);
				if(result.i_result != CM_OK){
					result.i_result = CM_DBERROR;
					result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
					CM_Log("exchangebill.Insert:Error");
					data.DBRollback();
					data.DBClose();
					return result;
				}
				CM_Log("exchangebill.Insert:OK");
		}


		Vector V_CommOne = new Vector();
		V_CommOne = ctinexchange.getCommOne();
		if (V_CommOne == null){
			result.i_result = CM_DATANOTFOUND;
		  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		  data.DBRollback();
		  data.DBClose();
		  return result;
		}

		long l_total;

		l_total = 0;
/*
  	if (CM_ST_MOVESURE==ST_TranType)
		{
				result.i_result = exchangebill.CompareTotal(data,ID,new Long(V_CommOne.size()));
				if(result.i_result != CM_OK){
						result.i_result = CM_DBERROR;
						result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_GOODSNOTENOUGH);
						CM_Log("CompareTotal:Error");
						data.DBRollback();
						data.DBClose();
						return result;
				}
	  }
*/
		CM_Log("V_CommOne Size:"+V_CommOne.size());
		CommSet commset = new CommSet();
		commset.VCommOne = new Vector();
		commset.VCommTwo = new Vector();
		commset.VCommThr = new Vector();
		commset.VGoodsFirst = new Vector();
		CommSet incommset = new CommSet();
		incommset.VCommOne = new Vector();
		incommset.VCommTwo = new Vector();
		incommset.VCommThr = new Vector();
		incommset.VGoodsFirst = new Vector();

		ExchangeBillDetail E_Detail=new ExchangeBillDetail();
    for (int i=0;i<V_CommOne.size(); i++)
		{
		   CommOne comm1=new CommOne();
		   comm1 = (CommOne)V_CommOne.elementAt(i);
		   ST_BarCode = comm1.getBarCode();
		   L_Qty = comm1.getQty();
		   l_total = l_total + L_Qty.longValue();
		   //AddinByBarCode(CMData data,String ST_BarCode,int i_Count)
		   CM_Log("AddinByBarCode:ST_BarCode:"+i+"-"+ST_BarCode+"L_Qty:"+L_Qty.intValue());
		   result.i_result = commset.AddinByBarCode(data,ST_BarCode,L_Qty.intValue());
		   result.i_result = incommset.AddinByBarCode(data,ST_BarCode,L_Qty.intValue());

			 if(result.i_result != CM_OK){
			  	result.i_result = CM_DBERROR;
				  result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				  data.DBRollback();
				  data.DBClose();
				  return result;
			 }
		}

  	if (CM_ST_MOVESURE==ST_TranType)
		{
				result.i_result = exchangebill.CompareTotal(data,ID,new Long(l_total));
				if(result.i_result != CM_OK){
						result.i_result = CM_DBERROR;
						result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_GOODSNOTENOUGH);
						CM_Log("CompareTotal:Error");
						data.DBRollback();
						data.DBClose();
						return result;
				}
	  }

	  int n=0;
	  /*
	  result.i_result = commset.sortVCommOne();
	  CM_Log("sortVCommOne");
	  if(result.i_result != CM_OK){
		   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
		   data.DBRollback();
		   data.DBClose();
	  }
	  */

		CM_Log("Bean VCommOne Size:"+commset.VCommOne.size());
    //对CommOne处理
    Vector V_CommOneModel = new Vector();
		if (commset.VCommOne.size()!=CM_OK){
			  V_CommOneModel = commset.getVCommOneSort(commset.VCommOne);
			  CM_Log("Bean getVCommOneSort");
			  if(V_CommOneModel == null){
			  	 result.i_result = CM_DATANOTFOUND;
				   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
				   data.DBRollback();
				   data.DBClose();
				   return result;
			  }
	  }
	  CM_Log("Bean V_CommOneModel.size:"+V_CommOneModel.size());

	  Vector V_CommOneDetail = new Vector();
	  for (int i=0;i<V_CommOneModel.size(); i++)
	  {
	  	n = n +1;
	  	E_Detail=new ExchangeBillDetail();
	  	V_ExchangeDetail = new Vector();
	  	int i_qty = 0;
	  	CM_Log("Bean CommOne:111111111111111111111111111111111");

	  	CommOne comm1 = new CommOne();
	  	comm1 = (CommOne)V_CommOneModel.elementAt(i);
	  	ST_ModelCode = (String)(comm1.getModelCode());
	  	L_Qty = (Long)(comm1.getQty());
	  	E_Detail.setModelCode(ST_ModelCode);
	  	E_Detail.setBarCode(ST_ModelCode);
	  	E_Detail.setQty(L_Qty);
	  	E_Detail.setID(ID);
	  	E_Detail.setSerial(Integer.toString(n));
      E_Detail.setLocationin(ST_TranSiteEnd);
      E_Detail.setBarCode(ST_ModelCode);
      ModelCode modelcode = new ModelCode();
	  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
	    	 result.i_result = CM_DATANOTFOUND;
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     CM_Log("ModelCode not found");
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }
      ST_ModelName = modelcode.getName();
      ST_ModelUnit = modelcode.getUnit();
	  	E_Detail.setModelName(ST_ModelName);
	  	E_Detail.setUnit(ST_ModelUnit);

	    //E_Detail.setBarCode(ST_BarCode);
	    //处理BarCode
	    CM_Log("Bean getVCommOne");
	    commset.VGoodsFirst = new Vector();
	    result.i_result = commset.getVCommOne(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }
	    Vector V_GoodsFirst = new Vector();
	    V_GoodsFirst = commset.getGoodsFirst();
	    CM_Log("Bean V_GoodsFirst:"+V_GoodsFirst.size());
	    for (int j=0;j<V_GoodsFirst.size();j++)
	    {
	    	 ST_BarCode = (String)V_GoodsFirst.elementAt(j);
	    	 CommOne comm11 = new CommOne();
	    	 comm11.setBarCode(ST_BarCode);
	    	 comm11.setModelCode(ST_ModelCode);
	    	 comm11.setModelName(ST_ModelName);
	    	 comm11.setModelUnit(ST_ModelUnit);
	    	 CM_Log("V_GoodsFirst for j="+j+"BarCode:"+ST_BarCode);
	    	 V_CommOneDetail.addElement(comm11);


		  	 if (CM_ST_MOVESURE==ST_TranType)
			   {
			  	//CompareDetail(CMData data,String ST_ID,String ST_ModelCode,String ST_BatchCode,Long L_inQty,String ST_ModelType)
			  	   CM_Log("CompareDetail:Begin");
			  	   result.i_result = exchangebill.CompareDetail(data,ID,ST_ModelCode,ST_BarCode,new Long(0),CM_ST_COMTYPE1);
					   if(result.i_result != CM_OK){
					   	  result.i_result = CM_DATANOTFOUND;
						    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_GOODSNOTENOUGH);
						    CM_Log("调入商品数量不符！");
						    data.DBRollback();
						    data.DBClose();
						    return result;
					   }
		     }
	    }
 	  	E_Detail.V_CommoditySet = new Vector();
	    E_Detail.setCommoditySet(V_GoodsFirst);
	  	V_ExchangeDetail.addElement(E_Detail);
	  	V_outEDetail.addElement(E_Detail);
	  	exchangebill.setExchangeDetail(V_ExchangeDetail);
/*test
	    Vector V_ls = new Vector();
	    V_ls = E_Detail.getCommoditySet();
	    CM_Log("v:"+V_ls.size());
*/
	  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
			{
				 	result.i_result = E_Detail.Insert(data,new Integer(n));
			    if(result.i_result != CM_OK){
			    	 result.i_result = CM_DBERROR;
				     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				     CM_Log("E_Detail.Insert:Error");
				     data.DBRollback();
				     data.DBClose();
				     return result;
			    }
			}

	  }
	  CM_Log("VCommTwo Size:"+commset.VCommTwo.size());
	  Vector V_inCommTwo = new Vector();
	  if(commset.VCommTwo.size() == CM_OK){
       result.i_result = CM_OK;
		}
    else{
			  V_inCommTwo = commset.getVCommTwoSort();
	  }

	  for (int i=0;i<V_inCommTwo.size(); i++)
	  {
	  	CM_Log("CommTwo:22222222222222222222222222222222222");
	  	n = n +1;
	  	V_ExchangeDetail = new Vector();
	  	E_Detail.V_CommoditySet = new Vector();
	  	E_Detail=new ExchangeBillDetail();
	  	CommTwo comm2 = new CommTwo();
	  	comm2 = (CommTwo)V_inCommTwo.elementAt(i);
	  	ST_ModelCode = (String)(comm2.getModelCode());
	  	ST_BatchID = (String)(comm2.getBatchID());
      L_Qty = (Long)(comm2.getQty());
      CM_Log("Comm2 Qty="+comm2.getQty());
      ModelCode modelcode = new ModelCode();



	  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
	    	 result.i_result = CM_DATANOTFOUND;
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     CM_Log(data.getDBError());
		     CM_Log("ModelCode not found");
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }

      ST_ModelName = modelcode.getName();
      ST_ModelUnit = modelcode.getUnit();
      CM_Log(ST_ModelName +"-"+ ST_ModelUnit);

	  	E_Detail.setID(ID);
	    E_Detail.setSerial(Integer.toString(n));
	  	E_Detail.setModelCode(ST_ModelCode);
	  	E_Detail.setModelName(ST_ModelName);
	  	E_Detail.setUnit(ST_ModelUnit);
	  	E_Detail.setBatid(ST_BatchID);
	  	E_Detail.setBarCode(ST_BatchID);
	  	E_Detail.setQty(L_Qty);
	    E_Detail.setLocationin(ST_TranSiteEnd);

	  	V_ExchangeDetail.addElement(E_Detail);
	  	V_outEDetail.addElement(E_Detail);
	  	exchangebill.setExchangeDetail(V_ExchangeDetail);
	  	if (CM_ST_MOVESURE==ST_TranType)
	  	{
	  	//CompareDetail(CMData data,String ST_ID,String ST_ModelCode,String ST_BatchCode,Long L_inQty,String ST_ModelType)
	  	//   result.i_result = exchangebill.CompareDetail(data,ID,ST_ModelCode,ST_BatchID,new Long(comm2.getCount()),CM_ST_COMTYPE2);
	  	   result.i_result = exchangebill.CompareDetail(data,ID,ST_ModelCode,ST_BatchID,L_Qty,CM_ST_COMTYPE2);
			   if(result.i_result != CM_OK){
				    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTENOUGH);
				    data.DBRollback();
				    data.DBClose();
				    return result;
			   }
      }
	  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
	  	{
	  		  CM_Log("CommTwo:Insert");
			  	result.i_result = E_Detail.Insert(data,new Integer(n));
			    if(result.i_result != CM_OK){
				     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				     data.DBRollback();
				     data.DBClose();
				     return result;
			    }
	    }
	  }

	  CM_Log("VCommThr Size:"+commset.VCommThr.size());
	  Vector V_inCommThr = new Vector();
	  if(commset.VCommThr.size() == CM_OK){
       result.i_result = CM_OK;
		}
    else{
			  V_inCommThr = commset.getVCommThrSort();
	  }
	  for (int i=0;i<V_inCommThr.size(); i++)
	  {
	  	CM_Log("CommThr:33333333333333333333333333333");
	  	V_ExchangeDetail = new Vector();
	  	E_Detail.V_CommoditySet = new Vector();
	  	E_Detail=new ExchangeBillDetail();
	  	n = n +1;
	  	CommThr comm3 = new CommThr();
	  	comm3 = (CommThr)V_inCommThr.elementAt(i);
	  	ST_ModelCode = (String)(comm3.getModelCode());
	  	ST_BarCode = (String)(comm3.getBarCode());
      L_Qty = (Long)(comm3.getQty());



      ModelCode modelcode = new ModelCode();
	  	result.i_result = modelcode.getDetail(data,ST_ModelCode);
	    if(result.i_result != CM_OK){
		     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTFOUND);
		     CM_Log("ModelCode not found");
		     data.DBRollback();
		     data.DBClose();
		     return result;
	    }
      ST_ModelName = modelcode.getName();
      ST_ModelUnit = modelcode.getUnit();

	  	E_Detail.setID(ID);
	    E_Detail.setSerial(Integer.toString(n));
	  	E_Detail.setModelCode(ST_ModelCode);
	  	E_Detail.setModelName(ST_ModelName);
	  	E_Detail.setUnit(ST_ModelUnit);
      E_Detail.setBarCode(ST_BarCode);
	  	E_Detail.setQty(L_Qty);
	    E_Detail.setLocationin(ST_TranSiteEnd);
	  	V_ExchangeDetail.addElement(E_Detail);
	  	V_outEDetail.addElement(E_Detail);
	  	exchangebill.setExchangeDetail(V_ExchangeDetail);

	  	if (CM_ST_MOVESURE==ST_TranType)
	  	{
	  	//CompareDetail(CMData data,String ST_ID,String ST_ModelCode,String ST_BatchCode,Long L_inQty,String ST_ModelType)
	  	   result.i_result = exchangebill.CompareDetail(data,ID,ST_ModelCode,"",L_Qty,CM_ST_COMTYPE3);
			   if(result.i_result != CM_OK){
				    result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATANOTENOUGH);
				    data.DBRollback();
				    data.DBClose();
				    return result;
			   }
      }

	  	if (CM_TRANTYPE_MOVEIN==ST_TranType)
	  	{
			  	result.i_result = E_Detail.Insert(data,new Integer(n));
			    if(result.i_result != CM_OK){
				     result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
				     data.DBRollback();
				     data.DBClose();
				     return result;
			    }
			}
	  }

    //E_Detail.setCommOne(V_CommOneDetail);
    //exchangebill.setCommOneDisp(V_CommOneDetail);
    //setCommOneDisp
    //test
    /*
	    Vector V_ls = new Vector();
	    V_ls = E_Detail.getCommOne();
	    CM_Log("v:"+V_ls.size());
    */

    result.exchangebill = exchangebill;
    result.exchangebill.setExchangeDetail(V_outEDetail);
    if (result.exchangebill.getExchangeDetail()==null){
		   data.DBRollback();
		   data.DBClose();
		   return result;
    }
    //调库存
    //数据,交易类型,商品集，单号，交易点,目的交易点

    StoreLevel storelevel = new StoreLevel();
    //ST_TranType = CM_ST_MOVEOUT;
    String ST_BillId = "";

    ST_BillId = ID;

    result.i_result = storelevel.CtrlFromCommset(data,ST_TranType,incommset,ST_BillId,ST_TranSiteBegin,ST_TranSiteEnd);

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

//Test
/*
    result.i_result = exchangebill.getExchangeDetail(data);
    if(result.i_result != CM_OK){
	   result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
	   data.DBRollback();
	   data.DBClose();
    }
 */

		//data.DBCommit();
		CM_Log("DBCommit:OK");

		//data.DBClose();
		return result;
	}

	//Michael added.
	public ctQryExchange gsmExchangeAll(ctinExchange ctinexchange){
		ctQryExchange result = new ctQryExchange();
		result.i_result = CM_OK;

    //Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.i_result = CM_IDEMPTY;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}

			ctinexchange.setTranType("41");
			result = insExchangeOne(data,ctinexchange);
			if(result.i_result !=CM_OK){
				data.DBRollback();
				data.DBClose();
				return result;
			}

			ctinexchange.setTranType("42");
			result = insExchangeTwo(data,ctinexchange);
			if(result.i_result !=CM_OK){
				data.DBRollback();
				data.DBClose();
				return result;
			}
			data.DBCommit();
			data.DBClose();
			return result;
	}
	
	/*************************************************************
	method:insExchangeMobile:
	describe:if error,return 1,if right return 0,no transaction
	in this method,used by ejbSendBackBean.setSendBackMobile()
	*************************************************************/
	public int insExchangeMobile(CMData data,ctinExchange ctinexchange){
		ctQryExchange result = new ctQryExchange();
		result.i_result = CM_OK;

    ctinexchange.setTranType("41");
		result = insExchangeOne(data,ctinexchange);
		if(result.i_result !=CM_OK){
			System.out.println("Michael's test___________0");
			return CM_ERROR;
		}

		ctinexchange.setTranType("42");
		result = insExchangeTwo(data,ctinexchange);
		if(result.i_result !=CM_OK){
			System.out.println("Michael's test___________1");
			return CM_ERROR;
		}
		return CM_OK;
		
	}
//Michael added.

	public ctQryExchange insExchangeAll(ctinExchange ctinexchange){
		ctQryExchange result = new ctQryExchange();
		result.i_result = CM_OK;

    //Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.i_result = CM_IDEMPTY;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_DATACONNECTERROR);
			data.DBRollback();
			data.DBClose();
			return result;
		}
		if((ctinexchange.getLocationin().equals("C101")) || (ctinexchange.getLocationin().equals("C201")) || (ctinexchange.getLocationin().equals("C301")) || (ctinexchange.getLocationin().equals("C401")) || (ctinexchange.getLocationin().equals("C501")) || (ctinexchange.getLocationin().equals("C601")) || (ctinexchange.getLocationin().equals("C701")) || (ctinexchange.getLocationin().equals("C801")) || (ctinexchange.getLocationin().equals("T001")))
		{

			ctinexchange.setTranType("41");
			result = insExchangeOne(data,ctinexchange);
			if(result.i_result !=CM_OK){
				data.DBRollback();
				data.DBClose();
				return result;
			}

			ctinexchange.setTranType("42");
			result = insExchangeTwo(data,ctinexchange);
			if(result.i_result !=CM_OK){
				data.DBRollback();
				data.DBClose();
				return result;
			}
			data.DBCommit();
			data.DBClose();
			return result;
		}else{
			result.i_result = CM_IDEMPTY;
			result.ST_ErrorMsg = CM_getSysMsg("E132");
			data.DBRollback();
			data.DBClose();
			return result;
		}


	}


}