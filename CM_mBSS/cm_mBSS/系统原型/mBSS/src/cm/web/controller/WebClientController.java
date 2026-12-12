/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.web.controller; 

import cm.web.controller.event.*;
import java.util.Properties;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.rmi.PortableRemoteObject;

import cm.ejb.controller.*;
import cm.util.Resultobj;
import cm.util.TransactionMgr;

public class WebClientController {
	
	EJBClientController scejb = null; 
	TransactionMgr tx ;
	public Resultobj handleEvent(Event e){
		Resultobj result = new Resultobj();
		result.setStatus(-1);
		
		try {
			tx.begin();
		String ea=e.getEventName();
		System.out.println("Event Handle here " + ea);
		result =  scejb.processEvent(e);
		System.out.println("Error Code  " + result.getStatus() + " Error Str : " + result.getErrMessage());
		tx.commit();
	} catch(Exception ee) {
		ee.printStackTrace();
		try{tx.rollback();}catch(Exception eee){}
	}
		return result;
	}
	public WebClientController(){}
	public void init(){
		
		try {
		String url = "t3://localhost:7001";
    
		Properties h = new Properties();
      h.put(Context.INITIAL_CONTEXT_FACTORY,
        "weblogic.jndi.WLInitialContextFactory");
        
      h.put(Context.PROVIDER_URL, url);
    
    Context context = new InitialContext(h);
		
    	 	Object obj = context.lookup("cm.ejb.controller.ClientController");
    		EJBClientControllerHome home  = (EJBClientControllerHome)PortableRemoteObject.narrow(obj, EJBClientControllerHome.class);
    		this.scejb = home.create();
    		
    
    		System.out.println(this.scejb.testEJB());	
    		this.tx = new TransactionMgr();
    	
    	
    }catch (NamingException ne) {
    	ne.printStackTrace();
    	System.out.println("JNDI error");

    }catch(Exception ee) {
    	ee.printStackTrace();
    }
		
	}
}