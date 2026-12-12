/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/**
 * Descripe ： 该类用于与前台的数据交互(调拨单申请)。
 * @author  ： Huaquan.Chueng.
 * @version ： Version 0.1a
 * History  ：
 *       　    １. Created by Huaquan.Chueng at 2001-04-19 09:24am.
 */
package cm.ebms.cmc.cmctransobj;
import java.io.*;
import cm.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.*;
import java.util.*;
import cm.ebms.cmc.cmctransobj.*;
//import cm.ebms.cmc.cmcbusobj.billobj.*;
public class ctDisplaceQuery  extends CMCTransObj 
		implements java.io.Serializable
{	
	
	public DisplaceHead displace_head = new DisplaceHead() ; // 表头。
	public Vector v_Displace_Detail = new Vector() ;//商品清单。
	
	public int i_result;
	public String ST_ErrorMsg;
}