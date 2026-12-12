/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : Manufacture.class   			                                       */
/*      Parent Class    : CMCCopartnerObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : Manufacture																     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     
		isValid(String ST_No)
		setDetail(String ST_No)
		setDetail()
		getDetail(String ST_No)
		getDetail()		
		setName(String ST_No)
		setNo(String ST_No)
		setLevel(String ST_No)
		setAddress(String ST_No)
		setLegal(String ST_No)
		setContact(String ST_No)
		setPhone(String ST_No)
		setRemark(String ST_No)
		getName(String ST_No)
		getNo(String ST_No)
		getLevel(String ST_No)
		getAddress(String ST_No)
		getLegal(String ST_No)
		getContact(String ST_No)
		getPhone(String ST_No)
		getRemark(String ST_No)		
*/
/*                                																									         */
/*      Creator         : Wanzhong                                                         */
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
import cm.ebms.cmc.cmcbusobj.partner.*;
import cm.*;
import cm.ebms.*;

public class Manufacture extends CMCCopartnerObj {
		private String ST_ID;
    private int 	 i_Level;
    private String ST_Name;
    private String ST_Address;
    private String ST_LawPerson;
    private String ST_ConnPerson;
    private String ST_PhoneNo;
    private String ST_Remark;
    
    public void setLevel(int i_Input){
    	this.i_Level = i_Input;
    }
    public int getLevel(){
    	return this.i_Level;
    }
    
    public void setID(String ST_Input){
    	this.ST_ID = ST_Input;
    }
    public String getID(){
    	return this.ST_ID;
    }
    
    public void setName(String ST_Input){
    	this.ST_Name = ST_Input;
    }
    public String getName(){
    	return this.ST_Name;
    }
    
    public void setAddress(String ST_Input){
    	this.ST_Address = ST_Input;
    }
    public String getAddress(){
    	return this.ST_Address;
    }
    
    public void setLawPerson(String ST_Input){
    	this.ST_LawPerson = ST_Input;
    }
    public String getLawPerson(){
    	return this.ST_LawPerson;
    }
    
    public void setConnPerson(String ST_Input){
    	this.ST_ConnPerson = ST_Input;
    }
    public String getConnPerson(){
    	return this.ST_ConnPerson;
    }
    
    public void setRemark(String ST_Input){
    	this.ST_Remark = ST_Input;
    }
    public String getRemark(){
    	return this.ST_Remark;
    }
    
    public void setPhoneNo(String ST_Input){
    	this.ST_PhoneNo = ST_Input;
    }
    public String getPhoneNo(){
    	return this.ST_PhoneNo;
    }
    
//=============================================================================
//Name:getDetail(CMData data)
//		 getDetail(CMData data,String ST_ID)
//Author:	WanZhong
//Date:		2001-03-07
//Discribtion:
//			从数据库中取得分销商信息.
//ReturnValue:CM_OK---------successful
//			CM_ERROR-----System ERROR
//			CM_NOTFIND---Can not find this Actor
//warnning:Everyone before use  CMData must call this method 	
//==============================================================================    
    public int getDetail(CMData data){
    	return CM_OK;
    }
    
    public int getDetail(CMData data,String ST_ID){
    	return CM_OK;
    }
//=============================================================================
//Name:Insert(CMData data)
//		 update(CMData data)
//		 delete(CMData data)
//     delete(CMData data,String ST_ID)
//Author:	WanZhong
//Date:		2001-03-07
//Discribtion:DataBase Operation :Update Delete Insert
//ReturnValue:CM_OK---------successful
//			CM_ERROR-----System ERROR
//==============================================================================    
		public int Insert(CMData data){
			return CM_OK;
		}
		
		public int Update(CMData data){
			return CM_OK;
		}
		
		public int Delete(CMData data){
			return CM_OK;
		}
		
		public int Delete(CMData data, String ST_ID){
			return CM_OK;
		}

	 
}