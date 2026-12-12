/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;
import java.util.*;
public class Person extends Panel {
public static String resetuser(String network_id) {
        UserAdmClient uac;
        try {
            uac = new UserAdmClient();
            String pwd = uac.request(Password.opr_name, network_id, "R");
            uac.close();
            return pwd;
        }
        catch (java.io.IOException e) {
            /*  Component th=this;
            while(!(th instanceof Frame)){
                th=th.getParent();
            }
            new ErrorMessageBox((Frame)(th),"错误: " + e.getMessage()).show();            
            */            
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();            
            return null;
        }
    }
    
	void bPwdreset_Clicked(Event event) {
		// to do: place event handler code here.
    	ECS.ecs.setCursor(Frame.WAIT_CURSOR);
    	String pwd;
		if ((pwd = resetuser(duser.network_id))!=null){
		    pwd = pwd.trim();
		    if (!pwd.equals(duser.network_pwd)) {
		        duser.network_pwd = pwd;
                String sql = "UPDATE informix.tblusers SET (network_pwd) = ('" + duser.network_pwd.trim() + "') ";
                sql += "WHERE user_id = " + duser.user_id;
    		    symantec.itools.db.pro.Request informix_rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
                informix_rq.setSQL(sql);
                try {
                    informix_rq.executeRequest();
            	    informix_users.restartMultiView();
            	}
            	catch(symjava.sql.SQLException e){
                    new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
    		    }
    		    setData(duser);
    		}
            Component th=this;
            while (!(th instanceof Frame)){
                th=th.getParent();
            }
		    new ErrorMessageBox((Frame)(th),"成功重设网络用户.").show();
		}
        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void bHelp_Clicked(Event event) {


		//{{CONNECTION
		// Hide the Frame
		//}}
	}

	void bSeek_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

	    String namestr=name.getText().trim();
	    if(namestr!=null&&namestr.length()>0){
	        try{
                String sql;
    		    symantec.itools.db.pro.Request informix_userRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    		    if(isContactor){
                    sql="SELECT a.user_id,a.name,b.account_name FROM informix.tblusers a,informix.tblcustomers b";
                    sql+=" WHERE a.account_code=b.account_code ";
                    sql+=" AND (a.account_code=\""+account_code+"\" OR a.account_code IN ( SELECT account_b FROM tblcustHier ";
                    sql+=" WHERE relationship=\"d\" AND account_a=\""+account_code+"\") OR a.account_code IN ( SELECT account_a ";
                    sql+=" FROM tblcustHier WHERE relationship=\"b\" AND account_b=\""+account_code+"\") OR a.account_code IN (";
                    sql+=" SELECT account_b FROM tblcustHier WHERE relationship=\"d\" AND account_a IN ( SELECT account_a FROM ";
                    sql+=" tblcusthier WHERE relationship=\"b\" AND account_b=\""+account_code+"\")))";
    		    }
    		    else{
        		    sql="SELECT a.user_id,a.name,b.account_name FROM informix.tblusers a,informix.tblcustomers b";
        		    sql+=" WHERE a.account_code=b.account_code ";
        		    sql+=" AND a.account_code =\""+account_code+"\"";
    		           //+dcustomer.account_code+"\"";
    		    }
    		    informix_userRequest.setSQL(sql);
    		    informix_userRequest.setOptimisticConcurrency("All");
    		    informix_userRequest.setInitialRecordPosition("First");
    		    symantec.itools.db.pro.RelationView informix_user = new symantec.itools.db.pro.RelationView(informix_userRequest);
    		    informix_user.setName("informix_user");
    		    if(informix_user.first()){
    		        if(personfind!=null){
    		            personfind.contentList.clear();
    		        }
    		        else{
    		            personfind=new PersonFind(ECS.ecs,this,true);
    		        }
    		        String str; boolean found = false;
    		        do {
    		            if (FUMs.wildSearch(informix_user.getString("name").trim(), namestr)) {
            		        str=informix_user.getString("user_id")+"          ";
            		        str=str.substring(0,8)+",";
    	        	        str+=informix_user.getString("name")+"               ";
    		                str=str.substring(0,25)+",";
    		                str+=informix_user.getString("account_name")+"                    ";
    		                str=str.substring(0,40);
        		            personfind.contentListaddItem(str);
        		            found = true;
//        		        while(informix_user.next()){
//            		        str=informix_user.getString("user_id")+"          ";
//        	    	        str=str.substring(0,8)+",";
//        		            str+=informix_user.getString("name")+"               ";
//        		            str=str.substring(0,25)+",";
//        		            str+=informix_user.getString("account_name")+"                    ";
//            		        str=str.substring(0,40);
//            		        personfind.contentListaddItem(str);
    	    	        }
    	    	    } while (informix_user.next());    
    		        if (found) personfind.show();
    		        else new ErrorMessageBox(ECS.ecs,"错误: 找不到记录.").show();
                }
                else{
                    new ErrorMessageBox(ECS.ecs,"错误: 找不到记录.").show();
                }
                try {if (informix_user!=null) informix_user.closeMultiView();} catch (symjava.sql.SQLException e) {}
	        }
	        catch(symjava.sql.SQLException e){
                new ErrorMessageBox(ECS.ecs, "错误: " + e.getMessage()).show();
	        }
	    }
	    else{
            new ErrorMessageBox(ECS.ecs,"错误: 用户名为空.").show();
	    }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

/*	void bSeek_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

	    String namestr=name.getText().trim();
	    if(namestr!=null&&namestr.length()>0){
	        try{
                String sql;
    		    symantec.itools.db.pro.Request informix_userRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    		    if(isContactor){
                    sql="SELECT a.user_id,a.name,b.account_name FROM informix.tblusers a,informix.tblcustomers b";
                    sql+=" WHERE  a.name like \"%"+namestr+"%\" AND a.account_code=b.account_code ";
                    sql+=" AND (a.account_code=\""+account_code+"\" OR a.account_code IN ( SELECT account_b FROM tblcustHier ";
                    sql+=" WHERE relationship=\"d\" AND account_a=\""+account_code+"\") OR a.account_code IN ( SELECT account_a ";
                    sql+=" FROM tblcustHier WHERE relationship=\"b\" AND account_b=\""+account_code+"\") OR a.account_code IN (";
                    sql+=" SELECT account_b FROM tblcustHier WHERE relationship=\"d\" AND account_a IN ( SELECT account_a FROM ";
                    sql+=" tblcusthier WHERE relationship=\"b\" AND account_b=\""+account_code+"\")))";
    		    }
    		    else{
        		    sql="SELECT a.user_id,a.name,b.account_name FROM informix.tblusers a,informix.tblcustomers b";
        		    sql+=" WHERE a.name like \"%"+namestr+"%\" AND a.account_code=b.account_code ";
        		    sql+=" AND a.account_code =\""+account_code+"\"";
    		           //+dcustomer.account_code+"\"";
    		    }
    		    informix_userRequest.setSQL(sql);
    		    informix_userRequest.setOptimisticConcurrency("All");
    		    informix_userRequest.setInitialRecordPosition("First");
    		    symantec.itools.db.pro.RelationView informix_user = new symantec.itools.db.pro.RelationView(informix_userRequest);
    		    informix_user.setName("informix_user");
    		    if(informix_user.first()){
    		        if(personfind!=null){
    		            personfind.contentList.clear();
    		        }
    		        else{
    		            personfind=new PersonFind(ECS.ecs,this,true);
    		        }
    		        String str;
    		        str=informix_user.getString("user_id")+"          ";
    		        str=str.substring(0,8)+",";
    		        str+=informix_user.getString("name")+"               ";
    		        str=str.substring(0,25)+",";
    		        str+=informix_user.getString("account_name")+"                    ";
    		        str=str.substring(0,40);
    		        personfind.contentListaddItem(str);
    		        while(informix_user.next()){
        		        str=informix_user.getString("user_id")+"          ";
        		        str=str.substring(0,8)+",";
        		        str+=informix_user.getString("name")+"               ";
        		        str=str.substring(0,25)+",";
        		        str+=informix_user.getString("account_name")+"                    ";
        		        str=str.substring(0,40);
        		        personfind.contentListaddItem(str);
    		        }
    		        personfind.show();
                }
                else{
                    new ErrorMessageBox(ECS.ecs,"错误:找不到记录.").show();
                }
                try {if (informix_user!=null) informix_user.closeMultiView();} catch (symjava.sql.SQLException e) {}
	        }
	        catch(symjava.sql.SQLException e){
                new ErrorMessageBox(ECS.ecs,e.getMessage()).show();
	        }
	    }
	    else{
            new ErrorMessageBox(ECS.ecs,"错误:用户名为空.").show();
	    }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}
*/

	void bCancel_Clicked(Event event) {
	    if(parentType==ADD){
            ECS.removecustomerAddPanel();
	    }
	    else if(parentType==EDIT){
            ECS.removecustomerEditPanel();
	    }
	    else if(parentType==DELETE){
	        ECS.removecustomerDeletePanel();
	    }
	    if (isModified && isContactor) parent.doRefresh();
		//{{CONNECTION
		// Hide the Frame
		//}}
	}

	void bSure_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
	    if(isDelete){
	        if (userid==null) {
		        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

	            return;
	        }
	        if (delete(userid,account_code,isContactor)) {
	            if(isContactor){
	                parent.contactorListdeleteItem(userid);
	            }
	            else{
	                parent.networkuserListdeleteItem(userid);
	            }
	            try{
    	            informix_users.restartMultiView();
    	        }
    	        catch(symjava.sql.SQLException e){
                    new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
    	        }
	            bCancel_Clicked(null);
	        }
	    }
	    else
	    {
	        if (getData(duser))
	        {
                if (isNew)
                {
                    insert(duser);
                }
                else
                {
                    // if(isModified){
                    //if(update(duser)){
                    //    setisModified(false);
                    //}
                    update(duser);
                }
                setData(duser);
            }
        }
        setisModified(true);
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

	}



	public Person(symantec.itools.db.pro.RelationView rv) {
        informix_users=rv;
	    duser=new DUsers();
        htCommMode = new Hashtable(12);
        htCommMode.put("m","mail");
        htCommMode.put("e","email");
        htCommMode.put("p","phone1");
        htCommMode.put("q","phone2");
        htCommMode.put("f","fax");
        htCommMode.put("b","beeper");
        htCommMode.put("mail","m");
        htCommMode.put("email","e");
        htCommMode.put("phone1","p");
        htCommMode.put("phone2","q");
        htCommMode.put("fax","f");
        htCommMode.put("beeper","b");
        htSex = new Hashtable(4);
        htSex.put("m","male(男)");
        htSex.put("f","female(女)");
        htSex.put("male(男)","m");
        htSex.put("female(女)","f");

		//{{INIT_CONTROLS
		setLayout(new CardLayout(0,0));
//		addNotify();
		resize(570,430);
		setFont(new Font("Dialog", Font.BOLD, 20));
		setBackground(new Color(12632256));
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,570,430);
		add(keyPressManagerPanel1);
		nameLabel = new java.awt.Label("名字:",Label.RIGHT);
		nameLabel.reshape(12,72,48,20);
		nameLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(nameLabel);
		sexLabel = new java.awt.Label("性别:",Label.RIGHT);
		sexLabel.reshape(336,72,60,24);
		sexLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(sexLabel);
		addressLabel = new java.awt.Label("地址:",Label.RIGHT);
		addressLabel.reshape(12,120,48,20);
		addressLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(addressLabel);
		cityLabel = new java.awt.Label("城市:",Label.RIGHT);
		cityLabel.reshape(0,180,60,20);
		cityLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(cityLabel);
		postal_codeLabel = new java.awt.Label("邮政编码:",Label.RIGHT);
		postal_codeLabel.reshape(276,204,84,20);
		postal_codeLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(postal_codeLabel);
		emailLabel = new java.awt.Label("电邮:",Label.RIGHT);
		emailLabel.reshape(12,276,48,20);
		emailLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(emailLabel);
		phone1Label = new java.awt.Label("电话一:",Label.RIGHT);
		phone1Label.reshape(0,228,60,20);
		phone1Label.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(phone1Label);
		faxLabel = new java.awt.Label("传真机:",Label.RIGHT);
		faxLabel.reshape(288,228,72,20);
		faxLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(faxLabel);
		beeperLabel = new java.awt.Label("寻呼机:",Label.RIGHT);
		beeperLabel.reshape(288,252,72,20);
		beeperLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(beeperLabel);
		comm_modeLabel = new java.awt.Label("联络方式:",Label.RIGHT);
		comm_modeLabel.reshape(276,276,84,20);
		comm_modeLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(comm_modeLabel);
		notesLabel = new java.awt.Label("备忘:",Label.RIGHT);
		notesLabel.reshape(12,300,48,20);
		notesLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(notesLabel);
		name = new java.awt.TextField(30);
		name.reshape(72,72,156,20);
		name.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(name);
		b_seek = new java.awt.Button("寻找");
		b_seek.reshape(228,72,80,24);
		b_seek.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_seek);
		sex = new java.awt.Choice();
		sex.addItem("male(男)");
		sex.addItem("female(女)");
		try {
			sex.select(0);
		} catch (IllegalArgumentException e) {
		}
		keyPressManagerPanel1.add(sex);
		sex.reshape(408,72,132,21);
		sex.setFont(new Font("Dialog", Font.BOLD, 12));
		title = new java.awt.TextField(20);
		title.reshape(72,96,156,20);
		title.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(title);
		address = new java.awt.TextArea();
		address.reshape(72,120,468,55);
		address.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(address);
		city = new java.awt.TextField(10);
		city.reshape(72,180,168,20);
		city.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(city);
		province = new java.awt.TextField(20);
		province.reshape(372,180,168,20);
		province.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(province);
		country = new java.awt.TextField(10);
		country.reshape(72,204,168,20);
		country.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(country);
		postal_code = new java.awt.TextField(10);
		postal_code.reshape(372,204,168,20);
		postal_code.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(postal_code);
		phone1 = new java.awt.TextField(15);
		phone1.reshape(72,228,168,20);
		phone1.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(phone1);
		fax = new java.awt.TextField(15);
		fax.reshape(372,228,168,20);
		fax.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(fax);
		phone2 = new java.awt.TextField(15);
		phone2.reshape(72,252,168,20);
		phone2.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(phone2);
		beeper = new java.awt.TextField(15);
		beeper.reshape(372,252,168,20);
		beeper.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(beeper);
		email = new java.awt.TextField(40);
		email.reshape(72,276,168,20);
		email.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(email);
		comm_mode = new java.awt.Choice();
		comm_mode.addItem("phone1");
		comm_mode.addItem("phone2");
		comm_mode.addItem("email");
		comm_mode.addItem("fax");
		comm_mode.addItem("mail");
		comm_mode.addItem("beeper");
		keyPressManagerPanel1.add(comm_mode);
		comm_mode.reshape(372,276,168,21);
		comm_mode.setFont(new Font("Dialog", Font.BOLD, 12));
		network_id = new java.awt.TextField(9);
		network_id.reshape(372,300,72,20);
		network_id.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(network_id);
		nw_pwd = new java.awt.TextField();
		nw_pwd.setEditable(false);
		nw_pwd.reshape(444,300,72,20);
		nw_pwd.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(nw_pwd);
		b_pwdreset = new java.awt.Button("重设");
		b_pwdreset.reshape(516,300,36,20);
		b_pwdreset.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_pwdreset);
		b_pwdreset.disable();
		notes = new java.awt.TextArea();
		notes.reshape(24,324,516,60);
		notes.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(notes);
		b_sure = new java.awt.Button("确定");
		b_sure.reshape(36,396,80,24);
		b_sure.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_sure);
		b_cancel = new java.awt.Button("返回");
		b_cancel.reshape(144,396,80,24);
		b_cancel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_cancel);
		b_help = new java.awt.Button("帮助");
		b_help.reshape(468,396,80,24);
		b_help.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(b_help);
		network_idLabel = new java.awt.Label("网络户名:",Label.RIGHT);
		network_idLabel.reshape(276,300,84,20);
		network_idLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(network_idLabel);
		titleLabel = new java.awt.Label("头衔:",Label.RIGHT);
		titleLabel.reshape(12,96,48,24);
		titleLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(titleLabel);
		phone2Label = new java.awt.Label("电话二:",Label.RIGHT);
		phone2Label.reshape(0,252,60,20);
		phone2Label.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(phone2Label);
		borderPanel1 = new symantec.itools.awt.BorderPanel();
		borderPanel1.setLayout(new CardLayout(0,0));
		borderPanel1.reshape(24,12,519,49);
		keyPressManagerPanel1.add(borderPanel1);
		borderPanel1.setPaddingTop(2);
		borderPanel1.setPaddingBottom(2);
		borderPanel1.setPaddingLeft(2);
		borderPanel1.setPaddingRight(2);
		borderPanel1.setIPadTop(1);
		borderPanel1.setIPadBottom(1);
		borderPanel1.setIPadSides(1);
		borderPanel1.setBevelStyle(symantec.itools.awt.BorderPanel.BEVEL_RAISED);
		topLabel = new java.awt.Label("text",Label.CENTER);
		topLabel.reshape(0,0,512,42);
		topLabel.setFont(new Font("Dialog", Font.BOLD, 24));
		borderPanel1.add(topLabel);
		label1 = new java.awt.Label("省市:",Label.RIGHT);
		label1.reshape(300,180,55,20);
		label1.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(label1);
		countryLabel = new java.awt.Label("国家:",Label.RIGHT);
		countryLabel.reshape(12,204,48,20);
		countryLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(countryLabel);
		//}}
        name.requestFocus();
		//{{INIT_MENUS
		//}}
    }
    public synchronized void show() {
    	super.show();
		sex.reshape(408,72,132,21);
		comm_mode.reshape(372,276,168,21);
        name.requestFocus();
    }

	public boolean handleEvent(Event event) {
		if (event.target == b_sure && event.id == Event.ACTION_EVENT) {
			bSure_Clicked(event);
			return true;
		}
		if (event.target == b_cancel && event.id == Event.ACTION_EVENT) {
			bCancel_Clicked(event);
			return true;
		}
		if(event.target==address&&event.id==Event.KEY_PRESS){
		    Password.charTxtAreaProc(event,40);
		}
		if ((event.target==name||event.target==title||event.target==country||event.target==city||event.target==province||event.target==email||event.target==network_id)&&event.id==Event.KEY_PRESS){
		    Password.charTxtProc(event);
		}
		if ((event.target==postal_code||event.target==phone1||event.target==phone2||event.target==fax||event.target==beeper)&&event.id==Event.KEY_PRESS){
		    Password.charTxtProc(event);
		}
		if ((event.target==postal_code||event.target==phone1||event.target==phone2||event.target==fax||event.target==beeper) && event.id == Event.KEY_RELEASE) {
			FUMs.hzTxtProc(event);
		}

		if (event.target == b_seek && event.id == Event.ACTION_EVENT) {
			bSeek_Clicked(event);
			return true;
		}
		if (event.target == b_pwdreset && event.id == Event.ACTION_EVENT) {
			bPwdreset_Clicked(event);
			return true;
		}
		return super.handleEvent(event);
	}
	boolean init(String userid){
        if(userid!=null){
            userid=userid.trim();
            if(userid.equals("")){
                userid=null;
            }
        }
        if(userid==null){
            return false;
        }

        boolean find=false;
        try{
            informix_users.restartMultiView();
            if(informix_users.first()){
                if(userid.equals(informix_users.getString("user_id"))){
                    find=true;
                }
            }
            while(!find&&informix_users.next()){
                if(userid.equals(informix_users.getString("user_id"))){
                    find=true;
                }
            }
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
        if(find){
            fetchData(duser);
            setData(duser);
            this.userid=userid;
            //informix_users=temp;
            //temp.dispose();
            if (!isDelete) {
                if(isContactor){
                    network_id.setEditable(false);
                }
                if (!isContactor && !isNew && isNewUser) {
                    new ErrorMessageBox(ECS.ecs,"注意: 网络用户尚未产生,请重入用户名并按确认键.").show();
                }
                //name.setEditable(false);
            }
        }
	    return find;
	}

	void setparent(Basic p,String accountcode,String accountname){
	    parent=p;
	    account_code=accountcode;
	    account_name=accountname;
	}

	void settopLabel(String str){
	    topLabel.setText(str);
	}

    void setisNew(boolean isnew){
        isNew=isnew;
    }

    void setisModified(boolean ismodified){
        isModified=ismodified;
    }

    void setisAdded(boolean isadded){
        isAdded=isadded;
    }

    void setisAdd(boolean isadded){
        isAdded=isadded;
    }

    void setisContactor(boolean iscontactor){
        isContactor=iscontactor;
        if(isContactor){
            network_id.setEditable(false);
        }
    }

    void setisDelete(boolean isdelete){
        isDelete=isdelete;
    }
    boolean fetchData(DUsers du){
        boolean result=false;
        try{
            du.user_id=informix_users.getLong("user_id");
            du.name=informix_users.getString("name");
	        du.account_code=informix_users.getString("account_code");
	        du.status_flag=informix_users.getString("status_flag");
	        du.title=informix_users.getString("title");
	        du.sex=informix_users.getString("sex").trim();
	        du.address=informix_users.getString("address");
	        du.city=informix_users.getString("city");
	        du.province=informix_users.getString("province");
	        du.country=informix_users.getString("country");
	        du.postal_code=informix_users.getString("postal_code");
	        du.email=informix_users.getString("email");
	        du.phone1=informix_users.getString("phone1");
	        du.phone2=informix_users.getString("phone2");
	        du.fax=informix_users.getString("fax");
	        du.beeper=informix_users.getString("beeper");
	        du.comm_mode=informix_users.getString("comm_mode").trim();
	        du.user_group=informix_users.getString("user_group");
	        du.mod_opr=informix_users.getString("mod_opr");
	        du.mod_time=informix_users.getTimestamp("mod_time");
	        du.network_id=informix_users.getString("network_id");
	        du.network_pwd=informix_users.getString("network_pwd");
	       // du.notes=informix_users.getString("notes");
	        result=true;
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
        return result;
    }
    boolean setData(DUsers du){
        du.trim();
        if(du.name!=null){
            name.setText(du.name);
        }
        else{
            name.setText("");
        }
        if(du.title!=null){
            title.setText(du.title);
        }
        else{
            title.setText("");
        }
        String str=null;
        if(du.sex!=null&&du.sex.equals("f")){
            str="female(女)";
        }
        else{
            str="male(男)";
        }
        sex.select((String)(str));
        if(du.address!=null){
            address.setText(du.address);
        }
        else{
            address.setText("");
        }
        if(du.city!=null){
            city.setText(du.city);
        }
        else{
            city.setText("");
        }
        if(du.province!=null){
            province.setText(du.province);
        }
        else{
            province.setText("");
        }
        if(du.country!=null){
            country.setText(du.country);
        }
        else{
            country.setText("");
        }
        if(du.postal_code!=null){
            postal_code.setText(du.postal_code);
        }
        else{
            postal_code.setText("");
        }
        if(du.email!=null){
            email.setText(du.email);
        }
        else{
            email.setText("");
        }
        if(du.phone1!=null){
            phone1.setText(du.phone1);
        }
        else{
            phone1.setText("");
        }
        if(du.phone2!=null){
            phone2.setText(du.phone2);
        }
        else{
            phone2.setText("");
        }
        if(du.fax!=null){
       	    fax.setText(du.fax);
        }
        else{
            fax.setText("");
        }
       	if(du.beeper!=null){
       	    beeper.setText(du.beeper);
        }
        else{
            beeper.setText("");
        }
	    if(du.comm_mode!=null)
	    {
	        /*
	        String str=null;
	        byte mode=(byte)du.comm_mode.charAt(0);
	        System.out.println(du.comm_mode+","+du.comm_mode+","+mode);
	        switch((int)mode){
	            case 'm':
	                str="mail";
	            case 'e':
	                str="email";
	            case 'p':
	                str="phone1";
	            case 'q':
	                str="phone2";
	            case 'f':
	                str="fax";
	            case 'b':
	                str="beeper";
	            default:
	                str="mail";
	        }
	        */
	        str=(String)(htCommMode.get(du.comm_mode));
    	    if(str!=null){
        	    comm_mode.select(str);
        	}
    	}
    	
    	if(du.network_id!=null){
            network_id.setText(du.network_id);
        }
        else{
            network_id.setText("");
        }
        
        if (du.network_pwd!=null) {
    	    isNewUser=false;
            network_id.setEditable(false);
            if (!isContactor) b_pwdreset.enable();
            else b_pwdreset.disable();
            nw_pwd.setText(du.network_pwd);
        }
        else {
    	    isNewUser=true;
            network_id.setEditable(true);
            b_pwdreset.disable();
            nw_pwd.setText("");
        }
        
        if(du.notes!=null){
       	    notes.setText(du.notes);
        }
        else{
            notes.setText("");
        }
        return true;
    }
    
    boolean getData(DUsers du){

	    du.name=name.getText();
	    if(du.name!=null){
	        du.name=du.name.trim();
	        if(du.name.equals("")){
	            du.name=null;
	        }
	    }
	    if(du.name==null){
            new ErrorMessageBox(ECS.ecs,"错误: 用户名不能为空.").show();
	        return false;
	    }
	    du.network_id=network_id.getText();
	    if(!isContactor){
	        if(du.network_id!=null){
	            du.network_id=du.network_id.trim();
	            if(du.network_id.equals("")){
	                du.network_id=null;
	            }
	        }
	        if(du.network_id==null || du.network_id.length()<5){
                new ErrorMessageBox(ECS.ecs,"错误: 网络用户名不能为空或少於五个字节.").show();
	            return false;
	        }
	        char ch;
	        for (int i=0; i<du.network_id.length(); i++) {
	            ch = du.network_id.charAt(i);
	            if (i==0 && Character.isDigit(ch)) {
                    new ErrorMessageBox(ECS.ecs,"错误: 网络用户名第一个字节不能为数字.").show();
	                return false;
	            }
	            else if (!Character.isLetterOrDigit(ch)) {
                    new ErrorMessageBox(ECS.ecs,"错误: 网络用户名只可输入英文字母或数字.").show();
	                return false;
	            }
	        }
	    }
	    //du.account_code=account_code;
	    //du.status_flag = "a";
	    du.title=title.getText();
	    String str=sex.getSelectedItem().trim();
	    if(str.equals("female(女)")){
	        str="f";
	    }
	    else{
	        str="m";
	    }
	    du.sex =str;
	    du.address=address.getText();
	    du.city=city.getText();
	    du.province=province.getText();
	    du.country=country.getText();
	    du.postal_code=postal_code.getText();
	    du.email=email.getText();
	    du.phone1=phone1.getText();
	    du.phone2=phone2.getText();
	    du.fax=fax.getText();
	    du.beeper=beeper.getText();
	    /*
	    str=comm_mode.getSelectedItem().trim();
	    str=str.substring(0,1);
	    if(str.equals("p")){
	        str=comm_mode.getSelectedItem().trim();
	        if(str.equals("phone1")){
	            str="p";
	        }
	        else{
	            str="q";
	        }
	    }
	    */
	    du.comm_mode =(String)htCommMode.get(comm_mode.getSelectedItem());
        du.user_group="1";
        //du.network_id=network_id.getText();
	    du.notes=notes.getText();
	    du.mod_opr=Password.opr_name;
        return true;
    }
    
public static String createuser(String network_id) {
        UserAdmClient uac, uac2;
        try {
            uac = new UserAdmClient("ntssvr");
            String pwd = uac.request(Password.opr_name, network_id, "A");
            uac.close();

            uac2 = new UserAdmClient("ntssvr2");
            String pwd2 = uac2.request(Password.opr_name, network_id, "A");
            uac2.close();
            
            return pwd;
        }
        catch (java.io.IOException e) {
/*            Component th=this;
            while(!(th instanceof Frame)){
                th=th.getParent();
            }
            new ErrorMessageBox((Frame)(th),"错误: " + e.getMessage()).show();            
*/            
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();            
            return null;
        }
    }
    
public static void deleteuser(String network_id) {
        UserAdmClient uac;
        try {
            uac = new UserAdmClient();
            uac.request(Password.opr_name, network_id, "D");
            uac.close();
        }
        catch (java.io.IOException e) {
/*            Component th=this;
            while(!(th instanceof Frame)){
                th=th.getParent();
            }
            new ErrorMessageBox((Frame)(th),"错误: " + e.getMessage()).show();            
*/            
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();            
        }            
    }
    
    boolean insert(DUsers du){
	    du.trim();
	    try{
            if(!informix_users.getNewRecord()){
                Component th=this;
                while(!(th instanceof Frame)){
                    th=th.getParent();
                }
                new ErrorMessageBox((Frame)(th),"错误: 系统产生新记录时发生错误.").show();
                return false;
            }
            if(du.name!=null){
           	    informix_users.setString("name",du.name);
           	}
           	else{
                informix_users.setNull("name",1);
            	}
           	if(account_code!=null){
               	informix_users.setString("account_code",account_code);
            }
            else{
                informix_users.setNull("account_code",1);
            }

       	    informix_users.setString("status_flag","a");
       	    if(du.title!=null){
           	    informix_users.setString("title",du.title);
           	}
           	else{
           	    informix_users.setNull("title",1);
           	}
           	if(du.sex!=null){

           	    informix_users.setString("sex",du.sex);
           	}
           	else{
           	    informix_users.setNull("sex",1);
           	}
           	if(du.address!=null){
           	    informix_users.setString("address",du.address);
           	}
           	else{
           	    informix_users.setNull("address",1);
           	}
           	if(du.city!=null){
           	    informix_users.setString("city",du.city);
           	}
           	else{
           	    informix_users.setNull("city",1);

           	}
           	if(du.province!=null){
           	    informix_users.setString("province",du.province);
           	}
           	else{
           	    informix_users.setNull("province",1);
           	}
           	if(du.country!=null){
           	    informix_users.setString("country",du.country);
           	}
           	else{

           	    informix_users.setNull("country",1);
           	}
           	if(du.postal_code!=null){
           	    informix_users.setString("postal_code",du.postal_code);
           	}
           	else{
           	    informix_users.setNull("postal_code",1);
           	}
           	if(du.email!=null){
           	    informix_users.setString("email",du.email);
           	}
           	else{
           	    informix_users.setNull("email",1);
           	}
           	if(du.phone1!=null){
           	    informix_users.setString("phone1",du.phone1);
           	}
           	else{
           	    informix_users.setNull("phone1",1);
           	}
           	if(du.phone2!=null){
           		informix_users.setString("phone2",du.phone2);
            }
            else{
                informix_users.setNull("phone2",1);
            }
            if(du.fax!=null){

           		informix_users.setString("fax",du.fax);
            }
            else{
                informix_users.setNull("fax",1);
            }
            if(du.beeper!=null){
           		informix_users.setString("beeper",du.beeper);
            }
            else{
                informix_users.setNull("beeper",1);
            }
            if(du.comm_mode!=null){

           		informix_users.setString("comm_mode",du.comm_mode);
            }
            else{
                informix_users.setNull("comm_mode",1);
            }
            if (Password.opr_name!=null) {
                informix_users.setString("mod_opr",Password.opr_name);
            }else {
                informix_users.setNull("mod_opr",1);
            }
            /*
            Date d=new Date();
            System.out.println("d:"+d.toString()+","+d.toLocaleString());
            String da;
            da="19"+d.getYear()+"-"+(d.getMonth()+1)+"-"+d.getDate()+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+".0";
            System.out.println(da);
            */
            //informix_users.setString("mod_time",da);
            //informix_users.setDate("mod_time",d);

       		if(isContactor){
       		    if(du.user_group!=null){
       		        informix_users.setString("user_group",du.user_group);
       		    }
       		    else{
       		        informix_users.setNull("user_group",4);
       		    }
            }
            else{
                if(du.network_id!=null){
               	    informix_users.setString("network_id",du.network_id);
               	}
               	else{
              	    informix_users.setNull("network_id",1);
               	}
// Patrick Sep 8, set field to null initially. Fill in after an user account is opened on server.
//               	if (du.network_pwd!=null) {
               	    informix_users.setString("network_pwd", du.network_pwd);
//               	}
//               	else {
//               	    informix_users.setNull("network_pwd", 1);
//               	}
       		}

       		/*if(du.notes!=null){
             	informix_users.setString("notes",du.notes);
            }
            else{
                informix_users.setNull("notes",12);
            }
            */
            Date dd=new Date();
            int loc;
            loc=informix_users.getCurrentRecordNumber();
            informix_users.saveMultiView();
            informix_users.goTo(loc);
            setisNew(false);
            //name.setEditable(false);
            du.user_id = informix_users.getLong("user_id");
            String sql;

            if(du.notes!=null){
                sql="(\""+du.notes+"\",";
            }
            else{
                sql="(NULL,";
            }
		    /* Deleted by Deng Lin 1998-11-03 10:00
		    // Y2K Error
		    sql+="\""+dd.getYear()+"-"+(dd.getMonth()+1)+"-"+dd.getDate()+" "+dd.getHours()+":"+dd.getMinutes()+":"+dd.getSeconds()+".0\")";
		    */
		    //( Added by Deng Lin 1998-11-03 10:00
		    sql+="\""+ (dd.getYear()+1900) +"-"+
		         (dd.getMonth()+1)+"-"+dd.getDate()+" "+
		         dd.getHours()+":"+dd.getMinutes()+":"+dd.getSeconds()+".0\")";
		    //)
		    
		    symantec.itools.db.pro.Request informix_rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    		informix_rq.setSQL("update informix.tblUsers set (notes,mod_time)="+sql+" WHERE user_id="+du.user_id);
		    informix_rq.executeRequest();
		    informix_users.restartMultiView();
		    informix_users.first();
		    boolean find=false;
		    do{
		        if(du.user_id==informix_users.getLong("user_id")){
		            find=true;
		        }
		    }while(!find&&informix_users.next());
		    if(!find){
                new ErrorMessageBox(ECS.ecs,"错误: 系统寻找记录错误.").show();
		    }
           // System.out.println("du:"+du.sex+","+du.comm_mode+","+informix_users.getString("mod_time")+","+informix_users.getDate("mod_time").toLocaleString());
    	   // System.out.println(informix_users.getLong("user_id")+","+informix_users.getString("name")+","+informix_users.getString("sex")+","+informix_users.getString("comm_mode"));

   		    if(isContactor){

       		    symantec.itools.db.pro.Request informix_contPerRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
             	String sql2="SELECT * FROM informix.tblcontPer WHERE account_code=\""+account_code+"\" AND user_id="+du.user_id;
               	informix_contPerRequest.setSQL(sql2);
               	informix_contPerRequest.setOptimisticConcurrency("All");
               	informix_contPerRequest.setInitialRecordPosition("First");
               	symantec.itools.db.pro.RelationView informix_contPer = new symantec.itools.db.pro.RelationView(informix_contPerRequest);
               	informix_contPer.setName("informix_contPer");
               	if(!informix_contPer.first()){
               	    if(!informix_contPer.getNewRecord()){
           		        return false;
           		    }
                   	informix_contPer.setLong("user_id",du.user_id);
                   	informix_contPer.setString("account_code",account_code);
                   	informix_contPer.saveMultiView();
                }
                String comm_content=null;
                String mode=null;
                mode=(String)htCommMode.get(du.comm_mode);
                if(mode.equals("mail")){
                    comm_content=informix_users.getString("postal_code");
                }
                else{
                    comm_content=informix_users.getString(mode);
                }
              	//comm_content=getCommModeContent(du.comm_mode);
               	//System.out.println(comm_content);
               	//comm_content=informix_users.getString(comm_content);
               	//System.out.println(comm_content);
               	if(comm_content==null){
               	    comm_content="";
               	}
               	parent.contactorListaddItem(du.user_id+","+du.name,du.title+","+account_name+","+mode+","+comm_content);
               	try {if (informix_contPer!=null) informix_contPer.closeMultiView();} catch (symjava.sql.SQLException e) {}
            }
            else{
// Patrick Sep 8, create a user account on server and then update the user account/password field.
                if ((du.network_pwd = createuser(du.network_id))!=null) {   //created successfully.
                    sql = "UPDATE informix.tblusers SET (network_pwd) = ('";
                    sql += du.network_pwd.trim() + "') ";
                    sql += "WHERE user_id = " + du.user_id;
                    informix_rq.setSQL(sql);
                    informix_rq.executeRequest();
    	    	    informix_users.restartMultiView();
                }
                parent.networkuserListaddItem(du.user_id+","+du.name);
                if (du.network_pwd == null) {   //oops, no account created
                    setisAdded(false);
                    return false;
                }
            }
            setisAdded(true);
            alignRecord();
            fetchData(duser);
            setData(duser);
   	    }
	 	catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	 	    return false;
		}
        new ErrorMessageBox(ECS.ecs,"成功增添记录.").show();

        return true;
    }

    void alignRecord() {        //Restart relationview and align record to current user.
        boolean find=false;
        try{
            informix_users.restartMultiView();
            if(informix_users.first()){
//                if(userid.equals(informix_users.getString("user_id"))){
                if(duser.user_id == informix_users.getLong("user_id")){
                    find=true;
                }
            }
            while(!find&&informix_users.next()){
                if(duser.user_id == (informix_users.getLong("user_id"))){
                    find=true;
                }
            }
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
    }
    
    boolean update(DUsers du){
	    du.trim();
        alignRecord();
	    try{
            if(du.name!=null){
           	    informix_users.setString("name",du.name);
           	}
           	else{
                informix_users.setNull("name",1);
            	}
           	if(account_code!=null){
               	informix_users.setString("account_code",account_code);
            }
            else{
                informix_users.setNull("account_code",1);
            }

       	    informix_users.setString("status_flag","a");
       	    if(du.title!=null){
           	    informix_users.setString("title",du.title);
           	}
           	else{
           	    informix_users.setNull("title",1);
           	}
           	if(du.sex!=null){

           	    informix_users.setString("sex",du.sex);
           	}
           	else{
           	    informix_users.setNull("sex",1);
           	}
           	if(du.address!=null){
           	    informix_users.setString("address",du.address);
           	}
           	else{
           	    informix_users.setNull("address",1);
           	}
           	if(du.city!=null){
           	    informix_users.setString("city",du.city);
           	}
           	else{
           	    informix_users.setNull("city",1);

           	}
           	if(du.province!=null){
           	    informix_users.setString("province",du.province);
           	}
           	else{
           	    informix_users.setNull("province",1);
           	}
           	if(du.country!=null){
           	    informix_users.setString("country",du.country);
           	}
           	else{

           	    informix_users.setNull("country",1);
           	}
           	if(du.postal_code!=null){
           	    informix_users.setString("postal_code",du.postal_code);
           	}
           	else{
           	    informix_users.setNull("postal_code",1);
           	}
           	if(du.email!=null){
           	    informix_users.setString("email",du.email);
           	}
           	else{
           	    informix_users.setNull("email",1);
           	}
           	if(du.phone1!=null){
           	    informix_users.setString("phone1",du.phone1);
           	}
           	else{
           	    informix_users.setNull("phone1",1);
           	}
           	if(du.phone2!=null){
           		informix_users.setString("phone2",du.phone2);
            }
            else{
                informix_users.setNull("phone2",1);
            }
            if(du.fax!=null){

           		informix_users.setString("fax",du.fax);
            }
            else{
                informix_users.setNull("fax",1);
            }
            if(du.beeper!=null){
           		informix_users.setString("beeper",du.beeper);
            }
            else{
                informix_users.setNull("beeper",1);
            }
            if(du.comm_mode!=null){

           		informix_users.setString("comm_mode",du.comm_mode);
            }
            else{
                informix_users.setNull("comm_mode",1);
            }
            if (Password.opr_name!=null) {
                informix_users.setString("mod_opr",Password.opr_name);
            }else {
                informix_users.setNull("mod_opr",1);
            }

       		if(isContactor){
       		    if(du.user_group!=null){
       		        informix_users.setString("user_group",du.user_group);
       		    }
       		    else{
       		        informix_users.setNull("user_group",4);
       		    }
            }
            else{
                if(du.network_id!=null){
               	    informix_users.setString("network_id",du.network_id);
               	}
               	else{
              	    informix_users.setNull("network_id",1);
               	}
              	if (du.network_pwd!=null) {
               	    informix_users.setString("network_pwd", du.network_pwd);
               	}
               	else {
               	    informix_users.setNull("network_pwd", 1);
               	}
       		}

       		/*if(du.notes!=null){
             	informix_users.setString("notes",du.notes);
            }
            else{
                informix_users.setNull("notes",12);
            }
            */
            Date dd=new Date();
            int loc;
            loc=informix_users.getCurrentRecordNumber();
            informix_users.saveMultiView();
            informix_users.goTo(loc);
            setisNew(false);
            
            String sql;
            if(du.notes!=null){
                sql="(\""+du.notes+"\",";
            }
            else{
                sql="(NULL,";
            }            
		    /* Deleted by Deng Lin 1998-11-03 10:00
		    // Y2K Error
		    sql+="\""+dd.getYear()+"-"+(dd.getMonth()+1)+"-"+dd.getDate()+" "+dd.getHours()+":"+dd.getMinutes()+":"+dd.getSeconds()+".0\")";
		    */
		    //( Added by Deng Lin 1998-11-03 10:00
		    sql+="\""+ (dd.getYear()+1900) +"-"+
		         (dd.getMonth()+1)+"-"+dd.getDate()+" "+
		         dd.getHours()+":"+dd.getMinutes()+":"+dd.getSeconds()+".0\")";
		    //)
		    
		    symantec.itools.db.pro.Request informix_rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    		informix_rq.setSQL("update informix.tblUsers set (notes,mod_time)="+sql+" WHERE user_id="+du.user_id);
		    informix_rq.executeRequest();
		    alignRecord();
           // System.out.println("du:"+du.sex+","+du.comm_mode+","+informix_users.getString("mod_time")+","+informix_users.getDate("mod_time").toLocaleString());
    	   // System.out.println(informix_users.getLong("user_id")+","+informix_users.getString("name")+","+informix_users.getString("sex")+","+informix_users.getString("comm_mode"));

            if (!isContactor && isNewUser && (du.network_pwd = createuser(du.network_id))!=null) {   //created successfully.
                sql = "UPDATE informix.tblusers SET (network_pwd) = ('";
                sql += du.network_pwd.trim() + "') ";
                sql += "WHERE user_id = " + du.user_id;
                informix_rq.setSQL(sql);
                informix_rq.executeRequest();
    	    	informix_users.restartMultiView();
            }
            if (du.network_pwd == null) {   //oops, no account created
                return false;
            }
            alignRecord();
            fetchData(duser);
            setData(duser);
   	    }
	 	catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	 	    return false;
		}
        new ErrorMessageBox(ECS.ecs,"更新记录成功.").show();

        return true;
    }
    
    void setparentType(int type){
        parentType=type;
    }
    public static boolean delete(String id,String account_code,boolean iscontactor)
    {
        boolean result=true;
        try{
            symantec.itools.db.pro.Request rq=new symantec.itools.db.pro.Request(Password.ecs,Password.customer);

            if(iscontactor){
                rq.setSQL("DELETE FROM tblcontPer WHERE user_id="+id+" AND account_code=\""+account_code+"\"");
                rq.executeRequest();

            }
            else{
                rq.setSQL("SELECT network_id, network_pwd FROM tblUsers WHERE user_id=" + id);
    		    rq.setOptimisticConcurrency("All");
    		    rq.setInitialRecordPosition("First");
                symantec.itools.db.pro.RelationView rv = new symantec.itools.db.pro.RelationView(rq);
                if (rv.first()) {
                    String nw_id, nw_pwd;
                    if (!rv.isNull("network_id")) 
                        nw_id = rv.getString("network_id").trim();
                    else
                        nw_id = null;
                    if (!rv.isNull("network_pwd")) 
                        nw_pwd = rv.getString("network_pwd").trim();
                    else
                        nw_pwd = null;
                    rv.closeMultiView();
                    rq.setSQL("UPDATE tblUsers SET (network_id, network_pwd)=(NULL,NULL) WHERE user_id="+id);
                    rq.executeRequest();
                    if (nw_id!=null && nw_id!="" && nw_pwd!=null && nw_pwd!="") deleteuser(nw_id);
                }
                try {if (rv!=null) rv.closeMultiView();} catch (symjava.sql.SQLException e) {}
            }
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
            result=false;
        }
        return result;
    }
/*    public static boolean delete(String id,String account_code,boolean iscontactor)
    {
        System.out.println("id:"+id);
        Long l=Long.getLong(id);
        if(l==null){
            System.out.println("Invalid id");
            return false;
        }
        else{
            return delete(l.longValue(),account_code,iscontactor);
        }

    }
  */
/*    String getCommModeContent(String comm_mode){
        String str=null;
    	char mode=comm_mode.charAt(0);
    	switch((int)mode){
    	    case 'm':
    	        str="mail";
    	    case 'e':
    	        str="email";
    	    case 'p':
	            str="phone1";
    	    case 'q':
    	        str="phone2";
    	    case 'f':
    	        str="fax";
    	    case 'b':
	            str="beeper";
    	    default:
    	        str="mail";
    	}
        return str;
    }
   */
	//{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.Label nameLabel;
	java.awt.Label sexLabel;
	java.awt.Label addressLabel;
	java.awt.Label cityLabel;
	java.awt.Label postal_codeLabel;
	java.awt.Label emailLabel;
	java.awt.Label phone1Label;
	java.awt.Label faxLabel;
	java.awt.Label beeperLabel;
	java.awt.Label comm_modeLabel;
	java.awt.Label notesLabel;
	java.awt.TextField name;
	java.awt.Button b_seek;
	java.awt.Choice sex;
	java.awt.TextField title;
	java.awt.TextArea address;
	java.awt.TextField city;
	java.awt.TextField province;
	java.awt.TextField country;
	java.awt.TextField postal_code;
	java.awt.TextField phone1;
	java.awt.TextField fax;
	java.awt.TextField phone2;
	java.awt.TextField beeper;
	java.awt.TextField email;
	java.awt.Choice comm_mode;
	java.awt.TextField network_id;
	java.awt.TextField nw_pwd;
	java.awt.Button b_pwdreset;
	java.awt.TextArea notes;
	java.awt.Button b_sure;
	java.awt.Button b_cancel;
	java.awt.Button b_help;
	java.awt.Label network_idLabel;
	java.awt.Label titleLabel;
	java.awt.Label phone2Label;
	symantec.itools.awt.BorderPanel borderPanel1;
	java.awt.Label topLabel;
	java.awt.Label label1;
	java.awt.Label countryLabel;
	//}}
	String userid=null;
	int parentType;
	Basic parent;
	String account_code;
	String account_name;
    boolean isNew;
    boolean isNewUser;
    boolean isModified;
    boolean isAdded;
    boolean isContactor;
    boolean isDelete=false;;
    DUsers duser;
    symantec.itools.db.pro.RelationView informix_users;
    static Hashtable htCommMode,htSex;
    PersonFind personfind;
    static int ADD=10;
    static int EDIT=20;
    static int DELETE=30;
	//{{DECLARE_MENUS
	//}}
}
