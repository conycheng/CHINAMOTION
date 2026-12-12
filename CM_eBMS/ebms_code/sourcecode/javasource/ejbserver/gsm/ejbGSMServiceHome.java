/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmcejb;

import javax.ejb.*;
import java.rmi.RemoteException;

public interface ejbGSMServiceHome extends EJBHome
{
	public ejbGSMService create()
	throws CreateException, RemoteException;

}