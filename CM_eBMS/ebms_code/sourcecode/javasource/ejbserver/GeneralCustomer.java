/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : GeneralCustomer.class   			                                       */
/*      Parent Class    : PersonalCustomer	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : GeneralCustomer																     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     
		setMarried(String ST_ID)
		setType(String ST_ID)
		getMarried(String ST_ID)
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
public class GeneralCustomer extends  PersonalCustomer  {
    String ST_Married;
    String ST_Type;
    //=============================================================================
    //Name:GeneralCustomer.getMarried(String ST_ID)
    //Author:	wan zhong
    //Date:		2001-03-016
    //Discribtion:
    //			设普通客户的信息
    //ReturnValue:CM_OK---------successful
    //			  CM_ERROR-----System ERROR
    //==============================================================================		
   // public int setMarried(String ST_ID){
	//return CM_OK;
	//}
	//public int setType(String ST_ID){
	//	return CM_OK;
	//}
	//=============================================================================
    //Name:GeneralCustomer.getMarried(String ST_ID)
    //Author:	wan zhong
    //Date:		2001-03-016
    //Discribtion:
    //			取普通客户的信息
    //ReturnValue:CM_OK---------successful
    //			  CM_ERROR-----System ERROR
    //==============================================================================		
    public String getMarried(String ST_ID){
		return ST_Married;
	}
	public String getType(String ST_ID){
		return ST_Type;
	}
}
