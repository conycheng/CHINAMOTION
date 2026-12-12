/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.awt.*;
import symantec.itools.awt.TabPanel;
import symantec.itools.awt.BorderPanel;
import symantec.itools.awt.MultiList;
import java.util.*;
import cm.util.Resultobj;


public class ServiceList extends Panel {
BorderPanel borderPanel1,borderPanel2,borderPanel3;
MultiList xMultiList;
TabPanel tabPanel1;
Label lable1,lable2,lable3,lable4,lable5,lable6,lable7,lable8,lable9,lable10,lable11,lable12;
TextField text1,text2,text3,text4,text5,text6,text7,text8,text9,text10,text11,text12;
public ServiceList(Container p) { //postEvent
        p.add("bb",this);

		//{{INIT_CONTROLS
		setLayout(null);
		//addNotify();
		resize(640,430);
		setFont(new Font("Dialog", Font.BOLD, 12));
		
		borderPanel1 = new BorderPanel("客户资料");
		borderPanel1.reshape(0, 0, 640, 160);
		add(borderPanel1);
		
		lable1 = new Label("客户编号");
		lable1.reshape(1, 1, 70, 20);
		borderPanel1.add(lable1);
		text1 = new TextField();
		text1.reshape(71, 1, 90, 20);
		borderPanel1.add(text1);
		lable2 = new Label("大陆卡号码");
		lable2.reshape(161, 1, 70, 20);
		borderPanel1.add(lable2);
		text2 = new TextField();
		text2.reshape(231, 1, 90, 20);
		borderPanel1.add(text2);
		lable3 = new Label("香港卡号码");
		lable3.reshape(321, 1, 70, 20);
		borderPanel1.add(lable3);
		text3 = new TextField();
		text3.reshape(391, 1, 90, 20);
		borderPanel1.add(text3);
		lable4 = new Label("双飞卡号");
		lable4.reshape(481, 1, 70, 20);
		borderPanel1.add(lable4);
		text4 = new TextField();
		text4.reshape(551, 1, 90, 20);
		borderPanel1.add(text4);
		
		
		lable5 = new Label("户名");
		lable5.reshape(1, 22, 70,20 );
		borderPanel1.add(lable5);
		text5 = new TextField();
		text5.reshape(71, 22, 250, 20);
		borderPanel1.add(text5);
		lable6 = new Label("邮编");
		lable6.reshape(321, 22, 70, 20);
		borderPanel1.add(lable6);
		text6 = new TextField();
		text6.reshape(391, 22, 90, 20);
		borderPanel1.add(text6);
		
		lable7 = new Label("地区类型");
		lable7.reshape(481, 22, 70, 20);
		borderPanel1.add(lable7);
		text7 = new TextField();
		text7.reshape(551, 22, 90, 20);
		borderPanel1.add(text7);
		
		lable8 = new Label("通信地址");
		lable8.reshape(1, 44, 70, 20);
		borderPanel1.add(lable8);
		text8 = new TextField();
		text8.reshape(71, 44, 390, 20);
		borderPanel1.add(text8);
		
		lable9 = new Label("身份证");
		lable9.reshape(461, 44, 70, 20);
		borderPanel1.add(lable9);
		text9 = new TextField();
		text9.reshape(531, 44, 99, 20);
		borderPanel1.add(text9);
		
		
		lable10 = new Label("身份证地址");
		lable10.reshape(1, 66, 70, 20);
		borderPanel1.add(lable10);
		text10 = new TextField();
		text10.reshape(71, 66, 390, 20);
		borderPanel1.add(text10);
		
		lable11 = new Label("联系电话");
		lable11.reshape(461, 66, 70, 20);
		borderPanel1.add(lable11);
		text11 = new TextField();
		text11.reshape(531, 66, 99, 20);
		borderPanel1.add(text11);

		
		
		
		
		
		tabPanel1 = new TabPanel();
		tabPanel1.setLayout(new CardLayout(0,0));
		tabPanel1.reshape(0, 160, 640, 160);
		this.add(tabPanel1);
		String[] head = new String[3];
		head[0]=" 大陆卡 ";
		head[1]=" 双飞卡 ";
		head[2] = " 香港卡 "; 
		try {
		    tabPanel1.setPanelLabels(head);
		    
		    tabPanel1.setLocale(new Locale("zh","CN"));
		    new MainLand(tabPanel1);
		    new HKong(tabPanel1);
		    new MHK(tabPanel1);
		    
		} catch(Exception e){e.printStackTrace();}
		
		
		borderPanel2 = new BorderPanel("客户应付款（人民币：元）");
		borderPanel2.reshape(0, 320, 640, 130);
		borderPanel2.setLayout(new CardLayout(0,0));
		this.add(borderPanel2);
		
		xMultiList = new MultiList();
		//xMultiList.reshape(0, 0, 640, 160);
		borderPanel2.add("xmultilist",xMultiList);
		String heading[]={"费用类型","单价","单位","数量","批折人","折扣金额","实际金额"};
		try{
		    this.xMultiList.setColumns(7);
		xMultiList.setHeadings(heading);
		
		}catch(Exception eee){}
		//xMultiList.a
		
		
	

		/*
		xmlt_service_info = new symantec.itools.awt.xMultiList();
		xmlt_service_info.reshape(12,104,540,283);
		xmlt_service_info.setFont(new Font("Dialog", Font.PLAIN, 12));
		keyPressManagerPanel1.add(xmlt_service_info);
		xmlt_service_info.setCellFont(new java.awt.Font("Courier",java.awt.Font.PLAIN,12));
		{
			java.lang.String[] tempString = new java.lang.String[3];
			tempString[0] = new java.lang.String("        服务计划");
			tempString[1] = new java.lang.String("                                          描    述");
			tempString[2] = new java.lang.String("  数    量");
			xmlt_service_info.setHeadings(tempString);
		}
		{
			java.lang.String[] tempString = new java.lang.String[2];
			tempString[0] = new java.lang.String("120");
			tempString[1] = new java.lang.String("340");
			xmlt_service_info.setColumnSizes(tempString);
		}
		label2 = new java.awt.Label("客户资料");
		label2.reshape(24,12,48,22);
		keyPressManagerPanel1.add(label2);
		rect1 = new symantec.itools.awt.shape.Rect();
		rect1.reshape(12,24,539,68);
		keyPressManagerPanel1.add(rect1);
		rect1.setBevelStyle(symantec.itools.awt.shape.Rect.BEVEL_LOWERED);
		*/

	}
	
	public void setValue(String code){
	    try {
	        AppletClient client = new AppletClient();
	        Resultobj res = client.doTranslate(code);
	        this.xMultiList.addTextCell(0, 0, "SIM卡费");
	        this.xMultiList.addTextCell(0, 1, "50.00");
	        this.xMultiList.addTextCell(0, 2, "个");
	        this.xMultiList.addTextCell(0, 3, "1");
	        //this.xMultiList.addTextCell(0, 3, "1");
    	    
    	    
    	    
	        this.text1.setText(res.getCell(1,1));
	        this.text1.setBackground(new Color(12632256));
	        this.text1.disable();
    	    
	        this.text5.setText(res.getCell(0,1));
	        this.text5.setBackground(new Color(12632256));
	        this.text5.disable();
	        MBSS.statusBar.setText("");
	    
	    }catch(Exception ee){
	        ee.printStackTrace();
	        try {MBSS.statusBar.setText("操作出错："+ee.getMessage());
	        this.xMultiList.clear();
	        }catch(Exception eeee){}
	        ee.printStackTrace();
	    }
	}
	//private Label
	Button b_print ;
	Panel keyPressManagerPanel1 ;

}