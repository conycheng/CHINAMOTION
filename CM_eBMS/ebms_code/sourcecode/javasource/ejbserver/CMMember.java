/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : CMMember.class   			                                       */
/*      Parent Class    : PersonalCustomer	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : CMMember																     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     
		setDateJoin(String ST_ID)
		setType(String ST_ID)
		getDateJoin(String ST_ID)
		getType(String ST_ID)                   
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

package cm.ebms.cmc.cmcbusobj.customer.personal;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.customer.*;
import cm.*;
import cm.ebms.*;
public class CMMember extends  PersonalCustomer  {
    String ST_DateJoin;
    String ST_Type;
    String ST_MemberID;
//=============================================================================
//Get & Set
//==============================================================================		
		public String getMemberID(){
				return this.ST_MemberID;
		}
		public void setMemberID(String ST_Input){
				this.ST_MemberID = ST_Input;
		}
		
		public String getDateJoin(){
				return this.ST_DateJoin;
		}
		public void setDateJoin(String ST_Input){
				this.ST_DateJoin = ST_Input;
		}
		
		public String getType(){
				return this.ST_Type;
		}
		public void setID(String ST_Input){
				this.ST_Type = ST_Input;
		}
		//=============================================================================
//Name:Insert(CMData data)
//		 Updata(CMData data)
//		 Delete(CMData data,String ST_ID)
//Author:	WanZhong
//Date:		2001-03-07
//Discribtion:DataBase Operation :Update Delete Insert.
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
