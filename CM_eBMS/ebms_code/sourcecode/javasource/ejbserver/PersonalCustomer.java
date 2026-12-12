/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/********************************************************************************************
/*                                                                                           
/*      Class IDCard      : PersonalCustomer.class   			                                       
/*      Parent Class    : Customer	                                                           
/*      Related Class   :                                                                    
/*      Description     : PersonalCustomer																     
/*      Fields          : 			                          								                   
/*      Methods         :    																                   					     
/*		insert()
/*		delete()
/*		setDetail()
/*		setDetail(String ST_ID)
/*		getDetail()
/*		getDetail(String ST_ID)
/*		
/*		setCareer()
/*		setSex()
/*		setHomeAddress()
/*		setBirthday()
/*		setCardNumber()
/*		
/*		getCareer()
/*		getSex()
/*		getHomeAddress()
/*		getBirthday()
/*		getCardNumber()
/*		
/*		
/*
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
/*              Programmer    Date                Amendments                                 */
/*              Larry.Qin			2001-04-08          增加注释信息                               */
/*              Larry.Qin			2001-04-10					修改客户资料删除方式（设置删除标志位）     */
/*              Larry.Qin     2001-04-10					修改数据插入的语法错误。					         */
/*                                																						               */
/*              .....                                                                        */
/*      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.                              */
/*********************************************************************************************/

package cm.ebms.cmc.cmcbusobj.customer;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmcbusobj.customer.*;
import cm.*;
import cm.ebms.*;
import java.sql.*;
public class PersonalCustomer extends  Customer implements java.io.Serializable {
		private  String 	ST_ID;				//客户编号      
		private  String 	ST_MembID;			//会员编号		 				
		private  String 	ST_Name;			//客户名称	
		private	 String 	ST_Sex;				//客户性别   	
		private  Integer  	I_Age;  			//客户年龄
		private  String 	ST_TelNo;     //联系电话 							
   
    private  String 	ST_MemDate;		//会员入会时间					
    private  String 	ST_Address;		//会员住址
    private  String 	ST_Remark; 		//备注
    private  String 	ST_IDCard; 		//证件号码
    private	 String 	ST_Married;		//是否结婚
    private  String 	ST_Career;		//客户职业
    private  String 	ST_Type;		//客户类型





		                           
//=================================================================
//Get & Set                        
//=================================================================
		public String getIDCard(){             
				return this.ST_IDCard;         
		}                                      
		public void setIDCard(String IDCard){  
				this.ST_IDCard = IDCard; 
		} 		      
		
		public String getMembID(){                 
				return this.ST_MembID;   
		}                                      		          
		                                     
		public void setMembID(String MembID){    
				this.ST_MembID = MembID;         
			                                   
		}                                      
		
		public String getMemDate(){                 
				return this.ST_MemDate;             
		}                                      
		public void setMemDate(String MemDate){    
				this.ST_MemDate = MemDate;         
			                                   
		}                                      
				
		
		
		public String getID(){     
				return this.ST_ID; 
		}
		public void setID(String ST_Input){
				this.ST_ID = ST_Input;
			
		}
		
		public String getName(){
				return this.ST_Name;
		}
		public void setName(String ST_Input){
				this.ST_Name = ST_Input;
				
		}
		
		public String getTelNo(){
				return this.ST_TelNo;
		}
		public void setTelNo(String ST_Input){
				this.ST_TelNo = ST_Input;
				
		}	
		
		public String getAddress(){
				return this.ST_Address;
		}
		public void setAddress(String ST_Input){
				this.ST_Address = ST_Input;
				
		}	
		
		public String getCareer(){
				return this.ST_Career;
		}
		public void setCareer(String ST_Input){
				this.ST_Career = ST_Input;
				
		}		
		
		public String getType(){
				return this.ST_Type;
		}
		public void setType(String ST_Input){
				this.ST_Type = ST_Input;
				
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
		
		public Integer getAge(){
				return this.I_Age;
		}
		public void setAge(Integer i_Input){
				this.I_Age =i_Input;
				
		}
	
    //=============================================================================
    //IDCard:PersonalCustomer.getDetail(CMData data)
    //Author:	wan zhong
    //Date:		2001-03-16
    //Discribtion:
    //			取个人用户详细信息
    //ReturnValue:CM_OK---------successful
    //			  CM_ERROR-----System ERROR
    //==============================================================================		
    public int getDetail(CMData data){
        String ST_Sql;
		ST_Sql = "SELECT CUST_ID,CUST_MEMB_ID,CUST_NAME,CUST_SEX,"
		       + "CUST_AGE,CUST_TELE,CUST_TRAN_TYPE,CUST_TRAN_BILL,"
		       + "CUST_TRAN_COUNT,CUST_TRAN_AMOUNT,CUST_MEM_DATE,"
		       + "CUST_ADDRESS,CUST_MARK,CUST_IDCARD,CUST_CAREER,"
		       + "CUST_MARRIED,CUST_TYPE "
		       + " FROM SUPPLIER WHERE CUST_ID='" + this.ST_ID + "' AND CUST_TYPE='"+this.ST_Type+"'";
		ResultSet   resSet;
		String  s1;
    	Integer s2;
		try{
		    resSet = data.DBSelect(ST_Sql);
		    if(resSet==null) return CM_ERROR;
		    if(!resSet.next()){
		        return CM_NOTFIND;
		    }
		    this.ST_ID=			resSet.getString("CUST_ID");
		    this.ST_Name=		resSet.getString("CUST_NAME");
			this.ST_IDCard=		resSet.getString("CUST_IDCARD");
			this.ST_TelNo=		resSet.getString("CUST_TELE");
			this.ST_Address=	resSet.getString("CUST_ADDRESS");
			this.ST_Career=		resSet.getString("CUST_CAREER");
			this.ST_Married=	resSet.getString("CUST_MARRIED");
			this.ST_Sex=		resSet.getString("CUST_SEX");
			this.ST_Remark=		resSet.getString("CUST_MARK");
			
			s1	=	resSet.getString("CUST_AGE");
            s2 = (s1 != null) ? new Integer(s1) : new Integer(0);
			this. I_Age=s2;	
				
			this.ST_MembID=		resSet.getString("CUST_MEMB_ID");
			this.ST_MemDate=	resSet.getString("CUST_MEM_DATE");
			this.ST_Type=		resSet.getString("CUST_TYPE");
	      }
	    catch (SQLException e)
         { 
         }
		return CM_OK;
	}
		
	public int getDetail(CMData data,String ST_Input){
	  this.ST_ID = ST_Input;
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
	  if(this.ST_ID == null) return CM_IDEMPTY;
	  if(this.ST_ID.trim() == "") return CM_IDEMPTY;
	  String ST_Sql = " INSERT INTO CUSTOMER(CUST_ID,CUST_NAME,CUST_IDCARD,CUST_TELE,CUST_ADDRESS,CUST_CAREER,CUST_MARRIED,CUST_SEX,CUST_MARK,CUST_AGE,CUST_MEMB_ID,CUST_MEM_DATE,CUST_TYPE) VALUES("
               + CM_setSQLString(this.ST_ID)
               //+ "SEQ_CUST.NEXTVAL"
               +","+ CM_setSQLString(this.ST_Name)
               +","+ CM_setSQLString(this.ST_IDCard)
               +","+ CM_setSQLString(this.ST_TelNo)
               +","+ CM_setSQLString(this.ST_Address)
               +","+ CM_setSQLString(this.ST_Career)
               +","+ CM_setSQLString(this.ST_Married)
               +","+ CM_setSQLString(this.ST_Sex)
               +","+ CM_setSQLString(this.ST_Remark)
               +","+ CM_setSQLString(this.I_Age)
               +","+ CM_setSQLString(this.ST_MembID) 
               +","+ CM_setSQLStringDate(this.ST_MemDate)
               +","+ CM_setSQLString(this.ST_Type)     
               +" )";
      CM_Log(ST_Sql);
    if (data.DBExecute(ST_Sql) != CM_OK){
      CM_Log(data.getDBError());    
      return CM_ERROR;
    }
    return CM_OK;
	}
		
		
		
		
		
		
		
	public int Update(CMData data){
	  if(this.ST_ID == null) return CM_IDEMPTY;
	  if(this.ST_ID.trim() == "") return CM_IDEMPTY;
	  String ST_Sql= "UPDATE CUSTOMER SET ";
      ST_Sql=ST_Sql+ "CUST_NAME="+CM_setSQLString(this.ST_Name);
      ST_Sql=ST_Sql+ ",CUST_IDCARD=  "+CM_setSQLString(this.ST_IDCard);
      ST_Sql=ST_Sql+ ",CUST_TELE= "+CM_setSQLString(this.ST_TelNo);
      ST_Sql=ST_Sql+ ",CUST_ADDRESS=     "+CM_setSQLString(this.ST_Address);
      ST_Sql=ST_Sql+ ",CUST_CAREER="+CM_setSQLString(this.ST_Career);
      ST_Sql=ST_Sql+ ",CUST_MARRIED= "+CM_setSQLString(this.ST_Married);
      ST_Sql=ST_Sql+ ",CUST_SEX= "+CM_setSQLString(this.ST_Sex);
      ST_Sql=ST_Sql+ ",CUST_MARK= "+CM_setSQLString(this.ST_Remark);
      ST_Sql=ST_Sql+ ",CUST_AGE= "+CM_setSQLString(this.I_Age);
      ST_Sql=ST_Sql+ ",CUST_MEMB_ID= "+CM_setSQLString(this.ST_MembID);
      ST_Sql=ST_Sql+ ",CUST_MEM_DATE= "+CM_setSQLStringDate(this.ST_MemDate);
      ST_Sql=ST_Sql+ ",CUST_TYPE= "+CM_setSQLString(this.ST_Type);
      ST_Sql=ST_Sql+ " WHERE CUST_ID='"+this.ST_ID+"' AND CUST_TYPE='"+this.ST_Type+"'";
      
	if (data.DBExecute(ST_Sql) != CM_OK)    return CM_ERROR;
		return CM_OK;
	} 
	
	
	
	
	
	
	
	
	
	
		
	public int Delete(CMData data){
		if(this.ST_ID == null) return CM_IDEMPTY;
		if(this.ST_ID.trim() == "") return CM_IDEMPTY;
			
		String ST_Sql = "DELETE FORM CUSTOMER "+ 
                			" WHERE CUST_ID='"+this.ST_ID+"' AND CUST_TYPE='"+this.ST_Type+"'";
        
        CM_Log("customer delete  sql is:"+ST_Sql);
        
        if (data.DBExecute(ST_Sql) != CM_OK) {
 			
 			ST_Sql = "UPDATE CUSTOMER SET IF_DELETE  = "+CM_DELETE+ 
                			" WHERE CUST_ID='"+this.ST_ID+"' AND CUST_TYPE='"+this.ST_Type+"'";
 			
 			CM_Log("customer ifdelete  sql is:"+ST_Sql);
			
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
		    this.ST_ID = ST_Input;
			return Delete(data);
		}
} 
