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

public interface ejbCustomerRemote extends EJBObject
{
	public ctCustomer Add(PersonalCustomer personalcustomer) throws RemoteException;
	public ctCustomer Delete(ctCustomer CT_Input) throws RemoteException;
	public ctCustomer qryCustomer(ctCustomer CT_Input) throws RemoteException;
	//public ctQryEmployee qryEmployee(String ST_QryName,
	//			String ST_Logical,String ST_Input) throws RemoteException;
}