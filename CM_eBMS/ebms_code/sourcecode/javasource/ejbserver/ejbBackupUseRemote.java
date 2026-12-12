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

import javax.ejb.*;
import java.rmi.RemoteException;
import java.util.*;

public interface ejbBackupUseRemote extends EJBObject
{
	public ctBackup qryGoodsItem(ctBackup CT_Input) throws RemoteException;
	public ctBackup Add(ctBackup CT_Input) throws RemoteException;
	//public ctBackup Delete(ctBackup CT_Input) throws RemoteException;
	public ctBackup qryBackup(ctBackup CT_Input) throws RemoteException;
	public ctBackup qtyBackupDetail(ctBackup CT_Input) throws RemoteException;
}