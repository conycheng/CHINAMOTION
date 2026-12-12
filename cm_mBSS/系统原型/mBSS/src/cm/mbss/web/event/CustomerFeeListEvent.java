/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.web.event;
import cm.web.controller.event.*;




public class CustomerFeeListEvent implements Event 
{
	
	private String gsm_no ;
	
	public CustomerFeeListEvent(String gsm_no) {
		this.gsm_no = gsm_no ; 
	}
	
	public String getGsm_no(){
		return this.gsm_no ; 
	}
	
	public String getEventName(){
		return "cm.mbss.ejb.action.CustomerAction";
	}
}