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

import javax.sql.*;
import java.sql.*;
import java.io.*;
import cm.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.*;
import java.util.*;
import cm.ebms.cmc.cmctransobj.*;
import javax.naming.*;

public class CtReportResult implements java.io.Serializable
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
	
	public Hashtable getSite(){
		Hashtable Hashtable_Site=new Hashtable();
		Vector Vector_Site=new Vector();
		
		cm.CMData dbObj=new cm.CMData();
		if(dbObj.DBConnect()!=0)
		{
			this.i_result=-1;
			this.ST_ErrorMsg="连接数据库失败！！！";
			dbObj.DBClose();
      return Hashtable_Site;
		}
		
		ResultSet res ;
		String ST_sql=new String("");
		ST_sql="select stor_id,stor_name from store order by stor_id";		
		res = dbObj.DBSelect(ST_sql);
		if(res==null)
		{
			this.i_result=-2;
			this.ST_ErrorMsg="从数据库读营业点数据失败！！！";
			dbObj.DBClose();
      return Hashtable_Site;
		}
		
		String ST_site_id=new String("");
		String ST_site_name=new String("");
		int count=0;
		try
		{
			while(res.next()){
				Vector_Site=new Vector();
				ST_site_id=new String("");
				ST_site_name=new String("");
				ST_site_id=res.getString("stor_id");
				ST_site_name=res.getString("stor_name");
				Vector_Site.add(ST_site_id);
				Vector_Site.add(ST_site_id+" "+ST_site_name);
				Hashtable_Site.put(new Integer(count++),Vector_Site);
			}
		}
		catch(Exception e){
			this.i_result=-3;
			this.ST_ErrorMsg="读营业点数据时失败！！！";
			dbObj.DBClose();
      return Hashtable_Site;
    }
    	
    this.i_result=0;
		this.ST_ErrorMsg="OK！！！";
		dbObj.DBClose();
     return Hashtable_Site;
	}

	public Hashtable getSupply(){
		Hashtable Hashtable_Supply=new Hashtable();
		Vector Vector_Supply=new Vector();
		
		cm.CMData dbObj=new cm.CMData();
		if(dbObj.DBConnect()!=0)
		{
			this.i_result=-1;
			this.ST_ErrorMsg="连接数据库失败！！！";
			dbObj.DBClose();
      return Hashtable_Supply;
		}
		
		ResultSet res ;
		String ST_sql=new String("");
		ST_sql="select supply_id,supply_name from supplier order by supply_id";		
		res = dbObj.DBSelect(ST_sql);
		if(res==null)
		{
			this.i_result=-2;
			this.ST_ErrorMsg="从数据库读供应商数据失败！！！";
			dbObj.DBClose();
      return Hashtable_Supply;
		}
		
		String ST_supply_id=new String("");
		String ST_supply_name=new String("");
		int count=0;
		try
		{
			while(res.next()){
				Vector_Supply=new Vector();
				ST_supply_id=new String("");
				ST_supply_name=new String("");
				ST_supply_id=res.getString("supply_id");
				ST_supply_name=res.getString("supply_name");
				Vector_Supply.add(ST_supply_id);
				Vector_Supply.add(ST_supply_id+" "+ST_supply_name);
				Hashtable_Supply.put(new Integer(count++),Vector_Supply);
			}
		}
		catch(Exception e){
			this.i_result=-3;
			this.ST_ErrorMsg="读供应商数据时失败！！！";
			dbObj.DBClose();
      return Hashtable_Supply;
    }
    	
    this.i_result=0;
		this.ST_ErrorMsg="OK！！！";
		dbObj.DBClose();
     return Hashtable_Supply;
	}
}