/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package server.cm.ebms.cmc.share;

//import java.util.*;
import java.util.Vector;
import java.util.Hashtable;
import java.lang.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import java.io.*;
import client.cm.ebms.cmc.share.*;
import java.sql.*;
import java.sql.CallableStatement;

/**
 * Descripe ： 该类用于调用存贮过程并返回数据
 * @author  ： 钟学明
 * @version ： Version 1.0
 * History  ：
 */

public class CanKuShouFa extends CMObj{
  public	int i_RespCode;          //sp返回int
  public	String ST_RespText;      //sp返回string
  private String ST_b_date;
  private String ST_e_date;
  //private String ST_tran_site;
	private CtReportResult report = new CtReportResult();
		       
  public CanKuShouFa(){
	}

	public CtReportResult qry(String ST_b_date,String ST_e_date) 
	{
		String ST_model_code=new String("");
		String ST_model_name=new String("");
		
		String ST_instore_qty=new String("0");
		String ST_returnfactory_qty=new String("0");
		String ST_moveout_qty=new String("0");
		String ST_movein_qty=new String("0");
		
		String ST_instore_min_qty=new String("0");
		String ST_returnfactory_min_qty=new String("0");
		String ST_moveout_min_qty=new String("0");
		String ST_movein_min_qty=new String("0");
		
		String ST_instore_all_qty=new String("0");
		String ST_returnfactory_all_qty=new String("0");
		String ST_moveout_all_qty=new String("0");
		String ST_mvoein_all_qty=new String("0");
		
		String ST_supply_id=new String("");
		String ST_supply_name=new String("");

		String ST_Sql = new String("");
		ResultSet res ;
		Vector Vector_row=new Vector();
		Hashtable Hashtable_return=new Hashtable();
		
		this.ST_b_date=ST_b_date;
		this.ST_e_date=ST_e_date;
		//this.ST_tran_site=ST_tran_site;

		CMData dbObj = new CMData();
		if(dbObj.DBConnect()!=0)
		{
		  report.i_result = -2;
		  report.ST_ErrorMsg="连接数据库失败！！！" ;
		  return report;
		}

		ST_Sql = "sp_cankushoufa(?,?,?,?)" ;

		try{
		  	CallableStatement CS_Cstate;

		    CS_Cstate = dbObj.Callproc(ST_Sql);
		    System.out.println("CS_Cstate:"+CS_Cstate);
		    if (CS_Cstate == null)
		    {
				  report.i_result = -3;
				  report.ST_ErrorMsg="执行存贮过程失败-CS_Cstate为空！！！" ;
				  return report;
		    }		    

		    CS_Cstate.setString(1,this.ST_b_date);
		    CS_Cstate.setString(2,this.ST_e_date);
		    //CS_Cstate.setString(3,this.ST_tran_site);

		    //参数output设置
		    CS_Cstate.registerOutParameter(3,java.sql.Types.INTEGER);
		    CS_Cstate.registerOutParameter(4,java.sql.Types.VARCHAR);
        CS_Cstate.execute();

		    //获取sp out的值
			  this.i_RespCode = CS_Cstate.getInt(3);
			  this.ST_RespText = CS_Cstate.getString(4);
			  
	      System.out.println("Sp Out Text:"+this.i_RespCode+this.ST_RespText ); 
		    if (this.i_RespCode != 0){
		    	  report.i_result = -4;
					  report.ST_ErrorMsg=this.ST_RespText;
					  return report;
		    }	  
        CS_Cstate.close();            
     }
	   catch (Exception e) {
	   		e.printStackTrace();
			  report.i_result = -5;
				report.ST_ErrorMsg="执行存贮过程异常！！！" ;
				return report;
     }

		 ST_Sql = "";
		 ST_Sql += " select model_code,model_name,nvl(instore_qty,0),nvl(returnfactory_qty,0),nvl(moveout_qty,0),nvl(movein_qty,0),supply_id,supply_name";
		 ST_Sql += " from cankushoufa_temp ";
		 //ST_Sql += " where tran_site='" + this.ST_tran_site + "'";
		 ST_Sql += " order by supply_id,model_code";	
		
		res = dbObj.DBSelect(ST_Sql);
		if(res==null)
		{
	     dbObj.DBClose();
	     report.i_result = -6;
	     report.ST_ErrorMsg="Select操作失败！！！" ;
	     return report;
		}

		int count = 0;
		int i_instore_qty=0;
		int i_returnfactory_qty=0;
		int i_moveout_qty=0;
		int i_movein_qty=0;
		
		int i_instore_min_qty=0;
		int i_returnfactory_min_qty=0;
		int i_moveout_min_qty=0;
		int i_movein_min_qty=0;
		
		int i_instore_all_qty=0;
		int i_returnfactory_all_qty=0;
		int i_moveout_all_qty=0;
		int i_movein_all_qty=0;
		
		Vector Vector_min=new Vector();
		String ST_type=new String("");
		String ST_old_type=new String("");
		int i_flag=0;
		try
		{
			while(res.next()){
				Vector_row = new Vector();
				ST_model_code=new String("");
        ST_model_name=new String("");
				ST_instore_qty=new String("0");
				ST_returnfactory_qty=new String("0");
				ST_moveout_qty=new String("0");
				ST_movein_qty=new String("0");
				ST_supply_id=new String("");
				ST_supply_name=new String("");
				int i;

				ST_model_code = res.getString("model_code");
				if (ST_model_code==null) ST_model_code = "";
				ST_model_name = res.getString("model_name");
				if (ST_model_name==null) ST_model_name = "";

				i_instore_qty=res.getInt(3);
				ST_instore_qty=Integer.toString(i_instore_qty);
				if (ST_instore_qty==null) ST_instore_qty="0";

				i_returnfactory_qty=res.getInt(4);
				ST_returnfactory_qty=Integer.toString(i_returnfactory_qty);
				if (ST_returnfactory_qty==null) ST_returnfactory_qty="0";

				i_moveout_qty=res.getInt(5);
				ST_moveout_qty=Integer.toString(i_moveout_qty);
				if (ST_moveout_qty==null) ST_moveout_qty="0";

				i_movein_qty=res.getInt(6);
				ST_movein_qty=Integer.toString(i_movein_qty);
				if (ST_movein_qty==null) ST_movein_qty="0";

				ST_supply_id=res.getString("supply_id");
				if (ST_supply_id==null) ST_supply_id="";
				ST_supply_name=res.getString("supply_name");
				if (ST_supply_name==null) ST_supply_name="";
		
				i_instore_all_qty+=i_instore_qty;
				i_returnfactory_all_qty+=i_returnfactory_qty;
				i_moveout_all_qty+=i_moveout_qty;
				i_movein_all_qty+=i_movein_qty;

				if (i_flag==0){
					ST_old_type=ST_supply_id;
					ST_type=ST_supply_id;
					i_flag=1;
				}
				else{
					ST_type=ST_supply_id;
				}
				
				if (!ST_type.equals(ST_old_type)){
					Vector_min=new Vector();
					Vector_min.add("<font color='#0000FF'>供应商小计</font>");
					Vector_min.add("");
					Vector_min.add("<font color='#0000FF'>"+Integer.toString(i_instore_min_qty)+"</font>");
					Vector_min.add("<font color='#0000FF'>"+Integer.toString(i_returnfactory_min_qty)+"</font>");
					Vector_min.add("<font color='#0000FF'>"+Integer.toString(i_moveout_min_qty)+"</font>");
					Vector_min.add("<font color='#0000FF'>"+Integer.toString(i_movein_min_qty)+"</font>");
					Vector_min.add("");
					Hashtable_return.put(new Integer(count++),Vector_min);
					i_instore_min_qty=0;
					i_returnfactory_min_qty=0;
					i_moveout_min_qty=0;
					i_movein_min_qty=0;
				}

				Vector_row.add(ST_model_code);
				Vector_row.add(ST_model_name);
				Vector_row.add(ST_instore_qty);
				Vector_row.add(ST_returnfactory_qty);
				Vector_row.add(ST_moveout_qty);
				Vector_row.add(ST_movein_qty);
				Vector_row.add(ST_supply_name);

				Hashtable_return.put(new Integer(count++),Vector_row);
  		  i_instore_min_qty+=i_instore_qty;
  		  i_returnfactory_min_qty+=i_returnfactory_qty;
  		  i_moveout_min_qty+=i_moveout_qty;
  		  i_movein_min_qty+=i_movein_qty;
				ST_old_type=ST_type;
			}

			Vector_row=new Vector();
			Vector_row.add("<font color='#0000FF'>供应商小计</font>");
			Vector_row.add("");
			Vector_row.add("<font color='#0000FF'>"+Integer.toString(i_instore_min_qty)+"</font>");
			Vector_row.add("<font color='#0000FF'>"+Integer.toString(i_returnfactory_min_qty)+"</font>");
			Vector_row.add("<font color='#0000FF'>"+Integer.toString(i_moveout_min_qty)+"</font>");
			Vector_row.add("<font color='#0000FF'>"+Integer.toString(i_movein_min_qty)+"</font>");
			Vector_row.add("");
			Hashtable_return.put(new Integer(count++),Vector_row);
			
			Vector_row=new Vector();
			Vector_row.add("<font color='#FF0000'>合计</font>");
			Vector_row.add("");
			Vector_row.add("<font color='#FF0000'>"+Integer.toString(i_instore_all_qty)+"</font>");
			Vector_row.add("<font color='#FF0000'>"+Integer.toString(i_returnfactory_all_qty)+"</font>");
			Vector_row.add("<font color='#FF0000'>"+Integer.toString(i_moveout_all_qty)+"</font>");
			Vector_row.add("<font color='#FF0000'>"+Integer.toString(i_movein_all_qty)+"</font>");
			Vector_row.add("");
			Hashtable_return.put(new Integer(count++),Vector_row);
			}
      catch(Exception e){
			  dbObj.DBClose();
			  report.i_result = -7;
			  report.ST_ErrorMsg="读结果集操作失败！！！" ;
			  return report;
			}
	
			dbObj.DBClose();
      report.i_result = 0;
			report.ST_ErrorMsg="OK!" ;
			report.Hashtable_row=Hashtable_return;
			return report;
	 }
}
