/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.web.event;
import cm.web.controller.event.*;




public class CustomerPaymentNoEvent implements Event 
{
	public CustomerPaymentNoEvent() {
	}
	
	public String getEventName(){
		return "cm.mbss.ejb.action.CustomerAction";
	}
}