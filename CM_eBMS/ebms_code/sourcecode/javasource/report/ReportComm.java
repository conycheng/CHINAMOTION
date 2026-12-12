/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.report;

import java.sql.*;
import java.util.*;

import cm.*;

public class ReportComm extends CMObj{
   ComFunc comFunc ;
   public ReportComm(){
      comFunc = new cm.ComFunc();      
   }
   
   public cm.Resultobj executeQrySQL(String sql){
      Resultobj result = new Resultobj();
      if(sql==null||sql.equals("")){
      	result.setStatus(-1);
      	return result;
      }
      CMData dbobj = new CMData();
      
      try {
         dbobj.DBConnect() ;
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         result = comFunc.convertRes(res);
         res.close();
         result.setStatus(0);
         
      } catch(Exception e) {
      	e.printStackTrace();
         result.setStatus(-1);
         
      }finally {
         dbobj.DBClose();
      }
      return result;
  }
  public cm.Resultobj executeQrySQL(CMData dbobj,String sql){
      Resultobj result = new Resultobj();
      if(sql==null||sql.equals("")){
      	result.setStatus(-1);
      	return result;
      }
      
      
      try {
         
         super.CM_Log(sql);
         ResultSet res = dbobj.DBSelect(sql);
         result = comFunc.convertRes(res);
         res.close();
         result.setStatus(0);
         
      } catch(Exception e) {
      	e.printStackTrace();
         result.setStatus(-1);
         
      }finally {
         
      }
      return result;
  }
  
  
  public cm.Resultobj getStoreInfo(String status){
  		String sql = " select ";
  		sql += " stor_id,stor_name ";
  		sql += " from store " ;
  		if(status != null && !status.equals("")){
  			sql += " where if_delete = " + status ;
  		}
  		sql += " order by stor_id ";
  		return this.executeQrySQL(sql);
  	
  }
  public cm.Resultobj getSupplyInfo(String status){
  	
  		String sql = " select ";
  		sql += " supply_id,supply_name ";
  		sql += " from supplier" ;
  		if(status != null && !status.equals("")){
  			sql += " where if_delete = " + status ;
  		}
  		sql += " order by supply_id ";
  		return this.executeQrySQL(sql);
  }
  public cm.Resultobj getInvInfo(String stor_id,String retail_tran_sn,String inv_sn,String from_date,String to_date){
  	
  		String sql = " select ";
  		sql += " b.stor_id,c.stor_name,b.retail_tran_sn,";
  		sql += " b.retail_tran_amount,a.if_delete ";
  		sql += ", a.print_user,b.pers_username,";
  		sql += " to_char(b.retail_tran_time,'yyyy-mm-dd') ";
  		sql += ",a.invoice_no ";
  		sql += " from invoice a,retail_tran b,store c" ;
  		sql += " where a.retail_tran_no = b.retail_tran_sn ";
  		sql += " and c.stor_id = b.stor_id ";
  		if(stor_id!= null && !stor_id.equals("")){
  			sql += " and b.stor_id  = '" + stor_id + "'";
  		}
  		
  		if(retail_tran_sn!= null && !retail_tran_sn.equals("")){
  			sql += " and b.retail_tran_sn  = '" + retail_tran_sn + "'";
  		}
  		
  		if(inv_sn!= null && !retail_tran_sn.equals("")){
  			sql += " and b.invoice_no = '" + inv_sn + "'";
  		}
  		sql += " and trunc(b.retail_tran_time,'dd') >= to_date('" + from_date + "','yyyy-mm-dd') ";
  		sql += " and trunc(b.retail_tran_time,'dd') <= to_date('" + to_date + "','yyyy-mm-dd') ";
  		
  		
  		sql += " order by b.stor_id,b.retail_tran_time ";
  		return this.executeQrySQL(sql);
  	
  	
  }
}