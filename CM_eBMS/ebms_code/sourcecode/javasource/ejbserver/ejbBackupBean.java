/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package cm.ebms.cmc.cmcejb;
import java.rmi.*;
import javax.ejb.*;
import java.util.*;
import java.sql.*;
import javax.naming.*;
import javax.rmi.PortableRemoteObject;
import javax.sql.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.customer.personal.*;
/**

     	描述          ejbBackupBean.class(类名称): 这是一个商品备机管理的Bean对象，其中包括商品备机的几个处理过程<br>
      @author         : Larry.Qin<br>
      @version         : 1.0<br>
			@since    : 2001-03-30<br> 
 */
public class ejbBackupBean extends CMCEjb implements javax.ejb.SessionBean {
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
   	描述            :according to BarCode to gain the Goods_first information,<br>
    								 在一类商品表中查找商品的信息.<br>
    @param 					ctBackup.(备机管理数据传输通道)<br>
    								CT_Input			
    @return         ctBackup.(备机管理数据传输通道)<br>
    @author         Larry.Qin.<br>
    @since					2001-4-23 9:00
    */
    public ctBackup qtyGoodsItem(ctBackup CT_Input){
    	CMData data = new CMData();
			ctBackup  CT_Backup = new ctBackup();
			String ST_No="";
			//连接数据库
			CommOne CO_One = new CommOne();
			if(data.DBConnect() != 0) {
				System.out.println("Connect Error!");
				CT_Backup.i_result = CM_ERROR;
				CT_Backup.ST_ErrorMsg=CM_getSysMsg("E42");
				return CT_Backup;
			}
			//取商品的外码，以提取商品的信息
			for(int i=0; i<CT_Input.V_Backup.size();i++){
				CM_Log("to for loop");
				ST_No=(String)CT_Input.V_Backup.elementAt(i);
				CM_Log(ST_No);
			}
			//判断是否取得的商品，如果取得则把一类商品对象添加到返回通道中，返回给前台
			if (CO_One.GetDetail(data,ST_No) == CM_OK){
				//判断商品是否在库
				CM_Log("getdetail");
				if(CO_One.getStatue().intValue() == CM_INSTORE){
					//data.DBClose();
					CT_Backup.i_result=CM_OK;
					CT_Backup.ST_ErrorMsg="操作成功！";
					CT_Backup.V_Backup.addElement(CO_One);
					return CT_Backup;
				}else{
					data.DBClose();
					CT_Backup.i_result=CM_ERROR;
					CT_Backup.ST_ErrorMsg=CM_getSysMsg("E50");
					return CT_Backup;
				}
			}else{
				CM_Log("getdetail error");
				data.DBClose();
				CT_Backup.i_result=CM_ERROR;
				CT_Backup.ST_ErrorMsg=CM_getSysMsg("E44");
				return CT_Backup;
			}


		}






	/**
    描述:             : Add(方法名称)<br>
             					Add the a record of into database;<br>
    								  在备机管理的表里增加一条备机记录<br>
    @param 					ctBackup.(备机管理数据传输通道)<br>
    								RV_Input			
    @return         ctBackup.(备机管理数据传输通道)<br>
    @author         Larry.Qin.<br>
    @since					2001-4-23 9:00
    **/
	public ctBackup Add(ctBackup RV_Input){
		String ST_Temp = null;
		Integer I_Temp;
		Backup B_BackupInfo = new Backup();
		CMData data = new CMData();
		ctBackup  CT_Backup = new ctBackup();
		String ST_Sql="";
		ResultSet resSet;
		CommOne CO_One = new CommOne();
		for(int i=0; i<RV_Input.V_Backup.size();i++){
			B_BackupInfo = (Backup)RV_Input.V_Backup.elementAt(i);
		}
		//连接数据库，如果失败则返回
		if(data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			//data.DBRollback();
			CT_Backup.i_result = CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Backup;
		}
		CO_One.GetDetail(data,B_BackupInfo.ST_BarCode);
		//连接数据库，如果失败则返回
		if(data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			//data.DBRollback();
			CT_Backup.i_result = CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Backup;
		}
		B_BackupInfo.setModelCode (CO_One.getModelCode());
		//取备机管理序列号
		ST_Sql="SELECT SEQ_BAK_MAC.NEXTVAL FROM DUAL";
		resSet = data.DBSelect(ST_Sql);
		try{
			if (resSet == null) {
				CT_Backup.i_result=CM_ERROR;
				CT_Backup.ST_ErrorMsg=CM_getSysMsg("E51");
				return CT_Backup;
			}
			while(resSet.next()){
				ST_Temp=resSet.getString("NEXTVAL");
				I_Temp = (ST_Temp != null)?new Integer(ST_Temp):null;
				B_BackupInfo.setBillId(I_Temp);
			}
			ST_Sql="SELECT TO_CHAR(SYSDATE,'YYYY-MM-DD') AS TODAY  FROM DUAL";
			resSet = data.DBSelect(ST_Sql);
			if (resSet == null) {
				CT_Backup.i_result=CM_ERROR;
				CT_Backup.ST_ErrorMsg=CM_getSysMsg("E52");
				return CT_Backup;
			}
			while(resSet.next()){
				B_BackupInfo.setBakDate(resSet.getString("TODAY"));
			}
			B_BackupInfo.setStatus(new Integer(1));
		}catch(SQLException e){
			//data.DBRollback();
			CT_Backup.i_result = CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E53");
			return CT_Backup;
		}
		if(data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			//data.DBRollback();
			CT_Backup.i_result = CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Backup;
		}

		ST_Sql="INSERT INTO BACKUP_MAC (BAK_MAC_SN,MODEL_CODE,GOODS_SN,BAK_MAC_STATUS,BAK_MAC_MARK,BAK_MAC_MAN,BAK_MAC_DATE) VALUES ( "+
		CM_setSQLString(B_BackupInfo.I_BillId)+","+
		CM_setSQLString(B_BackupInfo.ST_ModelCode)+","+
		CM_setSQLString(B_BackupInfo.ST_BarCode)+","+
		CM_setSQLString(new Integer(CM_YES))+","+
		CM_setSQLString(B_BackupInfo.ST_Remark)+","+
		CM_setSQLString(B_BackupInfo.ST_UserName)+","+
		CM_setSQLStringDate(B_BackupInfo.ST_BakDate)+")";
		CM_Log(ST_Sql);

		if(data.DBExecute(ST_Sql) == CM_ERROR){
			//data.DBRollback();
			data.DBClose();
			CT_Backup.i_result=CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E54");
			CM_Log(CT_Backup.ST_ErrorMsg);
			return CT_Backup;
		}
		// 更改一类商品的备机标志和标示备机编号
		ST_Sql = "UPDATE GOODS_FIRST SET GOODS_IF_BAK="+CM_setSQLString(new Integer(CM_IF_BAK))+","+
						 												"BAK_MAC_SN="+CM_setSQLString(B_BackupInfo.I_BillId)+","+
																		"GOODS_STATUS = "+CM_setSQLString(new Integer(CM_BACKUP))+
																		" WHERE GOODS_SN="+CM_setSQLString(B_BackupInfo.ST_BarCode);
		if(data.DBExecute(ST_Sql) == CM_ERROR){
			//data.DBRollback();
			data.DBClose();
			CT_Backup.i_result=CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E54");
			CM_Log(CT_Backup.ST_ErrorMsg);
			return CT_Backup;
		}
		data.DBCommit();
		data.DBClose();
		CT_Backup.i_result=CM_OK;
		//CT_Backup.ST_ErrorMsg=data.getDBError();
		return CT_Backup;
	}


	/**
    描述             : Delete(方法名称)<br>
    									 Delete  a record from database;<br>
    								 在备机管理的表里删除一条备机记录(设置标志位)
    @param 					ctBackup.(备机管理数据传输通道)<br>
    								CT_Input			
    @return         ctBackup.(备机管理数据传输通道)<br>
    @author         Larry.Qin.<br>
    @since					2001-4-23 9:00
    */
	public ctBackup Delete(ctBackup CT_Input){
		CMData data = new CMData();
		ctBackup CT_Backup = new ctBackup();
		ctCondition CT_Condition = new ctCondition();
		String ST_Sql="";
		ResultSet resSet;
		//数据库连接
		if (data.DBConnect() != 0) {
			System.out.println("Connect Error!");
			//data.DBRollback();
			data.DBClose();
			CT_Backup.i_result = CM_ERROR;
			CT_Backup.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Backup;
		}
			//提取删除条件
			for(int i=0;i<CT_Input.V_Backup.size();i++){
				CT_Condition = (ctCondition)CT_Input.V_Backup.elementAt(i);
			}
			CM_Log("dd");
			ST_Sql="SELECT IF_DELETE FROM BACKUP_MAC WHERE IF_DELETE IS null AND "+//CM_setSQLString(new Integer(CM_DELETED))+" AND "+
			" BAK_MAC_STATUS = " +CM_setSQLString(new Integer(CM_YES))+" AND "+CM_getColumnName("BACKUP",CT_Condition.ST_ColumnId)+" "+CT_Condition.ST_ConditionValue+" "+CM_setSQLString(CT_Condition.ST_Value);
			CM_Log(ST_Sql);
			resSet = data.DBSelect(ST_Sql);
			try{
				if(!resSet.next()){
					data.DBClose();
					CT_Backup.i_result= CM_ERROR;
					CT_Backup.ST_ErrorMsg=CM_getSysMsg("E56");
					return CT_Backup;
				}
			}catch(SQLException e){
				data.DBClose();
				CT_Backup.i_result= CM_ERROR;
				CT_Backup.ST_ErrorMsg=CM_getSysMsg("E57");
				return CT_Backup;
			}
			
			CM_Log("gg");
			//构造删除SQL语句，设置删除标志
			ST_Sql="UPDATE BACKUP_MAC SET IF_DELETE ="+CM_setSQLString(new Integer(CM_DELETED))+
			" WHERE "+CM_getColumnName("BACKUP",CT_Condition.ST_ColumnId)+" "+CT_Condition.ST_ConditionValue+" "+CM_setSQLString(CT_Condition.ST_Value);
			//如果SQL语句执行失败，则返回错误代码和错误信息
			CM_Log(ST_Sql);
			if(data.DBExecute(ST_Sql) == CM_ERROR){
				data.DBRollback();
				data.DBClose();
				CT_Backup.i_result= CM_ERROR;
				CT_Backup.ST_ErrorMsg=CM_getSysMsg("E58");
				return CT_Backup;
			}
			CM_Log("ff");
			ST_Sql = "UPDATE GOODS_FIRST SET GOODS_IF_BAK=null"+","+
							"BAK_MAC_SN=null"+","+
							"GOODS_STATUS = "+CM_setSQLString(new Integer(CM_INSTORE))+
							" WHERE GOODS_SN="+CM_setSQLString(CT_Condition.ST_Value);
			if(data.DBExecute(ST_Sql) == CM_ERROR){
				data.DBRollback();
				data.DBClose();
				CT_Backup.i_result= CM_ERROR;
				CT_Backup.ST_ErrorMsg=CM_getSysMsg("E58");
				return CT_Backup;
			}
			data.DBCommit();
			data.DBClose();
			CT_Backup.i_result= CM_OK;
			//CT_Backup.ST_ErrorMsg=data.getDBError();
			return CT_Backup;
		}



		/**
    Name             : qtyBackup<br>
    Function         : Query record from databse;<br>
    								 : 查询备机情况
    Parameter        : ctBackup;<br>
    Return           : ctBackup;<br>
    Author           : Larry.Qin<br>
    Last Update Date : 20001-4-13 16:00<br>
    **/
		public ctBackup qryBackup(ctBackup CT_Input){
			String ST_Temp;
			Integer I_Temp;
			CMData data = new CMData();
			ctBackup CT_Backup = new ctBackup();
			ctCondition CT_Condi = new ctCondition();
			String ST_Sql="";
			//连接数据库
			if (data.DBConnect() != 0) {
				System.out.println("Connect Error!");
				//data.DBRollback();
				CT_Backup.i_result = CM_ERROR;
				CT_Backup.ST_ErrorMsg=CM_getSysMsg("E42");
				return CT_Backup;
			}
			try{
			//提取查询条件
				for(int i=0;i<CT_Input.V_Backup.size();i++){
					CT_Condi = (ctCondition)CT_Input.V_Backup.elementAt(i);
				}
				//构造查询SQL语句
				ST_Sql="SELECT BACKUP_MAC.BAK_MAC_SN,BACKUP_MAC.MODEL_CODE,BACKUP_MAC.GOODS_SN,BACKUP_MAC.BAK_MAC_STATUS,BACKUP_MAC.BAK_MAC_MARK,BACKUP_MAC.IF_DELETE,MODEL.MODEL_NAME,BACKUP_MAC.BAK_MAC_MAN,BACKUP_MAC.BAK_MAC_DATE FROM BACKUP_MAC,MODEL WHERE BACKUP_MAC.MODEL_CODE=MODEL.MODEL_CODE AND BACKUP_MAC."+
				CM_getColumnName("BACKUP",CT_Condi.ST_ColumnId)+" "+CT_Condi.ST_ConditionValue+" "+CM_setSQLString(CT_Condi.ST_Value);
				CM_Log(ST_Sql);
				ResultSet resSet;
				resSet = data.DBSelect(ST_Sql);
				if (resSet == null){
					CT_Backup.i_result=CM_ERROR;
					CT_Backup.ST_ErrorMsg=CM_getSysMsg("E59");
					return CT_Backup;
				}
				CM_Log(ST_Sql);
				//如果查询到多条记录，则构造多个备机的对象，把查询到的备机信息附到备机对象上，然后把备机对象
				//添加到一个返回对象的矢量表中。
				while(resSet.next()){
					CM_Log("AA");
					Backup BK_Backup = new Backup();
					ST_Temp = resSet.getString("BAK_MAC_SN");
					I_Temp = (ST_Temp != null)?new Integer(ST_Temp):null;
					BK_Backup.setBillId(I_Temp);
					CM_Log("AA");
					BK_Backup.setModelCode(resSet.getString("MODEL_CODE"));
					CM_Log("AA");
					BK_Backup.setBarCode(resSet.getString("GOODS_SN"));
					CM_Log("AA");
					ST_Temp = resSet.getString("BAK_MAC_STATUS");
					I_Temp = (ST_Temp != null)?new Integer(ST_Temp):null;
					BK_Backup.setStatus(I_Temp);
					CM_Log("AA");
					BK_Backup.setRemark(resSet.getString("BAK_MAC_MARK"));
					CM_Log("AA");
					BK_Backup.setUserName(resSet.getString("BAK_MAC_MAN"));
					BK_Backup.setBakDate(resSet.getString("BAK_MAC_DATE"));
					BK_Backup.setModelName(resSet.getString("MODEL_NAME"));
					CT_Backup.V_Backup.addElement(BK_Backup);
				}

			}catch(SQLException e){
				//data.DBRollback();
				data.DBClose();
				CT_Backup.i_result = CM_ERROR;
				CT_Backup.ST_ErrorMsg = CM_getSysMsg("E60");
				return CT_Backup;
			}
			data.DBClose();
			CT_Backup.i_result = CM_OK;
			return CT_Backup;


		}

}
