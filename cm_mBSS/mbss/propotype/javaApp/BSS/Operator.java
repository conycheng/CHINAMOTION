/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;
import java.util.Date;
public class Operator extends Panel {
	void bLast_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
        //operator_id.disable();    	    
	    try{
	        while(informix_opr.next()){
	            ;
	        }
	        cursor=informix_opr.getCurrentRecordNumber();
	    }catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	    setData();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void bRetrieve_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
        enableButton();
        isnew=false;
		//{{CONNECTION
		// Disable the Panel
		try{
    		informix_opr.restartMultiView();
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
		bFirst_Clicked(null);
		setData();
//        new ErrorMessageBox(ECS.ecs,"成功重取").show();
		
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
		
		//}}
	}

	void bCancel_Clicked(Event event) {
		//ECS.ecs.setCursor(Frame.WAIT_CURSOR);
	    bRetrieve_Clicked(event);
	    /*if(isnew){
	        isnew=false;
	        b_add.enable(true);
	        try{
	            informix_opr.undoRecord();
	            informix_opr.goTo(cursor);
	        }catch(symjava.sql.SQLException e){
                new ErrorMessageBox(ECS.ecs,e.getMessage()).show();
	        
	        }
	        setData();
	    }
        */
		//ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void bPrev_Clicked(Event event) {
	    
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
        //operator_id.disable();    	    
	    try{
	        informix_opr.prev();
	        cursor=informix_opr.getCurrentRecordNumber();
	    }catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	    setData();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void bFind_Clicked(Event event) {
	    String id=operator_id.getText();
	    if(id!=null){
	        id=id.trim();
	    }
	    if(id.equals("")){
	        id=null;
	    }
	    if(id==null){
            new ErrorMessageBox(ECS.ecs,"错误: 操作员ID不能为空.").show();
	        return;
	    }
	    try{
    	    if(informix_opr.first()){
    	        boolean find=false;
    	        do{
    	            if(id.equals(informix_opr.getString("operator_id").trim())){
    	                find=true;
    	            }
    	        }while(!find&&informix_opr.next());
    	        if(find){
                    cursor=informix_opr.getCurrentRecordNumber();
                    setData();
                }
                else{
                    new ErrorMessageBox(ECS.ecs,"注意: 找不到操作员记录.").show();
                }
            }
            else{
	            operator_id.setText("");
        	    operator_pwd.setText("");
        	    operator_name.setText("");
        	    last_login.setText("");
        	    last_logoff.setText("");
        	    email_addr.setText("");
                
                new ErrorMessageBox(ECS.ecs,"注意: 找不到操作员记录.").show();
                
            }
                
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }

	        
	    
	}

    void bFirst_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
        //operator_id.disable();    	    
        try{
            informix_opr.first();
            cursor=informix_opr.getCurrentRecordNumber();
        }catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
        setData();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
    }
    void bNext_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
        //operator_id.disable();    	    
        try{
            informix_opr.next();
            cursor=informix_opr.getCurrentRecordNumber();
        }catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
        setData();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
    }
   	void bDelete_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
   	    String id=operator_id.getText();
   	    if(id!=null){
   	        id=id.trim();
   	    }
   	    else{
   	        id="";
   	    }
   	    if(id.equals("")){
   	        return;
   	    }
   	    
   	    try{
   	        rq.setSQL("DELETE FROM tblOperator WHERE operator_id LIKE \""+id+"\"");
   	        rq.executeRequest();
            bRetrieve_Clicked(event);
            //cursor=informix_opr.getCurrentRecordNumber();
   	    }catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
   	    }
   	    //setData();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void bSave_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
	    String id,pwd,name,email,level;
	    id=operator_id.getText();
	    if(id!=null){
	        id=id.trim();
	    }
	    else{
	        id="";
	    }
	    if(id.equals("")){
	        new ErrorMessageBox(ECS.ecs,"错误: 操作员ID不能为空").show();
		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	        return;
	    }
	    name=operator_name.getText().trim();
	    if(name!=null){
	        name=name.trim();
	    }
	    else{
	        name="";
	    }
	    if(name.equals("")){
	        new ErrorMessageBox(ECS.ecs,"错误: 操作员姓名不能为空.").show();
		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	        return;
	    }
	    pwd=operator_pwd.getText();
	    if(pwd!=null){
	        pwd=pwd.trim();
	    }
	    else{
	        pwd="";
	    }
	    if(pwd.equals("")){
	        new ErrorMessageBox(ECS.ecs,"错误: 操作员口令不能为空.").show();
		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	        return;
	    }
	    email=email_addr.getText();
	    if(email!=null){
	        email=email.trim();
	    }
	    else{
	        email="";
	    }
	    level=ch_level.getSelectedItem();
	    if(level!=null){
	        level=level.trim();
	    }
	    else{
	        level="";
	    }
	    if(level.equals("")){
	        new ErrorMessageBox(ECS.ecs,"错误: 操作员身份不能为空.").show();
		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	        return;
	    }
	    try{
	        if(isnew){
	            if(!informix_opr.getNewRecord()){
	                new ErrorMessageBox(ECS.ecs,"错误: 加新操作员时发生错误.").show();
		            ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
        	        return;
	            }
	            
	        
	            cursor=informix_opr.getCurrentRecordNumber();
    	        informix_opr.setString("operator_id",id);
    	        informix_opr.setString("operator_pwd",pwd);
    	        informix_opr.setString("operator_name",name);
    	        informix_opr.setString("email_addr",email);
    	        informix_opr.setString("level",level);
    	        informix_opr.saveMultiView();
    	        informix_opr.goTo(cursor);
	        
	        }
	        else
	        {
    	        String sql;
    	        if(email.equals("")){
    	            sql="UPDATE tblOperator SET (operator_pwd,operator_name,level) = (\"";
    	            sql+=pwd+"\",\""+name+"\",\""+level+"\") WHERE operator_id LIKE \""+id+"\"";
    	        }
    	        else{
    	            sql="UPDATE tblOperator SET (operator_pwd,operator_name,level,email_addr)=(\"";
    	            sql+=pwd+"\",\""+name+"\",\""+level+"\",\""+email+"\") WHERE operator_id LIKE \""+id+"\"";
    	        }
//    	        System.out.println(sql);
    	        rq.setSQL(sql);
    	        rq.executeRequest();
    	        informix_opr.restartMultiView();
    	        informix_opr.goTo(cursor);
    	    }
	    }catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
            return;
	    }
	    isnew=false;
        enableButton();    		
        //operator_id.disable();    	    
	    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
        new ErrorMessageBox(ECS.ecs,"操作员记录成功录入.").show();
	}

	void bAdd_Clicked(Event event) {
        //operator_id.enable();    	    
	    disableButton();
	    operator_id.setText("");
	    operator_pwd.setText("");
	    operator_name.setText("");
	    last_login.setText("");
	    last_logoff.setText("");
	    email_addr.setText("");
	    isnew=true;
	    b_add.enable(false);
	    operator_id.requestFocus();
		// to do: place event handler code here.
	}


	public Operator() {
	    ECS.ecs.add(this);
	    String sqls;
	    if(Password.level.equals("admn")){
	        sqls="select * from informix.tbloperator";
	    }
	    else{
	        sqls="select * from informix.tbloperator where level not like \"admn\"";
	    }
	    try{
            rq=new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
            rq.setSQL(sqls);
            rq.setOptimisticConcurrency("All");
            rq.setInitialRecordPosition("First");
            try {if (informix_opr!=null) informix_opr.closeMultiView();} catch (symjava.sql.SQLException e) {}
            informix_opr=new symantec.itools.db.pro.RelationView(rq);
            informix_opr.setName("informix_opr");

        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
		//{{INIT_CONTROLS
		setLayout(new CardLayout(0,0));
//		addNotify();
		resize(570,430);
		setBackground(new Color(12632256));
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,570,430);
		add(keyPressManagerPanel1);
		l_oprid = new java.awt.Label("操作员ID：",Label.RIGHT);
		l_oprid.reshape(24,120,108,24);
		l_oprid.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(l_oprid);
		operator_id = new symantec.itools.db.awt.TextField();
		operator_id.reshape(132,120,120,20);
		operator_id.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(operator_id);
		b_find = new java.awt.Button("寻找");
		b_find.reshape(264,120,72,24);
		b_find.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_find);
		l_oprname = new java.awt.Label("操作员姓名：",Label.RIGHT);
		l_oprname.reshape(12,168,120,28);
		l_oprname.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(l_oprname);
		operator_name = new symantec.itools.db.awt.TextField();
		operator_name.reshape(132,168,300,20);
		operator_name.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(operator_name);
		l_oprpwd = new java.awt.Label("操作员口令：",Label.RIGHT);
		l_oprpwd.reshape(12,216,118,30);
		l_oprpwd.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(l_oprpwd);
		operator_pwd = new symantec.itools.db.awt.TextField();
		operator_pwd.reshape(132,216,120,20);
		operator_pwd.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(operator_pwd);
		l_level = new java.awt.Label("身份：",Label.RIGHT);
		l_level.reshape(252,216,68,24);
		l_level.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(l_level);
		ch_level = new java.awt.Choice();
		ch_level.addItem("optr");
		ch_level.addItem("agnt");
		ch_level.addItem("supr");
		try {
			ch_level.select(0);
		} catch (IllegalArgumentException e) {
		}
		keyPressManagerPanel1.add(ch_level);
		ch_level.reshape(324,216,108,21);
		ch_level.setFont(new Font("Dialog", Font.BOLD, 12));
		l_email = new java.awt.Label("Email地址：",Label.RIGHT);
		l_email.reshape(24,264,106,30);
		l_email.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(l_email);
		email_addr = new symantec.itools.db.awt.TextField();
		email_addr.reshape(132,264,300,20);
		email_addr.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(email_addr);
		l_login = new java.awt.Label("最后登录时间：",Label.RIGHT);
		l_login.reshape(0,312,132,24);
		l_login.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(l_login);
		last_login = new symantec.itools.db.awt.TextField();
		last_login.reshape(132,312,144,20);
		last_login.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(last_login);
		l_logoff = new java.awt.Label("最后退出时间：",Label.RIGHT);
		l_logoff.reshape(276,312,120,24);
		l_logoff.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(l_logoff);
		last_logoff = new symantec.itools.db.awt.TextField();
		last_logoff.reshape(396,312,144,20);
		last_logoff.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(last_logoff);
		b_add = new java.awt.Button("增添记录");
		b_add.reshape(24,384,70,24);
		b_add.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_add);
		b_save = new java.awt.Button("存储");
		b_save.reshape(108,384,70,24);
		b_save.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_save);
		b_first = new java.awt.Button("首条记录");
		b_first.reshape(204,384,70,24);
		b_first.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_first);
		b_prev = new java.awt.Button("上条记录");
		b_prev.reshape(300,384,70,24);
		b_prev.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_prev);
		b_next = new java.awt.Button("下条记录");
		b_next.reshape(384,384,70,24);
		b_next.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_next);
		b_last = new java.awt.Button("最后一条");
		b_last.reshape(480,384,70,23);
		keyPressManagerPanel1.add(b_last);
		b_delete = new java.awt.Button("删除");
		b_delete.reshape(456,108,72,24);
		b_delete.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_delete);
		b_cancel = new java.awt.Button("取消");
		b_cancel.reshape(456,144,72,24);
		b_cancel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_cancel);
		b_retrieve = new java.awt.Button("重取数据");
		b_retrieve.reshape(456,216,72,24);
		keyPressManagerPanel1.add(b_retrieve);
		label3D1 = new symantec.itools.awt.Label3D();
		label3D1.reshape(24,36,528,44);
		label3D1.setFont(new Font("Dialog", Font.BOLD, 24));
		keyPressManagerPanel1.add(label3D1);
		label3D1.setText("员工资料维护表");
		//}}
		if(Password.level.equals("admn")){
    		ch_level.addItem("admn");
        }
		last_login.setEditable(false);
		last_logoff.setEditable(false);
		try{
		    if(informix_opr.first()){
    		    setData();
    		}
        }catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
        isnew=false;
        ECS.ecs.remove(this);
		//{{INIT_MENUS
		//}}
	}
	void setData(){
	    String str="";
	    try{
	        //if(informix_opr.next()){
	            str=informix_opr.getString("operator_id");
	            if(str!=null){
	                str=str.trim();
	            }
	            else{
	                str="";
	            }
	            operator_id.setText(str);
	            str=informix_opr.getString("operator_name");
	            if(str!=null){
	                str=str.trim();
	            }
	            else{
	                str="";
	            }
	            operator_name.setText(str);
	            str=informix_opr.getString("operator_pwd");
	            if(str!=null){
	                str=str.trim();
	            }
	            else{
	                str="";
	            }
	            operator_pwd.setText(str);
	            Date ts;
	            ts=informix_opr.getTimestamp("last_login");
	            if(ts==null){
	                last_login.setText("");
	            }
	            else{
	                last_login.setText(ts.toString());
	            }
	            ts=informix_opr.getTimestamp("last_logoff");
	            if(ts==null){
	                last_logoff.setText("");
	            }
	            else
	            {
	                last_logoff.setText(ts.toString());
	            }
	            if(informix_opr.getString("email_addr")==null){
	                email_addr.setText("");
	            }
	            else{
    	            email_addr.setText(informix_opr.getString("email_addr").trim());
    	        }
    	        str=informix_opr.getString("level");
	            if(str!=null){
	                str=str.trim();
//	                System.out.println(","+str+",");
     	            ch_level.select(str);
     	        }
     	        else{
     	            ch_level.select(-1);
     	        }
	        //}
	    }catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	    operator_id.requestFocus();
	}

	void init(String opr_id){
	    try{
	        if(informix_opr.first()){
	            do{
    	            if(opr_id.equals(informix_opr.getString("operator_id").trim())){
    	                cursor=informix_opr.getCurrentRecordNumber();
    	                setData();
	                    return;
	                }

	            }while(informix_opr.next());
	        }
	    }
	    catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	}

    public synchronized void show() {
    	super.show();
		ch_level.reshape(324,216,108,21);
    }

	public boolean handleEvent(Event event) {
    	if (event.id == Event.WINDOW_DESTROY) {
            hide();         // hide the Frame
            return true;
    	}
		if (event.target == b_add && event.id == Event.ACTION_EVENT) {
			bAdd_Clicked(event);
			return true;
		}
		if (event.target == b_save && event.id == Event.ACTION_EVENT) {
			bSave_Clicked(event);
			return true;
		}
		if (event.target == b_delete && event.id == Event.ACTION_EVENT) {
			bDelete_Clicked(event);
			return true;
		}
		if (event.target == b_next && event.id == Event.ACTION_EVENT) {
		    bNext_Clicked(event);
		    return true;
		}
		if (event.target == b_first && event.id == Event.ACTION_EVENT) {
			bFirst_Clicked(event);
			return true;
		}
		if (event.target == b_find && event.id == Event.ACTION_EVENT) {
			bFind_Clicked(event);
			return true;
		}
		if (event.target == b_prev && event.id == Event.ACTION_EVENT) {
			bPrev_Clicked(event);
			return true;
		}
		if (event.target == b_cancel && event.id == Event.ACTION_EVENT) {
			bCancel_Clicked(event);
			return true;
		}
		if (event.target == b_retrieve && event.id == Event.ACTION_EVENT) {
			bRetrieve_Clicked(event);
			return true;
		}
		if (event.target == operator_id && event.id == Event.KEY_PRESS) {
			Password.charTxtProc(event);
			return false;
		}
		if (event.target == operator_name && event.id == Event.KEY_PRESS) {
			Password.charTxtProc(event);
			return false;
		}
		if (event.target == operator_pwd && event.id == Event.KEY_PRESS) {
			Password.charTxtProc(event);
			return false;
		}
		if (event.target == email_addr && event.id == Event.KEY_PRESS) {
			Password.charTxtProc(event);
			return false;
		}
		if (event.target == b_last && event.id == Event.ACTION_EVENT) {
			bLast_Clicked(event);
			return true;
		}
		return super.handleEvent(event);
	}
    void disableButton(){
        b_add.disable();
        b_first.disable();
        b_prev.disable();
        b_next.disable();
        b_last.disable();
        b_find.disable();
        b_delete.disable();
    }
    void enableButton(){
        b_add.enable();
        b_first.enable();
        b_prev.enable();
        b_next.enable();
        b_last.enable();
        b_find.enable();
        b_delete.enable();
    }
        
	//{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.Label l_oprid;
	symantec.itools.db.awt.TextField operator_id;
	java.awt.Button b_find;
	java.awt.Label l_oprname;
	symantec.itools.db.awt.TextField operator_name;
	java.awt.Label l_oprpwd;
	symantec.itools.db.awt.TextField operator_pwd;
	java.awt.Label l_level;
	java.awt.Choice ch_level;
	java.awt.Label l_email;
	symantec.itools.db.awt.TextField email_addr;
	java.awt.Label l_login;
	symantec.itools.db.awt.TextField last_login;
	java.awt.Label l_logoff;
	symantec.itools.db.awt.TextField last_logoff;
	java.awt.Button b_add;
	java.awt.Button b_save;
	java.awt.Button b_first;
	java.awt.Button b_prev;
	java.awt.Button b_next;
	java.awt.Button b_last;
	java.awt.Button b_delete;
	java.awt.Button b_cancel;
	java.awt.Button b_retrieve;
	symantec.itools.awt.Label3D label3D1;
	//}}
   symantec.itools.db.pro.Request rq;
    symantec.itools.db.pro.RelationView informix_opr = null;
    boolean isnew=false;
    int cursor;
	//{{DECLARE_MENUS
	//}}
}
