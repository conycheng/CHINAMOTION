/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ejb.controller;
import cm.web.controller.event.*;
import cm.util.Resultobj;

import java.rmi.RemoteException;
import javax.ejb.EJBObject;


public interface  EJBClientController extends EJBObject{


	public Resultobj processEvent(Event e) throws RemoteException;
	public String testEJB() throws RemoteException;

}