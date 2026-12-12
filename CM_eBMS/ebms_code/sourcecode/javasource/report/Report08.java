/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.report;

import java.sql.*;
import java.util.*;

import cm.*;

public class Report08 extends CMObj{
   ComFunc comfunc;
   public Report08(){
      comfunc= new ComFunc();
      
   }
   	
   private cm.Resultobj getThirdSet(CMData dbobj, String stor_id,String prev_date ,String report_date,String to_date) throws SQLException {
   	Resultobj result =  new Resultobj();
      
      try {
         
         String prev_report_day = prev_date;
         String sql = "";
         
         /* begin */
         
         sql += " select   hh.model_code,hh.model_name,hh.model_type, ";
         sql += " gg.all_history_sum  A,";
         sql += " B,C,D,";
         sql += " aa.ONROAD_SUM_H E,";
         sql += " F,G,H";
         sql += " from (select model_code from store_sum ";
               if(stor_id!=null&&!stor_id.equals("0")){
               	 sql += " where stor_id = '" + stor_id + "'";
               }
               sql += " union ";
               sql += " select  model_code ";
               sql += " from retail_tran p1,retail_goods_detail p2 ";
               sql += " where ";
               sql += " p1.if_delete = 0  and " ;
               sql += " trunc(p1.RETAIL_TRAN_TIME,'dd') >= to_date('" + report_date + "','yyyy-mm-dd') and ";
               sql += " trunc(p1.RETAIL_TRAN_TIME,'dd') <= to_date('" + to_date + "','yyyy-mm-dd') and ";
               sql += " p1.retail_tran_sn = p2.retail_tran_sn ";
               if(stor_id!=null&&!stor_id.equals("0")){
               	  sql += "and  p1.stor_id  = '" + stor_id + "'";
               }
               sql += ") pp, ";
               
               sql += " ( ";
               
               sql += " select model_code,sum(dist_det_sum) ONROAD_SUM_H  ";
							 sql += "from distribute ca1,distribute_detail ca2   ";
							 sql += "where  ca1.if_delete = 0   ";
							 sql += "and  trunc(ca1.DIST_CONFIRM_DATE,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')  ";
							sql += "	and  trunc(ca1.DIST_CONFIRM_DATE,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')  ";
								sql += "and  ca1.dist_no = ca2.dist_no  and ca1.dist_road_flag=6   ";
								if(stor_id!=null&&!stor_id.equals("0"))
               			sql += "and ca1.stor_id = '"+stor_id + "' ";
								sql += " group by model_code ";
               sql += ") aa, ";
               
               sql += " (select model_code,sum(store_in_det_count) B ";
               sql += " from store_in_rec b1,store_in_detail b2 ";
               sql += " where ";
               sql += " b1.if_delete = 0  and ";
               sql += " trunc(b1.STOR_REC_TIME,'dd') >= to_date('" + report_date + "','yyyy-mm-dd') and ";
               sql += " trunc(b1.STOR_REC_TIME,'dd') <= to_date('" + to_date + "','yyyy-mm-dd') and ";
               sql += " b1.stor_rec_no = b2.stor_rec_no ";
               if(stor_id!=null&&!stor_id.equals("0"))
               		sql += "  and b1.stor_id = '" + stor_id + "'"; 
               
               sql += " group by b2.model_code) bb, ";
               sql += " (select model_code,sum(dist_det_sum) C " ;
               sql += " from distribute c1,distribute_detail c2 ";
               sql += " where ";
               sql += " c1.if_delete = 0  and ";
               sql += " trunc(c1.DIST_CONFIRM_DATE,'dd') >= to_date('" + report_date + "','yyyy-mm-dd') and ";
               sql += " trunc(c1.DIST_CONFIRM_DATE,'dd') <= to_date('" + to_date + "','yyyy-mm-dd') and ";
               sql += " c1.dist_no = c2.dist_no ";
               
               sql += " and c1.dist_road_flag=0 ";
               
               if(stor_id!=null&&!stor_id.equals("0"))
               		sql += " and c1.sto_stor_id = '" + stor_id + "'"; 
               
               sql += " group by model_code) cc, ";
               
               
               sql += " (select model_code,sum(dist_det_sum) D ";
               sql += " from distribute d1,distribute_detail d2 " ;
               sql += " where ";
               sql += " d1.if_delete = 0  and ";
               sql += " d1.dist_road_flag = 0 and ";
               sql += " trunc(d1.DIST_CONFIRM_DATE,'dd') >= to_date('" + report_date + "','yyyy-mm-dd') and ";
               sql += " trunc(d1.DIST_CONFIRM_DATE,'dd') <= to_date('" + to_date + "','yyyy-mm-dd') and ";
               sql += " d1.dist_no = d2.dist_no ";
               
               sql += " and d1.dist_road_flag=0 ";
               
               if(stor_id!=null&&!stor_id.equals("0"))
               		sql += " and d1.stor_id = '" + stor_id + "'"; 
               
               sql += " group by model_code) dd, ";
               
               
               
               sql += " (select model_code,sum(retail_goods_det_sum) F,";
                        sql += " sum(abs(retail_goods_det_sum)*retail_goods_det_money) G ";
               sql += " from   retail_tran e1,retail_goods_detail e2 ";
               sql += " where ";
               sql += " trunc(e1.RETAIL_TRAN_TIME,'dd') >= to_date('" + report_date + "','yyyy-mm-dd') and ";
               sql += " trunc(e1.RETAIL_TRAN_TIME,'dd') <= to_date('" + to_date + "','yyyy-mm-dd') and ";
               sql += " e1.retail_tran_sn = e2.retail_tran_sn ";
               if(stor_id!=null&&!stor_id.equals("0"))
               		sql += "and e1.stor_id  = '" + stor_id + "'";
               	
               sql += " group by model_code) ee,  ";
               sql += " (select model_code,sum(return_goods_count) H ";
               sql += " from store_return f1,store_return_det f2 ";
               sql += " where ";
               sql += " f1.if_delete = 0  and ";
               sql += " trunc(f1.RETURN_DATE,'dd') >= to_date('" + report_date + "','yyyy-mm-dd') and  ";
               sql += " trunc(f1.RETURN_DATE,'dd') <= to_date('" + to_date + "','yyyy-mm-dd') and  ";
               sql += " f1.return_sn = f2.return_sn ";
               if(stor_id!=null&&!stor_id.equals("0"))
               		sql += " and f1.stor_id = '" + stor_id + "'";
               		
               sql += " group by model_code) ff, ";
               
               sql += " (select model_code,sum((NVL(store_sum_h,0)+NVL(ONROAD_SUM_H,0))) all_history_sum ";
               sql += " from store_sum_history ";
               sql += " where ";
               sql += " trunc(STORE_SUM_DATE,'dd') = to_date('" + prev_report_day + "','yyyy-mm-dd')";
               if(stor_id!=null&&!stor_id.equals("0"))
               	sql += " and stor_id = '" + stor_id + "'";
               sql += " group by model_code ";
               sql += ") gg, ";
               sql += " model hh ";
         		
         		sql += " where pp.model_code = aa.model_code(+) and ";
               sql += " pp.model_code = bb.model_code(+) and " ;
               sql += " pp.model_code = cc.model_code(+) and ";
               sql += " pp.model_code = dd.model_code(+) and ";
               sql += " pp.model_code = ee.model_code(+) and ";
               sql += " pp.model_code = ff.model_code(+) and ";
               sql += " pp.model_code = gg.model_code(+) and ";
               sql += " pp.model_code = hh.model_code(+)  ";
                              
               // add only for 03 or 04
               //sql += " and (hh.model_type='03' or hh.model_type='04')";
         		sql += " order by hh.model_type,hh.model_code ";
        
  
  
         
         
         
         /* end of sql **/
         
         super.CM_Log(sql);
         
         ResultSet res = dbobj.DBSelect(sql);
         System.out.println(dbobj.getDBError());
         result = comfunc.convertRes(res);
         result.setStatus(0);
         res.close();
         res = null;
      } catch (Exception e) {
         e.printStackTrace();
         result.setStatus(-1);
         throw new SQLException (e.getMessage());
      } 
      return result;
	}

	private cm.Resultobj getSecondSet(CMData dbobj,String stor_id,String prev_date ,String report_date,String to_date) throws SQLException {
		Resultobj result =  new Resultobj();
      
      try {
         
         String prev_report_day = prev_date;
         String sql = "";
         
         /* begin */
         
       sql += " select   	";
		sql += " hh.model_code,";
		sql += " hh.model_name,";
		sql += " hh.model_type,  ";
		sql += " '10'  A," ; //temp
		sql += " B,C,D,";
		sql += " aa.ONROAD_SUM_H E,";
		sql += " F,G,H,pp.v_code ";

sql += " from  ";
	sql += " ( ";
		 
		sql += " select (a.model_code ||'-'|| b.supply_id) v_code ";
		sql += " from store_sum a, v_all_supply b,stock_sum_second c ,model d ";
		sql += " where a.stor_id = c.stor_id ";
			sql += " and b.code = c.store_batch_code  ";
			sql += " and a.model_code = d.model_code  ";
			sql += " and d.model_type = '02'  ";
			sql += " and a.stor_id = '" + stor_id + "'  ";
		sql += " union ";
		sql += " select  (p2.model_code  ||'-'|| p3.supply_id) v_code ";
		sql += " from retail_tran p1,retail_goods_detail p2 ,v_all_supply p3,model p4 ";
		sql += " where  p1.if_delete = 0   ";
		 sql += " and  trunc(p1.RETAIL_TRAN_TIME,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')  ";
		 sql += " and  trunc(p1.RETAIL_TRAN_TIME,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')  ";
		sql += " and  p1.retail_tran_sn = p2.retail_tran_sn  ";
		sql += " and  p3.code = p2.STORE_BATCH_CODE  ";
		sql += " and  p2.model_code = p4.model_code  ";
		sql += " and p4.model_type = '02' ";
		sql += " and  p1.stor_id  = '" + stor_id + "' ";
   sql += " ) pp,   ";
   // 在途数
	sql += " (   ";
		sql += " select (ca2.model_code||'-'|| ca4.supply_id) v_code,sum(dist_det_sum) ONROAD_SUM_H   ";
		sql += " from distribute ca1,distribute_detail ca2 ,model ca3,v_all_supply ca4 ";
		sql += " where  ca1.if_delete = 0    ";
		sql += " and  trunc(ca1.DIST_DATE,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')  	 ";
		sql += " and  trunc(ca1.DIST_DATE,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')   ";
		sql += " and  ca1.dist_no = ca2.dist_no   ";
		sql += " and ca1.dist_road_flag=6    ";
		sql += " and ca3.model_code = ca2.model_code  ";
		sql += " and ca3.model_code = ca4.model_code  ";
		sql += " and ca4.code = ca2.store_batch_code ";
		sql += " and ca3.model_type = '02' ";
		sql += " and ca1.stor_id = '" + stor_id + "'   ";
		sql += " group by (ca2.model_code||'-'|| ca4.supply_id) ";
	sql += " ) aa,   ";
   // 入库
	sql += " ( ";
		sql += " select (b2.model_code||'-'||b4.supply_id) v_code,sum(store_in_det_count) B   ";
		sql += " from store_in_rec b1,store_in_detail b2,v_all_supply b4   ";
		sql += " where  b1.if_delete = 0   ";
		sql += " and  trunc(b1.STOR_REC_TIME,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')  ";
		sql += " and  trunc(b1.STOR_REC_TIME,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')  ";
		sql += " and  b1.stor_rec_no = b2.stor_rec_no    ";
		sql += " and  b4.code = b2.store_batch_code        ";
		sql += " and b1.stor_id = '" + stor_id + "'  ";
		sql += " group by (b2.model_code||'-'||b4.supply_id) ";
	sql += " ) bb,   ";
	// 调入
	sql += " ( ";
		sql += " select (c2.model_code||'-'||c4.supply_id) v_code,sum(c2.DIST_DET_SUM) C  ";
		sql += " from distribute c1,distribute_detail c2,v_all_supply c4,model c5 ";
		sql += " where  c1.if_delete = 0   ";
		sql += " and  trunc(c1.DIST_CONFIRM_DATE,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')  ";
		sql += " and  trunc(c1.DIST_CONFIRM_DATE,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')  ";
		sql += " and  c1.dist_no = c2.dist_no ";  
		sql += " and c1.dist_road_flag=0   ";
		sql += " and c4.code = c2.store_batch_code ";
		sql += " and c4.model_code = c2.model_code ";
		sql += " and c2.model_code = c5.model_code  ";
		sql += " and c5.model_type = '02' ";
		sql += " and c1.sto_stor_id = '" + stor_id + "'  ";
		sql += " group by (c2.model_code||'-'||c4.supply_id) ";
	sql += " ) cc,   ";
   // 调出
	sql += " (		 ";
		sql += " select (c2.model_code||'-'||c4.supply_id) v_code,sum(c2.DIST_DET_SUM) D  ";
		sql += " from distribute c1,distribute_detail c2,v_all_supply c4,model c5 ";
		sql += " where  c1.if_delete = 0   ";
		sql += " and  trunc(c1.DIST_CONFIRM_DATE,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')  ";
		sql += " and  trunc(c1.DIST_CONFIRM_DATE,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')  ";
		sql += " and  c1.dist_no = c2.dist_no   ";
		sql += " and c1.dist_road_flag=0   ";
		sql += " and c4.code = c2.store_batch_code ";
		sql += " and c4.model_code = c2.model_code ";
		sql += " and c2.model_code = c5.model_code  ";
		sql += " and c5.model_type = '02' ";
		sql += " and c1.stor_id  = '" + stor_id + "'  ";
		sql += " group by (c2.model_code||'-'||c4.supply_id) ";
	sql += " ) dd,   ";
	// 销售
	sql += " ( ";
		sql += " select (e2.model_code||'-'||e4.supply_id) v_code,sum(retail_goods_det_sum) F, sum(abs(retail_goods_det_sum)*retail_goods_det_money) G   ";
		sql += " from   retail_tran e1,retail_goods_detail e2 ,model e3,v_all_supply e4 ";
		sql += " where  trunc(e1.RETAIL_TRAN_TIME,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')  ";
		sql += " and  trunc(e1.RETAIL_TRAN_TIME,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')  ";
		sql += " and  e1.retail_tran_sn = e2.retail_tran_sn  ";
		sql += " and  e3.model_code  = e2.model_code ";
		sql += " and e2.model_code = e4.model_code ";
		sql += " and e4.code = e2.store_batch_code  ";
		sql += " and e3.model_type='02' ";
		sql += " and e1.stor_id  = '" + stor_id + "'  ";
		sql += " group by (e2.model_code||'-'||e4.supply_id) ";
	sql += " ) ee,   ";
	// 退厂 
sql += " 	( ";
		sql += " select (f2.model_code||'-'||f4.supply_id) v_code ,sum(return_goods_count) H   ";
		sql += " from store_return f1,store_return_det f2,model f3,v_all_supply f4 ";
		sql += " where  f1.if_delete = 0   ";
		sql += " and  trunc(f1.RETURN_DATE,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')  ";
		sql += " and   trunc(f1.RETURN_DATE,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')  ";
		sql += " and   f1.return_sn = f2.return_sn   ";
		sql += " and f2.model_code = f3.model_code ";
		sql += " and f3.model_type='02' ";
		sql += " and f3.model_code = f4.model_code ";
		sql += " and f4.code = f2.store_batch_code ";
		sql += " and f1.stor_id = '" + stor_id + "'  ";
		sql += " group by (f2.model_code||'-'||f4.supply_id) ";
	sql += " ) ff,   ";
	sql += " model hh   ";
	sql += " where pp.v_code = aa.v_code(+)  ";
	sql += " and  pp.v_code= bb.v_code(+)  ";
	sql += " and  pp.v_code = cc.v_code(+)  ";
	sql += " and  pp.v_code = dd.v_code(+)  ";
	sql += " and  pp.v_code  = ee.v_code(+)  ";
	sql += " and  pp.v_code = ff.v_code(+)  ";
	//and  pp.v_code = gg.v_code(+) 
	sql += " and  substr(pp.v_code,0,15) = hh.model_code(+)    ";

	sql += " order by hh.model_type,hh.model_code ";

         
         /* end of sql **/
         
         super.CM_Log(sql);
         
         ResultSet res = dbobj.DBSelect(sql);
         System.out.println(dbobj.getDBError());
         result = comfunc.convertRes(res);
         result.setStatus(0);
         res.close();
         res = null;
      } catch (Exception e) {
         e.printStackTrace();
         result.setStatus(-1);
         throw new SQLException (e.getMessage());
      } 
      return result;
	}
	
	private cm.Resultobj getFirstSet(CMData dbobj,String stor_id,String prev_date ,String report_date,String to_date)
		throws SQLException 
	{
		Resultobj result =  new Resultobj();
      
      try {
         
         String prev_report_day = prev_date;
         String sql = "";
         
         /* begin */
         
   		 sql += " select   	 ";
		sql += " hh.model_code, ";
		sql += " hh.model_name, ";
		sql += " hh.model_type,   ";
		sql += " '10' A," ; //temp
		sql += " B,C,D,  ";
		sql += " aa.ONROAD_SUM_H E,  ";
		sql += " F,G,H,pp.v_code  ";
sql += " from  ";
	sql += " ( ";
		
		sql += " select (a.model_code ||'-'|| b.supply_id)as v_code ";
		sql += " from store_sum a, v_all_supply b,goods_first c ,model d ";
		sql += " where  ";
			sql += " a.stor_id = c.stor_id ";
			sql += " and a.model_code = c.model_code ";
			sql += " and b.model_code = c.model_code ";
			sql += " and b.code = c.goods_sn  ";
			sql += " and a.model_code = d.model_code  ";
			sql += " and d.model_type = '01'  ";
			sql += " and a.stor_id = '" + stor_id + "'  ";
			//sql += " order by b.supply_id ";
		sql += " union ";
		sql += " select  (p2.model_code  ||'-'|| p3.supply_id) v_code ";
		sql += " from retail_tran p1,retail_goods_detail p2 ,v_all_supply p3,model p4 ";
		sql += " where  p1.if_delete = 0   ";
		 sql += " and  trunc(p1.RETAIL_TRAN_TIME,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')  ";
		 sql += " and  trunc(p1.RETAIL_TRAN_TIME,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')  ";
		sql += " and  p1.retail_tran_sn = p2.retail_tran_sn  ";
		sql += " and  p3.code = p2.goods_sn  ";
		sql += " and  p2.model_code = p4.model_code  ";
		sql += " and p4.model_type = '01' ";
		sql += " and  p1.stor_id  = '" + stor_id + "' ";
		//sql += " order by p3.supply_id ";
   sql += " ) pp,   ";
   // 在途数
	sql += " (   ";
		sql += " select (ca2.model_code||'-'|| ca4.supply_id) v_code,sum(dist_det_sum) ONROAD_SUM_H   ";
		sql += " from distribute ca1,distribute_detail ca2 ,model ca3,v_all_supply ca4,distribute_goods_det ca5 ";
		sql += " where  ca1.if_delete = 0    ";
		sql += " and  trunc(ca1.DIST_DATE,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')  	 ";
		sql += " and  trunc(ca1.DIST_DATE,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')   ";
		sql += " and  ca1.dist_no = ca2.dist_no   ";
		sql += " and ca1.dist_no = ca5.dist_no  ";
		sql += " and ca1.dist_road_flag=6    ";
		sql += " and ca3.model_code = ca2.model_code  ";
		sql += " and ca4.code = ca5.goods_sn ";
		sql += " and ca3.model_type = '01' ";
		sql += " and ca1.stor_id = '" + stor_id + "'   ";
		sql += " group by (ca2.model_code||'-'|| ca4.supply_id) ";
	sql += " ) aa,   ";
   // 入库
	sql += " ( ";
		sql += " select (b2.model_code||'-'||b4.supply_id) v_code,sum(store_in_det_count) B  "; 
		sql += " from store_in_rec b1,store_in_detail b2,goods_first b3,v_all_supply b4   ";
		sql += " where  b1.if_delete = 0   ";
		sql += " and  trunc(b1.STOR_REC_TIME,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')  ";
		sql += " and  trunc(b1.STOR_REC_TIME,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')  ";
		sql += " and  b1.stor_rec_no = b2.stor_rec_no    ";
		sql += " and  b1.stor_rec_no = b3.stor_rec_no  ";
		sql += " and  b4.code = b3.goods_sn  ";
		sql += " and b1.stor_id = '" + stor_id + "'  ";
		sql += " group by (b2.model_code||'-'||b4.supply_id) ";
	sql += " ) bb,   ";
	// 调入
	sql += " ( ";
		sql += " select (c2.model_code||'-'||c4.supply_id) v_code,count(c3.goods_sn) C  ";
		sql += " from distribute c1,distribute_detail c2,distribute_goods_det c3,v_all_supply c4,model c5 ";
		sql += " where  c1.if_delete = 0   ";
		sql += " and  trunc(c1.DIST_CONFIRM_DATE,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')  ";
		sql += " and  trunc(c1.DIST_CONFIRM_DATE,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')  ";
		sql += " and  c1.dist_no = c2.dist_no   ";
		sql += " and c1.dist_road_flag=0   ";
		sql += " and c3.dist_no = c1.dist_no  ";
		sql += " and c4.code = c3.goods_sn  ";
		sql += " and c4.model_code = c2.model_code ";
		sql += " and c2.model_code = c5.model_code  ";
		sql += " and c5.model_type = '01' ";
		sql += " and c1.sto_stor_id = '" + stor_id + "'  ";
		sql += " group by (c2.model_code||'-'||c4.supply_id) ";
	sql += " ) cc,   ";
   // 调出
	sql += " (		 ";
		sql += " select (c2.model_code||'-'||c4.supply_id) v_code,count(c3.goods_sn) D  ";
		sql += " from distribute c1,distribute_detail c2,distribute_goods_det c3,v_all_supply c4,model c5 ";
		sql += " where  c1.if_delete = 0   ";
		sql += " and  trunc(c1.DIST_CONFIRM_DATE,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')  ";
		sql += " and  trunc(c1.DIST_CONFIRM_DATE,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')  ";
		sql += " and  c1.dist_no = c2.dist_no ";  
		sql += " and c1.dist_road_flag=0   ";
		sql += " and c3.dist_no = c1.dist_no  ";
		sql += " and c4.code = c3.goods_sn  ";
		sql += " and c4.model_code = c2.model_code ";
		sql += " and c2.model_code = c5.model_code  ";
		sql += " and c5.model_type = '01' ";
		sql += " and c1.stor_id  = '" + stor_id + "'  ";
		sql += " group by (c2.model_code||'-'||c4.supply_id) ";
	sql += " ) dd,   ";
	// 销售
	sql += " ( ";
		sql += " select (e2.model_code||'-'||e4.supply_id) v_code,sum(retail_goods_det_sum) F, sum(abs(retail_goods_det_sum)*retail_goods_det_money) G   ";
		sql += " from   retail_tran e1,retail_goods_detail e2 ,model e3,v_all_supply e4 ";
		sql += " where  trunc(e1.RETAIL_TRAN_TIME,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')  ";
		sql += " and  trunc(e1.RETAIL_TRAN_TIME,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')  ";
		sql += " and  e1.retail_tran_sn = e2.retail_tran_sn  ";
		sql += " and  e3.model_code  = e2.model_code ";
		sql += " and e2.model_code = e4.model_code ";
		sql += " and e4.code = e2.goods_sn  ";
		sql += " and e1.stor_id  = '" + stor_id + "'  ";
		sql += " group by (e2.model_code||'-'||e4.supply_id) ";
	sql += " ) ee,   ";
	// 退厂 
	sql += " ( ";
		sql += " select (f2.model_code||'-'||f4.supply_id) v_code ,sum(return_goods_count) H   ";
		sql += " from store_return f1,store_return_det f2,model f3,v_all_supply f4 ";
		sql += " where  f1.if_delete = 0   ";
		sql += " and  trunc(f1.RETURN_DATE,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')  ";
		sql += " and   trunc(f1.RETURN_DATE,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')  ";
		sql += " and   f1.return_sn = f2.return_sn   ";
		sql += " and f2.model_code = f3.model_code ";
		sql += " and f3.model_type='01' ";
		sql += " and f3.model_code = f4.model_code ";
		sql += " and f4.code = f2.goods_sn ";
		sql += " and f1.stor_id = '" + stor_id + "'  ";
		sql += " group by (f2.model_code||'-'||f4.supply_id) ";
	sql += " ) ff,   ";
	//历史库存
		//	(
		//		//select model_code,(NVL(a.store_sum_h,0)+NVL(a.ONROAD_SUM_H,0)) all_history_sum  
		//		select (a.model_code||'-'||d.supply_id) v_code,count(b.goods_sn) all_history_sum  
		//		from store_sum_history a, goods_first b,model c,v_all_supply d
		//		where  trunc(STORE_SUM_DATE,'dd') = to_date('2001-07-09','yyyy-mm-dd') 
		//		and a.model_code = b.model_code
		//		and a.model_code = c.model_code 
		//		and a.model_code = d.model_code
		//		and (b.goods_status = '0' or b.goods_sn = '6')
		//		and c.model_type='01'
		//		and d.code = b.goods_sn 
		//		and a.stor_id = '" + stor_id + "'
		//		group by (a.model_code||'-'||d.supply_id)
		//	) gg,  

	sql += " model hh   ";
	sql += " where pp.v_code = aa.v_code(+)  ";
	sql += " and  pp.v_code= bb.v_code(+)  ";
	sql += " and  pp.v_code = cc.v_code(+)  ";
	sql += " and  pp.v_code = dd.v_code(+)  ";
	sql += " and  pp.v_code  = ee.v_code(+)  ";
	sql += " and  pp.v_code = ff.v_code(+)  ";
	//and  pp.v_code = gg.v_code(+)  ";
	sql += " and  substr(pp.v_code,0,15) = hh.model_code(+)    ";

	sql += " order by hh.model_type,hh.model_code ";

  
  
         
         
         
         /* end of sql **/
         
         super.CM_Log(sql);
         
         ResultSet res = dbobj.DBSelect(sql);
         System.out.println(dbobj.getDBError());
         result = comfunc.convertRes(res);
         result.setStatus(0);
         res.close();
         res = null;
      } catch (Exception e) {
         e.printStackTrace();
         result.setStatus(-1);
         throw new SQLException (e.getMessage());
      } 
      return result;
   }
   
   public Hashtable makeReport08(String stor_id,String report_date,String to_date){
   	Hashtable h_return = new Hashtable();
      Vector returnValue = new Vector();
      CMData dbobj = new CMData();
      
      try {
         
         java.text.SimpleDateFormat dateform = new java.text.SimpleDateFormat("yyyy-MM-dd");
		     java.util.Date yesterday= dateform.parse(report_date);
         java.util.Calendar calend = java.util.Calendar.getInstance();
         
         calend.setTime(yesterday);
         calend.add(calend.DATE, -1);
         yesterday = calend.getTime();
         //java.text.SimpleDateFormat date_formater = new java.text.SimpleDateFormat("yyyy-MM-dd");
         
         String prev_report_day = dateform.format(yesterday);
      	   
         super.CM_Log(prev_report_day);
         dbobj.DBConnect();
         
         //Resultobj result1 = getFirstSet(dbobj,stor_id,prev_report_day ,report_date,to_date);
         //returnValue.addElement(result1);
         
        // Resultobj result2 = getSecondSet(dbobj,stor_id,prev_report_day ,report_date,to_date);
         //returnValue.addElement(result2);
         
         Resultobj result3 = getThirdSet(dbobj,stor_id,prev_report_day,report_date,to_date);
         returnValue.addElement(result3);
         h_return = this.craeteRpt(returnValue,dbobj);
      } catch (Exception e) {
         e.printStackTrace();
      } finally {
         dbobj.DBClose();
      }
      return h_return;
      
      
   }
   
   
   
   public Hashtable getAllInfo(String stor_id,String report_date,String to_date)
   
   {
      Hashtable result = new Hashtable();
      CMData dbobj = new CMData();
      try {
         dbobj.DBConnect();
         String sql = " select count(*) as Count from retail_tran ";
         sql += " where ";
         sql += " trunc(RETAIL_TRAN_TIME,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')";
         sql += " and trunc(RETAIL_TRAN_TIME,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')";
         if(stor_id!=null&&!stor_id.equals("0"))
	         sql += " and stor_id ='" + stor_id + "'";
         
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         if(res.next()){
            int count = res.getInt("Count");
            
            result.put("RETAIL_TRAN_COUNT","" + count + "");
            double cash = getPayAmount(stor_id,report_date,to_date,"C  ",dbobj);
            result.put("CASH",""+cash + "");
            double check = getPayAmount(stor_id,report_date,to_date,"Q  ",dbobj);
            result.put("CHECK",""+check+ "");
            double card = getPayAmount(stor_id,report_date,to_date,"X  ",dbobj);
            result.put("CARD",""+card + "");
         }
      } catch (Exception e) {
         e.printStackTrace();
 
      } finally {
         dbobj.DBClose();
      }
      return result;
         
   }
   
   private double getPayAmount(String stor_id,String report_date,String to_date,String pay_id,CMData dbobj)
   {
      double count  = 0.00;
      try {
         String sql = " select sum(a.RETAIL_PAY_AMOUNT)as Qty ";
         sql += " from retail_tran_pay a,retail_tran b ";
         sql += " where ";
         sql += " trunc(b.RETAIL_TRAN_TIME,'dd') >= to_date('" + report_date + "','yyyy-mm-dd')";
         sql += " and trunc(b.RETAIL_TRAN_TIME,'dd') <= to_date('" + to_date + "','yyyy-mm-dd')";
         sql += " and a.retail_tran_sn = b.retail_tran_sn ";
         sql += " and a.pay_type_id = '" + pay_id + "'";
         sql += " and b.if_delete = 0 ";
         if(stor_id!=null&&!stor_id.equals("0"))
         sql += " and b.stor_id ='" + stor_id + "'";
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         if(res.next()){
            count = res.getDouble("Qty");
         }
         res.close();
      } catch (Exception e) {
         e.printStackTrace();
         
      } finally {
      }
      return count;
         
   }
   
   public Hashtable craeteRpt(Vector in_data,CMData dbobj){
   	Hashtable v_return = new Hashtable();
   	int v_size = in_data.size();
   	
   	String report_type = "00";
   	String model_big_type = "00";
				
		int a_count_sum = 0;
		int b_count_sum = 0;
		int c_count_sum = 0;
		int d_count_sum = 0;
		int e_count_sum = 0;
		int f_count_sum = 0;
		float g_count_sum = 0;
		int h_count_sum = 0;
		int i_count_sum = 0;
		
		int a_caltog_sum = 0;
		int b_caltog_sum = 0;
		int c_caltog_sum = 0;
		int d_caltog_sum = 0;
		int e_caltog_sum = 0;
		int f_caltog_sum = 0;
		float g_caltog_sum = 0;
		int h_caltog_sum = 0;
		int i_caltog_sum = 0;
		
		int all_row_count = 0;
		
		
      try {
	   
	   	for(int i=0;i<v_size;i++){
	   		cm.Resultobj result = (cm.Resultobj)in_data.get(i);
	   		int row_count = 0;
	   		if(result.getStatus()==CM_OK){
	   			row_count = result.getRows()-1;
	   		}
	   		for(int k = 1;k<=row_count;k++){
	   			
	   			Vector a_row = new Vector();
	   			String new_report_type = result.getCell("model_type",k);
					if(new_report_type == null) new_report_type = "00";
					String model_code = result.getCell("model_code",k);
					if(k==1)
						model_big_type = this.getModeDesc(model_code,dbobj);
					String new_model_big_type = getModeDesc(model_code,dbobj);
					
										
					/*if(!report_type.equals(new_report_type)){
						String class_title = "";
						if(new_report_type.equals("01")){
							class_title = "一类（如：手机，SIM卡）";
						}else if(new_report_type.equals("02")){
							class_title = "二类（如：手机电池）";
						}else if(new_report_type.equals("03")){
							class_title = "三类（如：充电器及其他配件）";
						}else if(new_report_type.equals("04")){
							class_title = "四类（如：服务费用）";
						}
						a_row.add(class_title);
						a_row.add("&nbsp;");
						a_row.add("&nbsp;");
						a_row.add("&nbsp;");
						a_row.add("&nbsp;");
						a_row.add("&nbsp;");
						a_row.add("&nbsp;");
						a_row.add("&nbsp;");
						a_row.add("&nbsp;");
						a_row.add("&nbsp;");
						a_row.add("&nbsp;");
						a_row.add("&nbsp;");
						a_row.add("&nbsp;");
						
						v_return.put(new Integer(all_row_count++),a_row);
					}*/
					
					if(!model_big_type.equals(new_model_big_type)){
						a_row = new Vector();
				   	a_row.add(model_big_type + "  小计：");
				   	a_row.add("&nbsp;");
				   	a_row.add(a_caltog_sum+"");
				   	a_row.add(b_caltog_sum+"");
				   	a_row.add(c_caltog_sum+"");
				   	a_row.add(d_caltog_sum+"");
				   	a_row.add(e_caltog_sum+"");
				   	a_row.add(f_caltog_sum+"");
				   	a_row.add(g_caltog_sum+"");
				   	a_row.add(h_caltog_sum+"");
				   	a_row.add(i_caltog_sum+"");
				   	a_row.add("&nbsp;");
				   	v_return.put(new Integer(all_row_count++),a_row);
				   	a_caltog_sum = 0;
						b_caltog_sum = 0;
						c_caltog_sum = 0;
						d_caltog_sum = 0;
						e_caltog_sum = 0;
						f_caltog_sum = 0;
						g_caltog_sum = 0;
						h_caltog_sum = 0;
						i_caltog_sum = 0;
					}

					report_type = new_report_type;
					model_big_type = new_model_big_type;
					
					String product_name = result.getCell("model_name",k);
					
					
					
					String a = result.getCell("A",k);
					if(a==null) a = "0";
					
					String b = result.getCell("B",k);
					if(b==null) b = "0";
					
					String c = result.getCell("C",k);
					if(c==null) c = "0";
					
					String d = result.getCell("D",k);
					if(d==null) d = "0";
					
					String e = result.getCell("E",k);
					if(e==null) e = "0";
					
					String f = result.getCell("F",k);
					if(f==null) f = "0";
					
					String g = result.getCell("G",k);
					if(g==null) g = "0.00";
					
					String h = result.getCell("H",k);
					if(h==null) h = "0";
					int a_count = Integer.parseInt(a);
					
					int b_count = Integer.parseInt(b);
					int c_count = Integer.parseInt(c);
					int d_count = Integer.parseInt(d);
					int e_count = Integer.parseInt(e);
					int f_count = Integer.parseInt(f);
					float g_count = Float.parseFloat(g);
					int h_count = Integer.parseInt(h);
					int i_count  = (a_count + b_count + c_count + h_count ) - (d_count + e_count+f_count );
					if(report_type.equals("04")){
						
						i_count = 0;
					}else{
						a_count_sum += a_count;
						b_count_sum += b_count;
						c_count_sum += c_count;
						d_count_sum += d_count;
						e_count_sum += e_count;
						f_count_sum += f_count;
						h_count_sum += h_count;
						
						a_caltog_sum += a_count;
						b_caltog_sum += b_count;
						c_caltog_sum += c_count;
						d_caltog_sum += d_count;
						e_caltog_sum += e_count;
						f_caltog_sum += f_count;
						h_caltog_sum += h_count;
						
					}
					g_count_sum += g_count;
					i_count_sum += i_count;
					
					g_caltog_sum += g_count;
					i_caltog_sum += i_count;
					
					a_row = new Vector();
					a_row.add("&nbsp;");
					a_row.add(product_name);
					a_row.add(a_count+"");
					a_row.add(b_count+"");
					a_row.add(c_count+"");
					a_row.add(d_count+"");
					a_row.add(e_count+"");
					a_row.add(f_count+"");
					a_row.add(g_count+"");
					a_row.add(h_count+"");					
					a_row.add(i_count+"");					
					a_row.add("&nbsp;");
					v_return.put(new Integer(all_row_count++),a_row);
				}
				
				
	   	}
	   	Vector a_row = new Vector();
	   	a_row.add(model_big_type + "  小计：");
	   	a_row.add("&nbsp;");
	   	a_row.add(a_caltog_sum+"");
	   	a_row.add(b_caltog_sum+"");
	   	a_row.add(c_caltog_sum+"");
	   	a_row.add(d_caltog_sum+"");
	   	a_row.add(e_caltog_sum+"");
	   	a_row.add(f_caltog_sum+"");
	   	a_row.add(g_caltog_sum+"");
	   	a_row.add(h_caltog_sum+"");
	   	a_row.add(i_caltog_sum+"");
	   	a_row.add("&nbsp;");
	   	v_return.put(new Integer(all_row_count++),a_row);
	   	
	   	a_row = new Vector();
	   	a_row.add("合计：");
	   	a_row.add("&nbsp;");
	   	a_row.add(a_count_sum+"");
	   	a_row.add(b_count_sum+"");
	   	a_row.add(c_count_sum+"");
	   	a_row.add(d_count_sum+"");
	   	a_row.add(e_count_sum+"");
	   	a_row.add(f_count_sum+"");
	   	a_row.add(g_count_sum+"");
	   	a_row.add(h_count_sum+"");
	   	a_row.add(i_count_sum+"");
	   	a_row.add("&nbsp;");
	   	v_return.put(new Integer(all_row_count++),a_row);
          
	   }catch(Exception e) {
	   	e.printStackTrace();
		}finally {
		
		}
		return v_return;
   }
   private String getModeDesc(String model_code,CMData data){
   		String sql = " select a.MODEL_CODE_BIG_DESC    from model_code_desc a,model b";
   		sql += "  where a.model_code_big = b.model_big ";
   		sql += " and b.model_code = " + CM_setSQLString(model_code) ;
   		try {
   			System.out.println("SQL_sql : " + sql);
   			ResultSet res = data.DBSelect(sql);
   		if(res.next()){
   			return res.getString(1);
   			
   		}else {
   			return "";
   		}
   	}catch(Exception e) {
   		e.printStackTrace();
   		return "";
   	}
   }
   
}