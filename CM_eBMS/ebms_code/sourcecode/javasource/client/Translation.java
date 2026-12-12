/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;

/**
 * Function：      	系统内的哈希表从列表变成行表
 * Parameter:       Hashtable_Input-----要进行转换的哈希表（按列）
 * Origina Author:  李富雄
 * Origina Date:    2001/3/19
 * Update Author:   李富雄
 * Update Date:     2002/3/19
 * Return Value：   返回一个哈希表（按行）
 * Remark：					无
 **/

import client.cm.ebms.cmc.share.*;
import client.cm.*;

import java.util.*;
import java.net.*;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

//public static class Translation implements Serializable
public class Translation extends CMCFraObj implements Serializable
{
		public Translation() {};
	
//	  public static Hashtable Hashtable_ColToRow(Hashtable Hashtable_Input)
	  public static Hashtable Hashtable_ColToRow(Hashtable Hashtable_Input)
	  {
	  	Hashtable Hashtable_temp = Hashtable_Input;
	  	Hashtable Hashtable_new = new Hashtable();
	  	Vector Vector_hash = new Vector();
	  	Integer Int_i = new Integer(0);
	  	Vector Vector_new;
	  	Vector_hash = (Vector)Hashtable_temp.get(Int_i);
	  	if (Hashtable_temp.isEmpty()||Vector_hash.isEmpty()) return (new Hashtable());
	  	for (int i=0;i<Vector_hash.size();i++)
	  	{
	  		  Int_i = new Integer(i);
	  		  Vector_new = new Vector();
	  		  for (int j=0;j<Hashtable_temp.size();j++)
	  		  {
	  			    String ST_temp = new String("");
	  			    ST_temp = (String)((Vector)Hashtable_temp.get(new Integer(j))).elementAt(i);
	  			    Vector_new.add(ST_temp);
	  		  }
	  		  Hashtable_new.put(Int_i,Vector_new);
	  	}
	  	return Hashtable_new;
	  } 	//end of function RowColexchange
	  
	  	  	
} // the end of the class Translation
