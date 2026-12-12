/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;
import java.util.Hashtable;
import java.util.Date;

import FUMs;

public class BillingSubsystem extends Panel implements Runnable
{
    void reportList_ListSelect(Event event) {
        // to do: place event handler code here.
        ta_detailrpt.setText((String) reportList.getSelectedItem());
    }

    Thread threadOp = null;
    BssOpSafe opSafe = null;
    boolean bCancel = false;

    /* Deleted by Deng Lin 1998-07-24 14:00
    String OP_INPUT_USAGE_TIME = "输入使用时间";
    String OP_INPUT_TRANSACTION = "输入交易量";
    */
    //( Added by Deng Lin 1998-07-24 14:00
    String OP_OVERDUE_INTEREST = "逾期利息处理";
    String OP_FEE_INFO = "输入计费信息";
    //)
    
    String OP_CHECK_ACCOUNT = "检查过期帐目";
    String OP_ADD_BILLING = "添加定期收费";
    String OP_CAL_TOTAL_ACCOUNT = "计算总帐";
    String OP_PURGE_USAGE_TIME = "清除旧使用时间";
    String OP_PURGE_BILLING_RECORD = "清除旧收费记录";
    String OP_PURGE_INVOICE_TRACK = "清除旧发票跟踪";
    int    MAX_REPORT_NUMS = 1024;

	public void dispProgress(int cur,int max)
	{
        int percent = 0;
        if(cur > max) cur = max;
        if(max != 0){
            percent = cur*100/max;
        }

        progress.setValue(percent);
        ///progress.updateProgress(percent);
	}

	public void addReport(Object obj,String msg)
	{
	    if(reportList.countItems() > MAX_REPORT_NUMS){
	        reportList.delItem(0);
	    }
	    Date d = new Date();

	    /* Deleted by Deng Lin 1998-11-03 10:00
	    // Y2K Error
	    String report = d.getYear()+"/"+(d.getMonth()+1)+"/"+d.getDate()+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+" ";
	    */
	    //( Added by Deng Lin 1998-11-03 10:00
	    String report = (d.getYear()+1900)+"/"+
	          (d.getMonth()+1)+"/"+d.getDate()+" "+
	          d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+" ";
	    //)
	    
	    report += "("+obj.getClass().getName()+")"+" "+msg;
	    reportList.addItem(report);
	    System.out.println(report);
	    reportList.makeVisible(reportList.countItems()-1);
	}

	public int getRBState() {
	    if( radioButton1.getState() )
	      return 1;
	    else if( radioButton2.getState() )
	      return 2;
	    else if( radioButton3.getState() )
	      return 3;
	    else return -1;  
	}
	
	void enableStart()
	{
	    b_start.enable(rightList.countItems() > 0);
	}

	void enable_all(boolean enable)
	{
	    b_all.enable(enable);
	    b_useageInput.enable(enable);
	    b_timedOperate.enable(enable);
	    b_clearOld.enable(enable);

	    b_left.enable(enable);
	    b_right.enable(enable);

	    b_start.enable(enable);
	    b_pause.enable(!enable);
	    b_cancel.enable(!enable);
	}

	void addOpItem(String op)
	{
	    int count = rightList.countItems();
	    boolean bExist = false;
	    for(int i = 0 ; i < count ; i++){
	        if(rightList.getItem(i).trim().equals(op)){
	            bExist = true;
	            break;
	        }
	    }
	    if(!bExist) rightList.addItem(op);
	}

	void button1_Clicked(Event event)
	{
		reportList.clear();
	}

	void bClearOld_Clicked(Event event)
	{
        addOpItem(OP_PURGE_USAGE_TIME);
        addOpItem(OP_PURGE_BILLING_RECORD);
        addOpItem(OP_PURGE_INVOICE_TRACK);
        enableStart();
	}

	void bTimedOperate_Clicked(Event event)
	{
        addOpItem(OP_CHECK_ACCOUNT);
        addOpItem(OP_ADD_BILLING);
        addOpItem(OP_CAL_TOTAL_ACCOUNT);
        enableStart();
	}

	void bUseageInput_Clicked(Event event)
	{
        /* Deleted by Deng Lin 1998-07-24 14:00
        addOpItem(OP_INPUT_USAGE_TIME);
        addOpItem(OP_INPUT_TRANSACTION);
        */
        //( Added by Deng Lin 1998-07-24 14:00
        addOpItem(OP_FEE_INFO);
        //)
        
        enableStart();
	}

	void bInterest_Clicked(Event event) {
		// to do: place event handler code here.
        addOpItem(OP_OVERDUE_INTEREST);
        addOpItem(OP_FEE_INFO);
        enableStart();
	}

	void bAll_Clicked(Event event)
	{
        /* Deleted by Deng Lin 1998-07-24 14:00
        addOpItem(OP_INPUT_USAGE_TIME);
        addOpItem(OP_INPUT_TRANSACTION);
        */
        //( Added by Deng Lin 1998-12-10 11:00
        addOpItem(OP_OVERDUE_INTEREST);
        addOpItem(OP_FEE_INFO);
        addOpItem(OP_CAL_TOTAL_ACCOUNT);
        //)
        
        /* Deleted by Deng Lin 1998-12-10 11:00
        addOpItem(OP_CHECK_ACCOUNT);
        addOpItem(OP_ADD_BILLING);
        addOpItem(OP_CAL_TOTAL_ACCOUNT);
        addOpItem(OP_PURGE_USAGE_TIME);
        addOpItem(OP_PURGE_BILLING_RECORD);
        addOpItem(OP_PURGE_INVOICE_TRACK);
        */
        
        enableStart();
	}

	void bLeft_Clicked(Event event)
	{
        int index = rightList.getSelectedIndex();
        if(index >= 0){
            rightList.delItem(index);
	        enableStart();
	        if(index >= rightList.countItems()){
	            rightList.select(rightList.countItems()-1);
	        }
	        else{
	            rightList.select(index);
	        }
	    }
	}

	void bRight_Clicked(Event event)
	{
	    String sel = leftList.getSelectedItem();
	    if(sel != null){
	        addOpItem(sel);
	        enableStart();
	    }
	}

	void rightList_DblClicked(Event event)
	{
		bLeft_Clicked(event); // delete from Operation List(right)
	}

	void leftList_DblClicked(Event event)
	{
		bRight_Clicked(event); // insert into Operation List(right)
	}

	void bCancel_Clicked(Event event)
	{
        if(bCancel) return;
        bCancel = true;

        try{
            if(threadOp != null){
                if(b_pause.getLabel().equals("继续")){
                    threadOp.resume();
                }

                if(opSafe != null){
     	            b_pause.enable(false);
	                b_cancel.enable(false);
                    ECS.ecs.setCursor(Frame.WAIT_CURSOR);
                    if(opSafe!=null){
                        opSafe.requestCancel();
                    }
                    while(opSafe != null){
                        try{
                            Thread.sleep(10);
                        }
                        catch(InterruptedException e){
                        }
                        //Thread.yield();
                    }

                    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
                }

                threadOp.stop();
                threadOp = null;
            }
        }
        catch(ThreadDeath e){
            threadOp = null;
        }

        progress.setValue(0);
        enable_all(true);
        if(b_pause.getLabel().equals("继续")){
            b_pause.setLabel("暂停");
        }

        bCancel = false;
    }

	void bPause_Clicked(Event event)
	{
	    if(b_pause.getLabel().equals("暂停")){
	        b_pause.setLabel("继续");
	        if(threadOp != null) threadOp.suspend();
	    }
	    else{
	        b_pause.setLabel("暂停");
	        if(threadOp != null) threadOp.resume();
	    }
	}

	void bStart_Clicked(Event event)
	{
        enable_all(false);
        int index = rightList.getSelectedIndex();
        if(index >= 0) rightList.deselect(index);

        if(threadOp == null){
            threadOp = new Thread(this);
            threadOp.start();
        }
	}

    public synchronized void run()
    {
        int count = rightList.countItems();
        String op;
        for(int i = 0 ; !bCancel && i < count ; i++){
            rightList.select(i);
            op = rightList.getItem(i);

            //try{
                //( Added by Deng Lin 1998-12-10 10:00
                if(op.equals(OP_OVERDUE_INTEREST)){
                    opSafe = (BssOpSafe)new OverdueInterest(this);
                    opSafe.run();
                }
                //)
                
                /* Deleted by Deng Lin 1998-07-24 14:00
                if(op.equals(OP_INPUT_USAGE_TIME)){
                    opSafe = (BssOpSafe)new ImportUsages(this);
                    opSafe.run();
                }
                else if(op.equals(OP_INPUT_TRANSACTION)){
                    opSafe = (BssOpSafe)new Transactions(this);
                    opSafe.run();
                }
                */
                //( Added by Deng Lin 1998-07-24 14:00
                if(op.equals(OP_FEE_INFO)){
                    opSafe = (BssOpSafe)new ImportUsages(this);
                    opSafe.run();
                }
                //)
                
                else if(op.equals(OP_CHECK_ACCOUNT)){
                    opSafe = (BssOpSafe)new CheckOverdue(this);
                    opSafe.run();
                }
                else if(op.equals(OP_ADD_BILLING)){
                    opSafe = (BssOpSafe)new ApplyRecurrentCharges(this);
                    opSafe.run();
                }
                 //(Deleted by cqwu 98-05-21 10:00
                /*
                else if(op.equals(OP_CAL_TOTAL_ACCOUNT)){
                    opSafe = (BssOpSafe)new Consolidation(this);
                    opSafe.run();
                }
                */
                //)
                //(Added by cqwu 98-05-13 14:00
                else if(op.equals(OP_CAL_TOTAL_ACCOUNT)){
                    if(checkbox1.getState()&&(!textField1.getText().equals("")))
                      /* Deleted by Deng Lin 1998-07-21 9:00
                      opSafe = (BssOpSafe)new Consolidation(this,textField1.getText().trim());
                      */
                      //( Added by Deng Lin 1998-07-21 9:00
                      opSafe = (BssOpSafe)new Consolidation(this,textField1.getText().trim()+FUMs.SUFFIX);
                      //)
                    else opSafe = (BssOpSafe)new Consolidation(this);
                    opSafe.run();
                }
                //)
                else if(op.equals(OP_PURGE_USAGE_TIME)){
                    opSafe = (BssOpSafe)new PurgeRecords(this,0);
                    opSafe.run();
                }
                else if(op.equals(OP_PURGE_BILLING_RECORD)){
                    opSafe = (BssOpSafe)new PurgeRecords(this,1);
                    opSafe.run();
                }
                else if(op.equals(OP_PURGE_INVOICE_TRACK)){
                    opSafe = (BssOpSafe)new PurgeRecords(this,2);
                    opSafe.run();
                }
            //}
            //catch(Exception e){
            //    System.out.println(e);
            //}

            opSafe = null;
        }

        bCancel_Clicked(null);
    }

	public BillingSubsystem() {

	    //(added by cqwu 98-05-21 10:00
	    //{{INIT_CONTROLS
		setLayout(null);
		//addNotify();
		resize(591,450);
		setBackground(new Color(12632256));
		textField1 = new java.awt.TextField();
		textField1.setEditable(false);
		textField1.reshape(480,132,90,24);
		textField1.setFont(new Font("Dialog", Font.PLAIN, 12));
		add(textField1);
		label3 = new java.awt.Label(" 编号:");
		label3.reshape(480,96,72,36);
		label3.setFont(new Font("Dialog", Font.BOLD, 14));
		add(label3);
		b_cancel = new java.awt.Button("取消");
		b_cancel.reshape(396,132,58,30);
		b_cancel.setFont(new Font("Dialog", Font.BOLD, 12));
		add(b_cancel);
		progress = new symantec.itools.awt.util.ProgressBar();
		progress.reshape(24,216,552,18);
		progress.setFont(new Font("Dialog", Font.BOLD, 12));
		progress.setForeground(new Color(255));
		progress.setBackground(new Color(16777215));
		add(progress);
		progress.setBorderedColor(new Color(16777215));
		progress.setDrawBoxes(true);
		progress.setBevelStyle(symantec.itools.awt.util.ProgressBar.BEVEL_LOWERED);
		label2 = new java.awt.Label("报告");
		label2.reshape(12,240,69,26);
		label2.setFont(new Font("Dialog", Font.BOLD, 12));
		add(label2);
		label1 = new java.awt.Label("进展");
		label1.reshape(12,192,54,24);
		label1.setFont(new Font("Dialog", Font.BOLD, 12));
		add(label1);
		reportList = new java.awt.List(0,false);
		add(reportList);
		reportList.reshape(24,264,552,102);
		button1 = new java.awt.Button("清除");
		button1.reshape(516,240,60,24);
		add(button1);
		ta_detailrpt = new java.awt.TextArea();
		ta_detailrpt.setEditable(false);
		ta_detailrpt.reshape(24,384,552,52);
		add(ta_detailrpt);
		label3D1 = new symantec.itools.awt.Label3D();
		label3D1.reshape(24,12,556,36);
		label3D1.setFont(new Font("Dialog", Font.BOLD, 18));
		add(label3D1);
		label3D1.setText("周期性操作");
		b_all = new java.awt.Button("一般操作");
		b_all.reshape(24,60,70,24);
		b_all.setFont(new Font("Dialog", Font.BOLD, 12));
		add(b_all);
		b_useageInput = new java.awt.Button("计费输入");
		b_useageInput.reshape(24,108,70,24);
		b_useageInput.setFont(new Font("Dialog", Font.BOLD, 12));
		add(b_useageInput);
		b_timedOperate = new java.awt.Button("定期运算");
		b_timedOperate.reshape(24,132,70,24);
		b_timedOperate.setFont(new Font("Dialog", Font.BOLD, 12));
		add(b_timedOperate);
		b_clearOld = new java.awt.Button("清除旧帐");
		b_clearOld.reshape(24,156,70,24);
		b_clearOld.setFont(new Font("Dialog", Font.BOLD, 12));
		add(b_clearOld);
		leftList = new java.awt.List(0,false);
		add(leftList);
		leftList.reshape(108,60,118,110);
		leftList.setFont(new Font("Dialog", Font.BOLD, 12));
		leftList.setBackground(new Color(16777215));
		b_right = new java.awt.Button(">>");
		b_right.reshape(228,84,35,24);
		add(b_right);
		b_left = new java.awt.Button("<<");
		b_left.reshape(228,120,35,24);
		add(b_left);
		rightList = new java.awt.List(0,false);
		add(rightList);
		rightList.reshape(264,60,118,110);
		rightList.setFont(new Font("Dialog", Font.BOLD, 12));
		rightList.setBackground(new Color(16777215));
		b_start = new java.awt.Button("开始");
		b_start.reshape(396,60,58,30);
		b_start.setFont(new Font("Dialog", Font.BOLD, 12));
		add(b_start);
		b_pause = new java.awt.Button("暂停");
		b_pause.reshape(396,96,58,30);
		b_pause.setFont(new Font("Dialog", Font.BOLD, 12));
		add(b_pause);
		checkbox1 = new java.awt.Checkbox("单独结算");
		checkbox1.reshape(480,72,84,24);
		checkbox1.setFont(new Font("Dialog", Font.PLAIN, 14));
		add(checkbox1);
		rect1 = new symantec.itools.awt.shape.Rect();
		rect1.reshape(468,60,112,100);
		add(rect1);
		rect1.setBevelStyle(symantec.itools.awt.shape.Rect.BEVEL_RAISED);
		b_interest = new java.awt.Button("逾期利息");
		b_interest.reshape(24,84,70,24);
		b_interest.setFont(new Font("Dialog", Font.BOLD, 12));
		add(b_interest);
		label4 = new java.awt.Label("结算客户:");
		label4.reshape(120,184,56,16);
		add(label4);
		Group1 = new CheckboxGroup();
		radioButton1 = new java.awt.Checkbox("全部", Group1, true);
		radioButton1.reshape(196,184,48,12);
		add(radioButton1);
		radioButton2 = new java.awt.Checkbox("舱单", Group1, false);
		radioButton2.reshape(248,184,48,12);
		add(radioButton2);
		radioButton3 = new java.awt.Checkbox("非舱单", Group1, false);
		radioButton3.reshape(300,184,60,12);
		add(radioButton3);
		rect2 = new symantec.itools.awt.shape.Rect();
		rect2.reshape(188,180,180,20);
		add(rect2);
		//}}

		//{{INIT_MENUS
		//}}
		//)

		/*(delete by cqwu 98-05-21 10:00
		//{{INIT_CONTROLS
		setLayout(null);
        //addNotify();
		resize(591,450);
		setBackground(new Color(12632256));
		b_cancel = new java.awt.Button("取消");
		b_cancel.reshape(492,144,58,30);
		b_cancel.setFont(new Font("Dialog", Font.BOLD, 12));
		add(b_cancel);
		progress = new symantec.itools.awt.util.ProgressBar();
		progress.reshape(24,216,525,18);
		progress.setFont(new Font("Dialog", Font.BOLD, 12));
		progress.setForeground(new Color(255));
		progress.setBackground(new Color(16777215));
		add(progress);
		progress.setBorderedColor(new Color(16777215));
		progress.setDrawBoxes(true);
		progress.setBevelStyle(symantec.itools.awt.util.ProgressBar.BEVEL_LOWERED);
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,580,192);
		keyPressManagerPanel1.setFont(new Font("Symbol", Font.BOLD|Font.ITALIC, 12));
		keyPressManagerPanel1.setBackground(new Color(12632256));
		add(keyPressManagerPanel1);
		label3D1 = new symantec.itools.awt.Label3D();
		label3D1.reshape(12,12,556,36);
		label3D1.setFont(new Font("Dialog", Font.BOLD, 18));
		keyPressManagerPanel1.add(label3D1);
		label3D1.setText("周期性操作");
		b_all = new java.awt.Button("所有操作");
		b_all.reshape(24,72,70,30);
		b_all.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_all);
		leftList = new java.awt.List(0,false);
		keyPressManagerPanel1.add(leftList);
		leftList.reshape(180,72,118,84);
		leftList.setFont(new Font("Dialog", Font.BOLD, 12));
		leftList.setBackground(new Color(16777215));
		b_right = new java.awt.Button(">>");
		b_right.reshape(312,84,35,24);
		keyPressManagerPanel1.add(b_right);
		b_start = new java.awt.Button("开始");
		b_start.reshape(492,72,58,30);
		b_start.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_start);
		rightList = new java.awt.List(0,false);
		keyPressManagerPanel1.add(rightList);
		rightList.reshape(360,72,118,84);
		rightList.setFont(new Font("Dialog", Font.BOLD, 12));
		rightList.setBackground(new Color(16777215));
		b_pause = new java.awt.Button("暂停");
		b_pause.reshape(492,108,58,30);
		b_pause.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_pause);
		b_left = new java.awt.Button("<<");
		b_left.reshape(312,132,35,24);
		keyPressManagerPanel1.add(b_left);
		b_useageInput = new java.awt.Button("用量输入");
		b_useageInput.reshape(96,72,70,30);
		b_useageInput.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_useageInput);
		b_timedOperate = new java.awt.Button("定期运算");
		b_timedOperate.reshape(96,108,70,30);
		b_timedOperate.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_timedOperate);
		b_clearOld = new java.awt.Button("清除旧帐");
		b_clearOld.reshape(96,144,70,30);
		b_clearOld.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_clearOld);
		label2 = new java.awt.Label("报告");
		label2.reshape(12,240,69,26);
		label2.setFont(new Font("Dialog", Font.BOLD, 12));
		add(label2);
		label1 = new java.awt.Label("进展");
		label1.reshape(12,192,54,24);
		label1.setFont(new Font("Dialog", Font.BOLD, 12));
		add(label1);
		reportList = new java.awt.List(0,false);
		add(reportList);
		reportList.reshape(24,264,530,110);
		button1 = new java.awt.Button("清除");
		button1.reshape(492,240,60,24);
		add(button1);
        ta_detailrpt = new java.awt.TextArea();
        ta_detailrpt.setEditable(false);
        ta_detailrpt.reshape(24,384,530,52);
        add(ta_detailrpt);
		//}}

		//{{INIT_MENUS
		//}}
		*/
		//)
		//the next line was deleted by cqwu 98-05-21 10:00
		//keyPressManagerPanel1.setTabStop(b_all);

        /* Deleted by Deng Lin 1998-07-24 14:00
        leftList.addItem(OP_INPUT_USAGE_TIME);
        leftList.addItem(OP_INPUT_TRANSACTION);
        */
        //( Added by Deng Lin 1998-07-24 14:00
        leftList.addItem(OP_OVERDUE_INTEREST);
        leftList.addItem(OP_FEE_INFO);
        //)

        leftList.addItem(OP_CHECK_ACCOUNT);
        leftList.addItem(OP_ADD_BILLING);
        leftList.addItem(OP_CAL_TOTAL_ACCOUNT);
        leftList.addItem(OP_PURGE_USAGE_TIME);
        leftList.addItem(OP_PURGE_BILLING_RECORD);
        leftList.addItem(OP_PURGE_INVOICE_TRACK);

        enable_all(true);
        b_start.enable(false);
	}

    public synchronized void show() {
    	super.show();
		//(Modified by Deng Lin 98-12-10 10:00
		leftList.reshape(108,60,118,110);
		rightList.reshape(264,60,118,110);
		reportList.reshape(24,264,552,86);
		ta_detailrpt.reshape(24,384,552,52);
		//rightList.reshape(348,60,108,130);
		//leftList.reshape(180,60,108,130);
		//reportList.reshape(24,264,530,110);
        //ta_detailrpt.reshape(24,384,530,52);
        //)
    }

	public boolean handleEvent(Event event) {
    	if (event.id == Event.WINDOW_DESTROY) {
            hide();         // hide the Frame
            return true;
    	}
		if (event.target == b_start && event.id == Event.ACTION_EVENT) {
			bStart_Clicked(event);
			return true;
		}
		if (event.target == b_pause && event.id == Event.ACTION_EVENT) {
			bPause_Clicked(event);
			return true;
		}
		if (event.target == b_cancel && event.id == Event.ACTION_EVENT) {
			bCancel_Clicked(event);
			return true;
		}
		if (event.target == b_useageInput && event.id == Event.ACTION_EVENT) {
			bUseageInput_Clicked(event);
			return true;
		}
		if (event.target == b_timedOperate && event.id == Event.ACTION_EVENT) {
			bTimedOperate_Clicked(event);
			return true;
		}
		if (event.target == b_clearOld && event.id == Event.ACTION_EVENT) {
			bClearOld_Clicked(event);
			return true;
		}
		if (event.target == b_right && event.id == Event.ACTION_EVENT) {
			bRight_Clicked(event);
			return true;
		}
		if (event.target == b_left && event.id == Event.ACTION_EVENT) {
			bLeft_Clicked(event);
			return true;
		}
		if (event.target == b_all && event.id == Event.ACTION_EVENT) {
			bAll_Clicked(event);
			return true;
		}
		if (event.target == leftList && event.id == Event.ACTION_EVENT) {
			leftList_DblClicked(event);
			return true;
		}
		if (event.target == rightList && event.id == Event.ACTION_EVENT) {
			rightList_DblClicked(event);
			return true;
		}
		if (event.target == button1 && event.id == Event.ACTION_EVENT) {
			button1_Clicked(event);
			return true;
		}
        if (event.target == reportList && event.id == Event.LIST_SELECT) {
            reportList_ListSelect(event);
            return true;
        }
        //(added by cqwu 98-05-21 10:00
         if (event.target == checkbox1 && event.id == Event.ACTION_EVENT) {
             if(checkbox1.getState()) textField1.setEditable(true);
             else textField1.setEditable(false);
             return true;
        }
        //)
		if (event.target == b_interest && event.id == Event.ACTION_EVENT) {
			bInterest_Clicked(event);
			return true;
		}
		return super.handleEvent(event);
	}

    /*
	//{{DECLARE_CONTROLS
	java.awt.Button b_cancel;
	symantec.itools.awt.util.ProgressBar progress;
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	symantec.itools.awt.Label3D label3D1;
	java.awt.Button b_all;
	java.awt.List leftList;
	java.awt.Button b_right;
	java.awt.Button b_start;
	java.awt.List rightList;
	java.awt.Button b_pause;
	java.awt.Button b_left;
	java.awt.Button b_useageInput;
	java.awt.Button b_timedOperate;
	java.awt.Button b_clearOld;
	java.awt.Label label2;
	java.awt.Label label1;
	java.awt.List reportList;
	java.awt.Button button1;
    java.awt.TextArea ta_detailrpt;
	//}}

	//{{DECLARE_MENUS
	//}}
	*/
	//(added by cqwu 98-05-21 10:00
	//{{DECLARE_CONTROLS
	java.awt.TextField textField1;
	java.awt.Label label3;
	java.awt.Button b_cancel;
	symantec.itools.awt.util.ProgressBar progress;
	java.awt.Label label2;
	java.awt.Label label1;
	java.awt.List reportList;
	java.awt.Button button1;
	java.awt.TextArea ta_detailrpt;
	symantec.itools.awt.Label3D label3D1;
	java.awt.Button b_all;
	java.awt.Button b_useageInput;
	java.awt.Button b_timedOperate;
	java.awt.Button b_clearOld;
	java.awt.List leftList;
	java.awt.Button b_right;
	java.awt.Button b_left;
	java.awt.List rightList;
	java.awt.Button b_start;
	java.awt.Button b_pause;
	java.awt.Checkbox checkbox1;
	symantec.itools.awt.shape.Rect rect1;
	java.awt.Button b_interest;
	java.awt.Label label4;
	java.awt.Checkbox radioButton1;
	CheckboxGroup Group1;
	java.awt.Checkbox radioButton2;
	java.awt.Checkbox radioButton3;
	symantec.itools.awt.shape.Rect rect2;
	//}}

	//{{DECLARE_MENUS
	//}}
	//)
}
