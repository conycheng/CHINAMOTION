/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmcbusobj;
import cm.ebms.cmc.*;
import cm.ebms.cmc.*;
import cm.*;
import cm.ebms.*;
import java.util.*;


//============================================================================
//          SysLog ver 1.0
//author:	Leon Shi
//Date:		2001-03-16
//Discribtion:
//			This class is used for System Login and Logout Information,
//			Every programer will use it to operate database,
//			This class can management the connection pool and SQL
//				transaction.
//============================================================================

public class SysLog extends  CMCBusObj  {
//=============================================================================
//Name:SysLog.SysLogin(CMdata data,String ST_userID)
//Author:	Leon Shi
//Date:		2001-03-07
//Discribtion:
//			用户LOGIN的记录保存.
//ReturnValue:CM_OK---------successful
//			CM_ERROR-----System ERROR
//warnning:Everyone before use  CMData must call this method 	
//==============================================================================		
	public int SysLogin(CMData data,String ST_userID){
		return CM_OK;
	}
	
	
//=============================================================================
//Name:SysLog.SysLogout(CMdata data,String ST_userID)
//Author:	Leon Shi
//Date:		2001-03-07
//Discribtion:
//			用户LOGOUT的记录保存.
//ReturnValue:CM_OK---------successful
//			CM_ERROR-----System ERROR
//warnning:Everyone before use  CMData must call this method 	
//==============================================================================
	public int SysLogout(CMData data,String ST_userID){
		return CM_OK;
	}
	
	
	
//=============================================================================
//Name:SysLog.GetLastLogDate(CMData data,String ST_userID)
//Author:	Leon Shi
//Date:		2001-03-07
//Discribtion:
//			取得用户前一次登录的时间
//ReturnValue:Date---------the Date Last Login
//			null-----System ERROR
//warnning:Everyone before use  CMData must call this method 	
//==============================================================================
	public Date GetLastLogDate(CMData data,String ST_userID)
	{
		return new Date();
	}
	
	
//=============================================================================
//Name:SysLog.GetLastLogoutStatue(String ST_userID)
//Author:	Leon Shi
//Date:		2001-03-07
//Discribtion:
//			取得用户前一次登录的状态
//ReturnValue:CM_LOGOUTOK---------正常退出
//			CM_LOGOUTERROR-----非正常退出
//			CM_LOGERROR--------System Error
//warnning:Everyone before use  CMData must call this method 	
//==============================================================================	
	public int GetLastLogoutStatue(String ST_userID)
	{
		return CM_LOGOUTOK;
		//Or return CM_LOGOUTERROR ,CM_LOGERROR
		
	}
		
}
