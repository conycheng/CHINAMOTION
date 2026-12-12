/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package server.cm.ebms.cmc.share;
import java.sql.*;
import java.util.*;
import java.lang.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;

//import client.cm.ebms.cmc.share.*;


/**
 * Descripe ： 该类用于查询库存。
 * @author  ： 李富雄
 * @version ： Version 0.1a
 * History  ：
 *       　    １. Created by LiFuxiong at 2001-05-28 2:24am.
 */

//public class RptStock extends CMObj {
	
	public class RptStock {
   
    public RptStock(){
  	}

//////////////////////////////////////////////////////////////////////////////////////////////	
		/**
		*@ 库存汇总报表（按营业点类型，商品类型查询）
		*/
//////////////////////////////////////////////////////////////////////////////////////////////	
		public ctRptStock qryStore(String stor_type, String model_type) 
		{
			ctRptStock result = new ctRptStock();
			String sql = "";
			ResultSet res ;
			Vector VStorName = new Vector();
			Vector VModelName = new Vector();
			Hashtable HData;
			int count = 0;

			if(stor_type==null||stor_type.equals(""))
			{
				result.i_result = -1;
				result.ST_ErrorMsg="没有输入营业点编号！！！" ;// May get from sys error message.
				return result;
			}
			
			cm.CMData dbObj = new cm.CMData();
			if(dbObj.DBConnect()!=0)
			{
			  result.i_result = -1;
			  result.ST_ErrorMsg="连接数据库失败！！！" ;// May get from sys error message.
			  return result;
			}
			
/////////////////////////////////////////////////////////////////////////			
			// 取有库存的stor_id
			sql = "";
			sql += " select distinct a.stor_id, b.stor_name ";
			sql += " from store_sum a, store b ";
			sql += " where  a.stor_id = b.stor_id ";
//			sql += " and a.stor_id not in ('C101','C201','C301','C401','C501','C601','C701','C801') "; 
//			sql += " and a.stor_id like '" + stor_type  + "%' and a.model_code like '" + model_type + "%' ";

			//Huaquan.Chen at 2002/01/30 .
			sql += " and b.stor_attr = " + stor_type  + " and a.model_code like '" + model_type + "%' ";
			
			sql += " order by b.stor_name ";			
//System.out.println(sql);
			
			res = dbObj.DBSelect(sql);
			if(res==null)
			{
		     dbObj.DBClose();
		     result.i_result = -1;
		     result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
		     return result;
			}

			try
			{
				count = 0;
				VStorName = new Vector();
				VStorName.add("品类");	// 第一列
				while(res.next())
			  {
					String store_name = res.getString("stor_name");
					if(store_name==null) store_name = "";
					VStorName.add(store_name);
				}
				VStorName.add("合计");
			
			}catch(Exception e)
			{
			
			  dbObj.DBClose();
			  result.i_result = -1;
			  result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
			  return result;
			}

//			for (int ii=0; ii<VStorName.size(); ii++) {
//				System.out.println((String)VStorName.elementAt(ii)+"   ");
//			}
			
/////////////////////////////////////////////////////////////////////////			
			// 取有库存的model
			sql = "";
			sql += " select distinct a.model_code, b.model_name ";
			sql += " from store_sum a, model b ,store c";
			sql += " where  a.model_code = b.model_code ";
//			sql += " and a.stor_id not in ('C101','C201','C301','C401','C501','C601','C701','C801') "; 

//			sql += " and a.stor_id like '" + stor_type  + "%' and a.model_code like '" + model_type + "%' ";
			
			// Huaquan.Chen at 2002/01/30.
			sql += " and a.stor_id = c.stor_id ";
			sql += " and c.stor_attr = " + stor_type  + " and a.model_code like '" + model_type + "%' ";
			
			sql += " and a.store_sum > 0 ";
			sql += " order by a.model_code ";
//System.out.println(sql);			
			
			res = dbObj.DBSelect(sql);
			if(res==null)
			{
		     dbObj.DBClose();
		     result.i_result = -1;
		     result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
		     return result;
			}

			try
			{
				count = 0;
				VModelName = new Vector();
				while(res.next())
			  {
					String model_name = res.getString("model_name");
					if(model_name==null) model_name = "";
					VModelName.add(model_name);
				}
				// 没有数据
				if (VModelName.size()<=0) 
				{
				  dbObj.DBClose();
				  result.i_result = -1;
				  result.ST_ErrorMsg="没有查询结果！！！" ;// May get from sys error message.
				  return result;					
				}				
				// 合计
				VModelName.add("合计");				
			
			}catch(Exception e)
			{
			  dbObj.DBClose();
			  result.i_result = -1;
			  result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
			  return result;
			}
		

		  String[][] arrData = new String[VModelName.size()][VStorName.size()];		  

/////////////////////////////////////////////////////////////////////////			
			// 取库存数（model_name, stor_name, store_sum）			
			sql = "";
			sql += " select " ;			
			sql += " a.store_sum, b.model_name, c.stor_name " ;			
			sql += " from store_sum a, model b, store c ";			
			sql += " where ";
			sql += " a.model_code = b.model_code and a.stor_id = c.stor_id " ;			
//			sql += " and a.stor_id not in ('C101','C201','C301','C401','C501','C601','C701','C801') "; 
			//sql += " and a.stor_id like '" + stor_type  + "%' and a.model_code like '" + model_type + "%' ";
			sql += " and c.stor_attr = " + stor_type  + " and a.model_code like '" + model_type + "%' ";
			sql += " and a.store_sum > 0 ";
			sql += " order by b.model_code, c.stor_name ";

//System.out.println(sql);

			res = dbObj.DBSelect(sql);
			if(res==null)
			{
		     dbObj.DBClose();
		     result.i_result = -1;
		     result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
		     return result;
			}

			try
			{				
				// 把库存数转换为Hashtable, 空的补0
			  Vector VRow = new Vector();
			  HData = new Hashtable();
			  int col=1;
			  String SStorName = "-1";
			  String SModelName = "b";
			  String SQty = "";
			  int iCount=0, iRow, iCol;
			  long lSum=0;
			  
			  // 初始化二维数组为0
			  for (int i1=0; i1<arrData.length; i1++) 
			  	for (int i2=0; i2<arrData[i1].length; i2++)
			  		arrData[i1][i2] = new String("0");			  		
			  // 第一列为品类名
			  for (int i1=0; i1<arrData.length; i1++)
			  	arrData[i1][0] = (String)VModelName.elementAt(i1);
			  
			  while(res.next())
			  {
					SQty = res.getString("store_sum");
					SStorName = res.getString("stor_name");
					SModelName = res.getString("model_name");					

					iRow = VModelName.indexOf(SModelName);
					if (iRow<0) { 
						iRow=0;
					}	
					iCol = VStorName.indexOf(SStorName);
					if (iCol<0) {
						iCol=0;
					}					
					arrData[iRow][iCol] = SQty;
				}
				//合计（行）
			  for (int i1=0; i1<arrData.length; i1++) 
			  {
			  	lSum = 0;
			  	for (int i2=1; i2<arrData[i1].length-1; i2++)
			  	{
			  		lSum += Long.parseLong(arrData[i1][i2]);
			  	}
			  	arrData[i1][arrData[i1].length-1] = (new Long(lSum)).toString();
				}
				//合计（列）
			  for (int i1=1; i1<arrData[0].length; i1++) 
			  {
			  	lSum = 0;
			  	for (int i2=0; i2<arrData.length-1; i2++)
			  	{
			  		lSum += Long.parseLong(arrData[i2][i1]);
			  	}
			  	arrData[arrData.length-1][i1] = (new Long(lSum)).toString();
				}

			
			}catch(Exception e) {			
			  dbObj.DBClose();
			  result.i_result = -1;
			  result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
			  return result;
			}

			result.VHeader = VStorName;
			result.arrData = arrData;
      result.i_result = 0;
			dbObj.DBClose();
			return result;
	}
	
//////////////////////////////////////////////////////////////////////////////////////////////	
		/**
		*@ 库存单店报表（按营业点查询，列出所有品类）
		*/
//////////////////////////////////////////////////////////////////////////////////////////////	
		public ctRptStock qryStore(String stor_id) 
		{
			ctRptStock result = new ctRptStock();
			String sql = "";
			ResultSet res ;
			Vector VHeader	= new Vector();
			Vector VRow			= new Vector();
			Vector VOthers	= new Vector();	//存放营业点名称（VOthers.size()==1）
			Vector VSum			= new Vector();	// 合计
			long	 lSum			= 0;						// 合计数
			Hashtable HData = new Hashtable();
			int count = 0;

			if(stor_id==null||stor_id.equals(""))
			{
				result.i_result = -1;
				result.ST_ErrorMsg="没有输入营业点编号！！！" ;// May get from sys error message.
				return result;
			}
			
			cm.CMData dbObj = new cm.CMData();
			if(dbObj.DBConnect()!=0)
			{
			  result.i_result = -1;
			  result.ST_ErrorMsg="连接数据库失败！！！" ;// May get from sys error message.
			  return result;
			}

			sql = "";
			if (stor_id.equals("0")) {
				sql += " select a.model_code, b.model_name, " ;
				sql += " nvl(sum(a.store_sum),0) store_sum, nvl(sum(a.onroad_sum),0) onroad_sum, nvl(sum(a.bad_sum),0) bad_sum, ";
				sql += " nvl(sum(a.red_sum),0) red_sum, nvl(sum(a.onrepair_sum),0) onrepair_sum, nvl(sum(a.bak_sum),0) bak_sum ";
				sql += " from store_sum a, model b, store c";
				sql += " where  a.model_code = b.model_code  ";
				sql += " and a.stor_id = c.stor_id ";				
				sql += " group by a.model_code, b.model_name";
				sql += " having nvl(sum(a.store_sum),0)>0 or nvl(sum(a.onroad_sum),0)>0 ";
				sql += " or nvl(sum(a.bad_sum),0)>0 or nvl(sum(a.red_sum),0)>0 or nvl(sum(a.onrepair_sum),0)>0 ";				
			}
			else {			
				sql += " select a.model_code, b.model_name, c.stor_name, " ;
				sql += " a.store_sum, a.onroad_sum, a.bad_sum, a.red_sum, a.onrepair_sum, a.bak_sum ";
				sql += " from store_sum a, model b, store c";
				sql += " where  a.model_code = b.model_code  ";
				sql += " and a.stor_id = c.stor_id ";
				sql += " and a.stor_id = '" + stor_id  + "' ";
				sql += " and (nvl(a.store_sum,0)>0 or nvl(a.onroad_sum,0)>0 ";
				sql += " or nvl(a.bad_sum,0)>0 or nvl(a.onrepair_sum,0)>0 or nvl(a.bak_sum,0)>0 ) ";
				sql += " order by a.model_code ";
			}
//System.out.println(sql);
			res = dbObj.DBSelect(sql);
			if(res==null)
			{
		     dbObj.DBClose();
		     result.i_result = -1;
		     result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
		     return result;
			}

			VHeader = new Vector();
//			VHeader.add("品类编码");
			VHeader.add("品类名称");
			VHeader.add("现在库存");
			VHeader.add("在途数量");
			VHeader.add("损益数量");
			VHeader.add("红单数量");
			VHeader.add("在修数量");
			VHeader.add("备机数量");
			

			try
			{
				String SModelCode, SModelName, SQty, SOnRoad, SOnRepair, SBad, SRed, SBak;
				HData = new Hashtable();

				while(res.next())
			  {
			  	// 取营业点名称
			  	if (VOthers.size() < 1)
			  	{
			  		String SStorName;
			  		if (stor_id.equals("0")) {
			  			SStorName = "所有营业点";
			  		}
			  		else {
			  			SStorName = res.getString("stor_name");
			  		}
			  		VOthers.add(SStorName);
			  	}	
			  	
			  	VRow = new Vector();
				
					SModelName = res.getString("model_name");
					if(SModelName==null) SModelName = "";
					VRow.add(SModelName);
					
					SQty = res.getString("store_sum");
					if(SQty==null) SQty = "0";
					VRow.add(SQty);
					
					SOnRoad = res.getString("onroad_sum");
					if(SOnRoad==null) SOnRoad = "0";
					VRow.add(SOnRoad);

					SBad = res.getString("bad_sum");
					if(SBad==null) SBad = "0";
					VRow.add(SBad);

					SRed = res.getString("red_sum");
					if(SRed==null) SRed = "0";
					VRow.add(SRed);

					SOnRepair = res.getString("onrepair_sum");
					if(SOnRepair==null) SOnRepair = "0";
					VRow.add(SOnRepair);

					SBak = res.getString("bak_sum");
					if(SBak==null) SBak = "0";
					VRow.add(SBak);

					HData.put(new Integer(count++), VRow);
				}
				
				// 合计
				VSum.add("合计");
				for (int i1=1; i1<VRow.size(); i1++)
				{
					lSum = 0;
					for (int i2=0; i2<HData.size(); i2++)
					{
						lSum += Long.parseLong( (String)( (Vector)HData.get(new Integer(i2))).elementAt(i1) );
					}
					VSum.add((new Long(lSum)).toString());
				}
				HData.put(new Integer(count++), VSum);
			
			}catch(Exception e)
			{
			
			  dbObj.DBClose();
			  result.i_result = -1;
			  result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
			  return result;
			}
			
			result.VHeader = VHeader;
			result.HData = HData;
			result.VOthers = VOthers;			
      result.i_result = 0;
			dbObj.DBClose();
			return result;
		}
		
//////////////////////////////////////////////////////////////////////////////////////////////	
		/**
		*@ 库存报表（按供应商查询）
		*/
//////////////////////////////////////////////////////////////////////////////////////////////	
		public ctRptStock qryStoreBySupply(String supply_id, String stor_type)
		{
			ctRptStock result = new ctRptStock();
			String sql = "";
			ResultSet res ;
			Vector VStorName = new Vector();
			Vector VModelName = new Vector();
			Vector VOthers = new Vector();	//存放供应商名称（VOthers.size()==1）
			Hashtable HData;
			int count = 0;

			if(stor_type==null||stor_type.equals(""))
			{
				result.i_result = -1;
				result.ST_ErrorMsg="没有输入类型！！！" ;// May get from sys error message.
				return result;
			}
			
			cm.CMData dbObj = new cm.CMData();
			if(dbObj.DBConnect()!=0)
			{
			  result.i_result = -1;
			  result.ST_ErrorMsg="连接数据库失败！！！" ;// May get from sys error message.
			  return result;
			}
			
/////////////////////////////////////////////////////////////////////////
			// 去供应商名称
			sql = "";
			sql += " select supply_name from supplier where supply_id = '" + supply_id + "'";			
//System.out.println(sql);
			
			res = dbObj.DBSelect(sql);
			if(res==null)
			{
		     dbObj.DBClose();
		     result.i_result = -1;
		     result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
		     return result;
			}

			try
			{
				count = 0;
				if(res.next())
			  {
					String supply_name = res.getString("supply_name");
					if(supply_name==null) supply_name = "";
					VOthers.add(supply_name);
				}			
			}catch(Exception e)
			{
			  dbObj.DBClose();
			  result.i_result = -1;
			  result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
			  return result;
			}
			
/////////////////////////////////////////////////////////////////////////			
			// 取有库存的stor_id
			sql = "";
			sql += " select distinct d.stor_name stor_name ";
			sql += " from goods_first a, v_all_supply b, model c, store d ";
			sql += " where a.goods_sn = b.code and b.model_code = c.model_code and a.stor_id = d.stor_id ";
			sql += " and a.goods_status in ('0', '6') ";
			sql += " and b.model_type = '01' ";
			sql += " and a.stor_id like '" + stor_type  + "%' and b.supply_id like '" + supply_id + "%' ";
			
			sql += " union ";
			sql += " select distinct d.stor_name stor_name ";
			sql += " from stock_sum_second a, v_all_supply b, model c, store d ";
			sql += " where a.store_batch_code = b.code and b.model_code = c.model_code and a.stor_id = d.stor_id ";
			sql += " and b.model_type = '02' ";
			// Huaquan.Chen at 2002/01/30
			//sql += " and a.stor_id like '" + stor_type  + "%' and b.supply_id like '" + supply_id + "%' ";
			sql += " and d.stor_attr = " + stor_type  + " and b.supply_id like '" + supply_id + "%' ";

			sql += " union ";
			sql += " select distinct d.stor_name stor_name ";
			sql += " from store_sum a, v_all_supply b, model c, store d ";
			sql += " where a.model_code = b.model_code and b.model_code = c.model_code and a.stor_id = d.stor_id ";
			sql += " and b.model_type = '03' ";
			// Huaquan.Chen at 2002/01/30
			//sql += " and a.stor_id like '" + stor_type  + "%' and b.supply_id like '" + supply_id + "%' ";			
			sql += " and d.stor_attr = " + stor_type  + " and b.supply_id like '" + supply_id + "%' ";			
			
//System.out.println(sql);
			
			res = dbObj.DBSelect(sql);
			if(res==null)
			{
		     dbObj.DBClose();
		     result.i_result = -1;
		     result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
		     return result;
			}

			try
			{
				count = 0;
				VStorName = new Vector();
				VStorName.add("品类");	// 第一列
				while(res.next())
			  {
					String store_name = res.getString("stor_name");
					if(store_name==null) store_name = "";
					VStorName.add(store_name);
				}
				VStorName.add("合计");
			
			}catch(Exception e)
			{
			  dbObj.DBClose();
			  result.i_result = -1;
			  result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
			  return result;
			}

//			for (int ii=0; ii<VStorName.size(); ii++) {
//				System.out.println((String)VStorName.elementAt(ii)+"   ");
//			}			

/////////////////////////////////////////////////////////////////////////			
			// 取有库存的model
			sql = "";
			sql += " select distinct c.model_name model_name ";
			sql += " from goods_first a, v_all_supply b, model c, store d ";
			sql += " where a.goods_sn = b.code and b.model_code = c.model_code and a.stor_id = d.stor_id ";
			sql += " and a.goods_status in ('0', '6') ";
			sql += " and b.model_type = '01' ";
			// Huaquan.Chen at 2002/01/30.
			//sql += " and a.stor_id like '" + stor_type  + "%' and b.supply_id like '" + supply_id + "%' ";
			sql += " and d.stor_attr = " + stor_type  + " and b.supply_id like '" + supply_id + "%' ";
			
			sql += " union ";
			sql += " select distinct c.model_name model_name ";
			sql += " from stock_sum_second a, v_all_supply b, model c, store d ";
			sql += " where a.store_batch_code = b.code and b.model_code = c.model_code and a.stor_id = d.stor_id ";
			sql += " and b.model_type = '02' ";
			// Huaquan.Chen at 2002/01/30.
			//sql += " and a.stor_id like '" + stor_type  + "%' and b.supply_id like '" + supply_id + "%' ";
			sql += " and d.stor_attr = " + stor_type  + " and b.supply_id like '" + supply_id + "%' ";

			sql += " union ";
			sql += " select distinct c.model_name model_name ";
			sql += " from store_sum a, v_all_supply b, model c, store d ";
			sql += " where a.model_code = b.model_code and b.model_code = c.model_code and a.stor_id = d.stor_id ";
			sql += " and b.model_type = '03' ";
			// Huaquan.Chen at 2002/01/30.
			//sql += " and a.stor_id like '" + stor_type  + "%' and b.supply_id like '" + supply_id + "%' ";			
			sql += " and d.stor_attr = " + stor_type  + " and b.supply_id like '" + supply_id + "%' ";			
			
//System.out.println(sql);
			
			res = dbObj.DBSelect(sql);
			if(res==null)
			{
		     dbObj.DBClose();
		     result.i_result = -1;
		     result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
		     return result;
			}

			try
			{
				count = 0;
				VModelName = new Vector();
				while(res.next())
			  {
					String model_name = res.getString("model_name");
					if(model_name==null) model_name = "";
					VModelName.add(model_name);
				}
				// 没有数据
				if (VModelName.size()<=0) 
				{
				  dbObj.DBClose();
				  result.i_result = -1;
				  result.ST_ErrorMsg="没有查询结果！！！" ;// May get from sys error message.
				  return result;					
				}
				// 合计
				VModelName.add("合计");				
			
			}catch(Exception e)
			{
			  dbObj.DBClose();
			  result.i_result = -1;
			  result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
			  return result;
			}		

		  String[][] arrData = new String[VModelName.size()][VStorName.size()]; 

/////////////////////////////////////////////////////////////////////////			
			// 取库存数（model_name, stor_name, store_sum）			
			sql = "";
			sql += " select c.model_name model_name, d.stor_name stor_name, count(a.goods_sn) store_sum ";
			sql += " from goods_first a, v_all_supply b, model c, store d ";
			sql += " where a.goods_sn = b.code and b.model_code = c.model_code and a.stor_id = d.stor_id ";
			sql += " and a.goods_status in ('0', '6') ";
			sql += " and b.model_type = '01' ";
			// Huaquan.Chen at 2002/01/30.
			
			//sql += " and a.stor_id like '" + stor_type  + "%' and b.supply_id like '" + supply_id + "%' ";
			sql += " and d.stor_attr = " + stor_type  + " and b.supply_id like '" + supply_id + "%' ";
			
			sql += " group by c.model_name, d.stor_name ";
			
			sql += " union ";
			sql += " select c.model_name model_name, d.stor_name stor_name, sum(a.batch_sum) store_sum ";
			sql += " from stock_sum_second a, v_all_supply b, model c, store d ";
			sql += " where a.store_batch_code = b.code and b.model_code = c.model_code and a.stor_id = d.stor_id ";
			sql += " and b.model_type = '02' ";
			//Huaquan.Chen at 2002/01/30
			
			//sql += " and a.stor_id like '" + stor_type  + "%' and b.supply_id like '" + supply_id + "%' ";
			sql += " and d.stor_attr = " + stor_type  + " and b.supply_id like '" + supply_id + "%' ";
			sql += " group by c.model_name, d.stor_name ";

			sql += " union ";
			sql += " select c.model_name model_name, d.stor_name stor_name, sum(a.store_sum) store_sum ";
			sql += " from store_sum a, v_all_supply b, model c, store d ";
			sql += " where a.model_code = b.model_code and b.model_code = c.model_code and a.stor_id = d.stor_id ";
			sql += " and b.model_type = '03' ";
			//Huaquan.Chen at 2002/01/30
			//sql += " and a.stor_id like '" + stor_type  + "%' and b.supply_id like '" + supply_id + "%' ";			
			sql += " and d.stor_attr = " + stor_type  + " and b.supply_id like '" + supply_id + "%' ";			
			sql += " group by c.model_name, d.stor_name ";

//System.out.println(sql);

			res = dbObj.DBSelect(sql);
			if(res==null)
			{
		     dbObj.DBClose();
		     result.i_result = -1;
		     result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
		     return result;
			}

			try
			{				
				// 把库存数转换为Hashtable, 空的补0
			  Vector VRow = new Vector();
			  HData = new Hashtable();
			  int col=1;
			  String SStorName = "-1";
			  String SModelName = "b";
			  String SQty = "";
			  int iCount=0, iRow, iCol;
			  long lSum=0;
			  
			  // 初始化二维数组为0
			  for (int i1=0; i1<arrData.length; i1++) 
			  	for (int i2=0; i2<arrData[i1].length; i2++)
			  		arrData[i1][i2] = new String("0");			  		
			  // 第一列为品类名
			  for (int i1=0; i1<arrData.length; i1++)
			  	arrData[i1][0] = (String)VModelName.elementAt(i1);
			  
			  while(res.next())
			  {
					SQty = res.getString("store_sum");
					SStorName = res.getString("stor_name");
					SModelName = res.getString("model_name");					

					iRow = VModelName.indexOf(SModelName);
					if (iRow<0) { 
						iRow=0;
					}	
					iCol = VStorName.indexOf(SStorName);
					if (iCol<0) {
						iCol=0;
					}					
					arrData[iRow][iCol] = SQty;
				}
				//合计（行）
			  for (int i1=0; i1<arrData.length; i1++) 
			  {
			  	lSum = 0;
			  	for (int i2=1; i2<arrData[i1].length-1; i2++)
			  	{
			  		lSum += Long.parseLong(arrData[i1][i2]);
			  	}
			  	arrData[i1][arrData[i1].length-1] = (new Long(lSum)).toString();
				}
				//合计（列）
			  for (int i1=1; i1<arrData[0].length; i1++) 
			  {
			  	lSum = 0;
			  	for (int i2=0; i2<arrData.length-1; i2++)
			  	{
			  		lSum += Long.parseLong(arrData[i2][i1]);
			  	}
			  	arrData[arrData.length-1][i1] = (new Long(lSum)).toString();
				}
			
		}catch(Exception e) {
			  dbObj.DBClose();
			  result.i_result = -1;
			  result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
			  return result;
			}

			result.VHeader = VStorName;
			result.arrData = arrData;
			result.VOthers = VOthers;
      result.i_result = 0;
			dbObj.DBClose();
			return result;
		}
	
//////////////////////////////////////////////////////////////////////////////////////////////	
		/**
		*@ 商品库存结构报表（仓库类型，商品类型，手机品牌）
		*/
//////////////////////////////////////////////////////////////////////////////////////////////	
		public ctRptStock qryStockStruc(String stor_type, String model_type, String model_brand)
		{
			ctRptStock result = new ctRptStock();
			String sql = "", sqlMiddle = "", lsStoreType, lsModelType, lsModelBrand;
			ResultSet res ;
			Vector VStorName = new Vector();
			Vector VModelName = new Vector();
			Vector VSpec = new Vector();
			Vector VInprice = new Vector();
			Hashtable HData;
			int count = 0;
			
			cm.CMData dbObj = new cm.CMData();
			if(dbObj.DBConnect()!=0)
			{
			  result.i_result = -1;
			  result.ST_ErrorMsg="连接数据库失败！！！" ;// May get from sys error message.
			  return result;
			}
	
			lsStoreType=stor_type;
			if(lsStoreType==null) lsStoreType="";
			lsModelType=model_type;
			if(lsModelType==null) lsModelType="";
			lsModelBrand=model_brand;
			if(lsModelBrand==null) lsModelBrand="";
			
			if(lsStoreType.equals("") && lsModelType.equals("") && lsModelBrand.equals("") ) {
				sqlMiddle = " from v_all_stock ";
			}
			else if (lsStoreType.equals("") && lsModelType.equals("") && !lsModelBrand.equals("") ) {
				sqlMiddle = " from v_all_stock ";
			}
			else if (lsStoreType.equals("") && !lsModelType.equals("") && lsModelBrand.equals("") ) {
				sqlMiddle = " from v_all_stock ";
				sqlMiddle += " where spec = '" + lsModelType + "' ";
			}
			else if (lsStoreType.equals("") && !lsModelType.equals("") && !lsModelBrand.equals("") ) {
				sqlMiddle = " from v_all_stock ";
				sqlMiddle += " where spec = '" + lsModelType + "' ";
				if (lsModelType.equals("MBL"))
					sqlMiddle += " and brand = '" + lsModelBrand + "' ";
			}
			else if (!lsStoreType.equals("") && lsModelType.equals("") && lsModelBrand.equals("") ) {
				sqlMiddle = " from v_all_stock ";
				sqlMiddle += " where shoptype = '" + lsStoreType  + "' ";
			}
			else if (!lsStoreType.equals("") && lsModelType.equals("") && !lsModelBrand.equals("") ) {
				sqlMiddle = " from v_all_stock ";
				sqlMiddle += " where shoptype = '" + lsStoreType  + "' ";
			}
			else if (!lsStoreType.equals("") && !lsModelType.equals("") && lsModelBrand.equals("") ) {
				sqlMiddle = " from v_all_stock ";
				sqlMiddle += " where shoptype = '" + lsStoreType  + "' ";
				sqlMiddle += " and spec = '" + lsModelType + "' ";
			}
			else {
				sqlMiddle = " from v_all_stock ";
				sqlMiddle += " where shoptype = '" + lsStoreType  + "' ";
				sqlMiddle += " and spec = '" + lsModelType + "' ";
				if (lsModelType.equals("MBL"))
					sqlMiddle += " and brand = '" + lsModelBrand + "' ";
			}
		
			// 取有库存的stor_id
			sql = "";
			sql += " select distinct shopname ";
			sql += sqlMiddle;
			sql += " order by shopname ";			
//System.out.println(sql);
			
			res = dbObj.DBSelect(sql);
			if(res==null)
			{
		     dbObj.DBClose();
		     result.i_result = -1;
		     result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
		     return result;
			}

			try
			{
				count = 0;
				VStorName = new Vector();
				VStorName.add("商品类型");			// 第一列
				VStorName.add("机型");					// 第二列
				VStorName.add("成本单价");			// 第三列
				VStorName.add("数量合计");			// 第四列
				VStorName.add("成本金额合计");	// 第五列
				
				while(res.next())
			  {
					String store_name = res.getString("shopname");					
					if(store_name==null) store_name = "";
					VStorName.add(store_name);
					VStorName.add("成本金额");
				}
			
			}catch(Exception e)
			{			
			  dbObj.DBClose();
			  result.i_result = -1;
			  result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
			  return result;
			}
			
//			for (int ii=0; ii<VStorName.size(); ii++) {
//				System.out.println((String)VStorName.elementAt(ii)+"   ");
//			}

			// 取有库存的model
			sql = "";
			sql += " select distinct spec, modelname, inprice ";
			sql += sqlMiddle;
			sql += " order by spec, modelname, inprice ";			
//System.out.println(sql);
			
			res = dbObj.DBSelect(sql);
			if(res==null)
			{
		     dbObj.DBClose();
		     result.i_result = -1;
		     result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
		     return result;
			}

			try
			{
				count = 0;
				while(res.next())
			  {
					String spec			= res.getString("spec");
					String modelname= res.getString("modelname");
					String inprice	= res.getString("inprice");
					if(spec==null) spec = "";
					if(modelname==null) modelname = "";
					if(inprice==null) inprice = "0";
					VSpec.add(spec);
					VModelName.add(modelname);
					VInprice.add(inprice);
				}
				VSpec.add("数量合计");
				VModelName.add(" ");
				VInprice.add(" ");
			
			}catch(Exception e)
			{			
			  dbObj.DBClose();
			  result.i_result = -1;
			  result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
			  return result;
			}
			
			// 定义数组大小
			String[][] arrData = new String[VModelName.size()][VStorName.size()];
			
//System.out.println("VModelName.size()="+VModelName.size() + " VStorName.size()="+VStorName.size() );

			// 取库存数
			sql = "";
			sql += " select spec, modelname, inprice, shopname, qty, amount ";
			sql += sqlMiddle;
			sql += " order by spec, modelname, inprice, shopname ";			
//System.out.println(sql);
			
			res = dbObj.DBSelect(sql);
			if(res==null)
			{
		     dbObj.DBClose();
		     result.i_result = -1;
		     result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
		     return result;
			}

			try
			{
				int iRow=0, iCol=0;
				// 写数据
			  for (int i1=0; i1<arrData.length; i1++) 
			  	for (int i2=0; i2<arrData[i1].length; i2++)
			  		arrData[i1][i2] = new String("0");
			  //第一列是“商品类型”
			  	for (int i1=0; i1<VSpec.size(); i1++)
			  		arrData[i1][0] = (String)VSpec.elementAt(i1);
				//第二列是“机型”
				for (int i1=0; i1<VSpec.size(); i1++)
						arrData[i1][1] = (String)VModelName.elementAt(i1);
				//第三列是“成本单价”
				for (int i1=0; i1<VSpec.size(); i1++)
						arrData[i1][2] = (String)VInprice.elementAt(i1);
				//明细列
				while(res.next())
			  {
					String spec			= res.getString("spec");
					String modelname= res.getString("modelname");
					String inprice	= res.getString("inprice");
					String qty			= res.getString("qty");
					String amount		= res.getString("amount");
					String shopname = res.getString("shopname");
					if(spec==null) spec = "";
					if(modelname==null) modelname = "";
					if(inprice==null) inprice = "0";
					if(amount==null) amount= "0";
					if(shopname==null) shopname="";
					if(qty==null) qty="";
					
					//定位
					iCol = VStorName.indexOf(shopname);
		locaout:{
					for (int i1=0; i1<VModelName.size()-1; i1++) {
						if (modelname.equals((String)VModelName.elementAt(i1)) ) {
							for (int i2=i1; i2<VInprice.size(); i2++) {
								if (inprice.equals((String)VInprice.elementAt(i2)) ) {
									iRow=i2;
									arrData[iRow][iCol]=qty;
									arrData[iRow][iCol+1]=amount;
									break locaout;
								}
							}//for i2
						}
					}//for i1
		} // locaout			
				} //while

				//最后一行是”数量合计“
				for (int i1=5; i1<arrData[0].length; i1+=2){
					long lSum=0;
					for (int i2=0; i2<arrData.length-1; i2++){
						lSum += Long.parseLong(arrData[i2][i1]);
					}
					arrData[arrData.length-1][i1] = (new Long(lSum)).toString();
				}
				for (int i1=6; i1<arrData[0].length; i1+=2){
					float fSum=0;
					for (int i2=0; i2<arrData.length-1; i2++){
						fSum += Float.parseFloat(arrData[i2][i1]);
					}
					arrData[arrData.length-1][i1] = (new Float(fSum)).toString();
				}
				//第四列是“数量合计”，第五列是“成本金额合计”
				for (int i1=0; i1<arrData.length; i1++) {
					long lSumQty=0;
					float fSumAmount=0;
					for (int i2=5; i2<arrData[i1].length; i2+=2) {
						lSumQty += Long.parseLong(arrData[i1][i2]);
						fSumAmount += Float.parseFloat(arrData[i1][i2+1]);
					}
					arrData[i1][3] = (new Long(lSumQty)).toString();
					arrData[i1][4] = (new Float(fSumAmount)).toString();
				}
			}catch(Exception e)
			{			
			  dbObj.DBClose();
			  result.i_result = -1;
			  result.ST_ErrorMsg="操作失败，a ！！！" ;// May get from sys error message.
			  return result;
			}

			result.VHeader = VStorName;
			result.arrData = arrData;
      result.i_result = 0;
			dbObj.DBClose();
			return result;
		}

//////////////////////////////////////////////////////////////////////////////////////////////	
		/**
		*@ 供应商商品库存结构明细报表（供应商编号，商品名称）
		*/
//////////////////////////////////////////////////////////////////////////////////////////////	
		public ctRptStock qryStockSupplyStruc(String supply_id, String model_name)
		{
			ctRptStock result = new ctRptStock();
			String sql = "", sqlMiddle = "", lsSupplyID, lsModelName;
			ResultSet res ;
			Vector VStorName = new Vector();
			Vector VModelName = new Vector();
			Vector VSpec = new Vector();
			Vector VInprice = new Vector();
			Vector VSupplier = new Vector();
			Hashtable HData;
			int count = 0;
			
			cm.CMData dbObj = new cm.CMData();
			if(dbObj.DBConnect()!=0)
			{
			  result.i_result = -1;
			  result.ST_ErrorMsg="连接数据库失败！！！" ;// May get from sys error message.
			  return result;
			}
	
			lsSupplyID=supply_id;
			if(lsSupplyID==null) lsSupplyID="";
			lsModelName=model_name;
			if(lsModelName==null) lsModelName="";
			
			if(lsSupplyID.equals("") && lsModelName.equals("") ) {
				sqlMiddle = " from v_stock_supply ";
			}
			else if(lsSupplyID.equals("") && !lsModelName.equals("") ) {
				sqlMiddle = " from v_stock_supply ";
				sqlMiddle += " where modelname like '%" + lsModelName + "%' ";
			}
			else if(!lsSupplyID.equals("") && lsModelName.equals("") ) {
				sqlMiddle = " from v_stock_supply ";
				sqlMiddle += " where supplyid = '" + lsSupplyID + "' ";
			}
			else {
				sqlMiddle = " from v_stock_supply ";
				sqlMiddle += " where modelname like '%" + lsModelName + "%' ";
				sqlMiddle += " and supplyid = '" + lsSupplyID + "' ";
			}
		
			// 取有库存的stor_id
			sql = "";
			sql += " select distinct shopname ";
			sql += sqlMiddle;
			sql += " order by shopname ";			
//System.out.println(sql);
			
			res = dbObj.DBSelect(sql);
			if(res==null)
			{
		     dbObj.DBClose();
		     result.i_result = -1;
		     result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
		     return result;
			}

			try
			{
				count = 0;
				VStorName = new Vector();
				VStorName.add("商品类型");			// 第一列
				VStorName.add("供应商");				// 第二列
				VStorName.add("商品名称");			// 第三列
				VStorName.add("商品成本价");		// 第四列
				
				while(res.next())
			  {
					String store_name = res.getString("shopname");					
					if(store_name==null) store_name = "";
					VStorName.add(store_name);
					VStorName.add("商品成本金额");
				}
				VStorName.add("合计");
			
			}catch(Exception e)
			{			
			  dbObj.DBClose();
			  result.i_result = -1;
			  result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
			  return result;
			}
			
//			for (int ii=0; ii<VStorName.size(); ii++) {
//				System.out.println((String)VStorName.elementAt(ii)+"   ");
//			}

			// 取有库存的model
			sql = "";
			sql += " select distinct spec, supplyname, modelname, inprice ";
			sql += sqlMiddle;
			sql += " order by spec, supplyname, modelname, inprice ";			
//System.out.println(sql);
			
			res = dbObj.DBSelect(sql);
			if(res==null)
			{
		     dbObj.DBClose();
		     result.i_result = -1;
		     result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
		     return result;
			}

			try
			{
				count = 0;
				while(res.next())
			  {
					String spec				= res.getString("spec");
					String supplyname	= res.getString("supplyname");
					String modelname	= res.getString("modelname");
					String inprice		= res.getString("inprice");
					if(spec==null) spec = "";
					if(modelname==null) modelname = "";
					if(inprice==null) inprice = "0";
					if(supplyname==null) supplyname = "";
					VSpec.add(spec);
					VModelName.add(modelname);
					VInprice.add(inprice);
					VSupplier.add(supplyname);
				}
				VSpec.add(" ");
				VSupplier.add("合计");
				VModelName.add(" ");
				VInprice.add(" ");
			
			}catch(Exception e)
			{			
			  dbObj.DBClose();
			  result.i_result = -1;
			  result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
			  return result;
			}
			
			// 定义数组大小
			String[][] arrData = new String[VModelName.size()][VStorName.size()];
			
//System.out.println("VModelName.size()="+VModelName.size() + " VStorName.size()="+VStorName.size() );

			// 取库存数
			sql = "";
			sql += " select spec, supplyname, modelname, inprice, shopname, qty, amount ";
			sql += sqlMiddle;
			sql += " order by spec, supplyname, modelname, inprice, shopname ";			
//System.out.println(sql);
			
			res = dbObj.DBSelect(sql);
			if(res==null)
			{
		     dbObj.DBClose();
		     result.i_result = -1;
		     result.ST_ErrorMsg="操作失败！！！" ;// May get from sys error message.
		     return result;
			}

			try
			{
				int iRow=0, iCol=0;
				// 写数据
			  for (int i1=0; i1<arrData.length; i1++) 
			  	for (int i2=0; i2<arrData[i1].length; i2++)
			  		arrData[i1][i2] = new String("0");
			  //第一列是“商品类型”
			  	for (int i1=0; i1<VSpec.size(); i1++)
			  		arrData[i1][0] = (String)VSpec.elementAt(i1);
				//第二列是“供应商”
				for (int i1=0; i1<VSpec.size(); i1++)
						arrData[i1][1] = (String)VSupplier.elementAt(i1);			  		
				//第三列是“商品名称”
				for (int i1=0; i1<VSpec.size(); i1++)
						arrData[i1][2] = (String)VModelName.elementAt(i1);
				//第四列是“商品成本价”
				for (int i1=0; i1<VSpec.size(); i1++)
						arrData[i1][3] = (String)VInprice.elementAt(i1);
				//明细列
				while(res.next())
			  {
					String spec			= res.getString("spec");
					String supplyname=res.getString("supplyname");
					String modelname= res.getString("modelname");
					String inprice	= res.getString("inprice");
					String qty			= res.getString("qty");
					String amount		= res.getString("amount");
					String shopname = res.getString("shopname");
					if(spec==null) spec = "";
					if(modelname==null) modelname = "";
					if(inprice==null) inprice = "0";
					if(amount==null) amount= "0";
					if(shopname==null) shopname="";
					if(qty==null) qty="";
					if(supplyname==null) supplyname="";
					
					//定位
					iCol = VStorName.indexOf(shopname);
		locaout:{
					for (int i1=0; i1<VSpec.size()-1; i1++)
						if ( spec.equals((String)VSpec.elementAt(i1)) ) 
							for (int i2=i1; i2<VSupplier.size()-1; i2++)
								if ( supplyname.equals((String)VSupplier.elementAt(i2)) )
									for (int i3=i2; i3<VModelName.size()-1; i3++)
										if (modelname.equals((String)VModelName.elementAt(i3)) )
											for (int i4=i3; i4<VInprice.size()-1; i4++)
												if (inprice.equals((String)VInprice.elementAt(i4)) ) {
													iRow=i4;
													arrData[iRow][iCol]=qty;
													arrData[iRow][iCol+1]=amount;
													break locaout;
												}
						} // locaout			
				} //while

				//最后一行是”合计“
				for (int i1=4; i1<arrData[0].length; i1+=2){
					long lSum=0;
					for (int i2=0; i2<arrData.length-1; i2++){
						lSum += Long.parseLong(arrData[i2][i1]);
					}
					arrData[arrData.length-1][i1] = (new Long(lSum)).toString();
				}
				for (int i1=5; i1<arrData[0].length; i1+=2){
					float fSum=0;
					for (int i2=0; i2<arrData.length-1; i2++){
						fSum += Float.parseFloat(arrData[i2][i1]);
					}
					arrData[arrData.length-1][i1] = (new Float(fSum)).toString();
				}
				
				//最后一列是”数量合计“
				for (int i1=0; i1<arrData.length; i1++){
					long lSum=0;
					for (int i2=4; i2<arrData[0].length-1; i2+=2){
						lSum += Long.parseLong(arrData[i1][i2]);
					}
					arrData[i1][arrData[0].length-1] = (new Long(lSum)).toString();
				}

			}catch(Exception e)
			{			
			  dbObj.DBClose();
			  result.i_result = -1;
			  result.ST_ErrorMsg="操作失败，a ！！！" ;// May get from sys error message.
			  return result;
			}

			result.VHeader = VStorName;
			result.arrData = arrData;
      result.i_result = 0;
			dbObj.DBClose();
			return result;
		}

}
////////////////////////////////// The End //////////////////////////////////