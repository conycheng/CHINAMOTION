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

public interface ejbCancelSheetRemote extends EJBObject
{
	public  ctSales qrySalesSheet(ctSales CT_Input) throws RemoteException;
	//public ctMaintainBill qryMaintainBill Delete(ctQueryPrice CAB_Input) throws RemoteException;
	public ctSales CancelSubmit(ctSales CT_Input) throws RemoteException;
	//public ctSales SubmitPayment(ctSales CT_Input) throws RemoteException;
	//public ctMaintainBill qryMaintainBill QueryReport(ctMaintainBill qryMaintainBill) throws RemoteException;
}