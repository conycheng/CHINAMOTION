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

public interface ejbSendBackHome extends EJBHome
{
	public ejbSendBackRemote create()
		throws CreateException, RemoteException;
	public ejbSendBackRemote create(CACheck CACheck_User)
		throws CreateException, RemoteException;
		
}