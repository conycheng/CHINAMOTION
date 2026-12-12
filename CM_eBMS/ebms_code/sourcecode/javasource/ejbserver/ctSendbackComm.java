//==================================================================
//                                                                                           
//      Class IDCard    : ctChangeComm.class   			            
//      Parent Class    : CMC	                                
//      Related Class   :                                           
//      Creator         : Leon Shi                                                         
//      Create Date     : 2001-03-16                                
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
public class ctSendbackComm extends CMCTransObj 
		implements java.io.Serializable
{	
	public Account       account;
	public int 			i_result;
	public String 	ST_ErrorMsg;
	public String 	ST_OutModeName;
	public Vector   V_Price=new Vector();

}