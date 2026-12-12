//==================================================================
//                                                                                           
//      Class IDCard    : ctSales.class   			            
//      Parent Class    : CMC	                                
//      Related Class   :                                           
//      Creator         : Qin.JunJun                                                         
//      Create Date     : 2001-04-09                                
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
public class ctMaintainBill  extends CMCTransObj 
		implements java.io.Serializable
{	
	//public Vector V_Comm;			//存储一组商品对象；
	public Vector V_MaintainBill = new Vector(); 	//存储一组维修对象
	public int i_result;			//返回处理结果代码
	public String ST_ErrorMsg;//返回失败信息
}