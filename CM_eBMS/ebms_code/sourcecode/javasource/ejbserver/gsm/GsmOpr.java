package cm.ebms.cmc.cmctransobj;                               
                                                               
import java.io.*;                                              
import cm.*;                                                   
import cm.ebms.cmc.cmcbusobj.*;                                
import cm.ebms.cmc.*;                                          
import java.util.*;                                            
import cm.ebms.cmc.cmctransobj.*;                              
                                                               
/**                                                            
	Description: an object of translate of GSM Business.        
	@author Huaquan.Chen                                        
	@since 2001-12-01                                           
      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.  
*/                                                             
public class GsmOpr  extends CMCTransObj                     
		implements java.io.Serializable                          
{	
	 public String old_id ;                                                            
	 public String new_id ;
	 public String opr_code;
	 public GsmFee opr_ctGsmFee = new GsmFee() ;
	 
	 
}                                                              