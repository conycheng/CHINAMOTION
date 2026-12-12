/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm;
import java.util.*;
import javax.servlet.*;


public class CM_SystemInit implements ServletContextListener {
	
	private ServletContext context = null;	

   public void contextInitialized(ServletContextEvent event) {	

      context = event.getServletContext();
		
      try {
      	CMCStartup cmcStartup = new CMCStartup();
      	Hashtable args = new Hashtable();
      	args.put("INIFILE","/WEB-INF/CMC.ini");
      	cmcStartup.startup("CMC",args);
   	}catch(Exception ee){
   		ee.printStackTrace();
   		
   	}
			
	}
	
	public void contextDestroyed(ServletContextEvent event) {	
   }	

	
}