/**
 *
 *     	Class Name      : SalesBean.class<br>
 *      Parent Class    : CMCEjb.class<br>
 *      Related Class   : ReturnValue.class<br>
 *												CMData.class<br>
 *												GoodsItem.class<br>
 *												PaymentItem.class<br>
 *												SalesPlan.class<br>
 *											:	AccountDetai.class<br>
 *												CommSet.class<br>
 *      Description     : 这是一个商品维护的Session Bean对象，其中包括商品维护的几个处理过程<br>
 *      Methods         : qryMaintainBill(ctMaintainBill CT_Input)<br>
 *												doPayment(ReturnValue) return ReturnValue.<br>
 *												PaymentSubmit(ReturnValue) return ReturnValue.<br>
 *      Creator         : Qinjunjun<br>
 *      Create Date     : 2001-03-30<br>
 *      Last Update     : <br>
 *      Programming Language    : Java<br>
 *      compiler        : JDK1.3<br>
 *      Version         : 1.0<br>
 *      Package         :<br>
 *      Remarks         :<br>
 *
 *      Modification History<br>
 *              Programmer    Date      Amendments<br>
 *
 *
 *
 *
 *              .....
 *      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.<br>
 **/
 package cm.ebms.cmc.cmcejb;

 import java.rmi.*;
import javax.ejb.*;
import java.util.*;
import java.sql.*;
import javax.naming.*;
import javax.rmi.PortableRemoteObject;
import javax.sql.*;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.customer.personal.*;
/**

	描述            :ejbCustomerBean.class<br>
								  这个类用于维修养护单管理<br>
	@author         Larry.Qin<br>
	@since     		  2001-03-30<br>
	@version        1.0<br>
 */
public class ejbMaintainBillBean extends CMCEjb implements javax.ejb.SessionBean {
	//CMData data = new CMData();
	private SessionContext ctx;
	public void ejbActivate()
	{

	}

	public void ejbPassivate()
	{

	}

	public void ejbRemove()
	{

	}

	public void setSessionContext(SessionContext ctx)
	{
		this.ctx = ctx;


	}


	public void ejbCreate()
	{

	}

		/**
    描述             : qryMaintainBill<br>
                     查询维修养护单资料<br>
    								  查找交易信息<br>
    @param            ctMaintainBill(传输数据通道中包含查询条件对象)<br>
    									CT_Input
    @return           ctMaintainBill(传输数据通道中包含维修养护单对象)<br>
    @author           Larry.Qin<br>
    @since					  2001-4-23 9:00<br>
    */
	public ctMaintainBill qryMaintainBill(ctMaintainBill CT_Input){
		ctMaintainBill CT_Bill = new ctMaintainBill();
		MaintainBill MB_Bill;
		Float	F_Temp;
		Integer I_Temp;
		String ST_Temp;
		Vector V_TempBill = new Vector();
		ctCondition CT_Condition = new ctCondition();
		ResultSet resSet;
		CMData data = new CMData();
		String ST_Sql="SELECT MAINTAIN_REC.MAINTAIN_SN,MAINTAIN_REC.MODEL_CODE,MAINTAIN_REC.GOODS_SN,MAINTAIN_REC.PAY_TYPE_ID,"+
		"MAINTAIN_REC.CURRENCY_CODE, MAINTAIN_REC.CUST_ID,MAINTAIN_REC.MAINTAIN_REASON,MAINTAIN_REC.MAINTAIN_TYPE,MAINTAIN_REC.MAINTAIN_ESTIMATE,"+
		"MAINTAIN_REC.MAINTAIN_MONEY_G,MAINTAIN_REC.MAINTAIN_STATUS,MAINTAIN_REC.MAINTAIN_FARE,MAINTAIN_REC.MAINTAIN_MARK,MODEL.MODEL_NAME "+
		"FROM MAINTAIN_REC,MODEL  WHERE MAINTAIN_REC.MODEL_CODE=MODEL.MODEL_CODE AND MAINTAIN_REC.";
		try{
			if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CT_Bill.i_result = CM_ERROR;
			CT_Bill.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Bill;
		}
			for(int i=0; i<CT_Input.V_MaintainBill.size();i++){
				CT_Condition = (ctCondition)CT_Input.V_MaintainBill.elementAt(i);
			}
			ST_Sql=ST_Sql+CM_getColumnName("MAINTAIN",CT_Condition.ST_ColumnId) + " "+CT_Condition.ST_ConditionValue +" "+CM_setSQLString(CT_Condition.ST_Value);
			CM_Log(ST_Sql);
			resSet = data.DBSelect(ST_Sql);
			CM_Log("SElECT OK!");
			if(resSet.next()){
				MB_Bill = new MaintainBill();
				MB_Bill.setMaintainsn(resSet.getString("MAINTAIN_SN"));
				CM_Log("1");
				MB_Bill.setModelcode(resSet.getString("MODEL_CODE"));
				CM_Log("1");
				MB_Bill.setBarCode(resSet.getString("GOODS_SN"));
				CM_Log("1");
				MB_Bill.setPayType(resSet.getString("PAY_TYPE_ID"));
				CM_Log("1");
				MB_Bill.setCurrencyType(resSet.getString("CURRENCY_CODE"));
				CM_Log("1");
				MB_Bill.setCustId(resSet.getString("CUST_ID"));
				CM_Log("1");
				MB_Bill.setMaintainReason(resSet.getString("MAINTAIN_REASON"));
				CM_Log("1");
				MB_Bill.setMaintainType(resSet.getString("MAINTAIN_TYPE"));
				CM_Log("1");
				ST_Temp = resSet.getString("MAINTAIN_ESTIMATE");
				F_Temp = (ST_Temp != null)?new Float(ST_Temp):null;
				MB_Bill.setBudGet(F_Temp);
				CM_Log("1");
				ST_Temp = resSet.getString("MAINTAIN_MONEY_G");
				F_Temp = (ST_Temp != null)?new Float(ST_Temp):null;
				MB_Bill.setBail(F_Temp);
				CM_Log("1");
				ST_Temp = resSet.getString("MAINTAIN_STATUS");
				I_Temp = (ST_Temp != null)?new Integer(ST_Temp):null;
				MB_Bill.setMaintainStatus(I_Temp);
				CM_Log("1");
				ST_Temp = resSet.getString("MAINTAIN_FARE");
				F_Temp = (ST_Temp != null)?new Float(ST_Temp):null;
				MB_Bill.setMaintainFare(F_Temp);
				CM_Log("1");
				MB_Bill.setRemark(resSet.getString("MAINTAIN_MARK"));
				CM_Log("1");
				MB_Bill.setGoodsName(resSet.getString("MODEL_NAME"));
				CM_Log("1");
				V_TempBill.addElement(MB_Bill);
				while(resSet.next()){
					MB_Bill = new MaintainBill();
				MB_Bill.setMaintainsn(resSet.getString("MAINTAIN_SN"));
				CM_Log("1");
				MB_Bill.setModelcode(resSet.getString("MODEL_CODE"));
				CM_Log("1");
				MB_Bill.setBarCode(resSet.getString("GOODS_SN"));
				CM_Log("1");
				MB_Bill.setPayType(resSet.getString("PAY_TYPE_ID"));
				CM_Log("1");
				MB_Bill.setCurrencyType(resSet.getString("CURRENCY_CODE"));
				CM_Log("1");
				MB_Bill.setCustId(resSet.getString("CUST_ID"));
				CM_Log("1");
				MB_Bill.setMaintainReason(resSet.getString("MAINTAIN_REASON"));
				CM_Log("1");
				MB_Bill.setMaintainType(resSet.getString("MAINTAIN_TYPE"));
				CM_Log("1");
				ST_Temp = resSet.getString("MAINTAIN_ESTIMATE");
				F_Temp = (ST_Temp != null)?new Float(ST_Temp):null;
				MB_Bill.setBudGet(F_Temp);
				CM_Log("1");
				ST_Temp = resSet.getString("MAINTAIN_MONEY_G");
				F_Temp = (ST_Temp != null)?new Float(ST_Temp):null;
				MB_Bill.setBail(F_Temp);
				CM_Log("1");
				ST_Temp = resSet.getString("MAINTAIN_STATUS");
				I_Temp = (ST_Temp != null)?new Integer(ST_Temp):null;
				MB_Bill.setMaintainStatus(I_Temp);
				CM_Log("1");
				ST_Temp = resSet.getString("MAINTAIN_FARE");
				F_Temp = (ST_Temp != null)?new Float(ST_Temp):null;
				MB_Bill.setMaintainFare(F_Temp);
				CM_Log("1");
				MB_Bill.setRemark(resSet.getString("MAINTAIN_MARK"));
				CM_Log("1");
				MB_Bill.setGoodsName(resSet.getString("MODEL_NAME"));
				CM_Log("1");
				V_TempBill.addElement(MB_Bill);
				}
				}else{
				CT_Bill.i_result = CM_ERROR;
				CT_Bill.ST_ErrorMsg=CM_getSysMsg("E36");
				return CT_Bill;
			}

			//返回商品名称和客户名称
			for(int i=0;i<V_TempBill.size();i++){
				MB_Bill = (MaintainBill)V_TempBill.elementAt(i);
				ST_Sql = "SELECT MODEL_CODE,MODEL_NAME,MODEL_TYPE FROM V_ALL_GOODS WHERE "+
    										 " CODE = " + CM_setSQLString(MB_Bill.getBarCode()) + "";
    		resSet = data.DBSelect(ST_Sql);
    		CM_Log(ST_Sql);
    		while(resSet.next()){
    			MB_Bill.setGoodsName(resSet.getString("MODEL_NAME"));
    			CM_Log("Model Name:"+MB_Bill.getGoodsName());
    		}
    		ST_Sql="SELECT CUST_NAME FROM CUSTOMER WHERE "+
    		" CUST_ID = "+CM_setSQLString(MB_Bill.getCustId());
    		resSet = data.DBSelect(ST_Sql);
    		CM_Log(ST_Sql);
    		while(resSet.next()){
    			MB_Bill.setCustName(resSet.getString("CUST_NAME"));
    			CM_Log("Cust Name:"+MB_Bill.getCustName());
    		}
    		CT_Bill.V_MaintainBill.addElement(MB_Bill);
			}

		}catch(SQLException e){
			CT_Bill.i_result = CM_ERROR;
			CT_Bill.ST_ErrorMsg=CM_getSysMsg("E39");
			return CT_Bill;
		}
		CT_Bill.i_result = CM_OK;
		//CT_Bill.ST_ErrorMsg=data.getDBError();
		return CT_Bill;
	}


	/**
    描述             : qryMaintainBill<br>
                      提交维修养护单资料<br>
    								  查找交易信息<br>
    @param            ctMaintainBill(传输数据通道中包含维修养护单对象)<br>
    									CT_Input
    @return           ctMaintainBill(传输数据通道中包操作成功或失败的标志)<br>
    @author           Larry.Qin<br>
    @since					  2001-4-23 9:00<br>
    */
	public ctMaintainBill AddSubmit(ctMaintainBill CT_Input){
		MaintainBill MB_Bill = new MaintainBill();
		ctMaintainBill CT_Bill = new ctMaintainBill();
		CMData data = new CMData();
		ResultSet resSet;
		String ST_Sql;
		if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CT_Bill.i_result = CM_ERROR;
			CT_Bill.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Bill;
		}
		CT_Bill = Add(CT_Input);
		if(CT_Bill.i_result  == CM_ERROR){
			CT_Bill.i_result = CM_ERROR;
			CT_Bill.ST_ErrorMsg=CT_Bill.ST_ErrorMsg;
			return CT_Bill;
		}
		if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CT_Bill.i_result = CM_ERROR;
			CT_Bill.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Bill;
		}
		for(int i=0;i<CT_Bill.V_MaintainBill.size();i++){
			MB_Bill = (MaintainBill)CT_Bill.V_MaintainBill.elementAt(i);
			ST_Sql="SELECT SEQ_MAINTAIN.NEXTVAL FROM DUAL";
			CM_Log(ST_Sql);
			resSet = data.DBSelect(ST_Sql);
			try{
				if (resSet == null) {
					CT_Bill.i_result=CM_ERROR;
					CT_Bill.ST_ErrorMsg=CM_getSysMsg("E51");
					return CT_Bill;
				}
				while(resSet.next()){
					MB_Bill.setMaintainsn(resSet.getString("NEXTVAL"));
				}
			}catch(SQLException e){
				data.DBClose();
				CT_Bill.i_result = CM_ERROR;
				return CT_Bill;
			}
			if(MB_Bill.Insert(data) != CM_OK){
				CT_Bill.i_result = CM_ERROR;
				CT_Bill.ST_ErrorMsg=CM_getSysMsg("E35");
				return CT_Bill;
			}
		}
		data.DBCommit();
		data.DBClose();
		CT_Bill.i_result = CM_OK;
		return CT_Bill;
	}

	/**
    描述             : qryMaintainBill<br>
                     根据输入信息返回客户信息和商品资料<br>
    @param            ctMaintainBill(传输数据通道中包含查询条件对象)<br>
    									CT_Input
    @return           ctMaintainBill(传输数据通道中包含维修养护单对象)<br>
    @author           Larry.Qin<br>
    @since					  2001-4-23 9:00<br>
    */
	public ctMaintainBill Add(ctMaintainBill CT_Input){
		MaintainBill MB_Bill = new MaintainBill();
		ResultSet resSet;
		String ST_Sql="";
		CMData data = new CMData();
		ctMaintainBill CT_Bill = new ctMaintainBill();
		if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			//data.DBRollback();
			CT_Bill.i_result = CM_ERROR;
			CT_Bill.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Bill;
		}
		try{
			for(int i=0;i<CT_Input.V_MaintainBill.size();i++){
				CM_Log("size");
				MB_Bill =(MaintainBill)CT_Input.V_MaintainBill.elementAt(i);
				CM_Log(CM_setSQLString(MB_Bill.getBarCode()));
			}
			ST_Sql = "SELECT MODEL_CODE,MODEL_NAME,MODEL_TYPE FROM V_ALL_GOODS WHERE "+
											 " CODE = " + CM_setSQLString(MB_Bill.getBarCode()) + "";
											 CM_Log(ST_Sql);
			resSet = data.DBSelect(ST_Sql);
			if (resSet.next()){
				MB_Bill.setGoodsName(resSet.getString("MODEL_NAME"));
				MB_Bill.setModelcode(resSet.getString("MODEL_CODE"));
				CM_Log(MB_Bill.getModelcode());
			}else{
				data.DBClose();
				CM_Log("to 1");
				CT_Bill.i_result=CM_ERROR;
				CT_Bill.ST_ErrorMsg=CM_getSysMsg("E44");
				return CT_Bill;
			}

			ST_Sql="SELECT CUST_NAME FROM CUSTOMER WHERE "+
			"IF_DELETE="+CM_setSQLString(new Integer(CM_UNDELETED))+"AND CUST_ID = "+CM_setSQLString(MB_Bill.getCustId());
			CM_Log(ST_Sql);
			resSet = data.DBSelect(ST_Sql);
			if (resSet.next()){
				MB_Bill.setCustName(resSet.getString("CUST_NAME"));
			}else{
				data.DBClose();
				CT_Bill.i_result=CM_ERROR;
				CM_Log("to 2");
				CT_Bill.ST_ErrorMsg=CM_getSysMsg("E34");
				return CT_Bill;
			}
	}catch(SQLException e){
			data.DBClose();
			CT_Bill.i_result = CM_ERROR;
			return CT_Bill;
		}
		data.DBClose();
		CT_Bill.i_result = CM_OK;
		CT_Bill.V_MaintainBill.addElement(MB_Bill);
		return CT_Bill;
	}

	public ctMaintainBill Update(ctMaintainBill CT_Input){
		MaintainBill MB_Bill = new MaintainBill();
		ResultSet resSet;
		String ST_Sql="";
		CMData data = new CMData();
		ctMaintainBill CT_Bill = new ctMaintainBill();
		if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			//data.DBRollback();
			CT_Bill.i_result = CM_ERROR;
			CT_Bill.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Bill;
		}
		CM_Log("Vector size is:"+CT_Input.V_MaintainBill.size());
		for(int i=0;i<CT_Input.V_MaintainBill.size();i++)
		{

		MB_Bill = (MaintainBill)CT_Input.V_MaintainBill.elementAt(i);

		CM_Log("Payment type is:"+MB_Bill.getPayType());
		CM_Log("CurrentType type is:"+MB_Bill.getCurrencyType());
		CM_Log("Fare type is:"+MB_Bill.getMaintainFare());
		CM_Log("MaintianFare type is:"+MB_Bill.getMaintainsn());

		ST_Sql = "UPDATE MAINTAIN_REC SET "+
		" PAY_TYPE_ID="				+ CM_setSQLString(MB_Bill.getPayType())   			+ "," +
		" MAINTAIN_STATUS="				+ CM_setSQLString(new Integer(CM_YES))   			+ "," +
		" CURRENCY_CODE="			+ CM_setSQLString(MB_Bill.getCurrencyType())   + "," +
		" MAINTAIN_FARE="			+ CM_setSQLString(MB_Bill.getMaintainFare())   	+
		" WHERE MAINTAIN_STATUS=-1 AND MAINTAIN_SN=" + CM_setSQLString(MB_Bill.getMaintainsn());

		CM_Log(ST_Sql);

		if (data.DBExecute(ST_Sql) != CM_OK){
			data.DBRollback();
			data.DBClose();
			CT_Bill.i_result=CM_ERROR;
			CM_Log("to 2");
			CT_Bill.ST_ErrorMsg=CM_getSysMsg("E37");
			return CT_Bill;
			}

		}
		data.DBCommit();
		data.DBClose();

		CT_Bill.i_result = CM_OK;

		return CT_Bill;

		}

}
