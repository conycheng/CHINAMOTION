/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;

public class SystemParameter extends Panel {
	void bRetrieve_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		try {
   		    String code=company_acc_code.getText().trim();
		    rq.setSQL("SELECT account_name FROM informix.tblcustomers WHERE account_code=\""+code+"\"");
    		rv=rq.executeRequest();
       		if(!rv.first()){
                new ErrorMessageBox(ECS.ecs,"注意: 数据库内找不到本公司资料.").show();
		        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
    		    return ;
    		}
    		else{
    		    String name;
    		    name=rv.getString("account_name");
    		    if(name!=null){
    		        account_name.setText(name);
    		    }
    		    else{
    		        account_name.setText("");
    		    }
    		    company_acc_code.setEditable(false);
    		    //company_acc_code.disable();
    		    account_name.setEditable(false);
    		    //account_name.disable();
    		    rq.setSQL("SELECT * FROM tblSettings WHERE company_acc_code=\""+code+"\"");
    		    rv=rq.executeRequest();
    		    if(rv.first()){
                    String str;
                    str=rv.getString("billing_type");
                    if(str!=null){
                        str=str.trim();
                        if(str.equals("0")){
                            bill_type.select(0);
                        }
                        else if(str.equals("1")){
                            bill_type.select(1);
                        }
                    }
                    str=rv.getString("grace_period");
                    if(str!=null){
                        str=str.trim();
                        grace_period.setText(str);
                    }
                    else{
                        grace_period.setText("");
                    }
                    str=rv.getString("overdue_warn_1st");
                    if(str!=null){
                        str=str.trim();
                        overdue_warn_1st.setText(str);
                    }
                    else{
                        overdue_warn_1st.setText("");
                    }
                    str=rv.getString("overdue_warn_2nd");
                    if(str!=null){
                        str=str.trim();
                        overdue_warn_2nd.setText(str);
                    }
                    else{
                        overdue_warn_2nd.setText("");
                    }
                    str=rv.getString("overdue_warn_3rd");
                    if(str!=null){
                        str=str.trim();
                        overdue_warn_3rd.setText(str);
                    }
                    else{
                        overdue_warn_3rd.setText("");
                    }
                    str=rv.getString("overdue_email");
                    if (str!=null) {
                        str=str.trim();
                        tf_notifier.setText(str);
                    }
                    else {
                        tf_notifier.setText("");
                    }
                    str=rv.getString("billing_offset");
                    if(str!=null){
                        str=str.trim();
                        Bday_offset.setText(str);
                    }
                    else{
                        Bday_offset.setText("");
                    }
                    str=rv.getString("payment_due");
                    if(str!=null){
                        str=str.trim();
                        payment_due.setText(str);
                    }
                    else{
                        payment_due.setText("");
                    }
                    str=rv.getString("record_keep_days");
                    if(str!=null){
                        str=str.trim();
                        record_keep_days.setText(str);
                    }
                    else{
                        record_keep_days.setText("");
                    }
                    str=rv.getString("start_cnt_date");
                    if(str!=null){
                        str=str.trim();
                        start_cnt_date.setText(str);
                    }
                    else{
                        start_cnt_date.setText("");
                    }
                    isNew=false;
    		    }
    		    else{
                    grace_period.setText("");
                    overdue_warn_1st.setText("");
                    overdue_warn_2nd.setText("");
                    overdue_warn_3rd.setText("");
                    Bday_offset.setText("");
                    payment_due.setText("");
                    record_keep_days.setText("");
                    start_cnt_date.setText("");
                    isNew=true;
    		    }
    		    b_save.enable();
    		}
		}
		catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
//        new ErrorMessageBox(ECS.ecs,"Successful").show();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void companyAccCode_LostFocus(Event event) {


		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		init(company_acc_code.getText());
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void bSave_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

	    String str;
        try{
            if(isNew){
                if(!rv.getNewRecord()){
                    new ErrorMessageBox(ECS.ecs,"错误: 加新记录时发生错误.").show();
                    return;
                }
                else{
                    rv.setString("company_acc_code",company_acc_code.getText());
                    int i=bill_type.getSelectedIndex();
                    if(i>-1){
                        rv.setLong("billing_type",i);
                    }
                    else{
                        rv.setNull("billing_type",4);
                    }
                    str=grace_period.getText();
                    if(str!=null){
                        str=str.trim();
                        if(str.length()==0){
                            str=null;
                        }
                    }
                    if(str==null){
                        rv.setNull("grace_period",4);
                    }
                    else{
                        rv.setString("grace_period",str);
                    }
                    str=overdue_warn_1st.getText();
                    if(str!=null){
                        str=str.trim();
                        if(str.length()==0){
                            str=null;
                        }
                    }
                    if(str==null){
                        rv.setNull("overdue_warn_1st",4);
                    }
                    else{
                        rv.setString("overdue_warn_1st",str);
                    }
                    str=overdue_warn_2nd.getText();
                    if(str!=null){
                        str=str.trim();
                        if(str.length()==0){
                            str=null;
                        }
                    }
                    if(str==null){
                        rv.setNull("overdue_warn_2nd",4);
                    }
                    else{
                        rv.setString("overdue_warn_2nd",str);
                    }
                    str=overdue_warn_3rd.getText();
                    if(str!=null){
                        str=str.trim();
                        if(str.length()==0){
                            str=null;
                        }
                    }
                    if(str==null){
                        rv.setNull("overdue_warn_3rd",4);
                    }
                    else{
                        rv.setString("overdue_warn_3rd",str);
                    }
                    str=tf_notifier.getText();
                    if (str!=null) {
                        str=str.trim();
                        if (str.length()==0) {
                            str=null;
                        }
                    }
                    if (str==null) {
                        rv.setNull("overdue_email",4);
                    }
                    else {
                        rv.setString("overdue_email", str);
                    }
                    str=Bday_offset.getText();
                    if(str!=null){
                        str=str.trim();
                        if(str.length()==0){
                            str=null;
                        }
                    }
                    if(str==null){
                        rv.setNull("billing_offset",4);
                    }
                    else{
                        rv.setString("billing_offset",str);
                    }
                    str=payment_due.getText();
                    if(str!=null){
                        str=str.trim();
                        if(str.length()==0){
                            str=null;
                        }
                    }
                    if(str==null){
                        rv.setNull("payment_due",4);
                    }
                    else{
                        rv.setString("payment_due",str);
                    }
                    str=record_keep_days.getText();
                    if(str!=null){
                        str=str.trim();
                        if(str.length()==0){
                            str=null;
                        }
                    }
                    if(str==null){
                        rv.setNull("record_keep_days",4);
                    }
                    else{
                        rv.setString("record_keep_days",str);
                    }
                    str=start_cnt_date.getText();
                    if(str!=null){
                        str=str.trim();
                        if(str.length()==0){
                            str=null;
                        }
                    }
                    if(str==null){
                        rv.setNull("start_cnt_date",4);
                    }
                    else{
                        rv.setString("start_cnt_date",str);
                    }
                }
                int loc=rv.getCurrentRecordNumber();
                rv.saveMultiView();
                rv.goTo(loc);
                isNew=false;

            }
            else{
                int i=bill_type.getSelectedIndex();
                if(i>-1){
                    rv.setLong("billing_type",i);
                }
                else{
                    rv.setNull("billing_type",4);
                }
                str=grace_period.getText();
                if(str!=null){
                    str=str.trim();
                    if(str.length()==0){
                        str=null;
                    }
                }
                if(str==null){
                    rv.setNull("grace_period",4);
                }
                else{
                    rv.setString("grace_period",str);
                }
                str=overdue_warn_1st.getText();
                if(str!=null){
                    str=str.trim();
                    if(str.length()==0){
                        str=null;
                    }
                }
                if(str==null){
                    rv.setNull("overdue_warn_1st",4);
                }
                else{
                    rv.setString("overdue_warn_1st",str);
                }
                str=overdue_warn_2nd.getText();
                if(str!=null){
                    str=str.trim();
                    if(str.length()==0){
                        str=null;
                    }
                }
                if(str==null){
                    rv.setNull("overdue_warn_2nd",4);
                }
                else{
                    rv.setString("overdue_warn_2nd",str);
                }
                str=overdue_warn_3rd.getText();
                if(str!=null){
                    str=str.trim();
                    if(str.length()==0){
                        str=null;
                    }
                }
                if(str==null){
                    rv.setNull("overdue_warn_3rd",4);
                }
                else{
                    rv.setString("overdue_warn_3rd",str);
                }
                str=tf_notifier.getText();
                if (str!=null) {
                    str=str.trim();
                    if (str.length()==0) {
                        str=null;
                    }
                }
                if (str==null) {
                    rv.setNull("overdue_email",4);
                }
                else {
                    rv.setString("overdue_email", str);
                }
                str=Bday_offset.getText();
                if(str!=null){
                    str=str.trim();
                    if(str.length()==0){
                        str=null;
                    }
                }
                if(str==null){
                    rv.setNull("billing_offset",4);
                }
                else{
                    rv.setString("billing_offset",str);
                }
                str=payment_due.getText();
                if(str!=null){
                    str=str.trim();
                    if(str.length()==0){
                        str=null;
                    }
                }
                if(str==null){
                    rv.setNull("payment_due",4);
                }
                else{
                    rv.setString("payment_due",str);
                }
                str=record_keep_days.getText();
                if(str!=null){
                    str=str.trim();
                    if(str.length()==0){
                        str=null;
                    }
                }
                if(str==null){
                    rv.setNull("record_keep_days",4);
                }
                else{
                    rv.setString("record_keep_days",str);
                }
                str=start_cnt_date.getText();
                if(str!=null){
                    str=str.trim();
                    if(str.length()==0){
                        str=null;
                    }
                }
                if(str==null){
                    rv.setNull("start_cnt_date",4);
                }
                else{
                    rv.setString("start_cnt_date",str);
                }
                int loc=rv.getCurrentRecordNumber();
                rv.saveMultiView();
                rv.goTo(loc);

            }
        }
        catch(symjava.sql.SQLException e){
    		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);    		
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
            return;
        }
        new ErrorMessageBox(ECS.ecs,"资料录入成功.").show();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}



	public SystemParameter() {

		//{{INIT_CONTROLS
		setLayout(new CardLayout(0,0));
		//addNotify();
		resize(565,430);
		setBackground(new Color(12632256));
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,565,430);
		add(keyPressManagerPanel1);
		lb_notifier = new java.awt.Label("管理电邮",Label.RIGHT);
		lb_notifier.reshape(288,308,84,20);
		keyPressManagerPanel1.add(lb_notifier);
		company_acc_code = new java.awt.TextField(9);
		company_acc_code.setEditable(false);
		company_acc_code.setText("0000000000");
		company_acc_code.reshape(132,96,136,23);
		keyPressManagerPanel1.add(company_acc_code);
		account_name = new java.awt.TextField();
		account_name.reshape(276,96,264,23);
		keyPressManagerPanel1.add(account_name);
		record_keep_days = new java.awt.TextField(4);
		record_keep_days.reshape(132,132,132,23);
		keyPressManagerPanel1.add(record_keep_days);
		start_cnt_datelabel = new java.awt.Label("开始计费日(每月)");
		start_cnt_datelabel.reshape(288,136,96,16);
		keyPressManagerPanel1.add(start_cnt_datelabel);
		start_cnt_date = new java.awt.TextField();
		start_cnt_date.reshape(388,132,44,20);
		keyPressManagerPanel1.add(start_cnt_date);
		bill_type = new java.awt.Choice();
		bill_type.addItem("周期收费");
		bill_type.addItem("按月收费");
		keyPressManagerPanel1.add(bill_type);
		bill_type.reshape(132,192,118,21);
		payment_due = new java.awt.TextField(3);
		payment_due.reshape(132,228,120,23);
		keyPressManagerPanel1.add(payment_due);
		grace_period = new java.awt.TextField(3);
		grace_period.reshape(132,264,120,23);
		keyPressManagerPanel1.add(grace_period);
		Bday_offset = new java.awt.TextField(3);
		Bday_offset.reshape(132,300,120,23);
		keyPressManagerPanel1.add(Bday_offset);
		overdue_warn_1st = new java.awt.TextField(3);
		overdue_warn_1st.reshape(384,216,120,23);
		keyPressManagerPanel1.add(overdue_warn_1st);
		overdue_warn_2nd = new java.awt.TextField(3);
		overdue_warn_2nd.reshape(384,248,120,23);
		keyPressManagerPanel1.add(overdue_warn_2nd);
		overdue_warn_3rd = new java.awt.TextField(3);
		overdue_warn_3rd.reshape(384,276,120,23);
		keyPressManagerPanel1.add(overdue_warn_3rd);
		tf_notifier = new java.awt.TextField();
		tf_notifier.reshape(384,308,146,20);
		keyPressManagerPanel1.add(tf_notifier);
		lb_3rd = new java.awt.Label("第三次",Label.RIGHT);
		lb_3rd.reshape(312,276,60,20);
		keyPressManagerPanel1.add(lb_3rd);
		lb_2nd = new java.awt.Label("第二次",Label.RIGHT);
		lb_2nd.reshape(312,248,60,20);
		keyPressManagerPanel1.add(lb_2nd);
		lb_odwarn = new java.awt.Label("逾期警告(日)",Label.RIGHT);
		lb_odwarn.reshape(312,180,80,28);
		lb_odwarn.setFont(new Font("Dialog", Font.BOLD, 14));
		keyPressManagerPanel1.add(lb_odwarn);
		lb_1st = new java.awt.Label("第一次",Label.RIGHT);
		lb_1st.reshape(312,216,60,20);
		keyPressManagerPanel1.add(lb_1st);
		label6 = new java.awt.Label("记帐日差",Label.RIGHT);
		label6.reshape(36,300,80,20);
		keyPressManagerPanel1.add(label6);
		label4 = new java.awt.Label("付帐期(日)",Label.RIGHT);
		label4.reshape(36,228,80,23);
		keyPressManagerPanel1.add(label4);
		label5 = new java.awt.Label("宽限期(日)",Label.RIGHT);
		label5.reshape(36,264,80,24);
		keyPressManagerPanel1.add(label5);
		label3 = new java.awt.Label("收费周期",Label.RIGHT);
		label3.reshape(36,192,80,23);
		keyPressManagerPanel1.add(label3);
		label3D1 = new symantec.itools.awt.Label3D();
		label3D1.reshape(24,24,516,57);
		label3D1.setFont(new Font("Dialog", Font.BOLD, 24));
		keyPressManagerPanel1.add(label3D1);
		label3D1.disable();
		label3D1.setText("系统参数设置");
		label1 = new java.awt.Label("本公司编号",Label.RIGHT);
		label1.reshape(24,96,90,24);
		keyPressManagerPanel1.add(label1);
		label2 = new java.awt.Label("数据保留(日)",Label.RIGHT);
		label2.reshape(24,132,90,24);
		keyPressManagerPanel1.add(label2);
		b_save = new java.awt.Button("贮存");
		b_save.reshape(48,372,122,36);
		keyPressManagerPanel1.add(b_save);
		b_retrieve = new java.awt.Button("重取数据");
		b_retrieve.reshape(408,372,122,36);
		keyPressManagerPanel1.add(b_retrieve);
		b_retrieve.disable();
		rect1 = new symantec.itools.awt.shape.Rect();
		rect1.reshape(24,168,516,180);
		keyPressManagerPanel1.add(rect1);
		rect1.setBevelStyle(symantec.itools.awt.shape.Rect.BEVEL_LOWERED);
		//}}
		try {
			bill_type.select(0);
		} catch (IllegalArgumentException e) {
		}
		b_save.disable();
		init(company_acc_code.getText().trim());
		company_acc_code.requestFocus();

		//{{INIT_MENUS
		//}}
	}
    public synchronized void show() {
    	super.show();
		bill_type.reshape(132,192,118,21);
    }

	public boolean handleEvent(Event event) {
    	if (event.id == Event.WINDOW_DESTROY) {
            hide();         // hide the Frame
            return true;
    	}
		if (event.target == b_save && event.id == Event.ACTION_EVENT) {
			bSave_Clicked(event);
			return true;
		}
		if (event.target == company_acc_code && event.id == Event.LOST_FOCUS) {
			companyAccCode_LostFocus(event);
			return true;
		}
		if (event.target == b_retrieve && event.id == Event.ACTION_EVENT) {
			bRetrieve_Clicked(event);
			return true;
		}
		if (event.target == company_acc_code && event.id == Event.KEY_PRESS) {
			Password.charTxtProc(event);
			return false;
		}
		if (event.target == record_keep_days && event.id == Event.KEY_PRESS) {
			Password.intTxtProc(event);
			return false;
		}
		if (event.target == payment_due && event.id == Event.KEY_PRESS) {
			Password.intTxtProc(event);
			return false;
		}
		if (event.target == grace_period && event.id == Event.KEY_PRESS) {
			Password.intTxtProc(event);
			return false;
		}
		if (event.target == Bday_offset && event.id == Event.KEY_PRESS) {
			Password.intTxtProc(event);
			return false;
		}
		if (event.target == overdue_warn_1st && event.id == Event.KEY_PRESS) {
			Password.intTxtProc(event);
			return false;
		}
		if (event.target == overdue_warn_2nd && event.id == Event.KEY_PRESS) {
			Password.intTxtProc(event);
			return false;
		}
		if (event.target == overdue_warn_3rd && event.id == Event.KEY_PRESS) {
			Password.intTxtProc(event);
			return false;
		}
    	
		return super.handleEvent(event);
	}
	boolean init(String code){
	    if(code==null){
	        return false;
	    }
	    code=code.trim();
	    if(code.length()==0){
	        return false;
	    }
		try {
		    rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    rq.setSQL("SELECT account_name FROM informix.tblcustomers WHERE account_code=\""+code+"\"");
		    rq.setOptimisticConcurrency("All");
		    rq.setInitialRecordPosition("First");
    		try {if (rv!=null) rv.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    rv = new symantec.itools.db.pro.RelationView(rq);
		    rv.setName("rv");
       		if(!rv.first()){
                new ErrorMessageBox(ECS.ecs,"注意: 数据库内找不到本公司资料.").show();
    		    return false;
    		}
    		else{
    		    String name;
    		    name=rv.getString("account_name");
    		    if(name!=null){
    		        account_name.setText(name);
    		    }
    		    else{
    		        account_name.setText("");
    		    }
    		    company_acc_code.setEditable(false);
//    		    company_acc_code.disable();
    		    account_name.setEditable(false);
//    		    account_name.disable();
    		    rq.setSQL("SELECT * FROM tblSettings WHERE company_acc_code=\""+code+"\"");
    		    rv=rq.executeRequest();
    		    if(rv.first()){
                    String str;
                    str=rv.getString("billing_type");
                    if(str!=null){
                        str=str.trim();
                        if(str.equals("0")){
                            bill_type.select(0);
                        }
                        else if(str.equals("1")){
                            bill_type.select(1);
                        }
                    }
                    str=rv.getString("grace_period");
                    if(str!=null){
                        str=str.trim();
                        grace_period.setText(str);
                    }
                    else{
                        grace_period.setText("");
                    }
                    str=rv.getString("overdue_warn_1st");
                    if(str!=null){
                        str=str.trim();
                        overdue_warn_1st.setText(str);
                    }
                    else{
                        overdue_warn_1st.setText("");
                    }
                    str=rv.getString("overdue_warn_2nd");
                    if(str!=null){
                        str=str.trim();
                        overdue_warn_2nd.setText(str);
                    }
                    else{
                        overdue_warn_2nd.setText("");
                    }
                    str=rv.getString("overdue_warn_3rd");
                    if(str!=null){
                        str=str.trim();
                        overdue_warn_3rd.setText(str);
                    }
                    else{
                        overdue_warn_3rd.setText("");
                    }
                    str=rv.getString("billing_offset");
                    if(str!=null){
                        str=str.trim();
                        Bday_offset.setText(str);
                    }
                    else{
                        Bday_offset.setText("");
                    }
                    str=rv.getString("payment_due");
                    if(str!=null){
                        str=str.trim();
                        payment_due.setText(str);
                    }
                    else{
                        payment_due.setText("");
                    }
                    str=rv.getString("record_keep_days");
                    if(str!=null){
                        str=str.trim();
                        record_keep_days.setText(str);
                    }
                    else{
                        record_keep_days.setText("");
                    }
                    str=rv.getString("start_cnt_date");
                    if(str!=null){
                        str=str.trim();
                        start_cnt_date.setText(str);
                    }
                    else{
                        start_cnt_date.setText("");
                    }
                    isNew=false;
    		    }
    		    else{
                    grace_period.setText("");
                    overdue_warn_1st.setText("");
                    overdue_warn_2nd.setText("");
                    overdue_warn_3rd.setText("");
                    Bday_offset.setText("");
                    payment_due.setText("");
                    record_keep_days.setText("");
                    start_cnt_date.setText("");
                    isNew=true;
    		    }
    		    b_save.enable();
    		    b_retrieve.enable();
    		}
		}
		catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
            return false;
        }
        return true;
    }
	//{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.Label lb_notifier;
	java.awt.TextField company_acc_code;
	java.awt.TextField account_name;
	java.awt.TextField record_keep_days;
	java.awt.Choice bill_type;
	java.awt.TextField payment_due;
	java.awt.TextField grace_period;
	java.awt.TextField Bday_offset;
	java.awt.TextField overdue_warn_1st;
	java.awt.TextField overdue_warn_2nd;
	java.awt.TextField overdue_warn_3rd;
	java.awt.TextField tf_notifier;
	java.awt.Label lb_3rd;
	java.awt.Label lb_2nd;
	java.awt.Label lb_odwarn;
	java.awt.Label lb_1st;
	java.awt.Label label6;
	java.awt.Label label4;
	java.awt.Label label5;
	java.awt.Label label3;
	symantec.itools.awt.Label3D label3D1;
	java.awt.Label label1;
	java.awt.Label label2;
	java.awt.Button b_save;
	java.awt.Button b_retrieve;
	symantec.itools.awt.shape.Rect rect1;
	java.awt.Label start_cnt_datelabel;
	java.awt.TextField start_cnt_date;
	//}}
    symantec.itools.db.pro.Request rq;
    symantec.itools.db.pro.RelationView rv=null;
    boolean isNew=true;
	
	//{{DECLARE_MENUS
	//}}
}
