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

public class move extends Applet
{
	public static int iNoOfPage = 7;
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
		   moveComponents(move.this);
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
		    moveComponents(button1);
		    }
		}

	//java.awt.TextField textField1 = new java.awt.TextField();
	//}}
	int i_count = 0 ;
	int j_count = 0 ;
	int k_count = 0 ;
	public void moveComponents(Component c) 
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
		
		int i_Tmp_j;
		int i_TotalPage;
		int i_TmpValues1;
		String ST_BillId=new String("");
	  String ST_OutDate=new String("");
	  String ST_OutLocation=new String("");
	  String ST_InLocation=new String("");
	  String ST_Reson=new String("");
	  String ST_Operator=new String("");
	  String ST_Poster=new String("");

  i_TotalPage = (Hashtable_prn.size()-1)/iNoOfPage;
 
  for (int i_page=0;i_page<=(Hashtable_prn.size()-1)/iNoOfPage;i_page++){
	//for (int i_page=0;i_page<Hashtable_prn.size();i_page++){
	  Vector_String=new Vector();
	  Vector_XPosition=new Vector();
	  Vector_YPosition=new Vector();
	  Vector_Line=new Vector();
	  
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
	  xstart=65;
	  ystart=50;
	  xend=65;
	  yend=60; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=120;
	  ystart=50;
	  xend=120;
	  yend=60; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=135;
	  ystart=50;
	  xend=135;
	  yend=60; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=155;
	  ystart=50;
	  xend=155;
	  yend=60; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  Vector_String.add("CMC 调 拔 单");
		Vector_String.add("调拨单号:");
		Vector_String.add("调出时间:");
		Vector_String.add("调出地点:");
		Vector_String.add("调入地点:");
		Vector_String.add("调拔原因:");
	
		Vector_String.add("条码");
		Vector_String.add("名称");
		Vector_String.add("单位");
		Vector_String.add("数量");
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
	
		d_XPosition=45;  //title
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=88;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=123;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=141;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=164;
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

	  ST_BillId=(String)Vector_overall.elementAt(0);        //调拔单号         
	  ST_OutDate=(String)Vector_overall.elementAt(1);       //调出时间    
	  ST_OutLocation=(String)Vector_overall.elementAt(2);   //调出地点
	  ST_InLocation=(String)Vector_overall.elementAt(3);    //调入地点
	  ST_Reson=(String)Vector_overall.elementAt(4);       	//调拔原因
	  ST_Operator=(String)Vector_overall.elementAt(5);      //制单人
	  ST_Poster=(String)Vector_overall.elementAt(6);      	//送货人
	  
	  Vector_String.add(ST_BillId);
	  Vector_String.add(ST_OutDate);
	  Vector_String.add(ST_OutLocation);
	  Vector_String.add(ST_InLocation);
	  Vector_String.add(ST_Reson);
	  
		d_XPosition=55;	
		Vector_XPosition.add(new Float(d_XPosition));  
		d_XPosition=130;	
		Vector_XPosition.add(new Float(d_XPosition));  	
		d_XPosition=55;	
		Vector_XPosition.add(new Float(d_XPosition));  
		d_XPosition=130;	
		Vector_XPosition.add(new Float(d_XPosition));  	
		d_XPosition=55;	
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
	    
		String ST_BarCode=new String("");		 		//条码
		String ST_Name=new String("");					//名称
		String ST_Unit=new String("");      		//单位
		Integer Int_Qty=new Integer(0);					//数量Integer
		String ST_Qty=new String("");						//数量String
	  String ST_Memo=new String("");    	    //备注
	  xstart=30;
	  xend=180;
	  ystart=60;
	  yend=70;
	  d_XPosition=35;
	  d_YPosition=30;

		i_Tmp_j = iNoOfPage*i_page;
	  i_TmpValues1 = i_Tmp_j+iNoOfPage ;

	  if (Hashtable_prn.size()<=iNoOfPage) i_TmpValues1 = Hashtable_prn.size();
	  else
				if ((i_Tmp_j+iNoOfPage)>Hashtable_prn.size()) i_TmpValues1 = Hashtable_prn.size();
	  
	  for (int i=i_Tmp_j;i<i_TmpValues1;i++){
	    Vector_element=new Vector();
	  	Vector_element=(Vector)Hashtable_prn.get(new Integer(i));
	  	ST_BarCode=(String)Vector_element.elementAt(0);
	  	ST_Name=(String)Vector_element.elementAt(1);
	  	ST_Unit=(String)Vector_element.elementAt(2);
	  	ST_Qty=(String)Vector_element.elementAt(3);
	  	ST_Memo=(String)Vector_element.elementAt(4);
	  	Int_Qty=new Integer(ST_Qty);
	
			Vector_String.add(ST_BarCode);
			Vector_String.add(ST_Name);
		  Vector_String.add(ST_Unit);
			Vector_String.add(ST_Qty);
			Vector_String.add(ST_Memo);
	
		  LineObj_Tmp=new LineObj();//|
		  xstart=30;
		  xend=30;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
	
		  LineObj_Tmp=new LineObj();//|
		  xstart=65;
		  xend=65;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
	
		  LineObj_Tmp=new LineObj();//|
		  xstart=120;
		  xend=120;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
	
		  LineObj_Tmp=new LineObj();//|
		  xstart=135;
		  xend=135;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
		
		  LineObj_Tmp=new LineObj();//|
		  xstart=155;
		  xend=155;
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
	
			d_XPosition=32;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=67;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=124;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=141;
			Vector_XPosition.add(new Float(d_XPosition));
			d_XPosition=157;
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

	  Vector_String.add("调出部门签字:");
	  Vector_String.add("调入部门签字:");
	  Vector_String.add("制表人:");
	  Vector_String.add(ST_Operator);
	  Vector_String.add("送货人:");
	  Vector_String.add(ST_Poster);

	  d_XPosition=35;
	  Vector_XPosition.add(new Float(d_XPosition));
	  d_XPosition=75;
	  Vector_XPosition.add(new Float(d_XPosition));
	  d_XPosition=115;
	  Vector_XPosition.add(new Float(d_XPosition));
	  d_XPosition=127;
	  Vector_XPosition.add(new Float(d_XPosition));
	  d_XPosition=145;
	  Vector_XPosition.add(new Float(d_XPosition));
	  d_XPosition=157;
	  Vector_XPosition.add(new Float(d_XPosition));
	  
	  d_YPosition=yend;
	  Vector_YPosition.add(new Float(d_YPosition));
	  Vector_YPosition.add(new Float(d_YPosition));
	  Vector_YPosition.add(new Float(d_YPosition));
	  Vector_YPosition.add(new Float(d_YPosition));
	  Vector_YPosition.add(new Float(d_YPosition));
	  Vector_YPosition.add(new Float(d_YPosition));

		Vector_String.add("共"+(i_TotalPage+1)+"页,第"+(i_page+1)+"页");
		d_XPosition=145;
	  Vector_XPosition.add(new Float(d_XPosition));
	  d_YPosition=yend+10;
	  Vector_YPosition.add(new Float(d_YPosition));
		
		PrintTable PrintTable_Tmp=new PrintTable();
	  BufferedImage image = new BufferedImage(100,100, BufferedImage.TYPE_INT_RGB);
	  Graphics g = image.getGraphics();
		PrintTable_Tmp.setPrintData(Vector_String);
	  PrintTable_Tmp.setXPosition(Vector_XPosition);
	  PrintTable_Tmp.setYPosition(Vector_YPosition);
	  PrintTable_Tmp.setLine(Vector_Line);
		PrintTable_Tmp.BeginPrint(g);
		}
	}
}
