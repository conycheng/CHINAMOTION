/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.web.controller.event;




public class CreateUserEvent implements Event 
{
	
	private String user ;
	private String passwd ; 
	public CreateUserEvent(String user,String passwd) {
		this.user = user ; 
		this.passwd = passwd ; 
	}
	public String getUser(){return this.user;}
	public String getPasswd(){return this.passwd;}
	
	public String getEventName(){
		return "cm.ejb.controller.action.CreateUserEJBAction";
	}
}