/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmcejb;

import server.cm.ebms.cmc.share.*;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;

import javax.ejb.*;
import java.rmi.RemoteException;

public interface ejbExchangeHome extends EJBHome
{
	public ejbExchangeRemote create()
		throws CreateException, RemoteException;
	public ejbExchangeRemote create(CACheck CACheck_User)
		throws CreateException, RemoteException;
		
}