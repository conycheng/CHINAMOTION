//==================================================================
//                                                                                           
//      Class IDCard    : ctQryMobileCode.class   			            
//      Parent Class    : CMC	                                
//      Related Class   :                                           
//      Creator         : zhangguihua                                                        
//      Create Date     : 2002-07-22
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel         : 		                     			
//      Modification History                                        
//      Programmer   Date      Amendments                  
//      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.     
//==================================================================
package cm.ebms.cmc.cmctransobj;
import java.io.*;
import cm.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.*;
import java.util.*;
import cm.ebms.cmc.cmctransobj.*;
public class ctQryMobileCode extends CMCTransObj 
		implements java.io.Serializable
{	
	public Vector V_ModelCodes = new Vector();
	public int    i_result;
	public String ST_ErrorMsg;
}