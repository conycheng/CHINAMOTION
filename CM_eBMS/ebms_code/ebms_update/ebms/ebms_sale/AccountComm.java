/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmcbusobj;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;
import java.sql.*;
import java.io.*;
import java.util.*;
import com.cm.*;
import com.cm.db.* ;

public class AccountComm extends  CMCBusObj implements java.io.Serializable   {

	public String 	ST_ModelName;//商品名称
	public String 	ST_PlanID;//交易计划编号
	
	public int i_Count;//商品数量
	public float f_Price;//单价
	public float	f_Amount;//总金额
	public String ST_OutCode;//商品条蚂
	
}