/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.web.controller.action;

import cm.web.controller.event.*;


import cm.util.Resultobj;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.ServletContext;

public class PaymentHTMLAction implements HTMLAction 
{
	ServletContext ctx ;
	public void setServletContext(ServletContext context){
		this.ctx = context ; 
	}
    public void doStart(HttpServletRequest request){
   }
   
    public Event perform(HttpServletRequest request) throws Exception
    {
    	String gsm_no = request.getParameter("gsm_no");
    	PaymentEvent enventt = new PaymentEvent(gsm_no);
    	String []fee_info = request.getParameterValues("fee_type");
    	if(fee_info!=null){
    		int len = fee_info.length;
    		for(int i = 0 ; i < len ; i++){
    		enventt.addFee(fee_info[i],request.getParameter(fee_info[i]));
    		}
    	}
    	
    	return enventt;
    	
    }
    
    public void doEnd(HttpServletRequest request, Resultobj eventResponse)
    {
    }
}