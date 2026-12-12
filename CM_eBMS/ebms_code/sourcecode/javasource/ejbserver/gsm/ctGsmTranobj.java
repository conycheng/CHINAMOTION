//==================================================================
//                                                                                           
//      Class IDCard      : CMCTransObj.class   			            
//      Parent Class    : CMC	                                
//      Related Class   :                                           
//      Creator         : Huaquan.Chen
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
public class ctGsmTranobj  extends CMCTransObj 
		implements java.io.Serializable
{	
	public Vector V_GsmCust = new Vector();
	public Vector V_GsmFee = new Vector();
	public Vector V_GsmOpr = new Vector();
	public Vector V_GsmRealFee = new Vector();
	public int i_result;
	
	public String ST_ErrorMsg;
}