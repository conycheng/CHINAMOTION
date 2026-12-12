/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           
/*      Class Name      : Supply.class   			                                       
/*      Parent Class    : CMCCopartnerObj	                                                           
/*      Related Class   :                                                                    
/*      Description     : Supply																     
/*      Fields          : 			                          								                   
/*      Methods         :    																                   					     
/*							isValid(String ST_Input)
/*							getDetail(String ST_Input)
/*							getDetail()		
/*							setName(String ST_Input)
/*							setNo(String ST_Input)
/*							setLevel(String ST_Input)
/*							setAddress(String ST_Input)
/*							setLegal(String ST_Input)
/*							setContact(String ST_Input)
/*							setPhone(String ST_Input)
/*							setRemark(String ST_Input)
/*							getName()
/*							getNo()
/*							getLevel()
/*							getAddress()
/*							getLegal()
/*							getContact()
/*							getPhone()
/*							getRemark()		
/*                                																									         
/*      Creator         : Wanzhong                                                         
/*      Create Date     : 2001-03-16                                                         */
/*      Last Update     :  				                                                           */
/*      Programming Language    : Java                                                       */
/*      compiler        : JDK1.3					          															           */
/*      Version         : 1.0                                                                */
/*      Package         : 		                     					                                 */
/*      Remarks         :                                                                    */
/*                                                                                           */
/*      Modification History                                                                 */
/*              Programmer    Date      Amendments                                           */
/*              																			                                       */
/*                                 																						               */
/*                                																									         */
/*                                																						               */
/*              .....                                                                        */
/*      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.                              */
/*********************************************************************************************/

package cm.ebms.cmc.cmcbusobj.partner;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.*;
import cm.ebms.*;
import java.sql.*;
public class Supply extends CMCCopartnerObj {
    
   private 	String   ST_No;		
   private 	String   ST_Level;	
   private 	String   ST_Name;	
   private	String   ST_Address;    
   private 	String   ST_Legal;	
   private 	String   ST_Contact;
   private 	String   ST_Phone;	
   							    
                                   
   private	String   ST_Remark;     
    
    
    
    
    //=============================================================================
    // Get & Set
    //==============================================================================		
    public  int setName(String ST_Input){
        this.ST_Name=ST_Input;
        return CM_OK;
    }
    public  int setNo(String ST_Input){
        this.ST_No=ST_Input;
        return CM_OK;
    }
    public  int setLevel(String ST_Input){
        this.ST_Level=ST_Input;
        return CM_OK;
    }
    public  int setAddress(String ST_Input){
        this.ST_Address=ST_Input;
        return CM_OK;
    }
    public  int setLegal(String ST_Input){
        this.ST_Legal=ST_Input;
        return CM_OK;
    }
    public  int setContact(String ST_Input){
        this.ST_Contact=ST_Input;
        return CM_OK;
    }
    public  int setPhone(String ST_Input){
        this.ST_Phone=ST_Input;
        return CM_OK;
    }
    public  int setRemark(String ST_Input){
        this.ST_Remark=ST_Input;
        return CM_OK;
    }
    public  String getName(){
        return this.ST_Name;
    }
    public  String getNo(){
        return this.ST_No;
    }
    public  String getLevel(){
        return this.ST_Level;
    }
    public  String getAddress(){
        return this.ST_Address;
    }
    public  String getLegal(){
        return this.ST_Legal;
    }
    public  String getContact(){
        return this.ST_Contact;
    }
    public  String getPhone(){
        return this.ST_Phone;
    }
    public  String getRemark(){
        return this.ST_Remark;
    }
    
    
    //=============================================================================
    //Name:Supply.isValid(String ST_Input)
    //Author:	wan zhong
    //Date:		2001-03-016
    //Discribtion:
    //			设供应商详细信息
    //ReturnValue:CM_OK---------successful
    //			  CM_ERROR-----System ERROR
    //==============================================================================		
    public int isValid(String ST_Input){
        return CM_OK;
    }
    
    
    
    
    //=============================================================================
    //Name:Supply.getDetail(CMData data,String ST_Input)
    //						getDetail(CMData data)
    //Author:	wan zhong
    //Date:		2001-03-016
    //Discribtion:
    //			取供应商详细信息
    //ReturnValue:CM_OK---------successful
    //			  CM_ERROR-----System ERROR
    //==============================================================================		
    public  int getDetail(CMData data){
        String ST_Sql;
        ST_Sql = "SELECT SUPPLY_ID,SUPPLY_LEVEL,SUPPLY_NAME,"
               + "SUPPLY_ADDRESS,SUPPLY_CORPERATION,SUPPLY_HUMAN,"
               + "SUPPLY_TELE,SUPPLY_FAX,SUPPLY_EMAIL,SUPPLY_MARK " 
               + " FROM SUPPLIER WHERE SUPPLY_ID='" + this.ST_No + "'";
        
        CM_Log("Supply getdetail sql is"+ST_Sql);
        
        ResultSet   resSet;
        try{
            resSet = data.DBSelect(ST_Sql);
            if(resSet==null) return CM_ERROR;
            if(!resSet.next()){
                return CM_NOTFIND;
            }
            this.ST_No=		resSet.getString("SUPPLY_ID");
            this.ST_Level=	resSet.getString("SUPPLY_LEVEL");
            this.ST_Name=	resSet.getString("SUPPLY_NAME");
            this.ST_Address=resSet.getString("SUPPLY_ADDRESS");
            this.ST_Contact=resSet.getString("SUPPLY_CORPORATION");
            this.ST_Legal=	resSet.getString("SUPPLY_HUMAN");
            this.ST_Phone=	resSet.getString("SUPPLY_TELE");
            this.ST_Remark=	resSet.getString("SUPPLY_MARK");
        }
        catch (SQLException e)
        { 
        }
        return CM_OK;
    }
    
    
    public  int getDetail(CMData data,String ST_Input){
        this.ST_No = ST_Input;
			if(getDetail(data) != CM_OK)
				return CM_ERROR;
    	return CM_OK;
    }
 
 
 
    //=============================================================================
    //Name:Insert(CMData data)
    //		 Updata(CMData data)
    //		 Delete(CMData data,String ST_Input)
    //Author:	WanZhong
    //Date:		2001-03-07
    //Discribtion:DataBase Operation :Update Delete Insert.
    //ReturnValue:CM_OK---------successful
    //			CM_ERROR-----System ERROR
    //==============================================================================    
	public int Insert(CMData data){
	    if(this.ST_No == null) return CM_IDEMPTY;
	    if(this.ST_No.trim() == "") return CM_IDEMPTY;
	    String ST_Sql = "INSERT INTO SUPPLIER(SUPPLY_ID,SUPPLY_LEVEL,SUPPLY_NAME,"
               + "SUPPLY_ADDRESS,SUPPLY_CORPORATION,SUPPLY_HUMAN,"
               + "SUPPLY_TELE,SUPPLY_MARK)  VALUES(";
        //SUPPLY_FAX,SUPPLY_EMAIL,
               
	    ST_Sql=ST_Sql     +CM_setSQLString(this.ST_No);
		ST_Sql=ST_Sql+"," +CM_setSQLString(this.ST_Level);
		ST_Sql=ST_Sql+"," +CM_setSQLString(this.ST_Name);
		ST_Sql=ST_Sql+"," +CM_setSQLString(this.ST_Address);
		ST_Sql=ST_Sql+"," +CM_setSQLString(this.ST_Legal);
		ST_Sql=ST_Sql+"," +CM_setSQLString(this.ST_Contact);
		ST_Sql=ST_Sql+"," +CM_setSQLString(this.ST_Phone);
		ST_Sql=ST_Sql+"," +CM_setSQLString(this.ST_Remark);
		ST_Sql=ST_Sql+")";
		
		CM_Log("Supply insert sql is"+ST_Sql);

		if (data.DBExecute(ST_Sql) != CM_OK){
			data.DBRollback();
			return CM_ERROR;
			}
		else{
			return CM_OK;}
	}
	
	
		
	public int Update(CMData data){
	    if(this.ST_No == null) return CM_IDEMPTY;
	    if(this.ST_No.trim() == "") return CM_IDEMPTY;
	    String ST_Sql = "UPDATE SUPPLIER SET ";
	   
	    ST_Sql=ST_Sql+" SUPPLY_ID ="+        CM_setSQLString(this.ST_No);
		ST_Sql=ST_Sql+",SUPPLY_LEVEL="+	 	 CM_setSQLString(this.ST_Level);
	    ST_Sql=ST_Sql+",SUPPLY_NAME="+		 CM_setSQLString(this.ST_Name);
		ST_Sql=ST_Sql+",SUPPLY_ADDRESS="+	 CM_setSQLString(this.ST_Address);
		ST_Sql=ST_Sql+",SUPPLY_CORPORATION="+CM_setSQLString(this.ST_Legal);
		ST_Sql=ST_Sql+",SUPPLY_HUMAN="+	 	 CM_setSQLString(this.ST_Contact);
		ST_Sql=ST_Sql+",SUPPLY_TELE="+		 CM_setSQLString(this.ST_Phone);
		ST_Sql=ST_Sql+",SUPPLY_MARK="+		 CM_setSQLString(this.ST_Remark);
		ST_Sql = ST_Sql +  " WHERE SUPPLY_ID='" + this.ST_No + "'";                 
		
	    CM_Log("Supply update sql is"+ST_Sql);

		
		if (data.DBExecute(ST_Sql) != CM_OK){
			data.DBRollback();
			return CM_ERROR;
			}
		else{
			return CM_OK;}
	}
	
	
	
		
	public int Delete(CMData data){
	    if(this.ST_No == null) return CM_IDEMPTY;
		if(this.ST_No.trim() == "") return CM_IDEMPTY;
		String ST_Sql = "DELETE FROM SUPPLIER WHERE SUPPLY_ID = '";  
		ST_Sql = ST_Sql + this.ST_No + "'";
		
		CM_Log("Supply delete sql is"+ST_Sql);

		if (data.DBExecute(ST_Sql) != CM_OK){
			
			ST_Sql = "UPDATE  SUPPLIER  SET  IF_DELETE="+CM_DELETE+" WHERE SUPPLY_ID = '";  
			ST_Sql = ST_Sql + this.ST_No + "'";
			
			CM_Log("supply ifdelete  sql is:"+ST_Sql);
			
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
		
	public int Delete(CMData data, String ST_Input){
	    this.ST_No = ST_Input;
		return Delete(data);
	}
}