/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package cm.web.view.template;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.net.URL;

import javax.naming.*;

//import javax.transaction.*;

import java.util.*;

public class TemplateServlet extends HttpServlet {

    private HashMap screens;
    private ServletConfig config;
    private ServletContext context;
    private String defaultLanguage;
    private static final String LOCALE_KEY = "com.sun.j2ee.blueprints.waf.LOCALE";

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.config = config;
        this.context = config.getServletContext();
        screens = new HashMap();
        defaultLanguage = config.getInitParameter("default_language");
        String languages = config.getInitParameter("languages");
        StringTokenizer strTok = new StringTokenizer(languages,",");
        while (strTok.hasMoreTokens()) {
            initScreens(config.getServletContext(), strTok.nextToken());
        }
    }

    private void initScreens(ServletContext context, String language) {
        URL screenDefinitionURL = null;
        try {
            screenDefinitionURL = context.getResource("/WEB-INF/screendefinitions_" + language + ".xml");
        } catch (java.net.MalformedURLException ex) {
            System.err.println("TemplateServlet: malformed URL exception: " + ex);
        }
        if (screenDefinitionURL != null) {
            HashMap screenDefinitions = ScreenDefinitionDAO.loadScreenDefinitions(screenDefinitionURL);
            if (screenDefinitions != null) {
                screens.put(language, screenDefinitions);
            } else {
                System.err.println("Template Servlet Error Loading Screen Definitions: Confirm that file at URL /WEB-INF/screendefinitions_" + language + ".xml contains the screen definitions");
            }
        } else {
            System.err.println("Template Servlet Error Loading Screen Definitions: URL /WEB-INF/screendefinitions_" + language + ".xml not found");
        }
    }

    public void doPost (HttpServletRequest request,
                        HttpServletResponse response)
        throws IOException, ServletException {
        process(request, response);
    }

    public void doGet (HttpServletRequest request,
                       HttpServletResponse  response)
        throws IOException, ServletException {
        process(request, response);
    }

    public void process (HttpServletRequest request,
                          HttpServletResponse  response)
        throws IOException, ServletException {

        String screenName = null;
        String localeString = null;
        String selectedUrl = request.getRequestURI();
        String languageParam = request.getParameter("language");
        // The languge when specified as a parameter overrides the language set in the session
        if (languageParam != null) {
            localeString = languageParam;
        } else if (request.getSession().getAttribute(LOCALE_KEY) != null) {
            localeString = ((Locale)request.getSession().getAttribute(LOCALE_KEY)).toString();
            
            HttpSession session = request.getSession();
        		Locale local = (Locale)(request.getSession().getAttribute(LOCALE_KEY));
        		response.setLocale(local);
        }
        if (screens.get(localeString) == null) {
           localeString = defaultLanguage;
        }
        
        
        
        // get the screen name
        int lastPathSeparator = selectedUrl.lastIndexOf("/") + 1;
        int lastDot = selectedUrl.lastIndexOf(".");
        if (lastPathSeparator != -1 && lastDot != -1 && lastDot > lastPathSeparator) {
            screenName = selectedUrl.substring(lastPathSeparator, lastDot);
        }
        // get the template for the corresponding language
        String templateName = null;
        if (screens != null) templateName = (String)((HashMap)screens.get(localeString)).get("template");
        // get the screen information for the coresponding language
        Screen screen = null;
        if (screenName != null){
            HashMap localeScreens = (HashMap)screens.get(localeString);
            if (localeScreens != null) screen = (Screen)localeScreens.get(screenName);
            // default to the default language screen if it was not defined in the locale specific definitions
            if (screen == null) {
                System.err.println("Screen not Found loading default from " + defaultLanguage);
                localeScreens = (HashMap)screens.get(defaultLanguage);
                screen = (Screen)localeScreens.get(screenName);
            }
            if (screen != null) {
                request.setAttribute("currentScreen", screen);
                if (templateName != null) {
                    insertTemplate(request, response, templateName);
                }
            } else {
                response.setContentType("text/html;charset=8859_1");
                PrintWriter out = response.getWriter();
                out.println("<font size=+4>Error:</font><br>Definition for screen " + screenName + " not found");
            }
        }
    }

    private void insertTemplate(HttpServletRequest request,
                                HttpServletResponse response,
                                String templateName)
        throws IOException, ServletException {

        // This method tries to wrap the request dispatcher call with-in
        // a transaction for making the local EJB access efficient. However,
        // it is not a fatal error, if such a transaction can not be started
        // for some reason, so it handles them gracefully.

        boolean tx_started = false;
        
        try {
        	//request.setCharacterEncoding("GB2312");
        	
        	
            context.getRequestDispatcher(templateName).forward(request, response);
        } finally {
            // commit the transaction if it was started earlier successfully.
        
        }
    }
}
