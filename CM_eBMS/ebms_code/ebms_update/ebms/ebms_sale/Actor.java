/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmcbusobj;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.*;
import java.util.*;
import java.sql.*;

import com.cm.*;
import com.cm.db.*;

//============================================================================
//          Actor ver 1.0
//author:	Wang Yue
//Date:		2001-03-16
//Methods:      
//					  getDetail(CMData data,String ST_ActorID)
//					  isUper(CMData data,String ST_UperID)
//					  isLower(CMData data,String ST_LowerID)       
//                    getAllUper()                                 
//                    getFunctions(CMData data,String ST_ActorID)  
//                    getFunctionLevel(CMData data,String funThis) 
//                    getFunctionLevel(CMData data,Vector ST_FunID)
//                    Insert(CMData data)                          
//                    Delete(CMData data, String ActorID)          
//                    Update(CMData data)                          
//Discribtion:      
//			This class is used for System Login and Logout Information,
//			Every programer will use it to operate database,
//			This class can management the connection pool and SQL
//				transaction.
//============================================================================

public class Actor extends  CMCBusObj  {
	
	private String ST_ActorID;  	//角色ID			"ROLE_ID",           	
	private String ST_UperID;   	//上级角色ID        "ROL_ROLE_ID",          
	private String ST_Name;     	//角色名称          "ROLE_NAME",            
	private String ST_Remark;   	//备注              "ROLE_DESC",            
	private Integer I_Level;    	//级别              "ROLE_LEVEL",           
	private Integer I_AreaLimited;  //是否区域限制      "ROLE_AREA_LIMITED",    
	private Integer I_IfDelete;     //是否删除			"IF_DELETE"             
    private Vector  V_Func;         //功能明细                                                                     
	                                  
    private String ST_FunID; 		//功能级别                                  
                                                                                


	public Vector getFunc(){
		return V_Func;
	}
	public void setFunc(Vector Func){
		V_Func= Func;
	}



	public Integer getIfDelete(){
		return I_IfDelete;
	}
	public void setIfDelete(Integer IfDelete){
		I_IfDelete = IfDelete;
	}
	
	public String getActorID(){
		return ST_ActorID;
	}
	public void setActorID(String ActorID){
		ST_ActorID = ActorID;
	}

			
	public String getName(){
		return this.ST_Name;
	}
	public void setName(String Name){
		this.ST_Name = Name;
	}
		
	
	public String getUperID(){
		return ST_UperID;
	}
	public void setUperID(String UperID){
		ST_UperID = UperID;
	}
	
	public Integer getLevel(){
		return I_Level;
	}
	public void setLevel(Integer Level){
		I_Level = Level;
	}
	
	
	public String getRemark(){
		return ST_Remark;
	}
	public void setRemark(String Remark){
		ST_Remark = Remark;
	}
	
	public void setAreaLimited(Integer AreaLimited){
		I_AreaLimited = AreaLimited;
	}
	
	public Integer getAreaLimited(){
		return this.I_AreaLimited;
	}	
//=============================================================================
//Name       :getDetail(CMData data)<br>
//Author     :Wang Yue<br>
//Date       :2001-03-30<br>
//Discribtion:从数据库中取得角色信息.<br>
//ReturnValue:CM_OK---------successful<br>
//			  CM_ERROR-----System ERROR<br>
//			  CM_NOTFIND---Can not find this Actor<br>
//warnning:Everyone before use  CMData must call this method <br>	
//==============================================================================		
	public int getDetail(CMData data){
    	String ST_Sql;
    	ST_Sql = "SELECT ROLE_ID,ROL_ROLE_ID,ROLE_NAME,ROLE_DESC," + 
    	"ROLE_LEVEL,ROLE_AREA_LIMITED" +
    	" FROM ROLE WHERE ROLE_ID='" + this.ST_ActorID + "'";
    	ResultSet   resSet;
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return CM_ERROR;
	    	if(!resSet.next()){
	    		return CM_NOTFIND;
	    	}
				this.ST_ActorID 	= resSet.getString("ROLE_ID");
				this.ST_UperID		= resSet.getString("ROL_ROLE_ID");
				this.ST_Name		= resSet.getString("ROLE_NAME");
				this.ST_Remark		= resSet.getString("ROLE_DESC");
				this.I_Level    	= new Integer(resSet.getString("ROLE_LEVEL"));
				this.I_AreaLimited	= new Integer(resSet.getString("ROLE_AREA_LIMITED"));
			}
			catch (SQLException e)
			{
				return CM_ERROR;
			}
			return CM_OK;
	}
	
	
//=============================================================================
//Name       :getDetail(CMData data,String ST_ActorID)<br>
//Author     :Wang Yue<br>
//Date       :2001-03-07<br>
//Discribtion:输入ID从数据库中取得角色信息.<br>
//ReturnValue:CM_OK---------successful<br>
//			  CM_ERROR-----System ERROR<br>
//			  CM_NOTFIND---Can not find this Actor<br>
//warnning:Everyone before use  CMData must call this method <br>
//==============================================================================
	public int getDetail(CMData data,String ST_ActorID){
		this.ST_ActorID = ST_ActorID;
		if(this.getDetail(data) != CM_OK) return CM_ERROR;
		return CM_OK;
	}
	
	
	
//=============================================================================
//Name       :isUper(CMData data,String ST_UperID)<br>
//Author     :Wang Yue<br>
//Date       :2001-03-07<br>
//Discribtion:是否上级角色<br>
//ReturnValue:True---------isuper<br>
//			  False-----not upper<br>
//warnning:Everyone before use  CMData must call this method <br>
//==============================================================================
	public boolean isUper(CMData data,String ST_UperID)
	{
        //Inital the Actor maxLoop
        int i_maxLoop=20;
        
        //Actor temp_Actor1 = new Actor();
                
        this.getDetail(data,this.getUperID());
     
        for (int i=0;i<i_maxLoop; i++){
        	//是否为空
        	if(this.getUperID() == null) return false;
        	//级别等于1为最高级别
        	if (this.getLevel().intValue() == 1 ) return true;
        	//判断级别是否相等
        	if (this.getUperID() == ST_UperID) return true;
       
        	this.getDetail(data,this.getUperID());
        	
        	}
        return false;
	}
	

	
//=============================================================================
//Name       :isLower(CMData data,String ST_LowerID)<br>
//Author     :Wang Yue<br>
//Date       :2001-03-07<br>
//Discribtion:是否下级角色<br>
//ReturnValue:True---------is Lower<br>
//			  False--------not Lower<br>
//warnning:Everyone before use  CMData must call this method <br>
//==============================================================================
	public boolean isLower(CMData data,String ST_LowerID)
	{
        //Actor temp_Actor1 = new Actor();
        this.getDetail(data,ST_LowerID);
        if (this.isUper(data,this.ST_UperID)) return true;
        return false;
    }
	
	
//=============================================================================
//Name       :getAllUper()<br>
//Author     :Wang Yue<br>
//Date       :2001-03-07<br>
//Discribtion:取得所有上级角色<br>
//ReturnValue:CM_OK---------successful<br>
//			  CM_NULL-------No Uper<br>
//			  CM_ERROR------System Error<br>
//warnning:Everyone before use  CMData must call this method <br>
//==============================================================================	
	public Vector  getAllUper(CMData data)
	{
        //Inital the Actor maxLoop
        int i_maxLoop=20;

		Vector V_AllUper = new Vector();
		//Actor temp_Actor1 = new Actor();
		
		for (int i=0;i<i_maxLoop;i++) {
		if(this.getDetail(data,this.getUperID()) != CM_OK) return null;
	    V_AllUper.addElement(this.getUperID());
	    
	    }
	
		return new Vector();
				
	}

	
//=============================================================================
//Name       :getFunctions(CMData data,String ST_ActorID)<br>
//Author     :Wang Yue<br>
//Date       :2001-03-07<br>
//Discribtion:取得功能<br>
//ReturnValue:CM_OK---------successful<br>
//			  CM_NULL-----System ERROR<br>
//warnning:Everyone before use  CMData must call this method <br>
//==============================================================================	
	public Vector getFunctions(CMData data,String ST_ActorID)
	{
    	String ST_Sql;
    	String ST_functions;
    	Vector V_Functions = new Vector();
    	
    	ST_Sql = "SELECT ROLE_ID,FUNC_CODE" + 
    	" FROM RIGHTS WHERE ROLE_ID='" + this.ST_ActorID + "'";
    	ResultSet   resSet;
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return null;
	    	if(!resSet.next()){
	    		return null;
	    	}
				
				ST_functions	= resSet.getString("FUNC_CODE");
				
				V_Functions.addElement(ST_functions);
				
			}
			catch (SQLException e)
			{
				return null;
			}
 		    return new Vector();
				
	}



	
//=============================================================================
//Name:Actor.getFunctionLevel(Function funThis)<br>
//	  :Actor.getFunctionLevel(ST_FunID)<br>
//Author:	Wang Yue<br>
//Date:		2001-03-07<br>
//Discribtion:取得该功能级别<br>
//ReturnValue:0~9-------Function level<br>
//			  CM_ERROR-------System ERROR<br>
//			  CM_NOTFIND-----Can not find this function<br>
//warnning:Everyone before use  CMData must call this method <br>
//==============================================================================	
	public int getFunctionLevel(CMData data,String funThis)
	{
    	String ST_Sql;
    	ST_Sql = "SELECT FUNC_LEVEL," + 
    	" FROM ROLE WHERE FUNC_CODE='" + funThis + "'";
    	ResultSet   resSet;
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return CM_ERROR;
	    	if(!resSet.next()){
	    		return CM_NOTFIND;
	    	}
				this.ST_FunID 	= resSet.getString("FUNC_LEVEL");
				
			}
			catch (SQLException e)
			{
				return CM_ERROR;
			}
			return CM_OK;				
	}


//=============================================================================
//Name:Actor.getFunctionLevel(CFunction funThis)<br>
//Author:	Wang Yue<br>
//Date:		2001-03-07<br>
//Discribtion:通过ID取得功能级别<br>
//ReturnValue:CM_OK---------successful<br>
//			  CM_ERROR-----System ERROR<br>
//warnning:Everyone before use  CMData must call this method <br>
//==============================================================================	
	public int getFunctionLevel(CMData data,Vector ST_FunID)
	{
		//Vector V_FunID = new Vector();
		for (int i=0;i<ST_FunID.size();i++) {
		this.ST_FunID = (String)ST_FunID.elementAt(i);
		if(this.getFunctionLevel(data,this.ST_FunID) != CM_OK) return CM_ERROR;
		}
		return CM_OK;
				
	}
	
	
/**
    Name             : Insert<br>
    Function         : 增加角色记录<br>
    Parameter        : CMData:the datasource;<br>
    Return           : Int;      success return 0, failed return others;<br>
    Author           : WangYue<br>
    Last Update Date : 20001-3-30 20:00<br>
*/
	
    public int Insert(CMData data){
			
		if(this.ST_ActorID == null) return CM_IDEMPTY;      
		if(this.ST_ActorID.trim() == "") return CM_IDEMPTY; 
		  
     	String ST_Sql =	"INSERT INTO role(ROLE_ID,ROL_ROLE_ID,ROLE_NAME,ROLE_DESC,"+
                    "ROLE_LEVEL,ROLE_AREA_LIMITED,IF_DELETE) VALUES(";

    	ST_Sql = ST_Sql + CM_setSQLString(this.ST_ActorID);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_UperID);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Name);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Remark);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.I_Level);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.I_AreaLimited);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.I_IfDelete);
		ST_Sql = ST_Sql + ")";

		CM_Log("Actor Insert sql is:"+ST_Sql);
		
		if (data.DBExecute(ST_Sql) != CM_OK)
		  {
  	         CM_Log("Debug Sql:"+ST_Sql);
			 //data.DBRollback();
			 return CM_ERROR;
		  }
		else
		  {
			 return CM_OK;
		  }
    }
	
/**
    Name             : Delete <br>
    Function         : 删除角色<br>
    Parameter        : CMData:the datasource;<br>
    Return           : Int;      success return 0, failed return others;<br>
    Author           : WangYue<br>
    Last Update Date : 20001-3-16 16:00<br>
 */
	public int Delete(CMData data ){
					
		if(this.ST_ActorID == null) return CM_IDEMPTY;      
		if(this.ST_ActorID.trim() == "") return CM_IDEMPTY; 
		
		
		//标志位删除
		String ST_Sql = "delete from role " ; 
		ST_Sql = ST_Sql + " WHERE ROLE_ID = "+ CM_setSQLString(this.ST_ActorID);
	
	
		CM_Log("Actor Delete  sql is:"+ST_Sql);
		
		if (data.DBExecute(ST_Sql) != CM_OK){
			
			ST_Sql = "Update role set IF_DELETE="+CM_DELETE; 
			ST_Sql = ST_Sql + " WHERE ROLE_ID = "+ CM_setSQLString(this.ST_ActorID); 
			
			CM_Log("Actor ifdelete  sql is:"+ST_Sql);
			
			if (data.DBExecute(ST_Sql) != CM_OK)
			{                                   
			data.DBRollback();                  
			return CM_ERROR;                    
			}                                   
			
			return CM_OK;
			}
		else{
			return CM_OK;
			}
			
   }
   
   public int Delete(CMData data, String ActorID){
		this.ST_ActorID = ActorID;
		return Delete(data);
	}
/**
    Name             : Update<br>
    Function         : 角色更改 <br>
    Parameter        : CMData:the datasource;<br>
    Return           : Int;      success return 0, failed return others;<br>
    Author           : WangYue<br>
    Last Update Date : 20001-3-16 16:00<br>
*/
	public int Update(CMData data)
	{
		if(this.ST_ActorID == null) return CM_IDEMPTY;
		if(this.ST_ActorID.trim() == "") return CM_IDEMPTY;
   	
		String ST_Sql = "UPDATE Role SET";
		ST_Sql = ST_Sql + " ROLE_ID="           + CM_setSQLString(this.ST_ActorID);
		ST_Sql = ST_Sql + ",ROL_ROLE_ID="       + CM_setSQLString(this.ST_UperID);
		ST_Sql = ST_Sql + ",ROLE_NAME="         + CM_setSQLString(this.ST_Name);
		ST_Sql = ST_Sql + ",ROLE_DESC="         + CM_setSQLString(this.ST_Remark);
		ST_Sql = ST_Sql + ",ROLE_LEVEL="        + CM_setSQLString(this.I_Level);
		ST_Sql = ST_Sql + ",ROLE_AREA_LIMITED=" + CM_setSQLString(this.I_AreaLimited);
		ST_Sql = ST_Sql + ",IF_DELETE="         + CM_setSQLString(this.I_IfDelete);
		ST_Sql = ST_Sql + " WHERE ROLE_ID = "   + CM_setSQLString(this.ST_ActorID);
			
		CM_Log("Actor Update sql is:"+ST_Sql);
		if (data.DBExecute(ST_Sql) != CM_OK){
		  	  CM_Log("Debug Sql:"+ST_Sql);
			  //data.DBRollback();
		   return CM_ERROR;
			  }
		else
		  {
		   return CM_OK;
		  }
	
	}

		
}
