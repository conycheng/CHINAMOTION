/**
 
       Class Name      				 :ejbTransSiteQueryBean.class<br>
       Parent Class    				 :CMCEjb.class<br>
       Related Class   				 :ctQryTransSite.class
                                ctResult.class
       Description    				 :这是一个店面查询的Bean对象<br>
       Methods        				 :qryTransSite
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
                                                                                           
	描述           ejbTransSiteQueryBean.class<br>  			                                       
								 这是一个店面查询的Bean对象<br>
	@author        Michael<br>                                                        
	@since     		 2001-03-30<br>       															         
	@version       1.0<br>                                                                                        
 */
public class ejbTransSiteQueryBean extends CMCEjb {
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
    描述             :qryTransSite(方法名称)<br>
                      根据前台输入的条件，得到店面<br>
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_QryName
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Logical
    @param		        String(数据传输通道对象，用于与前台程序传输数据)<br>
                      ST_Input
    @return           ctQryTransSite(数据传输通道对象，用于与前台程序传输数据)<br>
                      result
    @author           Michael<br>
    @since            2001-4-18 17:30
    */
	public ctQryTransSite qryTransSite(String ST_QryName,
				String ST_Logical,String ST_Input)
	{
		ctQryTransSite result = new ctQryTransSite();
		result.i_result = CM_OK;
		CM_Log(" hhhhhhhhhhhhhhhhhh6");
		//Connect Data					
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			return result;
		}
		
		//Make SQL String
		String ST_Sql="SELECT COMP_ID,STOR_ID,STOR_NAME,"+
            "STOR_TYPE,STOR_LEVEL,STOR_ADDRESS,STOR_TELE,STOR_ATTR,"+
            "STOR_BIULD_DATE,STOR_CLERK_COUNT,STOR_MARK,STOR_WARE_ATTR,IF_DELETE,PERS_USERNAME,STOR_CITY,STOR_OWNER_NAME"+
            " FROM STORE WHERE STOR_TYPE!='1' and STOR_ID!='0' ";
           ST_Sql=ST_Sql+" order by STOR_ID";
    CM_Log("ejbTransSite qryTransSite sql is:"+ST_Sql);
    result.V_TransSite = new Vector();
    TransSite storesite;
    
    int i_Count = 0;
    ResultSet   resSet;
    String  s1;
    Integer s2;
    try{
	  	
	  	resSet = data.DBSelect(ST_Sql);
	    CM_Log(" hhhhhhhhhhhhhhhhhh5");
	  	//If SQL has Error
	  	if(resSet==null) {
	  		result.i_result = CM_ERROR;
	  		result.ST_ErrorMsg = CM_getSysMsg("PE18");
	  		data.DBRollback();
	  		data.DBClose();
	  		CM_Log("resSet==null");
			  return result;
			}
		
		while(resSet.next())
		{
			storesite = new TransSite();
											
		  //storesite.setCompany	(resSet.getString("COMP_ID"));                        //公司编号                          
		  storesite.setTransSiteID	(resSet.getString("STOR_ID"));	               		  //ID号        
		  storesite.setName ( resSet.getString("STOR_NAME"));                             //仓库名称                       
      storesite.setType	( resSet.getString("STOR_TYPE"));                             //1：仓库2：店面、专柜i           
      storesite.setLevel ( resSet.getString("STOR_LEVEL"));                           //级别i                          
      storesite.setAddress	( resSet.getString("STOR_ADDRESS"));	                  //地点                           
      storesite.setPhone	( resSet.getString("STOR_TELE"));	                      //电话                           
      storesite.setAttribute	( resSet.getString("STOR_ATTR"));	                  //仓库属性                       
      storesite.setBuildDate ( resSet.getString("STOR_BIULD_DATE"));                  //建仓时间                       
      
      CM_Log(" hhhhhhhhhhhhhhhhhh4");
      
      s1	=	resSet.getString("STOR_CLERK_COUNT");
      s2 = (s1 != null) ? new Integer(s1) : new Integer(0);	
      storesite.setClerkCount (s2);	       		  //员工数i                             
      
      storesite.setRemark ( resSet.getString("STOR_MARK"));					   		  //备注  
      
      s1	=	resSet.getString("STOR_WARE_ATTR");
      s2 = (s1 != null) ? new Integer(s1) : new Integer(0);                                                    
      storesite.setWareAttr (s2);	               	  //仓库性质i                                  
      CM_Log(" hhhhhhhhhhhhhhhhhh3");
      //storesite.setIFDELETE ( resSet.getString("IF_DELETE"));                       //是否已删                                   
      storesite.setManager(resSet.getString("PERS_USERNAME"));   //负责人              
      //storesite.setemployee_menager((Employee)resSet.getString("PERS_USERNAME"));   //负责人              
      storesite.setAreaID ( resSet.getString("STOR_CITY"));                           //所属地区 
      storesite.setAreaID ( resSet.getString("STOR_OWNER_NAME")); 
			//Add to Vector 
			result.V_TransSite.addElement(storesite);
				
			}
		
		}
		catch (SQLException e)
		{
			result.i_result = CM_SYSERROR;
			result.ST_ErrorMsg = CM_getSysMsg("E15");
			CM_Log(" hhhhhhhhhhhhhhhhhh2");
			data.DBRollback();
			data.DBClose();
			
			return result;
		}
		CM_Log(" hhhhhhhhhhhhhhhhhh1");
		data.DBCommit();
		data.DBClose();
		
		return result;			
	}	
}