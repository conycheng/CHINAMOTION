/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;
import java.util.Date;
import symantec.itools.db.pro.*;
import symjava.sql.*;

public class Suspend extends Panel
{
	void bSuspend_Clicked(Event event) {
		// to do: place event handler code here.
		String s_sql;
		String acc_code=null, mod_opr=null, mod_time=null, mod_reason=null;
		
		acc_code = account_code.getText().trim();
		mod_opr = Password.opr_name;
		Date d = new Date();
    	mod_time = (d.getYear()+1900)+"-"+
    		      (d.getMonth()+1)+"-"+d.getDate()+" "+
    		       d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+".0";
    	mod_reason = reason.getText().trim();	       
		
		try{
		    //( Insert into table tblSRCustLog
		    s_sql = "Insert into informix.tblSRCustLog(account_code,status_code, mod_opr,mod_time,mod_reason) ";
            s_sql += "values(\""+acc_code+"\",\"s\",\""+mod_opr+"\",\""+mod_time+"\",\"";
            s_sql += mod_reason+"\")";
            System.out.println(s_sql);
            
		    Request rq = new Request(Password.ecs,Password.customer);
		    rq.setSQL(s_sql);
		    rq.setOptimisticConcurrency("All");
		    rq.setInitialRecordPosition("First");
		    rq.executeRequest();
		    //)
		    
		    //( Update table tblCustomers
		    s_sql = "Update informix.tblCustomers set status_code=\"s\" ";
            s_sql += " Where account_code like \""+acc_code+"%\"";
            
		    Request rq1 = new Request(Password.ecs,Password.customer);
		    rq1.setSQL(s_sql);
		    rq1.setOptimisticConcurrency("All");
		    rq1.setInitialRecordPosition("First");
		    rq1.executeRequest();
		    //)
		} catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
            return;
        }
		
		status.setText("暂停");
		b_suspend.disable();
		b_resume.enable();
	}

	void bResume_Clicked(Event event) {
		// to do: place event handler code here.
		String s_sql;
		String acc_code=null, mod_opr=null, mod_time=null, mod_reason=null;
		
		acc_code = account_code.getText().trim();
		mod_opr = Password.opr_name;
		Date d = new Date();
    	mod_time = (d.getYear()+1900)+"-"+
    		      (d.getMonth()+1)+"-"+d.getDate()+" "+
    		       d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+".0";
    	mod_reason = reason.getText().trim();	       
		
		try{
		    //( Insert into table tblSRCustLog
		    s_sql = "Insert into informix.tblSRCustLog(account_code,status_code, mod_opr,mod_time,mod_reason) ";
            s_sql += "values(\""+acc_code+"\",\"a\",\""+mod_opr+"\",\""+mod_time+"\",\"";
            s_sql += mod_reason+"\")";
            System.out.println(s_sql);
            
		    Request rq = new Request(Password.ecs,Password.customer);
		    rq.setSQL(s_sql);
		    rq.setOptimisticConcurrency("All");
		    rq.setInitialRecordPosition("First");
		    rq.executeRequest();
		    //)
		    
		    //( Update table tblCustomers
		    s_sql = "Update informix.tblCustomers set status_code=\"a\" ";
            s_sql += " Where account_code like \""+acc_code+"%\"";
            
		    Request rq1 = new Request(Password.ecs,Password.customer);
		    rq1.setSQL(s_sql);
		    rq1.setOptimisticConcurrency("All");
		    rq1.setInitialRecordPosition("First");
		    rq1.executeRequest();
		    //)
		} catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
            return;
        }
		
		status.setText("正常");
		b_resume.disable();
		b_suspend.enable();
	}

	protected void clearCustomerInfo()
	{
	    account_code.setText("");
	    account_name.setText("");
	    address.setText("");
	    status.setText("");
	    reason.setText("");
	    
        b_resume.disable();
	    b_suspend.disable();
	}

	protected void queryCustomerInfo(String acc_code)
	{
        String status_code;
        
	    clearCustomerInfo();

	    RelationView rv = null;
	    try{
	        String sql = "SELECT account_name, status_code, com_address ";
	        sql += "FROM informix.tblcustomers ";
	        sql += "WHERE account_code = '"+acc_code+"'";
	        rv = FUMs.request(sql);
	        if(rv != null && rv.first()){
	            account_code.setText(acc_code);
	            account_name.setText(FUMs.getString(rv,"account_name"));
	            address.setText(FUMs.getString(rv,"com_address"));
	            status_code=FUMs.getString(rv,"status_code");
	            if( status_code.equals("a") ) {
	                status.setText("正常");
	                b_resume.disable();
	                b_suspend.enable();
	            }
	            else if( status_code.equals("s") ) {
	                status.setText("暂停");
	                b_suspend.disable();
	                b_resume.enable();
	            }
	            else if( status_code.equals("d") ) {
	                status.setText("终止");
	                b_suspend.disable();
	                b_resume.disable();
	            }
	        }
	        else {
              new ErrorMessageBox(ECS.ecs,"寻找不到客户:"+acc_code).show();
              account_code.setText(acc_code);
            }

	        try {if(rv != null) rv.closeMultiView();} catch (SQLException e) {}
	    }
	    catch(SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	    catch(Exception e){
	        new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	}

	void bLocate_Clicked(Event event)
	{
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

        String acc_code = account_code.getText().trim();
        if(!acc_code.equals("")){
            queryCustomerInfo(acc_code);
        }
        else{
            clearCustomerInfo();
        }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}


	void bCancel_Clicked(Event event)
	{
        account_code.setText("");
        clearCustomerInfo();
	}

	public boolean handleEvent(Event event)
	{
		if (event.target == b_locate && event.id == Event.ACTION_EVENT) {
			bLocate_Clicked(event);
			return true;
		}
		if (event.target == account_code && event.id == Event.KEY_PRESS) {
			Password.charTxtProc(event);
			return false;
		}
		if (event.target == b_cancel && event.id == Event.ACTION_EVENT) {
			bCancel_Clicked(event);
			return true;
		}
		if (event.target == b_resume && event.id == Event.ACTION_EVENT) {
			bResume_Clicked(event);
			return true;
		}
		if (event.target == b_suspend && event.id == Event.ACTION_EVENT) {
			bSuspend_Clicked(event);
			return true;
		}
		return super.handleEvent(event);
	}

	//public Suspend(Container p)
	public Suspend()
	{
        //p.add(this);

		//{{INIT_CONTROLS
		setLayout(new CardLayout(0,0));
		//addNotify();
		resize(565,430);
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,565,430);
		keyPressManagerPanel1.setBackground(new Color(12632256));
		add(keyPressManagerPanel1);
		label1 = new java.awt.Label("名称");
		label1.reshape(24,108,40,24);
		keyPressManagerPanel1.add(label1);
		label5 = new java.awt.Label("地址");
		label5.reshape(24,148,42,20);
		keyPressManagerPanel1.add(label5);
		account_name = new java.awt.TextField();
		account_name.reshape(80,108,428,20);
		keyPressManagerPanel1.add(account_name);
		account_code = new java.awt.TextField(10);
		account_code.reshape(80,68,112,20);
		keyPressManagerPanel1.add(account_code);
		address = new symantec.itools.awt.Label3D();
		address.reshape(80,148,432,20);
		keyPressManagerPanel1.add(address);
		address.setAlignStyle(symantec.itools.awt.Label3D.ALIGN_LEFT);
		address.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		address.setText("");
		label2 = new java.awt.Label("编号");
		label2.reshape(24,72,42,20);
		keyPressManagerPanel1.add(label2);
		b_locate = new java.awt.Button("寻找");
		b_locate.reshape(440,68,68,20);
		b_locate.setBackground(new Color(12632256));
		keyPressManagerPanel1.add(b_locate);
		b_cancel = new java.awt.Button("清除画面");
		b_cancel.reshape(164,376,70,25);
		keyPressManagerPanel1.add(b_cancel);
		label3 = new java.awt.Label("客户资料");
		label3.reshape(20,28,52,24);
		keyPressManagerPanel1.add(label3);
		label4 = new java.awt.Label("状态");
		label4.reshape(24,192,40,16);
		keyPressManagerPanel1.add(label4);
		status = new symantec.itools.awt.Label3D();
		status.reshape(80,188,76,24);
		keyPressManagerPanel1.add(status);
		status.setAlignStyle(symantec.itools.awt.Label3D.ALIGN_LEFT);
		status.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		status.setText("");
		rect1 = new symantec.itools.awt.shape.Rect();
		rect1.reshape(12,40,528,188);
		keyPressManagerPanel1.add(rect1);
		rect1.setBevelStyle(symantec.itools.awt.shape.Rect.BEVEL_LOWERED);
		label6 = new java.awt.Label("原因说明");
		label6.reshape(12,244,52,16);
		keyPressManagerPanel1.add(label6);
		b_resume = new java.awt.Button("恢复客户");
		b_resume.reshape(88,376,70,25);
		keyPressManagerPanel1.add(b_resume);
		b_suspend = new java.awt.Button("暂停客户");
		b_suspend.reshape(12,376,70,25);
		keyPressManagerPanel1.add(b_suspend);
		reason = new java.awt.TextArea();
		reason.reshape(12,268,524,80);
		keyPressManagerPanel1.add(reason);
		//}}

		account_code.requestFocus();
		//{{INIT_MENUS
		//}}
	}

    public synchronized void show()
    {
    	super.show();
    }

	//{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.Label label1;
	java.awt.Label label5;
	java.awt.TextField account_name;
	java.awt.TextField account_code;
	symantec.itools.awt.Label3D address;
	java.awt.Label label2;
	java.awt.Button b_locate;
	java.awt.Button b_cancel;
	java.awt.Label label3;
	java.awt.Label label4;
	symantec.itools.awt.Label3D status;
	symantec.itools.awt.shape.Rect rect1;
	java.awt.Label label6;
	java.awt.Button b_resume;
	java.awt.Button b_suspend;
	java.awt.TextArea reason;
	//}}
	//{{DECLARE_MENUS
	//}}
}
