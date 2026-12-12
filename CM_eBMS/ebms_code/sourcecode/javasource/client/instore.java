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

public class instore extends Applet
{
	public static int iNoOfPage = 7;
	public void init()
	{
		
		System.out.println("new instore.... " );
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
		   instoreComponents(instore.this);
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
		    instoreComponents(button1);
		    }
		}

	//java.awt.TextField textField1 = new java.awt.TextField();
	
	//}}
	int i_count = 0 ;
	int j_count = 0 ;
	int k_count = 0 ;
	public void instoreComponents(Component c) 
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
		//textField1.setText("1");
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
		for (int j=0;j<(Vector_temp.size()/8);j++){
			Vector_element=new Vector();
			int ii=j*8;
			for (int i=(8*j);i<(8*j+8);i++){
				ST_element=new String("");
				ST_element=(String)Vector_temp.elementAt(ii++);
				Vector_element.add(ST_element);
				}
			Hashtable_prn.put(new Integer(j),Vector_element);
		}

		//textField1.setText("3  "+Hashtable_prn.size());

		PrintTable PrintTable_Tmp=new PrintTable();
	  BufferedImage image = new BufferedImage(100,100, BufferedImage.TYPE_INT_RGB);
	  Graphics g = image.getGraphics();
		
	  Vector Vector_String=new Vector();
	  Vector Vector_XPosition=new Vector();
	  Vector Vector_YPosition=new Vector();
	  Vector Vector_Line=new Vector();	
		
		int i_Tmp_j;
		int i_TotalPage;
		int i_TmpValues1;
	  double xstart=0;
	  double xend=0;
	  double ystart=0;
	  double yend=0;
	  double d_XPosition=0;
	  double d_YPosition=0;
	  LineObj LineObj_Tmp;

	i_TotalPage = (Hashtable_prn.size()-1)/iNoOfPage;

	for (int i_page=0;i_page<=(Hashtable_prn.size()-1)/iNoOfPage;i_page++){
	//for (int i_page=0;i_page<Hashtable_prn.size();i_page++){
	  Vector_String=new Vector();
	  Vector_XPosition=new Vector();
	  Vector_YPosition=new Vector();
	  Vector_Line=new Vector();
	  
	  LineObj_Tmp=new LineObj();//-
	  xstart=30;
	  ystart=45;
	  xend=180;
	  yend=45; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  LineObj_Tmp=new LineObj();//|
	  xstart=30;
	  ystart=45;
	  xend=30;
	  yend=55; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//-
	  xstart=30;
	  ystart=55;
	  xend=180;
	  yend=55; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  LineObj_Tmp=new LineObj();//|
	  xstart=180;
	  ystart=55;
	  xend=180;
	  yend=45; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=55;
	  ystart=45;
	  xend=55;
	  yend=55; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=90;
	  ystart=45;
	  xend=90;
	  yend=55; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  LineObj_Tmp=new LineObj();//|
	  xstart=105;
	  ystart=45;
	  xend=105;
	  yend=55; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=120;
	  ystart=45;
	  xend=120;
	  yend=55; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=135;
	  ystart=45;
	  xend=135;
	  yend=55; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=160;
	  ystart=45;
	  xend=160;
	  yend=55; 
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
  
	  Vector_String.add("CMC 系 统 入 库 单");
		Vector_String.add("入库单号:");
		Vector_String.add("入库时间:");
		Vector_String.add("入库地点:");
		Vector_String.add("供应商:");
	
		Vector_String.add("批次码编号");
		Vector_String.add("商品名称");
		Vector_String.add("商品类别");
		Vector_String.add("单位");
		Vector_String.add("数量");
		//Vector_String.add("备注");
		Vector_String.add("入库单价");
		Vector_String.add("有效期");

	  d_XPosition=80;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=35;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=110;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=35;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=110;
		Vector_XPosition.add(new Float(d_XPosition));
	
		d_XPosition=34;  //title
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=66;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=90.5;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=108;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=123;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=140;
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
	
		d_YPosition=50;	 //title
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=50;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=50;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=50;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=50;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=50;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=50;	
		Vector_YPosition.add(new Float(d_YPosition));
	  
		String ST_BillId=new String("");
	  String ST_InDate=new String("");
	  String ST_InLocation=new String("");
	  String ST_Supply=new String("");
	  
	  ST_BillId=(String)Vector_overall.elementAt(0);
	  ST_InDate=(String)Vector_overall.elementAt(1);
	  ST_InLocation=(String)Vector_overall.elementAt(2);
	  ST_Supply=(String)Vector_overall.elementAt(3);
  	
	  Vector_String.add(ST_BillId);
	  Vector_String.add(ST_InDate);
	  Vector_String.add(ST_InLocation);
	  Vector_String.add(ST_Supply);
  
		d_XPosition=50;	
		Vector_XPosition.add(new Float(d_XPosition));  
		d_XPosition=125;	
		Vector_XPosition.add(new Float(d_XPosition));  	
		d_XPosition=50;	
		Vector_XPosition.add(new Float(d_XPosition));  
		d_XPosition=125;	
		Vector_XPosition.add(new Float(d_XPosition));  	
		
		d_YPosition=31;	
		Vector_YPosition.add(new Float(d_YPosition));  
		d_YPosition=31;	
		Vector_YPosition.add(new Float(d_YPosition));  
		d_YPosition=37;	
		Vector_YPosition.add(new Float(d_YPosition));  
		d_YPosition=37;	
		Vector_YPosition.add(new Float(d_YPosition));  
    
		String ST_BatchId=new String("");		//批次码编号
		String ST_Name=new String("");			//商品名称
		String ST_Type=new String("");      //商品类别
		String ST_Unit=new String("");			//单位
		Integer Int_Qty=new Integer(0);			//数量Integer
		String ST_Qty=new String("");       //数量String
	  String ST_Memo=new String("");    	//备注
	  String ST_SinPrice=new String("");  //入库单价
	  String ST_DueDate=new String("");		//有效日期dd
	  //Add by Chen Huaquan .for sum.
	  //Double Amount_All = new Double(0.00);
	  float Amount_All = 0.00f;
	  //Integer Quantity_All = new Integer(0);
	  int Quantity_All = 0 ;
	  
	  xstart=30;
	  xend=180;
	  ystart=55;
	  yend=65;
	  d_XPosition=35;
	  d_YPosition=50;
	
	  //for (int i=0;i<Hashtable_prn.size();i++){
	  i_Tmp_j = iNoOfPage*i_page;
	  i_TmpValues1 = i_Tmp_j+iNoOfPage ;
	  if (Hashtable_prn.size()<=iNoOfPage) i_TmpValues1 = Hashtable_prn.size();
	  else
				if ((i_Tmp_j+iNoOfPage)>Hashtable_prn.size()) i_TmpValues1 = Hashtable_prn.size();

	  for (int i=i_Tmp_j;i<i_TmpValues1;i++){
	    Vector_element=new Vector();
	  	Vector_element=(Vector)Hashtable_prn.get(new Integer(i));

	  	ST_BatchId=(String)Vector_element.elementAt(0);
	  	ST_Name=(String)Vector_element.elementAt(1);
	  	ST_Type=(String)Vector_element.elementAt(2);
	  	ST_Unit=(String)Vector_element.elementAt(3);
	  	ST_Qty=(String)Vector_element.elementAt(4);
	  	ST_Memo=(String)Vector_element.elementAt(5);
	  	ST_DueDate=(String)Vector_element.elementAt(6);
	  	ST_SinPrice=(String)Vector_element.elementAt(7);

	  	Int_Qty=new Integer(ST_Qty);
	  	// Add by Chen Huaquan for Sum
	  	Quantity_All += Int_Qty.intValue();
	  	Amount_All += (Int_Qty.intValue()*Float.parseFloat(ST_SinPrice));

			Vector_String.add(ST_BatchId);
			Vector_String.add(ST_Name);
		  Vector_String.add(ST_Type);
			Vector_String.add(ST_Unit);
			Vector_String.add(ST_Qty);
			//Vector_String.add(ST_Memo);
			Vector_String.add(ST_SinPrice);
			
			//MODI BY CONY CHEN FOR PRINT ACCOUNT AT 2002-04-18
			Vector_String.add(new Float((Integer.parseInt(ST_Qty)*Float.parseFloat(ST_SinPrice))).toString());
			//Vector_String.add(ST_DueDate);
			

		  LineObj_Tmp=new LineObj();//|
		  xstart=30;
		  xend=30;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
	
		  LineObj_Tmp=new LineObj();//|
		  xstart=55;
		  xend=55;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
	
		  LineObj_Tmp=new LineObj();//|
		  xstart=90;
		  xend=90;
		  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
		  Vector_Line.add(LineObj_Tmp);
	
		  LineObj_Tmp=new LineObj();//|
		  xstart=105;
		  xend=105;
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

			d_XPosition=32;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=57;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=93;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=109;
			Vector_XPosition.add(new Float(d_XPosition));
			d_XPosition=122;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=136;
			Vector_XPosition.add(new Float(d_XPosition));
			d_XPosition=161;
			Vector_XPosition.add(new Float(d_XPosition));	
	
			d_YPosition=(ystart+yend)/2;
			Vector_YPosition.add(new Float(d_YPosition));
			Vector_YPosition.add(new Float(d_YPosition));
			Vector_YPosition.add(new Float(d_YPosition));
			Vector_YPosition.add(new Float(d_YPosition));
			Vector_YPosition.add(new Float(d_YPosition));
			Vector_YPosition.add(new Float(d_YPosition));
			Vector_YPosition.add(new Float(d_YPosition));

		  ystart+=10;
		  yend+=10;
		}
		
		String all_quantity = Quantity_All+"";
		
		String all_amount = Amount_All+"";
		/*
			增加合计项目
		*/
		Vector_String.add("总计：");
	   Vector_String.add(all_quantity);
	   Vector_String.add(all_amount);
	   
	   d_XPosition=108;
	   Vector_XPosition.add(new Float(d_XPosition));
	 
	  //Vector_XPosition.add(new Float(d_XPosition));
	  d_XPosition=122;
	  Vector_XPosition.add(new Float(d_XPosition));
	  //d_XPosition=127;
	  //Vector_XPosition.add(new Float(d_XPosition));
	  d_XPosition=160;
	  Vector_XPosition.add(new Float(d_XPosition));
	  d_YPosition=yend;
	  Vector_YPosition.add(new Float(d_YPosition));
	  Vector_YPosition.add(new Float(d_YPosition));
	  Vector_YPosition.add(new Float(d_YPosition));
	  
System.out.println("kkkkkkkkkkkk+Huaquan");	   
	   
	  	LineObj_Tmp=new LineObj();//-
	  	xstart=120;
	  	xend=136;
	  	LineObj_Tmp.setAll(new Float(xstart),new Float(yend+2.5),new Float(xend),new Float(yend+2.5));
	   Vector_Line.add(LineObj_Tmp);
	  	
	  	LineObj_Tmp=new LineObj();//-
	  	xstart=160;
	  	xend=173;
	  	LineObj_Tmp.setAll(new Float(xstart),new Float(yend+2.5),new Float(xend),new Float(yend+2.5));
	   Vector_Line.add(LineObj_Tmp);
	 
	   yend=yend+10;
	  
		// ------ end  ------------
		
		
		Vector_String.add("入库部门:");
	  //Vector_String.add("调入部门签字:");
	  Vector_String.add("制单人:");
	  //Vector_String.add(ST_Operator);
	  Vector_String.add("仓库复核:");
	  //Vector_String.add(ST_Poster);

	  d_XPosition=35;
	  Vector_XPosition.add(new Float(d_XPosition));
	  //d_XPosition=75;
	  //Vector_XPosition.add(new Float(d_XPosition));
	  d_XPosition=90;
	  Vector_XPosition.add(new Float(d_XPosition));
	  //d_XPosition=127;
	  //Vector_XPosition.add(new Float(d_XPosition));
	  d_XPosition=145;
	  Vector_XPosition.add(new Float(d_XPosition));
	  //d_XPosition=157;
	  //Vector_XPosition.add(new Float(d_XPosition));
	  
	  d_YPosition=yend;
	  //Vector_YPosition.add(new Float(d_YPosition));
	  //Vector_YPosition.add(new Float(d_YPosition));
	  //Vector_YPosition.add(new Float(d_YPosition));
	  Vector_YPosition.add(new Float(d_YPosition));
	  Vector_YPosition.add(new Float(d_YPosition));
	  Vector_YPosition.add(new Float(d_YPosition));
	  
	  Vector_String.add("共"+(i_TotalPage+1)+"页,"+"第"+(i_page+1)+"页");
		d_XPosition=145;
	  Vector_XPosition.add(new Float(d_XPosition));
	  d_YPosition=yend+10;
	  Vector_YPosition.add(new Float(d_YPosition));
	
		//textField1.setText("4===");
		PrintTable_Tmp.setPrintData(Vector_String);
	  PrintTable_Tmp.setXPosition(Vector_XPosition);
	  PrintTable_Tmp.setYPosition(Vector_YPosition);
	  PrintTable_Tmp.setLine(Vector_Line);
		PrintTable_Tmp.BeginPrint(g);
		}
	}
}
