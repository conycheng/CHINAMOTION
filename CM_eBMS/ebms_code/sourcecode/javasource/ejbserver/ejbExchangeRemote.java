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
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.billdetail.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;

import javax.ejb.*;
import java.rmi.RemoteException;
import java.util.*;
import java.sql.*;
import javax.ejb.*;

public interface ejbExchangeRemote extends EJBObject
{
	public ctQryExchange ExchangeOut(String ST_TranSiteIn,String ST_TranSiteOut,String ST_InBill) throws RemoteException;
	public ctQryExchange insExchange(ctinExchange ctinexchange) throws RemoteException;
	public ctQryExchange modExchange(ctinExchange ctinexchange) throws RemoteException;
	public ctResult delExchange(Vector V_Id) throws RemoteException;
	public ctQryExchange inpExchangeBill(String ST_Id) throws RemoteException;
	public ctQryExchange inpExchangeBill1(String ST_Id,String ST_TranSite) throws RemoteException;
	public ctQryExchange qryExchange(String ST_QryName,String ST_Logical,String ST_Input) throws RemoteException;
	
}