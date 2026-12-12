/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    This simple extension of the java.awt.Frame class
    contains all the elements necessary to act as the
    main window of an application.
 */

import java.awt.*;
import java.util.Date;
public class ECS extends Frame {
	void ECS_GotFocus(Event event) {
		// to do: place event handler code here.
		try {
            if (currentFocus!=null) currentFocus.requestFocus();
        }
        catch (Exception e) {
            System.out.println("ECS tried to requestFocus a non-existent component.");
        }
	}


	void MainButPanel(int butnum) {
        switch (butnum) {
        case 0: b_logOnOff.disable();
                b_billingEnquiry.enable(); b_billingEnquiry.setButtonDown(false);
                b_payment.enable(); b_payment.setButtonDown(false);
                b_customerAdministration.enable(); b_customerAdministration.setButtonDown(false);
                b_billingSubsystem.enable(); b_billingSubsystem.setButtonDown(false);
                b_businessReport.enable(); b_businessReport.setButtonDown(false);
                b_systemConfiguration.enable(); b_systemConfiguration.setButtonDown(false);
                break;
        case 1: b_logOnOff.enable(); b_logOnOff.setButtonDown(false);
                b_billingEnquiry.disable();
                b_payment.enable(); b_payment.setButtonDown(false);
                b_customerAdministration.enable(); b_customerAdministration.setButtonDown(false);
                b_billingSubsystem.enable(); b_billingSubsystem.setButtonDown(false);
                b_businessReport.enable(); b_businessReport.setButtonDown(false);
                b_systemConfiguration.enable(); b_systemConfiguration.setButtonDown(false);
                break;
        case 2: b_logOnOff.enable(); b_logOnOff.setButtonDown(false);
                b_billingEnquiry.enable(); b_billingEnquiry.setButtonDown(false);
                b_payment.disable();
                b_customerAdministration.enable(); b_customerAdministration.setButtonDown(false);
                b_billingSubsystem.enable(); b_billingSubsystem.setButtonDown(false);
                b_businessReport.enable(); b_businessReport.setButtonDown(false);
                b_systemConfiguration.enable(); b_systemConfiguration.setButtonDown(false);
                break;
        case 3: b_logOnOff.enable(); b_logOnOff.setButtonDown(false);
                b_billingEnquiry.enable(); b_billingEnquiry.setButtonDown(false);
                b_payment.enable(); b_payment.setButtonDown(false);
                b_customerAdministration.disable();
                b_billingSubsystem.enable(); b_billingSubsystem.setButtonDown(false);
                b_businessReport.enable(); b_businessReport.setButtonDown(false);
                b_systemConfiguration.enable(); b_systemConfiguration.setButtonDown(false);
                break;
        case 4: b_logOnOff.enable(); b_logOnOff.setButtonDown(false);
                b_billingEnquiry.enable(); b_billingEnquiry.setButtonDown(false);
                b_payment.enable(); b_payment.setButtonDown(false);
                b_customerAdministration.enable(); b_customerAdministration.setButtonDown(false);
                b_billingSubsystem.disable();
                b_businessReport.enable(); b_businessReport.setButtonDown(false);
                b_systemConfiguration.enable(); b_systemConfiguration.setButtonDown(false);
                break;
        case 5: b_logOnOff.enable(); b_logOnOff.setButtonDown(false);
                b_billingEnquiry.enable(); b_billingEnquiry.setButtonDown(false);
                b_payment.enable(); b_payment.setButtonDown(false);
                b_customerAdministration.enable(); b_customerAdministration.setButtonDown(false);
                b_billingSubsystem.enable(); b_billingSubsystem.setButtonDown(false);
                b_businessReport.disable();
                b_systemConfiguration.enable(); b_systemConfiguration.setButtonDown(false);
                break;
        case 6: b_logOnOff.enable(); b_logOnOff.setButtonDown(false);
                b_billingEnquiry.enable(); b_billingEnquiry.setButtonDown(false);
                b_payment.enable(); b_payment.setButtonDown(false);
                b_customerAdministration.enable(); b_customerAdministration.setButtonDown(false);
                b_billingSubsystem.enable(); b_billingSubsystem.setButtonDown(false);
                b_businessReport.enable(); b_businessReport.setButtonDown(false);
                b_systemConfiguration.disable();
                break;
        }
        if(Password.level.equals("optr")){
                b_customerAdministration.disable();
                b_payment.disable();
                b_billingSubsystem.disable();
                b_businessReport.disable();
                b_systemConfiguration.disable();
        }else if(Password.level.equals("agnt")){
                b_billingSubsystem.disable();
                b_payment.disable();
                b_businessReport.disable();
                b_systemConfiguration.disable();
        }else if(Password.level.equals("supr")){
        }else if(Password.level.equals("admn")){
        }else{
                b_billingEnquiry.disable();
                b_payment.disable();
                b_customerAdministration.disable();
                b_billingSubsystem.disable();
                b_businessReport.disable();
                b_systemConfiguration.disable();
        }
    }

    void bBillingEnquiry_Clicked(Event event) {

	    MainButPanel(1);

      // CardLayout cardLayout=(CardLayout)content.getLayout();


		//{{CONNECTION
		// Move focus to the next component
		cardLayout.show(content,"billingEnquiry");
		//}}
	}

	void bSystemConfiguration_Clicked(Event event) {

		MainButPanel(6);

       // CardLayout cardLayout=(CardLayout)content.getLayout();

		//{{CONNECTION
		// Move focus to the next component
		cardLayout.show(content,"systemConfiguration");
		//}}
	}

	void bBusinessReport_Clicked(Event event) {

	    MainButPanel(5);

		cardLayout.show(content,"businessReport");


		//{{CONNECTION
		// Move focus to the next component
		//cardLayout.show(content,"businessReport");
		Runtime rt=Runtime.getRuntime();
        try{
    		rt.exec("ecs_rpt.bat");
    	}
    	catch(java.io.IOException e){
            new ErrorMessageBox(this, "错误: 起始 Report Desk 软件时发生错误. " + e.getMessage(), b_businessReport).show();
    	}
		//}}
	}

	void bPayment_Clicked(Event event) {

	    MainButPanel(2);



		//{{CONNECTION
		// Move focus to the next component
		cardLayout.show(content,"payment");
		//}}
	}
	void bBillingSubsystem_Clicked(Event event) {

	    MainButPanel(4);

        //CardLayout cardLayout=(CardLayout)content.getLayout();

		//{{CONNECTION
		// Move focus to the next component
		cardLayout.show(content,"billingSubsystem");
		//}}
	}


	void bCustomerAdministration_Clicked(Event event) {

	    MainButPanel(3);


		//{{CONNECTION
		// Move focus to the next component
		cardLayout.show(content,"customerAdministration");
		//}}
	}

	void bLogOnOff_Clicked(Event event) {


	    MainButPanel(0);


		//{{CONNECTION
		// Move focus to the next component
		cardLayout.show(content,"logOnOff");
		//}}
		//{{CONNECTION
		// Create and show the Frame
		//}}
	}

	void About_Action(Event event) {
		//{{CONNECTION
		// Action from About Create and show as modal
		(new AboutDialog(this, true)).show();
		//}}
	}

	void Exit_Action(Event event) {
		//{{CONNECTION
		// Action from Exit Create and show as modal
		(new QuitDialog(this, true)).show();
		//}}
	}

	public ECS() {

		//{{INIT_CONTROLS
		setLayout(null);
		addNotify();
		resize(insets().left + insets().right + 800,insets().top + insets().bottom + 582);
		setBackground(new Color(12632256));
		borderPanel3 = new symantec.itools.awt.BorderPanel();
		borderPanel3.setLayout(null);
		borderPanel3.reshape(insets().left + 12,insets().top + 540,780,40);
		add(borderPanel3);
		borderPanel3.setPaddingTop(1);
		borderPanel3.setPaddingBottom(1);
		borderPanel3.setPaddingLeft(1);
		borderPanel3.setPaddingRight(1);
		borderPanel3.setIPadTop(1);
		borderPanel3.setIPadBottom(1);
		borderPanel3.setIPadSides(1);
		borderPanel3.setBevelStyle(symantec.itools.awt.BorderPanel.BEVEL_RAISED);
		label2 = new java.awt.Label("操作员 :",Label.RIGHT);
		label2.reshape(0,12,72,20);
		borderPanel3.add(label2);
		label4 = new java.awt.Label("当前时间:",Label.RIGHT);
		label4.reshape(540,12,96,20);
		borderPanel3.add(label4);
		label3 = new java.awt.Label("登录时间:",Label.RIGHT);
		label3.reshape(180,12,79,20);
		borderPanel3.add(label3);
		borderPanel5 = new symantec.itools.awt.BorderPanel();
		borderPanel5.setLayout(new CardLayout(0,0));
		borderPanel5.reshape(264,6,130,25);
		borderPanel3.add(borderPanel5);
		borderPanel5.setPaddingTop(1);
		borderPanel5.setPaddingBottom(1);
		borderPanel5.setPaddingLeft(1);
		borderPanel5.setPaddingRight(1);
		borderPanel5.setIPadTop(1);
		borderPanel5.setIPadBottom(1);
		borderPanel5.setIPadSides(1);
		borderPanel5.setBevelStyle(symantec.itools.awt.BorderPanel.BEVEL_LOWERED);
		loginTime = new java.awt.Label(" ",Label.CENTER);
		loginTime.reshape(0,0,125,20);
		borderPanel5.add(loginTime);
		borderPanel4 = new symantec.itools.awt.BorderPanel();
		borderPanel4.setLayout(new CardLayout(0,0));
		borderPanel4.reshape(72,6,106,25);
		borderPanel3.add(borderPanel4);
		borderPanel4.setPaddingTop(1);
		borderPanel4.setPaddingBottom(1);
		borderPanel4.setPaddingLeft(1);
		borderPanel4.setPaddingRight(1);
		borderPanel4.setIPadTop(1);
		borderPanel4.setIPadBottom(1);
		borderPanel4.setIPadSides(1);
		borderPanel4.setBevelStyle(symantec.itools.awt.BorderPanel.BEVEL_LOWERED);
		l_operator = new java.awt.Label(" ",Label.CENTER);
		l_operator.reshape(0,0,101,20);
		borderPanel4.add(l_operator);
		borderPanel6 = new symantec.itools.awt.BorderPanel();
		borderPanel6.setLayout(new CardLayout(0,0));
		borderPanel6.reshape(636,6,130,25);
		borderPanel3.add(borderPanel6);
		borderPanel6.setPaddingTop(1);
		borderPanel6.setPaddingBottom(1);
		borderPanel6.setPaddingLeft(1);
		borderPanel6.setPaddingRight(1);
		borderPanel6.setIPadTop(1);
		borderPanel6.setIPadBottom(1);
		borderPanel6.setIPadSides(1);
		borderPanel6.setBevelStyle(symantec.itools.awt.BorderPanel.BEVEL_LOWERED);
		currentTime = new java.awt.Label(" ",Label.CENTER);
		currentTime.reshape(0,0,125,20);
		borderPanel6.add(currentTime);
		content = new symantec.itools.awt.BorderPanel();
		content.setLayout(new CardLayout(5,5));
		content.reshape(insets().left + 144,insets().top + 60,648,480);
		add(content);
		content.setPaddingTop(1);
		content.setPaddingBottom(1);
		content.setPaddingLeft(1);
		content.setPaddingRight(1);
		content.setIPadTop(1);
		content.setIPadBottom(1);
		content.setIPadSides(1);
		content.setBevelStyle(symantec.itools.awt.BorderPanel.BEVEL_RAISED);
		borderPanel1 = new symantec.itools.awt.BorderPanel();
		borderPanel1.setLayout(null);
		borderPanel1.reshape(insets().left + 12,insets().top + 0,780,60);
		add(borderPanel1);
		borderPanel1.setPaddingTop(1);
		borderPanel1.setPaddingBottom(1);
		borderPanel1.setPaddingLeft(1);
		borderPanel1.setPaddingRight(1);
		borderPanel1.setIPadTop(1);
		borderPanel1.setIPadBottom(1);
		borderPanel1.setIPadSides(1);
		borderPanel1.setBevelStyle(symantec.itools.awt.BorderPanel.BEVEL_RAISED);
		imageViewer1 = new symantec.itools.multimedia.ImageViewer();
		imageViewer1.reshape(12,12,36,36);
		borderPanel1.add(imageViewer1);
		imageViewer2 = new symantec.itools.multimedia.ImageViewer();
		imageViewer2.reshape(48,12,166,32);
		borderPanel1.add(imageViewer2);
		label1 = new java.awt.Label("服务台");
		label1.reshape(216,12,144,36);
		label1.setFont(new Font("Dialog", Font.BOLD, 22));
		borderPanel1.add(label1);
		borderPanel2 = new symantec.itools.awt.BorderPanel();
		borderPanel2.setLayout(null);
		borderPanel2.reshape(insets().left + 12,insets().top + 60,132,480);
		add(borderPanel2);
		borderPanel2.setPaddingTop(1);
		borderPanel2.setPaddingBottom(1);
		borderPanel2.setPaddingLeft(1);
		borderPanel2.setPaddingRight(1);
		borderPanel2.setIPadTop(1);
		borderPanel2.setIPadBottom(1);
		borderPanel2.setIPadSides(1);
		borderPanel2.setBevelStyle(symantec.itools.awt.BorderPanel.BEVEL_RAISED);
		b_logOnOff = new symantec.itools.awt.TriSttButton();
		b_logOnOff.reshape(12,12,106,34);
		borderPanel2.add(b_logOnOff);
		b_logOnOff.disable();
		b_logOnOff.setToggleButton(true);
		b_logOnOff.setButtonDown(true);
		b_billingEnquiry = new symantec.itools.awt.TriSttButton();
		b_billingEnquiry.reshape(12,60,106,34);
		borderPanel2.add(b_billingEnquiry);
		b_billingEnquiry.disable();
		b_billingEnquiry.setToggleButton(true);
		b_payment = new symantec.itools.awt.TriSttButton();
		b_payment.reshape(12,108,102,34);
		borderPanel2.add(b_payment);
		b_payment.disable();
		b_payment.setToggleButton(true);
		b_customerAdministration = new symantec.itools.awt.TriSttButton();
		b_customerAdministration.reshape(12,156,106,34);
		borderPanel2.add(b_customerAdministration);
		b_customerAdministration.disable();
		b_customerAdministration.setToggleButton(true);
		b_billingSubsystem = new symantec.itools.awt.TriSttButton();
		b_billingSubsystem.reshape(12,204,106,34);
		borderPanel2.add(b_billingSubsystem);
		b_billingSubsystem.disable();
		b_billingSubsystem.setToggleButton(true);
		b_businessReport = new symantec.itools.awt.TriSttButton();
		b_businessReport.reshape(12,252,106,30);
		borderPanel2.add(b_businessReport);
		b_businessReport.disable();
		b_businessReport.setToggleButton(true);
		b_systemConfiguration = new symantec.itools.awt.TriSttButton();
		b_systemConfiguration.reshape(12,300,106,34);
		borderPanel2.add(b_systemConfiguration);
		b_systemConfiguration.disable();
		b_systemConfiguration.setToggleButton(true);
		setTitle("ECS Service Desk");
		//}}
		String cur_path = new java.io.File(".").getAbsolutePath();
		try {
			imageViewer2.setURL(new java.net.URL("file", "localhost", cur_path + "\\images\\ecl.GIF"));
    	} catch (java.net.MalformedURLException error) {
		}
		try {
			imageViewer1.setURL(new java.net.URL("file", "localhost", cur_path + "\\images\\ecsc.GIF"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_logOnOff.setNmlURL(new java.net.URL("file", "localhost", cur_path + "\\images\\1.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_logOnOff.setFocURL(new java.net.URL("file", "localhost", cur_path + "\\images\\1-1.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_logOnOff.setDnURL(new java.net.URL("file", "localhost", cur_path + "\\images\\1-2.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_billingEnquiry.setNmlURL(new java.net.URL("file", "localhost", cur_path + "\\images\\2.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_billingEnquiry.setFocURL(new java.net.URL("file", "localhost", cur_path + "\\images\\2-1.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_billingEnquiry.setDnURL(new java.net.URL("file", "localhost", cur_path + "\\images\\2-2.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_payment.setNmlURL(new java.net.URL("file", "localhost", cur_path + "\\images\\3.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_payment.setFocURL(new java.net.URL("file", "localhost", cur_path + "\\images\\3-1.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_payment.setDnURL(new java.net.URL("file", "localhost", cur_path + "\\images\\3-2.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_customerAdministration.setNmlURL(new java.net.URL("file", "localhost", cur_path + "\\images\\4.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_customerAdministration.setFocURL(new java.net.URL("file", "localhost", cur_path + "\\images\\4-1.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_customerAdministration.setDnURL(new java.net.URL("file", "localhost", cur_path + "\\images\\4-2.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_billingSubsystem.setNmlURL(new java.net.URL("file", "localhost", cur_path + "\\images\\5.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_billingSubsystem.setFocURL(new java.net.URL("file", "localhost", cur_path + "\\images\\5-1.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_billingSubsystem.setDnURL(new java.net.URL("file", "localhost", cur_path + "\\images\\5-2.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_businessReport.setNmlURL(new java.net.URL("file", "localhost", cur_path + "\\images\\6.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_businessReport.setFocURL(new java.net.URL("file", "localhost", cur_path + "\\images\\6-1.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_businessReport.setDnURL(new java.net.URL("file", "localhost", cur_path + "\\images\\6-2.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_systemConfiguration.setNmlURL(new java.net.URL("file", "localhost", cur_path + "\\images\\7.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_systemConfiguration.setFocURL(new java.net.URL("file", "localhost", cur_path + "\\images\\7-1.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		try {
			b_systemConfiguration.setDnURL(new java.net.URL("file", "localhost", cur_path + "\\images\\7-2.gif"));
		} catch (java.net.MalformedURLException error) {
		}
		CUrrentTime=new CurrentTime(this);
		CUrrentTime.start();
		cardLayout=(CardLayout)content.getLayout();
		this.setCursor(Frame.WAIT_CURSOR);
        password=new Password(this);
        this.setCursor(Frame.DEFAULT_CURSOR);
        content.add("logOnOff",password);
		//{{INIT_MENUS
		//}}
	}

	public ECS(String title) {
	    this();
	    setTitle(title);
	}

    public synchronized void show() {
//    	move(50,50);
    	move(-4,-4);
    	super.show();
	    password.init_pwd();
    }

	public boolean handleEvent(Event event) {
    	if (event.id == Event.WINDOW_DESTROY) {
    	    if(!isLogin){
    	        hide();
    	        dispose();
    	        System.exit(0);
    	    }
            return true;
    	}
		if (event.target == b_logOnOff && event.id == Event.ACTION_EVENT) {
			bLogOnOff_Clicked(event);
			return true;
		}
		if (event.target == b_customerAdministration && event.id == Event.ACTION_EVENT) {
			bCustomerAdministration_Clicked(event);
			return true;
		}
		if (event.target == b_billingSubsystem && event.id == Event.ACTION_EVENT) {
			bBillingSubsystem_Clicked(event);
			return true;
		}
		if (event.target == b_payment && event.id == Event.ACTION_EVENT) {
			bPayment_Clicked(event);
			return true;
		}
		if (event.target == b_businessReport && event.id == Event.ACTION_EVENT) {
			bBusinessReport_Clicked(event);
			return true;
		}
		if (event.target == b_systemConfiguration && event.id == Event.ACTION_EVENT) {
			bSystemConfiguration_Clicked(event);
			return true;
		}
		if (event.target == b_billingEnquiry && event.id == Event.ACTION_EVENT) {
			bBillingEnquiry_Clicked(event);
			return true;
		}
		if (event.target == b_logOnOff && event.id == Event.ACTION_EVENT) {
			bLogOnOff_Clicked(event);
			return true;
		}
		if (event.target == this && event.id == Event.GOT_FOCUS) {
			ECS_GotFocus(event);
			return true;
		}
		return super.handleEvent(event);
	}

	public boolean action(Event event, Object arg) {
		if (event.target instanceof MenuItem) {
			String label = (String) arg;
			if (label.equalsIgnoreCase("About")) {
				About_Action(event);
				return true;
			} else
				if (label.equalsIgnoreCase("Exit")) {
					Exit_Action(event);
					return true;
			}
		}
		return super.action(event, arg);
	}

	static public void main(String args[]) {
	    ecs=new ECS();
	    ecs.show();
	}
	void disableButton(){
	    l_operator.setText("");
	    loginTime.setText("");
		bLogOnOff_Clicked(null);
    	b_billingEnquiry.disable();
    	b_payment.disable();
	    b_customerAdministration.disable();
	    b_billingSubsystem.disable();
    	b_businessReport.disable();
    	b_systemConfiguration.disable();
		return;
	}
    void enableButton(){
        b_logOnOff.disable();

        l_operator.setText(Password.opr_name);
        Date d=new Date();
        // loginTime.setText(d.toLocaleString());
        /* Deleted by Deng Lin 1998-11-04 10:00
        // Y2K Error
        loginTime.setText(FUMs.dateToString(d).substring(2,19));
        */
        //( Added by Deng Lin 1998-11-04 10:00
        loginTime.setText(FUMs.dateToString(d).substring(0,19));
        //)

        customerAddMaxNum=4;
        customerEditMaxNum=5;
        customerDeleteMaxNum=5;
        serviceConfigurationMaxNum=3;
        servicePlanConfigurationMaxNum=3;


        customerAddName=new String[customerAddMaxNum];
        for(int i=0;i<customerAddMaxNum;i++){
            customerAddName[i]="\""+i+"\"";
        }
        customerAddObject=new Component[customerAddMaxNum];
        customerAddIndex=-1;

        customerEditName=new String[customerEditMaxNum];
        for(int i=0;i<customerEditMaxNum;i++){
            customerEditName[i]="\""+i+"\"";
        }
        customerEditObject=new Component[customerEditMaxNum];
        customerEditIndex=-1;

        customerDeleteName=new String[customerDeleteMaxNum];
        for(int i=0;i<customerDeleteMaxNum;i++){
            customerDeleteName[i]="\""+i+"\"";
        }
        customerDeleteObject=new Component[customerDeleteMaxNum];
        customerDeleteIndex=-1;

        serviceConfigurationName=new String[serviceConfigurationMaxNum];
        for(int i=0;i<serviceConfigurationMaxNum;i++){
            serviceConfigurationName[i]="\""+i+"\"";
        }
        serviceConfigurationObject=new Component[serviceConfigurationMaxNum];
        serviceConfigurationIndex=-1;

        servicePlanConfigurationName=new String[servicePlanConfigurationMaxNum];
        for(int i=0;i<servicePlanConfigurationMaxNum;i++){
            servicePlanConfigurationName[i]="\""+i+"\"";
        }
        servicePlanConfigurationObject=new Component[servicePlanConfigurationMaxNum];
        servicePlanConfigurationIndex=-1;
        if(Password.level.equals("optr")){
            enableOptr();
    	    b_billingEnquiry.enable();
    	    //b_payment.enable();

        }
        else if(Password.level.equals("agnt")){
            enableAgnt();
    	    b_billingEnquiry.enable();
    	    //b_payment.enable();
	    	b_customerAdministration.enable();

		}else if(Password.level.equals("supr")){
		    enableSupr();
    	    b_billingEnquiry.enable();
    	    b_payment.enable();
	    	b_customerAdministration.enable();
	        b_billingSubsystem.enable();
    	    b_businessReport.enable();
    	    b_systemConfiguration.enable();
        }else if(Password.level.equals("admn")){
            enableAdmn();
    	    b_billingEnquiry.enable();
    	    b_payment.enable();
	    	b_customerAdministration.enable();
	        b_billingSubsystem.enable();
    	    b_businessReport.enable();
    	    b_systemConfiguration.enable();
        }
	    b_logOnOff.enable();


    }
    void enableOptr(){
    		billingEnquiry = new symantec.itools.awt.TabPanel();
    		billingEnquiry.setLayout(new CardLayout(0,0));
    		billingEnquiry.reshape(10,10,587,467);
    		content.add("billingEnquiry", billingEnquiry);
    		{
    			java.lang.String[] tempString = new java.lang.String[3];
    			tempString[0] = new java.lang.String("服务清单");
    			tempString[1] = new java.lang.String("本月计费基本信息");
    			tempString[2] = new java.lang.String("上月月结单");

    			/* Deleted by Deng Lin 1998-12-14 14:00
    			tempString[3] = new java.lang.String("帐务记录");
    			*/
    			
    			billingEnquiry.setPanelLabels(tempString);
    		}

            new ServiceList(billingEnquiry);
            
            new UserRecord(billingEnquiry);
            
            new AccountEnquiry(billingEnquiry);

            /* Deleted by Deng Lin 1998-12-14 14:00
            new BillingLog(billingEnquiry);
            */

            billingEnquiry.showTab(0);
            
            payment=new Payment();
            content.add("payment",payment);
    }
    void enableAgnt(){
            enableOptr();
    		customerAdministration = new symantec.itools.awt.TabPanel();
    		customerAdministration.setLayout(new CardLayout(0,0));
    		customerAdministration.reshape(10,10,587,467);
    		content.add("customerAdministration", customerAdministration);
    		{
    			java.lang.String[] tempString = new java.lang.String[4];
    			tempString[0] = new java.lang.String("新增客户");
    			tempString[1] = new java.lang.String("编辑客户");
    			tempString[2] = new java.lang.String("删除客户");
    			//( Added by Deng Lin 1998-12-25 9:00
    			tempString[3] = new java.lang.String("暂停/恢复客户");
    			//)
    			customerAdministration.setPanelLabels(tempString);
    		}

	    	customerAddPanel = new java.awt.Panel();
    		customerAddPanel.setLayout(new CardLayout(0,0));
    		customerAddPanel.reshape(12,33,563,423);
    		customerAdministration.add(customerAddPanel);

	    	customerAdd=new Company(null);
    		customerAdd.setisBasicNew(true);
    		customerAdd.setisProfileNew(true);
    		customerAdd.setisExistBillingAccount(false);
    		customerAdd.settopLabel("增加客户表格");
    		customerAdd.setparentType(Company.ADD);
    		setcustomerAddPanel(customerAdd);


    		customerEditPanel = new java.awt.Panel();
    		customerEditPanel.setLayout(new CardLayout(0,0));
    		customerEditPanel.reshape(12,33,563,423);
    		customerAdministration.add(customerEditPanel);

    		customerEdit=new CustomerEdit();
    		customerEdit.setisEdit(true);
    		customerEdit.setparentType(Company.EDIT);
    		setcustomerEditPanel(customerEdit);


    		customerDeletePanel = new java.awt.Panel();
    		customerDeletePanel.setLayout(new CardLayout(0,0));
    		customerDeletePanel.reshape(12,33,563,423);
    		customerAdministration.add(customerDeletePanel);

    		customerDelete=new CustomerEdit();
    		customerDelete.setisEdit(false);
    		customerDelete.setparentType(Company.DELETE);
    		setcustomerDeletePanel(customerDelete);

    		//( Added by Deng Lin 1998-12-25 9:00
    		customerSuspendPanel = new java.awt.Panel();
    		customerSuspendPanel.setLayout(new CardLayout(0,0));
    		customerSuspendPanel.reshape(12,33,563,423);
    		customerAdministration.add(customerSuspendPanel);

    		customerSuspend=new Suspend();
    		customerSuspendPanel.add(customerSuspend);
    		customerSuspend.show();
	    	//)
	    	
	    	customerAdministration.showTab(0);
  	
    }
    void enableSupr(){
            enableAgnt();
            billingSubsystem=new BillingSubsystem();
            content.add("billingSubsystem",billingSubsystem);

		    content.add("businessReport",new BusinessReport());

    		systemConfiguration = new symantec.itools.awt.TabPanel();
	    	systemConfiguration.setLayout(null);
		    systemConfiguration.reshape(10,10,587,467);
    		content.add("systemConfiguration",systemConfiguration);
    		{
    			java.lang.String[] tempString = new java.lang.String[4];
    			tempString[0] = new java.lang.String("员工维护");
    			tempString[1] = new java.lang.String("服务配置");
    			tempString[2] = new java.lang.String("计划配置");

    			/* Deleted by Deng Lin 1998-12-14 14:00
    			tempString[3] = new java.lang.String("报关员配置");
    			tempString[4] = new java.lang.String("系统参数");
    			*/
    			
    			tempString[3] = new java.lang.String("系统参数");
    			systemConfiguration.setPanelLabels(tempString);
    		}
    		OPerator=new Operator();
    		systemConfiguration.add(OPerator);

    		serviceConfigurationPanel = new java.awt.Panel();
    		serviceConfigurationPanel.setLayout(new CardLayout(0,0));
    		serviceConfigurationPanel.reshape(12,33,582,455);
    		systemConfiguration.add(serviceConfigurationPanel);


    		servicePlanConfigurationPanel = new java.awt.Panel();
    		servicePlanConfigurationPanel.setLayout(new CardLayout(0,0));
    		servicePlanConfigurationPanel.reshape(12,33,582,455);
    		systemConfiguration.add(servicePlanConfigurationPanel);

	    	/* Deleted by Deng Lin 1998-12-14 14:00
	    	new CoffInfo(systemConfiguration);
	    	*/

	    	systemConfiguration.showTab(0);

            serviceSet=new ServiceSet();
            if(serviceSet==null){
                new ErrorMessageBox(this,"错误: 起始服务组时发生错误.").show();
            }
            else{
                setserviceConfigurationPanel(serviceSet);
            }

            servicePlanSet=new ServicePlanSet();
            setservicePlanConfigurationPanel(servicePlanSet);
    }
    void enableAdmn(){
            enableSupr();
    		systemConfiguration.add(new SystemParameter());
    		systemConfiguration.showTab(0);

    }
    static boolean setcustomerAddPanel(Component comp){
        if(customerAddIndex>=customerAddMaxNum-1){
            new ErrorMessageBox(ECS.ecs,"Overflow").show();
            return false;
        }
        customerAddIndex++;
        customerAddObject[customerAddIndex]=comp;
        customerAddPanel.add(customerAddName[customerAddIndex],customerAddObject[customerAddIndex]);
        CardLayout c=(CardLayout)customerAddPanel.getLayout();
        c.show(customerAddPanel,customerAddName[customerAddIndex]);
        customerAddObject[customerAddIndex].show();
        return true;

    }
    static boolean setcustomerEditPanel(Component comp){
        if(customerEditIndex>=customerEditMaxNum-1){
            new ErrorMessageBox(ECS.ecs,"Overflow").show();
            return false;
        }
        customerEditIndex++;
        customerEditObject[customerEditIndex]=comp;
        customerEditPanel.add(customerEditName[customerEditIndex],customerEditObject[customerEditIndex]);
        CardLayout c=(CardLayout)customerEditPanel.getLayout();
        c.show(customerEditPanel,customerEditName[customerEditIndex]);
        customerEditObject[customerEditIndex].show();
        return true;

    }
    static boolean setcustomerDeletePanel(Component comp){
        if(customerDeleteIndex>=customerDeleteMaxNum-1){
            new ErrorMessageBox(ECS.ecs,"Overflow").show();
            return false;
        }
        customerDeleteIndex++;
        customerDeleteObject[customerDeleteIndex]=comp;
        customerDeletePanel.add(customerDeleteName[customerDeleteIndex],customerDeleteObject[customerDeleteIndex]);
        CardLayout c=(CardLayout)customerDeletePanel.getLayout();
        c.show(customerDeletePanel,customerDeleteName[customerDeleteIndex]);
        customerDeleteObject[customerDeleteIndex].show();
        return true;

    }
    static boolean setserviceConfigurationPanel(Component comp){
        if(serviceConfigurationIndex>=serviceConfigurationMaxNum-1){
            new ErrorMessageBox(ECS.ecs,"Overflow").show();
            return false;
        }
        if(serviceConfigurationPanel==null){
            new ErrorMessageBox(ECS.ecs,"null pointer").show();
            return false;
        }
        serviceConfigurationIndex++;
        serviceConfigurationObject[serviceConfigurationIndex]=comp;
        serviceConfigurationPanel.add(serviceConfigurationName[serviceConfigurationIndex],serviceConfigurationObject[serviceConfigurationIndex]);
        CardLayout c=(CardLayout)serviceConfigurationPanel.getLayout();
        c.show(serviceConfigurationPanel,serviceConfigurationName[serviceConfigurationIndex]);
        serviceConfigurationObject[serviceConfigurationIndex].show();
        return true;

    }
    static boolean setservicePlanConfigurationPanel(Component comp){
        if(servicePlanConfigurationIndex>=servicePlanConfigurationMaxNum-1){
            new ErrorMessageBox(ECS.ecs,"Overflow").show();
            return false;
        }
        servicePlanConfigurationIndex++;
        servicePlanConfigurationObject[servicePlanConfigurationIndex]=comp;
        servicePlanConfigurationPanel.add(servicePlanConfigurationName[servicePlanConfigurationIndex],servicePlanConfigurationObject[servicePlanConfigurationIndex]);
        CardLayout c=(CardLayout)servicePlanConfigurationPanel.getLayout();
        c.show(servicePlanConfigurationPanel,servicePlanConfigurationName[servicePlanConfigurationIndex]);
        servicePlanConfigurationObject[servicePlanConfigurationIndex].show();
        return true;

    }
    static boolean removecustomerAddPanel(){
        if(customerAddIndex<1){
            new ErrorMessageBox(ECS.ecs,"Underflow").show();
            return false;
        }
        else{
            customerAddPanel.remove(customerAddObject[customerAddIndex]);
            customerAddObject[customerAddIndex]=null;
            customerAddIndex--;
            if(customerAddIndex>-1){
                CardLayout c=(CardLayout)customerAddPanel.getLayout();
                c.show(customerAddPanel,customerAddName[customerAddIndex]);
                customerAddObject[customerAddIndex].show();
            }
        }
        return true;
    }
    static boolean removecustomerEditPanel(){
        if(customerEditIndex<1){
            new ErrorMessageBox(ECS.ecs,"Underflow").show();
            return false;
        }
        else{
            customerEditPanel.remove(customerEditObject[customerEditIndex]);
            customerEditObject[customerEditIndex]=null;
            customerEditIndex--;
            if(customerEditIndex>-1){
                CardLayout c=(CardLayout)customerEditPanel.getLayout();
                c.show(customerEditPanel,customerEditName[customerEditIndex]);
                customerEditObject[customerEditIndex].show();
            }
        }
        return true;
    }
    static boolean removecustomerDeletePanel(){
        if(customerDeleteIndex<1){
            new ErrorMessageBox(ECS.ecs,"Underflow").show();
            return false;
        }
        else{
            customerDeletePanel.remove(customerDeleteObject[customerDeleteIndex]);
            customerDeleteObject[customerDeleteIndex]=null;
            customerDeleteIndex--;
            if(customerDeleteIndex>-1){
                CardLayout c=(CardLayout)customerDeletePanel.getLayout();
                c.show(customerDeletePanel,customerDeleteName[customerDeleteIndex]);
                customerDeleteObject[customerDeleteIndex].show();
            }
        }
        return true;
    }
    static boolean removeserviceConfigurationPanel(){
        if(serviceConfigurationIndex<1){
            new ErrorMessageBox(ECS.ecs,"Underflow").show();
            return false;
        }
        else{
            serviceConfigurationPanel.remove(serviceConfigurationObject[serviceConfigurationIndex]);
            serviceConfigurationObject[serviceConfigurationIndex]=null;
            serviceConfigurationIndex--;
            if(serviceConfigurationIndex>-1){
                CardLayout c=(CardLayout)serviceConfigurationPanel.getLayout();
                c.show(serviceConfigurationPanel,serviceConfigurationName[serviceConfigurationIndex]);
                serviceConfigurationObject[serviceConfigurationIndex].show();
            }
        }
        return true;
    }
    static boolean removeservicePlanConfigurationPanel(){
        if(servicePlanConfigurationIndex<1){
            new ErrorMessageBox(ECS.ecs,"Underflow").show();
            return false;
        }
        else{
            servicePlanConfigurationPanel.remove(servicePlanConfigurationObject[servicePlanConfigurationIndex]);
            servicePlanConfigurationObject[servicePlanConfigurationIndex]=null;
            servicePlanConfigurationIndex--;
            if(servicePlanConfigurationIndex>-1){
                CardLayout c=(CardLayout)servicePlanConfigurationPanel.getLayout();
                c.show(servicePlanConfigurationPanel,servicePlanConfigurationName[servicePlanConfigurationIndex]);
                servicePlanConfigurationObject[servicePlanConfigurationIndex].show();
            }
        }
        return true;
    }
    
    static void ecsSetFocus(Component fcomp) {
        currentFocus = fcomp;
    }

	//{{DECLARE_CONTROLS
	symantec.itools.awt.BorderPanel borderPanel3;
	java.awt.Label label2;
	java.awt.Label label4;
	java.awt.Label label3;
	symantec.itools.awt.BorderPanel borderPanel5;
	java.awt.Label loginTime;
	symantec.itools.awt.BorderPanel borderPanel4;
	java.awt.Label l_operator;
	symantec.itools.awt.BorderPanel borderPanel6;
	java.awt.Label currentTime;
	symantec.itools.awt.BorderPanel content;
	symantec.itools.awt.BorderPanel borderPanel1;
	symantec.itools.multimedia.ImageViewer imageViewer1;
	symantec.itools.multimedia.ImageViewer imageViewer2;
	java.awt.Label label1;
	symantec.itools.awt.BorderPanel borderPanel2;
	symantec.itools.awt.TriSttButton b_logOnOff;
	symantec.itools.awt.TriSttButton b_billingEnquiry;
	symantec.itools.awt.TriSttButton b_payment;
	symantec.itools.awt.TriSttButton b_customerAdministration;
	symantec.itools.awt.TriSttButton b_billingSubsystem;
	symantec.itools.awt.TriSttButton b_businessReport;
	symantec.itools.awt.TriSttButton b_systemConfiguration;
	//}}
	static Frame ecs;
	boolean isLogin=false;
	CurrentTime CUrrentTime;
	symantec.itools.awt.TabPanel billingEnquiry;
	symantec.itools.awt.TabPanel customerAdministration;
	symantec.itools.awt.TabPanel systemConfiguration;

	Payment payment;
	BillingSubsystem billingSubsystem;
	CardLayout cardLayout;
	Company customerAdd;
	CustomerEdit customerEdit;
	CustomerEdit customerDelete;
    //( Added by Deng Lin 1998-12-24
	Suspend customerSuspend;
	//)
	Operator OPerator;
	ServiceSet serviceSet;
	ServicePlanSet servicePlanSet;
	Password password;

    static Component currentFocus = null;
    
	static java.awt.Panel customerAddPanel;
	static java.awt.Panel customerEditPanel;
	static java.awt.Panel customerDeletePanel;
	//( Added by Deng Lin
	static java.awt.Panel customerSuspendPanel;
	//)
	static java.awt.Panel serviceConfigurationPanel;
	static java.awt.Panel servicePlanConfigurationPanel;

	public static String customerAddName[];
	public static String customerEditName[];
	public static String customerDeleteName[];
	public static String serviceConfigurationName[];
	public static String servicePlanConfigurationName[];

	public static Component customerAddObject[];
	public static Component customerEditObject[];
	public static Component customerDeleteObject[];
	public static Component serviceConfigurationObject[];
	public static Component servicePlanConfigurationObject[];


	public static int customerAddIndex;
	public static int customerEditIndex;
	public static int customerDeleteIndex;
	public static int serviceConfigurationIndex;
	public static int servicePlanConfigurationIndex;

	public static int customerAddMaxNum;
	public static int customerEditMaxNum;
	public static int customerDeleteMaxNum;
	public static int serviceConfigurationMaxNum;
	public static int servicePlanConfigurationMaxNum;

	//{{DECLARE_MENUS
	//}}
}
