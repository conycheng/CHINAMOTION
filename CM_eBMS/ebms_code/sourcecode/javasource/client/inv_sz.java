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

public class inv_sz extends Applet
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
		   inv_szComponents(inv_sz.this);
		   }
	  });
	}
	
	//DECLARE_CONTROLS
	java.awt.Button button1 = new java.awt.Button();
	//java.awt.TextField textField1 = new java.awt.TextField();
	int i_count = 0 ;
	int j_count = 0 ;
	int k_count = 0 ;
	public void inv_szComponents(Component c) 
	{
		button1.setEnabled(false);
		String ST_NamePara0 = new String("");
		ST_NamePara0 = "user";
		String ST_NamePara1 = new String("");
		ST_NamePara1 = "account";
		String ST_NamePara2 = new String("");
		ST_NamePara2 = "opr";
		String ST_NamePara3 = new String("");
		ST_NamePara3 = "main_";
		String ST_NamePara4 = new String("");
		ST_NamePara4 = "accountid";

    String ST_user=new String("");
		String ST_opr=new String("");
		String ST_account=new String("");
		String ST_accountid=new String("");
		String ST_Name=new String("");
		String ST_Name2=new String("");
		String ST_Value=new String("");
		String ST_Value2=new String("");
		Vector Vector_overall=new Vector();
		Vector Vector_SerialNo=new Vector();

		Hashtable Hashtable_prn=new Hashtable();
		Vector Vector_temp=new Vector();
		String ST_TestName=new String("");
		String ST_TestValue=new String("");

    ST_user=getParameter(ST_NamePara0);
    //ST_user="测试!!!";
    ST_account=getParameter(ST_NamePara1);
    ST_opr=getParameter(ST_NamePara2);
    ST_accountid=getParameter(ST_NamePara4);
    float f_AmountTotal=0;
    
		Vector_temp=new Vector();
		for (j_count=0;;j_count++){
			ST_Name=ST_NamePara3+j_count+"_0";
			ST_Value=getParameter(ST_Name);
			if (ST_Value==null) break;
			for (k_count=0;;k_count++){
				ST_Name2=ST_NamePara3+j_count+"_"+k_count;
				ST_Value2=getParameter(ST_Name2);
				//System.out.println("ST_Name2 is:"+ST_Name2);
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
		
		if (Hashtable_prn.size()>5) return;
		
		String ST_now=new String("");
		String ST_year=new String("");
		String ST_month=new String("");
		String ST_day=new String("");
		
		java.text.SimpleDateFormat formater = new java.text.SimpleDateFormat("yyyy-MM-dd");
		ST_now = formater.format(new java.util.Date());
		ST_year = ST_now.substring(0,4);
		ST_month = ST_now.substring(5,7);
		ST_day = ST_now.substring(8);

		PrintTable PrintTable_Tmp=new PrintTable();
	  BufferedImage image = new BufferedImage(100,100, BufferedImage.TYPE_INT_RGB);
	  Graphics g = image.getGraphics();
		
	  Vector Vector_String=new Vector();
	  Vector Vector_XPosition=new Vector();
	  Vector Vector_YPosition=new Vector();

	  double d_XPosition=0;
	  double d_YPosition=0;

	  Vector_String.add(ST_user);//
		//Vector_String.add(ST_account);
		Vector_String.add(ST_year+ST_month+ST_day);
		//Vector_String.add(ST_month);
		Vector_String.add("");
		//Vector_String.add(ST_day);
		Vector_String.add("");

		Vector_String.add(ST_opr);//打票人
		Vector_String.add(ST_opr);//开票人

	  d_XPosition=37;
		Vector_XPosition.add(new Float(d_XPosition));//USER
		//d_XPosition=72;
		//Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=163;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=174;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=185;
		Vector_XPosition.add(new Float(d_XPosition));

		d_XPosition=37;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=75;
		Vector_XPosition.add(new Float(d_XPosition));

	  d_YPosition=35;	
		Vector_YPosition.add(new Float(d_YPosition));
		//d_YPosition=25;	
		//Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=35;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=35;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=35;	
		Vector_YPosition.add(new Float(d_YPosition));

		d_YPosition=121.5;	
		Vector_YPosition.add(new Float(d_YPosition));
		d_YPosition=121.5;	
		Vector_YPosition.add(new Float(d_YPosition));

		String ST_ModelName=new String("");					//名称
		Integer Int_Num=new Integer(0);         //件数
		String ST_Unit=new String("");					//单位
		Integer Int_Qty=new Integer(0);					//数量Integer
		Float F_SinPrice=new Float(0);  		  	//价格Float
		Float F_Amount=new Float(0);   				  //金额Float
		
		Integer Int_QtyTotal=new Integer(0);    //数量合计Integer
		Float F_AmountTotal=new Float(0); 			//金额合计Float
		
		String ST_Num=new String("");           //件数String
		String ST_Qty=new String("");						//数量String
		String ST_SinPrice=new String("");			//价格String
		String ST_Amount=new String("");				//金额String
	  String ST_QtyTotal=new String("");			//数量合计String
		String ST_AmountTotal=new String("");		//金额合计String
		String ST_Currency=new String("");			//币种
		String ST_SerialNo=new String("");      //机身码

		int i_Qty=0;
		double d_Amount=0;
		int i_QtyTotal=0;
		double d_AmountTotal=0;

	  int xstart=30;
	  int xend=180;
	  Vector Vector_Line=new Vector();
	  d_XPosition=35;
	  d_YPosition=50;
	 
	  int ystart; 
    ystart=53;
	  for (int i=0;i<Hashtable_prn.size();i++){
	    Vector_element=new Vector();
	  	Vector_element=(Vector)Hashtable_prn.get(new Integer(i));
	  	ST_ModelName=(String)Vector_element.elementAt(0);
	  	ST_Num=(String)Vector_element.elementAt(1);
	  	ST_Unit=(String)Vector_element.elementAt(2);
	  	ST_Qty=(String)Vector_element.elementAt(3);
	  	ST_SinPrice=(String)Vector_element.elementAt(4);
	  	ST_Amount=(String)Vector_element.elementAt(5);
	  	//System.out.println(i+"ST_SerialNo is:"+ST_SerialNo);
	  	ST_SerialNo=(String)Vector_element.elementAt(6);

			Vector_SerialNo.add(ST_SerialNo);
			
      Int_Num=new Integer(ST_Num);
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
//======change by Leon Shi=========

/* rem by Leon Shi
			Vector_String.add(ST_ModelName);
			Vector_String.add(ST_Num);
			Vector_String.add(ST_Unit);
			//Vector_String.add(ST_Qty);
			Vector_String.add("");//新发票总量为空
			Vector_String.add(ST_SinPrice);
			Vector_String.add(ST_Amount);
	*/		
			Vector_String.add(ST_ModelName);
			Vector_String.add(ST_Qty);
			Vector_String.add(ST_Unit);
			//Vector_String.add(ST_Qty);
			Vector_String.add("");//新发票总量为空
			Vector_String.add(ST_SinPrice);
			Vector_String.add(ST_Amount);
			d_XPosition=24;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=93;
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=79;
			Vector_XPosition.add(new Float(d_XPosition));
			d_XPosition=94;//多出的数量
			Vector_XPosition.add(new Float(d_XPosition));	
			d_XPosition=109;
			Vector_XPosition.add(new Float(d_XPosition));
			d_XPosition=134;
			Vector_XPosition.add(new Float(d_XPosition));

			Vector_YPosition.add(new Float(ystart));
			Vector_YPosition.add(new Float(ystart));
			Vector_YPosition.add(new Float(ystart));
			Vector_YPosition.add(new Float(ystart));
			Vector_YPosition.add(new Float(ystart));
			Vector_YPosition.add(new Float(ystart));
	
		  ystart+=9.5;
		}

    if (d_AmountTotal>9999) return;
    
    String ST_1000=new String("");
    String ST_100=new String("");
    String ST_10=new String("");
    String ST_1=new String("");
    String ST_01=new String("");
    String ST_001=new String("");
    
    //ST_AmountTotal = Double.toString(d_AmountTotal);
    ST_AmountTotal = ""+ new Double(d_AmountTotal).floatValue();

    if (d_AmountTotal>=1000) {
    	ST_1000 = ST_AmountTotal.substring(0,1);
    	ST_100 = ST_AmountTotal.substring(1,2);
    	ST_10 = ST_AmountTotal.substring(2,3);
    	ST_1 = ST_AmountTotal.substring(3,4);
    	
    	try{
    		ST_01 = ST_AmountTotal.substring(5,6);
    	}
    	catch (Exception e) {
    	  ST_01="0";
    	}
    	
    	try{
    		ST_001 = ST_AmountTotal.substring(6,7);
    	}
    	catch (Exception e) {
    		ST_001="0";
    	}
    }	
 
    if (d_AmountTotal>=100 && d_AmountTotal<1000){
    	ST_1000 = "0";
			ST_100 = ST_AmountTotal.substring(0,1);
    	ST_10 = ST_AmountTotal.substring(1,2);
    	ST_1 = ST_AmountTotal.substring(2,3);
    	    	
    	try{
    		ST_01 = ST_AmountTotal.substring(4,5);
    	}
    	catch (Exception e) {
    	  ST_01="0";
    	}
    	
    	try{
    		ST_001 = ST_AmountTotal.substring(5,6);
    	}
    	catch (Exception e) {
    		ST_001="0";
    	}
    }

    if (d_AmountTotal>10&&d_AmountTotal<100){
    	ST_1000 = "0";
    	ST_100 = "0";
			ST_10 = ST_AmountTotal.substring(0,1);
    	ST_1 = ST_AmountTotal.substring(1,2);
    	
    	try{
    		ST_01 = ST_AmountTotal.substring(3,4);
    	}
    	catch (Exception e) {
    	  ST_01="0";
    	}
    	
    	try{
    		ST_001 = ST_AmountTotal.substring(4,5);
    	}
    	catch (Exception e) {
    		ST_001="0";
    	}
    }

    f_AmountTotal=new Double(d_AmountTotal).floatValue();
    
    Vector_String.add("￥"+f_AmountTotal);
		//Vector_String.add("交易号:"+ST_accountid);
    Vector_String.add(ST_accountid);
    //Vector_String.add("日期:"+ST_now);
    Vector_XPosition.add(new Float(151));
    Vector_XPosition.add(new Float(104));
    //Vector_XPosition.add(new Float(75));
    Vector_YPosition.add(new Float(100));
    Vector_YPosition.add(new Float(35));
    //Vector_YPosition.add(new Float(68));
    
    Vector Vector_amount = new Vector();
    Vector Vector_new = new Vector();
 


	  Vector_amount.add(ST_1000);
    Vector_amount.add(ST_100);
    Vector_amount.add(ST_10);
    Vector_amount.add(ST_1);
    Vector_amount.add(ST_01);
    Vector_amount.add(ST_001);
    
 
    
  
    String ST_jjj=new String("");
//机身码
	//2002-7-23
 		ST_SerialNo = "";
    for (int i_no=0;i_no<Vector_SerialNo.size();i_no++){
    	String ST_Tmp1=(String)Vector_SerialNo.elementAt(i_no);
    	if (ST_Tmp1.length()>=0) ST_SerialNo += ST_Tmp1 + " ";
    	}
		Vector_String.add(ST_SerialNo);
    Vector_XPosition.add(new Float(40));
    Vector_YPosition.add(new Float(112));
	//2002-7-23
	/*
		//old
    ystart=82;
    for (int i_no=0;i_no<Vector_SerialNo.size();i_no++){
    	Vector_String.add(Vector_SerialNo.elementAt(i_no));
      Vector_XPosition.add(new Float(115));
      Vector_YPosition.add(new Float(ystart));
      ystart+=6;
    }
   */ 	
    for (int jjj=0;jjj<6;jjj++){
    	ST_jjj=(String)Vector_amount.elementAt(jjj);
			if (ST_jjj.equals("1")) ST_jjj="壹";
			if (ST_jjj.equals("2"))	ST_jjj="贰";
			if (ST_jjj.equals("3")) ST_jjj="叁";
			if (ST_jjj.equals("4")) ST_jjj="肆";
			if (ST_jjj.equals("5"))	ST_jjj="伍";
			if (ST_jjj.equals("6"))	ST_jjj="陆";
			if (ST_jjj.equals("7"))	ST_jjj="柒";
			if (ST_jjj.equals("8"))	ST_jjj="捌";
			if (ST_jjj.equals("9"))	ST_jjj="玖";
			if (ST_jjj.equals("0"))	ST_jjj="零";
			Vector_new.add(ST_jjj);
	  }
	  
	  ST_1000 = (String)Vector_new.elementAt(0);
	  ST_100 = (String)Vector_new.elementAt(1);
	  ST_10 = (String)Vector_new.elementAt(2);
	  ST_1 = (String)Vector_new.elementAt(3);
	  ST_01 = (String)Vector_new.elementAt(4);
	  ST_001 = (String)Vector_new.elementAt(5);
	  
//========change by Leon========= 
//2002.7.19
//==============================
 
		String ST_MoneyBig = "";//大写金额
		if(!ST_1000.equals("零"))
			ST_MoneyBig = ST_1000 + "仟" +
										ST_100 + "佰" +
										ST_10 + "拾" +
										ST_1 + "圆" +
										ST_01 + "角" +
										ST_001 + "分";
		else if(!ST_100.equals("零"))
			ST_MoneyBig = ST_100 + "佰" +
										ST_10 + "拾" +
										ST_1 + "圆" +
										ST_01 + "角" +
										ST_001 + "分";
		else if(!ST_10.equals("零"))
			ST_MoneyBig =	ST_10 + "拾" +
										ST_1 + "圆" +
										ST_01 + "角" +
										ST_001 + "分";
		else if(!ST_1.equals("零"))
			ST_MoneyBig =	ST_1 + "圆" +
										ST_01 + "角" +
										ST_001 + "分";
		else if(!ST_01.equals("零"))
			ST_MoneyBig =	ST_01 + "角" +
										ST_001 + "分";
		else 
			ST_MoneyBig = ST_001 + "分";
	
		Vector_String.add(ST_MoneyBig);
    Vector_String.add("");
    Vector_String.add("");
    Vector_String.add("");
    Vector_String.add("");
    Vector_String.add("");
										

/* rem by Leon
    Vector_String.add(ST_1000);
    Vector_String.add(ST_100);
    Vector_String.add(ST_10);
    Vector_String.add(ST_1);
    Vector_String.add(ST_01);
    Vector_String.add(ST_001);
    */
//====================End change by Leon Shi=================    
    d_XPosition=50;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=58;
    Vector_XPosition.add(new Float(d_XPosition));
    d_XPosition=71;
    Vector_XPosition.add(new Float(d_XPosition));
    d_XPosition=84;
    Vector_XPosition.add(new Float(d_XPosition));
    d_XPosition=97;
    Vector_XPosition.add(new Float(d_XPosition));
    d_XPosition=110;
    Vector_XPosition.add(new Float(d_XPosition));
    
    d_YPosition=100;
    Vector_YPosition.add(new Float(d_YPosition));
    d_YPosition=100;
    Vector_YPosition.add(new Float(d_YPosition));
    d_YPosition=100 ;
    Vector_YPosition.add(new Float(d_YPosition));
    d_YPosition=100;
    Vector_YPosition.add(new Float(d_YPosition));
    d_YPosition=100;
    Vector_YPosition.add(new Float(d_YPosition));
    d_YPosition=100;
    Vector_YPosition.add(new Float(d_YPosition));

		PrintTable_Tmp.setPrintData(Vector_String);
	  PrintTable_Tmp.setXPosition(Vector_XPosition);
	  PrintTable_Tmp.setYPosition(Vector_YPosition);
	  PrintTable_Tmp.setLine(Vector_Line);
		PrintTable_Tmp.BeginPrint(g);
	}
}

