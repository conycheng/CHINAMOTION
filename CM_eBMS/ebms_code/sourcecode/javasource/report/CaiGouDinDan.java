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

public class CaiGouDinDan extends CMObj{
  public	int i_RespCode;          //sp返回int
  public	String ST_RespText;      //sp返回string
  private String ST_b_date;
  private String ST_e_date;
  private String ST_order;
	private CtReportResult report = new CtReportResult();
		       
  public CaiGouDinDan(){
	}

	public CtReportResult qry(String ST_b_date,String ST_e_date,String ST_order) 
	{
		String ST_model_code=new String("");
		String ST_model_name=new String("");
		String ST_supply_id=new String("");
		String ST_supply_name=new String("");
		
		String ST_sin_price=new String("0");
		String ST_qty=new String("0");
		String ST_amount=new String("0");
		
		String ST_min_qty=new String("0");
		String ST_min_amount=new String("0");
		String ST_all_qty=new String("0");
		String ST_all_amount=new String("0");

		String ST_Sql = new String("");
		ResultSet res ;
		Vector Vector_row=new Vector();
		Hashtable Hashtable_return=new Hashtable();
		
		this.ST_b_date=ST_b_date;
		this.ST_e_date=ST_e_date;
		this.ST_order=ST_order;

		CMData dbObj = new CMData();
		if(dbObj.DBConnect()!=0)
		{
		  report.i_result = -2;
		  report.ST_ErrorMsg="连接数据库失败！！！" ;
		  return report;
		}

		ST_Sql = "sp_caigoudindan(?,?,?,?)" ;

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
		if (ST_order.equals("0")){
		 	ST_Sql += " select a.model_code,a.model_name,nvl(a.sin_price,0),a.supply_id,a.supply_name,nvl(a.qty,0),nvl(a.amount,0),b.model_code_big_desc";
		 	ST_Sql += " from caigoudindan_temp a,model_code_desc b,model c";
		 	ST_Sql += " where a.model_code = c.model_code ";
		 	ST_Sql += " and b.model_code_big = c.model_big ";
		 	
		 	ST_Sql += " order by model_code";	
		}
		else{
		 	ST_Sql += " select a.model_code,a.model_name,nvl(a.sin_price,0),a.supply_id,a.supply_name,nvl(a.qty,0),nvl(a.amount,0),b.model_code_big_desc";
		 	ST_Sql += " from caigoudindan_temp a,model_code_desc b,model c";
		 	ST_Sql += " where a.model_code = c.model_code ";
		 	ST_Sql += " and b.model_code_big = c.model_big ";
		 	
		 	ST_Sql += " order by supply_id,model_code";	
		}
		
		res = dbObj.DBSelect(ST_Sql);
		if(res==null)
		{
	     dbObj.DBClose();
	     report.i_result = -6;
	     report.ST_ErrorMsg="Select操作失败！！！" ;
	     return report;
		}

		int i_qty=0;
		double d_amount=0;
		int i_all_qty=0;
		double d_all_amount=0;
		int i_min_qty=0;
		double d_min_amount=0;

		Vector Vector_min=new Vector();
		String ST_type=new String("");
		String ST_old_type=new String("");
		
		String ST_model_type = "";
		String ST_old_model_type = "";
		int i_flag=0;
		int count=0;
		try
		{
			while(res.next()){
				Vector_row = new Vector();
				ST_model_code=new String("");
            ST_model_name=new String("");
        		ST_sin_price=new String("0");
				ST_supply_id=new String("");
				ST_supply_name=new String("");
				ST_qty=new String("0");
				ST_amount=new String("0");
				int i;

				ST_model_code = res.getString("model_code");
				if (ST_model_code==null) ST_model_code = "";
				ST_model_name = res.getString("model_name");
				if (ST_model_name==null) ST_model_name = "";
				
				ST_model_type = res.getString("model_code_big_desc");
				if(ST_model_type == null) ST_model_type = "";
				

				ST_sin_price=Double.toString(res.getDouble(3));
				if (ST_sin_price==null) ST_sin_price="0";

				ST_supply_id=res.getString("supply_id");
				if (ST_supply_id==null) ST_supply_id="";
				ST_supply_name=res.getString("supply_name");
				if (ST_supply_name==null) ST_supply_name="";

				i_qty=res.getInt(6);
				ST_qty=Integer.toString(i_qty);
				if (ST_qty==null) ST_qty="0";
				
				ST_amount=res.getString(7);
				d_amount=Double.parseDouble(ST_amount);
				if (ST_amount==null) ST_amount="0";
				
				i_all_qty+=i_qty;
				d_all_amount+=d_amount;

				if (i_flag==0){
					//ST_old_model_type = res.getString("model_code_big_desc");
					
					if (ST_order.equals("0")){
						//ST_old_type=ST_model_code.substring(0,3);
						ST_old_type = res.getString("model_code_big_desc");
						
						//ST_old_type=ST_model_code.substring(0,3);
						//ST_type=ST_model_code.substring(0,3);
						ST_type = res.getString("model_code_big_desc");
						i_flag=1;
					}
					else{
						ST_old_type=res.getString("supply_name");
						ST_type=res.getString("supply_name");
						i_flag=1;					
					}
				}
				else{
					if (ST_order.equals("0"))	ST_type=res.getString("model_code_big_desc");
					else ST_type=res.getString("supply_name");
				}
				
				if (!ST_type.equals(ST_old_type)){
					Vector_min=new Vector();
					Vector_min.add("<font color='#0000FF'>" + ST_old_type + " 小计</font>");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("<font color='#0000FF'>"+Integer.toString(i_min_qty)+"</font>");
					Vector_min.add("<font color='#0000FF'>"+Double.toString(d_min_amount)+"</font>");
					System.out.println("Vector_min.size = " + Vector_min.size());
					Hashtable_return.put(new Integer(count++),Vector_min);
					i_min_qty=0;
					d_min_amount=0;
				}

				Vector_row.add("&nbsp;");
				
				if(!ST_old_model_type.equals(ST_model_type)){
					Vector_row.add(ST_model_type);
				}else {
					Vector_row.add("&nbsp;");
					//System.out.println("kkkkkkkkk ");
				}
				Vector_row.add(ST_model_code);
				
				Vector_row.add(ST_model_name);
				Vector_row.add(ST_sin_price);
				Vector_row.add(ST_supply_name);
				Vector_row.add(ST_qty);
				Vector_row.add(ST_amount);
				
				System.out.println("Vector_row .size = " + Vector_row.size());

				Hashtable_return.put(new Integer(count++),Vector_row);
  		  		i_min_qty+=i_qty;
  		  		d_min_amount+=d_amount;
				ST_old_type=ST_type;
				ST_old_model_type = ST_model_type;
			}

			Vector_row=new Vector();
			Vector_row.add("<font color='#0000FF'> " + ST_type  + " 小计</font>");
			Vector_row.add("");
			Vector_row.add("");
			Vector_row.add("");
			Vector_row.add("");
			Vector_row.add("");
			Vector_row.add("<font color='#0000FF'>"+Integer.toString(i_min_qty)+"</font>");
			Vector_row.add("<font color='#0000FF'>"+Double.toString(d_min_amount)+"</font>");
			Hashtable_return.put(new Integer(count++),Vector_row);
			
			Vector_row=new Vector();
			Vector_row.add("<font color='#FF0000'>合计</font>");
			Vector_row.add("");
			Vector_row.add("");
			Vector_row.add("");
			Vector_row.add("");
			Vector_row.add("");
			Vector_row.add("<font color='#0000FF'>"+Integer.toString(i_all_qty)+"</font>");
			Vector_row.add("<font color='#0000FF'>"+Double.toString(d_all_amount)+"</font>");
			Hashtable_return.put(new Integer(count++),Vector_row);
			}
      catch(Exception e){
      	  e.printStackTrace();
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
