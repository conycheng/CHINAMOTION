/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.awt.*;
import java.util.Date;
import cm.util.Resultobj;
import symantec.itools.awt.KeyPressManagerPanel;
import symantec.itools.awt.BorderPanel;
import symantec.itools.awt.MultiList;


public class Payment extends Panel {
	BorderPanel keyPressManagerPanel1;
	KeyPressManagerPanel btnPanel;
	BorderPanel borderPanel1,borderPanel2,borderPanel3;
	MultiList xMultiList;
	Label label1,label2,label3,label4,label5,label6,label7,label8,label9;
	TextField billingcode;
	TextField text1,text2,text3,text4,text5,text6,text7,text8,text9;
	Button b_find;
	Payment() {

		//{{INIT_CONTROLS
		setLayout(null);
		//addNotify();
		resize(640,430);
		setBackground(new Color(12632256));
		btnPanel = new KeyPressManagerPanel();
		btnPanel.reshape(0,0, 640,30);
		add(btnPanel);
		
		keyPressManagerPanel1 = new BorderPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,30,640,60);
		add(keyPressManagerPanel1);
		
		
		label2 = new java.awt.Label("未付金额");
		label2.reshape(12,10,60,20);
		keyPressManagerPanel1.add(label2);
		text1 = new java.awt.TextField();
		text1.reshape(72,10,104,20);
		keyPressManagerPanel1.add(text1);
		
		label3 = new java.awt.Label("帐户余额");
		label3.reshape(180,10,60,20);
		keyPressManagerPanel1.add(label3);
		text2 = new java.awt.TextField();
		text2.reshape(240,10,104,20);
		keyPressManagerPanel1.add(text2);
		
		borderPanel1 = new BorderPanel("付费明细");
		borderPanel1.reshape(0, 90, 640, 70);
		add(borderPanel1);
		/*label4 = new java.awt.Label("keh");
		label4.reshape(0,10,60,20);
		borderPanel1.add(label4);
		text3 = new java.awt.TextField();
		text3.reshape(240,10,104,20);
		borderPanel1.add(text3);
		*/
		
		borderPanel2 = new BorderPanel("未付款额细目");
		borderPanel2.reshape(0, 160, 640, 200);
		borderPanel2.setLayout(new CardLayout(0,0));
		add(borderPanel2);
		
		xMultiList = new MultiList();
		//xMultiList.reshape(0, 0, 640, 160);
		borderPanel2.add("xmultilist",xMultiList);
		String heading[]={"费用类型","单价","单位","数量","折扣金额","实际金额","话费月份"};
		try{
		    xMultiList.setHeadings(heading);
		    this.xMultiList.setColumns(7);
		    xMultiList.setAllowSorting(true);
		    
		}catch(Exception eee){}
		
	
	}
	public void setValue(String code){
	    try {
	        AppletClient client = new AppletClient();
	        Resultobj res = client.doTranslate(code);
	        addFeeItem();        
	        this.text1.setText(res.getCell(1,1));
	        this.text1.setBackground(new Color(12632256));
	        this.text1.disable();
 
	        /*this.text5.setText(res.getCell(0,1));
	        this.text5.setBackground(new Color(12632256));
	        this.text5.disable();*/
	        MBSS.statusBar.setText("");
	    
	    }catch(Exception ee){
	        try {MBSS.statusBar.setText("操作出错："+ee.getMessage());
	        this.xMultiList.clear();
	        }catch(Exception eeee){}
	        ee.printStackTrace();
	    }
	}
	void addFeeItem(){
	    for(int i=0;i<5;i++){
	        
	        this.xMultiList.addTextCell(i, 0, "月服务费用");
	        this.xMultiList.addTextCell(i, 1, "50.00");
	        this.xMultiList.addTextCell(i, 2, "月");
	        this.xMultiList.addTextCell(i, 3, "1");
	        this.xMultiList.addTextCell(i, 4, "");
	        this.xMultiList.addTextCell(i, 5, "60.00");
	        this.xMultiList.addTextCell(i, 6, "2002"+(i+1));
	    }
	    
	}
	
}