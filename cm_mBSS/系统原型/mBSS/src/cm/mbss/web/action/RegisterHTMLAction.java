/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.web.action;

import cm.web.controller.action.*;

import cm.web.controller.event.*;

import cm.mbss.web.event.*;
import cm.util.Resultobj;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.ServletContext;

public class RegisterHTMLAction implements HTMLAction 
{
	ServletContext ctx ;
	public void setServletContext(ServletContext context){
		this.ctx = context ; 
	}
    public void doStart(HttpServletRequest request){
   }
   
    public Event perform(HttpServletRequest request) throws Exception
    {
    	
    	return new SalesPackageEvent("","4");
    	
    }
    
    public void doEnd(HttpServletRequest request, Resultobj eventResponse)
    {
    	  String OptionString="";
        Resultobj rs1 = eventResponse ; 
        System.out.println("in do end .. " );
        if(rs1.getStatus()==-1){
        		request.getSession().setAttribute("CM_ERROR_STR","Connect to db Error!");
        		request.setAttribute("IFRAME_LINK" , "/mBSS/error.jsp");
        		return ; 
        }
      
      
        String v_ser_type  = rs1.getCell("ser_type",1);         
        String v_ser_desc  = rs1.getCell("ser_desc",1);
        String v_serv_mob  = rs1.getCell("serv_mob",1);         
        String v_serv_gmcc = rs1.getCell("serv_gmcc",1);
        String v_serv_ss   = rs1.getCell("serv_ss",1);
        String v_serv_chf  = rs1.getCell("serv_chf",1);         
        
        if (Integer.parseInt(v_serv_mob)==1)
        {               
				OptionString = 
					"mms_activation_3_2_1.jsp?pressedItem=1&serv_mob=" + v_serv_mob + 
					"&serv_gmcc=" + v_serv_gmcc + "&serv_ss=" + v_serv_ss + 
					"&serv_chf=" + v_serv_chf + "&ser_type="+ v_ser_type+"";
        } else if (Integer.parseInt(v_serv_gmcc)==1)
        {               
				OptionString = 
					"mms_activation_3_2_2.jsp?pressedItem=1&serv_mob=" + v_serv_mob + 
					"&serv_gmcc=" + v_serv_gmcc + "&serv_ss=" + v_serv_ss + 
					"&serv_chf=" + v_serv_chf + "&ser_type="+ v_ser_type+"";
        }else if (Integer.parseInt(v_serv_ss)==1)
        {               
				OptionString = 
					"mms_activation_3_2_3.jsp?pressedItem=1&serv_mob=" + v_serv_mob + 
					"&serv_gmcc=" + v_serv_gmcc + "&serv_ss=" + v_serv_ss + 
					"&serv_chf=" + v_serv_chf + "&ser_type="+ v_ser_type+"";
        }else if (Integer.parseInt(v_serv_chf)==1)
        {               
				OptionString =  
					"mms_activation_3_2_4.jsp?pressedItem=1&serv_mob=" + v_serv_mob + 
					"&serv_gmcc=" + v_serv_gmcc + "&serv_ss=" + v_serv_ss + 
					"&serv_chf=" + v_serv_chf + "&ser_type="+ v_ser_type+"";
        }
        
        request.setAttribute("IFRAME_LINK" , "/mBSS/hk/"+OptionString);
    }
}