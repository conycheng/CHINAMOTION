/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;
import java.sql.*;
import java.math.*;



public class CM_InitServlet extends HttpServlet {
	public void init(ServletConfig config) throws ServletException
	{
		super.init(config);
		
		try {
			ServletContext servletContext = config.getServletContext();
			CMCStartup cmcStartup = new CMCStartup();
      	Hashtable args = new Hashtable();
      	String init_path = (String)servletContext.getInitParameter("CNFG_FILE");
      	if(init_path ==null){
      		init_path = "/export/home1/tomcat/jakarta/tomcat/webapps/cms/WEB-INF/CMC.ini";
      	}
      	
      	System.out.println("init_path " + init_path);
      	args.put("INIFILE",init_path);
      	
      	cmcStartup.startup("CMC",args);
		}catch(Exception ee){
			ee.printStackTrace();
			throw new ServletException("Init Failed.");
		}
    	
	}
}