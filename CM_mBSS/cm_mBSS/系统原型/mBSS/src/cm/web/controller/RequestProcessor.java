/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
 * $Id: RequestProcessor.java,v 1.10 2001/10/26 22:55:53 ro89390 Exp $
 * Copyright 2001 Sun Microsystems, Inc. All rights reserved.
 * Copyright 2001 Sun Microsystems, Inc. Tous droits r?erv?.
 */
package cm.web.controller;

import java.util.Collection;
import java.util.HashMap;



import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.ServletException;
import cm.web.controller.*;
import cm.web.controller.event.*;
import cm.web.controller.action.*;
/**
 * This is the web tier controller for the sample application.
 *
 * This class is responsible for processing all requests received from
 * the Main.jsp and generating necessary events to modify data which
 * are sent to the ShoppingClientControllerWebImpl.
 *
 */
public class RequestProcessor implements java.io.Serializable {

    private ServletContext context;
    private HashMap urlMappings;

    /** Empty constructor for use by the JSP engine. */
    public RequestProcessor() {}


    public void init(ServletContext context) {
        this.context = context;
        urlMappings = (HashMap)context.getAttribute("URL_MAPPINGS");
    }

    /**
     * The UrlMapping object contains information that will match
     * a url to a mapping object that contains information about
     * the current screen, the HTMLAction that is needed to
     * process a request, and the HTMLAction that is needed
     * to insure that the propper screen is displayed.
    */

    private URLMapping getURLMapping(String urlPattern) {
        if ((urlMappings != null) && urlMappings.containsKey(urlPattern)) {
            return (URLMapping)urlMappings.get(urlPattern);
        } else {
            return null;
        }
    }


    /**
    * This method is the core of the RequestProcessor. It receives all requests
    *  and generates the necessary events.
    */
    public void processRequest(HttpServletRequest request) throws ServletException {
        Event ev = null;
        String fullURL = request.getRequestURI();
        // get the screen name
        String selectedURL = null;
        int lastPathSeparator = fullURL.lastIndexOf("/") + 1;
        if (lastPathSeparator != -1) {
            selectedURL = fullURL.substring(lastPathSeparator, fullURL.length());
        }
        
        
        //System.out.println("kkk " + request.getSession().getAttribute("SERVICE_LOCATOR"));
        //ServiceLocator sl = (ServiceLocator)request.getSession().getAttribute("SERVICE_LOCATOR");
        WebClientController wcc =  new WebClientController();
        wcc.init();
		try{
       HTMLAction action = getAction(selectedURL);
       if (action != null) {
           action.setServletContext(context);
           action.doStart(request);
           ev = action.perform(request);
           cm.util.Resultobj eventResponse = null;
           
           if (ev != null) {
               eventResponse  = wcc.handleEvent(ev);
           }
           action.doEnd(request, eventResponse);
        }
        } catch(Exception e) {}
        
    }

    /**
     * This method load the necessary HTMLAction class necessary to process a the
     * request for the specified URL.
     */

    private HTMLAction  getAction(String selectedUrl) {
        HTMLAction handler = null;
        URLMapping urlMapping = getURLMapping(selectedUrl);
        String actionClassString = null;
        if (urlMapping != null) {
            actionClassString = urlMapping.getAction();
            if (urlMapping.isAction()) {
                try {
                    handler = (HTMLAction)getClass().getClassLoader().loadClass(actionClassString).newInstance();
                } catch (Exception ex) {
                    System.err.println("RequestProcessor caught loading action: " + ex);
                }
            }
        }
        return handler;
    }

}
