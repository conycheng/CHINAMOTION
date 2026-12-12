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
 *      Methods         : Add(PersonalCustomer PC_Input)<br>
 *												qryCustomer(ctCustomer CT_Input)<br>
 *												Delete(String ST_Input)<br>		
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
/**
                                                                                           
	描述            :ejbCustomerBean.class<br>  			                                       
								  这个类用于客户资料管理<br>
	@author         Larry.Qin<br>                                                        
	@since     		  2001-03-30<br>       															         
	@version        1.0<br>                                                                                        
 */
public class ejbCustomerBean extends CMCEjb implements javax.ejb.SessionBean {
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
    描述             : Add<br>
                     增加一个客户资料<br>
    								  查找交易信息<br>
    @param            ctCustomer(传输数据通道中包含客户资料对象)<br>
    									CT_Input
    @return           ctCustomer(传输数据通道中包含操作成功或失败标志)<br>
    @author           Larry.Qin<br>
    @since					  20001-4-23 9:00<br>
    */
	public ctCustomer Add(PersonalCustomer PC_Input){
		CMData data = new CMData();
		String ST_Sql="";
		ResultSet resSet;
		ctCustomer CC_Customer = new ctCustomer();
		if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CC_Customer.i_result=CM_ERROR;
			CC_Customer.ST_ErrorMsg=CM_getSysMsg("E42");
			return CC_Customer;
		}
		ST_Sql="SELECT SEQ_CUST.NEXTVAL FROM DUAL";
		resSet = data.DBSelect(ST_Sql);
		try{
			if (resSet == null) {
				CC_Customer.i_result=CM_ERROR;
				CC_Customer.ST_ErrorMsg=CM_getSysMsg("E38");
				return CC_Customer;
			}
			while(resSet.next()){
				PC_Input.setID(resSet.getString("NEXTVAL"));
				CM_Log("The Sequence is: "+PC_Input.getID());
			}
		}catch(SQLException e){
			data.DBRollback();
			CC_Customer.i_result = CM_ERROR;
			CC_Customer.ST_ErrorMsg=CM_getSysMsg("E38");
			return CC_Customer;
		}
		
		
		if (PC_Input.Insert(data) == CM_OK){
			data.DBCommit();
			data.DBClose();
			CC_Customer.i_result=CM_OK;
			CC_Customer.ST_ErrorMsg="操作成功！";
			return CC_Customer;
		}else {
			data.DBCommit();
			data.DBClose();
			CC_Customer.i_result=CM_ERROR;
			CM_Log(data.getDBError());
			CC_Customer.ST_ErrorMsg=CM_getSysMsg("E31");
			return CC_Customer;
		}
	}
	/**
    描述             : Add<br>
                     增加一个客户资料<br>
    								  查找交易信息<br>
    @param            ctCustomer(传输数据通道中包含查询条件对象)<br>
    									CT_Input
    @return           ctCustomer(传输数据通道中包含查询结果)<br>
    @author           Larry.Qin<br>
    @since					  20001-4-23 9:00<br>
    */
	public ctCustomer qryCustomer(ctCustomer CT_Input){
		CMData data = new CMData();
		ctCondition CT_Value = new ctCondition();
		ctCustomer CC_Customer = new ctCustomer();
		PersonalCustomer PC_Customer;
		Integer I_Temp;
		String ST_Temp;
		ResultSet resSet;
		String ST_Sql="";
		int i_Flag=0;
		if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CC_Customer.i_result = CM_ERROR;
			CC_Customer.ST_ErrorMsg=CM_getSysMsg("E42");
			return CC_Customer;
		}
		for(int i=0;i<CT_Input.V_Customer.size();i++){
			CT_Value = (ctCondition)CT_Input.V_Customer.elementAt(i);
		}
		ST_Sql="SELECT CUST_ID,CUST_TYPE,CUST_MEMB_ID,CUST_NAME,CUST_SEX,CUST_AGE,CUST_TELE,CUST_TRAN_TYPE,CUST_TRAN_BILL,CUST_TRAN_COUNT,CUST_TRAN_AMOUNT,"+
					 "CUST_MEM_DATE,CUST_ADDRESS,CUST_MARK,CUST_IDCARD,CUST_MARRIED,CUST_CAREER,IF_DELETE FROM CUSTOMER WHERE "+
					 CM_getColumnName("CUSTOMER",CT_Value.ST_ColumnId) +" "+CT_Value.ST_ConditionValue + CM_setSQLString(CT_Value.ST_Value);
		CM_Log(ST_Sql);
		try{
			resSet = data.DBSelect(ST_Sql);
			while(resSet.next()){
				PC_Customer = new PersonalCustomer();
				PC_Customer.setID(resSet.getString("CUST_ID"));									//客户编号    
				PC_Customer.setMembID(resSet.getString("CUST_MEMB_ID"));				//会员编号		
				PC_Customer.setName(resSet.getString("CUST_NAME"));							//客户名称	  
				PC_Customer.setSex(resSet.getString("CUST_SEX"));								//客户性别 
				PC_Customer.setType(resSet.getString("CUST_TYPE"));							//客户类型   	
				ST_Temp = resSet.getString("CUST_AGE");
				I_Temp = (ST_Temp != null)?new Integer(ST_Temp):null;
				PC_Customer.setAge(I_Temp);																			//客户年龄    
				PC_Customer.setTelNo(resSet.getString("CUST_TELE"));     				//联系电话 		
				PC_Customer.setMemDate(resSet.getString("CUST_MEM_DATE"));			//会员入会时间
				PC_Customer.setAddress(resSet.getString("CUST_ADDRESS"));				//会员住址    
				PC_Customer.setRemark(resSet.getString("CUST_MARK")); 					//备注        
				PC_Customer.setIDCard(resSet.getString("CUST_IDCARD")); 				//证件号码    
				PC_Customer.setMarried(resSet.getString("CUST_MARRIED"));				//是否结婚    
				PC_Customer.setCareer(resSet.getString("CUST_CAREER"));					//客户职业    
				CC_Customer.V_Customer.addElement(PC_Customer);
			}
		}catch(SQLException e){
			data.DBRollback();
			data.DBClose();
			CC_Customer.i_result = CM_ERROR;
			CC_Customer.ST_ErrorMsg=CM_getSysMsg("E32");
			return CC_Customer;
			}
		data.DBCommit();
		data.DBClose();
		CC_Customer.i_result = CM_OK;
		return CC_Customer;
	}
	
	/**
    描述             : Delete<br>
                     删除一个客户资料<br>
    								  查找交易信息<br>
    @param            ctCustomer(传输数据通道中包含查询条件对象)<br>
    									CT_Input
    @return           ctCustomer(传输数据通道中包含查询结果)<br>
    @author           Larry.Qin<br>
    @since					  20001-4-23 9:00<br>
    */
	public ctCustomer Delete(ctCustomer CT_Input){
		ctCustomer CC_Customer = new ctCustomer();
		ctCondition CT_Value = new ctCondition();
		String ST_Sql="";
		CMData data = new CMData();
		if (data.DBConnect() != CM_OK) {
			CC_Customer.i_result = CM_ERROR;
			CC_Customer.ST_ErrorMsg=CM_getSysMsg("E2");
			data.DBRollback();
			return CC_Customer;
		}
		for(int i=0;i<CT_Input.V_Customer.size();i++){
			CT_Value = (ctCondition)CT_Input.V_Customer.elementAt(i);
		}
		PersonalCustomer PC_Customer = new PersonalCustomer();
		ST_Sql="UPDATE  CUSTOMER SET IF_DELETE="+CM_setSQLString(new Integer(CM_DELETED))+" WHERE "+CM_getColumnName("CUSTOMER",CT_Value.ST_ColumnId) +" "+CT_Value.ST_ConditionValue +" "+ CM_setSQLString(CT_Value.ST_Value);
		CM_Log("The Update SQL is:"+ST_Sql);
		if(data.DBExecute(ST_Sql)== CM_OK){
			data.DBCommit();
			data.DBClose();
			CC_Customer.i_result = CM_OK;
			return CC_Customer;
		} else{
			data.DBRollback();
			data.DBClose();
			CC_Customer.i_result = CM_ERROR;
			CC_Customer.ST_ErrorMsg=CM_getSysMsg("E33");
			return CC_Customer;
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
	
}
