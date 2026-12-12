package cm.ebms.cmc.cmcejb;
import java.sql.*;
import java.util.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.gsm.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;

//==================================================================
//                                                                                           
//      Class IDCard    : ejbFunction.class   			            
//      Parent Class    : CMCEjb	                                
//      Related Class   :                                           
//      Creator         : liangchengguo                                                         
//      Create Date     : 2001-03-21                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel       : This Class for Function Management 		                     			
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
public class ejbGsmType extends GSM {

	protected 	String  mode_code;

	public String 	getGsmType(String gsmno,String modecode){
		
		String code=modecode.trim();
		
		int mode=1;
		mode=super.getGSM_Type(gsmno);
		
		if (mode==1){
			this.mode_code=code;
		}else if (mode==2) {
			this.mode_code=code.substring(0,6)+"CMB"+code.substring(9,12);		
		}else{
			this.mode_code=code.substring(0,6)+"CUT"+code.substring(9,12);
		}
		
		System.out.println("MODEMODE is "+this.mode_code);		
		return this.mode_code;
	}

}