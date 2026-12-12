/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.report;

import java.sql.*;
import java.util.*;

import cm.*;

public class OnRoadQry extends CMObj{

	public OnRoadQry(){}
   
   
   
   
   public cm.Resultobj createReport(String from_date,String to_date,
   											String store_id,String product_name,String store_in_id)
   {
   	String sql = "";
   	CMData dbobj = new CMData();
   	try{   		
	   	dbobj.DBConnect(); 
	   	sql+="SELECT A.DIST_NO,A.STOR_ID,A.STO_STOR_ID,TO_CHAR(A.DIST_DATE,'YYYY-MM-DD'),";   
	    sql+="B.MODEL_CODE,B.STORE_BATCH_CODE,B.DIST_DET_SUM,C.GOODS_SN,";   
	    sql+="D.MODEL_NAME,E.STOR_NAME,F.STOR_NAME ";  
	    sql+="FROM DISTRIBUTE A,DISTRIBUTE_DETAIL B,DISTRIBUTE_GOODS_DET C,";   
	    sql+="MODEL D ,STORE E ,STORE F ";
	    sql+=" WHERE ( C.dist_det_sn (+) = B.dist_det_sn) and";  
	    sql+="( C.dist_no (+) = B.dist_no) and ( B.DIST_NO = A.DIST_NO ) and ";
	    sql+="( B.MODEL_CODE = D.MODEL_CODE ) and ( ( A.DIST_ROAD_FLAG = 6 ) AND ";  
	    sql+="( E.STOR_ID = A.STOR_ID ) and  ( A.STO_STOR_ID = F.STOR_ID ) and";    
	    sql+="( A.IF_DELETE = 0 ) ) "; 
	    //前台输入的附加条件
	    if(from_date!=null&&!from_date.equals("")){
	    	sql += "and  trunc(A.DIST_DATE,'dd') >= to_date('"+ from_date + "','yyyy-mm-dd') ";
	    }
	    if(to_date!=null&&!to_date.equals("")){
				sql += "and  trunc(A.DIST_DATE,'dd') <= to_date('"+ to_date + "','yyyy-mm-dd') ";  		
			}
			if(store_id !=null&&!store_id.equals("")){
				sql += " and A.stor_id='"+ store_id  + "'";
			}
			if(store_in_id!=null&&!store_in_id.equals("")){
				sql += " and A.sto_stor_id ='"+ store_in_id + "'";
				
			}
			if(product_name!=null&&!product_name.equals("")){
				sql += " and D.model_name like '%" + product_name + "%'"; 
			}
			sql += " order by A.DIST_NO";   	
		  CM_Log(sql); 	
		   	ReportComm com = new ReportComm();
		   	return com.executeQrySQL(dbobj,sql);
	   		
   	}catch(Exception e){
   		e.printStackTrace();
   		return new cm.Resultobj();;
   	}finally {
   		dbobj.DBClose();
   	}

	}
	
	public cm.Resultobj getSalePlanInfo(String status){
		
		java.text.SimpleDateFormat dateform = new java.text.SimpleDateFormat("yyyy-MM-dd");
		String to_day = dateform.format(new java.util.Date());
		
		ReportComm comm = new ReportComm();
  		 
  		String sql = " SELECT  ";
  		sql += " SALE_PLAN_SN ";
		sql += " ,SALE_PLAN_BIULD_DATE    ";
		sql += " , SALE_PLAN_START_DATE    ";
		sql += " ,SALE_PLAN_END_DATE      ";
		sql += " ,SALE_PLAN_DESC          ";
		sql += " ,SALE_PLAN_ATTRI         ";
		sql += " ,SALE_PLAN_DISCOUNT_MONEY ";
		sql += " ,SALE_PLAN_DISCOUNT_RATE ";
		sql += " ,SALE_PLAN_UNITPRICE     ";
		sql += " ,SALE_PLAN_HIGH_PRICE    ";
		sql += " ,SALE_PLAN_LOW_PRICE     ";
		sql += " ,SALE_PLAN_HIGH_DISCOUNT ";
		sql += " ,PERS_USERNAME           ";
		sql += " ,IF_DELETE               ";
		sql += " ,SALE_PLAN_ALLPOSITION   ";
		sql += " ,SALE_PLAN_ALLACTOR      ";
		sql += " ,SALE_PLAN_ALLMODEL      ";
		sql += " ,SALE_PLAN_ISBATCH       ";
		sql += " ,SALE_PLAN_ACCOUNT_PRICE ";
  		sql += "  FROM SALE_PLAN  ";
		sql += " WHERE ";
 		sql += " if_delete = '0' "; 
		sql += " and trunc(sale_plan_start_date,'dd')<=to_date('" + to_day  + "','yyyy-mm-dd')  ";
		sql += " and trunc(sale_plan_end_date,'dd')>=to_date('" + to_day  + "','yyyy-mm-dd')  ";
  		/*
  		if(status != null && !status.equals("")){
  			sql += " where if_delete = " + status ;
  		}
  		*/
  		sql += " order by sale_plan_start_date ";
  		return comm.executeQrySQL(sql);
  	
  }


}