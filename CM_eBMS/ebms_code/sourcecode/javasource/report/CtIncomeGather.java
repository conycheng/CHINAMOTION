/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/**
 * Descripe ： 该类用于营业收汇总报表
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

public class CtIncomeGather implements java.io.Serializable
{	
	public Hashtable Hashtable_row = new Hashtable();
	public int i_result;
	public String ST_ErrorMsg;
	public String[][] arrData;
	public Vector Vector_Head=new Vector();
	
	public int getReturnNo(){
	  return this.i_result;
	  }
	  
	public String getErrMsg(){
		return this.ST_ErrorMsg;
		}
		
	public String[][] getArrData(){
	  return this.arrData;
		}
	
	public Hashtable getData(){
		return this.Hashtable_row;
		}
		
	public Vector getHead(){
		return this.Vector_Head;
		}
}