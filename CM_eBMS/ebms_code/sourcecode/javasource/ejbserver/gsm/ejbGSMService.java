/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmcejb;

import javax.ejb.*;
import java.rmi.RemoteException;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.customer.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;


import java.util.Hashtable;

public interface ejbGSMService extends EJBObject
{
	public String sayHello(String model)
	throws RemoteException;

	
	
	//取得客户资料信息。
	public  ctGsmTranobj getGsmCustInfo(ctGsmTranobj obj) 
	throws RemoteException;
	//新增或修改客户资料。
	public  ctGsmTranobj updateGsmCustInfo(ctGsmTranobj obj,int model) 
	throws RemoteException;// model=0 add .model=1 update

	
	
	
	//取得交费的客户信息。
	public  ctGsmTranobj getFeeCust(ctGsmTranobj obj) 
	throws RemoteException;
	
	//设置交费信息。
	public  ctGsmTranobj setFeeCust(ctGsmTranobj obj) 
	throws RemoteException;
	
		//取得实时交费的客户信息。
	public  ctGsmTranobj getRealFeeCust(ctGsmTranobj obj,String fee_month) 
	throws RemoteException;
	
		
	//设置实时交费信息。
	public  ctGsmTranobj setRealFeeCust(ctGsmTranobj obj) 
	throws RemoteException;
	
	
	
	
	
	//取得客户费用信息(测试)
	public  ctGsmTranobj getGsmFeeInfo(ctGsmTranobj obj,int model) 
	throws RemoteException;// model=0 普通费用 .model=1 实时话费
	//客户交费(测试)
	public  ctGsmTranobj setGsmFeeInfo(ctGsmTranobj obj,int model) 
	throws RemoteException;
	
	
	
	//GSM异动业务。
	public  ctGsmTranobj gsmOpertor(ctGsmTranobj obj) 
	throws RemoteException; 
	public  ctQryMobileNumber generateMobileNumber(String b_numbers,String e_numbers) 
	throws RemoteException; 
}