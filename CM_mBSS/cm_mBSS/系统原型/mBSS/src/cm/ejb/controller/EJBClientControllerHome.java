/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ejb.controller;
import cm.web.controller.event.*;

import java.rmi.RemoteException;
import javax.ejb.CreateException;
import javax.ejb.EJBHome;

public interface  EJBClientControllerHome extends EJBHome{


	EJBClientController create() throws CreateException, RemoteException;

}