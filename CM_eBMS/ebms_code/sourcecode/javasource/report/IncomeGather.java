/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package server.cm.ebms.cmc.share;
import java.sql.*;
import java.sql.CallableStatement;
import java.util.*;
import java.lang.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import java.io.*;
import client.cm.ebms.cmc.share.*;
/**
 * Descripe ： 该类用于调用存贮过程并返回数据
 * @author  ： 钟学明
 * @version ： Version 1.0
 * History  ：
 */
public class IncomeGather {
  public	int i_RespCode;          //sp返回int
  public	String ST_RespText;      //sp返回string
  private String ST_b_date;
  private String ST_e_date;
  private CtIncomeGather report = new CtIncomeGather();

  public IncomeGather(){
	}

	public CtIncomeGather qry(String ST_b_date,String ST_e_date) 
	{
		String ST_Sql = new String("");
		ResultSet res ;
		Vector Vector_row=new Vector();
		//Hashtable Hashtable_return=new Hashtable();
		this.ST_b_date=ST_b_date;
		this.ST_e_date=ST_e_date;
		Vector Vector_tran_site = new Vector();
		Vector Vector_site_name = new Vector();
		Vector Vector_supply_id = new Vector();
		Vector Vector_supply_name = new Vector();
		String ST_tran_site = new String("");
		String ST_site_name = new String("");
		String ST_supply_id = new String("");
		String ST_supply_name = new String("");
		String ST_amount=new String("");
		float f_amount=0;
		CMData dbObj = new CMData();
		if(dbObj.DBConnect()!=0)
		{
		  report.i_result = -2;
		  report.ST_ErrorMsg="连接数据库失败！！！" ;
		  return report;
		}
		ST_Sql = "sp_income_gather(?,?,?,?)" ;
		try{
 	  	  CallableStatement CS_Cstate;
		    CS_Cstate = dbObj.Callproc(ST_Sql);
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
		 ST_Sql += " select distinct tran_site,site_name ";
		 ST_Sql += " from income_gather_temp ";
		 ST_Sql += " order by tran_site";			
		 res = dbObj.DBSelect(ST_Sql);
		 if(res==null)
		 {
	     dbObj.DBClose();
	     report.i_result = -6;
	     report.ST_ErrorMsg="查询结果为空！！！" ;
	     return report;
		 }
		 try
		 {
			 Vector_tran_site = new Vector();
			 Vector_site_name = new Vector();
			 Vector_site_name.add("供货商");
			 while(res.next()){
				 ST_tran_site=new String("");
				 ST_site_name=new String("");
				 ST_tran_site = res.getString("tran_site");
				 ST_site_name = res.getString("site_name");
				 if (ST_tran_site==null) ST_tran_site = "";
				 if (ST_site_name==null) ST_site_name = "";
				 Vector_tran_site.add(ST_tran_site);
				 Vector_site_name.add(ST_site_name);
				}
				Vector_site_name.add("<font color='#FF0000'>合计</font>");
			}
      catch(Exception e){
			  dbObj.DBClose();
			  report.i_result = -7;
			  report.ST_ErrorMsg="读表头tran_site结果集操作失败！！！" ;
			  return report;
			}
		 ST_Sql = "";
		 ST_Sql += " select distinct supply_id,supply_name ";
		 ST_Sql += " from income_gather_temp ";
		 ST_Sql += " order by supply_id";			
		 res = dbObj.DBSelect(ST_Sql);
		 if(res==null)
		 {
	     dbObj.DBClose();
	     report.i_result = -8;
	     report.ST_ErrorMsg="查询结果为空！！！" ;
	     return report;
		 }
		 try
		 {
			 Vector_supply_id = new Vector();
			 Vector_supply_name = new Vector();
			 while(res.next()){
				 ST_supply_id=new String("");
				 ST_supply_name=new String("");
				 ST_supply_id = res.getString("supply_id");
				 ST_supply_name = res.getString("supply_name");
				 if (ST_supply_id==null) ST_supply_id = "";
				 if (ST_supply_name==null) ST_supply_name = "";
				 Vector_supply_id.add(ST_supply_id);
				 Vector_supply_name.add(ST_supply_name);
				}
				Vector_supply_name.add("<font color='#FF0000'>合计</font>");
			}
      catch(Exception e){
			  dbObj.DBClose();
			  report.i_result = -9;
			  report.ST_ErrorMsg="读表头supply结果集操作失败！！！" ;
			  return report;
			}
		 String[][] arrData = new String[Vector_supply_name.size()][Vector_site_name.size()];
		 // 初始化二维数组为0
		 for (int i1=0; i1<arrData.length; i1++) 
			 	for (int i2=0; i2<arrData[i1].length; i2++)
			  		arrData[i1][i2] = new String("0");

	   for (int i1=0; i1<arrData.length; i1++)
		  	arrData[i1][0] = (String)Vector_supply_name.elementAt(i1);

		 ST_Sql = "";
		 ST_Sql += " select supply_name,site_name,sum(amount) " ;			
		 ST_Sql += " from income_gather_temp ";			
     ST_Sql += " group by supply_name,site_name ";
		 ST_Sql += " order by supply_name,site_name ";

		 res = dbObj.DBSelect(ST_Sql);
		 if(res==null)
		 {
       dbObj.DBClose();
       report.i_result = -10;
       report.ST_ErrorMsg="查询结果为空！！！" ;
       return report;
		 }

		 long l_Tmp1 = 0;
		 double d_Tmp2 = 0;
 		 try
     {
      int iCount=0, iRow, iCol;
      double d_amount=0;
		  while(res.next()){
		  	ST_supply_name = res.getString("supply_name");
		  	ST_site_name = res.getString("site_name");
				//d_amount=res.getDouble(3);
		  	//ST_amount = Double.toString(d_amount);
		  	ST_amount = res.getString(3);
		  	d_amount = Double.parseDouble(ST_amount);
			  iRow = Vector_supply_name.indexOf(ST_supply_name);
			  if (iRow<0) iRow=0;
				iCol = Vector_site_name.indexOf(ST_site_name);
				if (iCol<0) iCol=0;
				if (iRow>=0&&iCol>0) arrData[iRow][iCol] = ST_amount;
		  	}
		  }
	    catch(Exception e){
			  dbObj.DBClose();
			  report.i_result = -11;
			  report.ST_ErrorMsg="对二维数组赋值时操作失败！！！" ;
			  return report;
			 }

			double d_amount=0;
			double d_temp=0;
			Double D_Data=new Double(0);
		  String ST_all=new String("0");
			for (int i1=0;i1<Vector_supply_name.size()-1;i1++){
				 d_amount=0;
				 d_temp=0;
			   for (int i2=1;i2<Vector_site_name.size()-1;i2++){
			   		D_Data=new Double(arrData[i1][i2]);
			   	  d_temp=D_Data.doubleValue();
			   	  d_amount+=d_temp;
			   }
			   ST_all=Double.toString(d_amount);
			   //arrData[i1][Vector_site_name.size()-1]="<font color='#FF0000'>"+ST_all+"</font>";
			   arrData[i1][Vector_site_name.size()-1]=ST_all;
			}

			for (int i1=1;i1<Vector_site_name.size();i1++){
			   d_amount=0;
			   d_temp=0;
			   ST_all=new String("0");
			   for (int i2=0;i2<Vector_supply_name.size()-1;i2++){
			   		D_Data=new Double(arrData[i2][i1]);
			   	  d_temp=D_Data.doubleValue();
			   	  d_amount+=d_temp;
			   }
			   ST_all=Double.toString(d_amount);
			   arrData[Vector_supply_name.size()-1][i1]="<font color='#FF0000'>"+ST_all+"</font>";
			}

			dbObj.DBClose();
      report.i_result = 0;
			report.ST_ErrorMsg="OK!" ;
			report.arrData=arrData;
			report.Vector_Head=Vector_site_name;
			return report;
	 }
}

