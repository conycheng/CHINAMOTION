/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : ctinSendBack.class  			                               	         */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : 退厂单中间对象						     */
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

public class ctinSendBack  extends CMCTransObj {
		
	private String	ST_Locationin;	//调入地点ID
	private String	ST_Locationout;	//调出地点ID
	private String	ST_Date;	         //调拨时间
  private String	ST_Maker;          //制表人ID	
	private String	ST_Remark;	       //备注原因
	  	
	private String	ST_Billid;	        //调拨单编号
	private String	ST_LocationinName;	//调入地点名称
	private String	ST_LocationoutName;	//调出地点名称
  private String	ST_MakerName;	      //制表人名称
  private String	ST_BarCodeName;	    //(三码合一)返回名称
	private String	ST_Unit;            //单位
	
	private String	ST_TranType;            //交易类型
	                                        //SELECT="SELE"
	                                        //INSERT="51"
 
  private Vector	V_CommSet = new Vector();	    //商品集合
  private Vector	V_Detail = new Vector();	    //商品单品码集合
  
  private ctinDetail  ctindetail=new ctinDetail();
  
  //商品单品码集合
	public void setVDetail(Vector VDetail){
		V_Detail=VDetail;
	}	
	public Vector getVDetail(){
		return V_Detail;
	}
  
//商品集合
	public void setVCommSet(Vector VCommSet){
		V_CommSet=VCommSet;
	}	
	public Vector getVCommSet(){
		return V_CommSet;
	}
  

	public void setUnit(String Unit){
		ST_Unit=Unit;
	}	
	public String getUnit(){
		return ST_Unit;
	}

	public void setTranType(String TranType){
		ST_TranType=TranType;
	}	
	public String getTranType(){
		return ST_TranType;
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
	public void setDate(String StDate){
		ST_Date=StDate;
	}
	public String getDate(){
		return ST_Date;
	}
	
			
}
