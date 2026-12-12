/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.report;

import java.sql.*;
import java.util.*;

import cm.*;

public class Report4002 extends CMObj{
   ComFunc comfunc;
   public Report4002(){
      comfunc= new ComFunc();
   }
   
   public Hashtable constructStoreReport(String start_date,String end_date,String product,String store)
   {
      Hashtable total_Value = new Hashtable();
      HashSet head_title = new HashSet();
	  CMData dbobj = new CMData();    
	  String sql = "";
      try{
      	 dbobj.DBConnect();
      	 callProc(dbobj,start_date,end_date,product);
      	 Resultobj model_result = this.getDistanceModel(dbobj,store);
      	 int model_count = 0 ; 
      	 if(model_result.getStatus()==0){
      	 	model_count = model_result.getRows()-1 ; 
      	 }
      	 for ( int i = 1 ;i <= model_count ; i ++ ) {
      	 	String model_name = model_result.getCell("model_name",i) ;
			String model_code = model_result.getCell("model_code",i) ;
			sql = " select b.stor_name,a.sales_num,a.store_sum,a.onroad_sum " ; 
			sql += " from report_4002 a, store b,company c" ; 
			sql += " where a.model_code = '" + model_code + "'";
			sql += " and a.stor_id = b.stor_id ";
			sql += " and b.comp_id = c.comp_id " ;
			if(store!=null && !store.equals("")){
				sql += " and c.comp_id = '" + store.trim() + "'";
			}
			
			ResultSet res1 = dbobj.DBSelect(sql);
			Resultobj res_detail = comfunc.convertRes(res1);
			int detail_count = 0;
			if(res_detail.getStatus()==0){
				detail_count = res_detail.getRows()-1;
			}
			Hashtable aRow_data = new Hashtable();
			int unit_sales_num = 0;
			int unit_all_store_sum = 0;
			int unit_store_sum = 0;
			int unit_onroad_sum = 0;
			
			for(int k=1;k<=detail_count;k++){
				String stor_id = res_detail.getCell("stor_name",k);
				String sales_num = res_detail.getCell("sales_num",k);
				String store_sum = res_detail.getCell("store_sum",k);
				String onroad_sum = res_detail.getCell("onroad_sum",k);
				
				if(sales_num== null || sales_num.equals("")){
					sales_num = "0";
				}
				
				if(store_sum== null || store_sum.equals("")){
					store_sum = "0";
				}
				if(onroad_sum== null || onroad_sum.equals("")){
					onroad_sum = "0";
				}
				String all_store_sum = (Integer.parseInt(store_sum) + Integer.parseInt(onroad_sum)) + "";
				if(all_store_sum== null || all_store_sum.equals("")){
					all_store_sum = "0";
				}
				
				String[] unit_data = new String[4];
				unit_data[0] = sales_num;
				unit_data[1] = all_store_sum ;
				unit_data[2] = store_sum;
				unit_data[3] = onroad_sum;
				aRow_data.put(stor_id,unit_data);
				head_title.add(stor_id);
				
				unit_sales_num += Integer.parseInt(sales_num);
				unit_all_store_sum += Integer.parseInt(all_store_sum);
				unit_store_sum += Integer.parseInt(store_sum);
				unit_onroad_sum += Integer.parseInt(onroad_sum);
				
			}
			
			//¼ÆËãÐ¡¼Æ
			String[] unit_sum = new String[4];
			unit_sum[0] = unit_sales_num + "";
			unit_sum[1] = unit_all_store_sum + "";
			unit_sum[2] = unit_store_sum + "";
			unit_sum[3] = unit_onroad_sum + "";
			
			aRow_data.put("UNIT_SUM",unit_sum);
			
			
			total_Value.put(model_name,aRow_data);
			
      	 }
      	
         int title_size = head_title.size();
         String[] column_name = new String[title_size]; 
         Iterator iter = head_title.iterator();
         int ii = 0;
         while(iter.hasNext()){
         	column_name[ii]=(String)iter.next();
         	ii ++ ; 
         }
        
         total_Value.put("COLUMN_COLLECTION", column_name);
      }catch (Exception e) {
      	e.printStackTrace();
      } finally {
         dbobj.DBClose();
      }
      return total_Value;
      
   }
   private Resultobj getDistanceModel(CMData dbobj,String store){
      Resultobj result = new Resultobj();
      try {
         String sql = "  " ;
         sql += " select ";
         sql += " distinct a.model_code,a.model_name ";
         sql += " from report_4002 a, store b  ";
         sql += " where a.stor_id = b.stor_id ";
         if( store !=null && !store.equals("")){
         	sql += " and b.comp_id = '" + store.trim() + "'";
         }
         sql += " order by model_code ";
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
   private void callProc(CMData dbobj,String start_date,String end_date,String model_name){
      try {
         
         String sql = "";
         sql = "sp_report_4002(?,?,?)";
         
         
         CallableStatement calstate = dbobj.Callproc(sql);
         
         calstate.setString(1, start_date);
         calstate.setString(2, end_date);
         calstate.setString(3, model_name);
         calstate.execute();
         calstate.close();
      }catch(Exception e){
         e.printStackTrace();         
      }
   }
}