/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmcejb;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.customer.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;

import javax.ejb.*;
import java.rmi.RemoteException;
import java.util.*;

public interface ejbQueryPriceRemote extends EJBObject
{
	public ctQueryPrice Add(ctQueryPrice CAB_Input) throws RemoteException;
	//public ctQueryPrice Delete(ctQueryPrice CAB_Input) throws RemoteException;
	public ctQueryPrice modiQueryPrice(ctCondition CT_Input) throws RemoteException;
	public ctQueryPrice modiSubmit(ctQueryPrice CT_Input) throws RemoteException;
	public ctQueryPrice QueryReport(ctQueryPrice CAB_Input) throws RemoteException;
}