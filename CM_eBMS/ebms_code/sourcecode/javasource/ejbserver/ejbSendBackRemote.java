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

public interface ejbSendBackRemote extends EJBObject
{
	public ctResult delSendBack(Vector V_Id) throws RemoteException;
	public ctQrySendBack setSendBack(ctinSendBack ctinsendback) throws RemoteException;
	public ctResult insSendBack(SendBackBill sendbackbill) throws RemoteException;
	public ctQrySendBack qrySendBack(String ST_QryName,String ST_Logical,String ST_Input) throws RemoteException;		
	public ctQrySendBack qrySendBackAll(Vector V_Id) throws RemoteException;
//	public ctQrySendBack setSendBack(SendBackBill sendbackbill) throws RemoteException;

/*
	public ctResult insEmployee(Employee employee) throws RemoteException;
	public ctResult updEmployee(Employee employee) throws RemoteException;
	public ctResult delEmployee(Vector V_StringID) throws RemoteException;
	public ctQryEmployee qryEmployee(String ST_QryName,
				String ST_Logical,String ST_Input) throws RemoteException;
*/				
}