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

public class orderform extends Applet
{
	public void init()
	{
		setLayout(null);
		setForeground(java.awt.Color.black);
		setSize(1200,25);
		//button1.setLabel(charType.UnicodeToGB("打dddd")); //打印(F9)
		setFont(new Font("SimSun",1,10));
		button1.setFont(new Font("SimSun",1,10));
		button1.setLabel("Print(F9)");//打印(F9)
		add(button1);
		button1.setBackground(java.awt.Color.lightGray);
		button1.setBounds(1,1,96,24);
		//add(textField1);
		//textField1.setBounds(252,0,240,24);
		//textField1.setText("无所事事");

		SymKey aSymKey = new SymKey();
		button1.addKeyListener(aSymKey);

	  button1.addActionListener(new ActionListener() {
		   public void actionPerformed(ActionEvent event) {
		   orderformComponents(orderform.this);
		   }
	  });
		//}}
	}
	
	//{{DECLARE_CONTROLS
	java.awt.Button button1 = new java.awt.Button();

	class SymKey extends java.awt.event.KeyAdapter{
		public void keyReleased(java.awt.event.KeyEvent event){
			Object object = event.getSource();
			if (object == button1) 
				button1_KeyReleased(event);
			}
		}

	void button1_KeyReleased(java.awt.event.KeyEvent event){
		if ((event.getKeyCode()==java.awt.event.KeyEvent.VK_F9)||(event.getKeyCode()==java.awt.event.KeyEvent.VK_ENTER)) {
		    orderformComponents(button1);
		    }
		}

	//java.awt.TextField textField1 = new java.awt.TextField();
	//}}
	int i_count = 0 ;
	int j_count = 0 ;
	int k_count = 0 ;
	public void orderformComponents(Component c) 
	{
		String ST_NamePara1 = "main_";
		String ST_NamePara2 = "detail_";
		String ST_Name1=new String("");
		String ST_Name2=new String("");
		String ST_Value1=new String("");
		String ST_Value2=new String("");
		Vector Vector_overall=new Vector();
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
		for (int j=0;j<(Vector_temp.size()/6);j++){
			Vector_element=new Vector();
			int ii=j*6;
			for (int i=(6*j);i<(6*j+6);i++){
				ST_element=new String("");
				ST_element=(String)Vector_temp.elementAt(ii++);
				Vector_element.add(ST_element);
			}
			Hashtable_prn.put(new Integer(j),Vector_element);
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
	  ystart=50;
	  xend=180;
	  yend=50; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=30;
	  ystart=50;
	  xend=30;
	  yend=60; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//-
	  xstart=30;
	  ystart=60;
	  xend=180;
	  yend=60; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=180;
	  ystart=60;
	  xend=180;
	  yend=50; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=70;
	  ystart=50;
	  xend=70;
	  yend=60; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=85;
	  ystart=50;
	  xend=85;
	  yend=60; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=110;
	  ystart=50;
	  xend=110;
	  yend=60; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=130;
	  ystart=50;
	  xend=130;
	  yend=60; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=150;
	  ystart=50;
	  xend=150;
	  yend=60;
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
		  
	  Vector_String.add("CMC 采 购 定 单");
		Vector_String.add("制单人:");
		Vector_String.add("单号:");
		Vector_String.add("到货日期:");
		Vector_String.add("到货仓库:");
		Vector_String.add("供货商:");
		Vector_String.add("其它说明:");
	
		Vector_String.add("品类名称");
		Vector_String.add("单位");
		Vector_String.add("单价");
		Vector_String.add("数量");
		Vector_String.add("价格保护");
		Vector_String.add("备注");
	  
	  d_XPosition=90;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=35;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=110;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=35;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=110;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=35;
		Vector_XPosition.add(new Float(d_XPosition));
	  d_XPosition=110;
		Vector_XPosition.add(new Float(d_XPosition));
		
		d_XPosition=45;  //title
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=75;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=92;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=116;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=132;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=160;
		Vector_XPosition.add(new Float(d_XPosition));
	
	  d_YPosition=25;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=31;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=31;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=37;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=37;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=43;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=43;	
		Vector_YPosition.add(new Float(d_YPosition));
	
		d_YPosition=55;	 //title
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=55;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=55;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=55;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=55;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=55;	
		Vector_YPosition.add(new Float(d_YPosition));
	
	  String ST_Operator=new String("");
	  String ST_BillId=new String("");
	  String ST_Date=new String("");
	  String ST_SupplyId=new String("");
	  String ST_SupplyName=new String("");
	  String ST_Explain=new String("");
	  
	  ST_Operator=(String)Vector_overall.elementAt(0);     //制单人
	  ST_BillId=(String)Vector_overall.elementAt(1);       //单号
	  ST_Date=(String)Vector_overall.elementAt(2);   			 //到货日期
	  ST_SupplyId=(String)Vector_overall.elementAt(3);     //到货仓库
	  ST_SupplyName=(String)Vector_overall.elementAt(4);   //供货商
	  ST_Explain=(String)Vector_overall.elementAt(5);      //其它说明
	  
	  Vector_String.add(ST_Operator);
	  Vector_String.add(ST_BillId);
	  Vector_String.add(ST_Date);
	  Vector_String.add(ST_SupplyId);
	  Vector_String.add(ST_SupplyName);
	  Vector_String.add(ST_Explain);
	  
		d_XPosition=48;	
		Vector_XPosition.add(new Float(d_XPosition));  
		d_XPosition=120;	
		Vector_XPosition.add(new Float(d_XPosition));  	
		d_XPosition=55;	
		Vector_XPosition.add(new Float(d_XPosition));  
		d_XPosition=130;	
		Vector_XPosition.add(new Float(d_XPosition));  	
		d_XPosition=55;	
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=130;	
		Vector_XPosition.add(new Float(d_XPosition));
		
		d_YPosition=31;	
		Vector_YPosition.add(new Float(d_YPosition));  
		d_YPosition=31;	
		Vector_YPosition.add(new Float(d_YPosition));  
		d_YPosition=37;	
		Vector_YPosition.add(new Float(d_YPosition));  
		d_YPosition=37;	
		Vector_YPosition.add(new Float(d_YPosition));  
		d_YPosition=43;	
		Vector_YPosition.add(new Float(d_YPosition));  
		d_YPosition=43;	
		Vector_YPosition.add(new Float(d_YPosition));  
	    
		String ST_Name=new String("");					//品类名称
		String ST_Unit=new String("");      		//单位
		Float F_SinPrice=new Float(0);					//单价Float
		Integer Int_Qty=new Integer(0);					//数量Integer
		Float F_Protect=new Float(0);						//保护价格Float
	  String ST_Memo=new String("");    	    //备注
	  
	  String ST_SinPrice=new String("");      //单价String
	  String ST_Qty=new String("");						//数量String
	  String ST_Protect=new String("");       //保护价格String
	  xstart=30;
	  xend=180;
	  ystart=60;
	  yend=70;
	  d_XPosition=35;
	  d_YPosition=50;
	
	  for (int i=0;i<Hashtable_prn.size();i++){
	    Vector_element=new Vector();
	  	Vector_element=(Vector)Hashtable_prn.get(new Integer(i));
	  	ST_Name=(String)Vector_element.elementAt(0);
	  	ST_Unit=(String)Vector_element.elementAt(1);
	  	ST_SinPrice=(String)Vector_element.elementAt(2);
	  	ST_Qty=(String)Vector_element.elementAt(3);
	  	ST_Protect=(String)Vector_element.elementAt(4);
	  	ST_Memo=(String)Vector_element.elementAt(5);
	  	
		  Int_Qty=new Integer(ST_Qty);
		  F_SinPrice=new Float(ST_SinPrice);
		  F_Protect=new Float(ST_Protect);

			Vector_String.add(ST_Name);
			Vector_String.add(ST_Unit);
		  Vector_String.add(ST_SinPrice);
			Vector_String.add(ST_Qty);
			Vector_String.add(ST_Protect);
			Vector_String.add(ST_Memo);
	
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
		  xstart=85;
		  xend=85;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
	
		  LineObj_Tmp=new LineObj();//|
		  xstart=110;
		  xend=110;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
		
		  LineObj_Tmp=new LineObj();//|
		  xstart=130;
		  xend=130;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
	
		  LineObj_Tmp=new LineObj();//|
		  xstart=150;
		  xend=150;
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
	
			d_XPosition=34;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=75;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=92;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=115;
			Vector_XPosition.add(new Float(d_XPosition));
			d_XPosition=135;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=152;
			Vector_XPosition.add(new Float(d_XPosition));	
	
			d_YPosition=(ystart+yend)/2;	
			Vector_YPosition.add(new Float(d_YPosition));
			Vector_YPosition.add(new Float(d_YPosition));
			Vector_YPosition.add(new Float(d_YPosition));
			Vector_YPosition.add(new Float(d_YPosition));
			Vector_YPosition.add(new Float(d_YPosition));
			Vector_YPosition.add(new Float(d_YPosition));
			
		  ystart+=10;
		  yend+=10;
		}
	  Vector_String.add("打印日期:");
	  Date Date_Tmp=new Date();
	  String ST_PrintDate=new String("");
	  ST_PrintDate=PrintTable_Tmp.DatetoString(Date_Tmp,13);
	  Vector_String.add(ST_PrintDate);
	
	  d_XPosition=135;
	  Vector_XPosition.add(new Float(d_XPosition));
	  d_XPosition=150;
	  Vector_XPosition.add(new Float(d_XPosition));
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
