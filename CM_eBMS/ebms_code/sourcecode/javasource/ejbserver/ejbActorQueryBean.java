/**
 
       Class Name      				 :ejbActorQueryBean.class<br>
       Parent Class    				 :CMCEjb.class<br>
       Related Class   				 :ctQryActor.class
                                ctResult.class
       Description    				 :这是一个角色查询的Bean对象<br>
       Methods        				 :qryActor
                                <br>
       Creator        				 :Michael<br>
       Create Date    				 :2001-03-30<br>
       Last Update    				 :<br>
       Programming Language		 :Java<br>
       compiler       				 :JDK1.3<br>
       Version       		  		 :1.0<br>
       Package       				   :<br>
       Remarks      				   :<br>
 
       Modification History<br>
               Programmer    Date              Amendments<br>
               Michael       2001-04-22        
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
                                                                                           
	描述           ejbActorQueryBean.class<br>  			                                       
								 这是一个角色查询的Bean对象<br>
	@author        Michael<br>                                                        
	@since     		 2001-03-30<br>       															         
	@version       1.0<br>                                                                                        
 */
public class ejbActorQueryBean extends CMCEjb {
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
    描述             :qryActor(方法名称)<br>
                      根据前台输入的条件，得到角色<br>
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_QryName
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Logical
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Input
    @return           ctQryActor(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctQryActor qryActor(String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQryActor result = new ctQryActor();
		result.i_result = CM_OK;
							
		//Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			return result;
		}
		
		//Make SQL String
		String ST_Sql="SELECT ROLE_ID,ROL_ROLE_ID,ROLE_NAME,ROLE_DESC," + 
    	"ROLE_LEVEL,ROLE_AREA_LIMITED" +
    	" FROM ROLE order by ROLE_ID";
    	
    	CM_Log("ejbActorQueryBean qryActor sql is:"+ST_Sql);
    	result.V_Actor = new Vector();
    	Actor actor;
    	int i_Count = 0;
    	ResultSet   resSet;
    	String  s1;
    	Integer s2;
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	//If SQL has Error
	    	if(resSet==null) {
	    		 result.i_result = CM_ERROR;
	    		 result.ST_ErrorMsg = CM_getSysMsg("PE18");
	    		 data.DBRollback();
	    		 data.DBClose();
				 return result;
			}
			while(resSet.next())
			{
				actor = new Actor();
			  actor.setActorID 	( resSet.getString("ROLE_ID"));                         
		 	  actor.setUperID		( resSet.getString("ROL_ROLE_ID"));                         
        actor.setName		( resSet.getString("ROLE_NAME"));                              
        actor.setRemark		( resSet.getString("ROLE_DESC")); 
        String s=new String();
        s=resSet.getString("ROLE_LEVEL");
        if (s==null)   s="0";
        actor.setLevel    	( new Integer(s));               
        s=resSet.getString("ROLE_AREA_LIMITED");
        if (s==null)   s="0";
        actor.setAreaLimited	( new Integer(s));    
        //Add to Vector 
				result.V_Actor.addElement(actor);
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
}