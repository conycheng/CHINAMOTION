/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : InsideMember.class   			                                       */
/*      Parent Class    : PersonalCustomer	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : InsideMember																     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     
                   getEmpoyee_Empoyee(String ST_ID)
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
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmcbusobj.customer.*;
import cm.*;
import cm.ebms.*;
public class InsideMember extends  PersonalCustomer  {
    Employee Employee_Employee;
    //=============================================================================
    //Name:InsideMember.getEmpoyee_Empoyee(String ST_ID)
    //Author:	wan zhong
    //Date:		2001-03-016
    //Discribtion:
    //			设内部员工的内部工号
    //ReturnValue:CM_OK---------successful
    //			  CM_ERROR-----System ERROR
    //==============================================================================		
    public int setEmpoyee_Empoyee(String ST_ID){
		return CM_OK;
	}
    //=============================================================================
    //Name:InsideMember.getEmpoyee_Empoyee(String ST_ID)
    //Author:	wan zhong
    //Date:		2001-03-016
    //Discribtion:
    //			取内部员工的内部工号
    //ReturnValue:CM_OK---------successful
    //			  CM_ERROR-----System ERROR
    //==============================================================================		
    public Employee getEmpoyee_Empoyee(String ST_ID){
		return Employee_Employee;
	}

}
