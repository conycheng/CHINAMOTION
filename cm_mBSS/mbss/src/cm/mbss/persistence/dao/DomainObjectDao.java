/*
 * @(#)DomainObjectDao.java	0.01 2002/12/20
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * 
 * This software is the proprietary information of China Motion Telecom, Inc.  
 * Use is subject to license terms.
 *
 */

package cm.mbss.persistence.dao;

// FRAMEWORK imports
import cm.exception.*;
import cm.debug.*;
import cm.util.*;

/**
 * 业务对象的DAO类
 * <p>
 * 用于处理一些基本的SQL请求
 *
 * @author  China Motion Telecom MBSS Team
 * @version 0.01, 2002/12/20
 */
public class DomainObjectDao
{
	/**
     * 执行SQL查询语句
     * 
     * @param      sql  SQL语句
     *
     * @exception  CMException  发生了CMException异常
     * @return  Resultobj结果集
     */
	public Resultobj executeQuery(String  sqlString) throws CMException
	{
		Debugger.enter(this, "executeQuery(String)");
		
		Debugger.write("SQL语句 = " + sqlString);
		
		Resultobj result = new Resultobj();
		result.setStatus(CM_Key.CM_ERROR);
		
		CMData cmData = new CMData();
		try 
		{
			cmData.DBConnect();
			result = cmData.DBSelect(sqlString, 1);
			result.setStatus(CM_Key.CM_OK);
		}
		catch(Exception ex)
		{
			Debugger.write(ex, "Unexpected exeption caught"); 
			throw new CMException(-1, ex.getMessage(), ex);
		}
		finally
		{
			try { cmData.DBClose(); } catch (Exception ex) {}
		}
    	
    	Debugger.exit(this);
		return result;
	}
	
	/**
     * 执行SQL更新语句
     * 
     * @param      sql  SQL语句
     *
     * @exception  CMException  发生了CMException异常
     * @return  Resultobj结果集
     */
	public Resultobj executeUpdate(String  sqlString) throws CMException
	{
		Debugger.enter(this, "executeUpdate(String)");
		
		Debugger.write("SQL语句 = " + sqlString);
		
		Resultobj result = new Resultobj();
		result.setStatus(CM_Key.CM_ERROR);
		
		CMData cmData = new CMData();
		try 
		{
			cmData.DBConnect();
			if (cmData.DBExecute(sqlString) == CM_Key.CM_OK)
        		result.setStatus(CM_Key.CM_OK);
		}
		catch(Exception ex)
		{
			Debugger.write(ex, "Unexpected exeption caught"); 
			throw new CMException(-1, ex.getMessage(), ex);
		}
		finally
		{
			try { cmData.DBClose(); } catch (Exception ex) {}
		}
    	
    	Debugger.exit(this);
		return result;
	}
}