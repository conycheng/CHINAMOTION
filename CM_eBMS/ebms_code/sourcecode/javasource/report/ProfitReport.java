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

public class ProfitReport extends CMObj{
  public	int i_RespCode;          //sp返回int
  public	String ST_RespText;      //sp返回string
  private String ST_b_date;
  private String ST_e_date;
  private String ST_tran_site;
  private String ST_user_id;
	private CtDailyReport report = new CtDailyReport();
		       
  public ProfitReport(){
	}

	public CtDailyReport qry(String ST_b_date,String ST_e_date,String ST_tran_site,String ST_user_id) 
	{
		String ST_model_name=new String("");
		String ST_sale_num=new String("0");
		String ST_sale_amount=new String("0");
		String ST_profit_amount=new String("0");
		String ST_return_num=new String("0");
		String ST_return_amount=new String("0");
		String ST_exchange_num=new String("0");
		String ST_exchange_amount=new String("0");
		String ST_actu_num=new String("0");
		String ST_actu_amount=new String("0");

		String ST_Sql = new String("");
		ResultSet res ;
		Vector Vector_row=new Vector();
		Hashtable Hashtable_return=new Hashtable();
		
		this.ST_b_date=ST_b_date;
		this.ST_e_date=ST_e_date;
		this.ST_tran_site=ST_tran_site;
		this.ST_user_id=ST_user_id;

		CMData dbObj = new CMData();
		if(dbObj.DBConnect()!=0)
		{
		  report.i_result = -2;
		  report.ST_ErrorMsg="连接数据库失败！！！" ;
		  return report;
		}

		ST_Sql = "sp_profit_report(?,?,?,?,?,?)" ;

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

		if (ST_tran_site==null||ST_tran_site.equals("")){
			ST_Sql = "";
			ST_Sql += " select profit_report_temp.model_code,profit_report_temp.model_name,sale_num,sale_amount,profit_amount,return_num,return_amount,exchange_num,exchange_amount,actu_num,actu_amount,model_big ";
			ST_Sql += " from profit_report_temp,model ";
			ST_Sql += " where profit_report_temp.model_code = model.model_code ";
			ST_Sql += " where user_id='"+this.ST_user_id+"'";
			ST_Sql += " order by model_big,profit_report_temp.model_code";	
		}
		else{
			ST_Sql = "";
			ST_Sql += " select profit_report_temp.model_code,profit_report_temp.model_name,sale_num,sale_amount,profit_amount,return_num,return_amount,exchange_num,exchange_amount,actu_num,actu_amount,model_big ";
			ST_Sql += " from profit_report_temp,model ";
			ST_Sql += " where profit_report_temp.model_code = model.model_code ";
			ST_Sql += " and tran_site='" + this.ST_tran_site+"'";
			ST_Sql += " order by model_big,profit_report_temp.model_code";	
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
		int i_sale_num_all=0;
		int i_return_num_all=0;
		int i_exchange_num_all=0;
		int i_actu_num_all=0;
		double d_sale_amount_all=0;
		double d_profit_amount_all=0;
		double d_return_amount_all=0;
		double d_exchange_amount_all=0;
		double d_actu_amount_all=0;
		long l_Tmp1 = 0;
		double d_Tmp2 = 0;
		int i_flag=0;
		String ST_model_big = new String("");
		Vector Vector_min=new Vector();
		int i_min_qty=0;
		double d_min_profit = 0;
		double d_min_amount = 0;
		String ST_type=new String("");
		String ST_old_type=new String("");
		String ST_order_type=new String("");
		String ST_model_code=new String("");
						
		try
		{
			while(res.next()){
				Vector_row = new Vector();
				ST_model_name=new String("");
				ST_model_code=new String("");
				ST_sale_num=new String("0");
				ST_sale_amount=new String("0");
				ST_profit_amount=new String("0");
				ST_return_num=new String("0");
				ST_return_amount=new String("0");
				ST_exchange_num=new String("0");
				ST_exchange_amount=new String("0");
				ST_actu_num=new String("0");
				ST_actu_amount=new String("0");
				ST_model_big = new String("");
				int i;
				
				ST_model_code = res.getString("model_code");
				if (ST_model_code==null) ST_model_code = "";
				ST_model_name = res.getString("model_name");
				if (ST_model_name==null) ST_model_name = "";
				ST_sale_num=Integer.toString(res.getInt("sale_num"));
				if (ST_sale_num==null) ST_sale_num="0";
				ST_sale_amount=res.getString("sale_amount");
				if (ST_sale_amount==null) ST_sale_amount="0";
				ST_profit_amount=res.getString("profit_amount");
				if (ST_profit_amount==null) ST_profit_amount="0";
				ST_return_num=Integer.toString(res.getInt("return_num"));
				if (ST_return_num==null) ST_return_num="0";
				ST_return_amount=res.getString("return_amount");
				if (ST_return_amount==null) ST_return_amount="0";
				ST_exchange_num=Integer.toString(res.getInt("exchange_num"));
				if (ST_exchange_num==null) ST_exchange_num="0";
				ST_exchange_amount=res.getString("exchange_amount");
				if (ST_exchange_amount==null) ST_exchange_amount="0";
				ST_actu_num=Integer.toString(res.getInt("actu_num"));
				if (ST_actu_num==null) ST_actu_num="0";
				ST_actu_amount=res.getString("actu_amount");
				if (ST_actu_amount==null) ST_actu_amount="0";
				ST_model_big=res.getString("model_big");
				if (ST_model_big==null) ST_model_big="0";

				if (i_flag==0){
						//ST_old_type=ST_model_code.substring(0,3);
						//ST_type=ST_model_code.substring(0,3);
						ST_old_type=ST_model_big;
						ST_type=ST_model_big;
						i_flag=1;
				}
				else{
					//ST_type=ST_model_code.substring(0,3);
					ST_type=ST_model_big;
				}

				if (!ST_type.equals(ST_old_type)){
					Vector_min=new Vector();
					Vector_min.add("<font color='#0000FF'>小计</font>");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("<font color='#0000FF'>"+Double.toString(d_min_profit)+"</font>");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("<font color='#0000FF'>"+Integer.toString(i_min_qty)+"</font>");
					Vector_min.add("<font color='#0000FF'>"+Double.toString(d_min_amount)+"</font>");
					Hashtable_return.put(new Integer(count++),Vector_min);
					i_min_qty=0;
					d_min_profit=0;
					d_min_amount=0;
				}
				
				Vector_row.add(ST_model_code);
				Vector_row.add(ST_model_name);
				Vector_row.add(ST_sale_num);
				Vector_row.add(ST_sale_amount);
				Vector_row.add(ST_profit_amount);
				Vector_row.add(ST_return_num);
				Vector_row.add(ST_return_amount);
				Vector_row.add(ST_exchange_num);
				Vector_row.add(ST_exchange_amount);
				Vector_row.add(ST_actu_num);
				Vector_row.add(ST_actu_amount);

				i_sale_num_all+=res.getInt("sale_num");
				i_return_num_all+=res.getInt("return_num");
				i_exchange_num_all+=res.getInt("exchange_num");
				i_actu_num_all+=res.getInt("actu_num");
				
				d_sale_amount_all+=Double.parseDouble(ST_sale_amount);
				d_profit_amount_all+=Double.parseDouble(ST_profit_amount);
				d_return_amount_all+=Double.parseDouble(ST_return_amount);
				d_exchange_amount_all+=Double.parseDouble(ST_exchange_amount);
				d_actu_amount_all+=Double.parseDouble(ST_actu_amount);

				Hashtable_return.put(new Integer(count++),Vector_row);
  		  i_min_qty+=res.getInt("actu_num");
  		  d_min_profit+=Double.parseDouble(ST_profit_amount);
  		  d_min_amount+=Double.parseDouble(ST_actu_amount);
				ST_old_type=ST_type;
			}
			
					Vector_min=new Vector();
					Vector_min.add("<font color='#0000FF'>小计</font>");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("<font color='#0000FF'>"+Double.toString(d_min_profit)+"</font>");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("");
					Vector_min.add("<font color='#0000FF'>"+Integer.toString(i_min_qty)+"</font>");
					Vector_min.add("<font color='#0000FF'>"+Double.toString(d_min_amount)+"</font>");
					Hashtable_return.put(new Integer(count++),Vector_min);
					
			Vector_row=new Vector();
			Vector_row.add("<font color='#FF0000'>合计</font>");
			Vector_row.add("");
			Vector_row.add("<font color='#FF0000'>"+Integer.toString(i_sale_num_all)+"</font>");
			Vector_row.add("<font color='#FF0000'>"+Double.toString(d_sale_amount_all)+"</font>");
			Vector_row.add("<font color='#FF0000'>"+Double.toString(d_profit_amount_all)+"</font>");
			Vector_row.add("<font color='#FF0000'>"+Integer.toString(i_return_num_all)+"</font>");
			Vector_row.add("<font color='#FF0000'>"+Double.toString(d_return_amount_all)+"</font>");
			Vector_row.add("<font color='#FF0000'>"+Integer.toString(i_exchange_num_all)+"</font>");
			Vector_row.add("<font color='#FF0000'>"+Double.toString(d_exchange_amount_all)+"</font>");
			Vector_row.add("<font color='#FF0000'>"+Integer.toString(i_actu_num_all)+"</font>");
			Vector_row.add("<font color='#FF0000'>"+Double.toString(d_actu_amount_all)+"</font>");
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
