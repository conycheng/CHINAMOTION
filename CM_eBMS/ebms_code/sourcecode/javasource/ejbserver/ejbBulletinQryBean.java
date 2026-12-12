/**
       Class Name      				 :ejbBulletinQryBean.class<br>
       Parent Class    				 :CMCEjb.class<br>
       Related Class   				 :ctBulletinQry.class
       Description    				 :这是一个布告栏查询的Bean对象<br>
       Methods        				 :qryBulletinUnit<br>
       Creator        				 :zhang.guihua<br>
       Create Date    				 :2002-07-6<br>
       Last Update    				 :<br>
       Programming Language		 :Java<br>
       compiler       				 :JDK1.3<br>
       Version       		  		 :1.0<br>
       Package       				   :<br>
       Remarks      				   :<br>
 
       Modification History<br>
       Programmer    	Date              Amendments<br>
       zhang.guihua   2002-07-22        
               .....
       Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.<br>
 */
package cm.ebms.cmc.cmcejb;
import java.sql.*;
import java.util.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
/**
                                                                                           
	描述           ejbBulletinQryBean.class<br>  			                                       
								 这是一个品类查询的Bean对象<br>
	@author        zhang.guihua<br>                                                        
	@since     		 2002-07-6<br>       															         
	@version       1.0<br>                                                                                        
 */
public class ejbBulletinQryBean extends CMCEjb {
	
//Error_Code Map Begin
	//This Code is in the DataBase 's table:SysMessage
	final String CM_MSG_DELERROR 			= "E7";
	final String CM_MSG_NOTINPUT 			= "E8";
	final String CM_MSG_DATACONNECTERROR 	= "F1";
	final String CM_MSG_UPDATEERROR			= "E9";
	final String CM_MSG_INSERTERROR			= "E10";
	final String CM_MSG_SYSTEMERROR			= "E1";
//Error_Code Map End		
	/**
    描述             :qryBulletinUnit(方法名称)<br>
                      根据前台输入的条件，得到品类码<br>
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Input[]
    @return           ctBulletinQry(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           zhang.guihua<br>
    @since            2001-4-18 17:30
    */
	public ctBulletinQry qryBulletinUnit(String ST_Input[])
	{
		String[] strFieldName={
			"B_DATE",
			"SENDER",
			"SUBJECT",
			"B_OPEN",
			"FLAG",
			"CONTENT"
			};
			
		ctBulletinQry result = new ctBulletinQry();
		result.i_result = CM_OK;
		//Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			return result;
		}
		
		//Make SQL String
		String ST_Sql="SELECT ";
		int j;
		for (j=0;j<strFieldName.length-1;j++)	ST_Sql += strFieldName[j]+",";
		ST_Sql += strFieldName[j] +" FROM BULLETIN WHERE ";
		j=Integer.parseInt(ST_Input[0]);
		if (j==0) ST_Sql += " trunc(" + strFieldName[j]+ ")"+ ST_Input[1] +" to_date('"+ ST_Input[2] +"','yyyy-mm-dd') ";
		else
			ST_Sql += strFieldName[j] + ST_Input[1] + " '"+ ST_Input[2] + "' ";
		ST_Sql +=  " order by " + strFieldName[Integer.parseInt(ST_Input[0])];
		CM_Log("ejbBulletinQryBean qryBulletinUnit sql is:"+ST_Sql);
		System.out.println("ejbBulletinQryBean qryBulletinUnit sql is:"+ST_Sql);
    result.V_BulletinUnit = new Vector();
    ResultSet   resSet;
    int i_Count = 0;
    try{
	  	resSet = data.DBSelect(ST_Sql);
	  	//If SQL has Error
	  	if(resSet==null) {
	  		CM_Log("zhang.guihua0");
	  		System.out.println("zhang.guihua0");
	  		result.i_result = CM_ERROR;
	  		result.ST_ErrorMsg = CM_getSysMsg("PE18");
	  		data.DBRollback();
	  		data.DBClose();
			  return result;
		  }
			while(resSet.next())
			{
				CM_Log("zhang.guihua1");
				System.out.println("zhang.guihua1");
				i_Count = 0;
				BulletinUnit bulletin_unit = new BulletinUnit();
				String strDateValue = resSet.getString(strFieldName[i_Count++]);
				if (strDateValue.length()>0){
					int iPosition = strDateValue.indexOf(" ");
					if (iPosition>0) strDateValue = strDateValue.substring(0,iPosition);
					}
				bulletin_unit.setB_Date		( strDateValue);         
				bulletin_unit.setSender		( resSet.getString(strFieldName[i_Count++]));         
			  bulletin_unit.setSubject	( resSet.getString(strFieldName[i_Count++]));         
			  bulletin_unit.setB_Open		( resSet.getString(strFieldName[i_Count++]));         
	      bulletin_unit.setFlag			( resSet.getString(strFieldName[i_Count++]));       
	      bulletin_unit.setContent	( resSet.getString(strFieldName[i_Count++]));        
	      //Add to Vector 
				result.V_BulletinUnit.addElement(bulletin_unit);
		  }		
		}
		catch (SQLException e)
		{
			result.i_result = CM_SYSERROR;
			result.ST_ErrorMsg = CM_getSysMsg("E15");
			data.DBRollback();
			data.DBClose();
			return result;
		}
		data.DBCommit();
		data.DBClose();
		return result;			
	}

public ctBulletinQry InsertBulletin(BulletinUnit BulletinUnit_Tmp){
		String ST_Sql="INSERT INTO BULLETIN(B_DATE,SENDER,SUBJECT,CONTENT,FLAG,B_OPEN) VALUES(";
		ST_Sql+= "sysdate,";
		ST_Sql+= "'"+BulletinUnit_Tmp.getSender()+"',";
		ST_Sql+= "'"+BulletinUnit_Tmp.getSubject()+"',";
		ST_Sql+= "'"+BulletinUnit_Tmp.getContent()+"',";
		ST_Sql+= "'E',";
		ST_Sql+= "'"+BulletinUnit_Tmp.getB_Open()+"')";
		
		System.out.println(ST_Sql);
		ctBulletinQry result = new ctBulletinQry();
		result.i_result = CM_OK;
		//Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();

		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			return result;
			}
	
		if (data.CM_ERROR == data.DBExecute(ST_Sql))	{
			result.i_result = CM_SYSERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
			data.DBRollback();
			}
		else{
			result.i_result = CM_OK;
			data.DBCommit();
			}
		data.DBClose();
		return result;
	}

public ctBulletinQry UpdateBulletin(BulletinUnit BulletinUnit_Con,BulletinUnit BulletinUnit_Tmp){
		ctBulletinQry result = new ctBulletinQry();
		result.i_result = CM_OK;

		String strCondition ="";
		strCondition +=" WHERE trunc(B_DATE) = to_date('";
		strCondition += BulletinUnit_Con.getB_Date();
		strCondition += "','yyyy-mm-dd') and SUBJECT = '";
		strCondition += BulletinUnit_Con.getSubject();
		strCondition += "' and SENDER='";
		strCondition += BulletinUnit_Con.getSender() + "'";
		String ST_Sql = " update BULLETIN set  SUBJECT = '";
		ST_Sql += BulletinUnit_Tmp.getSubject() + "',B_OPEN='";
		ST_Sql += BulletinUnit_Tmp.getB_Open() + "',CONTENT='";
		ST_Sql += BulletinUnit_Tmp.getContent() + "' ";
		ST_Sql += strCondition;
		System.out.println("UpdateBulletin is:"+ST_Sql);
		//Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();

		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			return result;
			}
	
		if (data.CM_ERROR == data.DBExecute(ST_Sql))	{
			result.i_result = CM_SYSERROR;
			result.ST_ErrorMsg = CM_getSysMsg(CM_MSG_INSERTERROR);
			data.DBRollback();
			}
		else{
			result.i_result = CM_OK;
			data.DBCommit();
			}
		data.DBClose();
		return result;
	}
}
