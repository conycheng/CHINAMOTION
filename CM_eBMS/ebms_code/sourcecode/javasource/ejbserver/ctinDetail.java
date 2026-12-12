/*********************************************************************************************/
//                                                                                           
//      Class Name      : ctinDetail.class   			                                       
//      Parent Class    : commodity	                                                        
//      Related Class   :                                                                    
//      Description     : It is third type class of commodity 																     */
//      Fields          : 			                          								                   */
//      Methods         :    																                   					     */																		         				 */
//                       																 															       */
//                                																									         */
//      Creator         : liangchengguo                                                      
//      Create Date     : 2001-03-16                                                         
//      Last Update     :  				                                                     
//      Programming Language    : Java                                                      
//      compiler        : JDK1.3					          															           */
//      Version         : 1.0                                                               
//      Package         : 		                     					                                 */
//      Remarks         :                                                                    
//                                                                                           
//      Modification History                                                                 
//              Programmer    Date      Amendments                                           
//              																			                                       */
//                                 																						               */
//                                																									         */
//                                																						               */
//              .....                                                                        
//      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.                              
/*********************************************************************************************/




package cm.ebms.cmc.cmctransobj;

import java.io.*;
import cm.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.*;
import java.util.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;

public class ctinDetail extends  CMCTransObj{
	
	private String	ST_BarCode;	   //外码         
	private Long  	L_Qty; 			   //数量
	private String 	ST_Memo;       //备注
	
	private String	ST_ModelCode;	 //规格型号
	private String 	ST_ModelName;  //品类名称
	
	
	//set and get ST_Memo method
	public void setMemo(String Memo){
		this.ST_Memo = Memo;
	}
	public String getMemo(){
		return this.ST_Memo;
	}

	//set and get ST_Qty method
	public void setQty(Long Qty){
		this.L_Qty = Qty;
	}
	public Long getQty(){
		return this.L_Qty;
	}
		
	//set and get ST_ModelCode method
	public void setModelCode(String ModelCode){
		this.ST_ModelCode = ModelCode;
	}
	public String getModelCode(){
		return this.ST_ModelCode;
	}
	
	//set and get ST_ModelName method
	public void setModelName(String ModelName){
		this.ST_ModelName = ModelName;
	}
	public String getModelName(){
		return this.ST_ModelName;
	}

	//set and get ST_BarCode method
	public void setBarCode(String BarCode){
		this.ST_BarCode = BarCode;
	}
	public String getBarCode(){
		return this.ST_BarCode;
	}

	
}
