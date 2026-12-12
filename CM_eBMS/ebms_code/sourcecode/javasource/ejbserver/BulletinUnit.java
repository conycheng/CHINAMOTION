//==================================================================
//                                                                                           
//      Class IDCard    : BulletinUnit.class   			            
//      Parent Class    : CMCBusObj	                                
//      Related Class   :                                           
//      Creator         : zahngguihua                                                         
//      Create Date     : 2001-03-26                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel         : 		                     			
//      Remarks         :                                           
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
public class BulletinUnit extends  CMCBusObj  {
	
	//Attribute
	private String ST_B_Date;
	private String ST_Sender;
	private String ST_Subject;
	private String ST_B_Open;
	private String ST_Flag;
	private String ST_Content;

//===============================================================
//			Get&Set
//===============================================================
	//set and get I_IfDelete method
	public void setB_Date(String ST_B_Date){
		this.ST_B_Date=ST_B_Date;
	}
	
	public String getB_Date(){
		return ST_B_Date;
	}

	public void setSender(String ST_Sender){
		this.ST_Sender=ST_Sender;
	}
	
	public String getSender(){
		return ST_Sender;
	}

	public void setSubject(String ST_Subject){
		this.ST_Subject=ST_Subject;
	}
	
	public String getSubject(){
		return ST_Subject;
	}

	public void setB_Open(String ST_B_Open){
		this.ST_B_Open=ST_B_Open;
	}
	
	public String getB_Open(){
		return ST_B_Open;
	}

	public void setFlag(String ST_Flag){
		this.ST_Flag=ST_Flag;
	}
	
	public String getFlag(){
		return ST_Flag;
	}

	public void setContent(String ST_Content){
		this.ST_Content=ST_Content;
	}
	
	public String getContent(){
		return ST_Content;
	}
}
