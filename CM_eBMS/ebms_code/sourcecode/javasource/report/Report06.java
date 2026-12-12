/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.report;

import java.sql.*;
import java.util.*;

import cm.*;

public class Report06 extends CMObj{
   ComFunc comfunc;
   public Report06(){
      comfunc= new ComFunc();
   }
   
   public Hashtable constructStoreReport(String supply_id,String start_date,String end_date,String report_type){
      Hashtable total_Value = new Hashtable();
      
      Hashtable column_name = new Hashtable();
      CMData dbobj = new CMData();
      
      String sql = "";
      
      try {
         dbobj.DBConnect();
         callProc(dbobj,supply_id,start_date,end_date,report_type);
         Resultobj model_result = getDistanceModel(dbobj,supply_id,report_type);
         int model_count = 0;
         if(model_result.getStatus()==0){
            model_count = model_result.getRows()-1;
         }
         for(int i =1;i<=model_count;i++){
            String model_name=model_result.getCell("model_name",i);
            String model_code = model_result.getCell("model_code",i);

            sql = " select ";
            sql += " a.quantity as Qty,b.stor_name as Store_Name,c.account_unitprice as price";
            sql += ",a.stor_id,a.GOODS_UNITPRICE ";
            sql += " from report_02 a,store b,basic_price c ";
            sql += " where a.model_code = c.model_code ";
            sql += " and a.stor_id = b.stor_id ";
            sql += " and a.report_type = '" + report_type + "'";
            sql += " and a.model_code = '" + model_code + "'";
            
            if(supply_id !=null && !supply_id.equals("")){
               sql += " and a.supply_id = '" + supply_id + "'";
            }
            if(report_type.equals("06")){
            	sql += " and (a.stor_id !='C001' and a.stor_id !='P001')";
            	
            	}
            sql += " order by price ";
            /*if(report_type.equals("02")){
                sql += " order by a.GOODS_UNITPRICE ";
            }else if(report_type.equals("06")){
                sql += " order by price ";
            }
            */

            
            super.CM_Log(sql);
            ResultSet res_detail = dbobj.DBSelect(sql);
            
            Hashtable row_value = new Hashtable();
            int unit_total_count = 0;
            double unit_total_account = 0.00;
            double price = 0.00;
            int kl = 0;
            while(res_detail.next()){
               String store_name = res_detail.getString("Store_Name");
               String store_temp_id = res_detail.getString("stor_id");
               
               if(row_value.containsKey(store_name)){
                  kl ++;
                  row_value.put("UNIT_PRICE", ""+price+"");
                  row_value.put("Quantity", new Integer(unit_total_count));
                  row_value.put("Account", new Double(unit_total_account));
                  total_Value.put(model_name ,row_value);
                  
                  
                  row_value = new Hashtable();
                  unit_total_count = 0;
                  unit_total_account = 0.00;
                  for(int j =1;j<=kl;j++){
                  model_name = model_name + "¡¡";
                  }
                  
               }
               int qty = res_detail.getInt("Qty");
                  column_name.put(store_name, store_temp_id);
                  
               if(report_type.equals("02")){
                  //price = res_detail.getDouble("GOODS_UNITPRICE");
                  price = res_detail.getDouble("price");
               }else if (report_type.equals("06")){
                  price = res_detail.getDouble("price");
               }
               
               
               if(qty>0){
                  unit_total_count += qty;
                  unit_total_account += qty * price;
               }else{
               	  if(report_type.equals("02")){
               	  	unit_total_count += qty;
                  	unit_total_account += qty * price;
               	  }
               	  if(report_type.equals("06")){
               	  	unit_total_count += qty;
                  	unit_total_account += qty * price;
               	  }
               }
               /*if(qty<0){
                  
                  unit_total_account -= qty * price;
               }else {
                  unit_total_account += qty * price;
               }
               */              
               row_value.put(store_name, ""+qty+"");
               
               
               
            }
            row_value.put("UNIT_PRICE", ""+price+"");
            row_value.put("Quantity", new Integer(unit_total_count));
            row_value.put("Account", new Double(unit_total_account));
            
            
            res_detail.close();
            res_detail = null;
            
            total_Value.put(model_name,row_value);
         }
         Enumeration column_head = column_name.keys();
         int Enumeration = column_name.size();
         String head_title[]  = new String [Enumeration];
         int kk = 0;
         while(column_head.hasMoreElements()){
            
            String head_temp = (String)column_head.nextElement();
            head_title[kk]=head_temp;
            kk++;
         }
         total_Value.put("COLUMN_COLLECTION", head_title);
      }catch (Exception e) {
      } finally {
         dbobj.DBClose();
      }
      
      
      

      return total_Value;
      
   }
   
   private void callProc(CMData dbobj,String supply_id,String start_date,String end_date,String report_type){
      try {
         
         String sql = "";
         if(report_type.equals("02")){
            sql = "sp_report_02(?,?,?)";
         }else if(report_type.equals("06")){
            sql = "sp_report_06(?,?,?)";
         }
         
         CallableStatement calstate = dbobj.Callproc(sql);
         calstate.setString(1, supply_id);
         calstate.setString(2, start_date);
         calstate.setString(3, end_date);
         calstate.execute();
         calstate.close();
      }catch(Exception e){
         e.printStackTrace();         
      }
   }
   
   private Resultobj getDistanceModel(CMData dbobj,String supply_id,String report_type){
      Resultobj result = new Resultobj();
      try {
         String sql = "  " ;
         sql += " select ";
         
         if(report_type.equals("06")){
            sql += " distinct a.model_code,b.model_name ";
         }else if(report_type.equals("02")){
            sql += " a.model_code,b.model_name ";
         }
         
         sql += " from report_02 a,model b ";
         sql += " where report_type = '" + report_type + "'";
         sql += " and a.model_code = b.model_code ";
         sql += " and a.supply_id = '" + supply_id + "'";
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         result = comfunc.convertRes(res);
         result.setStatus(0);
         res.close();
         res = null;
      }catch(Exception e) {
         result.setStatus(-1);
      }finally {
      }
      return result;
      
   }
   
   
   public Resultobj qrySupplierInfo(String supply_id){
      Resultobj result = new Resultobj();
      CMData dbobj = new CMData();
      try {
         dbobj.DBConnect();
         String sql = "";
         sql += " select ";
         sql += " supply_level,supply_name,supply_address";
         sql += " from supplier ";
         if(supply_id!=null&&!supply_id.equals("")){
            sql += " where supply_id = '" + supply_id + "'";
         }else {
            return result;
         }
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         
         result = comfunc.convertRes(res);
         res.close();
         res = null;
         result.setStatus(0);
         
      }catch(Exception e) {
         result.setStatus(-1);
      }finally {
         dbobj.DBClose();
      }
      return result;
   }
   
   
   
   public Hashtable createSaleReport(String model_code) {
   	Hashtable returnHashtable = new Hashtable();
   	CMData data = new CMData();
   	
   	try {
   		data.DBConnect();
   		Resultobj all_model = this.qryModelInSaleDetail(data,model_code);
   		int all_model_count = 0;
   		if(all_model.getStatus()==0){
   			all_model_count = all_model.getRows()-1;
   		}
   		Hashtable table_head = new Hashtable();
   		for(int i = 1;i<=all_model_count;i++){
   			String model_code_temp = all_model.getCell(0,i);
   			String model_name = all_model.getCell(1,i);
   			String model_code_big_desc = all_model.getCell(2,i);
   			
   			String sql = "select ";			
   			sql += " sin_price,qty,sale_price,amount,";
   			sql += " supply_id,supply_name,site_name,";
   			sql += " user_name,tran_date ";
   			sql += " from financial_sale_report_temp ";
   			sql += " where model_code = '" + model_code_temp.trim() + "'";
   			
   			super.CM_Log(sql);
            ResultSet res_detail = data.DBSelect(sql);
            while(res_detail.next()){
            	String site_name = res_detail.getString("site_name");
            	table_head.put(site_name,"");
            	
            }
   			
   			
   		}
   		
		} catch(Exception e) {
			e.printStackTrace();
			
	   } finally {
	   	data.DBClose();
	   }
	   return returnHashtable;
   
   	
   }
   public Resultobj qryModelInSaleDetail(CMData data,String model_code) throws SQLException {
   	Resultobj result = new Resultobj();
   	String sql = "select distinct a.model_code, a.model_name,c.model_code_big_desc";
   	sql += " from financial_sale_report_temp a,model b,model_code_desc c ";
   	sql += " where a.model_code = b.model_code ";
   	sql += " and c.model_code_big = b.model_big ";
   	if(model_code != null && !model_code.equals("")){
   		sql += " and a.model_code like '%" + model_code.trim() + "%'";
   	}
   	sql += " order by c.model_code_big ,a.model_code ";
   	super.CM_Log(sql);
      ResultSet res = data.DBSelect(sql);
      result = comfunc.convertRes(res);
      result.setStatus(0);
      res.close();
      res = null;
      
   	return result;
   }
   
}