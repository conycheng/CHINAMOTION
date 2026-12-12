/**
 
      Class Name      					: ejbQueryPriceBean.class<br>
       Parent Class   					: CMCEjb.class<br>
       Related Class   					: QueryPrice.class<br>
 																	CMData.class<br>
 																	GoodsItem.class<br>
 																	PaymentItem.class<br>
 																	SalesPlan.class<br>
 																:	AccountDetai.class<br>
 																	CommSet.class<br>
       Description    					: 这个Session Bean用来进行询价登记的几个处理过程<br>
       Methods       					  : getDetailInfo(ReturnValue) return ReturnValue.<br>
 																	doPayment(ReturnValue) return ReturnValue.<br>
 																	PaymentSubmit(ReturnValue) return ReturnValue.<br>
       Creator      				    : Qinjunjun<br>
       Create Date  				    : 2001-03-30<br>
       Last Update   					  : <br>
       Programming Language     : Java<br>
       compiler       				  : JDK1.3<br>
       Version        				  : 1.0<br>
       Package        				  :<br>
       Remarks       					  :<br>
 
       Modification History<br>
               Programmer    Date      Amendments<br>
 
 
 
 
               .....
       Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.<br>
 */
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
                                                                                           
	描述            :ejbSalesBean.class<br>  			                                       
								  这个类用于询价登记处理<br>
	@author         Larry.Qin<br>                                                        
	@since     		  2001-03-30<br>       															         
	@version        1.0<br>                                                                                        
 */
public class ejbQueryPriceBean extends CMCEjb implements javax.ejb.SessionBean {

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
    描述              Add<br>
                      Add the QUERY_REG into database;<br>
                      增加一条询价登记信息
    @param         		ctQueryPrice<br>
    									RV_Input
    @return           ctQueryPrice<br>
    @author           Larry.Qin<br>
    @since						20001-4-13 16:00<br>
    */
	public ctQueryPrice Add(ctQueryPrice RV_Input){
		QueryPrice QP_PriceInformation = new QueryPrice();
		ctQueryPrice CC_QueryPrice = new ctQueryPrice();
		String ST_Sql="";
		ResultSet resSet;
		CMData data = new CMData();
		try{
			for(int i=0;i<RV_Input.V_QueryPrice.size();i++){
				QP_PriceInformation = (QueryPrice)RV_Input.V_QueryPrice.elementAt(i);
				;
				if (data.DBConnect() != 0) {
					System.out.println("Connect Error!");
					data.DBRollback();
					CC_QueryPrice.i_result=CM_ERROR;
					CC_QueryPrice.ST_ErrorMsg=data.getDBError();
					return CC_QueryPrice;
				}
				//根据商品的编码，从V_ALL_GOODS视图中查找商品的品类名称；
				ST_Sql="SELECT 	MODEL_NAME FROM V_ALL_GOODS WHERE MODEL_CODE="+CM_setSQLString(QP_PriceInformation.ST_ModelCode);
				resSet=data.DBSelect(ST_Sql);
				CM_Log(ST_Sql);
				//如果查找的结果集为空，则表示没有相应的商品，返回错误提示信息；
				if(resSet == null){
					CC_QueryPrice.i_result=CM_ERROR;
					CC_QueryPrice.ST_ErrorMsg=data.getDBError();
					CM_Log("resSet is null");
					return CC_QueryPrice;
				}
				//根据商品的外码填充商品的品类编码，商品类型和商品的参考价格
				while(resSet.next()){
					QP_PriceInformation.ST_ModelName=resSet.getString("MODEL_NAME");
				}
				ST_Sql="SELECT SEQ_BAK_MAC_REC.NEXTVAL FROM DUAL";
				resSet = data.DBSelect(ST_Sql);
				if (resSet == null) {
					CC_QueryPrice.i_result=CM_ERROR;
					CC_QueryPrice.ST_ErrorMsg="取备机序列号失败！";
					CM_Log("sequence is failed");
					return CC_QueryPrice;
				}
				while(resSet.next()){
					QP_PriceInformation.setSerialNo(new Integer(resSet.getString("NEXTVAL")));
				}
				ST_Sql="SELECT TO_CHAR(SYSDATE,'YYYY-MM-DD') AS TODAY  FROM DUAL";
				resSet = data.DBSelect(ST_Sql);
				CM_Log(ST_Sql);
				if (resSet == null) {
					CC_QueryPrice.i_result=CM_ERROR;
					CC_QueryPrice.ST_ErrorMsg="取系统时间失败！";
					return CC_QueryPrice;
				}
					while(resSet.next()){
						QP_PriceInformation.setValiateDate(resSet.getString("TODAY"));
						//QP_PriceInformation.setInputDate(resSet.getString("VALIDDATE"));
					}
					
				if(QP_PriceInformation.Insert(data) == CM_ERROR){
					CM_Log("insert error!");
					CC_QueryPrice.i_result=CM_ERROR;
					CC_QueryPrice.ST_ErrorMsg=data.getDBError();
					return CC_QueryPrice;
				}
			}
		}catch(SQLException e){
			data.DBRollback();
			CC_QueryPrice.i_result=CM_ERROR;
			CC_QueryPrice.ST_ErrorMsg=data.getDBError();
			return CC_QueryPrice;
		}
		data.DBCommit();
		CC_QueryPrice.i_result=CM_OK;
		CC_QueryPrice.ST_ErrorMsg=data.getDBError();
		return CC_QueryPrice;
	}



		/**
    Name             : modiQueryPrice<br>
    Function         : Query Information from QUERY_REG TABLE<br>
    Parameter        : ctCondition;<br>
    Return           : ctQueryPrice;<br>
    Author           : Larry.Qin<br>
    Last Update Date : 20001-4-13 16:00<br>
    */
	public ctQueryPrice modiQueryPrice(ctCondition RV_Input){
		QueryPrice QP_PriceInformation = new QueryPrice();
		ctQueryPrice CC_QueryPrice = new ctQueryPrice();
		CMData data = new CMData();
		String ST_Temp=null;
		Integer I_Temp;
		Float F_Temp;
		if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CC_QueryPrice.i_result=CM_ERROR;
			CC_QueryPrice.ST_ErrorMsg=data.getDBError();
			return CC_QueryPrice;
		}
		String ST_ConditionValue=CM_getColumnName("QUERYPRICE",RV_Input.ST_ColumnId) +" "+RV_Input.ST_ConditionValue +" "+ CM_setSQLString(RV_Input.ST_Value);
		ResultSet resSet;
		String ST_Sql="SELECT QUERY_REG.QUERY_REG_SN,QUERY_REG.PERS_USERNAME,QUERY_REG.STOR_ID,QUERY_REG.QUERY_REG_REAL_PRICE,QUERY_REG.QUERY_REG_HIGH_PRICE,QUERY_REG.QUERY_REG_LOW_PRICE,QUERY_REG.QUERY_REG_DATE,QUERY_REG.QUERY_REG_VALID_DATE,QUERY_REG.QUERY_REG_MARK,QUERY_REG.IF_DELETE,QUERY_REG.MODEL_CODE,MODEL.MODEL_NAME FROM QUERY_REG ,MODEL  WHERE QUERY_REG.MODEL_CODE= MODEL.MODEL_CODE AND ";
		ST_Sql=ST_Sql+"QUERY_REG."+ST_ConditionValue;
		CM_Log(ST_Sql);
		try{
			resSet = data.DBSelect(ST_Sql);
			if(resSet == null ){
				data.DBRollback();
				CC_QueryPrice.i_result=CM_ERROR;
				CC_QueryPrice.ST_ErrorMsg=data.getDBError();
				return CC_QueryPrice;
			}else{
				while(resSet.next()){
					QP_PriceInformation = new QueryPrice();
					ST_Temp = resSet.getString("QUERY_REG_SN");
					CM_Log("aaaa");
					I_Temp = (ST_Temp!=null)?new Integer(ST_Temp):null;
					QP_PriceInformation.I_SerialNo= I_Temp;
					QP_PriceInformation.ST_ModelCode=		resSet.getString("MODEL_CODE");
					CM_Log("1aaaa");
					QP_PriceInformation.ST_InputDate=		resSet.getString("QUERY_REG_DATE");
					CM_Log("2aaaa");
					QP_PriceInformation.ST_ModelName=		resSet.getString("MODEL_NAME");
					CM_Log("3aaaa");
					QP_PriceInformation.ST_ValiateDate=	resSet.getString("QUERY_REG_VALID_DATE");
					CM_Log("4aaaa");
					QP_PriceInformation.ST_Person=			resSet.getString("PERS_USERNAME");
					CM_Log("5aaaa");
					ST_Temp = resSet.getString("QUERY_REG_HIGH_PRICE");
					F_Temp = (ST_Temp!=null)?new Float(ST_Temp):null;
					QP_PriceInformation.F_MaxPrice=F_Temp;
					ST_Temp = resSet.getString("QUERY_REG_LOW_PRICE");
					F_Temp = (ST_Temp!=null)?new Float(ST_Temp):null;
					QP_PriceInformation.F_MinPrice=F_Temp;
					ST_Temp = resSet.getString("QUERY_REG_REAL_PRICE");
					F_Temp = (ST_Temp!=null)?new Float(ST_Temp):null;
					CM_Log("6aaaa");
					QP_PriceInformation.F_ActualPrice= F_Temp;
	        QP_PriceInformation.ST_Remark=			resSet.getString("QUERY_REG_MARK");
	        QP_PriceInformation.ST_Address=			resSet.getString("STOR_ID");
					CM_Log("7aaaa");
					CC_QueryPrice.V_QueryPrice.addElement(QP_PriceInformation);

				}
			}
		}catch(SQLException e){
			data.DBRollback();
			CC_QueryPrice.i_result=CM_ERROR;
			CC_QueryPrice.ST_ErrorMsg=data.getDBError();
			return CC_QueryPrice;
		}
		data.DBCommit();
		data.DBClose();
		CC_QueryPrice.i_result=CM_OK;
		CC_QueryPrice.ST_ErrorMsg=data.getDBError();
		CM_Log("GJHIOJTROHORHIOWIORG");
		return CC_QueryPrice;
	}

	/**
    Name             : modiSubmitbr>
    Function         : Submit the Modified data<br>
    Parameter        : ctQueryPrice;<br>
    Return           : ctQueryPrice;<br>
    Author           : Larry.Qin<br>
    Last Update Date : 20001-4-13 16:00<br>
    */
	public ctQueryPrice modiSubmit(ctQueryPrice RV_Input){
		QueryPrice QP_PriceInformation = new QueryPrice();
		ctQueryPrice CC_QueryPrice = new ctQueryPrice();
		String ST_Sql="";
		CMData data = new CMData();
		if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CC_QueryPrice.i_result=CM_ERROR;
			CC_QueryPrice.ST_ErrorMsg=data.getDBError();
			return CC_QueryPrice;
		}
		for(int i=0;i<RV_Input.V_QueryPrice.size();i++){
			QP_PriceInformation = (QueryPrice)RV_Input.V_QueryPrice.elementAt(i);
			if(QP_PriceInformation.Update(data) == CM_ERROR){
				data.DBRollback();
				CC_QueryPrice.i_result=CM_ERROR;
				CC_QueryPrice.ST_ErrorMsg=data.getDBError();
				return CC_QueryPrice;
			}
		}
		data.DBCommit();
		CC_QueryPrice.i_result=CM_OK;
		CC_QueryPrice.ST_ErrorMsg=data.getDBError();
		return CC_QueryPrice;
	}

	public ctQueryPrice QueryReport(ctQueryPrice CT_Input){
		String ST_Today="";
		String ST_Sql=" SELECT TO_CHAR(SYSDATE,'YYYY-MM-DD') SYSTIME FROM DUAL";
		ctQueryPrice CC_QueryPrice = new ctQueryPrice();
		QueryPrice QP_PriceInformation;
		ResultSet resSet;
		String ST_Temp=null;
		Integer I_Temp;
		Float F_Temp;
		CMData data = new CMData();
		String ST_StoreId="";
		for(int i=0;i<CT_Input.V_QueryPrice.size();i++){
			ST_StoreId = (String)CT_Input.V_QueryPrice.elementAt(i);
			CM_Log("<<<<<<<<<<<<<<<<<Store Id is>>>>>>>>>>>>>>>>>>>>>>>>"+ST_StoreId);
		}

		if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CC_QueryPrice.i_result=CM_ERROR;
			CC_QueryPrice.ST_ErrorMsg=data.getDBError();
			return CC_QueryPrice;
		}
		try{
			resSet=data.DBSelect(ST_Sql);
			if(resSet == null){
				System.out.println("Connect Error!");
				data.DBRollback();
				CC_QueryPrice.i_result=CM_ERROR;
				CC_QueryPrice.ST_ErrorMsg=data.getDBError();
				return CC_QueryPrice;
			}
			while(resSet.next()){
				ST_Today = resSet.getString("SYSTIME");
			}


			ST_Sql="SELECT QUERY_REG.QUERY_REG_SN,QUERY_REG.PERS_USERNAME,QUERY_REG.STOR_ID,QUERY_REG.QUERY_REG_REAL_PRICE,QUERY_REG.QUERY_REG_HIGH_PRICE,QUERY_REG.QUERY_REG_LOW_PRICE,QUERY_REG.QUERY_REG_DATE,QUERY_REG.QUERY_REG_VALID_DATE,QUERY_REG.QUERY_REG_MARK,QUERY_REG.IF_DELETE,QUERY_REG.MODEL_CODE,MODEL.MODEL_NAME FROM QUERY_REG ,MODEL  WHERE QUERY_REG.MODEL_CODE= MODEL.MODEL_CODE AND ";
			ST_Sql=ST_Sql+" TRUNC(QUERY_REG.QUERY_REG_DATE)="+CM_setSQLStringDate(ST_Today)+" AND QUERY_REG.STOR_ID= "+CM_setSQLString(ST_StoreId);
			CM_Log(ST_Sql);

			resSet = data.DBSelect(ST_Sql);
			if(resSet == null ){
				CC_QueryPrice.i_result=CM_ERROR;
				CC_QueryPrice.ST_ErrorMsg=data.getDBError();
				return CC_QueryPrice;
			}else{
				while(resSet.next()){
					QP_PriceInformation = new QueryPrice();
					ST_Temp = resSet.getString("QUERY_REG_SN");
					I_Temp = (ST_Temp!=null)?new Integer(ST_Temp):null;
					QP_PriceInformation.I_SerialNo= I_Temp;
					QP_PriceInformation.ST_ModelCode=		resSet.getString("MODEL_CODE");
					QP_PriceInformation.ST_InputDate=		resSet.getString("QUERY_REG_DATE");
					QP_PriceInformation.ST_ModelName=		resSet.getString("MODEL_NAME");
					QP_PriceInformation.ST_ValiateDate=	resSet.getString("QUERY_REG_VALID_DATE");
					QP_PriceInformation.ST_Person=			resSet.getString("PERS_USERNAME");
					ST_Temp = resSet.getString("QUERY_REG_HIGH_PRICE");
					F_Temp = (ST_Temp!=null)?new Float(ST_Temp):null;
					QP_PriceInformation.F_MaxPrice=F_Temp;
					ST_Temp = resSet.getString("QUERY_REG_LOW_PRICE");
					F_Temp = (ST_Temp!=null)?new Float(ST_Temp):null;
					QP_PriceInformation.F_MinPrice=F_Temp;
					ST_Temp = resSet.getString("QUERY_REG_REAL_PRICE");
					F_Temp = (ST_Temp!=null)?new Float(ST_Temp):null;
					QP_PriceInformation.F_ActualPrice= F_Temp;
	        QP_PriceInformation.ST_Remark=			resSet.getString("QUERY_REG_MARK");
	        QP_PriceInformation.ST_StoreId=			resSet.getString("STOR_ID");
					CC_QueryPrice.V_QueryPrice.addElement(QP_PriceInformation);

				}
			}
		}catch(SQLException e){
			data.DBRollback();
			CC_QueryPrice.i_result=CM_ERROR;
			CC_QueryPrice.ST_ErrorMsg=data.getDBError();
			return CC_QueryPrice;
		}
		data.DBCommit();
		data.DBClose();
		CC_QueryPrice.i_result=CM_OK;
		CC_QueryPrice.ST_ErrorMsg=data.getDBError();
		return CC_QueryPrice;
	}

}

