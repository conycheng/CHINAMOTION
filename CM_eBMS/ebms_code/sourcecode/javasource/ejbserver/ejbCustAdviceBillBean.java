/**
 *                                                                                          
 *     	Class Name      : ejbCustomerBean.class<br>  			                                       
 *      Parent Class    : CMCEjb.class<br>                                                
 *      Related Class   : ReturnValue.class<br>
 *												CMData.class<br>
 *												GoodsItem.class<br>
 *												PaymentItem.class<br>
 *												SalesPlan.class<br>                                                                 
 *											:	AccountDetai.class<br>
 *												CommSet.class<br>
 *      Description     : 这是一个客户的Session Bean对象，其中包括客户资料维护的几个处理过程<br>						     
 *      Methods         : getDetailInfo(ReturnValue) return ReturnValue.<br>
 *												doPayment(ReturnValue) return ReturnValue.<br>
 *												PaymentSubmit(ReturnValue) return ReturnValue.<br>		
 *      Creator         : Larry.Qin<br>                                                        
 *      Create Date     : 2001-04-10<br>                                                       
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
import javax.ejb.*;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.customer.*;
import cm.ebms.cmc.cmcbusobj.customer.personal.*;
public class ejbCustAdviceBillBean extends CMCEjb implements javax.ejb.SessionBean {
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
    Name             : Add<br>
    Function         : Add a CustAdviceBill into databse;<br>
    Parameter        : CustAdviceBill<br>
    Return           : int;      success return DB_OK, failed return CM_ERROR;<br>
    Author           : Larry.Qin<br>
    Last Update Date : 20001-4-12 12:00<br>
    */
	public ctCustAdviceBill Add(CustAdviceBill CAB_Input){
		CMData data = new CMData();
		String ST_Sql="";
		ctCustAdviceBill CAB_Return = new  ctCustAdviceBill();
		ResultSet resSet;
		//连接数据库，如果失败则返回；
		if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CAB_Return.i_result = CM_ERROR;
			CAB_Return.ST_ErrorMsg=CM_getSysMsg("E42");
			return CAB_Return;
		}
		
		ST_Sql="SELECT CUST_NAME FROM CUSTOMER WHERE "+
		"IF_DELETE="+CM_setSQLString(new Integer(CM_UNDELETED))+"AND CUST_ID = "+CM_setSQLString(CAB_Input.getCustID());
		CM_Log(ST_Sql);
		resSet = data.DBSelect(ST_Sql);
	try{
		if (resSet.next()){
			//
		}else{
			data.DBClose();
			CAB_Return.i_result=CM_ERROR;
			CM_Log("to 2");
			CAB_Return.ST_ErrorMsg=CM_getSysMsg("E34");
			return CAB_Return;
		}
	}catch (SQLException e){
			data.DBClose();
			CAB_Return.i_result=CM_ERROR;
			CM_Log("to 2");
			CAB_Return.ST_ErrorMsg=CM_getSysMsg("E34");
			return CAB_Return;
		}
		
		if (CAB_Input.Insert(data) != CM_OK){
			data.DBRollback();
			data.DBClose();
			CAB_Return.i_result = CM_ERROR;
			CAB_Return.ST_ErrorMsg=CM_getSysMsg("E63");
			return CAB_Return;
		}else {
			data.DBCommit();
			data.DBClose();
			CAB_Return.i_result = CM_OK;
			CAB_Return.ST_ErrorMsg="操作成功！";
			return CAB_Return;
		}
	}
	
	
	
	
	/**
    Name             : qryCustomer<br>
    Function         : Query a Customer information;<br>
    Parameter        : ctCustAdviceBill<br>
    Return           : ctCustAdviceBill;<br>
    Author           : Larry.Qin<br>
    Last Update Date : 20001-4-12 12:00<br>
    **/
	public ctCustAdviceBill qryCustomer(ctCustAdviceBill CT_Input){
		CMData data = new CMData();
		ctCondition CT_Value = new ctCondition();
		ctCustAdviceBill CC_Customer = new ctCustAdviceBill();
		PersonalCustomer PC_Customer;
		ResultSet resSet;
		String ST_Sql="";
		if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CC_Customer.i_result = CM_ERROR;
			CC_Customer.ST_ErrorMsg=CM_getSysMsg("E42");
			return CC_Customer;
		}
		for(int i=0;i<CT_Input.V_BillInfo.size();i++){
			CT_Value = (ctCondition)CT_Input.V_BillInfo.elementAt(i);
		}
		ST_Sql="SELECT CUST_ID,CUST_MEMB_ID,CUST_NAME.CUST_SEX,CUST_AGE,CUST_TELE,CUST_TRAN_TYPE,CUST_TRAN_BILL,CUST_TRAN_COUNT,CUST_TRAN_AMOUNT"+
					 "CUST_MEM_DATE,CUST_ADDRESS,CUST_MARK,CUST_IDCARD,CUST_MARRIED,CUST_CAREER,IF_DELETE FROM CUSTOMER WHERE "+
					 CM_getColumnName("CUSTOMER",CT_Value.ST_ColumnId) +" = "+ CM_setSQLString(CT_Value.ST_Value);
		try{
			resSet = data.DBSelect(ST_Sql);
			if(resSet == null){
				data.DBCommit();
				data.DBClose();
				CC_Customer.i_result = CM_ERROR;
				return CC_Customer; 
			}
			while(resSet.next()){
				PC_Customer = new PersonalCustomer();
				PC_Customer.setID(resSet.getString("CUST_ID"));									//客户编号    
				PC_Customer.setMembID(resSet.getString("CUST_MEMB_ID"));				//会员编号		
				PC_Customer.setName(resSet.getString("CUST_NAME"));							//客户名称	  
				PC_Customer.setSex(resSet.getString("CUST_SEX"));								//客户性别   	
				PC_Customer.setAge(new Integer(resSet.getString("CUST_AGE")));	//客户年龄    
				PC_Customer.setTelNo(resSet.getString("CUST_TELE"));     				//联系电话 		
				PC_Customer.setMemDate(resSet.getString("CUST_MEM_DATE"));			//会员入会时间
				PC_Customer.setAddress(resSet.getString("CUST_ADDRESS"));				//会员住址    
				PC_Customer.setRemark(resSet.getString("CUST_MARK")); 					//备注        
				PC_Customer.setIDCard(resSet.getString("CUST_IDCARD")); 				//证件号码    
				PC_Customer.setMarried(resSet.getString("CUST_MARRIED"));				//是否结婚    
				PC_Customer.setCareer(resSet.getString("CUST_CAREER"));					//客户职业    
				CC_Customer.V_BillInfo.addElement(PC_Customer);
			}
		}catch(SQLException e){
			data.DBRollback();
			data.DBClose();
			CC_Customer.i_result = CM_ERROR;
			CC_Customer.ST_ErrorMsg=CM_getSysMsg("E64");
			return CC_Customer;
			}
		data.DBCommit();
		data.DBClose();
		CC_Customer.i_result = CM_OK;
		return CC_Customer;
	}
	
	
	
	
	
	public ctCustAdviceBill Delete(CustAdviceBill CAB_Bill){
		if (CAB_Bill == null) 
		CM_Log("parament is null");
		CM_Log("parament is not null");
		CMData data = new CMData();
		Integer I_Temp;
		String ST_Temp;
		ctCustAdviceBill CC_CustAdviceBill = new ctCustAdviceBill();
		if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CC_CustAdviceBill.i_result= CM_ERROR;
			CC_CustAdviceBill.ST_ErrorMsg=CM_getSysMsg("E42");
			return CC_CustAdviceBill;
		}
		CustAdviceBill PC_Customer = new CustAdviceBill();
		PC_Customer = CAB_Bill;
		CM_Log(CAB_Bill.getID().toString());
		
		if(PC_Customer.Delete(data) != CM_OK){
			data.DBRollback();
			data.DBClose();
			CC_CustAdviceBill.i_result= CM_ERROR;
			CC_CustAdviceBill.ST_ErrorMsg=CM_getSysMsg("E65");
			return CC_CustAdviceBill;
			
		} else{
			data.DBCommit();
			data.DBClose();
			CC_CustAdviceBill.i_result= CM_OK;
			//CC_CustAdviceBill.ST_ErrorMsg=data.getDBError();
			return CC_CustAdviceBill;
		}
	}
	
	
	
	private String CodeNameMap(ctCustomer CT_Input){
		ctCondition CT_Value = new ctCondition();
		int i_Position=0;
		for(int i=0;i<CT_Input.V_Customer.size();i++){
			CT_Value = (ctCondition)CT_Input.V_Customer.elementAt(i);
		}
		String[] ColumnName = {"CUST_ID","CUST_NAME"};
		i_Position= new Integer(CT_Value.ST_ColumnId).intValue();
		return ColumnName[i_Position];
	}
	
	
	
	public ctCustAdviceBill qryCustAdviceBill(ctCustAdviceBill CT_Input){
		Integer I_Temp;
		String ST_Temp;
		CMData data = new CMData();
		ctCondition CT_Value = new ctCondition();
		ctCustAdviceBill CC_CustAdviceBill = new ctCustAdviceBill();
		CustAdviceBill CAB_CustAdviceBill;
		ResultSet resSet;
		String ST_Sql="";
		//CT_Value=CT_Input;
		if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CC_CustAdviceBill.i_result= CM_ERROR;
			CC_CustAdviceBill.ST_ErrorMsg=CM_getSysMsg("E42");
			return CC_CustAdviceBill;
		}
		for(int i=0;i<CT_Input.V_BillInfo.size();i++){
			CT_Value = (ctCondition)CT_Input.V_BillInfo.elementAt(i);
		}
		ST_Sql="SELECT CUST_APPEAL_SN,CUST_ID,CUST_APPEAL_DATE,CUST_APPEAL_DEAL_DATE,CUST_APPEAL_IF_DEAL,CUST_APPEAL_CONTENT,CUST_APPEAL_ACCUSED,CUST_APPEAL_MARK,CUST_APPEAL_ADDRESS,CUST_APPEAL_NAME"+
					 " FROM CUST_APPEAL WHERE "+
					 CM_getColumnName("CustAdviceBill",CT_Value.ST_ColumnId) +" "+CT_Value.ST_ConditionValue+" "+ CM_setSQLString(CT_Value.ST_Value);
		CM_Log(ST_Sql);
		try{
			resSet = data.DBSelect(ST_Sql);
			CM_Log(data.getDBError());
			if(resSet == null){
				data.DBCommit();
				data.DBClose();
				CC_CustAdviceBill.i_result = CM_ERROR;
				CC_CustAdviceBill.ST_ErrorMsg=CM_getSysMsg("E64");
				CM_Log("to null");
				return CC_CustAdviceBill; 
			}
			while(resSet.next()){
				CM_Log("to while");
				CAB_CustAdviceBill = new CustAdviceBill();
				ST_Temp = resSet.getString("CUST_APPEAL_SN");
				I_Temp = (ST_Temp != null)?new Integer(ST_Temp):null;
				CAB_CustAdviceBill.setID(I_Temp);											//投诉单号
				CAB_CustAdviceBill.setCustID(resSet.getString("CUST_ID"));													//客户编号    
				CAB_CustAdviceBill.setAppealDate(resSet.getString("CUST_APPEAL_DATE"));							//会员编号		
				CAB_CustAdviceBill.setDealDate(resSet.getString("CUST_APPEAL_DEAL_DATE"));					//客户名称	  
				ST_Temp = resSet.getString("CUST_APPEAL_IF_DEAL");
				I_Temp = (ST_Temp != null)?new Integer(ST_Temp):null;
				CAB_CustAdviceBill.setFlag(I_Temp);								//客户性别   	
				CAB_CustAdviceBill.setReason((resSet.getString("CUST_APPEAL_CONTENT")));						//客户年龄    
				CAB_CustAdviceBill.setPerson(resSet.getString("CUST_APPEAL_ACCUSED"));     					//联系电话 		
				CAB_CustAdviceBill.setRemark(resSet.getString("CUST_APPEAL_MARK"));									//会员入会时间
				CAB_CustAdviceBill.setAddress(resSet.getString("CUST_APPEAL_ADDRESS"));							//会员住址    
				CAB_CustAdviceBill.setCustName(resSet.getString("CUST_APPEAL_NAME")); 							//备注          
				CC_CustAdviceBill.V_BillInfo.addElement(CAB_CustAdviceBill);
			}
		}catch(SQLException e){
			data.DBCommit();
			data.DBClose();
			CC_CustAdviceBill.i_result = CM_ERROR;
			CC_CustAdviceBill.ST_ErrorMsg=CM_getSysMsg("E64");
			return CC_CustAdviceBill;
			}
		data.DBCommit();
		data.DBClose();
		CC_CustAdviceBill.i_result = CM_OK;
		CC_CustAdviceBill.ST_ErrorMsg=data.getDBError();
		return CC_CustAdviceBill;
	}
	
	public ctCustAdviceBill Update(CustAdviceBill CT_Input){
		CMData data = new CMData();
		ctCustAdviceBill CAB_Return = new  ctCustAdviceBill();
		if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CAB_Return.i_result = CM_ERROR;
			CAB_Return.ST_ErrorMsg=CM_getSysMsg("E42");
			return CAB_Return;
		}
		CustAdviceBill CAB_BillInfo = new CustAdviceBill();
		/*for(int i=0;i<CT_Input.V_BillInfo.size();i++){
			CAB_BillInfo = (CustAdviceBill)CT_Input.V_BillInfo.elementAt(i);
		}*/
		if(CT_Input.Update(data) != CM_OK){
			data.DBRollback();
			CAB_Return.i_result = CM_ERROR;
			CAB_Return.ST_ErrorMsg=CM_getSysMsg("E66");
			return CAB_Return;
		} else{
		data.DBCommit();
			data.DBClose();
			CAB_Return.i_result = CM_OK;
			return CAB_Return;
			
		}
	}
}
