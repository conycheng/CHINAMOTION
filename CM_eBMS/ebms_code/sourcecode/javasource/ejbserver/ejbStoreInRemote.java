/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmcejb;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;

import javax.ejb.*;
import java.rmi.RemoteException;
import java.util.*;

import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.billdetail.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;

public interface ejbStoreInRemote extends EJBObject
{
	public ctQryStoreLevel inpOrderBill(String ST_OrderBillID)  throws RemoteException;
	public ctResult insStoreLevel(InDepotBill indepotbill,String ST_TranType) throws RemoteException;
	public ctResult delStorelevel(String ST_Id) throws RemoteException;
	public ctQryStoreLevel qryStoreLevel(String ST_QryName,String ST_Logical,String ST_Input)  throws RemoteException;
  public ctQryStoreLevel qryStoreLevelDet(String ST_Id) throws RemoteException;
  public ctQryStoreLevel insStoreLevel(InDepotBill indepotbill) throws RemoteException;
			
}