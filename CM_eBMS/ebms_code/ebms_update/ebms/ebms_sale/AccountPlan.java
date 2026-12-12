//==================================================================
//                                                                                           
//      Class IDCard    : AccountPlan.class   			            
//      Parent Class    : Customer	                                
//      Related Class   :                                           
//      Creator         : Leon Shi                                                         
//      Create Date     : 2001-03-16                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel         : 		                     			
//      Remarks         :交易明细                                           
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
import java.util.*;
import com.cm.*;
import com.cm.db.* ;
public class AccountPlan extends  CMCBusObj implements java.io.Serializable   {
	
	public Integer I_GoodCount;
	public String ST_PlanID;
	public Float  F_Amount;
	public Integer I_IsBatch;
	public CommSet comm;
	//Add by Larry.Qin 2001-6-15 存放对于同一种销售计划的商品明细
	public Vector V_GoodsItem;
		
	
}
