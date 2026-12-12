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

public interface ejbCustAdviceBillRemote extends EJBObject
{
	public ctCustAdviceBill Add(CustAdviceBill CAB_Input) throws RemoteException;
	public ctCustAdviceBill Delete(CustAdviceBill CAB_Input) throws RemoteException;
	public ctCustAdviceBill qryCustomer(ctCustAdviceBill CT_Input) throws RemoteException;
	public ctCustAdviceBill qryCustAdviceBill(ctCustAdviceBill CT_Input) throws RemoteException;
	public ctCustAdviceBill Update(CustAdviceBill CT_Input) throws RemoteException;
}