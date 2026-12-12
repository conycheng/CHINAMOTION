/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.report;
import java.sql.*;
import java.util.*;

import cm.*;

public class LWFInfo extends CMObj{
      ComFunc comFunc ;
      public LWFInfo(){
             comFunc = new cm.ComFunc();      
      }
      
      public cm.Resultobj qryStoreInfo(String store_id){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	         dbobj.DBConnect() ;
	         
	         //公司,店面,分区,STOR_NAME,店长,STOR_ADDRESS, 店面人数  
	         String sql = " select ";
	         sql += " COMP_ID, STOR_ID, STOR_CITY, STOR_NAME, STOR_OWNER_NAME, STOR_ADDRESS, STOR_CLERK_COUNT ";
	         sql += " from store" ;
	         if(!comFunc.isNull(store_id)){
	            sql += " where stor_id = '" + store_id + "'";
	         } else {
	            sql += " where rownum = 1";	
	         } 	
	         ls_log = " LWF DEBUG - qryStoreInfo - " + sql;
	         super.CM_Log(ls_log);
	         ResultSet res = dbobj.DBSelect(sql);
	         result = comFunc.convertRes(res);
	         res.close();
	         result.setStatus(0);
	         
	      } catch(Exception e) {
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }
    
      public cm.Resultobj qryStorID(){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	         dbobj.DBConnect() ;
	         
	         //店面,STOR_NAME
	         String sql = " select ";
	         sql += " STOR_ID, STOR_NAME ";
	         sql += " from store order by stor_id" ;
	         ls_log = " LWF DEBUG - qryStorID - " + sql;
	         super.CM_Log(ls_log);
	         ResultSet res = dbobj.DBSelect(sql);
	         result = comFunc.convertRes(res);
	         res.close();
	         result.setStatus(0);
	      } catch(Exception e) {
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }    
      
      public cm.Resultobj qryCompID(){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	         dbobj.DBConnect() ;
	         
	         //公司
	         String sql = " select distinct comp_id from store where comp_id is not null ";
	         ls_log = " LWF DEBUG - qryCompID - " + sql;
	         super.CM_Log(ls_log);
	         ResultSet res = dbobj.DBSelect(sql);
	         result = comFunc.convertRes(res);
	         res.close();
	         result.setStatus(0);
	      } catch(Exception e) {
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }          
      
      public cm.Resultobj qryStorCity(){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	         dbobj.DBConnect() ;
	         
	         //分区
	         String sql = " select distinct stor_city from store where stor_city is not null ";
	         ls_log = " LWF DEBUG - qryStorCity - " + sql;
	         super.CM_Log(ls_log);
	         ResultSet res = dbobj.DBSelect(sql);
	         result = comFunc.convertRes(res);
	         res.close();
	         result.setStatus(0);
	      } catch(Exception e) {
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }                
      
      public cm.Resultobj qryCeo01(String s1, String s2, String s3, String s4){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	         dbobj.DBConnect() ;
	         
	         String ls_day = s1.substring(6);
	         String ls_ymd = s1.substring(0,6);
	         String sql = new String("");
	         if (ls_day.equals("00")) {
	         	 sql = " select a.p0 as p0,a.p1 as p1,a.p2 as p2,a.p3 as p3,a.c0 as c0,a.c1 as c1,a.c2 as c2,a.c3 as c3,a.c4 as c4,a.c5 as c5,a.c6 as c6,a.c7 as c7,a.c8 as c8,a.c9 as c9,b.c0 as b0,b.c1 as b1,b.c2 as b2 from ceo_01 a, ceo_00 b";
	         	 sql = sql + " where substr(a.p0, 1, 6) = '" + ls_ymd +"' ";
	         	 sql = sql + " and ( a.p1 = '" + s2 + "' or '"+ s2 + "'= 'ALL' ) ";
	         	 sql = sql + " and ( a.p2 = '" + s3 + "' or '"+ s3 + "'= 'ALL' ) ";
	         	 sql = sql + " and ( a.p3 = '" + s4 + "' or '"+ s4 + "'= 'ALL' ) ";
	         	 sql = sql + " and a.p1 = b.p1 (+) ";
	         	 sql = sql + " and a.p2 = b.p2 (+) ";
	         	 sql = sql + " and a.p3 = b.p3 (+) ";
	         } else {
	 		 sql = " select a.p0 as p0,a.p1 as p1,a.p2 as p2,a.p3 as p3,a.c0 as c0,a.c1 as c1,a.c2 as c2,a.c3 as c3,a.c4 as c4,a.c5 as c5,a.c6 as c6,a.c7 as c7,a.c8 as c8,a.c9 as c9,b.c0 as b0,b.c1 as b1,b.c2 as b2 from ceo_01 a, ceo_00 b";
	         	 sql = sql + " where a.p0 = '" + s1 +"' ";
	         	 sql = sql + " and ( a.p1 = '" + s2 + "' or '"+ s2 + "'= 'ALL' ) ";
	         	 sql = sql + " and ( a.p2 = '" + s3 + "' or '"+ s3 + "'= 'ALL' ) ";
	         	 sql = sql + " and ( a.p3 = '" + s4 + "' or '"+ s4 + "'= 'ALL' ) ";
	         	 sql = sql + " and a.p1 = b.p1 (+) ";
	         	 sql = sql + " and a.p2 = b.p2 (+) ";
	         	 sql = sql + " and a.p3 = b.p3 (+) ";	         	 
	         }	
	         sql += " order by p0,p1,p2,p3 ";
	         	
	         ls_log = " LWF DEBUG - qryCeo01 - " + sql;
	         super.CM_Log(ls_log);
	         ResultSet res = dbobj.DBSelect(sql);
	         result = comFunc.convertRes(res);
	         res.close();
	         result.setStatus(0);
	      } catch(Exception e) {
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }
      
      public cm.Resultobj UpdateCeo01(Vector V1){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	      	 int vsize=0;
	      	 int i=0;
	      	 vsize=V1.size();
	      	 if (vsize<=0) { 
	      	 	result.setStatus(-1);
	      	 	result.setErrMessage("Empty Vector Input. Size=0");
	      	 	return result;
	      	 }
	      	 String v[]=new String[vsize];
	      	 for(i=0; i<vsize; i++) {
	      	 	v[i]=(String)(V1.elementAt(i));	
	      	 }	
	         dbobj.DBConnect() ;
	         
	         String sql = " delete ceo_01 ";
	         sql = sql + " where p0 = upper('" + v[0] +"') ";
	         sql = sql + "   and p1 = upper('" + v[1] +"') ";
	         sql = sql + "   and p2 = upper('" + v[2] +"') ";
	         sql = sql + "   and p3 = upper('" + v[3] +"') ";
	         ls_log = " LWF DEBUG - UpdateCeo01 - 1 - " + sql;
	         super.CM_Log(ls_log);
	         if (dbobj.DBExecute(sql)==0) {
	         	
	         	sql = " insert into ceo_01(p0,p1,p2,p3,c0,c1,c2,c3,c4,c5,c6,c7,c8,c9,lstlgid,lstdate) ";
	         	sql = sql + " values('" + v[0] +"',";
	         	sql = sql + " upper('" + v[1] +"'),";
	         	sql = sql + " upper('" + v[2] +"'),";
	         	sql = sql + " upper('" + v[3] +"'),";
	         	//c0-9
	         	sql = sql + " '" + v[4] +"',";
	         	sql = sql + " '" + v[5] +"',";
	         	sql = sql + " '" + v[6] +"',";
	         	sql = sql + " '" + v[7] +"',";
	         	sql = sql + " '" + v[8] +"',";
	         	sql = sql + " '" + v[9] +"',";
	         	sql = sql + " '" + v[10] +"',";
	         	sql = sql + " '" + v[11] +"',";
	         	sql = sql + " '" + v[12] +"',";
	         	sql = sql + " '" + v[13] +"',";
	         	//lst
	         	sql = sql + " '" + v[14] +"',";
	         	sql = sql + " sysdate ) ";
	         	ls_log = " LWF DEBUG - UpdateCeo01 - 2 - " + sql;
	         	super.CM_Log(ls_log);
	         	if (dbobj.DBExecute(sql)==0) {
	         		dbobj.DBCommit();
	         		result.setStatus(0);	         	
	         	} else {
				dbobj.DBRollback();
		         	result.setStatus(-1);	         	
		         	result.setErrMessage(dbobj.getDBError());
	         	}		
	         } else {
	      	 	dbobj.DBRollback();
	         	result.setStatus(-1);	         	
	         	result.setErrMessage(dbobj.getDBError());
	         }		
	      } catch(Exception e) {
	      	 dbobj.DBRollback();
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }                                            
      
      public cm.Resultobj DelCeo01(Vector V1){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	      	 int vsize=0;
	      	 int i=0;
	      	 vsize=V1.size();
	      	 if (vsize<=0) { 
	      	 	result.setStatus(-1);
	      	 	result.setErrMessage("Empty Vector Input. Size=0");
	      	 	return result;
	      	 }
	      	 String v[]=new String[vsize];
	      	 for(i=0; i<vsize; i++) {
	      	 	v[i]=(String)(V1.elementAt(i));	
	      	 }	
	         dbobj.DBConnect() ;
	         
	         String sql = " delete ceo_01 ";
	         sql = sql + " where p0 = '" + v[0] +"' ";
	         sql = sql + "   and p1 = '" + v[1] +"' ";
	         sql = sql + "   and p2 = '" + v[2] +"' ";
	         sql = sql + "   and p3 = '" + v[3] +"' ";
	         ls_log = " LWF DEBUG - DelCeo01 - " + sql;
	         super.CM_Log(ls_log);
	         if (dbobj.DBExecute(sql)==0) {
         		dbobj.DBCommit();
         		result.setStatus(0);	         	
	         } else {
	      	 	dbobj.DBRollback();
	         	result.setStatus(-1);	         	
	         	result.setErrMessage(dbobj.getDBError());
	         }		
	      } catch(Exception e) {
	      	 dbobj.DBRollback();
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }                                                
      
      public cm.Resultobj InsCeo01(Vector V1){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	      	 int vsize=0;
	      	 int i=0;
	      	 vsize=V1.size();
	      	 if (vsize<=0) { 
	      	 	result.setStatus(-1);
	      	 	result.setErrMessage("Empty Vector Input. Size=0");
	      	 	return result;
	      	 }
	      	 String v[]=new String[vsize];
	      	 for(i=0; i<vsize; i++) {
	      	 	v[i]=(String)(V1.elementAt(i));	
	      	 }	
	         if (v[1].equals("ALL")||v[2].equals("ALL")||v[3].equals("ALL")) {
	         	result.setStatus(-1);	
	         	ls_log = new String("公司ID,店面ID,分区ID不可以为ALL");
	         	result.setErrMessage(ls_log);
	         	return result;	         	
	         }	
	         
	         dbobj.DBConnect() ;
	         
	         String sql = "select to_date('"+ v[0]+ "', 'yyyymmdd') from dual ";
	         ls_log = " LWF DEBUG - InsCeo01 chkdate - " + sql;
	         super.CM_Log(ls_log);	         
	         if (dbobj.DBExecute(sql)==0) {
         		dbobj.DBCommit();
         		result.setStatus(0);	         	
	         } else {
	      	 	dbobj.DBRollback();
	         	result.setStatus(-1);
	         	ls_log = dbobj.getDBError();	         	
	         	ls_log = ls_log.concat("正确的日期格式:20010101 年月日");
	         	result.setErrMessage(ls_log);
	         	return result;
	         }			         
	         
	         ls_log = " LWF DEBUG - InsCeo01 - Call - UpdateCeo01()";
	         super.CM_Log(ls_log);	         
	         result = this.UpdateCeo01(V1);

	      } catch(Exception e) {
	      	 dbobj.DBRollback();
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }         
      
      public cm.Resultobj qryCeo00(String compid, String storid, String storcy){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	         dbobj.DBConnect() ;
	         
	         String sql = " select p1,p2,p3,c1,c2,c3,c4,c5,c6,c7,c8,c9,n0,n1,n2,n3,n4,n5,n6,n7,n8,n9 from ceo_00 ";
	         sql += " where (p1 = '" + compid + "' or '" + compid + "'= 'ALL' ) ";
	         sql += "   and (p2 = '" + storid + "' or '" + storid + "'= 'ALL' ) ";
	         sql += "   and (p3 = '" + storcy + "' or '" + storcy + "'= 'ALL' ) ";
	         sql += " order by p1,p2,p3 " ;
	         ls_log = " LWF DEBUG - qryCeo00 - " + sql;
	         super.CM_Log(ls_log);
	         ResultSet res = dbobj.DBSelect(sql);
	         result = comFunc.convertRes(res);
	         res.close();
	         result.setStatus(0);
	      } catch(Exception e) {
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }       
      
      public cm.Resultobj DelCeo00(Vector V1){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	      	 int vsize=0;
	      	 int i=0;
	      	 vsize=V1.size();
	      	 if (vsize<=0) { 
	      	 	result.setStatus(-1);
	      	 	result.setErrMessage("Empty Vector Input. Size=0");
	      	 	return result;
	      	 }
	      	 String v[]=new String[vsize];
	      	 for(i=0; i<vsize; i++) {
	      	 	v[i]=(String)(V1.elementAt(i));	
	      	 }	
	         dbobj.DBConnect() ;
	         
	         String sql = " delete ceo_00 ";
	         sql = sql + " where p1 = '" + v[0] +"' ";
	         sql = sql + "   and p2 = '" + v[1] +"' ";
	         sql = sql + "   and p3 = '" + v[2] +"' ";
	         ls_log = " LWF DEBUG - DelCeo00 - " + sql;
	         super.CM_Log(ls_log);
	         if (dbobj.DBExecute(sql)==0) {
         		dbobj.DBCommit();
         		result.setStatus(0);	         	
	         } else {
	      	 	dbobj.DBRollback();
	         	result.setStatus(-1);	         	
	         	result.setErrMessage(dbobj.getDBError());
	         }		
	      } catch(Exception e) {
	      	 dbobj.DBRollback();
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }        
      
      public cm.Resultobj UpdateCeo00(Vector V1){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	      	 int vsize=0;
	      	 int i=0;
	      	 vsize=V1.size();
	      	 if (vsize<=0) { 
	      	 	result.setStatus(-1);
	      	 	result.setErrMessage("Empty Vector Input. Size=0");
	      	 	return result;
	      	 }
	      	 String v[]=new String[vsize];
	      	 for(i=0; i<vsize; i++) {
	      	 	v[i]=(String)(V1.elementAt(i));	
	      	 }	
	         dbobj.DBConnect() ;
	         
	         String sql = " delete ceo_00 ";
	         sql = sql + " where p1 = upper('" + v[0] +"') ";
	         sql = sql + "   and p2 = upper('" + v[1] +"') ";
	         sql = sql + "   and p3 = upper('" + v[2] +"') ";
	         ls_log = " LWF DEBUG - UpdateCeo00 - 1 - " + sql;
	         super.CM_Log(ls_log);
	         if (dbobj.DBExecute(sql)==0) {
	         	
	         	sql = " insert into ceo_00(p1,p2,p3,c0,c1,c2,c3,c4,c5,c6,c7,c8,c9,n0,n1,n2,n3,n4,n5,n6,n7,n8,n9,lstlgid,lstdate) ";
	         	sql = sql + " values( upper('" + v[0] +"'), ";
	         	sql = sql + " upper('" + v[1] +"'),";
	         	sql = sql + " upper('" + v[2] +"'),";
	         	//c0-9
	         	sql = sql + " '" + v[3] +"',";
	         	sql = sql + " '" + v[4] +"',";
	         	sql = sql + " '" + v[5] +"',";
	         	sql = sql + " '" + v[6] +"',";
	         	sql = sql + " '" + v[7] +"',";
	         	sql = sql + " '" + v[8] +"',";
	         	sql = sql + " '" + v[9] +"',";
	         	sql = sql + " '" + v[10] +"',";
	         	sql = sql + " '" + v[11] +"',";
	         	sql = sql + " '" + v[12] +"',";
	         	//n0-9
	         	sql = sql + " to_number(nvl('" + v[13] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[14] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[15] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[16] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[17] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[18] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[19] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[20] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[21] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[22] +"','0')),";	         	
	         	//lst
	         	sql = sql + " '" + v[23] +"',";
	         	sql = sql + " sysdate ) ";
	         	ls_log = " LWF DEBUG - UpdateCeo00 - 2 - " + sql;
	         	super.CM_Log(ls_log);
	         	if (dbobj.DBExecute(sql)==0) {
	         		dbobj.DBCommit();
	         		result.setStatus(0);	         	
	         	} else {
				dbobj.DBRollback();
		         	result.setStatus(-1);	         	
		         	result.setErrMessage(dbobj.getDBError());
	         	}		
	         } else {
	      	 	dbobj.DBRollback();
	         	result.setStatus(-1);	         	
	         	result.setErrMessage(dbobj.getDBError());
	         }		
	      } catch(Exception e) {
	      	 dbobj.DBRollback();
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }      
      
      public cm.Resultobj InsCeo00(Vector V1){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	      	 int vsize=0;
	      	 int i=0;
	      	 vsize=V1.size();
	      	 if (vsize<=0) { 
	      	 	result.setStatus(-1);
	      	 	result.setErrMessage("Empty Vector Input. Size=0");
	      	 	return result;
	      	 }
	      	 String v[]=new String[vsize];
	      	 for(i=0; i<vsize; i++) {
	      	 	v[i]=(String)(V1.elementAt(i));	
	      	 }	
	         if (v[0].equals("ALL")||v[1].equals("ALL")||v[2].equals("ALL")) {
	         	result.setStatus(-1);	
	         	ls_log = new String("公司ID,店面ID,分区ID不可以为ALL");
	         	result.setErrMessage(ls_log);
	         	return result;	         	
	         }	
	         
	         ls_log = " LWF DEBUG - InsCeo00 - Call - UpdateCeo00()";
	         super.CM_Log(ls_log);
	         result = this.UpdateCeo00(V1);
	         
	      } catch(Exception e) {
	      	 dbobj.DBRollback();
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }         
      
      public cm.Resultobj qryCeo02(String s1, String s2, String s3, String s4, String s5){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	         dbobj.DBConnect() ;
	         
	         String ls_day = s1.substring(6);
	         String ls_ymd = s1.substring(0,6);
	         String sql = new String("");
	         if (ls_day.equals("00")) {
	         	 sql = " select a.p0 as p0,a.p1 as p1,a.p2 as p2,a.p3 as p3,a.p4 as p4, ";
	         	 sql = sql + " a.md as md, a.m0 as m0, a.m1 as m1, a.m2 as m2, a.m3 as m3, a.m5 as m5, a.mu as mu, a.mt as mt,";
	         	 sql = sql + " a.n0 as n0, a.n1 as n1, a.n2 as n2, a.n3 as n3, a.n4 as n4, a.n5 as n5, a.n6 as n6, a.n7 as n7, a.n8 as n8, a.n9 as n9,";
	         	 sql = sql + " a.f0 as f0, a.f1 as f1, a.f2 as f2, a.f3 as f3, a.f4 as f4, a.f5 as f5, a.f6 as f6, a.f7 as f7, a.f8 as f8, a.f9 as f9,";
	         	 sql = sql + " a.b0 as g0, a.b1 as g1, a.b2 as g2, a.b3 as g3, a.b4 as g4, a.b5 as g5, a.b6 as g6, a.b7 as g7, a.b8 as g8, a.b9 as g9,";
	         	 sql = sql + " a.c0 as c0,a.c1 as c1,a.c2 as c2,a.c3 as c3,a.c4 as c4,a.c5 as c5,a.c6 as c6,a.c7 as c7,a.c8 as c8,a.c9 as c9,b.c0 as b0,b.c1 as b1,b.c2 as b2 from ceo_02 a, ceo_00 b";
	         	 sql = sql + " where substr(a.p0, 1, 6) = '" + ls_ymd +"' ";
	         	 sql = sql + " and ( a.p1 = '" + s2 + "' or '"+ s2 + "'= 'ALL' ) ";
	         	 sql = sql + " and ( a.p2 = '" + s3 + "' or '"+ s3 + "'= 'ALL' ) ";
	         	 sql = sql + " and ( a.p3 = '" + s4 + "' or '"+ s4 + "'= 'ALL' ) ";
	         	 sql = sql + " and ( a.p4 = '" + s5 + "' or '"+ s5 + "'= 'ALL' ) ";
	         	 sql = sql + " and a.p1 = b.p1 (+) ";
	         	 sql = sql + " and a.p2 = b.p2 (+) ";
	         	 sql = sql + " and a.p3 = b.p3 (+) ";
	         } else {
	         	 sql = " select a.p0 as p0,a.p1 as p1,a.p2 as p2,a.p3 as p3,a.p4 as p4, ";
	         	 sql = sql + " a.md as md, a.m0 as m0, a.m1 as m1, a.m2 as m2, a.m3 as m3, a.m5 as m5, a.mu as mu, a.mt as mt,";
	         	 sql = sql + " a.n0 as n0, a.n1 as n1, a.n2 as n2, a.n3 as n3, a.n4 as n4, a.n5 as n5, a.n6 as n6, a.n7 as n7, a.n8 as n8, a.n9 as n9,";
	         	 sql = sql + " a.f0 as f0, a.f1 as f1, a.f2 as f2, a.f3 as f3, a.f4 as f4, a.f5 as f5, a.f6 as f6, a.f7 as f7, a.f8 as f8, a.f9 as f9,";
	         	 sql = sql + " a.b0 as g0, a.b1 as g1, a.b2 as g2, a.b3 as g3, a.b4 as g4, a.b5 as g5, a.b6 as g6, a.b7 as g7, a.b8 as g8, a.b9 as g9,";
	         	 sql = sql + " a.c0 as c0,a.c1 as c1,a.c2 as c2,a.c3 as c3,a.c4 as c4,a.c5 as c5,a.c6 as c6,a.c7 as c7,a.c8 as c8,a.c9 as c9,b.c0 as b0,b.c1 as b1,b.c2 as b2 from ceo_02 a, ceo_00 b";
	         	 sql = sql + " where a.p0 = '" + s1 +"' ";
	         	 sql = sql + " and ( a.p1 = '" + s2 + "' or '"+ s2 + "'= 'ALL' ) ";
	         	 sql = sql + " and ( a.p2 = '" + s3 + "' or '"+ s3 + "'= 'ALL' ) ";
	         	 sql = sql + " and ( a.p3 = '" + s4 + "' or '"+ s4 + "'= 'ALL' ) ";
	         	 sql = sql + " and ( a.p4 = '" + s5 + "' or '"+ s5 + "'= 'ALL' ) ";	         	 
	         	 sql = sql + " and a.p1 = b.p1 (+) ";
	         	 sql = sql + " and a.p2 = b.p2 (+) ";
	         	 sql = sql + " and a.p3 = b.p3 (+) ";	         	 
	         }
	         sql += " order by p0,p1,p2,p3,p4 ";	
	         	
	         ls_log = " LWF DEBUG - qryCeo02 - " + sql;
	         super.CM_Log(ls_log);
	         ResultSet res = dbobj.DBSelect(sql);
	         result = comFunc.convertRes(res);
	         res.close();
	         result.setStatus(0);
	      } catch(Exception e) {
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }              
      
      public cm.Resultobj qryModel(String smc){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	         dbobj.DBConnect() ;
	         
	         String sql = " select MODEL_CODE, MODEL_NAME, MODEL_LARGE,MODEL_MIDDLE,MODEL_SMALL,MODEL_TYPE,MODEL_DESC, MODEL_BAK, MODEL_BIG, SUPPLY_ID from model ";
	         sql += " where ( instr(model_code, '" + smc + "') > 0 or '" + smc + "'= 'ALL' ) ";
	         sql += " order by MODEL_CODE " ;
	         ls_log = " LWF DEBUG - qryModel - " + sql;
	         super.CM_Log(ls_log);
	         ResultSet res = dbobj.DBSelect(sql);
	         result = comFunc.convertRes(res);
	         res.close();
	         result.setStatus(0);
	      } catch(Exception e) {
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }       
      
      public cm.Resultobj DelCeo02(Vector V1){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	      	 int vsize=0;
	      	 int i=0;
	      	 vsize=V1.size();
	      	 if (vsize<=0) { 
	      	 	result.setStatus(-1);
	      	 	result.setErrMessage("Empty Vector Input. Size=0");
	      	 	return result;
	      	 }
	      	 String v[]=new String[vsize];
	      	 for(i=0; i<vsize; i++) {
	      	 	v[i]=(String)(V1.elementAt(i));	
	      	 }	
	         dbobj.DBConnect() ;
	         
	         String sql = " delete ceo_02 ";
	         sql = sql + " where p0 = '" + v[0] +"' ";
	         sql = sql + "   and p1 = '" + v[1] +"' ";
	         sql = sql + "   and p2 = '" + v[2] +"' ";
	         sql = sql + "   and p3 = '" + v[3] +"' ";
	         sql = sql + "   and p4 = '" + v[4] +"' ";
	         ls_log = " LWF DEBUG - DelCeo02 - " + sql;
	         super.CM_Log(ls_log);
	         if (dbobj.DBExecute(sql)==0) {
         		dbobj.DBCommit();
         		result.setStatus(0);	         	
	         } else {
	      	 	dbobj.DBRollback();
	         	result.setStatus(-1);	         	
	         	result.setErrMessage(dbobj.getDBError());
	         }		
	      } catch(Exception e) {
	      	 dbobj.DBRollback();
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }        
      
      public cm.Resultobj UpdateCeo02(Vector V1){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	      	 int vsize=0;
	      	 int i=0;
	      	 vsize=V1.size();
	      	 if (vsize<=0) { 
	      	 	result.setStatus(-1);
	      	 	result.setErrMessage("Empty Vector Input. Size=0");
	      	 	return result;
	      	 }
	      	 String v[]=new String[vsize];
	      	 for(i=0; i<vsize; i++) {
	      	 	v[i]=(String)(V1.elementAt(i));	
	      	 }	
	         dbobj.DBConnect() ;
	         
	         String sql = " delete ceo_02 ";
	         sql = sql + " where p0 = upper('" + v[0] +"') ";
	         sql = sql + "   and p1 = upper('" + v[1] +"') ";
	         sql = sql + "   and p2 = upper('" + v[2] +"') ";
	         sql = sql + "   and p3 = upper('" + v[3] +"') ";
	         sql = sql + "   and p4 = upper('" + v[4] +"') ";
	         ls_log = " LWF DEBUG - UpdateCeo02 - 1 - " + sql;
	         super.CM_Log(ls_log);
	         if (dbobj.DBExecute(sql)==0) {
	         	
	         	sql = " insert into ceo_02(p0,p1,p2,p3,p4,";
	         	sql = sql + " md,m0,m1,m2,m3,m5,mu,mt,";
	         	sql = sql + " c0,c1,c2,c3,c4,c5,c6,c7,c8,c9,";
	         	sql = sql + " n0,n1,n2,n3,n4,n5,n6,n7,n8,n9,";
	         	sql = sql + " f0,f1,f2,f3,f4,f5,f6,f7,f8,f9,";
	         	sql = sql + " b0,b1,b2,b3,b4,b5,b6,b7,b8,b9,";
	         	sql = sql + " lstlgid,lstdate) ";
	         	//p0-4
	         	sql = sql + " values('" + v[0] +"',";
	         	sql = sql + " upper('" + v[1] +"'),";
	         	sql = sql + " upper('" + v[2] +"'),";
	         	sql = sql + " upper('" + v[3] +"'),";
	         	sql = sql + " upper('" + v[4] +"'),";
	         	//md,m0-5(4),mu,nt
	         	sql = sql + " '" + v[5] +"',";
	         	sql = sql + " '" + v[6] +"',";
	         	sql = sql + " '" + v[7] +"',";
	         	sql = sql + " '" + v[8] +"',";
	         	sql = sql + " '" + v[9] +"',";
	         	sql = sql + " '" + v[10] +"',";
	         	sql = sql + " '" + v[11] +"',";
	         	sql = sql + " '" + v[12] +"',";	         	
	         	//c0-9
	         	sql = sql + " '" + v[13] +"',";
	         	sql = sql + " '" + v[14] +"',";
	         	sql = sql + " '" + v[15] +"',";
	         	sql = sql + " '" + v[16] +"',";
	         	sql = sql + " '" + v[17] +"',";
	         	sql = sql + " '" + v[18] +"',";
	         	sql = sql + " '" + v[19] +"',";
	         	sql = sql + " '" + v[20] +"',";
	         	sql = sql + " '" + v[21] +"',";
	         	sql = sql + " '" + v[22] +"',";
	         	//n0-9
	         	sql = sql + " to_number(nvl('" + v[23] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[24] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[25] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[26] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[27] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[28] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[29] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[30] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[31] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[32] +"','0')),";	         		         	
	         	//f0-9
	         	sql = sql + " to_number(nvl('" + v[33] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[34] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[35] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[36] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[37] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[38] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[39] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[40] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[41] +"','0')),";
	         	sql = sql + " to_number(nvl('" + v[42] +"','0')),";
	         	//b0-9
	         	sql = sql + " to_number(nvl('" + v[34] +"','0'))/to_number(nvl('" + v[33] +"','1'))*100, ";
	         	sql = sql + " to_number(nvl('" + v[24] +"','0'))/to_number(nvl('" + v[23] +"','1'))*100, ";
	         	sql = sql + " to_number(nvl('" + v[36] +"','0'))/to_number(nvl('" + v[35] +"','1'))*100, ";
	         	sql = sql + " to_number(nvl('" + v[26] +"','0'))/to_number(nvl('" + v[25] +"','1'))*100, ";
	         	sql = sql + " to_number(nvl('" + v[38] +"','0'))/to_number(nvl('" + v[37] +"','1'))*100, ";
	         	sql = sql + " to_number(nvl('" + v[28] +"','0'))/to_number(nvl('" + v[27] +"','1'))*100, ";
	         	sql = sql + " to_number(nvl('" + v[40] +"','0'))/to_number(nvl('" + v[39] +"','1'))*100, ";
	         	sql = sql + " to_number(nvl('" + v[30] +"','0'))/to_number(nvl('" + v[29] +"','1'))*100, ";
	         	sql = sql + " to_number(nvl('" + v[42] +"','0'))/to_number(nvl('" + v[41] +"','1'))*100, ";
	         	sql = sql + " to_number(nvl('" + v[32] +"','0'))/to_number(nvl('" + v[31] +"','1'))*100, ";
	         	//lst
	         	sql = sql + " '" + v[43] +"',";
	         	sql = sql + " sysdate ) ";
	         	ls_log = " LWF DEBUG - UpdateCeo02 - 2 - " + sql;
	         	super.CM_Log(ls_log);
	         	if (dbobj.DBExecute(sql)==0) {
	         		dbobj.DBCommit();
	         		result.setStatus(0);	         	
	         	} else {
				dbobj.DBRollback();
		         	result.setStatus(-1);	         	
		         	result.setErrMessage(dbobj.getDBError());
	         	}		
	         } else {
	      	 	dbobj.DBRollback();
	         	result.setStatus(-1);	         	
	         	result.setErrMessage(dbobj.getDBError());
	         }		
	      } catch(Exception e) {
	      	 dbobj.DBRollback();
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }                                  
      
      public cm.Resultobj InsCeo02(Vector V1){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	      	 int vsize=0;
	      	 int i=0;
	      	 vsize=V1.size();
	      	 if (vsize<=0) { 
	      	 	result.setStatus(-1);
	      	 	result.setErrMessage("Empty Vector Input. Size=0");
	      	 	return result;
	      	 }
	      	 String v[]=new String[vsize];
	      	 for(i=0; i<vsize; i++) {
	      	 	v[i]=(String)(V1.elementAt(i));	
	      	 }	
	         if (v[1].equals("ALL")||v[2].equals("ALL")||v[3].equals("ALL")) {
	         	result.setStatus(-1);	
	         	ls_log = new String("公司ID,店面ID,分区ID不可以为ALL");
	         	result.setErrMessage(ls_log);
	         	return result;	         	
	         }	
	         
	         dbobj.DBConnect() ;
	         
	         String sql = "select to_date('"+ v[0]+ "', 'yyyymmdd') from dual ";
	         ls_log = " LWF DEBUG - InsCeo02 chkdate - " + sql;
	         super.CM_Log(ls_log);	         
	         if (dbobj.DBExecute(sql)==0) {
         		dbobj.DBCommit();
         		result.setStatus(0);	         	
	         } else {
	      	 	dbobj.DBRollback();
	         	result.setStatus(-1);
	         	ls_log = dbobj.getDBError();	         	
	         	ls_log = ls_log.concat("正确的日期格式:20010101 年月日");
	         	result.setErrMessage(ls_log);
	         	return result;
	         }			         
	         
	         ls_log = " LWF DEBUG - InsCeo02 - Call - UpdateCeo02()";
	         super.CM_Log(ls_log);	         
	         result = this.UpdateCeo02(V1);

	      } catch(Exception e) {
	      	 dbobj.DBRollback();
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }               

      public cm.Resultobj qryWeek(String sdate){
 	Resultobj result = new Resultobj();
      	CMData dbobj = new CMData();
      	String ls_log;
	      try {
	         dbobj.DBConnect() ;
	         
	         String sql = "select to_date('"+ sdate + "', 'yyyymmdd') from dual ";
	         ls_log = " LWF DEBUG - qryWeek chkdate - " + sql;
	         super.CM_Log(ls_log);	         
	         if (dbobj.DBExecute(sql)==0) {
         		dbobj.DBCommit();
         		result.setStatus(0);	         	
	         } else {
	      	 	dbobj.DBRollback();
	         	result.setStatus(-1);
	         	ls_log = dbobj.getDBError();	         	
	         	ls_log = ls_log.concat("正确的日期格式:20010101 年月日");
	         	result.setErrMessage(ls_log);
	         	return result;
	         }
	         
	         sql = " select to_char(to_DATE('"+ sdate +"','yyyy.mm.dd'),'DY') as thisweek from dual";
	         ls_log = " LWF DEBUG - qryWeek - " + sql;
	         super.CM_Log(ls_log);
	         ResultSet res = dbobj.DBSelect(sql);
	         result = comFunc.convertRes(res);
	         res.close();
	         result.setStatus(0);	         
	      } catch(Exception e) {
	         result.setStatus(-1);
	         result.setErrMessage(dbobj.getDBError());
	      }finally {
	         dbobj.DBClose();
	      }
	      return result;
      }                                                                                                                                                              
}