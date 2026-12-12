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
public class MobileYingShou {
  public	int i_RespCode;          //sp返回int
  public	String ST_RespText;      //sp返回string
  private String ST_b_date;
  private String ST_e_date;
  private String ST_mobile;
	private CtReportResult report = new CtReportResult();
  
  public MobileYingShou(){
	}

	public CtReportResult qry(String ST_b_date,String ST_e_date,String ST_mobile) 
	{
		String ST_Sql = new String("");
		ResultSet res ;
		Vector Vector_row=new Vector();
		this.ST_b_date=ST_b_date;
		this.ST_e_date=ST_e_date;
		this.ST_mobile=ST_mobile;
		Vector Vector_tran_site = new Vector();
		Vector Vector_site_name = new Vector();
		Vector Vector_model_code = new Vector();
		Vector Vector_model_name = new Vector();
		Vector Vector_sin_price =new Vector();
		Vector Vector_in_price =new Vector();
		Vector Vector_qty=new Vector();
		Vector Vector_amount=new Vector();
		
		String ST_tran_site = new String("");
		String ST_site_name = new String("");
		String ST_model_code = new String("");
		String ST_model_name = new String("");
		int i_qty=0;
		int i_all_qty=0;
		double d_sin_price=0;
		double d_in_price=0;
		double d_amount=0;
		double d_all_amount=0;
		String ST_qty=new String("0");
		String ST_all_qty=new String("0");
		String ST_sin_price=new String("0");
		String ST_in_price=new String("0");
		String ST_amount=new String("0");
		String ST_all_amount=new String("0");
		
		CMData dbObj = new CMData();
		if(dbObj.DBConnect()!=0)
		{
		  report.i_result = -2;
		  report.ST_ErrorMsg="连接数据库失败！！！" ;
		  return report;
		}
		ST_Sql = "sp_mobileyingshou(?,?,?,?,?)" ;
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
		    CS_Cstate.setString(3,this.ST_mobile);
		    //参数output设置
		    CS_Cstate.registerOutParameter(4,java.sql.Types.INTEGER);
		    CS_Cstate.registerOutParameter(5,java.sql.Types.VARCHAR);
        CS_Cstate.execute();
		    //获取sp out的值
			  this.i_RespCode = CS_Cstate.getInt(4);
			  this.ST_RespText = CS_Cstate.getString(5);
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
		 ST_Sql += " select distinct tran_site,site_name ";
		 ST_Sql += " from mobileyingshou_temp ";
		 ST_Sql += " where mobile='"+ST_mobile+"' ";
		 ST_Sql += " order by tran_site";			

		 res = dbObj.DBSelect(ST_Sql);
		 if(res==null)
		 {
	     dbObj.DBClose();
	     report.i_result = -6;
	     report.ST_ErrorMsg="查询结果为空1！！！" ;
	     return report;
		 }
		 try
		 {
			 Vector_tran_site = new Vector();
			 Vector_site_name = new Vector();
			 Vector_site_name.add("机型");
			 Vector_site_name.add("代码");
			 Vector_site_name.add("售价");
			 Vector_site_name.add("成本价");
			 Vector_site_name.add("数量");
			 Vector_site_name.add("金额");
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
				//Vector_site_name.add("合计");
			}
      catch(Exception e){
			  dbObj.DBClose();
			  report.i_result = -7;
			  report.ST_ErrorMsg="读表头tran_site结果集操作失败！！！" ;
			  return report;
			}

		 ST_Sql = "";
		 ST_Sql += " select model_code,model_name,sin_price,in_price,sum(qty),sum(amount)";
		 ST_Sql += " from mobileyingshou_temp ";
		 ST_Sql += " where mobile='"+ST_mobile+"' ";
		 ST_Sql += " group by model_code,model_name,sin_price,in_price ";
		 ST_Sql += " order by model_code,model_name,sin_price,in_price";

		 res = dbObj.DBSelect(ST_Sql);
		 if(res==null)
		 {
	     dbObj.DBClose();
	     report.i_result = -8;
	     report.ST_ErrorMsg="查询结果为空2！！！";
	     return report;
		 }

		 try
		 {
			 Vector_model_code = new Vector();
			 Vector_model_name = new Vector();
			 Vector_sin_price = new Vector();
			 Vector_in_price = new Vector();
			 Vector_qty = new Vector();
			 Vector_amount = new Vector();
			 
			 while(res.next()){
				 ST_model_name=new String("");
				 ST_model_code=new String("");
				 ST_sin_price=new String("0");
				 ST_in_price=new String("0");
				 ST_qty=new String("0");
				 ST_amount=new String("0");
				 
				 ST_model_name = res.getString("model_name");
				 ST_model_code = res.getString("model_code");
				 ST_sin_price = res.getString("sin_price");
				 ST_in_price = res.getString("in_price");
				 ST_qty = res.getString(5);
				 ST_amount = res.getString(6);

				 if (ST_model_name==null) ST_model_name = "";
				 if (ST_model_code==null) ST_model_code = "";
				 if (ST_sin_price==null) ST_sin_price = "0";
				 if (ST_in_price==null) ST_in_price = "0";
				 if (ST_qty==null) ST_qty = "0";
				 if (ST_amount==null) ST_amount = "0";

				 Vector_model_name.add(ST_model_name);
				 Vector_model_code.add(ST_model_code);
				 Vector_sin_price.add(ST_sin_price);
				 Vector_in_price.add(ST_in_price);
				 Vector_qty.add(ST_qty);
				 Vector_amount.add(ST_amount);
				}
				//Vector_supply_name.add("合计");
			}
      catch(Exception e){
			  dbObj.DBClose();
			  report.i_result = -9;
			  report.ST_ErrorMsg="读表头model_name结果集操作失败！！！" ;
			  return report;
			}
			
			Vector Vector_com=new Vector();
			String ST_com=new String("");
			for (int i_com=0;i_com<Vector_model_code.size();i_com++){
				ST_model_code=new String("");
				ST_sin_price=new String("");
				ST_com=new String("");
				ST_model_code=(String)Vector_model_code.elementAt(i_com);
				ST_sin_price=(String)Vector_sin_price.elementAt(i_com);
				ST_in_price=(String)Vector_in_price.elementAt(i_com);
				ST_com=ST_model_code+ST_sin_price+ST_in_price;
				Vector_com.add(ST_com);
			}

			int i_len=Vector_model_name.size();
			int i_len1=Vector_site_name.size();
			if (i_len<=0||i_len1<=0){
			  dbObj.DBClose();
			  report.i_result = -10;
			  report.ST_ErrorMsg="查询数据为空！！！" ;
			  return report;
			}

		 String[][] arrData_qty = new String[Vector_model_name.size()][Vector_site_name.size()];
		 String[][] arrData_amount = new String[Vector_model_name.size()][Vector_site_name.size()];
		 String[][] arrData = new String[Vector_model_name.size()+2][Vector_site_name.size()];
		 // 初始化二维数组为0
		 for (int i1=0; i1<arrData_qty.length; i1++) 
			 	for (int i2=6; i2<arrData_qty[i1].length; i2++)
			  		arrData_qty[i1][i2] = new String("0");
			  		
		 for (int i1=0; i1<arrData_amount.length; i1++) 
			 	for (int i2=6; i2<arrData_amount[i1].length; i2++)
			  		arrData_amount[i1][i2] = new String("0");
			  		
		 for (int i1=0; i1<arrData.length; i1++) 
			 	for (int i2=6; i2<arrData[i1].length; i2++)
			  		arrData[i1][i2] = new String("<font color='#0000FF'>-</font>");
	   
	   for (int i1=0; i1<arrData_qty.length; i1++){
		  	arrData_qty[i1][0] = (String)Vector_model_name.elementAt(i1);
		  	arrData_qty[i1][1] = (String)Vector_model_code.elementAt(i1);
		  	arrData_qty[i1][2] = (String)Vector_sin_price.elementAt(i1);
		  	arrData_qty[i1][3] = (String)Vector_in_price.elementAt(i1);
		  	arrData_qty[i1][4] = (String)Vector_qty.elementAt(i1);
		  	arrData_qty[i1][5] = (String)Vector_amount.elementAt(i1);
		  }
		  
		  for (int i1=0; i1<arrData_amount.length; i1++){
		  	arrData_amount[i1][0] = (String)Vector_model_name.elementAt(i1);
		  	arrData_amount[i1][1] = (String)Vector_model_code.elementAt(i1);
		  	arrData_amount[i1][2] = (String)Vector_sin_price.elementAt(i1);
		  	arrData_amount[i1][3] = (String)Vector_in_price.elementAt(i1);
		  	arrData_amount[i1][4] = (String)Vector_qty.elementAt(i1);
		  	arrData_amount[i1][5] = (String)Vector_amount.elementAt(i1);
		  }
		  
		 for (int i1=0; i1<arrData_qty.length; i1++){
		  	arrData[i1][0] = (String)Vector_model_name.elementAt(i1);
		  	arrData[i1][1] = (String)Vector_model_code.elementAt(i1);
		  	arrData[i1][2] = (String)Vector_sin_price.elementAt(i1);
		  	arrData[i1][3] = (String)Vector_in_price.elementAt(i1);
		  	arrData[i1][4] = (String)Vector_qty.elementAt(i1);
		  	arrData[i1][5] = (String)Vector_amount.elementAt(i1);
		  }
		  arrData[arrData.length-2][0] = "<font color='#FF0000'>数量合计</font>";
		  arrData[arrData.length-2][1] = "";
		  arrData[arrData.length-2][2] = "";
		  arrData[arrData.length-2][3] = "";
		  arrData[arrData.length-2][4] = "";
		  arrData[arrData.length-2][5] = "";
		  arrData[arrData.length-1][0] = "<font color='#FF0000'>金额合计</font>";
		  arrData[arrData.length-1][1] = "";
		  arrData[arrData.length-1][2] = "";
		  arrData[arrData.length-1][3] = "";
		  arrData[arrData.length-1][4] = "<font color='#FF0000'>-</font>";
		  arrData[arrData.length-1][5] = "<font color='#FF0000'>-</font>";
		  
		 ST_Sql = "";
		 ST_Sql += " select site_name,model_code,sin_price,in_price,qty,amount ";
		 ST_Sql += " from mobileyingshou_temp ";
		 ST_Sql += " where mobile='"+ST_mobile+"' ";
		 ST_Sql += " order by site_name,model_code,sin_price,in_price";

		 res = dbObj.DBSelect(ST_Sql);
		 if(res==null)
		 {
	     dbObj.DBClose();
	     report.i_result = -10;
	     report.ST_ErrorMsg="查询结果为空3！！！";
	     return report;
		 }

 		 try
     {
      int iCount=0;
      int iRow=0;
      int iCol=6;
      String ST_display=new String("");
		  while(res.next()){
		  	ST_site_name = res.getString("site_name");
		  	ST_model_code = res.getString("model_code");
		  	ST_sin_price = res.getString("sin_price");
		  	ST_in_price = res.getString("in_price");
		  	ST_com=ST_model_code+ST_sin_price+ST_in_price;
		  	i_qty = res.getInt("qty");
		  	ST_qty = Integer.toString(i_qty);
		  	d_amount = res.getDouble("amount");
		  	ST_amount = Double.toString(d_amount);
				//ST_display=ST_qty+"|"+ST_amount;
			  iRow = Vector_com.indexOf(ST_com);
			  if (iRow<0) iRow=0;
				iCol = Vector_site_name.indexOf(ST_site_name);
				if (iCol<0) iCol=0;
				if (iRow>=0&&iCol>0){
					 arrData_qty[iRow][iCol] = ST_qty;
					 arrData_amount[iRow][iCol] = ST_amount;
					 arrData[iRow][iCol] = "<font color='#0000FF'>"+ST_qty+"</font>";
				}
		   }
		  }
	    catch(Exception e){
			  dbObj.DBClose();
			  report.i_result = -11;
			  report.ST_ErrorMsg="对二维数组赋值时操作失败！！！" ;
			  return report;
			 }

			Integer Int_qty=new Integer(0);
			Double  D_amount=new Double(0);
			for (int i1=6;i1<arrData_qty[0].length;i1++){
				 i_qty=0;
				 i_all_qty=0;
			   for (int i2=0;i2<arrData_qty.length;i2++){
			   		Int_qty=new Integer(arrData_qty[i2][i1]);
			   	  i_qty=Int_qty.intValue();
			   	  i_all_qty+=i_qty;
			   }
			   ST_all_qty=Integer.toString(i_all_qty);
			   //arrData[arrData.length-2][i1]=ST_all_qty;
			   arrData[arrData.length-2][i1]="<font color='#FF0000'>"+ST_all_qty+"</font>";
			}

			i_qty=0;
			i_all_qty=0;
		  for (int i2=0;i2<arrData_qty.length;i2++){
		  	Int_qty=new Integer(arrData_qty[i2][4]);
		    i_qty=Int_qty.intValue();
		    i_all_qty+=i_qty;
		  }
		  ST_all_qty=Integer.toString(i_all_qty);
		  arrData[arrData.length-2][4]="<font color='#FF0000'>"+ST_all_qty+"</font>";

			long l_Tmp1 = 0;
			for (int i1=6;i1<arrData_amount[0].length;i1++){
				 d_amount=0;
				 d_all_amount=0;
			   for (int i2=0;i2<arrData_amount.length;i2++){
			   		D_amount=new Double(arrData_amount[i2][i1]);
			   	  d_amount=D_amount.doubleValue();
			   	  d_all_amount+=d_amount;
			   }
				 d_all_amount = d_all_amount * 100.0;
				 l_Tmp1 = (new Double(d_all_amount)).longValue();
				 d_all_amount = l_Tmp1 * 1.0 / 100.0;
			   ST_all_amount=Double.toString(d_all_amount);
			   //arrData[arrData.length-1][i1]=ST_all_amount;
			   arrData[arrData.length-1][i1]="<font color='#FF0000'>"+ST_all_amount+"</font>";
			}

			d_amount=0;
			d_all_amount=0;
		  for (int i2=0;i2<arrData_amount.length;i2++){
		  	D_amount=new Double(arrData_amount[i2][5]);
		    d_amount=D_amount.doubleValue();
		    d_all_amount+=d_amount;
		  }
			d_all_amount = d_all_amount * 100.0;
			l_Tmp1 = (new Double(d_all_amount)).longValue();
			d_all_amount = l_Tmp1 * 1.0 / 100.0;
		  ST_all_amount=Double.toString(d_all_amount);
	    arrData[arrData.length-2][5]="<font color='#FF0000'>"+ST_all_amount+"</font>";

			dbObj.DBClose();
      report.i_result = 0;
			report.ST_ErrorMsg="OK!" ;
			report.arrData=arrData;
			report.Vector_Head=Vector_site_name;
			return report;
	 }
}

