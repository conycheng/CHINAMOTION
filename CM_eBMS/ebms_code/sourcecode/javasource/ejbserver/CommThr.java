/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
//                                                                                           
//      Class Name      : CommThr.class   			                                       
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




package cm.ebms.cmc.cmcbusobj.commodity;          
import cm.ebms.cmc.cmcbusobj.*;
import cm.*;

public class CommThr extends  Commodity{
	

	private String 	ST_Unit;			    //单位
	private int 	i_Count; 			      //数量
	private String	ST_BarCode;			  //外码         
	private Integer	I_State;			    //状态 
	private String	ST_ModelCode;		  //规格型号
	private String 	ST_ModelName; 		//品类名称
	
	private   Long 	  L_Qty;			    //数量(排序用),入库用
	private   Double 	D_inSinPrice;		//入库单价,入库用
	private   Double 	D_ThirdPrice;		//结算单价,入库用
	private   int 	  i_Detno;			  //序列号,入库用

	public void setDetno(int Detno){ 
		this.i_Detno=Detno;              
	}                                         
	public int getDetno(){
		return this.i_Detno;
	}

	public void setThirdPrice(Double ThirdPrice){ 
		this.D_ThirdPrice=ThirdPrice;              
	}                                         
	public Double getThirdPrice(){
		return this.D_ThirdPrice;
	}

	public void setinSinPrice(Double inSinPrice){ 
		this.D_inSinPrice=inSinPrice;              
	}                                         
	public Double getinSinPrice(){
		return this.D_inSinPrice;
	}
	
	public void setQty(Long Qty){ 
		this.L_Qty=Qty;              
	}                                         
	public Long getQty(){
		return this.L_Qty;
	}
	
	//set and get ST_Unit method
	public void setUnit(String Unit){
		this.ST_Unit = Unit;
	}
	
	public String getUnit(){
		return this.ST_Unit;
	}
	
	
	
	//set and get i_Count method
	public void setCount(int Count){
		this.i_Count = Count;
	}
	
	
	public int getCount(){
		return this.i_Count;
	}                  
	
	//set and get ST_BarCode method                                   
	                             
	public void setBarCode(String BarCode){
		this.ST_BarCode = BarCode;
	}
	
	public String getBarCode(){
		return this.ST_BarCode;
	}
	
	//set and get I_State method
	public void setState(Integer State){
		this.I_State = State;             
	}
	                                  
	public Integer getState(){
		return this.I_State;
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
	
	
	
	/**
    Name             : Valid
    Function         : Process the Class Validate
    Parameter        : null
    Return           : boolean;      success return true, failed return false;
    Author           : liangchengguo
    Last Update Date : 20001-3-16 16:00
    */                
	                                    
	public boolean Valid(){
		return CHECK_PASS;
	}
}
