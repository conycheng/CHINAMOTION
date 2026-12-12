/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.web.controller.action;

import cm.web.controller.event.*;
import cm.util.Resultobj;



import javax.servlet.http.HttpServletRequest;
import javax.servlet.ServletContext;

public class CreateUserHTMLAction implements HTMLAction 
{
	ServletContext ctx ;
	public void setServletContext(ServletContext context){
		this.ctx = context ; 
	}
    public void doStart(HttpServletRequest request){
   }
   
    public Event perform(HttpServletRequest request) throws Exception
    {
    	String user = request.getParameter("user_name");
    	String passwd = request.getParameter("passwd");
    	return new CreateUserEvent(user,passwd);
    	
    }
    
    public void doEnd(HttpServletRequest request, Resultobj eventResponse)
    {
    }
}