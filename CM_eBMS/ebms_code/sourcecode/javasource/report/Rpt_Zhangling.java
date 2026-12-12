/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.report;

import java.sql.*;
import java.util.*;

import cm.*;

public class Rpt_Zhangling extends CMObj{
	ReportComm report_com ;
	public Rpt_Zhangling()
	{
		report_com = new ReportComm();
	}
	public Resultobj qryByModelCode(String in_model_code)
	{
		Resultobj result = new Resultobj();
		String sql = "select c.model_name,to_char(a.STORE_IN_TIME,'yyyy-mm-dd'),a.STOCK_IN_PRICE";
		sql += ",a.QUANTITY, b.SUPPLY_NAME, a.SALE_TYPE,a.DAYS ";
		sql += " from report_spzl a ,supplier b ,model c";
		sql += " where a.model_code = c.model_code ";
		sql += " and a.supply_id = b.supply_id ";
		if(in_model_code!=null && !in_model_code.equals("")){
				sql += " and a.model_code = '" + in_model_code.trim() + "'";
		}
		sql += " order by a.days,a.QUANTITY ";
		
		CMData data = new CMData();
		try {
			data.DBConnect();
			result = report_com.executeQrySQL(data,sql);
		} catch(Exception e){
			e.printStackTrace();
			
		}finally {
			data.DBClose();
		}
		return result;
	}
	public Hashtable createRpt(String in_model_code,int[] days)
	{
		Hashtable returnValue = new Hashtable();
		
   	
		CMData data = new CMData();
   	try{
   		
   		data.DBConnect();
   		String sql = "select distinct a.model_code,b.model_name from report_spzl a,model b";
   		sql += " where a.model_code = b.model_code ";
   		if(in_model_code!=null&&!in_model_code.equals("")){
   			sql += " and a.model_code like '%" + in_model_code + "%'";
   		}
   		sql += " order by a.model_code ";
   		Resultobj res_all_model = report_com.executeQrySQL(data,sql);
   		int all_rows = 0;
   		if(res_all_model.getStatus()==0){
   			all_rows = res_all_model.getRows()-1;
   		}
   		for(int i=1;i<=all_rows;i++){
   			String model_code = res_all_model.getCell(0,i);
   			String model_name = res_all_model.getCell(1,i);
   			String []return_unit = new String[days.length*2+2];
   			return_unit[0]=model_code;
   			return_unit[1]=model_name;
   			
   			int k=0;
   			for(k=0;k<days.length;k++){
   			Integer s_day = new Integer(days[k]);
   			Integer e_day = null;
   			if(k!=days.length-1){
   				e_day=new Integer(days[k+1]);
   			}
   			Resultobj res_unit = this.getQuantity(data,model_code,s_day,e_day);
	   			if(res_unit.getStatus()==0 && res_unit.getRows()>1){
	   				return_unit[2*k+2]=res_unit.getCell(1,1);
	   				return_unit[2*k+3]=res_unit.getCell(2,1);
	   			}else{
			
	   				return_unit[2*k+2]="-";
	   				return_unit[2*k+3]="-";
	   			}
   			}
   			Integer row_key = new Integer(i);
   			returnValue.put(row_key,return_unit);
   			
   			
   		}
   		return returnValue;
   		
   		
   	} catch(Exception e) {
   		e.printStackTrace();
   	} finally {
   		data.DBClose();
   	}
   	return returnValue;
	}
	private Resultobj getQuantity(CMData data,String model_code,Integer s_days,Integer e_days)throws SQLException 
	{
		String sql = " select model_code ,sum(QUANTITY) ,sum(STOCK_IN_PRICE*QUANTITY) ";
		sql += " from report_spzl ";
		sql += " where model_code = '" + model_code + "'";
		if(s_days==null){
			sql += "  and days > 0" ;
		}else {
			sql += "  and days > " + s_days.intValue() ;
		}
		if(e_days!=null){
			sql += "  and days < " + e_days.intValue() ;
		}
			
		
		
		sql += " group by model_code ";
		return report_com.executeQrySQL(data,sql);

	}
	
	
}