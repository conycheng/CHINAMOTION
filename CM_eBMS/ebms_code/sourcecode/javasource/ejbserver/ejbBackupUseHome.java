/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmcejb;
//import server.cm.ebms.cmc.share.*;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;

import javax.ejb.*;
import java.rmi.RemoteException;

public interface ejbBackupUseHome extends EJBHome
{
	public ejbBackupUseRemote create()
		throws CreateException, RemoteException;
	//public ejbEmployee create(CACheck CACheck_User)
	//	throws CreateException, RemoteException;
}