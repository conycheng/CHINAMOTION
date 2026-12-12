/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.web.event;
import cm.web.controller.event.*;




public class SalesPackageEvent implements Event 
{
	
	
	private String ser_type ;
	private String model ;
	public SalesPackageEvent(String ser_type,String model) {
		this.ser_type = ser_type ; 
		this.model = model ; 
	}
	
	public String getModel(){
		return this.model ; 
	}
	
	public String getSer_type(){
		return this.ser_type ; 
	}
	
	public String getEventName(){
		return "cm.bmss.ejb.action.UserListAction";
	}
}