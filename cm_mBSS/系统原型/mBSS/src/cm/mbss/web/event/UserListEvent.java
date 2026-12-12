/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.web.event;
import cm.web.controller.event.*;




public class UserListEvent implements Event 
{
	
	
	
	public UserListEvent() {
		
	}
	
	public String getEventName(){
		return "cm.bmss.ejb.action.UserListAction";
	}
}