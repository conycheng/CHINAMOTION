/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/**
 * Descripe ： 该类用于与前台营业日、月报的结果
 * @author  ： 钟学明
 * @version ： Version 1.0
 * History  ：
*/
package server.cm.ebms.cmc.share;

import java.io.*;
import cm.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.*;
import java.util.*;
import cm.ebms.cmc.cmctransobj.*;

public class CtDailyReport implements java.io.Serializable
{	
	public Hashtable Hashtable_row = new Hashtable();
	public int i_result;
	public String ST_ErrorMsg;
	
	public int getReturnNo(){
	  return this.i_result;
	  }
	  
	public String getErrMsg(){
		return this.ST_ErrorMsg;
		}
		
	public Hashtable getData(){
		return this.Hashtable_row;
		}
}