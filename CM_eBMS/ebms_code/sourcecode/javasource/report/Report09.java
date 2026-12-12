/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.report;

import java.sql.*;
import java.util.*;

import cm.*;

public class Report09 extends CMObj{

	public Report09(){}
   
   public cm.Resultobj createReport(String from_date,String to_date,
   											String store_id,String product_name,
   											String supply_id)
   {
   	String sql = "";
   	
   	sql = " select to_char(max(store_sum_date),'yyyy-mm-dd') from store_sum_history ";
   	CMData dbobj = new CMData();
   	try{
   		
   		dbobj.DBConnect();
   		ResultSet res = dbobj.DBSelect(sql);
   		String max_date = "";
   		if(res.next()){
   			String temp = res.getString(1);
				java.text.SimpleDateFormat text_format = new java.text.SimpleDateFormat("yyyy-mm-dd");
   			java.util.Date input_date = text_format.parse(to_date);
   			java.util.Date temp_date = text_format.parse(temp);
   			if(input_date.compareTo(temp_date)>0){
   				max_date = temp ;
   			}else {
   				max_date = to_date ;
   			}
   		}
super.CM_Log("max date .. "  + max_date);   		
   		sql = " select a.model_name,sum(b.store_sum_h+NVL(b.ONROAD_SUM_H,0)),sum(B),sum(I),sum(C),sum(D),sum(H),sum(F),sum(G) ";
sql += "from  (";
sql += "(select model_code,sum(store_in_det_count) B  ";
sql += "from store_in_rec b1,store_in_detail b2  where  b1.if_delete = 0  ";
sql += "and  trunc(b1.STOR_REC_TIME,'dd') >= to_date('"+ from_date + "','yyyy-mm-dd') ";
sql += "and  trunc(b1.STOR_REC_TIME,'dd') <= to_date('"+ to_date + "','yyyy-mm-dd') ";
sql += "and  b1.stor_rec_no = b2.stor_rec_no   ";
if(store_id !=null&&!store_id.equals("")){
	sql += "and b1.stor_id = '"+ store_id  + "' ";
}
sql += " group by b2.model_code)) aa, ";//入库数量



sql += "((select model_code,sum(dist_det_sum) C ";
 sql += "from distribute c1,distribute_detail c2  ";
sql += "where  c1.if_delete = 0  ";
sql += "and  trunc(c1.DIST_DATE,'dd') >= to_date('"+ from_date + "','yyyy-mm-dd') ";
sql += "and  trunc(c1.DIST_DATE,'dd') <= to_date('"+ to_date + "','yyyy-mm-dd') ";
sql += "and  c1.dist_no = c2.dist_no  and c1.dist_road_flag=0  ";
if(store_id !=null&&!store_id.equals("")){
	sql += "and c1.sto_stor_id = '"+ store_id  + "' ";
}
sql += " group by model_code)) bb,  ";//调入数量  


sql += "((select model_code,sum(dist_det_sum) D  ";
sql += "from distribute d1,distribute_detail d2  ";
sql += "where  d1.if_delete = 0  and  d1.dist_road_flag = 0 and  ";
sql += "trunc(d1.DIST_DATE,'dd') >= to_date('"+ from_date + "','yyyy-mm-dd') ";
sql += "and  trunc(d1.DIST_DATE,'dd') <= to_date('"+ to_date + "','yyyy-mm-dd') ";
sql += "and  d1.dist_no = d2.dist_no  and d1.dist_road_flag=0  ";
if(store_id !=null&&!store_id.equals("")){
	sql += "and d1.stor_id = '"+ store_id  + "' ";
}
sql += " group by model_code) ) cc,"; //调出数量


sql += "((select model_code,sum(retail_goods_det_sum) F, ";
sql += "sum(abs(retail_goods_det_sum)*retail_goods_det_money) G  ";
sql += "from   retail_tran e1,retail_goods_detail e2  ";
sql += "where  trunc(e1.RETAIL_TRAN_TIME,'dd') >= to_date('"+ from_date + "','yyyy-mm-dd') ";
sql += "and  trunc(e1.RETAIL_TRAN_TIME,'dd') <= to_date('"+ to_date + "','yyyy-mm-dd') ";
sql += "and  e1.retail_tran_sn = e2.retail_tran_sn ";
if(store_id !=null&&!store_id.equals("")){
	sql += "and e1.stor_id  = '"+ store_id  + "'";
}
sql += "  group by model_code)) dd,";//销售数量


sql += "((select model_code,sum(d2.lost_goods_sum) H  ";
sql += "from lost_rec d1,lost_det d2  ";
sql += "where  d1.if_delete = 0  and   ";
sql += "trunc(d1.LOST_DATE,'dd') >= to_date('"+ from_date + "','yyyy-mm-dd') ";
sql += "and  trunc(d1.LOST_DATE,'dd') <= to_date('"+ to_date + "','yyyy-mm-dd') ";
sql += "and  d1.sn = d2.sn  and d1.if_delete=0  ";
if(store_id !=null&&!store_id.equals("")){
sql += "and d1.stor_id = '"+ store_id  + "' "; 
}
sql += " group by model_code)) ee, ";//损益数量),


sql += "((select model_code,sum(d2.return_goods_count) I  ";
sql += "from store_return d1,store_return_det d2  ";
sql += "where  d1.if_delete = 0  and   ";
sql += "trunc(d1.RETURN_DATE,'dd') >= to_date('"+ from_date + "','yyyy-mm-dd') ";
sql += "and  trunc(d1.RETURN_DATE,'dd') <= to_date('"+ to_date + "','yyyy-mm-dd') ";
sql += "and  d1.return_sn = d2.return_sn  and d1.if_delete=0  ";
if(store_id !=null&&!store_id.equals("")){
sql += "and d1.stor_id = '"+ store_id  + "'";
}
 sql += "  group by model_code)) gg, ";//退厂数量),

sql += "model a,store_sum_history b ";
sql += "where a.model_code = aa.model_code(+) and ";
		sql += " a.model_code = bb.model_code(+) and";
		sql += " a.model_code = cc.model_code(+) and";
		sql += " a.model_code = dd.model_code(+) and";
		sql += " a.model_code = ee.model_code(+) and";
		sql += " a.model_code = gg.model_code(+) and";
sql += " a.model_code = b.model_code    ";
sql += " and to_char(b.store_sum_date,'yyyy-mm-dd') ='"+ max_date + "' ";
if(store_id !=null&&!store_id.equals("")){
	sql += " and b.stor_id='"+ store_id  + "'";
}
if(supply_id!=null&&!supply_id.equals("")){
	sql += " and a.supply_id ='"+ supply_id + "'";
	
}
if(product_name!=null&&!product_name.equals("")){
	sql += " and a.model_name like '%" + product_name + "%'"; //现有库存
}
sql += " group by a.model_name ";   	
   	
   	ReportComm com = new ReportComm();
   	return com.executeQrySQL(dbobj,sql);
   		
   	}catch(Exception e){
   		e.printStackTrace();
   		return new cm.Resultobj();;
   	}finally {
   		dbobj.DBClose();
   	}
   	
   	
   	
   	
   }
   
 public cm.Resultobj createReport01(String from_date,String to_date) {
 	
 	try{
 	java.text.SimpleDateFormat dateform = new java.text.SimpleDateFormat("yyyy-MM-dd");
	java.util.Date yesterday= dateform.parse(from_date);
   java.util.Calendar calend = java.util.Calendar.getInstance();
   calend.setTime(yesterday);
   calend.add(calend.DATE, -1);
   yesterday = calend.getTime();
   String prev_report_day = dateform.format(yesterday);
   
 	String sql = "";
 /*	 --旧库存
sql += " select stor_id,model_code,sum(STORE_SUM_H) qty,'old_store' r_type " ;
sql += " from store_sum_history " ;
sql += " where trunc(STORE_SUM_DATE,'dd') = to_date('" + prev_report_day + "','yyyy-mm-dd')  " ;
sql += " group by stor_id,model_code " ;
sql += " union  " ;--调出
sql += " select a1.stor_id stor_id,a2.model_code model_code, " ;
       sql += " sum(a2.DIST_DET_SUM) qty,'dist_out' r_type " ;
sql += " from distribute a1,distribute_Detail a2 " ;
sql += " where trunc(a1.DIST_DATE,'dd) >= to_date('" + from_date + "','yyyy-mm-dd') and " ;
      sql += " trunc(a1.DIST_DATE,'dd) <= to_date('" + to_date + "','yyyy-mm-dd') and " ;
      sql += " a1.dist_no = a2.dist_no " ;
sql += " group by a1.stor_id,a2.model_code " ;
sql += " union  " ;//--调入
sql += " select b1.sto_stor_id stor_id,b2.model_code model_code, " ;
       sql += " sum(b2.DIST_DET_SUM) qty,'dist_in' r_type " ;
sql += " from distribute b1,distribute_Detail b2 " ;
sql += " where trunc(b1.DIST_DATE,'dd') >= to_date('" + from_date + "','yyyy-mm-dd') and " ;
      sql += " trunc(b1.DIST_DATE,'dd') <= to_date('" + to_date + "','yyyy-mm-dd') and " ;
      sql += " b1.dist_no = b2.dist_no " ;
sql += " group by b1.sto_stor_id,b2.model_code " ;
sql += " union  " ;//--销售
sql += " select c1.stor_id stor_id,c2.model_code model_code, " ;
       sql += " sum(c2.RETAIL_GOODS_DET_SUM) qty,'sale' r_type " ;
sql += " from retail_tran c1,retail_goods_detail c2 " ;
sql += " where trunc(c1.RETAIL_TRAN_TIME,'dd') >= to_date('" + from_date + "','yyyy-mm-dd') and " ;
      sql += " trunc(c1.RETAIL_TRAN_TIME,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')and " ;
      sql += " c1.RETAIL_TRAN_SN = c2.RETAIL_TRAN_SN " ;
sql += " group by c1.stor_id,c2.model_code " ;
sql += " union  " ;//--新库存（结算日子非当天）
sql += " select stor_id,model_code,sum(STORE_SUM_H) qty,'new_store1' r_type " ;
sql += " from store_sum_history " ;
sql += " where trunc(STORE_SUM_DATE,'dd') = to_date('" + end_date + "','yyyy-mm-dd') " ;
sql += " group by stor_id,model_code; " ;
sql += " union  " ;// --新库存（结算日子为当天，则在历史库存中无记录，取当前库存表）
sql += " select stor_id,model_code,sum(STORE_SUM_H) qty,'new_store1' r_type " ;
sql += " from store_sum " ;
sql += " group by stor_id,model_code " ;
*/
	
		ReportComm com = new ReportComm();
   	return com.executeQrySQL(sql);
   }catch(Exception e) {
   	return null;
   }
//   return null;
  
 	  
 }  
   
   
   
  
   
}