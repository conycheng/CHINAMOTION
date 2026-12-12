/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
	A basic extension of the java.applet.Applet class
 */

import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;
import java.util.Properties;
import java.awt.print.*;
//import client.cm.ebms.cmc.share.*;
import java.awt.image.*;
import java.util.*;
import java.net.*;
import java.io.*;
import java.io.Serializable;

public class transaction extends Applet
{
	public void init()
	{
		setLayout(null);
		setForeground(java.awt.Color.black);
		setSize(1200,25);
		//button1.setLabel(charType.UnicodeToGB("打dddd")); //打印(F9)
		button1.setLabel("打印(F9)");//打印(F9)
		add(button1);
		button1.setBackground(java.awt.Color.lightGray);
		button1.setBounds(1,1,96,24);
		//add(textField1);
		//textField1.setBounds(252,0,240,24);
		//textField1.setText("无所事事");
	  button1.addActionListener(new ActionListener() {
		   public void actionPerformed(ActionEvent event) {
		   transactionComponents(transaction.this);
		   }
	  });
		//}}
	}
	
	//{{DECLARE_CONTROLS
	java.awt.Button button1 = new java.awt.Button();
	//java.awt.TextField textField1 = new java.awt.TextField();
	//}}
	int i_count = 0 ;
	int j_count = 0 ;
	int k_count = 0 ;
	public void transactionComponents(Component c) 
	{
		String ST_NamePara1 = "main_";
		String ST_NamePara2 = "detail_";
		String ST_NamePara3 = "paytype_";
		String ST_Name1=new String("");
		String ST_Name2=new String("");
		String ST_Name3=new String("");
		String ST_Value1=new String("");
		String ST_Value2=new String("");
		String ST_Value3=new String("");
		Vector Vector_overall=new Vector();
		Hashtable Hashtable_PayType=new Hashtable();
		Hashtable Hashtable_prn=new Hashtable();
		Vector Vector_temp=new Vector();
		String ST_TestName=new String("");
		String ST_TestValue=new String("");

		for (i_count=0;;i_count++){
			ST_Name1=ST_NamePara1+i_count;
			ST_Value1=getParameter(ST_Name1);
			if (ST_Value1!=null) Vector_overall.add(ST_Value1);
			else break;
		}
		
		Vector_temp=new Vector();
		for (j_count=0;;j_count++){
			ST_TestName=ST_NamePara2+j_count+"_0";
			ST_TestValue=getParameter(ST_TestName);
			if (ST_TestValue==null) break;
			for (k_count=0;;k_count++){
				ST_Name2=ST_NamePara2+j_count+"_"+k_count;
				ST_Value2=getParameter(ST_Name2);
				if (ST_Value2!=null) Vector_temp.add(ST_Value2);
				else break;
			}
		}

		Vector Vector_element;
		String ST_element;
		for (int j=0;j<(Vector_temp.size()/7);j++){
			Vector_element=new Vector();
			int ii=7*j;
			for (int i=(7*j);i<(7*j+7);i++){
				ST_element=new String("");
				ST_element=(String)Vector_temp.elementAt(ii++);
				Vector_element.add(ST_element);
			}
			Hashtable_prn.put(new Integer(j),Vector_element);
		}

		Vector_temp=new Vector();
		for (j_count=0;;j_count++){
			ST_TestName=ST_NamePara3+j_count+"_0";
			ST_TestValue=getParameter(ST_TestName);
			if (ST_TestValue==null) break;
			for (k_count=0;;k_count++){
				ST_Name3=ST_NamePara3+j_count+"_"+k_count;
				ST_Value3=getParameter(ST_Name3);
				if (ST_Value3!=null) Vector_temp.add(ST_Value3);
				else break;
			}
		}
		
		for (int j=0;j<(Vector_temp.size()/2);j++){
			Vector_element=new Vector();
			int ii=2*j;
			for (int i=(2*j);i<(2*j+2);i++){
				ST_element=new String("");
				ST_element=(String)Vector_temp.elementAt(ii++);
				Vector_element.add(ST_element);
			}
			Hashtable_PayType.put(new Integer(j),Vector_element);
		}

		PrintTable PrintTable_Tmp=new PrintTable();
	  BufferedImage image = new BufferedImage(100,100, BufferedImage.TYPE_INT_RGB);
	  Graphics g = image.getGraphics();
		
	  Vector Vector_String=new Vector();
	  Vector Vector_XPosition=new Vector();
	  Vector Vector_YPosition=new Vector();
	  Vector Vector_Line=new Vector();
	  //double[] d_line={0,0,0,0};
	  double xstart=0;
	  double xend=0;
	  double ystart=0;
	  double yend=0;
	  double d_XPosition=0;
	  double d_YPosition=0;
	  LineObj LineObj_Tmp;

	  LineObj_Tmp=new LineObj();//-
	  xstart=30;
	  ystart=35;
	  xend=180;
	  yend=35; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=30;
	  ystart=35;
	  xend=30;
	  yend=45; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//-
	  xstart=30;
	  ystart=45;
	  xend=180;
	  yend=45; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  LineObj_Tmp=new LineObj();//|
	  xstart=180;
	  ystart=45;
	  xend=180;
	  yend=35; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=70;
	  ystart=35;
	  xend=70;
	  yend=45; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=110;
	  ystart=35;
	  xend=110;
	  yend=45; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  LineObj_Tmp=new LineObj();//|
	  xstart=125;
	  ystart=35;
	  xend=125;
	  yend=45; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=140;
	  ystart=35;
	  xend=140;
	  yend=45; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  LineObj_Tmp=new LineObj();//|
	  xstart=160;
	  ystart=35;
	  xend=160;
	  yend=45; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  Vector_String.add("润迅概念连锁销售有限公司销售票据");
		//Vector_String.add("交易日期:");
		Vector_String.add("交易号:");
		//Vector_String.add("营业员号:");
		Vector_String.add("交易日期:");
		Vector_String.add("店面号:");
		Vector_String.add("商品条码");
		Vector_String.add("名称");
		Vector_String.add("单位");
		Vector_String.add("数量");
		Vector_String.add("价格");
	  Vector_String.add("金额");

	  d_XPosition=70;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=35;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=83;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=130;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=40;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=85;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=113;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=128;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=146;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=165;
		Vector_XPosition.add(new Float(d_XPosition));
	
	  d_YPosition=25;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=31;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=31;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=31;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=40;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=40;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=40;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=40;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=40;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=40;	
		Vector_YPosition.add(new Float(d_YPosition));

	  String ST_BillId=new String("");
	  String ST_OutDate=new String("");
	  String ST_OutLocation=new String("");
	  String ST_InLocation=new String("");
	  String ST_Reson=new String("");
	  String ST_Operator=new String("");
	  String ST_Poster=new String("");
	  String ST_TranDate=new String("");
	  String ST_TranSite=new String("");
  
		ST_BillId=(String)Vector_overall.elementAt(0);   				//交易单号
	  ST_TranDate=(String)Vector_overall.elementAt(1);        //交易日期       
	  ST_Operator=(String)Vector_overall.elementAt(2);       	//营业员号
	  ST_TranSite=(String)Vector_overall.elementAt(3);   			//店面号
		
		Vector_String.add(ST_BillId);
		Vector_String.add(ST_TranDate);
		//Vector_String.add(ST_Operator);
		Vector_String.add(ST_TranSite);
		

		d_XPosition=50;	
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=100;	
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=142;	
		Vector_XPosition.add(new Float(d_XPosition));
		//d_XPosition=125;	
		//Vector_XPosition.add(new Float(d_XPosition));
		d_YPosition=31;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=31;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=31;	
		Vector_YPosition.add(new Float(d_YPosition));
		//d_YPosition=25;	
		//Vector_YPosition.add(new Float(d_YPosition));
				
		String ST_BarCode=new String(""); 			//商品条码
		String ST_Name=new String("");					//名称
		String ST_Unit=new String("");					//单位
		Integer Int_Qty=new Integer(0);					//数量Integer
		Float F_SinPrice=new Float(0);  		  	//价格Float
		Float F_Amount=new Float(0);   				  //金额Float
		Integer Int_QtyTotal=new Integer(0);    //数量合计Integer
		Float F_AmountTotal=new Float(0); 			//金额合计Float
		String ST_Qty=new String("");						//数量String
		String ST_SinPrice=new String("");			//价格String
		String ST_Amount=new String("");				//金额String
	  String ST_QtyTotal=new String("");			//数量合计String
		String ST_AmountTotal=new String("");		//金额合计String
		String ST_Currency=new String("");			//币种
		//String ST_PayType=new String("");			//付款方式
		int i_Qty=0;
		double d_Amount=0;
		int i_QtyTotal=0;
		double d_AmountTotal=0;

	  xstart=30;
	  xend=180;
	  ystart=45;
	  yend=55;
	  d_XPosition=35;
	  d_YPosition=50;

	  for (int i=0;i<Hashtable_prn.size();i++){
	    Vector_element=new Vector();
	  	Vector_element=(Vector)Hashtable_prn.get(new Integer(i));
	  	ST_BarCode=(String)Vector_element.elementAt(0);
	  	ST_Name=(String)Vector_element.elementAt(1);
	  	ST_Unit=(String)Vector_element.elementAt(2);
	  	ST_Qty=(String)Vector_element.elementAt(3);
	  	ST_SinPrice=(String)Vector_element.elementAt(4);
	  	ST_Amount=(String)Vector_element.elementAt(5);
	  	ST_Currency=(String)Vector_element.elementAt(6);
	  	
	  	Int_Qty=new Integer(ST_Qty);
	  	F_SinPrice=new Float(ST_SinPrice);
	  	F_Amount=new Float(ST_Amount);

	  	d_Amount=F_Amount.doubleValue();
	  	ST_Amount=F_Amount.toString();
	  	i_Qty=Int_Qty.intValue();
	  	ST_Qty=Int_Qty.toString();
	  	ST_SinPrice=F_SinPrice.toString();
	  	  	  	
	  	i_QtyTotal+=i_Qty;
	  	d_AmountTotal+=d_Amount;

			Vector_String.add(ST_BarCode);
			Vector_String.add(ST_Name);
			Vector_String.add(ST_Unit);
			Vector_String.add(ST_Qty);
			Vector_String.add(ST_SinPrice);
			Vector_String.add(ST_Amount);

		  LineObj_Tmp=new LineObj();//|
		  xstart=30;
		  xend=30;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
	
		  LineObj_Tmp=new LineObj();//|
		  xstart=70;
		  xend=70;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
	
		  LineObj_Tmp=new LineObj();//|
		  xstart=110;
		  xend=110;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
		
		  LineObj_Tmp=new LineObj();//|
		  xstart=125;
		  xend=125;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
	
		  LineObj_Tmp=new LineObj();//|
		  xstart=140;
		  xend=140;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
		
		  LineObj_Tmp=new LineObj();//|
		  xstart=160;
		  xend=160;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
	
		  LineObj_Tmp=new LineObj();//|
		  xstart=180;
		  xend=180;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
	
		  LineObj_Tmp=new LineObj();//-
		  xstart=30;
		  xend=180;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(yend),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
		  
			d_XPosition=35;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=75;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=115;
			Vector_XPosition.add(new Float(d_XPosition));
			d_XPosition=130;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=145;
			Vector_XPosition.add(new Float(d_XPosition));
			d_XPosition=165;
			Vector_XPosition.add(new Float(d_XPosition));

			d_YPosition=(ystart+yend)/2;	
			Vector_YPosition.add(new Float(d_YPosition));
			d_YPosition=(ystart+yend)/2;	
			Vector_YPosition.add(new Float(d_YPosition));
			d_YPosition=(ystart+yend)/2;	
			Vector_YPosition.add(new Float(d_YPosition));
			d_YPosition=(ystart+yend)/2;	
			Vector_YPosition.add(new Float(d_YPosition));
			d_YPosition=(ystart+yend)/2;	
			Vector_YPosition.add(new Float(d_YPosition));
			d_YPosition=(ystart+yend)/2;	
			Vector_YPosition.add(new Float(d_YPosition));
	
		  ystart+=10;
		  yend+=10;
		}
		ST_QtyTotal=Integer.toString(i_QtyTotal);
		ST_AmountTotal=Double.toString(d_AmountTotal);
	  Vector_String.add("合计:");
	  Vector_String.add(ST_QtyTotal);
	  Vector_String.add(ST_AmountTotal);
	  d_XPosition=113;
	  Vector_XPosition.add(new Float(d_XPosition));
	  d_XPosition=128;
	  Vector_XPosition.add(new Float(d_XPosition));  
	  d_XPosition=165;
	  Vector_XPosition.add(new Float(d_XPosition));  
	  d_YPosition=yend;
	  Vector_YPosition.add(new Float(d_YPosition));
	  Vector_YPosition.add(new Float(d_YPosition));
	  Vector_YPosition.add(new Float(d_YPosition));
	
		yend+=5;

	 /* Vector_String.add("付款情况:");
	  Vector_String.add("币种:");
	  Vector_String.add(ST_Currency);
	  d_XPosition=35;
	  Vector_XPosition.add(new Float(d_XPosition));  
	  d_XPosition=80;
	  Vector_XPosition.add(new Float(d_XPosition));  
	  d_XPosition=90;
	  Vector_XPosition.add(new Float(d_XPosition));  
	  d_YPosition=yend;
	  Vector_YPosition.add(new Float(d_YPosition));  
	  Vector_YPosition.add(new Float(d_YPosition));  
	  Vector_YPosition.add(new Float(d_YPosition));  
  
	  LineObj_Tmp=new LineObj();//-
	  xstart=88;
	  xend=105;
	  LineObj_Tmp.setAll(new Float(xstart),new Float(yend+2.5),new Float(xend),new Float(yend+2.5));
	  Vector_Line.add(LineObj_Tmp);
	  
		yend+=7;
		
	  Vector_String.add("付款方式:");
	  Vector_String.add("金额:");
		d_XPosition=35;
	  Vector_XPosition.add(new Float(d_XPosition));  
	  d_XPosition=80;
	  Vector_XPosition.add(new Float(d_XPosition));  
		d_YPosition=yend;
	  Vector_YPosition.add(new Float(d_YPosition));  
	  Vector_YPosition.add(new Float(d_YPosition));  
	
	  String ST_Money=new String("");
	  String ST_PayType=new String("");
	  Float F_Money=new Float(0);
	  Vector Vector_temp1;

	  for (int i=0;i<Hashtable_PayType.size();i++){
			Vector_temp1=new Vector();
			Vector_temp1=(Vector)Hashtable_PayType.get(new Integer(i));
			ST_PayType=(String)Vector_temp1.elementAt(0);
			ST_Money=(String)Vector_temp1.elementAt(1);
			F_Money=new Float(ST_Money);
	
			Vector_String.add(ST_PayType);
	  	Vector_String.add(ST_Money);
	  	d_XPosition=55;
	  	Vector_XPosition.add(new Float(d_XPosition));  
	  	d_XPosition=90;
	  	Vector_XPosition.add(new Float(d_XPosition));  
	  	d_YPosition=yend;
	  	Vector_YPosition.add(new Float(d_YPosition));  
	  	Vector_YPosition.add(new Float(d_YPosition)); 

		  LineObj_Tmp=new LineObj();//-
		  xstart=53;
		  xend=65;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(yend+2.5),new Float(xend),new Float(yend+2.5));
		  Vector_Line.add(LineObj_Tmp);
	    	
		  LineObj_Tmp=new LineObj();//-
		  xstart=88;
		  xend=105;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(yend+2.5),new Float(xend),new Float(yend+2.5));
		  Vector_Line.add(LineObj_Tmp);
	  
	  	yend+=10;
	  }
	  */
	  
	  
	  String tran_memo = "我们的承诺";
	  
	  Vector_String.add(tran_memo);
	  d_XPosition=60;
	  Vector_XPosition.add(new Float(d_XPosition));  
	  d_YPosition=yend;
	  Vector_YPosition.add(new Float(d_YPosition));  
	  
	  LineObj_Tmp=new LineObj();//-
	  xstart=55;
	  xend=83;
	  LineObj_Tmp.setAll(new Float(xstart),new Float(yend+1.5),new Float(xend),new Float(yend+1.5));
	  Vector_Line.add(LineObj_Tmp);
	  
	  
	  tran_memo = "1、本公司所售产品均属原装正货;赠品不参与保修。";
	  Vector_String.add(tran_memo);
	  tran_memo = "2、手机售出七天内，如出现质量问题，在商品及包装完整无损的情况下，予以退换;";
	  						//售出十五天内，在商品及包装完整无损的情况下，予以退换；手机外观磨损及一
	  						//切人为损坏因素不在包换的范围之内
	  Vector_String.add(tran_memo);
	  tran_memo = "售出十五天内，在商品及包装完整无损的情况下，予以退换；手机外观磨损及一";
	  
	  Vector_String.add(tran_memo);
	  tran_memo = "切人为损坏因素不在包换的范围之内。";
	  Vector_String.add(tran_memo);
	  tran_memo = "3、手机自售出之日起一年保修，电池六个月保修，充电器一个月保修。";
	  Vector_String.add(tran_memo);
	  
	  
	  d_XPosition=35;
	  Vector_XPosition.add(new Float(d_XPosition));  
	  
	  Vector_XPosition.add(new Float(d_XPosition));  
	  Vector_XPosition.add(new Float(d_XPosition+5));  
	  Vector_XPosition.add(new Float(d_XPosition+5));  
	  Vector_XPosition.add(new Float(d_XPosition));  
	  
	  for(int kk = 0;kk<5;kk++){
		  yend += 5;
		  d_YPosition=yend;
		  Vector_YPosition.add(new Float(d_YPosition));  
	  }
	  
	  LineObj_Tmp=new LineObj();//-
	  xstart=35;
	  xend=175;
	  LineObj_Tmp.setAll(new Float(xstart),new Float(yend+2.5),new Float(xend),new Float(yend+2.5));
	  Vector_Line.add(LineObj_Tmp);
	  
	  
	  
	  
	  Vector_String.add("收款人：");
	  Vector_String.add("填票人：" + ST_Operator);
	  
	  d_XPosition=35;
	  Vector_XPosition.add(new Float(d_XPosition));  
	  d_XPosition=95;
	  Vector_XPosition.add(new Float(d_XPosition));  
	  
	  yend += 10;
	  d_YPosition=yend;
	  Vector_YPosition.add(new Float(d_YPosition));  
	  Vector_YPosition.add(new Float(d_YPosition));  
	
	  PrintTable_Tmp.setPrintData(Vector_String);
	  PrintTable_Tmp.setXPosition(Vector_XPosition);
	  PrintTable_Tmp.setYPosition(Vector_YPosition);
	  PrintTable_Tmp.setLine(Vector_Line);
		PrintTable_Tmp.BeginPrint(g);
	}
}
