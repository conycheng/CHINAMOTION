/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.web.controller.action;


import java.io.IOException;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Vector;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.*;
import javax.servlet.*;

// waf imports
import cm.web.util.I18nUtil;
import cm.web.controller.event.*;
import cm.util.Resultobj;


/**
 * Implementation of HTMLAction that processes a
 * user change in language.
 *
 */

public final class ChangeLocaleHTMLAction implements HTMLAction  {


    public static final String LOCALE = "com.sun.j2ee.blueprints.waf.LOCALE";
    ServletContext ctx ;

    public Event perform(HttpServletRequest request)throws Exception
    {
        // Extract attributes we will need
        String localeString = request.getParameter("locale");
        Locale locale = I18nUtil.getLocaleFromString(localeString);
        //MessageResources messages = getResources();
        HttpSession session = request.getSession();

        if (locale != null) {
            session.setAttribute(LOCALE,locale);
            return new ChangeLocaleEvent(locale);
        } else {
            throw new Exception("ChangeLocaleAction: Unable to change language to " + localeString);
        }
    }
    
    
	public void setServletContext(ServletContext context){
		this.ctx = context ; 
	}
    public void doStart(HttpServletRequest request){
    }
    
    public void doEnd(HttpServletRequest request, Resultobj eventResponse)
    {
    }
}
