/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/**
 * Descripe ： 该类用于与前台的数据交互。
 * @author  ： 李富雄
 * @version ： Version 0.1a
 * History  ：
 *       　    １. Created by LiFuxiong at 2001-05-28 2:24am.
 */
package server.cm.ebms.cmc.share;

import java.io.*;
import cm.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.*;
import java.util.*;
import cm.ebms.cmc.cmctransobj.*;

//import client.cm.ebms.cmc.share.*;

//public class ctRptStock  extends CMCTransObj 
public class ctRptStock
		implements java.io.Serializable
{	
	
	public String STitle		= new String();
	public Vector VHeader		= new Vector(); // 表头。
	public Hashtable HData	= new Hashtable() ;
	public String[][] arrData;
	public Vector VOthers		= new Vector(); // 其它信息
	
	public int i_result;
	public String ST_ErrorMsg;
}