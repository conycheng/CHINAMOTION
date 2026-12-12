/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
 * $Id: SignOnFilter.java,v 1.7 2001/10/20 05:34:39 gmurray Exp $
 * Copyright 2001 Sun Microsystems, Inc. All rights reserved.
 * Copyright 2001 Sun Microsystems, Inc. Tous droits r?erv?.
 */

package cm.web.filter;

import javax.servlet.ServletException;
import javax.servlet.ServletContext;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.http.HttpSession;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.io.OutputStreamWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Vector;
import java.util.Iterator;
import java.net.URL;

//import cm.mbss.ejb.SignOnEJB;
import cm.util.Resultobj;
import cm.web.controller.event.*;
import cm.web.controller.*;

public class SignOnFilter implements Filter {



    // these static strings define where to put/get things
    public static final String FORM_SIGNON_URL = "sign.do";
    public static final String FORM_USER_NAME = "user_name";
    public static final String FORM_PASSWORD = "passwd";
    public static final String SESSION_USER_NAME = "j_signon_username";
    public static final String SIGNED_ON_USER_SESSION_KEY = "j_signon";
    public static final String ORIGINAL_URL_SESSION_KEY = "j_signon_original_url";
    public static final String CREATE_USER_URL = "j_create_user";

    private HashMap protectedResources;
    private FilterConfig config = null;
    private String signOnErrorPage = null;
    private String signOnPage = null;
    private String userCreationError = null;

    public void init(FilterConfig config) throws ServletException {
        this.config = config;
        URL protectedResourcesURL = null;
        try {
        		System.out.println("SignOn init... ");
            //protectedResourcesURL = config.getServletContext().getResource("/WEB-INF/signon-config.xml");
            //SignOnDAO dao = new SignOnDAO(protectedResourcesURL);
            signOnErrorPage = "error.screen";
            signOnPage = "signon.screen";
            //protectedResources = dao.getProtectedResources();
        } catch (Exception ex) {
            System.out.println("SignonFilter: malformed URL exception: " + ex);
        }
    }

    public void destroy() {
        config = null;
    }

     public  void doFilter(ServletRequest request, ServletResponse  response, FilterChain chain)
        throws IOException, ServletException {
        HttpServletRequest hreq = (HttpServletRequest)request;
        String currentURI = hreq.getRequestURL().toString();
        String currentURL = hreq.getRequestURI();
        
        System.out.println("current URL : " + currentURL);
        // get everything after the context root
        int firstSlash = currentURL.indexOf("/",1); // jump past the starting slash
        String targetURL = null;
        if (firstSlash != -1) targetURL = currentURL.substring(firstSlash + 1, currentURL.length());
			
		  System.out.println("targetURL : " + targetURL);

        if ((targetURL != null) && targetURL.equals(FORM_SIGNON_URL)) {
            validateSignOn(request, response, chain);
            // jump out of this method
            return;
        }
        if(targetURL!=null && targetURL.equals("signoff.do")){
        		
        		/*java.util.Enumeration names = session_temp.getAttributeNames();
        		while(names.hasMoreElements()){
        			Object name = names.nextElement();
        			session_temp.removeAttribute((String)name);
        		}
        		*/
        		hreq.getSession().setAttribute(SIGNED_ON_USER_SESSION_KEY, "false");
        		config.getServletContext().getRequestDispatcher("/main.screen").forward(request, response);
        		return ; 
        }

        // check if the user is signed on
        boolean signedOn = false;
        String signedOnString = (String)hreq.getSession().getAttribute(SIGNED_ON_USER_SESSION_KEY);
        if ((signedOnString != null) && signedOnString.equals("true")) {
            signedOn = true;
        }
        // jump to the resource if signed on
        if (signedOn) {
        			System.out.println("be sign on ");
                chain.doFilter(request,response);
                return;
        }else {
        		System.out.println("not sign on ");
        		
        		Vector v_urlPattern = new Vector();
        		v_urlPattern.addElement("customer.screen");
        		v_urlPattern.addElement("cart.screen");
        		v_urlPattern.addElement("item.screen");
        		v_urlPattern.addElement("product.screen");
        		v_urlPattern.addElement("01.screen");
        		v_urlPattern.addElement("02.screen");
        		v_urlPattern.addElement("03.screen");
        		v_urlPattern.addElement("03.screen");
        		v_urlPattern.addElement("customer_fee_1.screen");
        		v_urlPattern.addElement("customer_fee_2.screen");
        		v_urlPattern.addElement("customer_fee_3.screen");
        		
        		v_urlPattern.addElement("mms_activation_1.screen");
        		v_urlPattern.addElement("mms_activation_2.screen");
        		v_urlPattern.addElement("mms_activation_3.screen");
        		v_urlPattern.addElement("mms_activation_4.screen");
        		v_urlPattern.addElement("mms_activation_5.screen");
        		
        		if (v_urlPattern.contains(targetURL)) {
        		//if(!targetURL.equals("main.screen")){
                // put the orginal url in the session
                hreq.getSession().setAttribute(ORIGINAL_URL_SESSION_KEY,  targetURL);
                config.getServletContext().getRequestDispatcher("/" + signOnPage).forward(request, response);
            }
        		//config.getServletContext().getRequestDispatcher("/" + signOnPage).forward(request, response);
        }
        
        chain.doFilter(request,response);
    }

     public  void validateSignOn(ServletRequest request, ServletResponse  response, FilterChain chain)
        throws IOException, ServletException {
        	
        	System.out.println(" authenticate ......");
        // convert to a http servlet request for now
        HttpServletRequest hreq = (HttpServletRequest)request;
        HttpServletResponse hres = (HttpServletResponse)response;
        // get the user name
        String userName = hreq.getParameter(FORM_USER_NAME);
        // get the password
        String password = hreq.getParameter(FORM_PASSWORD);
        //validate against the registered users
        SignOnEvent ev = new SignOnEvent(userName,password);
        WebClientController wcc =  new WebClientController();
        wcc.init();
        Resultobj eventResponse  = wcc.handleEvent(ev);
        //SignOnEJB signOn = new SignOnEJB();
        //boolean authenticated = signOn.authenticate(userName, password);
        
        if (eventResponse.getStatus()==0) {
            // place a true boolean in the session
            hreq.getSession().setAttribute(SESSION_USER_NAME, userName);
            hreq.getSession().setAttribute(SIGNED_ON_USER_SESSION_KEY, "true");
            // redirect to the original destination
            String targetURL = (String)hreq.getSession().getAttribute(ORIGINAL_URL_SESSION_KEY);
            if(targetURL==null || targetURL.equals(""))targetURL = "main.screen";
            hres.sendRedirect(targetURL);
            return;
        } else {
        		hreq.getSession().setAttribute(SIGNED_ON_USER_SESSION_KEY, "false");
        		hreq.getSession().setAttribute("CM_ERROR_STR",eventResponse.getErrMessage());
            hres.sendRedirect(signOnErrorPage);
            //config.getServletContext().getRequestDispatcher("/" + signOnErrorPage).forward(hreq, hres);
            return;
        }
     }

}
