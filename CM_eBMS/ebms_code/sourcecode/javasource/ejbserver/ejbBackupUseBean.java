/**
 *                                                                                          
 *     	Class Name      : ejbBackupUseBean.class<br>  			                                       
 *      Parent Class    : CMCEjb.class<br>                                                
 *      Related Class   : Backup.class<br>
 *												CMData.class<br>
 *												GoodsItem.class<br>
 *												PaymentItem.class<br>
 *												SalesPlan.class<br>                                                                 
 *											:	AccountDetai.class<br>
 *												CommSet.class<br>
 *      Description     : 这是一个商品销售的Session Bean对象，其中包括商品销售的几个处理过程<br>						     
 *      Methods         : getDetailInfo(ReturnValue) return ReturnValue.<br>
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
	描述 :ejbBackupBean.clas(类名称)包含备机使用管理的几个处理过程
	@author   Larry.Qin
	@version  1.0
	@since  	2001-4-27 14:00
*/
public class ejbBackupUseBean extends CMCEjb implements javax.ejb.SessionBean {
	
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
    描述             : qryGoodsItem(方法名称)<br>
                     Query a record from backup_mac,if the record is not exits return;<br>
    								 在备机管理的表查找一条记录，判断如果记录不存在，则返回。<br>
    @param		        ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
    									CT_Input
    @return           ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
    @author           Larry.Qin<br>
    @since            2001-4-18 17:30
    **/
	public ctBackup qryGoodsItem(ctBackup CT_Input){
		CMData  data = new CMData();
		ctBackup CT_Backup = new ctBackup();
		Backup B_BackupInfo ;
		String ST_Temp=null;
		Integer I_Temp;
		ResultSet resSet;
		String ST_Sql;
		ctCondition CT_Cond = new ctCondition();
		//数据库连接
		if(data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CT_Backup.i_result = CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Backup;
		}
		for(int i=0;i<CT_Input.V_Backup.size();i++){
			CT_Cond =(ctCondition)CT_Input.V_Backup.elementAt(i);
		}
		
		ST_Sql = "SELECT BAK_MAC_SN,MODEL_CODE FROM BACKUP_MAC WHERE "+CM_getColumnName("BACKUP",CT_Cond.ST_ColumnId)+"="+CM_setSQLString(CT_Cond.ST_Value)+" AND BAK_MAC_STATUS="+CM_setSQLString(new Integer(CM_YES));
		resSet = data.DBSelect(ST_Sql);
		if (resSet == null) {
			CT_Backup.i_result=CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E61");
			return CT_Backup;
		}
		try{
			while(resSet.next()){
				B_BackupInfo = new Backup();			
				ST_Temp=resSet.getString("BAK_MAC_SN");
				I_Temp = (ST_Temp != null)?new Integer(ST_Temp):null;
				B_BackupInfo.setBillId(I_Temp);
				B_BackupInfo.setModelCode(resSet.getString("MODEL_CODE"));
				CT_Backup.V_Backup.addElement(B_BackupInfo);
			}
		}catch(SQLException e){
			data.DBClose();
			CT_Backup.i_result=CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E60");
			return CT_Backup;
		}
		data.DBClose();
		CT_Backup.i_result=CM_OK;
		//CT_Backup.ST_ErrorMsg="该备不存在或者是该备机已经借出";
		
		return CT_Backup;
	}
	
		
			
			
	/**
    描述            : Add(方法名称)<br>
                      Add the many BAK_MAC_REC record into database;<br>
    @param		        ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
    									CT_Input
    @return           ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
    @author           Larry.Qin<br>
    @since            2001-4-18 17:30
    */
	public ctBackup Add(ctBackup CT_Input){
		String ST_Temp=null;
		Integer I_Temp;
		CMData data = new CMData();
		Backup B_BackupInfo = new Backup();
		ctBackup CT_Backup = new ctBackup();
		String ST_Sql;
		ResultSet resSet;
		//数据库连接
		if(data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			//data.DBRollback();
			CT_Backup.i_result = CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Backup;
		}
		
		for(int i=0;i<CT_Input.V_Backup.size();i++){
			B_BackupInfo = (Backup)CT_Input.V_Backup.elementAt(i);
			//先查找该商品外码对应的备机编号，并判断该备机是否已经借出。
			//如果没有找到记录，则说明该备不存在或者是该备机已经借出。
			//返回错误信息
			ST_Sql = "SELECT BAK_MAC_SN,MODEL_CODE FROM BACKUP_MAC WHERE GOODS_SN="+CM_setSQLString(B_BackupInfo.ST_BarCode)
					+" AND BAK_MAC_STATUS="  +  
					CM_setSQLString(new Integer(CM_YES)) +
					"AND IF_DELETE<>"+CM_setSQLString(new Integer(CM_DELETED));
			resSet = data.DBSelect(ST_Sql);
			try{
				if (resSet.next()) {			
					ST_Temp=resSet.getString("BAK_MAC_SN");
					I_Temp = (ST_Temp != null)?new Integer(ST_Temp):null;
					B_BackupInfo.setBillId(I_Temp);
				}else{
					CT_Backup.i_result=CM_ERROR;
					CT_Backup.ST_ErrorMsg=CM_getSysMsg("E61");
					return CT_Backup;
				}
				//提取备机使用记录的序列号
				ST_Sql="SELECT SEQ_BAK_MAC_REC.NEXTVAL FROM DUAL";
				resSet = data.DBSelect(ST_Sql);
				if (resSet.next()){
					ST_Temp=resSet.getString("NEXTVAL");
					I_Temp = (ST_Temp != null)?new Integer(ST_Temp):null;
					B_BackupInfo.setSerialNo(I_Temp);
				}else
				 {
					data.DBClose();
					CT_Backup.i_result=CM_ERROR;
					CT_Backup.ST_ErrorMsg=CM_getSysMsg("E61");;
					return CT_Backup;
				}
				
			}catch(SQLException e){
				data.DBClose();
				CT_Backup.i_result=CM_ERROR;
				CT_Backup.ST_ErrorMsg=CM_getSysMsg("E60");
				return CT_Backup;
			}
			
			
			
			ST_Sql="INSERT INTO BAK_MAC_REC(BAK_MAC_SN,BAC_REC_SN,PERS_PERMIT_NAME,BAC_REC_TYPE,BAC_REC_REASON,BAC_REC_BORROW_DATE,BAC_REC_RETURN_DATE,BAC_REC_DEPOSIT,BAC_REC_BORROWER,BAC_REC_MARK) VALUES ("+
			CM_setSQLString(B_BackupInfo.getBillId())+","+				          
			CM_setSQLString(B_BackupInfo.getSerialNo())+","+				  
			CM_setSQLString(B_BackupInfo.getLendMan())+","+	                                   
			CM_setSQLString(B_BackupInfo.getOutType())+","+				      
			CM_setSQLString(B_BackupInfo.getReason())+","+				      
			CM_setSQLStringDate(B_BackupInfo.getOutDate())+","+		      
			CM_setSQLStringDate(B_BackupInfo.getReturnDate())+","+      
			CM_setSQLString(B_BackupInfo.getDeposit())+","+			      
			CM_setSQLString(B_BackupInfo.getLoanMan())+","+				      		      
			CM_setSQLString(B_BackupInfo.getRemark())+")";
			CM_Log(ST_Sql);
			if (data.DBExecute(ST_Sql) == CM_ERROR){
				data.DBRollback();
				data.DBClose();
				CT_Backup.i_result=CM_ERROR;
				CM_Log("DBError:"+data.getDBError());
				CT_Backup.ST_ErrorMsg=CM_getSysMsg("E62");
				return CT_Backup;
			}
		}
		data.DBCommit();
		data.DBClose();
		CT_Backup.i_result=CM_OK;
		CT_Backup.ST_ErrorMsg="操作成功！";
		return CT_Backup;
	}
	
	
			
	/**
    描述            : qryBackup(方法名称)<br>
                      Query Record from  database;<br>
                      查找备机记录<br>
    @param		        ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
    									CT_Input
    @return           ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
    @author           Larry.Qin<br>
    @since            2001-4-18 17:30
    */
	public ctBackup qryBackup(ctBackup CT_Input){
		ctBackup CT_Backup = new ctBackup();
		CMData data = new CMData();
		Backup B_BackupInfo;
		String ST_Sql;
		ResultSet resSet;
		String ST_Temp=null;
		Integer I_Temp;
		Float F_Temp;
		//数据库连接
		if(data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CT_Backup.i_result = CM_ERROR;
			CT_Backup.ST_ErrorMsg=data.getDBError();
			return CT_Backup;
		}
		ST_Sql="SELECT BACKUP_MAC.BAK_MAC_SN,BACKUP_MAC.MODEL_CODE,BACKUP_MAC.GOODS_SN,BACKUP_MAC.BAK_MAC_STATUS,MODEL.MODEL_NAME,BAK_MAC_REC.BAC_REC_SN,"+             
					"BAK_MAC_REC.PERS_DEAL_NAME,BAK_MAC_REC.CURRENCY_CODE,BAK_MAC_REC.PAY_TYPE_ID,BAK_MAC_REC.PERS_PERMIT_NAME,BAK_MAC_REC.BAC_REC_TYPE,"+
					"BAK_MAC_REC.BAC_REC_REASON,BAK_MAC_REC.BAC_REC_RETURN_DATE,BAK_MAC_REC.BAC_REC_BORROW_DATE,BAK_MAC_REC.BAC_REC_DEPOSIT,"+
					"BAK_MAC_REC.BAC_REC_BORROWER,BAK_MAC_REC.BAC_REC_MARK,BAK_MAC_REC.BAC_REC_RETURN_STATUS,BAK_MAC_REC.BAC_REC_MONEY"+
					" FROM BACKUP_MAC,MODEL,BAK_MAC_REC WHERE BACKUP_MAC.BAK_MAC_SN = BAK_MAC_REC.BAK_MAC_SN AND BACKUP_MAC.MODEL_CODE=MODEL.MODEL_CODE AND"+
					" BACKUP_MAC.GOODS_SN="+CM_setSQLString((String)CT_Input.V_Backup.elementAt(0));
		CM_Log(ST_Sql);
		resSet = data.DBSelect(ST_Sql);
		if(resSet == null){
			data.DBRollback();
			data.DBClose();
			CT_Backup.i_result = CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Backup;
		}
		try{
			while(resSet.next()){
				B_BackupInfo = new Backup();
				ST_Temp = resSet.getString("BAK_MAC_SN");
				CM_Log("aa");
				I_Temp = (ST_Temp != null)?new Integer(ST_Temp):null;
				B_BackupInfo.setBillId(I_Temp);																	           //备机单号；                   
				B_BackupInfo.setBarCode(resSet.getString("GOODS_SN"));					           //商品序列号：                 
				CM_Log("aa");
				ST_Temp = resSet.getString("BAC_REC_SN");
				I_Temp = (ST_Temp != null)?new Integer(ST_Temp):null;
				CM_Log("aa");
				B_BackupInfo.setSerialNo(I_Temp);																          //备机使用序列号；             
				B_BackupInfo.setModelCode(resSet.getString("MODEL_CODE"));		          //品类编号；                   
				CM_Log("aa");
				B_BackupInfo.setModelName(resSet.getString("MODEL_NAME"));		          //品类名称；                   
				//B_BackupInfo.setST_UserName();																	        //管理人；                     
				//B_BackupInfo.setI_Status;																				        //备机状态；                   
				//B_BackupInfo.setST_BakDate;																			        //备机时间；                   
				B_BackupInfo.setOutType(resSet.getString("BAC_REC_TYPE"));							//借出类型:                    
				CM_Log("aa");
				B_BackupInfo.setReason(resSet.getString("BAC_REC_REASON"));						//原因:  修理 故障 维护 遗失   
				CM_Log("aa");
				B_BackupInfo.setOutDate(resSet.getString("BAC_REC_BORROW_DATE"));			//借用日期:                    
				CM_Log("aa");
				B_BackupInfo.setReturnDate(resSet.getString("BAC_REC_RETURN_DATE"));		//归还期：                     
				CM_Log("aa");
				ST_Temp = resSet.getString("BAC_REC_DEPOSIT");
				F_Temp = (ST_Temp != null)?new Float(ST_Temp):null;
				B_BackupInfo.setDeposit(F_Temp);																					// 押金：                      
				CM_Log("aa");
				B_BackupInfo.setBorrowMan(resSet.getString("BAC_REC_BORROWER"));													//借用人:                      
				CM_Log("aa");
				B_BackupInfo.setLendMan(resSet.getString("PERS_PERMIT_NAME"));														//批借人:；                    
				//B_BackupInfo.setST_Remark;			//备注信息；       
				//B_BackupInfo.setST_ReturnType;	
				//B_BackupInfo.setST_PaymentType;
				//B_BackupInfo.setST_PaymentMode;    
				CT_Backup.V_Backup.addElement(B_BackupInfo);
			}
		}catch(SQLException e){
			data.DBClose();
			CT_Backup.i_result = CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E60");
			return CT_Backup;
		}
		 CT_Backup.i_result= CM_OK;
		 CT_Backup.ST_ErrorMsg="操作成功！";
		 return CT_Backup;
	}
	
	
	
	
	/**
    描述             : UpdateSubmit(方法名称)<br>
                     客户还机管理;<br>
    @param		        ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
    									CT_Input
    @return           ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
    @author           Larry.Qin<br>
    @since            2001-4-18 17:30
    **/
	public ctBackup  UpdateSubmit(ctBackup CT_Input){
		ctBackup CT_Backup = new ctBackup();
		Backup B_BackupInfo;
		String ST_Sql="";
		CM_Log("dd");
		CMData data = new CMData();
		//数据库连接
		if(data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CT_Backup.i_result = CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Backup;
		}
		for(int i=0;i<CT_Input.V_Backup.size();i++){
			B_BackupInfo = new Backup();
			B_BackupInfo = (Backup)CT_Input.V_Backup.elementAt(i);
			ST_Sql="UPDATE BAK_MAC_REC SET "+
						"PAY_TYPE_ID="+CM_setSQLString(B_BackupInfo.ST_PaymentMode)+","+
						" CURRENCY_CODE="+CM_setSQLString(B_BackupInfo.ST_PaymentType)+","+
						" BAC_REC_RETURN_STATUS="+CM_setSQLString(B_BackupInfo.ST_ReturnType)+","+
						" BAC_REC_MONEY="+CM_setSQLString(B_BackupInfo.F_Payment)+
						" WHERE BAK_MAC_SN= "+CM_setSQLString(B_BackupInfo.I_BillId)+" AND "+
						" BAC_REC_SN= " +CM_setSQLString(B_BackupInfo.I_SerialNo);
						CM_Log(ST_Sql);
			if(data.DBExecute(ST_Sql) == CM_ERROR){
				CT_Backup.i_result = CM_ERROR;
				CT_Backup.ST_ErrorMsg=CM_getSysMsg("E63");
				return CT_Backup;
			}
		}
		data.DBCommit();
		data.DBClose();
		CT_Backup.i_result = CM_OK;
		//CT_Backup.ST_ErrorMsg="数据库取值错误！";
		return CT_Backup;
	}
	
	/**
    描述             : qtyBackupDetail(方法名称)<br>
                     查询备机详细信息;<br>
    @param		        ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
    									CT_Input
    @return           ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
    @author           Larry.Qin<br>
    @since            2001-4-18 17:30
    **/
	public ctBackup qtyBackupDetail(ctBackup CT_Input){
		CMData data = new CMData();
		Backup B_BackupInfo = new Backup();
		ctBackup CT_Backup = new ctBackup();
		String ST_Sql;
		ResultSet resSet;
		String ST_Temp=null;
		Integer I_Temp;
		Float F_Temp;
		ctCondition CT_Condition = new ctCondition();
		//数据库连接
		if(data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			data.DBRollback();
			CT_Backup.i_result = CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Backup;
		}
		for(int i=0;i<CT_Input.V_Backup.size();i++){
			CT_Condition =(ctCondition)CT_Input.V_Backup.elementAt(i);
		}
		
		ST_Sql="SELECT BAK_MAC_REC.BAK_MAC_SN,BAK_MAC_REC.BAC_REC_SN,BAK_MAC_REC.PERS_DEAL_NAME,BAK_MAC_REC.CURRENCY_CODE,BAK_MAC_REC.PAY_TYPE_ID,BAK_MAC_REC.PERS_PERMIT_NAME,BAK_MAC_REC.BAC_REC_TYPE,BAK_MAC_REC.BAC_REC_REASON,BAK_MAC_REC.BAC_REC_RETURN_DATE,BAK_MAC_REC.BAC_REC_DEPOSIT,BAK_MAC_REC.BAC_REC_BORROWER,"+       
					"BAK_MAC_REC.BAC_REC_MARK,BAK_MAC_REC.BAC_REC_RETURN_STATUS,BAK_MAC_REC.BAC_REC_MONEY,BAK_MAC_REC.BAC_REC_BORROW_DATE,BACKUP_MAC.GOODS_SN FROM BACKUP_MAC,BAK_MAC_REC WHERE BACKUP_MAC.BAK_MAC_SN = BAK_MAC_REC.BAK_MAC_SN AND BACKUP_MAC."+    
		      CM_getColumnName("BACKUP",CT_Condition.ST_ColumnId)+"="+CM_setSQLString(CT_Condition.ST_Value);
		CM_Log(ST_Sql);
		resSet = data.DBSelect(ST_Sql);
		if(resSet == null){
			CT_Backup.i_result = CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Backup;
		}
		try{
			while(resSet.next()){
				B_BackupInfo = new Backup();
				CM_Log("cc");
				ST_Temp = resSet.getString("BAK_MAC_SN");
				I_Temp = (ST_Temp != null)?new Integer(ST_Temp):null;
				B_BackupInfo.setBillId(I_Temp);																	           //备机单号；                   
				CM_Log("cc");
				B_BackupInfo.setBarCode(resSet.getString("GOODS_SN"));					           //商品序列号：                 
				ST_Temp = resSet.getString("BAC_REC_SN");
				CM_Log("cc");
				I_Temp = (ST_Temp != null)?new Integer(ST_Temp):null;
				B_BackupInfo.setSerialNo(I_Temp);																          //备机使用序列号；             
				//B_BackupInfo.setModelCode(resSet.getString("MODEL_CODE"));		          //品类编号；                   
				//B_BackupInfo.setModelName(resSet.getString("MODEL_NAME"));		          //品类名称；                   
				B_BackupInfo.setLoanMan(resSet.getString("PERS_DEAL_NAME"));																//管理人；                     
				CM_Log("cc");
				//B_BackupInfo.setI_Status;																				       	  //备机状态；                   
				//B_BackupInfo.setST_BakDate;																			       	  //备机时间；                   
				B_BackupInfo.setOutType(resSet.getString("BAC_REC_TYPE"));								//借出类型:                    
				CM_Log("cc");
				B_BackupInfo.setReason(resSet.getString("BAC_REC_REASON"));						  	//原因:  修理 故障 维护 遗失   
				CM_Log("cc");
				B_BackupInfo.setOutDate(resSet.getString("BAC_REC_BORROW_DATE"));			  	//借用日期:                    
				CM_Log("cc");
				B_BackupInfo.setReturnDate(resSet.getString("BAC_REC_RETURN_DATE"));			//归还期：                     
				CM_Log("cc");
				ST_Temp = resSet.getString("BAC_REC_DEPOSIT");
				F_Temp = (ST_Temp != null)?new Float(ST_Temp):null;
				B_BackupInfo.setDeposit(F_Temp);																					// 押金：                      
				B_BackupInfo.setBorrowMan(resSet.getString("BAC_REC_BORROWER"));														//借用人:                      
				CM_Log("cc");
				B_BackupInfo.setLendMan(resSet.getString("PERS_PERMIT_NAME"));															//批借人:；                    
				CM_Log("cc");
				B_BackupInfo.setRemark(resSet.getString("BAC_REC_MARK"));																//备注信息；       
				CM_Log("cc");B_BackupInfo.setReturnType(resSet.getString("BAC_REC_RETURN_STATUS"));	
				B_BackupInfo.setPaymentType(resSet.getString("PAY_TYPE_ID"));
				CM_Log("cc");
				B_BackupInfo.setPaymentMode(resSet.getString("CURRENCY_CODE"));    
				CT_Backup.V_Backup.addElement(B_BackupInfo);
			}
		}catch(SQLException e){
			data.DBClose();
			CT_Backup.i_result = CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E43");
			return CT_Backup;
		}
		CT_Backup.i_result= CM_OK;
		return CT_Backup;
	}
}
