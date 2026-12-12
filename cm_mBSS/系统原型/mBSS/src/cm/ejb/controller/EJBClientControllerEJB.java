/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ejb.controller;
		  
import cm.web.controller.event.*;
import cm.util.Resultobj;
import cm.exception.*;


import javax.ejb.CreateException;
import javax.ejb.SessionBean;
import javax.ejb.SessionContext;
import javax.naming.InitialContext;
import javax.naming.NamingException;


public class  EJBClientControllerEJB implements SessionBean
{
	StateMachine stm = null; 
	
  private static final boolean VERBOSE = true;
  private SessionContext ctx;
  

  // You might also consider using WebLogic's log service
  private void log(String s) {
    if (VERBOSE) System.out.println(s);
  }

  /**
   * This method is required by the EJB Specification,
   * but is not used by this example.
   *
   */
  public void ejbActivate() {
    log("ejbActivate called");
  }

  /**
   * This method is required by the EJB Specification,
   * but is not used by this example.
   *
   */
  public void ejbRemove() {
    log("ejbRemove called");
  }

  /**
   * This method is required by the EJB Specification,
   * but is not used by this example.
   *
   */
  public void ejbPassivate() {
    log("ejbPassivate called");
  }

  /**
   * Sets the session context.
   *
   * @param ctx               SessionContext Context for session
   */
  public void setSessionContext(SessionContext ctx) {
    log("setSessionContext called");
    this.ctx = ctx;
  }

  public void ejbCreate () throws CreateException {
    log("ejbCreate called");

    try {
      InitialContext ic = new InitialContext();
      stm = new StateMachine(this);
    } catch (NamingException ne) {
      throw new CreateException("Failed to find environment value "+ne);
    }
  }



	public Resultobj processEvent(Event e)
	{
		Resultobj result = new Resultobj();
		try{
			result = stm.processEvent(e);
			result.setStatus(0);
		}catch(CMException ee){
			ee.printStackTrace();
			result.setStatus(-1);
			result.setErrMessage(ee.getErrMsg());
				
		}catch(Exception ee1){
			ee1.printStackTrace();
			result.setStatus(-1);
			result.setErrMessage(ee1.getMessage());
				
		}
		return result;
	}
	
	public String testEJB() {
			return "Ha , Ha , the ejb is work !";
	}
	

}