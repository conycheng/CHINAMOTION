//==================================================================
//                                                                                           
//      Class IDCard    : Employee.class   			            
//      Parent Class    : Customer	                                
//      Related Class   :                                           
//      Creator         : Leon Shi                                                         
//      Create Date     : 2001-03-16                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel         : 		                     			
//      Remarks         :                                           
//                                                                  
//      Modification History                                        
//              Programmer    Date      Amendments                  
//              													
//                                 									
//                                									
//                                									
//              .....                                               
//      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.     
//==================================================================


package cm.ebms.cmc.cmcbusobj;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import java.sql.*;
import java.io.*;
public class Employee extends  CMCBusObj implements java.io.Serializable   {
	
	private String ST_ActorID;       //角色编号		
	private String ST_CompID;        //公司编号		
	private String ST_Name;          //姓名			
	private String ST_Sex;           //性别			
	private	String ST_Birthday;      //出生年月		
	private String ST_IDCard;        //身份证号		
	private String ST_Address;       //地址			
	private String ST_TelNo;         //联系电话		
	private String ST_Depart;        //部门			
	private String ST_Position;      //岗位			
	private String ST_Remark;        //备注			
	private String ST_TransitID ;    //营业点仓库编号
	private String ST_ID;	         //员工编号		
	private String ST_Pwd;           //密码			

	private String ST_Education;	 //学历         
	private String ST_Domicile;		 //户籍         
                                                
	private String ST_Married; 		 //婚否         
	private int    i_Level;    	     //级别         
                                                

	
//=================================================================
//Get & Set
//=================================================================
	
	public String getEducation(){
		return this.ST_Education;
	}
	public void setEducation(String ST_Input){
			this.ST_Education = ST_Input;
	}
	
	public String getDomicile(){
		return this.ST_Domicile;
	}
	public void setDomicile(String ST_Input){
			this.ST_Domicile = ST_Input;
	}
	
	
	
	
	public String getPosition(){
		return this.ST_Position;
	}
	public void setPosition(String ST_Input){
			this.ST_Position = ST_Input;
	}
		
	public String getCompID(){
		return this.ST_CompID;
	}
	public void setCompID(String ST_Input){
		this.ST_CompID = ST_Input;
	}

	public String getIDCard(){
		return this.ST_IDCard;
	}
	public void setIDCard(String ST_Input){
		this.ST_IDCard = ST_Input;
	}	
	
	public String getDepart(){
		return this.ST_Depart;
	}
	public void setDepart(String ST_Input){
			this.ST_Depart = ST_Input;
	}

	public String getID(){
		return ST_ID;
	}
	public void setID(String ST_Input){
			this.ST_ID = ST_Input;
	}
	
	public String getActorID(){
			return ST_ActorID;
	}
	public void setActorID(String ST_Input){
				this.ST_ActorID = ST_Input;
	}
	
	public String getPwd(){
		return this.ST_Pwd;
	}
	public void setPwd(String ST_Input){
			this.ST_Pwd = ST_Input;
	}
		
	public String getBirthday(){
			return ST_Birthday;
	}
	public void setBirthday(String ST_Input){
			this.ST_Birthday = ST_Input;
	}
		
	public String getName(){
		return ST_Name;
	}
	public void setName(String ST_Input){
			this.ST_Name = ST_Input;
	}
		
	public String getTelNo(){
			return ST_TelNo;
	}
	public void setTelNo(String ST_Input){
			this.ST_TelNo = ST_Input;
	}	
		
	public String getAddress(){
			return ST_Address;
	}
	public void setAddress(String ST_Input){
			this.ST_Address = ST_Input;
	}	
		
	public String getTransitID(){
			return ST_TransitID;
	}
	public void setTransitID(String ST_Input){
			this.ST_TransitID = ST_Input;
	}		
		
	public String getRemark(){
			return this.ST_Remark;
	}
	public void setRemark(String ST_Input){
			this.ST_Remark = ST_Input;
	}
		
	public String getSex(){
		return this.ST_Sex;
	}
	public void setSex(String ST_Input){
		this.ST_Sex = ST_Input;
	}
		
	public String getMarried(){
		return this.ST_Married;
	}
	public void setMarried(String ST_Input){
		this.ST_Married = ST_Input;
	}
		
	public int getLevel(){
		return this.i_Level;
	}
	public void setLevel(int i_Input){
		this.i_Level = i_Input;
	}
		
//=============================================================================
//IDCard:Employee.getDetail(CMData data)
//Author:	wan zhong
//Date:		2001-03-16
//Discribtion:
//			取个人用户详细信息
//ReturnValue:CM_OK---------successful
//			  CM_ERROR-----System ERROR
//==============================================================================		
    public int getDetail(CMData data){
    	
    	String ST_Sql;
    	
    	ST_Sql = "SELECT ROLE_ID,COMP_ID,PERS_NAME,PERS_SEX," + 
    	"PERS_BIRTH,PERS_CODE,PERS_ADDRESS,PERS_TELE,PERS_DEPART," +
    	"PERS_POSITION,PERS_MARK,STOR_ID,PERS_USERNAME,PERS_PASSWD,EDUCATION,DOMICILE " +
    	" FROM EMPLOYEE WHERE PERS_USERNAME='" + this.ST_ID + "'";
    	
 		CM_Log(ST_Sql);
   	
    	ResultSet   resSet;
    	
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return CM_ERROR;
	    	if(!resSet.next()){
	    		return CM_NOTFIND;
	    	}
			this.ST_ActorID 	= resSet.getString("ROLE_ID");
			this.ST_CompID		= resSet.getString("COMP_ID");
			this.ST_Name		= resSet.getString("PERS_NAME");
			this.ST_Sex			= resSet.getString("PERS_SEX");
			this.ST_Birthday	= resSet.getString("PERS_BIRTH");
			this.ST_IDCard		= resSet.getString("PERS_CODE");
			this.ST_Address		= resSet.getString("PERS_ADDRESS");
			this.ST_TelNo		= resSet.getString("PERS_TELE");
			this.ST_Depart		= resSet.getString("PERS_DEPART");
			this.ST_Position	= resSet.getString("PERS_POSITION");
			this.ST_Remark		= resSet.getString("PERS_MARK");
			this.ST_TransitID	= resSet.getString("STOR_ID");
			this.ST_ID			= resSet.getString("PERS_USERNAME");
			this.ST_Pwd			= resSet.getString("PERS_PASSWD");
			this.ST_Education	= resSet.getString("EDUCATION");
			this.ST_Domicile	= resSet.getString("DOMICILE");     
			
		}
		catch (SQLException e)
		{
			//加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
			//CM_ERRORMSG = CM_GetMessage(ERROR_ID);
			return CM_ERROR;
		}
		return CM_OK;
	}
		
	public int getDetail(CMData data,String ST_ID){
		this.ST_ID = ST_ID;
		if(getDetail(data) != CM_OK)
			return CM_ERROR;
		return CM_OK;
	}
	
//=============================================================================
//Name:Insert(CMData data)
//		 Updata(CMData data)
//		 Delete(CMData data,String ST_ID)
//Author:	Leon Shi
//Date:		2001-03-07
//Discribtion:DataBase Operation :Update Delete Insert.
//ReturnValue:CM_OK---------successful
//			CM_ERROR-----System ERROR
//==============================================================================    
	
	
	public int Insert(CMData data){
		
		if(this.ST_ID == null) return CM_IDEMPTY;
		if(this.ST_ID.trim() == "") return CM_IDEMPTY;
		
		String ST_Sql = "INSERT INTO EMPLOYEE (ROLE_ID,COMP_ID,PERS_NAME," +
			"PERS_SEX,PERS_BIRTH,PERS_CODE,PERS_ADDRESS,PERS_TELE,PERS_DEPART," +
	    	"PERS_POSITION,PERS_MARK,STOR_ID,PERS_USERNAME,PERS_PASSWD,EDUCATION,DOMICILE ) VALUES(";
    	
    	
    	ST_Sql = ST_Sql  + CM_setSQLString(this.ST_ActorID);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_CompID);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Name);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Sex);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Birthday);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_IDCard);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Address);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_TelNo);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Depart);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Position);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Remark);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_TransitID);
		ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_ID);
		ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Pwd);
		ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Education);  
		ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_Domicile); 
		ST_Sql = ST_Sql + ")";

		CM_Log(ST_Sql);
		if (data.DBExecute(ST_Sql) != CM_OK)
		{
			CM_Log(data.getDBError());
			return CM_ERROR;
		}
		else
			return CM_OK;
	}
	
	
	
	
	
	
	
	
	
	
	public int Update(CMData data){
		if(this.ST_ID == null) return CM_IDEMPTY;
		if(this.ST_ID.trim() == "") return CM_IDEMPTY;
		 
		String ST_Sql = "UPDATE EMPLOYEE ";
		
		
		ST_Sql = ST_Sql + "SET ROLE_ID=" + 		CM_setSQLString(this.ST_ActorID);
		ST_Sql = ST_Sql + ",COMP_ID=" + 		CM_setSQLString(this.ST_CompID);
		ST_Sql = ST_Sql + ",PERS_NAME=" + 		CM_setSQLString(this.ST_Name);
		ST_Sql = ST_Sql + ",PERS_SEX=" + 		CM_setSQLString(this.ST_Sex);
		ST_Sql = ST_Sql + ",PERS_BIRTH=" + 		CM_setSQLString(this.ST_Birthday);
		ST_Sql = ST_Sql + ",PERS_CODE=" + 		CM_setSQLString(this.ST_IDCard);
		ST_Sql = ST_Sql + ",PERS_ADDRESS=" + 	CM_setSQLString(this.ST_Address);
		ST_Sql = ST_Sql + ",PERS_TELE=" + 		CM_setSQLString(this.ST_TelNo);
		ST_Sql = ST_Sql + ",PERS_DEPART=" + 	CM_setSQLString(this.ST_Depart);
		ST_Sql = ST_Sql + ",PERS_POSITION=" + 	CM_setSQLString(this.ST_Position);
		ST_Sql = ST_Sql + ",PERS_MARK=" + 		CM_setSQLString(this.ST_Remark);
		ST_Sql = ST_Sql + ",STOR_ID=" + 		CM_setSQLString(this.ST_TransitID);
		ST_Sql = ST_Sql + ",PERS_PASSWD=" + 	CM_setSQLString(this.ST_Pwd);
		ST_Sql = ST_Sql + ",EDUCATION=" + 		CM_setSQLString(this.ST_Education);
		ST_Sql = ST_Sql + ",DOMICILE=" +  		CM_setSQLString(this.ST_Domicile);
		ST_Sql = ST_Sql + " WHERE PERS_USERNAME = " + CM_setSQLString(this.ST_ID);
		
		CM_Log(ST_Sql);
		if (data.DBExecute(ST_Sql) != CM_OK)
		{
			System.out.println(data.getDBError());
			return CM_ERROR;
		}
		else
			return CM_OK;

		
	}
	
	
	
	
	public int Delete(CMData data){
		if(this.ST_ID == null) return CM_IDEMPTY;
		if(this.ST_ID.trim() == "") return CM_IDEMPTY;
		 
		String ST_Sql = "DELETE FROM EMPLOYEE WHERE PERS_USERNAME = '";
		ST_Sql = ST_Sql + this.ST_ID + "'";
		
		CM_Log("employee delete sql is:"+ST_Sql);
	
		if (data.DBExecute(ST_Sql) != CM_OK){
			
			ST_Sql = "UPDATE EMPLOYEE SET IF_DELETE="+CM_DELETE+" WHERE PERS_USERNAME = '";
		    ST_Sql = ST_Sql + this.ST_ID + "'";
		   
		    CM_Log("employee ifdelete  sql is:"+ST_Sql);
			
		    if (data.DBExecute(ST_Sql) != CM_OK)
			{                                   
			data.DBRollback();                  
			return CM_ERROR;                    
			}           
			return CM_OK;	
			}
		else{
			return CM_OK;}

	}
	
	public int Delete(CMData data, String ST_ID){
		this.ST_ID = ST_ID;
		return Delete(data);
	}
	
	
	
}
