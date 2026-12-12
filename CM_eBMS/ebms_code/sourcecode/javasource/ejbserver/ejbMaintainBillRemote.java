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

public interface ejbMaintainBillRemote extends EJBObject
{
	public  ctMaintainBill AddSubmit(ctMaintainBill CAB_Input) throws RemoteException;
	//public ctMaintainBill qryMaintainBill Delete(ctQueryPrice CAB_Input) throws RemoteException;
	public ctMaintainBill qryMaintainBill(ctMaintainBill CT_Input) throws RemoteException;
	public ctMaintainBill  Add(ctMaintainBill CT_Input) throws RemoteException;
	//public ctMaintainBill qryMaintainBill QueryReport(ctMaintainBill qryMaintainBill) throws RemoteException;
}