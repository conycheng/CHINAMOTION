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

public class spare_register extends Applet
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
		   spare_registerComponents(spare_register.this);
		   }
	  });
		//}}
	}
	
	//{{DECLARE_CONTROLS
	java.awt.Button button1 = new java.awt.Button();
	//java.awt.TextField textField1 = new java.awt.TextField();
	//}}

	class SymKey extends java.awt.event.KeyAdapter{
		public void keyReleased(java.awt.event.KeyEvent event){
			Object object = event.getSource();
			if (object == button1) 
				button1_KeyReleased(event);
			}
		}

	void button1_KeyReleased(java.awt.event.KeyEvent event){
		if ((event.getKeyCode()==java.awt.event.KeyEvent.VK_F9)||(event.getKeyCode()==java.awt.event.KeyEvent.VK_ENTER)) {
		    spare_registerComponents(button1);
		    }
		}

	int i_count = 0 ;
	int j_count = 0 ;
	int k_count = 0 ;
	public void spare_registerComponents(Component c) 
	{
		String ST_NamePara1 = "main_";
		String ST_Name1=new String("");
		String ST_Value1=new String("");
		Vector Vector_prn=new Vector();

		for (i_count=0;;i_count++){
			ST_Name1=ST_NamePara1+i_count;
			ST_Value1=getParameter(ST_Name1);
			if (ST_Value1!=null) Vector_prn.add(ST_Value1);
			else break;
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
	  yend=75; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  LineObj_Tmp=new LineObj();//-
	  xstart=30;
	  ystart=75;
	  xend=180;
	  yend=75; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=180;
	  ystart=75;
	  xend=180;
	  yend=35; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//-
	  xstart=30;
	  ystart=45;
	  xend=180;
	  yend=45; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//-
	  xstart=30;
	  ystart=55;
	  xend=180;
	  yend=55; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  LineObj_Tmp=new LineObj();//-
	  xstart=30;
	  ystart=65;
	  xend=180;
	  yend=65; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	    
	  LineObj_Tmp=new LineObj();//|
	  xstart=55;
	  ystart=35;
	  xend=55;
	  yend=75; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=105;
	  ystart=35;
	  xend=105;
	  yend=75; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  LineObj_Tmp=new LineObj();//|
	  xstart=130;
	  ystart=35;
	  xend=130;
	  yend=75; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  Vector_String.add("备 机 借 用 登 记 表");
		Vector_String.add("单号:");
		Vector_String.add("营业员号:");
		Vector_String.add("店面ID:");
		Vector_String.add("商品条码:");
		Vector_String.add("商品名称:");
		Vector_String.add("原因:");
		Vector_String.add("借用日期:");
		Vector_String.add("归还日期:");
	  Vector_String.add("押金:");
	  Vector_String.add("借用人:");
	  Vector_String.add("备注:");

	  d_XPosition=80;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=35;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=88;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=127;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=35;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=108;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=35;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=108;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=35;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=108;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=35;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=108;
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
		d_YPosition=50;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=50;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=60;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=60;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=70;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=70;	
		Vector_YPosition.add(new Float(d_YPosition));
	
		Vector_String.add(Vector_prn.elementAt(0));
		Vector_String.add(Vector_prn.elementAt(1));
		Vector_String.add(Vector_prn.elementAt(2));
		Vector_String.add(Vector_prn.elementAt(3));
		Vector_String.add(Vector_prn.elementAt(4));
		Vector_String.add(Vector_prn.elementAt(5));
		Vector_String.add(Vector_prn.elementAt(6));
		Vector_String.add(Vector_prn.elementAt(7));
		Vector_String.add(Vector_prn.elementAt(8));
		Vector_String.add(Vector_prn.elementAt(9));
		Vector_String.add(Vector_prn.elementAt(10));
		
		d_XPosition=43;
		Vector_XPosition.add(new Float(d_XPosition));	
		d_XPosition=103;
		Vector_XPosition.add(new Float(d_XPosition));	
		d_XPosition=140;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=58;
		Vector_XPosition.add(new Float(d_XPosition));	
		d_XPosition=133;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=58;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=133;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=58;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=133;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=58;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=133;
		Vector_XPosition.add(new Float(d_XPosition));
		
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
		d_YPosition=50;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=50;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=60;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=60;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=70;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=70;	
		Vector_YPosition.add(new Float(d_YPosition));
		
		PrintTable_Tmp.setPrintData(Vector_String);
	  PrintTable_Tmp.setXPosition(Vector_XPosition);
	  PrintTable_Tmp.setYPosition(Vector_YPosition);
	  PrintTable_Tmp.setLine(Vector_Line);
		PrintTable_Tmp.BeginPrint(g);
	}
}
