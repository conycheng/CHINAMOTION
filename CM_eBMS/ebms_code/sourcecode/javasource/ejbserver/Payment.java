//==================================================================
//                                                                                           
//      Class IDCard    : Payment.class   			            
//      Parent Class    : CMCBusObj	                                
//      Related Class   :                                           
//      Creator         : Leon Shi                                                         
//      Create Date     : 2001-03-16                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel         : 		                     			
//      Remarks         :交易中的付款明细                                           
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


package cm.ebms.cmc.cmcbusobj;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import java.sql.*;
import java.io.*;
public class Payment extends  CMCBusObj implements java.io.Serializable   {
	
	public String ST_MoneyType;
	public String ST_PayType;
	public Float  F_Money;
	public String ST_Remark;
	
}
