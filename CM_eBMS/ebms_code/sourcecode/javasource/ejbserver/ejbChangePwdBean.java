/**
 
      Class Name      					: ejbChangePwdBean.class<br>
       Parent Class   					: CMCEjb.class<br>
       Related Class   					:
 																	CMData.class<br>
 			 Description    					: 更改密码
       Methods       					  : changePwd(String ST_EmpID,String ST_FirstPwd,<br>
       														String ST_NewPwd,String ST_ConfirmPwd)
       Creator      				    : Leon<br>
       Create Date  				    : 2001-05-19<br>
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



/**
                                                                                           
	描述            :ejbChangePwdBean.class<br>  			                                       
								  这个类用于更改密码<br>
	@author         Leon<br>                                                        
	@since     		  2001-03-30<br>       															         
	@version        1.0<br>                                                                                        
 */
public class ejbChangePwdBean extends CMCEjb 
{




	public ctResult changePwd(String ST_EmpID,String ST_FirstPwd,
       					String ST_NewPwd,String ST_ConfirmPwd)
	{
		ctResult result = new ctResult();
		result.i_result = CM_OK;
		

//if the new Pwd is equals
		
		CM_Log("Leon1-----");
		CM_Log("NewPwd:" + ST_NewPwd);
		CM_Log("ConfirmPwd:" + ST_ConfirmPwd);
		if(!(ST_NewPwd.equals(ST_ConfirmPwd)))
		{
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg("E82");
			return result;
		}
			
//Connect the Data Pool
		
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		
		if(result.i_result != CM_OK)
		{
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			return result;
		}

		
//Get Perious PassWord
		String ST_Sql = "SELECT PERS_PASSWD FROM EMPLOYEE WHERE PERS_USERNAME="
								+ CM_setSQLString(ST_EmpID);
		CM_Log("ChangePwd.select" + ST_Sql);
		ResultSet rs = data.DBSelect(ST_Sql);
		String ST_PerivousPwd;
		try{
			if(rs == null)
			{
				result.i_result = CM_SYSERROR;
				result.ST_ErrorMsg = CM_getSysMsg("E1");
				data.DBRollback();
				data.DBClose();
				return result;
			}
			if(rs.next())
			{
				ST_PerivousPwd = rs.getString("PERS_PASSWD");
				if(ST_PerivousPwd == null ) ST_PerivousPwd="";
			}
			else
			{
				result.i_result	= CM_NOTFIND;
				result.ST_ErrorMsg = CM_getSysMsg("ECK03");//查无此人
				data.DBRollback();
				data.DBClose();
				return result;
			}
		}
		catch(SQLException e)
		{
			data.DBRollback();
			data.DBClose();
			result.i_result=CM_ERROR;
			result.ST_ErrorMsg=CM_getSysMsg("E1");
			return result;
		}
		
//Check old Pwd
		CM_Log("PeriousPwd:" + ST_PerivousPwd);
		CM_Log("NewPwd" + ST_NewPwd);
		if(!(ST_PerivousPwd.equals(ST_FirstPwd)))
		{
			data.DBRollback();
			data.DBClose();
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg = CM_getSysMsg("E81");
			return result;
		}
		
//Update new Pwd
		ST_Sql = "UPDATE EMPLOYEE SET PERS_PASSWD = " + 
				CM_setSQLString(ST_NewPwd) + "WHERE PERS_USERNAME = "
				+ CM_setSQLString(ST_EmpID);
		
		CM_Log("ChangePwd.update" + ST_Sql);
		result.i_result = data.DBExecute(ST_Sql);
		
		if(result.i_result != CM_OK)
		{
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
		
		
		data.DBCommit();
		PowerCheck power = new PowerCheck();
		power.changeUserInHashTable(ST_EmpID,ST_NewPwd);
		data.DBClose();
		return result;
	
	}







	public ctResult changePwd(String ST_EmpID,String ST_FirstPwd,
       					String ST_NewPwd)
	{
			CM_Log("EmpID:" + ST_EmpID);
			CM_Log("FirstPwd:" + ST_FirstPwd);
			CM_Log("NewPwd:" + ST_NewPwd);
			if(ST_NewPwd == null) ST_NewPwd = "";
			return changePwd(ST_EmpID,ST_FirstPwd,ST_NewPwd,ST_NewPwd);
	}
	
	
}

