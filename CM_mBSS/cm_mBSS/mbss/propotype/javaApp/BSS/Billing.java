/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;
import java.util.*;
import symantec.itools.db.pro.*;
import symjava.sql.*;

public class Billing extends Panel implements Basic{
    public  boolean getData(DCustomers d){
        return true;
    }
    
	void tabPanel1_Action(Event event) {
		// to do: place event handler code here.
		if (contactorList != null) contactorList.reshape(12,27,144,84);
	}

	void radioButtonAutopay_Action(Event event) {
	    paymethod=3;
        t_bankcode.enable();
        t_bankcode.setEditable(true);
        t_bankname.enable();
        t_bankname.setEditable(true);
	}

	void radioButtoncash_Action(Event event) {

        paymethod=2;
        t_bankcode.disable();
        t_bankcode.setEditable(false);
        t_bankname.disable();
        t_bankname.setEditable(false);
	}
	void contactorDelete_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		person=new Person(informix_users);
		person.setparent(this,accountcode,accountname);
		person.setisContactor(true);
		person.setisNew(false);
		person.setisAdd(false);
		person.setisDelete(true);
		String userid=contactorList.getSelectedItem();
		userid=userid.substring(0,userid.indexOf(","));
		if(person.init(userid)){
		    person.settopLabel("删除联络人");
    	    person.setparentType(parentType);
    	    if(setECSPanel(person)){
    	    }
    	    else{
                new ErrorMessageBox(ECS.ecs,"错误: 打开联络人时发生错误.").show();

    	    }
		}
		else{
            new ErrorMessageBox(ECS.ecs,"错误: 打开联络人时发生错误.").show();
		}
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void contactorEdit_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		person=new Person(informix_users);
		person.setparent(this,accountcode,accountname);
		person.setisContactor(true);
		person.setisNew(false);
		person.setisAdd(false);
		String userid=contactorList.getSelectedItem();
		userid=userid.substring(0,userid.indexOf(","));
		if(person.init(userid)){
		    person.settopLabel("编辑联络人");
		    person.setparentType(parentType);
		    if(setECSPanel(person)){

		    }
		    else{
                new ErrorMessageBox(ECS.ecs,"错误: 打开联络人时发生错误.").show();

		    }
		}
		else{
            new ErrorMessageBox(ECS.ecs,"错误: 打开联络人时发生错误.").show();
		}
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void contactorAdd_Clicked(Event event) {


		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		person=new Person(informix_users);
		person.setparent(this,accountcode,accountname);
		person.setisContactor(true);
		person.setisNew(true);
		person.setisAdd(true);
		person.settopLabel("增加联络人");
        person.setparentType(parentType);
		if(setECSPanel(person)){

		}
		else{
            new ErrorMessageBox(ECS.ecs,"错误: 加新联络人时发生错误.").show();
		}
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void contactorList_ListSelect(Event event) {

        String str=contactorList.getSelectedItem();
        String txt;
        str=str.substring(0,str.indexOf(","));
        str=(String)contactorHashtable.get(str);
        txt=str.substring(0,str.indexOf(","));
        title.setText(txt);
        str=str.substring(str.indexOf(",")+1);
        department.setText(str.substring(0,str.indexOf(",")));
        str=str.substring(str.indexOf(",")+1);
        comm_mode.setText(str.substring(0,str.indexOf(",")));
        str=str.substring(str.indexOf(",")+1);
        comm_content.setText(str);
	}

	void bHelp_Clicked(Event event) {


		//{{CONNECTION
		// Disable the Frame
		//}}
	}

	void bCancel_Clicked(Event event) {

	    if(parentType==Company.ADD){
            ECS.removecustomerAddPanel();
	    }
	    else if(parentType==Company.EDIT){
            ECS.removecustomerEditPanel();
	    }
	    else if(parentType==Company.DELETE){
	        ECS.removecustomerDeletePanel();
	    }

		//{{CONNECTION
		// Disable the Frame
		//}}
	}
	void bRetrieve_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

		if(setcontactorList(accountcode)){
		}
		setPayMethod(accountcode);

        contactorAdjust();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}


	void bSure_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		updateAccBillingInfo();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

    void contactorAdjust() {
        if (contactorList.countItems()<=0) {
            contactorDelete.disable();
            contactorEdit.disable();
        }
        else {
            contactorDelete.enable();
            contactorEdit.enable();
        }
    }

	public Billing(Basic parent,symantec.itools.db.pro.RelationView rv) {
        try {if (informix_users != null) informix_users.closeMultiView();}	
        catch (SQLException e){}
	    informix_users=rv;
	    this.parent=parent;
        ECS.ecs.add(this);

		//{{INIT_CONTROLS
		setLayout(null);
		addNotify();
		resize(576,424);
		setBackground(new Color(12632256));
		tabPanel1 = new symantec.itools.awt.TabPanel();
		tabPanel1.setLayout(null);
		tabPanel1.reshape(12,60,552,336);
		add(tabPanel1);
		{
			java.lang.String[] tempString = new java.lang.String[2];
			tempString[0] = new java.lang.String("附属资料");
			tempString[1] = new java.lang.String("服务登记");
			tabPanel1.setPanelLabels(tempString);
		}
		keyPressManagerPanel3 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel3.setLayout(null);
		keyPressManagerPanel3.reshape(12,33,528,292);
		tabPanel1.add(keyPressManagerPanel3);
		contactorList = new java.awt.List(0,false);
		keyPressManagerPanel3.add(contactorList);
		contactorList.reshape(12,27,144,71);
		contactorList.setFont(new Font("Dialog", Font.BOLD, 12));
		contactorAdd = new java.awt.Button("新增");
		contactorAdd.reshape(168,27,36,24);
		contactorAdd.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(contactorAdd);
		contactorEdit = new java.awt.Button("编辑");
		contactorEdit.reshape(216,27,36,24);
		contactorEdit.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(contactorEdit);
		contactorDelete = new java.awt.Button("删除");
		contactorDelete.reshape(264,27,36,24);
		contactorDelete.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(contactorDelete);
		label4 = new java.awt.Label("联络方式:");
		label4.reshape(324,63,72,24);
		label4.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(label4);
		label3 = new java.awt.Label("部门:",Label.RIGHT);
		label3.reshape(156,87,45,22);
		label3.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(label3);
		label2 = new java.awt.Label("头衔:",Label.RIGHT);
		label2.reshape(156,63,45,20);
		label2.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(label2);
		label5 = new java.awt.Label("联络人");
		label5.reshape(12,3,60,24);
		label5.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(label5);
		department = new symantec.itools.db.awt.TextField();
		department.setEditable(false);
		department.reshape(204,87,108,20);
		department.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(department);
		department.disable();
		title = new symantec.itools.db.awt.TextField();
		title.setEditable(false);
		title.reshape(204,63,108,20);
		title.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(title);
		title.disable();
		comm_content = new symantec.itools.db.awt.TextField();
		comm_content.setEditable(false);
		comm_content.reshape(336,87,180,20);
		comm_content.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(comm_content);
		comm_content.disable();
		comm_mode = new symantec.itools.db.awt.TextField();
		comm_mode.setEditable(false);
		comm_mode.reshape(396,63,120,20);
		keyPressManagerPanel3.add(comm_mode);
		comm_mode.disable();
		Group1 = new CheckboxGroup();
		radioButtoncash = new java.awt.Checkbox("Cash", Group1, false);
		radioButtoncash.reshape(192,171,60,10);
		keyPressManagerPanel3.add(radioButtoncash);
		radioButtonAutopay = new java.awt.Checkbox("Autopay", Group1, true);
		radioButtonAutopay.reshape(276,171,84,12);
		keyPressManagerPanel3.add(radioButtonAutopay);
		labelbankcode = new java.awt.Label("Bank Code",Label.RIGHT);
		labelbankcode.reshape(132,195,80,20);
		keyPressManagerPanel3.add(labelbankcode);
		labelbankname = new java.awt.Label("Bank Name",Label.RIGHT);
		labelbankname.reshape(132,231,80,20);
		keyPressManagerPanel3.add(labelbankname);
		t_bankcode = new java.awt.TextField();
		t_bankcode.reshape(216,195,150,20);
		keyPressManagerPanel3.add(t_bankcode);
		t_bankname = new java.awt.TextField();
		t_bankname.reshape(216,231,150,20);
		keyPressManagerPanel3.add(t_bankname);
		b_sure = new java.awt.Button("确认");
		b_sure.reshape(24,396,72,24);
		b_sure.setFont(new Font("Dialog", Font.BOLD, 12));
		add(b_sure);
		b_cancel = new java.awt.Button("返回");
		b_cancel.reshape(108,396,72,24);
		b_cancel.setFont(new Font("Dialog", Font.BOLD, 12));
		add(b_cancel);
		b_help = new java.awt.Button("帮助");
		b_help.reshape(480,396,72,24);
		b_help.setFont(new Font("Dialog", Font.BOLD, 12));
		add(b_help);
		borderPanel1 = new symantec.itools.awt.BorderPanel();
		borderPanel1.setLayout(null);
		borderPanel1.reshape(24,12,533,48);
		add(borderPanel1);
		borderPanel1.setPaddingTop(1);
		borderPanel1.setPaddingBottom(1);
		borderPanel1.setPaddingLeft(1);
		borderPanel1.setPaddingRight(1);
		borderPanel1.setIPadTop(1);
		borderPanel1.setIPadBottom(1);
		borderPanel1.setIPadSides(1);
		borderPanel1.setBevelStyle(symantec.itools.awt.BorderPanel.BEVEL_RAISED);
		create_opr = new java.awt.TextField();
		create_opr.setEditable(false);
		create_opr.reshape(228,0,96,20);
		create_opr.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(create_opr);
		create_opr.disable();
		topLabel = new java.awt.Label(" 新增客户表格",Label.CENTER);
		topLabel.reshape(0,12,154,26);
		topLabel.setFont(new Font("Dialog", Font.BOLD, 18));
		borderPanel1.add(topLabel);
		label10 = new java.awt.Label("加入日期:");
		label10.reshape(336,0,72,22);
		label10.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(label10);
		create_date = new java.awt.TextField();
		create_date.setEditable(false);
		create_date.reshape(408,0,108,20);
		create_date.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(create_date);
		create_date.disable();
		modify_date = new java.awt.TextField();
		modify_date.setEditable(false);
		modify_date.reshape(408,24,108,20);
		modify_date.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(modify_date);
		modify_date.disable();
		label9 = new java.awt.Label("加入人员:");
		label9.reshape(156,0,72,22);
		label9.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(label9);
		label11 = new java.awt.Label("修改人员:");
		label11.reshape(156,24,72,22);
		label11.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(label11);
		modify_opr = new java.awt.TextField();
		modify_opr.setEditable(false);
		modify_opr.reshape(228,24,96,20);
		modify_opr.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(modify_opr);
		modify_opr.disable();
		label12 = new java.awt.Label("修改日期:");
		label12.reshape(336,24,72,22);
		label12.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(label12);
		b_retrieve = new java.awt.Button("重取数据");
		b_retrieve.reshape(372,396,72,24);
		add(b_retrieve);
		b_retrieve.disable();
		//}}

		//service_date.setMask("99/-99/-99");
        start_date=FUMs.getSystemDate();

		dcustomer=new DCustomers();
        contactorHashtable=new Hashtable(5);
        ECS.ecs.remove(this);
		//{{INIT_MENUS
		//}}
	}
    void settopLabel(String txt){
        topLabel.setText(txt);
    }
    public synchronized void show() {
    	super.show();
		if (contactorList!=null) contactorList.reshape(12,27,144,84);
    }

	public boolean handleEvent(Event event) {
    	if (event.id == Event.WINDOW_DESTROY) {
            hide();         // hide the Frame
            return true;
    	}
		if (event.target == b_sure && event.id == Event.ACTION_EVENT) {
			bSure_Clicked(event);
			return true;
		}
		if (event.target == b_cancel && event.id == Event.ACTION_EVENT) {
			bCancel_Clicked(event);
			return true;
		}
		if (event.target == b_help && event.id == Event.ACTION_EVENT) {
			bHelp_Clicked(event);
			return true;
		}
		if (event.target == contactorList && event.id == Event.LIST_SELECT) {
			contactorList_ListSelect(event);
			return true;
		}
		if (event.target == contactorAdd && event.id == Event.ACTION_EVENT) {
			contactorAdd_Clicked(event);
			return true;
		}
		if (event.target == contactorEdit && event.id == Event.ACTION_EVENT) {
			contactorEdit_Clicked(event);
			return true;
		}
		if (event.target == contactorDelete && event.id == Event.ACTION_EVENT) {
			contactorDelete_Clicked(event);
			return true;
		}

		if (event.target == radioButtoncash && event.id == Event.ACTION_EVENT) {
			radioButtoncash_Action(event);
			return true;
		}
		if (event.target == radioButtonAutopay && event.id == Event.ACTION_EVENT) {
			radioButtonAutopay_Action(event);
			return true;
		}
		if (event.target == tabPanel1 && event.id == Event.ACTION_EVENT) {
			tabPanel1_Action(event);
			return true;
		}
		return super.handleEvent(event);
	}
    void setDefault(){
        parent.getData(dcustomer);

        /* Delete by Deng Lin 1998-07-17 15:00
        dcustomer.account_code=null;
        */
        //( Added by Deng Lin 1998-07-17 15:00
        parent_accountcode = dcustomer.account_code;
        dcustomer.account_code += FUMs.SUFFIX;
        accountcode=dcustomer.account_code;
        accountname=dcustomer.account_name;
        //)
    }
    public void enableNetworkuser(){
    }
    public void disableNetworkuser(){
    }
    public void setSvcDate() {
    }
	boolean init(String code){
	    boolean result=false;
	    if(setbasic(code)){
	        b_retrieve.enable();
            accountcode=dcustomer.account_code;
	        accountname=dcustomer.account_name;
		    //int index=tabPanel1.getCurrentPanelNdx();
		    //tabPanel1.add(keyPressManagerPanel3);
            start_date = dcustomer.service_date;
		    RegService rs=new RegService(ECS.ecs,accountcode,start_date);
		    tabPanel1.add(rs);
		    rs.show();
		    contactorList.reshape(12,39,168,66);
		    tabPanel1.showTabPanel(0);
		    setisBasicNew(false);
		    result=true;
		}

		if(setcontactorList(code)){
		}
		setPayMethod(code);

        contactorAdjust();

		return result;
	}
	void setparent(Basic p,String p_code){
	    parent=p;
	}
	void setisBasicNew(boolean isnew){
	    isBasicNew=isnew;
	}
	void setisAdd(boolean is){
	    isAdd=is;
	}
	void setisProfileNew(boolean isnew){
	    isProfileNew=isnew;
	}
	void setisBasicModified(boolean isnew){
	    isBasicModified=isnew;
	}
	void setisProfileModified(boolean isnew){
	    isProfileModified=isnew;
	}
	void setisExistBillingAccount(boolean is){
	}
	void setisDelete(boolean is){
	    isDelete=is;
	}

	boolean fetchData(DCustomers d){
	    boolean result=false;
	    try{
            d.account_code=informix_department.getString("account_code");
            d.account_name=informix_department.getString("account_name");
            d.service_date=informix_department.getString("service_date");
            d.trim();
            result=true;
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
		return result;
	}

    void updateAccBillingInfo()
    {
        try{
            String sql;
            if(paymethod==2){
                /* Deleted by Deng Lin 1998-11-26 10:00
                FUMs.GetSysSettings();
                String next_statement = FUMs.FirstInvoiceDate(dcustomer.service_date);
                sql = "UPDATE informix.tblAccBillingInfo SET(method,autopay_code,autopay_bank,next_statement)=("+
                       paymethod+",NULL,NULL,\""+next_statement+"\") WHERE billing_id =\""+dcustomer.account_code+"\"";
                */
                sql = "UPDATE informix.tblAccBillingInfo SET(method,autopay_code,autopay_bank)=("+
                       paymethod+",NULL,NULL) WHERE billing_id =\""+dcustomer.account_code+"\"";
            }
            else if(paymethod==3){
                String c=t_bankcode.getText();
                if(c!=null){
                    c=c.trim();
                    if(c.equals("")){
                        c=null;
                    }
                }
                if(c==null){
                    new ErrorMessageBox(ECS.ecs,"错误: 银行代码不能为空.").show();
                    return;
                }
                String n=t_bankname.getText();
                if(n!=null){
                    n=n.trim();
                    if(n.equals("")){
                        n=null;
                    }
                }
                if(n==null){
                    new ErrorMessageBox(ECS.ecs,"错误: 银行名称不能为空.").show();

                    return;
                }
                /* Deleted by Deng Lin 1998-11-26 10:00
                FUMs.GetSysSettings();
                String next_statement = FUMs.FirstInvoiceDate(dcustomer.service_date);
                sql = "UPDATE informix.tblAccBillingInfo SET(method,autopay_code,autopay_bank,next_statement)=("+
                       paymethod+",\""+c+"\",\""+n+"\",\""+next_statement+"\") WHERE billing_id like \""+dcustomer.account_code+"\"";
                */       
                sql = "UPDATE informix.tblAccBillingInfo SET(method,autopay_code,autopay_bank)=("+
                       paymethod+",\""+c+"\",\""+n+"\") WHERE billing_id=\""+dcustomer.account_code+"\"";
            }
            else{
                return;
            }
            symantec.itools.db.pro.Request rq = FUMs.request();
            rq.setSQL(sql);
            rq.executeRequest();
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
            return;
        }
    }

    boolean setbasic(String code){
        boolean result=false;
		try {
		    symantec.itools.db.pro.Request informix_departmentRequest = 
		            new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    String sql="SELECT * FROM informix.tblcustomers WHERE account_code=\""+code+"\"";
		    informix_departmentRequest.setSQL(sql);
		    informix_departmentRequest.setOptimisticConcurrency("All");
		    informix_departmentRequest.setInitialRecordPosition("First");
		    try {if (informix_department != null) informix_department.closeMultiView();}  
		    catch (SQLException e) {}
		    informix_department = new symantec.itools.db.pro.RelationView(informix_departmentRequest);
		    informix_department.setName("informix_department");
		    if(informix_department.first()){
    		    if(fetchData(dcustomer))
		          result=true;
    		}
    		else{
                new ErrorMessageBox(ECS.ecs,"注意: 没有客户.").show();
    		}
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
		return result;
    }
    boolean setprofile(String code){
        boolean result=true;
		return result;
    }
    boolean setbilling(String code){

        boolean result=false;
        return result;
    }
    boolean setcontactorList(String code){
        boolean result=false;
	    contactorList.clear();
	    contactorHashtable.clear();
	    try{
            String sql="select * from informix.tblcontper where account_code=\""+code+"\"";
		    symantec.itools.db.pro.Request informix_tblcontperRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_tblcontperRequest.setSQL(sql);
		    informix_tblcontperRequest.setOptimisticConcurrency("All");
		    informix_tblcontperRequest.setInitialRecordPosition("First");
		    symantec.itools.db.pro.RelationView informix_tblcontper = new symantec.itools.db.pro.RelationView(informix_tblcontperRequest);
		    informix_tblcontper.setName("informix_tblcontper");

		    symantec.itools.db.pro.AutoDetail informix_tbluserAutoDetail = new symantec.itools.db.pro.AutoDetail(informix_tblcontper,Password.customer);
		    informix_tbluserAutoDetail.setSQL("SELECT * FROM informix.tblusers WHERE user_id = ?");
		    informix_tbluserAutoDetail.join("user_id");
		    informix_tbluserAutoDetail.setOptimisticConcurrency("All");
		    informix_tbluserAutoDetail.setInitialRecordPosition("First");
		    informix_tbluserAutoDetail.setCardinality("One to Many");
		    symantec.itools.db.pro.RelationView informix_tbluser = new symantec.itools.db.pro.RelationView(informix_tbluserAutoDetail);
		    informix_tbluser.setName("informix_tbluser");

		    symantec.itools.db.pro.AutoDetail informix_tblcustAutoDetail = new symantec.itools.db.pro.AutoDetail(informix_tblcontper,Password.customer);
		    informix_tblcustAutoDetail.setSQL("SELECT * FROM informix.tblcustomers WHERE account_code = ?");
		    informix_tblcustAutoDetail.join("account_code");
		    informix_tblcustAutoDetail.setOptimisticConcurrency("All");
		    informix_tblcustAutoDetail.setInitialRecordPosition("First");
		    informix_tblcustAutoDetail.setCardinality("One to Many");
		    symantec.itools.db.pro.RelationView informix_tblcust = new symantec.itools.db.pro.RelationView(informix_tblcustAutoDetail);
		    informix_tblcust.setName("informix_tblcust");

            if(informix_tblcontper.first()){
                String str1=null;
                String str2="";
                str1=informix_tblcontper.getString("user_id");
                if(informix_tbluser.first()&&informix_tblcust.first()){
                    str1+=","+informix_tbluser.getString("name");
                    str2+=informix_tbluser.getString("title")+","+informix_tblcust.getString("account_name");
                    String str=informix_tbluser.getString("comm_mode").trim();
                    str=(String)Person.htCommMode.get(str);
                    str2+=","+str;
                    if(str.equals("mail")){
                        str="postal_code";
                    }
                    str2+=","+informix_tbluser.getString(str);
                }
                else{
                    new ErrorMessageBox(ECS.ecs,"错误: 联系人("+str1+")资料错误.").show();
                }
                contactorList.addItem(str1);
                contactorHashtable.put(str1.substring(0,str1.indexOf(",")),str2);
                while(informix_tblcontper.next()){
                    str1=null;
                    str2="";
                    str1=informix_tblcontper.getString("user_id");
                    if(informix_tbluser.first()&&informix_tblcust.first()){
                        str1+=","+informix_tbluser.getString("name");
                        str2+=informix_tbluser.getString("title")+","+informix_tblcust.getString("account_name");
                        String str=informix_tbluser.getString("comm_mode").trim();
                        str=(String)Person.htCommMode.get(str);
                        str2+=","+str;
                        if(str.equals("mail")){
                            str="postal_code";
                        }
                        str2+=","+informix_tbluser.getString(str);
                    }
                    else{
                        new ErrorMessageBox(ECS.ecs,"错误: 联系人("+str1+")资料错误.").show();
                    }
                    contactorList.addItem(str1);
                    contactorHashtable.put(str1.substring(0,str1.indexOf(",")),str2);
                }
                contactorList.select(0);
			    contactorList_ListSelect(null);
            }
            else{
                /* Deleted by Deng Lin 1998-11-26 10:00
                new ErrorMessageBox(ECS.ecs,"注意: 找不到联系人.").show();
                */
            }

            result=true;
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
        return result;
    }
    void setPayMethod(String billing_id){
	    try{
            String sql="select method,autopay_code,autopay_bank from tblAccBillingInfo where billing_id=\""+billing_id+"\"";
		    symantec.itools.db.pro.Request rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    rq.setSQL(sql);
		    rq.setOptimisticConcurrency("All");
		    rq.setInitialRecordPosition("First");
		    symantec.itools.db.pro.RelationView rv = new symantec.itools.db.pro.RelationView(rq);
		    rv.setName("rv");
		    if(rv!=null&&rv.first()){
		        String method=rv.getString("method");
		        if(method!=null){
		            int i;
		            i=rv.getInt("method");
		            if(i==2){
                        radioButtoncash.setState(true);
                        radioButtonAutopay.setState(false);
                        t_bankcode.setText("");
                        t_bankname.setText("");
                        radioButtoncash_Action(null);
    	            }
		            else if(i==3){
                        radioButtoncash.setState(false);
                        radioButtonAutopay.setState(true);
                        String str=rv.getString("autopay_code");
                        if(str==null){
                            str="";
                        }
                        t_bankcode.setText(str);
                        str=rv.getString("autopay_bank");
                        if(str==null){
                            str="";
                        }
                        t_bankname.setText(str);
		            }
		            else{
		            }
		        }
		        else{
		        }
		    }
		    else{

		    }
		}
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
    }
    boolean setnetworkuserList(String code){
        boolean result=false;
        return result;
    }
    boolean setdepartmentList(String code){
        boolean result=true;
        return result;
    }
    public boolean contactorListaddItem(String str1,String str2){
        String str=null;
        int num=contactorList.countItems();
        int loc=-1;
        for(int i=0;i<num;i++){
            str=contactorList.getItem(i);
            if(str.equals(str1)){
                loc=i;
                i=num;
            }
        }
        if(loc>-1){
            contactorHashtable.remove(str1.substring(0,str1.indexOf(",")));
            contactorHashtable.put(str1.substring(0,str1.indexOf(",")),str2);
            contactorList.select(loc);
        }
        else{
            contactorHashtable.put(str1.substring(0,str1.indexOf(",")),str2);
            contactorList.addItem(str1);
            int index=contactorList.countItems();
            contactorList.select(index-1);
        }
		contactorList_ListSelect(null);
        contactorAdjust();

        return true;
    }
    public boolean networkuserListaddItem(String str){
        return true;
    }
    public boolean departmentListaddItem(String str){
        return true;
    }
    public boolean contactorListdeleteItem(){
        int index=contactorList.getSelectedIndex();
        String str=contactorList.getSelectedItem();
        contactorList.delItem(index);
        contactorHashtable.remove(str.substring(0,str.indexOf(",")));
        if(index>=contactorList.countItems()){
            index=index-1;
        }
        contactorList.select(index);
        contactorAdjust();

        return true;
    }
    public boolean contactorListdeleteItem(String id){
        int num=contactorList.countItems();
        for(int i=0;i<num;i++){
            String temp,str=contactorList.getItem(i);
            str=str.substring(0,str.indexOf(","));
            temp=str;
            if(str!=null){
                temp=str.trim();
            }
            if(id!=null){
                id=id.trim();
            }
            if(id.equals(temp)){
                contactorList.delItem(i);
                contactorHashtable.remove(temp);
                contactorAdjust();
                return true;
            }
        }
        contactorAdjust();
        return false;
    }

    public boolean networkuserListdeleteItem(){
        return true;
    }
    public boolean departmentListdeleteItem(){
        return true;
    }
    public boolean networkuserListdeleteItem(String id){
        return true;
    }
    public boolean departmentListdeleteItem(String id){
        return true;
    }
    public boolean billingaddItem(String str){
        return true;
    }
    public boolean billingdelete(){
        return true;
    }
    public void setparentType(int type){
        parentType=type;
    }

    boolean setECSPanel(Component comp){
        if(parentType==Company.ADD){
            ECS.setcustomerAddPanel(comp);
        }
        else if(parentType==Company.EDIT){
            ECS.setcustomerEditPanel(comp);
        }
        else if(parentType==Company.DELETE){
            ECS.setcustomerDeletePanel(comp);
        }
        else{
            return false;
        }
        return true;

    }


	//{{DECLARE_CONTROLS
	symantec.itools.awt.TabPanel tabPanel1;
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel3;
	java.awt.List contactorList;
	java.awt.Button contactorAdd;
	java.awt.Button contactorEdit;
	java.awt.Button contactorDelete;
	java.awt.Label label4;
	java.awt.Label label3;
	java.awt.Label label2;
	java.awt.Label label5;
	symantec.itools.db.awt.TextField department;
	symantec.itools.db.awt.TextField title;
	symantec.itools.db.awt.TextField comm_content;
	symantec.itools.db.awt.TextField comm_mode;
	java.awt.Checkbox radioButtoncash;
	CheckboxGroup Group1;
	java.awt.Checkbox radioButtonAutopay;
	java.awt.Label labelbankcode;
	java.awt.Label labelbankname;
	java.awt.TextField t_bankcode;
	java.awt.TextField t_bankname;
	java.awt.Button b_sure;
	java.awt.Button b_cancel;
	java.awt.Button b_help;
	symantec.itools.awt.BorderPanel borderPanel1;
	java.awt.TextField create_opr;
	java.awt.Label topLabel;
	java.awt.Label label10;
	java.awt.TextField create_date;
	java.awt.TextField modify_date;
	java.awt.Label label9;
	java.awt.Label label11;
	java.awt.TextField modify_opr;
	java.awt.Label label12;
	java.awt.Button b_retrieve;
	//}}
    int parentType;
    boolean isDelete=false;
    boolean isBasicNew;
    boolean isAdd;
    boolean isProfileNew;
    boolean isBasicModified;
    boolean isProfileModified;
    boolean isExistBillingAccount;
    String accountcode, accountname, parent_accountcode;
    RegService rs;
    Basic parent=null;
    String start_date;
    Person person;
    DCustomers dcustomer;
    Hashtable contactorHashtable;
    symantec.itools.db.pro.RelationView informix_department = null;
    symantec.itools.db.pro.RelationView informix_users = null;
    symantec.itools.db.pro.RelationView informix_contpers = null;
    symantec.itools.db.pro.RelationView informix_custHier = null;

    int paymethod=3;

	//****************************************
	
	void find(String name){
	    if(name!=null){
	        name=name.trim();
	        if(name.length()==0){
	            name=null;
	        }
	    }
	    if(name==null){
	        return;
	    }
		String sql="select account_code,account_name,city,address from tblCustomers ";
		sql+=" WHERE record_class=\"b\" AND account_code IN (";
		sql+=" SELECT account_b FROM tblcustHier WHERE relationship=\"b\" AND account_a IN (";
		sql+=" SELECT account_b FROM tblcustHier WHERE relationship=\"d\" AND account_a=\""+parent_accountcode+"\"))";
        try {
    	    symantec.itools.db.pro.Request rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    		rq.setSQL(sql);
    		rq.setOptimisticConcurrency("All");
    		rq.setInitialRecordPosition("First");
    		symantec.itools.db.pro.RelationView rv = new symantec.itools.db.pro.RelationView(rq);
    		rv.setName("rv");
    		boolean found=false;
    		if(rv.first()){
    		    String s_code,s_name,s_city,s_address;
                Component th=this;
                while(!(th instanceof Frame)){
                    th=th.getParent();
                }
    	    	BillingFind bf=new BillingFind((Frame)th,this,true);
    		    do {
        		    s_name=rv.getString("account_name").trim();
        		    if (FUMs.wildSearch(s_name, name)) {
               		    s_city=rv.getString("city").trim();
                		s_address=rv.getString("address").trim();
                		s_code=rv.getString("account_code").trim();
                		bf.addItem(s_code,s_name,s_city,s_address);
                		found = true;
                	}
        	    } while(rv.next());
        		if (found) bf.show();
	        }
	    }
	    catch (symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	}

	public void doRefresh() {
	    bRetrieve_Clicked(null);
	}
	//*********************************
}

