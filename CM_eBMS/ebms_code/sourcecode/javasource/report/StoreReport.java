/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.report;

import java.sql.*;
import java.util.*;

import cm.*;

public class StoreReport extends CMObj{
   ComFunc comFunc ;
   public StoreReport(){
      comFunc = new cm.ComFunc();      
   }
   public cm.Resultobj qryGoodsFour(String model_name){
   	
      Resultobj result = new Resultobj();
      CMData dbobj = new CMData();
      try {
         dbobj.DBConnect() ;
            
         String sql = " select ";
         sql += " model_name,model_code";
         sql += " from model" ;
         sql += " where model_type='04'" ;
         
         if(model_name!=null&&!model_name.equals("")){
         	sql += " and model_name like '%" + model_name.trim() + "%' ";
         	
         }
         sql += " order by model_code ";
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         result = comFunc.convertRes(res);
         res.close();
         result.setStatus(0);
         
      } catch(Exception e) {
         result.setStatus(-1);
         
      }finally {
         dbobj.DBClose();
      }
      return result;
   }
   
   public cm.Resultobj qryGoodsFirst(String store_id){
      Resultobj result = new Resultobj();
      CMData dbobj = new CMData();
      try {
         dbobj.DBConnect() ;
            
         String sql = " select ";
         sql += " a.model_name,b.model_code,b.STORE_SUM";
         sql += " from model a,store_sum b" ;
         sql += " where a.model_code = b.model_code " ;
         sql += " and a.model_type='01'";
         sql += " and b.STORE_SUM >0 ";
         if(!comFunc.isNull(store_id)){
            sql += " and b.stor_id = '" + store_id + "'";
            
         }
         sql += " order by a.model_code ";
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         result = comFunc.convertRes(res);
         res.close();
         result.setStatus(0);
         
      } catch(Exception e) {
         result.setStatus(-1);
         
      }finally {
         dbobj.DBClose();
      }
      return result;
  }
  
  
  public cm.Resultobj qryGoodsSecond(String store_id){
      Resultobj result = new Resultobj();
      CMData dbobj = new CMData();
      try {
         dbobj.DBConnect() ;
            
         String sql = " select ";
         sql += "a.model_name,b.model_code,b.store_sum";
         sql += " from model a,STORE_SUM b" ;
         sql += " where  b.model_code = a.model_code";
         sql += " and a.model_type= '02' ";
         if(!comFunc.isNull(store_id)){
            sql += " and b.stor_id = '" + store_id + "'";
         }
         sql += " order by a.model_code ";
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         result = comFunc.convertRes(res);
         res.close();
         result.setStatus(0);
         
      } catch(Exception e) {
         result.setStatus(-1);
         
      }finally {
         dbobj.DBClose();
      }
      return result;
  }
  
  public cm.Resultobj qryGoodsSecondDetail(String store_id,String model_code){
      Resultobj result = new Resultobj();
      CMData dbobj = new CMData();
      try {
         dbobj.DBConnect() ;
            
         String sql = " select b.model_code mcode,c.model_name,";
         sql+= " a.store_batch_code bcode,a.batch_sum summary" ;
         
         sql += " from stock_sum_second a,store_in_detail b,model c ";
         
         sql += " where a.store_batch_code = b.store_batch_code" ;
         sql += " and b.model_code = c.model_code " ;
         sql += " and b.model_code = '" + model_code + "'";
         if(!comFunc.isNull(store_id)){
            sql += " and a.stor_id = '" + store_id + "'";
         }
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         result = comFunc.convertRes(res);
         res.close();
         result.setStatus(0);
         
      } catch(Exception e) {
         result.setStatus(-1);
         
      }finally {
         dbobj.DBClose();
      }
      return result;
  }
  
  public cm.Resultobj qryGoodsThree(String store_id){
      Resultobj result = new Resultobj();
      CMData dbobj = new CMData();
      try {
         dbobj.DBConnect() ;
            
         String sql = " select ";
         sql += " a.store_sum,b.model_name,b.model_code";
         sql += " from STORE_SUM a,Model b" ;
         sql += " where a.model_code = b.model_code" ;
         sql += " and b.model_type='03'";
         if(!comFunc.isNull(store_id)){
            sql += " and a.stor_id = '" + store_id + "'";
         }
         sql += " order by a.model_code ";
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         result = comFunc.convertRes(res);
         res.close();
         result.setStatus(0);
         
      } catch(Exception e) {
         result.setStatus(-1);
         
      }finally {
         dbobj.DBClose();
      }
      return result;
  }
  
  public Resultobj qryFirstDetail(String model_code,String store_id){
      CMData dbobj = new CMData();
      Resultobj result = new Resultobj();
      try {
         dbobj.DBConnect();
         String sql = " select " ;
         sql += " a.goods_sn,b.model_name";
         sql += " from goods_first a,model b";
         sql += " where a.model_code = b.model_code";
         sql += " and a.model_code = '" + model_code + "'";
         sql += " and a.stor_id = '" + store_id + "'";
         sql += " and a.goods_status = 0 ";
         ResultSet res = dbobj.DBSelect(sql);
         result = comFunc.convertRes(res);
         result.setStatus(0);
      }catch (Exception e){
         result.setStatus(-1);
      }finally {
         dbobj.DBClose();
      }
      return result;
  }
   
   
   
   
   public int[] qryAllStoreCount(String store_id){
      int returnValue[]= new int[3];
      CMData dbobj = new CMData();
      try {
         if(dbobj.DBConnect()== super.CM_OK){
            returnValue[0]= qryModelCount(dbobj,store_id,"01");
            returnValue[1]= qryModelCount(dbobj,store_id,"02");
            returnValue[2]= qryModelCount(dbobj,store_id,"03");
         }
      }catch (Exception e) {
      } finally {
         dbobj.DBClose();
      }
      return returnValue;
   }

   private int  qryModelCount(CMData dbobj,String store_id,String model_type){
      
      
      try {
         //if(dbobj.DBConnect()==super.CM_OK){
         String sql = " select sum(a.store_sum) from store_sum a,model b ";
         sql += " where a.model_code=b.model_code ";
         sql += " and a.stor_id = '" + store_id + "'" ;
         sql += " and b.model_type= '" + model_type + "'";
         ResultSet res = dbobj.DBSelect(sql);
         if(res.next()){
            String temp = res.getString(1);
            if(temp ==null) temp = "0";
            return Integer.parseInt(temp);
         }
         //}
      }catch (Exception e) {
         e.printStackTrace();
      } finally {
         //dbobj.DBClose();
      }
      return 0;
      
   }
   
   
   public Resultobj qryProduct(String model_code){
      Resultobj result = new Resultobj();
      CMData dbobj = new CMData();
      try {
         if(dbobj.DBConnect()== super.CM_OK){
            String sql = " select ";
            sql += " b.stor_name , c.model_name";
            sql += " from store_sum a, store b,model c";
            sql += " where a.stor_id = b.stor_id ";
            sql += " and a.model_code = '" + model_code + "'";
            sql += " and a.model_code = c.model_code ";
            sql += " and a.store_sum>0 ";
            super.CM_Log(sql);
            ResultSet res = dbobj.DBSelect(sql);
            result = comFunc.convertRes(res);
            result.setStatus(0);
         }
      }catch (Exception e) {
         result.setStatus(-1);
      } finally {
         dbobj.DBClose();
      }
      return result;
      
   }
   
   public cm.Resultobj qryGoodsFirstDetailByGoodSN(String goods_sn){
      Resultobj result = new Resultobj();
      CMData dbobj = new CMData();
      try {
         dbobj.DBConnect() ;
            
         String sql = "  ";
         sql += " select * from (";
				sql += " select '入库' attrib,a.stor_rec_no,c.stor_name,b.stor_rec_time m_time,d.pers_name ";
				sql += "  from goods_first a,store_in_rec b,store c,employee d ";
				sql += "  where a.stor_rec_no = b.stor_rec_no ";
				sql += "  and b.stor_id = c.stor_id";
				sql += "  and d.pers_username = b.pers_username";
				sql += "  and a.goods_sn = '" + goods_sn + "' ";
				sql += "  and b.if_delete = 0";
				 
				//
				 
				//调拨单--IN
				sql += " union";
				sql += " select '调入' attrib,a.dist_no,c.stor_name,b.dist_date m_time,d.pers_name ";
				sql += "  from distribute_goods_det a,distribute b,store c,employee d ";
				sql += "  where a.dist_no = b.dist_no ";
				sql += "  and b.sto_stor_id = c.stor_id";
				sql += "  and d.pers_username = b.pers_username";
				sql += "  and a.goods_sn = '" + goods_sn + "'";
				sql += "  and b.if_delete = 0";
				//调拨单--OUT
				sql += " union";
				sql += " select '调出' attrib,a.dist_no,c.stor_name,b.dist_date m_time,d.pers_name ";
				sql += "  from distribute_goods_det a,distribute b,store c,employee d 	";
				sql += "  where a.dist_no = b.dist_no"; 
				sql += "  and b.stor_id = c.stor_id";
				sql += "  and d.pers_username = b.pers_username";
				sql += "  and a.goods_sn = '" + goods_sn + "'";
				sql += "  and b.if_delete = 0";
				sql += " union";
				sql += " select '销售交易' attrib,a.retail_tran_sn,c.stor_name,b.retail_tran_time m_time,d.pers_name ";
				sql += "  from retail_goods_detail a,retail_tran b,store c,employee d ";
				sql += "  where a.retail_tran_sn = b.retail_tran_sn ";
				sql += "  and b.stor_id = c.stor_id";
				sql += "  and d.pers_username = b.pers_username";
				sql += "  and a.goods_sn = '" + goods_sn + "'";
				 
				
				//退厂
				sql += " union";
				sql += " select '退厂' attrib,a.return_sn,c.stor_name,b.return_date m_time,d.pers_name ";
				sql += "  from store_return_det a,store_return b,store c,employee d ";
				sql += "  where a.return_sn = b.return_sn ";
				sql += "  and b.stor_id = c.stor_id";
				sql += "  and d.pers_username = b.pers_username";
				sql += "  and a.goods_sn = '" + goods_sn + "'";
				sql += "  and b.if_delete = 0";
				//损益
				sql += " union";
				sql += " select '损益' attrib,a.sn,c.stor_name,b.lost_date m_time,d.pers_name ";
				sql += "  from lost_det a,lost_rec b,store c,employee d ";
				sql += "  where a.sn = b.sn ";
				sql += "  and b.stor_id = c.stor_id";
				sql += "  and d.pers_username = b.pers_username";
				sql += "  and a.goods_sn = '" + goods_sn + "' ";
				sql += "  and b.if_delete = 0 ) ";
				sql += " order by m_time";

         
         
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         result = comFunc.convertRes(res);
         res.close();
         result.setStatus(0);
         
      } catch(Exception e) {
         result.setStatus(-1);
         
      }finally {
         dbobj.DBClose();
      }
      return result;
  }
  public String  getProductSupplyName(String code){
      String result = "-1";
      CMData dbobj = new CMData();
      try {
         dbobj.DBConnect() ;
            
         String sql = " select a.supply_name name,c.model_name product_name";
         sql += " from supplier a,v_all_supply b,v_all_goods c" ;
         sql += " where a.supply_id= b.supply_id" ;
         sql += " and b.code = '"+ code + "'";
         sql += " and c.code = '" + code + "'";
         
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         if(res.next()){
						String temp = res.getString("name");
						if(temp==null)temp = "";        
						result = " 供应商名称：  " + temp.trim();
						temp = res.getString("product_name");
						if(temp==null)temp = "";      
						result += "  - 商品名称　：　" + temp ;  
						
						return result;
         }
         res.close();
         
      } catch(Exception e) {
         result = "-1";
      }finally {
         dbobj.DBClose();
      }
      return result;
  }
  
  private cm.Resultobj getProductInfo_01(CMData dbobj,String store_id,String product_name,String from_date,String to_date,String se_type,String supply_id){
  	Resultobj result = new Resultobj();
      //CMData dbobj = new CMData();
      try {
         //dbobj.DBConnect() ;
    		 
         String sql = "  ";
  	     sql += " select * from (";
					// 一类入库
				 sql += " select '入库' attrib,e.model_name model_name,sum(a.store_in_det_count),a.stor_rec_no tran_sn,b.stor_rec_time m_time,d.pers_name,b.if_delete statue  ,' ' tran_to";
					 sql += "  from store_in_detail a,store_in_rec b,store c,employee d,model e,goods_first f";
					 sql += "  where a.stor_rec_no = b.stor_rec_no ";
					 sql += " and b.stor_id = c.stor_id";
					 sql += " and d.pers_username = b.pers_username";
					 sql += " and a.model_code = e.model_code and e.model_name like '%"+product_name+"%'  ";
					 sql += " and b.if_delete = 0 ";
					 sql += " and b.stor_id = '" +store_id + "'";
					 sql += " and trunc(b.stor_rec_time,'dd') >=";
					 sql += "    to_date('"+ from_date +"','yyyy-mm-dd') ";
					 sql += " and trunc(b.stor_rec_time,'dd') <=";
					 sql += "    to_date('"+to_date+ "','yyyy-mm-dd')";
					 sql += " and e.model_type='01'";
					 sql += " and a.stor_rec_no = f.stor_rec_no ";
					 sql += " and f.goods_sn in (select code from v_all_supply where supply_id = '" + supply_id + "')";
					 sql += " group by '入库',e.model_name,a.stor_rec_no,b.stor_rec_time ,d.pers_name,b.if_delete,' ' ";
					 
					
					  
					// 一类调入
					sql += " union ";
					sql += " select '调入' attrib,e.model_name model_name,sum(a.dist_det_sum),a.dist_no tran_sn,b.dist_date m_time,d.pers_name,b.dist_road_flag statue ,b.stor_id tran_to ";
					sql += "  from distribute_detail a,distribute b,store c,employee d, model e,distribute_goods_det f";
					sql += "  where a.dist_no = b.dist_no ";
					sql += "  and b.sto_stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete = 0";
					sql += "  and b.sto_stor_id = '" + store_id + "'";
					sql += "  and trunc(b.dist_date,'dd') >=";
					sql += "     to_date('"+from_date + "','yyyy-mm-dd') ";
					sql += "  and trunc(b.dist_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					
					sql += " and e.model_type='01'";
					sql += " and b.dist_no = f.dist_no ";
					sql += " and f.goods_sn in (select code from v_all_supply where supply_id = '" + supply_id + "') ";
					
					sql += " group by '调入' ,e.model_name ,a.dist_no,b.dist_date ,d.pers_name,b.dist_road_flag,b.stor_id ";
					
					//一类调出
					sql += " union";
					sql += " select '调出' attrib,e.model_name model_name,sum(a.dist_det_sum),a.dist_no tran_sn,b.dist_date m_time,d.pers_name,b.dist_road_flag statue ,b.sto_stor_id tran_to ";
					sql += "  from distribute_detail a,distribute b,store c,employee d, model e,distribute_goods_det f";
					sql += "  where a.dist_no = b.dist_no ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete = 0";
					sql += "  and b.stor_id = '"+store_id+"'";
					sql += "  and trunc(b.dist_date,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.dist_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					sql += " and f.dist_no = a.dist_no ";
					sql += " and e.model_type='01'";
					sql += " and f.goods_sn in (select code from v_all_supply where supply_id = '" + supply_id + "') ";
					sql += " and b.stor_id = '" + store_id + "'";
					sql += " group by '调出' ,e.model_name ,a.dist_det_sum,a.dist_no,b.dist_date,d.pers_name,b.dist_road_flag,b.sto_stor_id  ";
					
					
					
					//一类销售
					sql += " union";
					sql += " select '销售交易' attrib,e.model_name model_name,sum(a.retail_goods_det_sum),a.retail_tran_sn tran_sn,b.retail_tran_time m_time,d.pers_name,b.if_delete statue  ,' ' tran_to ";
					sql += "  from retail_goods_detail a,retail_tran b,store c,employee d,model e";
					sql += "  where a.retail_tran_sn = b.retail_tran_sn ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete in ( 0,3,4)";
					sql += "  and b.stor_id = '"+store_id +"'";
					sql += "  and trunc(b.retail_tran_time,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.retail_tran_time,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					sql += " and b.stor_id = '" + store_id + "'";
					
					sql += " and e.model_type='01' ";
					sql += " and a.goods_sn in (select code from v_all_supply where supply_id  = '" + supply_id + "') ";
					
					sql += " group by '销售交易' ,e.model_name ,a.retail_tran_sn,b.retail_tran_time ,d.pers_name,b.if_delete,' ' ";
					
					
					//一类退厂
					sql += " union";
					sql += " select '退厂' attrib,e.model_name model_name,sum(a.return_goods_count),a.return_sn tran_sn,b.return_date m_time,d.pers_name,b.if_delete statue  ,' ' tran_to ";
					sql += "  from store_return_det a,store_return b,store c,employee d,model e";
					sql += "  where a.return_sn = b.return_sn ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete = 0";
					sql += "  and trunc(b.return_date,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.return_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					sql += " and b.stor_id = '" + store_id + "'";
					sql += " and e.model_type='01'";
					sql += " and a.goods_sn in (select code from v_all_supply where supply_id = '" + supply_id + "') ";
					
					sql += " group by '退厂' ,e.model_name , a.return_sn,b.return_date  ,d.pers_name,b.if_delete,' ' ";
					
					
					
					//一类损益
					sql += " union";
					sql += " select '损益' attrib,e.model_name model_name,sum(a.lost_goods_sum),a.sn tran_sn ,b.lost_date m_time,d.pers_name,b.if_delete statue  ,' ' tran_to ";
					sql += "  from lost_det a,lost_rec b,store c,employee d,model e";
					sql += "  where a.sn = b.sn ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%'  ";
					sql += "  and b.if_delete = 0 ";
					sql += "  and trunc(b.lost_date,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.lost_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					sql += "  and b.stor_id = '" + store_id + "'";
					
					sql += " and e.model_type='01'";
					sql += " and a.goods_sn in (select code from v_all_supply where supply_id = '" + supply_id + "') ";
					
					sql += " group by '损益',e.model_name,a.sn,b.lost_date,d.pers_name,b.if_delete ,' ' ";
					
					sql += " )"; 
					if(se_type!=null&&!se_type.equals("")){
						
						sql += " where attrib='" + se_type + "'";
					}
					if(product_name==null||product_name.equals("")){
						sql += " order by tran_sn ,model_name,m_time";
					}else {
					sql += " order by model_name,m_time ";
					}
         
         
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         result = comFunc.convertRes(res);
         res.close();
         result.setStatus(0);
      } catch(Exception e) {
         result.setStatus(-1);
         
      }finally {
         //dbobj.DBClose();
      }
      return result;
}
private cm.Resultobj getProductInfo_02(CMData dbobj,String store_id,String product_name,String from_date,String to_date,String se_type,String supply_id){
	Resultobj result = new Resultobj();
      //CMData dbobj = new CMData();
      try {
         //dbobj.DBConnect() ;
    		 
         String sql = "  ";
  	     sql += " select * from (";
					
					 // 二类入库
					 //sql += " union " ;
					 
					 sql += " select '入库' attrib,e.model_name model_name,sum(a.store_in_det_count),a.stor_rec_no tran_sn,b.stor_rec_time m_time,d.pers_name,b.if_delete statue  ,' ' tran_to";
					 sql += "  from store_in_detail a,store_in_rec b,store c,employee d,model e";
					 sql += "  where a.stor_rec_no = b.stor_rec_no ";
					 sql += " and b.stor_id = c.stor_id";
					 sql += " and d.pers_username = b.pers_username";
					 sql += " and a.model_code = e.model_code and e.model_name like '%"+product_name+"%'  ";
					 sql += " and b.if_delete = 0 ";
					 sql += " and b.stor_id = '" +store_id + "'";
					 sql += " and trunc(b.stor_rec_time,'dd') >=";
					 sql += "    to_date('"+ from_date +"','yyyy-mm-dd') ";
					 sql += " and trunc(b.stor_rec_time,'dd') <=";
					 sql += "    to_date('"+to_date+ "','yyyy-mm-dd')";
					 sql += "  and e.model_type='02'";
					 
					 sql += " and a.store_batch_code in (select code from v_all_supply where supply_id = '" + supply_id + "')";
					 sql += " group by '入库',e.model_name,a.stor_rec_no,b.stor_rec_time ,d.pers_name,b.if_delete,' ' ";
						//二类调入 
					
					sql += " union ";
					sql += " select '调入' attrib,e.model_name model_name,sum(a.dist_det_sum),a.dist_no tran_sn,b.dist_date m_time,d.pers_name,b.dist_road_flag statue ,b.stor_id tran_to ";
					sql += "  from distribute_detail a,distribute b,store c,employee d, model e";
					sql += "  where a.dist_no = b.dist_no ";
					sql += "  and b.sto_stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete = 0";
					sql += "  and b.sto_stor_id = '" + store_id + "'";
					sql += "  and trunc(b.dist_date,'dd') >=";
					sql += "     to_date('"+from_date + "','yyyy-mm-dd') ";
					sql += "  and trunc(b.dist_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					
					sql += " and e.model_type='02'";
					
					sql += " and a.store_batch_code in (select code from v_all_supply where supply_id = '" + supply_id + "') ";
					
					sql += " group by '调入' ,e.model_name ,a.dist_no,b.dist_date ,d.pers_name,b.dist_road_flag,b.stor_id ";
					
					//二类调出
					sql += " union";
					sql += " select '调出' attrib,e.model_name model_name,sum(a.dist_det_sum),a.dist_no tran_sn,b.dist_date m_time,d.pers_name,b.dist_road_flag statue ,b.sto_stor_id tran_to ";
					sql += "  from distribute_detail a,distribute b,store c,employee d, model e";
					sql += "  where a.dist_no = b.dist_no ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete = 0";
					sql += "  and b.stor_id = '"+store_id+"'";
					sql += "  and trunc(b.dist_date,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.dist_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					
					sql += " and e.model_type='02'";
					sql += " and a.store_batch_code in (select code from v_all_supply where supply_id = '" + supply_id + "') ";
					sql += " and b.stor_id = '" + store_id + "'";
					sql += " group by '调出' ,e.model_name ,a.dist_det_sum,a.dist_no,b.dist_date,d.pers_name,b.dist_road_flag,b.sto_stor_id  ";
					
					
					//二类销售
					sql += " union";
					sql += " select '销售交易' attrib,e.model_name model_name,sum(a.retail_goods_det_sum),a.retail_tran_sn tran_sn,b.retail_tran_time m_time,d.pers_name,b.if_delete statue  ,' ' tran_to ";
					sql += "  from retail_goods_detail a,retail_tran b,store c,employee d,model e";
					sql += "  where a.retail_tran_sn = b.retail_tran_sn ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete in ( 0,3,4)";
					sql += "  and b.stor_id = '"+store_id +"'";
					sql += "  and trunc(b.retail_tran_time,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.retail_tran_time,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					sql += " and b.stor_id = '" + store_id + "'";
					
					sql += " and e.model_type='02' ";
					sql += " and a.store_batch_code in (select code from v_all_supply where supply_id  = '" + supply_id + "') ";
					
					sql += " group by '销售交易' ,e.model_name ,a.retail_tran_sn,b.retail_tran_time ,d.pers_name,b.if_delete,' ' ";
					
					//二类退厂
					sql += " union";
					sql += " select '退厂' attrib,e.model_name model_name,sum(a.return_goods_count),a.return_sn tran_sn,b.return_date m_time,d.pers_name,b.if_delete statue  ,' ' tran_to ";
					sql += "  from store_return_det a,store_return b,store c,employee d,model e";
					sql += "  where a.return_sn = b.return_sn ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete = 0";
					sql += "  and trunc(b.return_date,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.return_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					sql += " and b.stor_id = '" + store_id + "'";
					sql += " and e.model_type='02'";
					sql += " and a.store_batch_code in (select code from v_all_supply where supply_id = '" + supply_id + "') ";
					
					sql += " group by '退厂' ,e.model_name , a.return_sn,b.return_date  ,d.pers_name,b.if_delete,' ' ";
					
					
					
					
					
					//二类损益
					sql += " union";
					sql += " select '损益' attrib,e.model_name model_name,sum(a.lost_goods_sum),a.sn tran_sn ,b.lost_date m_time,d.pers_name,b.if_delete statue  ,' ' tran_to ";
					sql += "  from lost_det a,lost_rec b,store c,employee d,model e";
					sql += "  where a.sn = b.sn ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%'  ";
					sql += "  and b.if_delete = 0 ";
					sql += "  and trunc(b.lost_date,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.lost_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					sql += "  and b.stor_id = '" + store_id + "'";
					
					sql += " and e.model_type='02'";
					sql += " and a.store_batch_code in (select code from v_all_supply where supply_id = '" + supply_id + "') ";
					
					sql += " group by '损益',e.model_name,a.sn,b.lost_date,d.pers_name,b.if_delete ,' ' ";
					
					
					
					sql += " )"; 
					if(se_type!=null&&!se_type.equals("")){
						
						sql += " where attrib='" + se_type + "'";
					}
					if(product_name==null||product_name.equals("")){
						sql += " order by tran_sn ,model_name,m_time";
					}else {
					sql += " order by model_name,m_time ";
					}
         
         
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         result = comFunc.convertRes(res);
         res.close();
         result.setStatus(0);
      } catch(Exception e) {
         result.setStatus(-1);
         
      }finally {
         //dbobj.DBClose();
      }
      return result;
}
private cm.Resultobj getProductInfo_03(CMData dbobj,String store_id,String product_name,String from_date,String to_date,String se_type,String supply_id){
	Resultobj result = new Resultobj();
      //CMData dbobj = new CMData();
      try {
         //dbobj.DBConnect() ;
    		 
         String sql = "  ";
  	     sql += " select * from (";
					
					 // 三类入库
					 //sql += " union ";
					 sql += " select '入库' attrib,e.model_name model_name,sum(a.store_in_det_count),a.stor_rec_no tran_sn,b.stor_rec_time m_time,d.pers_name,b.if_delete statue  ,' ' tran_to";
					 sql += "  from store_in_detail a,store_in_rec b,store c,employee d,model e";
					 sql += "  where a.stor_rec_no = b.stor_rec_no ";
					 sql += " and b.stor_id = c.stor_id";
					 sql += " and d.pers_username = b.pers_username";
					 sql += " and a.model_code = e.model_code and e.model_name like '%"+product_name+"%'  ";
					 sql += " and b.if_delete = 0 ";
					
					
					
					 sql += " and b.stor_id = '" +store_id + "'";
					 sql += " and trunc(b.stor_rec_time,'dd') >=";
					 sql += "    to_date('"+ from_date +"','yyyy-mm-dd') ";
					 sql += " and trunc(b.stor_rec_time,'dd') <=";
					 sql += "    to_date('"+to_date+ "','yyyy-mm-dd')";
					 sql += " and e.model_type='03'";
					 
					 sql += " and a.model_code in (select code from v_all_supply where supply_id = '" + supply_id + "')";
					 sql += " group by '入库',e.model_name,a.stor_rec_no,b.stor_rec_time ,d.pers_name,b.if_delete,' ' ";
					  
					
					//三类调入
					sql += " union ";
					sql += " select '调入' attrib,e.model_name model_name,sum(a.dist_det_sum),a.dist_no tran_sn,b.dist_date m_time,d.pers_name,b.dist_road_flag statue ,b.stor_id tran_to ";
					sql += "  from distribute_detail a,distribute b,store c,employee d, model e";
					sql += "  where a.dist_no = b.dist_no ";
					sql += "  and b.sto_stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete = 0";
					sql += "  and b.sto_stor_id = '" + store_id + "'";
					sql += "  and trunc(b.dist_date,'dd') >=";
					sql += "     to_date('"+from_date + "','yyyy-mm-dd') ";
					sql += "  and trunc(b.dist_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					
					sql += " and e.model_type='03'";
					
					sql += " and a.model_code in (select code from v_all_supply where supply_id = '" + supply_id + "') ";
					
					sql += " group by '调入' ,e.model_name ,a.dist_no,b.dist_date ,d.pers_name,b.dist_road_flag,b.stor_id ";
					
					//三类调出
					sql += " union";
					sql += " select '调出' attrib,e.model_name model_name,sum(a.dist_det_sum),a.dist_no tran_sn,b.dist_date m_time,d.pers_name,b.dist_road_flag statue ,b.sto_stor_id tran_to ";
					sql += "  from distribute_detail a,distribute b,store c,employee d, model e";
					sql += "  where a.dist_no = b.dist_no ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete = 0";
					sql += "  and b.stor_id = '"+store_id+"'";
					sql += "  and trunc(b.dist_date,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.dist_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					
					sql += " and e.model_type='03'";
					sql += " and a.model_code in (select code from v_all_supply where supply_id = '" + supply_id + "') ";
					sql += " and b.stor_id = '" + store_id + "'";
					sql += " group by '调出' ,e.model_name ,a.dist_det_sum,a.dist_no,b.dist_date,d.pers_name,b.dist_road_flag,b.sto_stor_id  ";
					
					
					//三类销售
					sql += " union";
					sql += " select '销售交易' attrib,e.model_name model_name,sum(a.retail_goods_det_sum),a.retail_tran_sn tran_sn,b.retail_tran_time m_time,d.pers_name,b.if_delete statue  ,' ' tran_to ";
					sql += "  from retail_goods_detail a,retail_tran b,store c,employee d,model e";
					sql += "  where a.retail_tran_sn = b.retail_tran_sn ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete in ( 0,3,4)";
					sql += "  and b.stor_id = '"+store_id +"'";
					sql += "  and trunc(b.retail_tran_time,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.retail_tran_time,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					sql += " and b.stor_id = '" + store_id + "'";
					
					sql += " and e.model_type='03' ";
					sql += " and a.model_code in (select code from v_all_supply where supply_id  = '" + supply_id + "') ";
					
					sql += " group by '销售交易' ,e.model_name ,a.retail_tran_sn,b.retail_tran_time ,d.pers_name,b.if_delete,' ' ";
					
					
					//三类退厂
					sql += " union";
					sql += " select '退厂' attrib,e.model_name model_name,sum(a.return_goods_count),a.return_sn tran_sn,b.return_date m_time,d.pers_name,b.if_delete statue  ,' ' tran_to ";
					sql += "  from store_return_det a,store_return b,store c,employee d,model e";
					sql += "  where a.return_sn = b.return_sn ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete = 0";
					sql += "  and trunc(b.return_date,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.return_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					sql += " and b.stor_id = '" + store_id + "'";
					sql += " and e.model_type='03'";
					sql += " and a.model_code in (select code from v_all_supply where supply_id = '" + supply_id + "') ";
					
					sql += " group by '退厂' ,e.model_name , a.return_sn,b.return_date  ,d.pers_name,b.if_delete,' ' ";
					
					
					
					
					//三类损益
					sql += " union";
					sql += " select '损益' attrib,e.model_name model_name,sum(a.lost_goods_sum),a.sn tran_sn ,b.lost_date m_time,d.pers_name,b.if_delete statue  ,' ' tran_to ";
					sql += "  from lost_det a,lost_rec b,store c,employee d,model e";
					sql += "  where a.sn = b.sn ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%'  ";
					sql += "  and b.if_delete = 0 ";
					sql += "  and trunc(b.lost_date,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.lost_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					sql += "  and b.stor_id = '" + store_id + "'";
					
					sql += " and e.model_type='03'";
					sql += " and a.model_code in (select code from v_all_supply where supply_id = '" + supply_id + "') ";
					
					sql += " group by '损益',e.model_name,a.sn,b.lost_date,d.pers_name,b.if_delete ,' ' ";
					
					sql += " )"; 
					if(se_type!=null&&!se_type.equals("")){
						
						sql += " where attrib='" + se_type + "'";
					}
					if(product_name==null||product_name.equals("")){
						sql += " order by tran_sn ,model_name,m_time";
					}else {
					sql += " order by model_name,m_time ";
					}
         
         
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         result = comFunc.convertRes(res);
         res.close();
         result.setStatus(0);
      } catch(Exception e) {
         result.setStatus(-1);
         
      }finally {
         //dbobj.DBClose();
      }
      return result;
  }
  public Vector getProductInfo(String store_id,String product_name,String from_date,String to_date,String se_type,String supply_id){
  		
  		Vector result = new Vector();
      CMData dbobj = new CMData();
      try {
         dbobj.DBConnect() ;
    		 cm.Resultobj res1 = getProductInfo_01(dbobj,store_id,product_name,from_date,to_date,se_type,supply_id);
    		 cm.Resultobj res2 = getProductInfo_02(dbobj,store_id,product_name,from_date,to_date,se_type,supply_id);
    		 cm.Resultobj res3 = getProductInfo_03(dbobj,store_id,product_name,from_date,to_date,se_type,supply_id);
         result.addElement(res1);
         result.addElement(res2);
         result.addElement(res3);
      } catch(Exception e) {
         e.printStackTrace();
         
      }finally {
         dbobj.DBClose();
      }
      return result;
					
  }
  
  
  public Vector getProductInfo(String store_id,String product_name,String from_date,String to_date,String se_type){
      Vector result = new Vector();
      CMData dbobj = new CMData();
      try {
         dbobj.DBConnect() ;
    		 
         String sql = "  ";
         sql += " select * from (";
				 sql += " select '入库' attrib,e.model_name model_name,sum(a.store_in_det_count),a.stor_rec_no tran_sn,b.stor_rec_time m_time,d.pers_name,b.if_delete statue  ,' ' tran_to";
					sql += "  from store_in_detail a,store_in_rec b,store c,employee d,model e";
					sql += "  where a.stor_rec_no = b.stor_rec_no ";
					 sql += " and b.stor_id = c.stor_id";
					 sql += " and d.pers_username = b.pers_username";
					 sql += " and a.model_code = e.model_code and e.model_name like '%"+product_name+"%'  ";
					 sql += " and b.if_delete = 0 ";
					 sql += " and b.stor_id = '" +store_id + "'";
					 sql += " and trunc(b.stor_rec_time,'dd') >=";
					 sql += "    to_date('"+ from_date +"','yyyy-mm-dd') ";
					 sql += " and trunc(b.stor_rec_time,'dd') <=";
					 sql += "    to_date('"+to_date+ "','yyyy-mm-dd')";
					 sql += " group by '入库',e.model_name,a.stor_rec_no,b.stor_rec_time ,d.pers_name,b.if_delete,' ' ";
					 
					//
					 
					//调拨单--IN
					sql += " union";
					sql += " select '调入' attrib,e.model_name model_name,sum(a.dist_det_sum),a.dist_no tran_sn,b.dist_date m_time,d.pers_name,b.dist_road_flag statue ,b.stor_id tran_to ";
					sql += "  from distribute_detail a,distribute b,store c,employee d, model e";
					sql += "  where a.dist_no = b.dist_no ";
					sql += "  and b.sto_stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete = 0";
					sql += "  and b.sto_stor_id = '" + store_id + "'";
					sql += "  and trunc(b.dist_date,'dd') >=";
					sql += "     to_date('"+from_date + "','yyyy-mm-dd') ";
					sql += "  and trunc(b.dist_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					
					sql += " group by '调入' ,e.model_name ,a.dist_no,b.dist_date ,d.pers_name,b.dist_road_flag,b.stor_id ";
					//调拨单--OUT
					sql += " union";
					sql += " select '调出' attrib,e.model_name model_name,sum(a.dist_det_sum),a.dist_no tran_sn,b.dist_date m_time,d.pers_name,b.dist_road_flag statue ,b.sto_stor_id tran_to ";
					sql += "  from distribute_detail a,distribute b,store c,employee d, model e";
					sql += "  where a.dist_no = b.dist_no ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete = 0";
					sql += "  and b.stor_id = '"+store_id+"'";
					sql += "  and trunc(b.dist_date,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.dist_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					sql += " and b.stor_id = '" + store_id + "'";
					sql += " group by '调出' ,e.model_name ,a.dist_det_sum,a.dist_no,b.dist_date,d.pers_name,b.dist_road_flag,b.sto_stor_id  ";
					 
					sql += " union";
					sql += " select '销售交易' attrib,e.model_name model_name,sum(a.retail_goods_det_sum),a.retail_tran_sn tran_sn,b.retail_tran_time m_time,d.pers_name,b.if_delete statue  ,' ' tran_to ";
					sql += "  from retail_goods_detail a,retail_tran b,store c,employee d,model e";
					sql += "  where a.retail_tran_sn = b.retail_tran_sn ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete in ( 0,3,4)";
					sql += "  and b.stor_id = '"+store_id +"'";
					sql += "  and trunc(b.retail_tran_time,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.retail_tran_time,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					sql += " and b.stor_id = '" + store_id + "'";
					
					sql += " group by '销售交易' ,e.model_name ,a.retail_tran_sn,b.retail_tran_time ,d.pers_name,b.if_delete,' ' ";
					//退厂
					sql += " union";
					sql += " select '退厂' attrib,e.model_name model_name,sum(a.return_goods_count),a.return_sn tran_sn,b.return_date m_time,d.pers_name,b.if_delete statue  ,' ' tran_to ";
					sql += "  from store_return_det a,store_return b,store c,employee d,model e";
					sql += "  where a.return_sn = b.return_sn ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%' ";
					sql += "  and b.if_delete = 0";
					sql += "  and trunc(b.return_date,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.return_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					sql += " and b.stor_id = '" + store_id + "'";
					
					sql += " group by '退厂' ,e.model_name , a.return_sn,b.return_date  ,d.pers_name,b.if_delete,' ' ";
					//损益
					sql += " union";
					sql += " select '损益' attrib,e.model_name model_name,sum(a.lost_goods_sum),a.sn tran_sn ,b.lost_date m_time,d.pers_name,b.if_delete statue  ,' ' tran_to ";
					sql += "  from lost_det a,lost_rec b,store c,employee d,model e";
					sql += "  where a.sn = b.sn ";
					sql += "  and b.stor_id = c.stor_id";
					sql += "  and d.pers_username = b.pers_username";
					sql += "  and a.model_code = e.model_code and e.model_name like '%"+product_name+"%'  ";
					sql += "  and b.if_delete = 0 ";
					sql += "  and trunc(b.lost_date,'dd') >=";
					sql += "     to_date('"+from_date+"','yyyy-mm-dd') ";
					sql += "  and trunc(b.lost_date,'dd') <=";
					sql += "     to_date('"+to_date+"','yyyy-mm-dd')";
					sql += "  and b.stor_id = '" + store_id + "'";
					sql += " group by '损益',e.model_name,a.sn,b.lost_date,d.pers_name,b.if_delete ,' ' ";
					
					sql += " )"; 
					if(se_type!=null&&!se_type.equals("")){
						
						sql += " where attrib='" + se_type + "'";
					}
					if(product_name==null||product_name.equals("")){
						sql += " order by tran_sn ,model_name,m_time";
					}else {
					sql += " order by model_name,m_time ";
					}
         
         
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         cm.Resultobj res_v = new cm.Resultobj();
         res_v = comFunc.convertRes(res);
         res.close();
         res_v.setStatus(0);
         result.addElement(res_v);
         
      } catch(Exception e) {
         e.printStackTrace();
         
      }finally {
         dbobj.DBClose();
      }
      return result;
  }
  
  
  
   
   
}