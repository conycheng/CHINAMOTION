/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.awt.*;
import java.awt.event.*;
import java.applet.*;
//import symantec.itools.awt.TabPanel;
import symantec.itools.awt.Label3D;


public class MBSS extends Panel implements ActionListener{
	public MBSS(Applet applet){
	    this.parentApp = applet;
		setLayout(null);
//		addNotify();
		resize(760,600);
		setBackground(new Color(12632256));
		/*
		borderPanel3 = new Panel();
		borderPanel3.setLayout(null);
		borderPanel3.reshape(insets().left + 12,insets().top + 540,780,40);
		add(borderPanel3);
		
		label2 = new java.awt.Label("操作员 :",Label.RIGHT);
		label2.reshape(0,12,72,20);
		borderPanel3.add(label2);
		label4 = new java.awt.Label("当前时间:",Label.RIGHT);
		label4.reshape(540,12,96,20);
		borderPanel3.add(label4);
		label3 = new java.awt.Label("登录时间:",Label.RIGHT);
		label3.reshape(180,12,79,20);
		borderPanel3.add(label3);
		
		borderPanel5 = new Panel();
		borderPanel5.setLayout(new CardLayout(0,0));
		borderPanel5.reshape(264,6,130,25);
		borderPanel3.add(borderPanel5);
		loginTime = new java.awt.Label("",Label.CENTER);
		loginTime.reshape(0,0,125,20);
		borderPanel5.add("1",loginTime);
		
		borderPanel4 = new Panel();
		borderPanel4.setLayout(new CardLayout(0,0));
		borderPanel4.reshape(72,6,106,25);
		borderPanel3.add(borderPanel4);
		l_operator = new java.awt.Label(" ",Label.CENTER);
		l_operator.reshape(0,0,101,20);
		borderPanel4.add("0",l_operator);
		borderPanel6 = new Panel();
		borderPanel6.setLayout(new CardLayout(0,0));
		borderPanel6.reshape(636,6,130,25);
		borderPanel3.add(borderPanel6);
		currentTime = new java.awt.Label(" ",Label.CENTER);
		currentTime.reshape(0,0,125,20);
		borderPanel6.add("3",currentTime);
		*/
		
		content = new Panel();
		content.setLayout(new CardLayout(5,5));
		content.reshape(60,50,648,480);
		add(content);
		
		borderPanel1 = new Panel();
		borderPanel1.setLayout(null);
		borderPanel1.reshape(50 ,0,780,50);
		add(borderPanel1);
		
		b_reset = new Button("F5重录");
		b_reset.reshape(0,12,100,30);
		b_reset.addActionListener(this);
		borderPanel1.add(b_reset);
		
		
		b_sure = new Button("F8确认");
		b_sure.reshape(100,12,100,30);
		borderPanel1.add(b_sure);
		b_exit = new Button("Esc退出");
		b_exit.addActionListener(this);
		b_exit.reshape(200,12,100,30);
		borderPanel1.add(b_exit);
		
		label1 = new java.awt.Label("手机号码");
		label1.reshape(305,12,70,30);
		borderPanel1.add(label1);
		
		text = new TextField();
		text.reshape(375,12,120,20);
		
		SymKey aSymKey = new SymKey();
		text.addKeyListener(aSymKey);
		borderPanel1.add(text);
		
		statusBar = new Label3D();
        try {
		statusBar.setFont(new Font("Dialog", Font.BOLD, 12));
		statusBar.setTextColor(Color.red);
		statusBar.reshape(60, 530, 648, 40);
		}catch(Exception ee){}
		add(statusBar);
		/*
		borderPanel2 = new Panel();
		borderPanel2.setLayout(null);
		borderPanel2.reshape(insets().left + 12,insets().top + 60,132,480);
		add(borderPanel2);
		
		b_logOnOff = new Button("登录");
		b_logOnOff.reshape(12,12,106,34);
		borderPanel2.add(b_logOnOff);
		b_logOnOff.disable();

		
		b_billingEnquiry = new Button("开户");
		b_billingEnquiry.reshape(12,60,106,34);
		borderPanel2.add(b_billingEnquiry);
		b_billingEnquiry.disable();
		b_billingEnquiry.addActionListener(this);
		
		b_payment = new Button("缴费");
		b_payment.reshape(12,108,102,34);
		borderPanel2.add(b_payment);
		b_payment.disable();
		b_payment.addActionListener(this);
		*/
		/*b_customerAdministration = new Button();
		b_customerAdministration.reshape(12,156,106,34);
		borderPanel2.add(b_customerAdministration);
		b_customerAdministration.disable();
		
		b_billingSubsystem = new Button();
		b_billingSubsystem.reshape(12,204,106,34);
		borderPanel2.add(b_billingSubsystem);
		b_billingSubsystem.disable();
		
		b_businessReport = new Button();
		b_businessReport.reshape(12,252,106,30);
		borderPanel2.add(b_businessReport);
		b_businessReport.disable();
		
		b_systemConfiguration = new Button();
		b_systemConfiguration.reshape(12,300,106,34);
		borderPanel2.add(b_systemConfiguration);
		b_systemConfiguration.disable();
		*/
//		setTitle("ECS Service Desk");
		
		cardLayout=(CardLayout)content.getLayout();
		
		//this.setCursor(Frame.WAIT_CURSOR);
        //password=new Password(this);
        //this.setCursor(Frame.DEFAULT_CURSOR);
//        content.add("logOnOff",password);
	
		//{{INIT_CONTROLS
		//setLayout(new FlowLayout(FlowLayout.CENTER,5,5));
		//setSize(0,0);
		//add(tabPanel1);
		//tabPanel1.setBounds(-10,5,20,40);
		//}}
		enableButton();
		cardLayout.show(content,"billingEnquiry");
		currentScreen = "billingEnquiry";
	}
	
	public synchronized void show() {
//    	move(50,50);
    	move(-4,-4);
    	super.show();
	    //password.init_pwd();
    }
    void enableButton(){
        //b_logOnOff.disable();
        //b_payment.enable();
        //b_billingEnquiry.enable();
        enableOptr();
        
	}
   /* public static void main(String args[]) {
	    mbss=new MBSS();
	    mbss.show();
	}
	public void init(){
		mbss=new MBSS();
	    mbss.show();
	}
	*/
	
	public void actionPerformed(ActionEvent e){
		Object obj = e.getSource();
		if(obj==b_reset){
			cardLayout.show(content,"payment");
			currentScreen = "payment";
		}else if(obj == b_exit){
			cardLayout.show(content,"billingEnquiry");
			currentScreen = "billingEnquiry";
		}
		
	}
	static Applet parentApp ;
	private Panel billingEnquiry;
	private Payment payment; 
	String currentScreen;
	void enableOptr(){
    		billingEnquiry = new Panel();
    		billingEnquiry.setLayout(new CardLayout(0,0));
    		billingEnquiry.reshape(10,10,587,467);
    		content.add("billingEnquiry", billingEnquiry);
    		

            servList = new ServiceList(billingEnquiry);
            //new ServiceList(billingEnquiry);
            
            //new UserRecord(billingEnquiry);
            
            //new AccountEnquiry(billingEnquiry);

            /* Deleted by Deng Lin 1998-12-14 14:00
            new BillingLog(billingEnquiry);
            */

            //billingEnquiry.showTab(0);
            
            payment=new Payment();
            content.add("payment",payment);
    }
	
	static Panel mbss;
	private Password password;
	private CardLayout cardLayout;
	private Panel borderPanel1,borderPanel2, borderPanel3,borderPanel4,borderPanel5,borderPanel6;
	private Panel content;
	private Label label1,label2,label3,label4,loginTime,currentTime,l_operator;
	//private Button b_systemConfiguration,b_businessReport,b_billingSubsystem,b_customerAdministration;
	Button b_payment,b_billingEnquiry,b_logOnOff;
	Button b_reset,b_sure,b_exit;
	TextField text ;
	static symantec.itools.awt.Label3D statusBar;
	
	ServiceList servList; 
	//Payment payment;
	//{{DECLARE_CONTROLS
	symantec.itools.awt.TabPanel tabPanel1 = new symantec.itools.awt.TabPanel();
	//}}
	
	
	class SymKey extends java.awt.event.KeyAdapter
	{
		public void keyPressed(java.awt.event.KeyEvent event)
		{
			Object object = event.getSource();
			if (object == text)
				textField1_KeyPressed(event);
		}
	}

	void textField1_KeyPressed(java.awt.event.KeyEvent event)
	{
		// to do: code goes here.
		//System.out.println("key code = " + event.getKeyCode());
		this.parentApp.setCursor(new Cursor(Cursor.WAIT_CURSOR));
		if(event.getKeyCode()==10){
	        String currenScreen = currentScreen;	
	        
	        
	        if(currenScreen.equals("billingEnquiry")){
		        this.servList.setValue(this.text.getText());
		    }else if(currenScreen.equals("payment")){
		        this.payment.setValue(this.text.getText());
		    }
		}
		
		this.parentApp.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			 
	}

}