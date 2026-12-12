/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : ctinExchange.class  			                               	         */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a WholeSaleDetail class extends from BillObj						     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     */
/*      Creator         : WangYue                                                          */
/*      Create Date     : 2001-04-12                                                        */
/*      Last Update     :  				                                                           */
/*      Programming Language    : Java                                                       */
/*      compiler        : JDK1.3					          															           */
/*      Version         : 1.0                                                                */
/*      Package         : 		                     					                                 */
/*      Remarks         :                                                                    */
/*                                                                                           */
/*      Modification History                                                                 */
/*              Programmer    Date      Amendments                                           */
/*              																			                                       */
/*              .....                                                                        */
/*      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.                              */
/*********************************************************************************************/
package cm.ebms.cmc.cmctransobj;

import java.io.*;
import cm.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.*;
import java.util.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;

public class ctinExchange  extends CMCTransObj {
	
	
	private String	ST_Locationin;	//调入地点ID
	private String	ST_Locationout;	//调出地点ID
	private String	ST_Exchange;	  //调拨时间
  private String	ST_Maker;	      //制表人ID	
	private String	ST_Remark;	    //调拨原因
	  	
	private String	ST_Billid;	        //调拨单编号
	private String	ST_LocationinName;	//调入地点名称
	private String	ST_LocationoutName;	//调出地点名称
  private String	ST_MakerName;	      //制表人名称
  private String	ST_BarCodeName;	    //(三码合一)返回名称
	private String	ST_Unit;            //单位

	private String	ST_TranType;	    //调拨类型(41,42)
  
  private Vector 	V_CommOne;     //一类明细(三码合一)与CommOne类对应

//=============================================
	private Vector	V_Qty = new Vector();         //商品数量
  private Vector	V_BarCode = new Vector();	    //商品品类码/批次码(三码合一)

	//set and get V_CommOne method
	public void setCommOne(Vector CommOne){
		this.V_CommOne = CommOne;
	}
	public Vector getCommOne(){
		return this.V_CommOne;
	}
	  
	//set and get V_Qty method
	public void setQty(Vector Qty){
		V_Qty=Qty;
	}	
	public Vector getQty(){
		return V_Qty;
	}
	
	public void setBarCode(Vector BarCode){
		V_BarCode=BarCode;
	}	
	public Vector getBarCode(){
		return V_BarCode;
	}

	public void setTranType(String TranType){
		ST_TranType=TranType;
	}	
	public String getTranType(){
		return ST_TranType;
	}
	

	public void setUnit(String Unit){
		ST_Unit=Unit;
	}	
	public String getUnit(){
		return ST_Unit;
	}


	public void setMakerName(String MakerName){
		ST_MakerName=MakerName;
	}	
	public String getMakerName(){
		return ST_MakerName;
	}
	public void setMaker(String Maker){
		ST_Maker=Maker;
	}	
	public String getMaker(){
		return ST_Maker;
	}
			
	public void setLocationinName(String LocationinName){
		ST_LocationinName=LocationinName;
	}	
	public String getLocationinName(){
		return ST_LocationinName;
	}

	public void setLocationoutName(String LocationoutName){
		ST_LocationoutName=LocationoutName;
	}	
	public String getLocationoutName(){
		return ST_LocationoutName;
	}

	//set and get ST_Billid method
	public void setBillid(String Billid){
		ST_Billid=Billid;
	}	
	public String getBillid(){
		return ST_Billid;
	}

	//set and get ST_Locationin method
	public void setLocationin(String Locationin){
		ST_Locationin=Locationin;
	}
	public String getLocationin(){
		return ST_Locationin;
	}

	//set and get ST_Locationout method
	public void setLocationout(String Locationout){
		ST_Locationout=Locationout;
	}
	public String getLocationout(){
		return ST_Locationout;
	}
	
	//set and get ST_BarCode method	
	public void setBarCodeName(String BarCodeName){
		ST_BarCodeName=BarCodeName;
	}
	public String getBarCodeName(){
		return ST_BarCodeName;
	}

	//set and get ST_Remark method
	public void setRemark(String Remark){
		ST_Remark=Remark;
	}
	public String getRemark(){
		return ST_Remark;
	}
	//set and get ST_Exchange method
	public void setExchange(String Exchange){
		ST_Exchange=Exchange;
	}
	public String getExchange(){
		return ST_Exchange;
	}
	
			
}
