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

public class loss extends Applet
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
		   lossComponents(loss.this);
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
		    lossComponents(button1);
		    }
		}

	//java.awt.TextField textField1 = new java.awt.TextField();
	//}}
	int i_count = 0 ;
	int j_count = 0 ;
	int k_count = 0 ;
	public void lossComponents(Component c) 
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
		for (int j=0;j<(Vector_temp.size()/5);j++){
			Vector_element=new Vector();
			int ii=j*5;
			for (int i=(5*j);i<(5*j+5);i++){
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
	  xstart=60;
	  ystart=35;
	  xend=60;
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
	
	  Vector_String.add("损 益 单");
		Vector_String.add("损益单号:");
		Vector_String.add("记帐时间:");
		Vector_String.add("条码");
		Vector_String.add("名称");
		Vector_String.add("单位");
		Vector_String.add("数量");
		Vector_String.add("原因");
	  
	  d_XPosition=100;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=35;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=110;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=40;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=80;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=113;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=128;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=155;
		Vector_XPosition.add(new Float(d_XPosition));
	
	  d_YPosition=25;	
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
	
	  String ST_BillId=new String("");
	  String ST_Date=new String("");
	  String ST_Operator=new String("");
	  ST_BillId=(String)Vector_overall.elementAt(0);        //损益单号
	  ST_Date=(String)Vector_overall.elementAt(1);       		//记帐时间
	  ST_Operator=(String)Vector_overall.elementAt(2);   		//制单人
	  
	  Vector_String.add(ST_BillId);
		Vector_String.add(ST_Date);
	
		d_XPosition=50;	
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=125;	
		Vector_XPosition.add(new Float(d_XPosition));
		d_YPosition=31;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=31;	
		Vector_YPosition.add(new Float(d_YPosition));
			
		String ST_BarCode=new String(""); 			//条码
		String ST_Name=new String("");					//名称
		String ST_Unit=new String("");					//单位
		Integer Int_Qty=new Integer(0);					//数量Integer
		String ST_Qty=new String("");						//数量String
	  String ST_Reson=new String("");         //原因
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
	  	Int_Qty=new Integer(ST_Qty);
	    ST_Reson=(String)Vector_element.elementAt(4);
	
			Vector_String.add(ST_BarCode);
			Vector_String.add(ST_Name);
			Vector_String.add(ST_Unit);
			Vector_String.add(ST_Qty);
			Vector_String.add(ST_Reson);
	
		  LineObj_Tmp=new LineObj();//|
		  xstart=30;
		  xend=30;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
	
		  LineObj_Tmp=new LineObj();//|
		  xstart=60;
		  xend=60;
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
			d_XPosition=65;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=115;
			Vector_XPosition.add(new Float(d_XPosition));
			d_XPosition=130;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=145;
			Vector_XPosition.add(new Float(d_XPosition));
	
			d_YPosition=(ystart+yend)/2;	
			Vector_YPosition.add(new Float(d_YPosition));
			Vector_YPosition.add(new Float(d_YPosition));
			Vector_YPosition.add(new Float(d_YPosition));
			Vector_YPosition.add(new Float(d_YPosition));
			Vector_YPosition.add(new Float(d_YPosition));
	
		  ystart+=10;
		  yend+=10;
		}
	  Vector_String.add("损益部门签字:");
	  Vector_String.add("财务印:");
	  Vector_String.add("制单人:");
	  Vector_String.add(ST_Operator);
	
	  d_XPosition=35;
	  Vector_XPosition.add(new Float(d_XPosition));
	  d_XPosition=85;
	  Vector_XPosition.add(new Float(d_XPosition));  
	  d_XPosition=143;
	  Vector_XPosition.add(new Float(d_XPosition));  
	  d_XPosition=155;
	  Vector_XPosition.add(new Float(d_XPosition));  
	  d_YPosition=yend;
	  Vector_YPosition.add(new Float(d_YPosition));
	  Vector_YPosition.add(new Float(d_YPosition));
	  Vector_YPosition.add(new Float(d_YPosition));
	  Vector_YPosition.add(new Float(d_YPosition));
	
		PrintTable_Tmp.setPrintData(Vector_String);
	  PrintTable_Tmp.setXPosition(Vector_XPosition);
	  PrintTable_Tmp.setYPosition(Vector_YPosition);
	  PrintTable_Tmp.setLine(Vector_Line);
		PrintTable_Tmp.BeginPrint(g);
	}
}
