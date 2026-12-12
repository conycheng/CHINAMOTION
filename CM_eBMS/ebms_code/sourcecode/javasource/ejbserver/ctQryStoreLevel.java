//==================================================================
//                                                                                           
//      Class IDCard    : ctQryStorelevel.class   			            
//      Parent Class    : CMC	                                
//      Related Class   :                                           
//      Creator         : Wang Yue                                                         
//      Create Date     : 2001-03-31                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel         : 		                     			
//      Remarks         :This is a Comm Class for Trans Data from 
//						EJB to Servlet.                                            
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
package cm.ebms.cmc.cmctransobj;
import java.io.*;
import cm.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.*;
import java.util.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
public class ctQryStoreLevel  extends CMCTransObj
		implements java.io.Serializable
{	
	public OrderBill orderbill;
	public InDepotBill indepotbill;
	public Vector V_OrderBill;
	public Vector V_InDepotBillDetail;
	
	public String ST_ThisDate;
	public String ST_InBill;
	public int i_result;
	public String ST_ErrorMsg;
}