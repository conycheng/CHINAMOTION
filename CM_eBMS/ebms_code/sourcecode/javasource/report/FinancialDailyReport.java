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

public class FinancialDailyReport extends CMObj{
  public	int i_RespCode;          //sp返回int
  public	String ST_RespText;      //sp返回string
  private String ST_b_date;
  private String ST_e_date;
  private String ST_tran_site;
  private String ST_user_id;
  private String ST_order_type;
	private CtDailyReport report = new CtDailyReport();
		       
  public FinancialDailyReport(){
	}

	public CtDailyReport qry(String ST_b_date,String ST_e_date,String ST_tran_site,String ST_user_id,String ST_order_type) 
	{
		String ST_model_name=new String("");
		String ST_model_code=new String("");
		String ST_sin_price=new String("0");
		String ST_qty=new String("0");
		String ST_sale_price=new String("0");
		String ST_amount=new String("0");
		String ST_supply_name=new String("");
		String ST_site_name=new String("");
		String ST_user_name=new String("");
		String ST_tran_date=new String("");

		String ST_Sql = new String("");
		ResultSet res ;
		Vector Vector_row=new Vector();
		Hashtable Hashtable_return=new Hashtable();
		
		this.ST_b_date=ST_b_date;
		this.ST_e_date=ST_e_date;
		this.ST_tran_site=ST_tran_site;
		this.ST_user_id=ST_user_id;
		this.ST_order_type=ST_order_type;

		CMData dbObj = new CMData();
		if(dbObj.DBConnect()!=0)
		{
		  report.i_result = -2;
		  report.ST_ErrorMsg="连接数据库失败！！！" ;
		  return report;
		}

		ST_Sql = "sp_financial_daily_report(?,?,?,?,?,?)" ;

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
		    CS_Cstate.setString(3,this.ST_tran_site);
		    CS_Cstate.setString(4,this.ST_user_id);

		    //参数output设置
		    CS_Cstate.registerOutParameter(5,java.sql.Types.INTEGER);
		    CS_Cstate.registerOutParameter(6,java.sql.Types.VARCHAR);
        CS_Cstate.execute();

		    //获取sp out的值
			  this.i_RespCode = CS_Cstate.getInt(5);
			  this.ST_RespText = CS_Cstate.getString(6);
			  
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

		if (ST_order_type.equals("0")){
			if (ST_tran_site==null||ST_tran_site.equals("")){
				ST_Sql = "";
				ST_Sql += " select model_name,model_code,sin_price,qty,sale_price,amount,supply_id,supply_name,site_name,user_name,tran_date";
				ST_Sql += " from financial_sale_report_temp ";
				ST_Sql += " where opr_user_id='"+this.ST_user_id+"'";
				ST_Sql += " order by model_code";
			}
			else{
				ST_Sql = "";
				ST_Sql += " select model_name,model_code,sin_price,qty,sale_price,amount,supply_id,supply_name,site_name,user_name,tran_date";
				ST_Sql += " from financial_sale_report_temp ";
				ST_Sql += " where opr_tran_site='" + this.ST_tran_site+"'";
				ST_Sql += " order by model_code";	
			}
		}
		
		if (ST_order_type.equals("1")){
			if (ST_tran_site==null||ST_tran_site.equals("")){
				ST_Sql = "";
				ST_Sql += " select model_name,model_code,sin_price,qty,sale_price,amount,supply_id,supply_name,site_name,user_name,tran_date";
				ST_Sql += " from financial_sale_report_temp ";
				ST_Sql += " where opr_user_id='"+this.ST_user_id+"'";
				ST_Sql += " order by supply_id";
			}
			else{
				ST_Sql = "";
				ST_Sql += " select model_name,model_code,sin_price,qty,sale_price,amount,supply_id,supply_name,site_name,user_name,tran_date";
				ST_Sql += " from financial_sale_report_temp ";
				ST_Sql += " where opr_tran_site='" + this.ST_tran_site+"'";
				ST_Sql += " order by supply_id";	
			}		
		}

		res = dbObj.DBSelect(ST_Sql);
		if(res==null)
		{
	     dbObj.DBClose();
	     report.i_result = -6;
	     report.ST_ErrorMsg="Select操作失败！！！" ;
	     return report;
		}

		int count = 0;
		int i_qty=0;
		double d_amount;
		Vector Vector_min=new Vector();
		int i_min_qty=0;
		int i_all_qty=0;
		double d_min_amount = 0;
		double d_all_amount = 0;
		String ST_type=new String("");
		String ST_old_type=new String("");
		int i_flag=0;
		long l_Tmp1 = 0;
		double d_Tmp2 = 0;
		try
		{
			while(res.next()){
				Vector_row = new Vector();
				ST_model_name=new String("");
				ST_model_code=new String("");
				ST_sin_price=new String("0");
				ST_qty=new String("0");
				ST_sale_price=new String("0");
				ST_amount=new String("0");
				ST_supply_name=new String("");
				ST_site_name=new String("");
				ST_user_name=new String("");
				ST_tran_date=new String("");
				int i;
				
				ST_model_name = res.getString("model_name");
				if (ST_model_name==null) ST_model_name = "";
				ST_model_code = res.getString("model_code");
				if (ST_model_code==null) ST_model_code = "";
				ST_sin_price=Double.toString(res.getDouble("sin_price"));
				if (ST_sin_price==null) ST_sin_price="0";
				
				i_qty=res.getInt("qty");
				ST_qty=Integer.toString(i_qty);
				if (ST_qty==null) ST_qty="0";
				ST_sale_price=Double.toString(res.getDouble("sale_price"));
				if (ST_sale_price==null) ST_sale_price="0";
				
				//d_amount=res.getDouble("amount");
				//ST_amount=Double.toString(d_amount);
				ST_amount=res.getString("amount");
				d_amount=Double.parseDouble(ST_amount);
				if (ST_amount==null) ST_amount="0";
				ST_supply_name=res.getString("supply_name");
				if (ST_supply_name==null) ST_supply_name="";
				ST_site_name=res.getString("site_name");
				if (ST_site_name==null) ST_site_name="";
				ST_user_name=res.getString("user_name");
				if (ST_user_name==null) ST_user_name="";
				ST_tran_date=res.getString("tran_date");
				if (ST_tran_date==null) ST_tran_date="";

				i_all_qty+=i_qty;
				d_all_amount+=d_amount;

				if (i_flag==0){
					if (ST_order_type.equals("0")){
						ST_old_type=ST_model_code.substring(0,3);
						ST_type=ST_model_code.substring(0,3);
						i_flag=1;
					}
					else{
						ST_old_type=res.getString("supply_id");
						ST_type=res.getString("supply_id");
						i_flag=1;					
					}
				}
				else{
					if (ST_order_type.equals("0"))	ST_type=ST_model_code.substring(0,3);
					else ST_type=res.getString("supply_id");
				}
				
				if (!ST_type.equals(ST_old_type)){
					Vector_min=new Vector();
					Vector_min.add("<font color='#0000FF'>小计</font>");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("<font color='#0000FF'>"+Integer.toString(i_min_qty)+"</font>");
					Vector_min.add("");
					Vector_min.add("<font color='#0000FF'>"+Double.toString(d_min_amount)+"</font>");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("");
					Hashtable_return.put(new Integer(count++),Vector_min);
					i_min_qty=0;
					d_min_amount=0;
				}

				Vector_row.add(ST_model_name);
				Vector_row.add(ST_model_code);
				Vector_row.add(ST_sin_price);
				Vector_row.add(ST_qty);
				Vector_row.add(ST_sale_price);
				Vector_row.add(ST_amount);
				Vector_row.add(ST_supply_name);
				Vector_row.add(ST_site_name);
				Vector_row.add(ST_user_name);
				Vector_row.add(ST_tran_date);

				Hashtable_return.put(new Integer(count++),Vector_row);
  		  i_min_qty+=i_qty;
  		  d_min_amount+=d_amount;
				ST_old_type=ST_type;
			}

			Vector_row=new Vector();
			Vector_row.add("<font color='#0000FF'>小计</font>");
			Vector_row.add("");
			Vector_row.add("");
			Vector_row.add("<font color='#0000FF'>"+Integer.toString(i_min_qty)+"</font>");
			Vector_row.add("");
			Vector_row.add("<font color='#0000FF'>"+Double.toString(d_min_amount)+"</font>");
			Vector_row.add("");
			Vector_row.add("");
			Vector_row.add("");
			Vector_row.add("");
			Hashtable_return.put(new Integer(count++),Vector_row);
			
			Vector_row=new Vector();
			Vector_row.add("<font color='#FF0000'>合计</font>");
			Vector_row.add("");
			Vector_row.add("");
			Vector_row.add("<font color='#FF0000'>"+Integer.toString(i_all_qty)+"</font>");
			Vector_row.add("");
			Vector_row.add("<font color='#FF0000'>"+Double.toString(d_all_amount)+"</font>");
			Vector_row.add("");
			Vector_row.add("");
			Vector_row.add("");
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
	 
	/**
	*Function:	print---打印时日期转换函数
	*Parameter：Date-----日期
	*						flag--标志,用13
	*Return：		String日期的形式:yyyy.mm.dd
	**/
	
	public String DatetoString(java.util.Date dateValue,int flag)
	{
		dateValue= new Date(dateValue.getTime());
		String str = "", S_Date = "";
		String S_Year, S_Month, S_Day, S_Hour, S_Minute, S_Second;
		S_Date = dateValue.toGMTString();
		int epos;
		epos = S_Date.indexOf(' ');
		S_Day = S_Date.substring(0, epos);
		if(S_Day.length()<2)
		{
			S_Day = "0" + S_Day;
		}
		S_Date = S_Date.substring(epos+1, S_Date.length());
		epos = S_Date.indexOf(' ');
		S_Month = S_Date.substring(0, epos);
		S_Date = S_Date.substring(epos+1, S_Date.length());
		epos = S_Date.indexOf(' ');
		S_Year = S_Date.substring(0, epos);
		S_Date = S_Date.substring(epos+1, S_Date.length());
		epos = S_Date.indexOf(' ');
		S_Hour = S_Date.substring(0, 2);
		S_Minute	= S_Date.substring(3, 5);
		S_Second	= S_Date.substring(6, 8);
		if(S_Month.toLowerCase().equals("jan"))	 {S_Month = "01";}
		else if(S_Month.toLowerCase().equals("feb")){S_Month = "02";}
		else if(S_Month.toLowerCase().equals("mar")){S_Month = "03";}
		else if(S_Month.toLowerCase().equals("apr")){S_Month = "04";}
		else if(S_Month.toLowerCase().equals("may")){S_Month = "05";}
		else if(S_Month.toLowerCase().equals("jun")){S_Month = "06";}
		else if(S_Month.toLowerCase().equals("jul")){S_Month = "07";}
		else if(S_Month.toLowerCase().equals("aug")){S_Month = "08";}
		else if(S_Month.toLowerCase().equals("sep")){S_Month = "09";}
		else if(S_Month.toLowerCase().equals("oct")){S_Month = "10";}
		else if(S_Month.toLowerCase().equals("nov")){S_Month = "11";}
		else if(S_Month.toLowerCase().equals("dec")){S_Month = "12";}
		switch(flag)
		{
			case 0:
				str = S_Year + "-" + S_Month + "-" + S_Day + " " + S_Hour + ":" + S_Minute + ":" + S_Second;
				break;
			case 1:
				str = S_Year;
				break;
			case 2:
				str = S_Month;
				break;
			case 3:
				str = S_Day;
				break;
			case 4:
				str = S_Hour;
				break;
			case 5:
				str = S_Minute;
				break;
			case 6:
				str = S_Second;
				break;
			case 7:
				str = S_Year + S_Month + S_Day + S_Hour + S_Minute + S_Second;
				break;
			case 8:
				str = S_Year + S_Month + S_Day;
				break;
			case 9:
				str = S_Year + "-" + S_Month + "-" + S_Day;
				break;
			case 10:
				str = S_Hour + S_Minute + S_Second;
				break;
			case 11:
				str = S_Hour + ":" + S_Minute + ":" + S_Second;
				break;
			case 12:
				str = S_Year.substring(2) + "." + S_Month + "." + S_Day + "/" + S_Hour + ":" + S_Minute + ":" + S_Second;
		  case 13:
		    str = S_Year + "." + S_Month + "." + S_Day;
				break;
			default:
				str = S_Year + "-" + S_Month + "-" + S_Day + " " + S_Hour + ":" + S_Minute + ":" + S_Second;
		}
		return str;
	}  
	
}
