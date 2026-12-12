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
public class ctQryExchange  extends CMCTransObj 
		implements java.io.Serializable
{	
	public String ST_TranSiteIn ; //调出交易点名称
	public String ST_TranSiteOut; //调入交易点名称
	public String ST_InBill;      //单号返回
	public String ST_this_date;   //系统日期返回
	public Vector V_ExchangeBill; //查询返回主单
	
	public ExchangeBill exchangebill; //返回调拨单对象
	
	public int i_result;
	public String ST_ErrorMsg;
}