/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.util.Properties;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.rmi.PortableRemoteObject;
import cm.ejb.controller.*;

public class ClientMBSS {
	private static final String JNDI_NAME = "cm.ejb.controller.ClientController";
	
  public static void main( String[] args) throws Exception {
  	
    String url = "t3://localhost:7001";
    
		Properties h = new Properties();
      h.put(Context.INITIAL_CONTEXT_FACTORY,
        "weblogic.jndi.WLInitialContextFactory");
        
      h.put(Context.PROVIDER_URL, url);
    
    Context context = new InitialContext(h);
		try {
    	 	Object obj = context.lookup(JNDI_NAME);
    		EJBClientControllerHome home  = (EJBClientControllerHome)PortableRemoteObject.narrow(obj, EJBClientControllerHome.class);
    		EJBClientController controller = home.create();
    		
    
    		System.out.println(controller.testEJB());	
    	
    	
    }catch (NamingException ne) {
    	ne.printStackTrace();
    	System.out.println("JNDI error");

    }catch(Exception ee) {
    	ee.printStackTrace();
    }
   }
  
}
