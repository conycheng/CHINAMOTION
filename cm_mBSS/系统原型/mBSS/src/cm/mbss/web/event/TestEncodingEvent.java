/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.web.event;
import cm.web.controller.event.*;




public class TestEncodingEvent implements Event 
{
	
	
	
	public TestEncodingEvent() {
		
	}
	
	public String getEventName(){
		return "cm.bmss.ejb.action.TestEncEJBAction";
	}
}