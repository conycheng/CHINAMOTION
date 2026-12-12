/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.lang.Math;
import java.awt.*;
import symantec.itools.db.pro.*;
import java.util.*;
import symjava.sql.*;

public class Company extends Panel implements Basic{
	void tabPanel1_Action(Event event) {
		// to do: place event handler code here.
		show();
	}

	void accountName_EnterHit(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

        //find(account_name.getText().trim());

		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void accountName_LostFocus(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

        //find(account_name.getText().trim());

		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void billingEdit_Clicked(Event event) {
	    Billing billingedit;
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

		String code=billing.getText().trim();
		if(code.length()>0){
    	    billingedit=new Billing(this,informix_users);
    	    if(billingedit.init(code)){
    	        billingedit.setparent(this,accountcode);
    	        billingedit.settopLabel("编辑客户帐号");
    	        billingedit.setparentType(parentType);
    	        if(setECSPanel(billingedit)){
    	        }
    	        else{
    	        }
    	    }
    	}
    	else{
    	}
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void departmentDelete_Clicked(Event event) {
	    /*
        Department departmentEdit=null;
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

		    String code=departmentList.getSelectedItem();
		    if(code!=null){
		        code=code.substring(0,code.indexOf(","));
		    }
		    if(code!=null){
    	        departmentEdit=new Department();
    	        if(departmentEdit.init(code)){
    	            departmentEdit.setparent(this,accountcode);
    	            departmentEdit.settopLabel("删除部门表格");
    	            departmentEdit.setparentType(parentType);
    	            departmentEdit.setisDelete(true);
    	            if(setECSPanel(departmentEdit)){

    	            }
    	            else{

    	            }
    	        }
    	    }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
		*/
	}

	void departmentEdit_Clicked(Event event) {
	    /*
        Department departmentEdit=null;
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

		    String code=departmentList.getSelectedItem();
		    if(code!=null){
		        code=code.substring(0,code.indexOf(","));
		    }
		    if(code!=null){
    	        departmentEdit=new Department();
    	        if(departmentEdit.init(code)){
    	            departmentEdit.setparent(this,accountcode);
    	            departmentEdit.settopLabel("编辑部门表格");
    	            departmentEdit.setparentType(parentType);
    	            if(setECSPanel(departmentEdit)){

    	            }
    	            else{

    	            }
    	        }
    	    }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
		*/
	}

	void departmentAdd_Clicked(Event event) {
	    /*
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

        Department departmentAdd=null;

		departmentAdd=new Department();
		departmentAdd.setisBasicNew(true);
		departmentAdd.setisExistBillingAccount(false);
		departmentAdd.setparent(this,accountcode);
		departmentAdd.settopLabel("增加部门表格");
        departmentAdd.setparentType(parentType);
        if(setECSPanel(departmentAdd)){

        }
        else{

        }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
		*/
	}

	void networkuserList_DblClicked(Event event) {
	}

	void networkDelete_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

   	    try{
		    String userid=networkuserList.getSelectedItem();
		    String nw_id=userid.substring(userid.indexOf(",")+1,userid.length());
		    userid=userid.substring(0,userid.indexOf(","));
    	    symantec.itools.db.pro.Request rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    	    rq.setSQL("DELETE FROM tblUsers WHERE user_id=\""+userid+"\"");
    	    rq.executeRequest();
    	    Person.deleteuser(nw_id);
            new ErrorMessageBox(ECS.ecs,"网络用户删除成功").show();
            setnetworkuserList(accountcode);
    	} catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
       	    return;
       	}

		/* Deleted by Deng Lin 1999-03-23 15:00
		person=new Person(informix_users);
		person.setparent(this,accountcode,accountname);
		person.setisContactor(false);
		person.setisNew(false);
		person.setisAdd(false);
		person.setisDelete(true);
		String userid=networkuserList.getSelectedItem();
		userid=userid.substring(0,userid.indexOf(","));
		if(person.init(userid)){
		    person.settopLabel("删除网络用户");
    	    person.setparentType(parentType);
    	    if(setECSPanel(person)){

    	    }
    	    else{

    	    }
		}
		else{
            Component th=this;
            while(!(th instanceof Frame)){
                th=th.getParent();
            }
            new ErrorMessageBox(ECS.ecs,"错误: 打开用户时发生错误.", networkuserDelete).show();
		    //person.dispose();
		}
		*/
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void networkuserEdit_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

		person=new Person(informix_users);
		person.setparent(this,accountcode,accountname);
		person.setisContactor(false);
		person.setisNew(false);
		person.setisAdd(false);
		String userid=networkuserList.getSelectedItem();
		userid=userid.substring(0,userid.indexOf(","));
		if(person.init(userid)){
		    person.settopLabel("编辑网络用户");
    	    person.setparentType(parentType);
    	    if(setECSPanel(person)){

    	    }
    	    else{

    	    }
		}
		else{
            new ErrorMessageBox(ECS.ecs,"错误: 打开用户时发生错误.", networkuserEdit).show();
		    //person.dispose();
		}
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void networkuserAdd_Clicked(Event event) {

		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		person=new Person(informix_users);
		person.setparent(this,accountcode,accountname);
		person.setisContactor(false);
		person.setisNew(true);
		person.setisAdd(true);
		person.settopLabel("增加网络用户");
    	person.setparentType(parentType);
    	if(setECSPanel(person)){

    	}
    	else{

    	}
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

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
                new ErrorMessageBox(ECS.ecs,"错误: 打开联络人时发生错误.", contactorDelete).show();

    	    }
		}
		else{
            new ErrorMessageBox(ECS.ecs,"错误: 打开联络人时发生错误.", contactorDelete).show();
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
                new ErrorMessageBox(ECS.ecs,"错误: 打开联络人时发生错误.", contactorEdit).show();

    	    }
		}
		else{
            new ErrorMessageBox(ECS.ecs,"错误: 打开联络人时发生错误.", contactorEdit).show();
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
            new ErrorMessageBox(ECS.ecs,"错误: 加新联络人时发生错误.",contactorAdd).show();
   	    }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void contactorList_ListSelect(Event event) {

        String str=contactorList.getSelectedItem();
        str=str.substring(0,str.indexOf(","));
        str=(String)contactorHashtable.get(str);
        title.setText(str.substring(0,str.indexOf(",")));
        str=str.substring(str.indexOf(",")+1);
        department.setText(str.substring(0,str.indexOf(",")));
        str=str.substring(str.indexOf(",")+1);
        comm_mode.setText(str.substring(0,str.indexOf(",")));
        str=str.substring(str.indexOf(",")+1);
        comm_content.setText(str);
	}

	void bHelp_Clicked(Event event) {
	    show();
	}

	void bCancel_Clicked(Event event) {
	    if(parentType==ADD){
		    //service_date.setText("");
		    account_code.disable();
		    account_code.setText("");
		    account_code1.disable();
		    account_code1.setText("");
		    account_name.enable();
		    account_name.setEditable(true);
		    account_name.setText("");
		    account_eng_name.setText("");
		    address.setText("");
		    com_address.setText("");
		    postalcode.setText("");
		    legal_person.setText("");
		    legal_person_tel.setText("");
		    legal_person_fax.setText("");
		    contact_man.setText("");
		    contact_man_tel.setText("");
		    contact_man_fax.setText("");
		    //cus_code.setText("");
		    radioButton1.setState(true);
		    radioButton01.setState(true);
		    corp_licence_no.setText("");
		    corp_id.setText("");
		    machining_corp_id.setText("");
		    declare_corp_id.setText("");

		    receive_date.setText("");
		    receive_opr.setText("");
		    resume_date.setText("");
		    resume_opr.setText("");
		    suspend_date.setText("");
		    suspend_opr.setText("");
		    network_id.setText("");
		    network_pwd.disable();
		    network_pwd.setText("");
		    email.setText("");
		    edi_serial_no.setText("");
		    software_serial_no.setText("");
		    inst_id.setText("");

	        num_employee.setText("");
            revenue.setText("");
	        ytd_revenue.setText("");
	        business_desc.setText("");
	        ytd_margin.setText("");
	        contactorList.clear();
	        contactorEdit.disable();
            billing.setText("");
	        departmentList.clear();
        	billingEdit.enable();
        	//networkuserAdd.enable();
        	networkuserAdd.disable();
        	networkuserEdit.disable();
        	networkuserDelete.disable();
        	departmentAdd.disable();
        	departmentEdit.disable();
        	departmentDelete.disable();

        	networkuserList.clear();
        	//contactorAdd.enable();
        	contactorAdd.disable();
        	contactorDelete.disable();
        	department.setText("");
        	title.setText("");
        	comm_content.setText("");
        	comm_mode.setText("");
        	b_retrieve.disable();
         	create_opr.setText("");
        	modify_opr.setText("");
        	create_date.setText("");
        	modify_date.setText("");
	    	//tabPanel1.removeTabPanel(2);
	    	//tabPanel1.removeTabPanel(3);
	    	//tabPanel1.remove(keyPressManagerPanel3);
	    	tabPanel1.remove(keyPressManagerPanel4);
     		tabPanel1.showTabPanel(0);

            dcustomer=new DCustomers();
            dcustomer_profile=new DCustomer_Profile();
            contactorHashtable.clear();
            setisBasicNew(true);
            setisProfileNew(true);
            account_name.requestFocus();
	    }
	    else if(parentType==EDIT){
            ECS.removecustomerEditPanel();
	    }
	    else if(parentType==DELETE){
	        ECS.removecustomerDeletePanel();
	    }
	}
	void bRetrieve_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

		try {
		    informix_company.restartMultiView();
		    if(informix_company.first()){
    		    if(fetchData(dcustomer)){
    		        if(setData(dcustomer)){
    		        }
    		    }
    		}
    		else{
                new ErrorMessageBox(ECS.ecs, "注意: 没有客户.",b_retrieve).show();
    		}
		    informix_users.restartMultiView();
		    informix_companyProfile.restartMultiView();
		    if(informix_companyProfile.first()){
		        if(fetchData(dcustomer_profile)){
		            if(setData(dcustomer_profile)){
		            }
		        }
		    }
		    else{
                new ErrorMessageBox(ECS.ecs,"注意: 没有客户.",b_retrieve).show();
		    }
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs, "错误: " + e.getMessage(),b_retrieve).show();
		}

		if(setcontactorList(accountcode)){
		}
		if(setbilling(accountcode)){
		}
		if(setnetworkuserList(accountcode)){
		}
		if(setdepartmentList(accountcode)){
		}
		nwuserAdjust();
		contactorAdjust();
        //new ErrorMessageBox(ECS.ecs,"Finish!").show();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void bSure_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

        if(isDelete){
            if(deleteCustomer(accountcode)){
                parent.deleteItem();
    		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
                new ErrorMessageBox(ECS.ecs,"成功删除.",b_sure).show();
                bCancel_Clicked(null);
                return;
            }
		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
            new ErrorMessageBox(ECS.ecs,"错误: 删除失败.",b_sure).show();
            return;
        }
        if(!getData(dcustomer)){
		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
            //new ErrorMessageBox(ECS.ecs,"错误: 重取客户时发生错误").show();
            return;
        }
        getData(dcustomer_profile);
		if(isBasicNew){
		    if(insert(dcustomer)){
		        b_retrieve.enable();
		        accountcode=dcustomer.account_code;
		        accountname=dcustomer.account_name;
		        int index=tabPanel1.getCurrentPanelNdx();
		        //tabPanel1.add(keyPressManagerPanel3);
		        tabPanel1.add(keyPressManagerPanel4);

        		contactorList.reshape(12,27,144,84);
		        networkuserList.reshape(180,135,156,110);
        		departmentList.reshape(360,135,156,110);
		        tabPanel1.showTabPanel(index);
		        setisBasicNew(false);
		        b_cancel.setLabel("新增");
		        if(!createinformix_usersRelationView(accountcode)){
		            contactorAdd.disable();
		            contactorEdit.disable();
		            contactorDelete.disable();
		            networkuserAdd.disable();
		            networkuserEdit.disable();
		            networkuserDelete.disable();
    		    }


		    }
		    else{

		        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
		        return;
		    }
		}
		else{
		    update(dcustomer);
		}
		if(isProfileNew){
		    if(insert(dcustomer_profile)){
		        setisProfileNew(false);
		    }
		}
		else
		{
		    update(dcustomer_profile);
		}
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

    void contactorAdjust() {
        if (contactorList.countItems()<=0) {
            //( Added by Dlin 1999-01-14 17:00
            contactorAdd.disable();
            //)
            contactorDelete.disable();
            contactorEdit.disable();
        }
        else {
            //contactorDelete.enable();
            //contactorEdit.enable();
            contactorDelete.disable();
            contactorEdit.disable();
        }
    }

    void nwuserAdjust() {
        if (networkuserList.countItems()<=0) {
            networkuserDelete.disable();
            networkuserEdit.disable();
        }
        else {
            networkuserDelete.enable();
            //networkuserEdit.enable();
            networkuserEdit.disable();
        }
    }

	public Company(CustomerEdit parent) {
	    ECS.ecs.add(this);
        this.parent=parent;

		//{{INIT_CONTROLS
		setLayout(null);
		addNotify();
		resize(576,423);
		setBackground(new Color(12632256));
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
		topLabel = new java.awt.Label(" 新增客户表格",Label.CENTER);
		topLabel.reshape(0,12,156,24);
		topLabel.setFont(new Font("Dialog", Font.BOLD, 18));
		borderPanel1.add(topLabel);
		create_opr = new java.awt.TextField();
		create_opr.setEditable(false);
		create_opr.reshape(228,0,96,20);
		create_opr.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(create_opr);
		create_opr.disable();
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
		tabPanel1 = new symantec.itools.awt.TabPanel();
		tabPanel1.setLayout(null);
		tabPanel1.reshape(12,60,552,336);
		add(tabPanel1);
		{
			java.lang.String[] tempString = new java.lang.String[4];
			tempString[0] = new java.lang.String("基本资料");
			tempString[1] = new java.lang.String("管理信息");
			tempString[2] = new java.lang.String("公司简介");
			tempString[3] = new java.lang.String("附属资料");
			tabPanel1.setPanelLabels(tempString);
		}
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(12,33,528,292);
		tabPanel1.add(keyPressManagerPanel1);
		account_nameLabel = new java.awt.Label("企业中文名称:",Label.RIGHT);
		account_nameLabel.reshape(16,3,76,24);
		account_nameLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(account_nameLabel);
		account_name = new symantec.itools.db.awt.TextField();
		account_name.reshape(92,3,308,20);
		account_name.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(account_name);
		account_eng_namelabel = new java.awt.Label("企业英文名称:",Label.RIGHT);
		account_eng_namelabel.reshape(12,27,76,24);
		account_eng_namelabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(account_eng_namelabel);
		account_eng_name = new symantec.itools.db.awt.TextField();
		account_eng_name.reshape(92,27,312,20);
		account_eng_name.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(account_eng_name);
		addresslabel = new java.awt.Label("企业地址:",Label.RIGHT);
		addresslabel.reshape(12,51,80,24);
		addresslabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(addresslabel);
		address = new symantec.itools.db.awt.TextField();
		address.reshape(92,51,424,20);
		address.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(address);
		com_addresslabel1 = new java.awt.Label("通信地址:",Label.RIGHT);
		com_addresslabel1.reshape(12,75,76,24);
		com_addresslabel1.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(com_addresslabel1);
		com_address = new symantec.itools.db.awt.TextField();
		com_address.reshape(92,75,292,20);
		com_address.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(com_address);
		postalcodeLabel = new java.awt.Label("邮编:");
		postalcodeLabel.reshape(388,75,28,24);
		postalcodeLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(postalcodeLabel);
		postalcode = new symantec.itools.db.awt.TextField();
		postalcode.reshape(420,75,96,20);
		postalcode.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(postalcode);
		legal_personlabel = new java.awt.Label("法定代表人:",Label.RIGHT);
		legal_personlabel.reshape(12,99,76,20);
		legal_personlabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(legal_personlabel);
		legal_person = new symantec.itools.db.awt.TextField();
		legal_person.reshape(92,99,96,20);
		legal_person.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(legal_person);
		legal_person_tellabel = new java.awt.Label("电话:",Label.RIGHT);
		legal_person_tellabel.reshape(192,99,32,20);
		legal_person_tellabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(legal_person_tellabel);
		legal_person_tel = new symantec.itools.db.awt.TextField();
		legal_person_tel.reshape(228,99,116,20);
		legal_person_tel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(legal_person_tel);
		legal_person_faxlabel = new java.awt.Label("传真:",Label.RIGHT);
		legal_person_faxlabel.reshape(344,99,32,20);
		legal_person_faxlabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(legal_person_faxlabel);
		legal_person_fax = new symantec.itools.db.awt.TextField();
		legal_person_fax.reshape(380,99,132,20);
		legal_person_fax.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(legal_person_fax);
		contact_manlabel = new java.awt.Label("联系人:",Label.RIGHT);
		contact_manlabel.reshape(36,123,56,20);
		contact_manlabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(contact_manlabel);
		contact_man = new symantec.itools.db.awt.TextField();
		contact_man.reshape(92,123,96,20);
		contact_man.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(contact_man);
		contact_man_tellabel = new java.awt.Label("电话:",Label.RIGHT);
		contact_man_tellabel.reshape(192,123,32,20);
		contact_man_tellabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(contact_man_tellabel);
		contact_man_tel = new symantec.itools.db.awt.TextField();
		contact_man_tel.reshape(228,123,116,20);
		contact_man_tel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(contact_man_tel);
		contact_man_faxlabel = new java.awt.Label("传真:",Label.RIGHT);
		contact_man_faxlabel.reshape(344,123,32,20);
		contact_man_faxlabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(contact_man_faxlabel);
		contact_man_fax = new symantec.itools.db.awt.TextField();
		contact_man_fax.reshape(380,123,132,20);
		contact_man_fax.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(contact_man_fax);
		cus_codelabel = new java.awt.Label("主管海关:",Label.RIGHT);
		cus_codelabel.reshape(36,147,56,20);
		cus_codelabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(cus_codelabel);
		cus_code = new java.awt.Choice();
		keyPressManagerPanel1.add(cus_code);
		cus_code.reshape(92,147,96,21);
		declare_typelabel = new java.awt.Label("类型:",Label.RIGHT);
		declare_typelabel.reshape(204,147,28,20);
		declare_typelabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(declare_typelabel);
		Group1 = new CheckboxGroup();
		radioButton1 = new java.awt.Checkbox("自理报关", Group1, true);
		radioButton1.reshape(236,151,76,16);
		keyPressManagerPanel1.add(radioButton1);
		radioButton2 = new java.awt.Checkbox("代理报关", Group1, false);
		radioButton2.reshape(312,151,72,16);
		keyPressManagerPanel1.add(radioButton2);
		radioButton3 = new java.awt.Checkbox("其它", Group1, false);
		radioButton3.reshape(388,151,48,12);
		keyPressManagerPanel1.add(radioButton3);
		rect1 = new symantec.itools.awt.shape.Rect();
		rect1.reshape(232,147,216,24);
		keyPressManagerPanel1.add(rect1);
		corp_kindlabel = new java.awt.Label("企业性质:",Label.RIGHT);
		corp_kindlabel.reshape(36,179,56,20);
		corp_kindlabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(corp_kindlabel);
		Group2 = new CheckboxGroup();
		radioButton01 = new java.awt.Checkbox("国营企业", Group2, true);
		radioButton01.reshape(100,183,68,16);
		keyPressManagerPanel1.add(radioButton01);
		radioButton02 = new java.awt.Checkbox("合作企业", Group2, false);
		radioButton02.reshape(176,183,72,12);
		keyPressManagerPanel1.add(radioButton02);
		radioButton03 = new java.awt.Checkbox("合资企业", Group2, false);
		radioButton03.reshape(252,183,68,12);
		keyPressManagerPanel1.add(radioButton03);
		radioButton04 = new java.awt.Checkbox("独资企业", Group2, false);
		radioButton04.reshape(328,183,72,12);
		keyPressManagerPanel1.add(radioButton04);
		radioButton05 = new java.awt.Checkbox("集体企业", Group2, false);
		radioButton05.reshape(100,199,68,12);
		keyPressManagerPanel1.add(radioButton05);
		radioButton06 = new java.awt.Checkbox("私营企业", Group2, false);
		radioButton06.reshape(176,199,68,12);
		keyPressManagerPanel1.add(radioButton06);
		radioButton08 = new java.awt.Checkbox("报关行", Group2, false);
		radioButton08.reshape(252,199,60,12);
		keyPressManagerPanel1.add(radioButton08);
		radioButton09 = new java.awt.Checkbox("其它", Group2, false);
		radioButton09.reshape(328,199,60,10);
		keyPressManagerPanel1.add(radioButton09);
		rect2 = new symantec.itools.awt.shape.Rect();
		rect2.reshape(96,179,308,36);
		keyPressManagerPanel1.add(rect2);
		corp_licence_nolabel = new java.awt.Label("营业执照号码:",Label.RIGHT);
		corp_licence_nolabel.reshape(8,219,84,20);
		corp_licence_nolabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(corp_licence_nolabel);
		corp_licence_no = new symantec.itools.db.awt.TextField();
		corp_licence_no.reshape(92,219,424,20);
		corp_licence_no.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(corp_licence_no);
		corp_idlabel = new java.awt.Label("海关注册编码:",Label.RIGHT);
		corp_idlabel.reshape(8,243,84,20);
		corp_idlabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(corp_idlabel);
		corp_id = new symantec.itools.db.awt.TextField();
		corp_id.reshape(92,243,148,20);
		corp_id.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(corp_id);
		machining_corp_idlabel = new java.awt.Label("加工企业海关编码:",Label.RIGHT);
		machining_corp_idlabel.reshape(256,243,108,20);
		machining_corp_idlabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(machining_corp_idlabel);
		machining_corp_id = new symantec.itools.db.awt.TextField();
		machining_corp_id.reshape(368,243,148,20);
		machining_corp_id.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(machining_corp_id);
		declare_corp_idlabel = new java.awt.Label("电子报关企业编号:",Label.RIGHT);
		declare_corp_idlabel.reshape(8,267,100,20);
		declare_corp_idlabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(declare_corp_idlabel);
		declare_corp_id = new symantec.itools.db.awt.TextField();
		declare_corp_id.reshape(116,267,400,20);
		declare_corp_id.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(declare_corp_id);
		account_codeLabel = new java.awt.Label("编号:",Label.RIGHT);
		account_codeLabel.reshape(436,3,32,20);
		account_codeLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(account_codeLabel);
		account_code = new symantec.itools.db.awt.TextField();
		account_code.reshape(408,27,108,20);
		account_code.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(account_code);
		keyPressManagerPanel2 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel2.setLayout(null);
		keyPressManagerPanel2.reshape(12,33,528,292);
		tabPanel1.add(keyPressManagerPanel2);
		receive_datelabel = new java.awt.Label("收表日期:");
		receive_datelabel.reshape(16,27,48,20);
		keyPressManagerPanel2.add(receive_datelabel);
		receive_date = new symantec.itools.db.awt.FormattedTextField();
		receive_date.reshape(76,27,184,24);
		keyPressManagerPanel2.add(receive_date);
		receive_oprlabel = new java.awt.Label("收表责任人:");
		receive_oprlabel.reshape(276,27,64,20);
		keyPressManagerPanel2.add(receive_oprlabel);
		receive_opr = new java.awt.TextField();
		receive_opr.reshape(344,27,164,20);
		keyPressManagerPanel2.add(receive_opr);
		resume_datelabel = new java.awt.Label("开通日期:");
		resume_datelabel.reshape(16,55,56,20);
		keyPressManagerPanel2.add(resume_datelabel);
		resume_date = new java.awt.TextField();
		resume_date.reshape(76,55,188,20);
		keyPressManagerPanel2.add(resume_date);
		resume_oprlabel = new java.awt.Label("开通责任人:");
		resume_oprlabel.reshape(276,55,64,20);
		keyPressManagerPanel2.add(resume_oprlabel);
		resume_opr = new java.awt.TextField();
		resume_opr.reshape(344,55,160,20);
		keyPressManagerPanel2.add(resume_opr);
		suspend_datelabel = new java.awt.Label("撤销日期:");
		suspend_datelabel.reshape(16,79,56,20);
		keyPressManagerPanel2.add(suspend_datelabel);
		suspend_date = new java.awt.TextField();
		suspend_date.reshape(76,79,188,20);
		keyPressManagerPanel2.add(suspend_date);
		suspend_oprlabel = new java.awt.Label("撤销责任人:");
		suspend_oprlabel.reshape(276,79,64,20);
		keyPressManagerPanel2.add(suspend_oprlabel);
		suspend_opr = new java.awt.TextField();
		suspend_opr.reshape(344,79,164,20);
		keyPressManagerPanel2.add(suspend_opr);
		network_idlabel = new java.awt.Label("网络用户名:");
		network_idlabel.reshape(4,135,68,20);
		keyPressManagerPanel2.add(network_idlabel);
		network_id = new java.awt.TextField();
		network_id.reshape(76,135,96,20);
		keyPressManagerPanel2.add(network_id);
		network_pwdlabel = new java.awt.Label("密码:");
		network_pwdlabel.reshape(176,135,28,20);
		keyPressManagerPanel2.add(network_pwdlabel);
		network_pwd = new java.awt.TextField();
		network_pwd.reshape(208,135,92,20);
		keyPressManagerPanel2.add(network_pwd);
		emaillabel = new java.awt.Label("电子邮件地址:");
		emaillabel.reshape(4,187,80,20);
		keyPressManagerPanel2.add(emaillabel);
		email = new java.awt.TextField();
		email.reshape(84,187,172,20);
		keyPressManagerPanel2.add(email);
		edi_serial_nolabel = new java.awt.Label("EDI序列号:");
		edi_serial_nolabel.reshape(284,187,56,20);
		keyPressManagerPanel2.add(edi_serial_nolabel);
		edi_serial_no = new java.awt.TextField();
		edi_serial_no.reshape(348,187,156,20);
		keyPressManagerPanel2.add(edi_serial_no);
		software_serial_nolabel = new java.awt.Label("软件序列号:");
		software_serial_nolabel.reshape(12,231,68,20);
		keyPressManagerPanel2.add(software_serial_nolabel);
		software_serial_no = new java.awt.TextField();
		software_serial_no.reshape(84,231,176,20);
		keyPressManagerPanel2.add(software_serial_no);
		inst_idlabel = new java.awt.Label("软件安装编号:");
		inst_idlabel.reshape(268,227,76,20);
		keyPressManagerPanel2.add(inst_idlabel);
		inst_id = new java.awt.TextField();
		inst_id.reshape(348,227,156,20);
		keyPressManagerPanel2.add(inst_id);
		account_code1label = new java.awt.Label("用户编号:");
		account_code1label.reshape(304,135,56,20);
		keyPressManagerPanel2.add(account_code1label);
		account_code1 = new java.awt.TextField();
		account_code1.reshape(360,135,152,20);
		keyPressManagerPanel2.add(account_code1);
		mk_netuser = new java.awt.Checkbox("生成网络用户");
		mk_netuser.reshape(128,263,104,20);
		keyPressManagerPanel2.add(mk_netuser);
		mk_netini = new java.awt.Checkbox("生成网络配置文件(ini)");
		mk_netini.reshape(292,263,140,18);
		keyPressManagerPanel2.add(mk_netini);
		keyPressManagerPanel3 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel3.setLayout(null);
		keyPressManagerPanel3.reshape(12,33,528,292);
		tabPanel1.add(keyPressManagerPanel3);
		business_codeLabel = new java.awt.Label("业务分类:",Label.RIGHT);
		business_codeLabel.reshape(12,11,96,20);
		keyPressManagerPanel3.add(business_codeLabel);
		revenueLabel = new java.awt.Label("年度收入:",Label.RIGHT);
		revenueLabel.reshape(0,83,108,20);
		keyPressManagerPanel3.add(revenueLabel);
		ytd_marginLabel = new java.awt.Label("YTD Margin:",Label.RIGHT);
		ytd_marginLabel.reshape(240,47,120,20);
		keyPressManagerPanel3.add(ytd_marginLabel);
		ytd_revenueLabel = new java.awt.Label("YTD Revenue:",Label.RIGHT);
		ytd_revenueLabel.reshape(228,83,132,20);
		keyPressManagerPanel3.add(ytd_revenueLabel);
		business_descLabel = new java.awt.Label("业务简介");
		business_descLabel.reshape(12,119,96,20);
		keyPressManagerPanel3.add(business_descLabel);
		business_code = new java.awt.Choice();
		keyPressManagerPanel3.add(business_code);
		business_code.reshape(120,11,120,21);
		num_employee = new symantec.itools.db.awt.TextField();
		num_employee.reshape(120,47,120,20);
		keyPressManagerPanel3.add(num_employee);
		revenue = new symantec.itools.db.awt.TextField();
		revenue.reshape(120,83,120,20);
		keyPressManagerPanel3.add(revenue);
		ytd_margin = new symantec.itools.db.awt.TextField();
		ytd_margin.reshape(372,47,132,20);
		keyPressManagerPanel3.add(ytd_margin);
		ytd_revenue = new symantec.itools.db.awt.TextField();
		ytd_revenue.reshape(372,83,132,20);
		keyPressManagerPanel3.add(ytd_revenue);
		business_desc = new symantec.itools.db.awt.TextField();
		business_desc.reshape(24,143,480,108);
		keyPressManagerPanel3.add(business_desc);
		num_employeeLabel = new java.awt.Label("雇员人数:",Label.RIGHT);
		num_employeeLabel.reshape(0,47,108,20);
		keyPressManagerPanel3.add(num_employeeLabel);
		keyPressManagerPanel4 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel4.setLayout(null);
		keyPressManagerPanel4.reshape(12,33,528,292);
		tabPanel1.add(keyPressManagerPanel4);
		contactorList = new java.awt.List(0,false);
		keyPressManagerPanel4.add(contactorList);
		contactorList.reshape(12,23,144,84);
		contactorList.setFont(new Font("Dialog", Font.BOLD, 12));
		contactorAdd = new java.awt.Button("新增");
		contactorAdd.reshape(168,23,36,24);
		contactorAdd.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(contactorAdd);
		contactorEdit = new java.awt.Button("编辑");
		contactorEdit.reshape(216,23,36,24);
		contactorEdit.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(contactorEdit);
		contactorDelete = new java.awt.Button("删除");
		contactorDelete.reshape(264,23,36,24);
		contactorDelete.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(contactorDelete);
		label4 = new java.awt.Label("联络方式:");
		label4.reshape(324,59,72,24);
		label4.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(label4);
		label3 = new java.awt.Label("部门:",Label.RIGHT);
		label3.reshape(156,83,45,22);
		label3.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(label3);
		label2 = new java.awt.Label("头衔:",Label.RIGHT);
		label2.reshape(156,59,45,20);
		label2.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(label2);
		label5 = new java.awt.Label("联络人");
		label5.reshape(12,-1,60,24);
		label5.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(label5);
		department = new symantec.itools.db.awt.TextField();
		department.setEditable(false);
		department.reshape(204,83,108,20);
		department.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(department);
		department.disable();
		title = new symantec.itools.db.awt.TextField();
		title.setEditable(false);
		title.reshape(204,59,108,20);
		title.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(title);
		title.disable();
		comm_content = new symantec.itools.db.awt.TextField();
		comm_content.setEditable(false);
		comm_content.reshape(336,83,180,20);
		comm_content.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(comm_content);
		comm_content.disable();
		comm_mode = new symantec.itools.db.awt.TextField();
		comm_mode.setEditable(false);
		comm_mode.reshape(396,59,120,20);
		keyPressManagerPanel4.add(comm_mode);
		comm_mode.disable();
		billing = new symantec.itools.db.awt.TextField();
		billing.setEditable(false);
		billing.reshape(12,131,144,20);
		billing.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(billing);
		billing.disable();
		billingEdit = new java.awt.Button("服务登记");
		billingEdit.reshape(44,251,60,24);
		billingEdit.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(billingEdit);
		networkuserList = new java.awt.List(0,false);
		keyPressManagerPanel4.add(networkuserList);
		networkuserList.reshape(180,131,156,110);
		networkuserList.setFont(new Font("Dialog", Font.BOLD, 12));
		networkuserAdd = new java.awt.Button("新增 ");
		networkuserAdd.reshape(192,251,36,24);
		networkuserAdd.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(networkuserAdd);
		networkuserEdit = new java.awt.Button("编辑");
		networkuserEdit.reshape(240,251,36,24);
		networkuserEdit.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(networkuserEdit);
		networkuserDelete = new java.awt.Button("删除");
		networkuserDelete.reshape(288,251,36,24);
		networkuserDelete.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(networkuserDelete);
		departmentList = new java.awt.List(0,false);
		keyPressManagerPanel4.add(departmentList);
		departmentList.reshape(360,131,156,110);
		departmentList.setFont(new Font("Dialog", Font.BOLD, 12));
		departmentAdd = new java.awt.Button("新增");
		departmentAdd.reshape(372,251,36,24);
		departmentAdd.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(departmentAdd);
		departmentEdit = new java.awt.Button("编辑");
		departmentEdit.reshape(420,251,36,24);
		departmentEdit.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(departmentEdit);
		departmentDelete = new java.awt.Button("删除");
		departmentDelete.reshape(468,251,36,24);
		departmentDelete.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(departmentDelete);
		label6 = new java.awt.Label("帐号");
		label6.reshape(12,107,108,25);
		label6.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(label6);
		label7 = new java.awt.Label("网络用户");
		label7.reshape(180,107,72,24);
		label7.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(label7);
		label8 = new java.awt.Label("部门");
		label8.reshape(360,107,65,24);
		label8.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel4.add(label8);
		//}}

    	/*service_date.setMask("99/-99/-99");
		service_date.setText("");
        service_date.setEditable(false);*/

		disableNetworkuser();

        htb_buscode = new Hashtable(20);
	    symantec.itools.db.pro.RelationView tmp_rv;
	    String sql, sdate = null;
	    sql = "SELECT * FROM tblbustype";
	    try {
    	    tmp_rv = FUMs.request(sql);
	        if (tmp_rv != null && tmp_rv.first()) {
	            do {
	                String t1 = tmp_rv.getString("business_code").trim();
	                String t2 = tmp_rv.getString("business_type").trim();
	                htb_buscode.put(t1, t2);
	                business_code.addItem(t2);
    	        } while (tmp_rv.next());
    	    }
	        try {if (tmp_rv != null) tmp_rv.closeMultiView();} catch (symjava.sql.SQLException e) {}
	    }
		catch (symjava.sql.SQLException e) {}

		//tabPanel1.removeTabPanel(2);
		//tabPanel1.removeTabPanel(3);
	    //tabPanel1.remove(keyPressManagerPanel3);
	    tabPanel1.remove(keyPressManagerPanel4);
        tabPanel1.showTabPanel(0);

        dcustomer=new DCustomers();
        dcustomer_profile=new DCustomer_Profile();
        contactorHashtable=new Hashtable(5);

        //( Added by Deng Lin 1998-11-27 11:00
		for(int i = 0 ; dcustomer.descrArray != null && i < dcustomer.descrArray.length ; i++){
		    cus_code.addItem(dcustomer.descrArray[i]);
		}
        //receive_date.setMask("9999/-99/-99/ 99/:99/:99/.99999");
        receive_date.setMask("9999/-99/-99");
        //)

        ECS.ecs.remove(this);
        account_name.requestFocus();
		//{{INIT_MENUS
		//}}
	}

    public synchronized void show() {
    	super.show();
		//if (cus_code.getSelectedIndex()==-1) cus_code.select(0);
		if( cus_code != null) cus_code.reshape(92,147,96,21);

		//if (status_code != null) status_code.reshape(336,51,168,21);
		if (business_code != null) business_code.reshape(120,15,120,21);
		if (contactorList != null) contactorList.reshape(12,27,144,84);
		if (networkuserList != null) networkuserList.reshape(180,135,156,110);
		if (departmentList != null) departmentList.reshape(360,135,156,110);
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
		if (event.target == b_retrieve && event.id == Event.ACTION_EVENT) {
			bRetrieve_Clicked(event);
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
		if (event.target == networkuserAdd && event.id == Event.ACTION_EVENT) {
			networkuserAdd_Clicked(event);
			return true;
		}
		if (event.target == networkuserEdit && event.id == Event.ACTION_EVENT) {
			networkuserEdit_Clicked(event);
			return true;
		}
		if (event.target == networkuserDelete && event.id == Event.ACTION_EVENT) {
			networkDelete_Clicked(event);
			return true;
		}
		if (event.target == networkuserList && event.id == Event.ACTION_EVENT) {
			networkuserList_DblClicked(event);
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
		if (event.target == departmentAdd && event.id == Event.ACTION_EVENT) {
			departmentAdd_Clicked(event);
			return true;
		}
		if (event.target == departmentEdit && event.id == Event.ACTION_EVENT) {
			departmentEdit_Clicked(event);
			return true;
		}
		if (event.target == departmentDelete && event.id == Event.ACTION_EVENT) {
			departmentDelete_Clicked(event);
			return true;
		}
		if (event.target == billingEdit && event.id == Event.ACTION_EVENT) {
			billingEdit_Clicked(event);
			return true;
		}
		if (event.target==account_name && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,60);
		}
		if (event.target==account_eng_name && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,60);
		}
		if (event.target==address && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,40);
		}
		if (event.target==com_address && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,40);
		}
		if (event.target==postalcode && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,10);
		}
		if (event.target==legal_person && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,10);
		}
		if (event.target==legal_person_tel && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,15);
		}
		if (event.target==legal_person_fax && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,15);
		}
		if (event.target==contact_man && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,10);
		}
		if (event.target==contact_man_tel && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,15);
		}
		if (event.target==contact_man_fax && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,15);
		}
		/*if (event.target==cus_code && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,4);
		}*/
		if (event.target==corp_licence_no && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,30);
		}
		if (event.target==corp_id && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,10);
		}
		if (event.target==machining_corp_id && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,10);
		}
		if (event.target==declare_corp_id && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,20);
		}

		if (event.target==network_id && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,9);
		}
		if (event.target==edi_serial_no && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,12);
		}
		if (event.target==inst_id && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,4);
		}


		if (event.target == revenue && event.id == Event.KEY_PRESS) {
		    Password.floatTxtProc(event);
		}
		if (event.target == ytd_margin && event.id == Event.KEY_PRESS) {
			Password.floatTxtProc(event);
		}
		if (event.target == ytd_revenue && event.id == Event.KEY_PRESS) {
			Password.floatTxtProc(event);
		}
	    if (event.target == num_employee && event.id == Event.KEY_PRESS) {
			Password.intTxtProc(event);
		}
		if (event.target == business_desc && event.id == Event.KEY_PRESS) {
		    Password.charTxtProc(event);
		}
		if (event.target == account_name && event.id == Event.LOST_FOCUS) {
			accountName_LostFocus(event);
			return true;
		}
		if (event.target == account_name && event.id == Event.ACTION_EVENT) {
			accountName_EnterHit(event);
			return true;
		}
		if (event.target == tabPanel1 && event.id == Event.ACTION_EVENT) {
			tabPanel1_Action(event);
			return true;
		}
		//( Added by Deng Lin 1998-11-30 14:00
        if (event.target == mk_netuser && event.id == Event.ACTION_EVENT) {
            enable_mk_netuser();
            return true;
        }
        if (event.target == mk_netini && event.id == Event.ACTION_EVENT) {
            enable_mk_netini();
            return true;
        }
		//)
		return super.handleEvent(event);
	}
	public void disableNetworkuser(){
	    networkuserAdd.disable();
	    networkuserEdit.disable();
	    networkuserDelete.disable();
	}
	public void enableNetworkuser(){
	    //networkuserAdd.enable();
	    networkuserAdd.disable();
	}

	boolean init(String code){
	    boolean result=false;
	    if(setbasic(code)){
            accountcode=dcustomer.account_code;
	        accountname=dcustomer.account_name;
	        b_retrieve.enable();
		    int index=tabPanel1.getCurrentPanelNdx();
		    //tabPanel1.add(keyPressManagerPanel3);
		    tabPanel1.add(keyPressManagerPanel4);
		    contactorList.reshape(24,41,182,126);
		    networkuserList.reshape(246,231,210,126);
		    departmentList.reshape(492,231,216,126);
		    tabPanel1.showTabPanel(index);
		    setisBasicNew(false);
		    result=true;
		    if(!createinformix_usersRelationView(code)){
		        contactorAdd.disable();
		        contactorEdit.disable();
		        contactorDelete.disable();
		        networkuserAdd.disable();
		        networkuserEdit.disable();
		        networkuserDelete.disable();
                new ErrorMessageBox(ECS.ecs,"错误: 系统产生用户视图时发生错误.").show();
		    }
		}
		setprofile(code);
		if(setcontactorList(code)){
		}
		if(setbilling(code)){
            enableNetworkuser();
		}
		if(setnetworkuserList(code)){
		}
		if(setdepartmentList(code)){
		}
        contactorAdjust();
        nwuserAdjust();
		return result;
	}
	//( Added by Deng Lin 1998-11-30 14:00
	void enable_mk_netuser(){
	    if( mk_netuser.getState() ){
	        network_id.setEditable(true);
	    }
	    else {
	        network_id.setEditable(false);
	    }
	}
	void enable_mk_netini(){
	    if( mk_netini.getState() ){
	        corp_id.setEditable(true);
	        machining_corp_id.setEditable(true);
	        edi_serial_no.setEditable(true);

	        //software_serial_no.setEditable(true);
	        //inst_id.setEditable(true);
            //( Added by Deng Lin 1999-03-08 11:00
            if( software_serial_no.getText().trim().equals("") ) {
                software_serial_no.setText( makeSoftwareSerialNo() );
                inst_id.setText( makeInstID() );
            }
            //)
	    }
	    else {
	        corp_id.setEditable(false);
	        machining_corp_id.setEditable(false);
	        edi_serial_no.setEditable(false);
	        //software_serial_no.setEditable(false);
	        //inst_id.setEditable(false);
	    }
	}
	//)
	void setisBasicNew(boolean isnew){
	    mk_netuser.setState(false);
	    mk_netini.setState(false);
	    isBasicNew=isnew;
	    if(isBasicNew){
            account_name.setEditable(true);
	        cus_code.enable();
	        radioButton01.enable();
	        radioButton02.enable();
	        radioButton03.enable();
	        radioButton04.enable();
	        radioButton05.enable();
	        radioButton06.enable();
	        radioButton08.enable();
	        radioButton09.enable();
	        network_id.setEditable(true);
	        corp_id.setEditable(true);
	        machining_corp_id.setEditable(true);
	        edi_serial_no.setEditable(true);
	        //software_serial_no.setEditable(true);
	        //inst_id.setEditable(true);
	    }
	    else{
	        cus_code.disable();
	        radioButton01.disable();
	        radioButton02.disable();
	        radioButton03.disable();
	        radioButton04.disable();
	        radioButton05.disable();
	        radioButton06.disable();
	        radioButton08.disable();
	        radioButton09.disable();
	        enable_mk_netuser();
	        enable_mk_netini();
	    }
        account_code.setEditable(false);
        account_code1.setEditable(false);
        network_pwd.setEditable(false);
        email.setEditable(false);
        resume_date.setEditable(false);
        resume_opr.setEditable(false);
        suspend_date.setEditable(false);
        suspend_opr.setEditable(false);
        software_serial_no.setEditable(false);
	    inst_id.setEditable(false);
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
	    /*isExistBillingAccount=is;
	    if(is){
	        billingAdd.disable();
	        billingEdit.enable();
	        billingDelete.enable();
	    }
	    else{
	        billingAdd.enable();
	        billingEdit.disable();
	        billingDelete.disable();
	    }*/
	}
	void setisDelete(boolean is){
	    isDelete=is;
	}

	public void setSvcDate() {
	    /*
        dcustomer.service_date = getSvcDate();
        if (dcustomer.service_date != null && dcustomer.service_date.indexOf(':')==-1) dcustomer.service_date += " 00:00:00";
        if(dcustomer.service_date!=null){
            service_date.setText(dcustomer.service_date.substring(2,10));
        }
        else{
            service_date.setText("");
        }*/
	}

	String getSvcDate() {
	    symantec.itools.db.pro.RelationView acc_rv;
	    String sql, sdate = null;
	    sql = "SELECT service_date FROM tblcustomers, tblcusthier WHERE account_a = '" + dcustomer.account_code.trim();
	    sql += "' AND account_code = account_b AND relationship = 'b'";
	    try {
    	    acc_rv = FUMs.request(sql);
	        if (acc_rv != null && acc_rv.first()) {
	            if (!acc_rv.isNull("service_date")) sdate = acc_rv.getString("service_date");
    	    }
	        try {if (acc_rv != null) acc_rv.closeMultiView();} catch (symjava.sql.SQLException e) {}
	    }
		catch (symjava.sql.SQLException e) {
//            new ErrorMessageBox(ECS.ecs,e.getMessage()).show();
		}
	    return sdate;
	}

	boolean fetchData(DCustomers d){
	    boolean result=false;
	    try{
            d.account_code=informix_company.getString("account_code");
            d.account_name=informix_company.getString("account_name");
            d.account_eng_name=informix_company.getString("account_eng_name");
            d.record_class=informix_company.getString("record_class");
            d.status_code=informix_company.getString("status_code");
            d.address=informix_company.getString("address");
            d.com_address=informix_company.getString("com_address");
            d.postalcode=informix_company.getString("postalcode");
            d.legal_person=informix_company.getString("legal_person");
            d.legal_person_tel=informix_company.getString("legal_person_tel");
            d.legal_person_fax=informix_company.getString("legal_person_fax");
            d.contact_man=informix_company.getString("contact_man");
            d.contact_man_tel=informix_company.getString("contact_man_tel");
            d.contact_man_fax=informix_company.getString("contact_man_fax");
            d.cus_code=informix_company.getString("cus_code");

            d.declare_type=informix_company.getString("declare_type");
            d.corp_kind=informix_company.getString("corp_kind");
            d.corp_licence_no=informix_company.getString("corp_licence_no");
            d.corp_id=informix_company.getString("corp_id");
            d.machining_corp_id=informix_company.getString("machining_corp_id");
            d.declare_corp_id=informix_company.getString("declare_corp_id");

            d.receive_date=informix_company.getString("receive_date");
            d.receive_date=d.receive_date.substring(0,10);

            d.receive_opr=informix_company.getString("receive_opr");
            d.resume_date=informix_company.getString("resume_date");
            d.resume_opr=informix_company.getString("resume_opr");
            d.suspend_date=informix_company.getString("suspend_date");
            d.suspend_opr=informix_company.getString("suspend_opr");
            d.network_id=informix_company.getString("network_id");
            d.network_pwd=informix_company.getString("network_pwd");
            d.email=informix_company.getString("email");
            d.edi_serial_no=informix_company.getString("edi_serial_no");
            d.software_serial_no=informix_company.getString("software_serial_no");
            d.inst_id=informix_company.getString("inst_id");

            d.service_date = getSvcDate();
            if (d.service_date != null && d.service_date.indexOf(':')==-1) d.service_date += " 00:00:00";
            d.create_opr=informix_company.getString("create_opr");
            d.create_time=informix_company.getTimestamp("create_time");
            d.mod_opr=informix_company.getString("mod_opr");
            d.mod_time=informix_company.getTimestamp("mod_time");
            //d.notes=informix_company.getString("notes");

            //( Added by Deng Lin 1999-03-29 16:00
            d.serial_no=informix_company.getInt("serial_no");
            //)

            d.trim();
            result=true;
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs, "错误: " + e.getMessage()).show();
		}
		return result;
	}

	boolean fetchData(DCustomer_Profile d){
	    boolean result=false;
        try{
            d.business_code=informix_companyProfile.getString("business_code");
            d.business_desc=informix_companyProfile.getString("business_desc");
            d.num_employee=informix_companyProfile.getString("num_employee");
            d.revenue=informix_companyProfile.getString("revenue");
            d.ytd_margin=informix_companyProfile.getString("ytd_margin");
            d.ytd_revenue=informix_companyProfile.getString("ytd_revenue");
            result=true;
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
        return result;
	}
	boolean setData(DCustomers d){
	    d.trim();
	    if (d.account_code!=null) {
            account_code.setText(d.account_code);
            account_code1.setText(d.account_code);
        }
        else{
            account_code.setText("");
            account_code1.setText("");
        }
        if (d.account_name!=null) {
            account_name.setText(d.account_name);
        }
        else{
            account_name.setText("");
        }
        if (d.account_eng_name!=null) {
            account_eng_name.setText(d.account_eng_name);
        }
        else{
            account_eng_name.setText("");
        }
        /* Deleted By Deng Lin 1998-11-23 11:00
        String str;
        if(d.status_code!=null && d.status_code.equals("a")){
            str="active";
        }
        else if(d.status_code!=null && d.status_code.equals("s")){
            str="suspend";
        }
        else{
            str="delete";
        }
        status_code.select(str);
        */

        if (d.address!=null ) {
            address.setText(d.address);
        }
        else{
            address.setText("");
        }
        if (d.com_address!=null) {
            com_address.setText(d.com_address);
        }
        else{
            com_address.setText("");
        }
        if (d.postalcode!=null ) {
            postalcode.setText(d.postalcode);
        }
        else{
            postalcode.setText("");
        }
        if( d.legal_person!=null) legal_person.setText(d.legal_person);
        else legal_person.setText("");
        if( d.legal_person_tel!=null) legal_person_tel.setText(d.legal_person_tel);
        else legal_person_tel.setText("");
        if( d.legal_person_fax!=null) legal_person_fax.setText(d.legal_person_fax);
        else legal_person_fax.setText("");
        if( d.contact_man!=null) contact_man.setText(d.contact_man);
        else contact_man.setText("");
        if( d.contact_man_tel!=null) contact_man_tel.setText(d.contact_man_tel);
        else contact_man_tel.setText("");
        if( d.contact_man_fax!=null) contact_man_fax.setText(d.contact_man_fax);
        else contact_man_fax.setText("");

        /*if( d.cus_code!=null) cus_code.setText(d.cus_code);
        else cus_code.setText("");*/
        for(int i = 0 ; i < d.cus_codeArray.length ; i++){
            if(d.cus_code.equals(d.cus_codeArray[i])){
                cus_code.select(i);
                break;
            }
        }

        if( d.declare_type.equals("1") ) radioButton1.setState(true);
        else if( d.declare_type.equals("2") ) radioButton2.setState(true);
        else radioButton3.setState(true);

        if( d.corp_kind.equals("1") ) radioButton01.setState(true);
        else if( d.corp_kind.equals("2") ) radioButton02.setState(true);
        else if( d.corp_kind.equals("3") ) radioButton03.setState(true);
        else if( d.corp_kind.equals("4") ) radioButton04.setState(true);
        else if( d.corp_kind.equals("5") ) radioButton05.setState(true);
        else if( d.corp_kind.equals("6") ) radioButton06.setState(true);
        else if( d.corp_kind.equals("8") ) radioButton08.setState(true);
        else if( d.corp_kind.equals("9") ) radioButton09.setState(true);

        if( d.corp_licence_no!=null) corp_licence_no.setText(d.corp_licence_no);
        else corp_licence_no.setText("");
        if( d.corp_id!=null) corp_id.setText(d.corp_id);
        else corp_id.setText("");
        if( d.machining_corp_id!=null) machining_corp_id.setText(d.machining_corp_id);
        else machining_corp_id.setText("");
        if( d.declare_corp_id!=null) declare_corp_id.setText(d.declare_corp_id);
        else declare_corp_id.setText("");

        if( d.receive_date!=null) receive_date.setText(d.receive_date);
        else receive_date.setText("");
        if( d.receive_opr!=null) receive_opr.setText(d.receive_opr);
        else receive_opr.setText("");
        if( d.resume_date!=null) resume_date.setText(d.resume_date);
        else resume_date.setText("");
        if( d.resume_opr!=null) resume_opr.setText(d.resume_opr);
        else resume_opr.setText("");
        if( d.suspend_date!=null) suspend_date.setText(d.suspend_date);
        else suspend_date.setText("");
        if( d.suspend_opr!=null) suspend_opr.setText(d.suspend_opr);
        else suspend_opr.setText("");
        if( d.network_id!=null) network_id.setText(d.network_id);
        else network_id.setText("");
        if( d.network_pwd!=null) network_pwd.setText(d.network_pwd);
        else network_pwd.setText("");
        if( d.email!=null) email.setText(d.email);
        else email.setText("");
        if( d.edi_serial_no!=null) edi_serial_no.setText(d.edi_serial_no);
        else edi_serial_no.setText("");
        if( d.software_serial_no!=null) software_serial_no.setText(d.software_serial_no);
        else software_serial_no.setText("");
        if( d.inst_id!=null) inst_id.setText(d.inst_id);
        else inst_id.setText("");

        /*if(d.service_date!=null){
            service_date.setText(d.service_date.substring(2,10));
        }
        else{
            service_date.setText("");
        }*/

        if(d.create_opr!=null){
            create_opr.setText(d.create_opr);
        }
        else{
            create_opr.setText("");
        }
        if(d.create_time!=null){
            /* Deleted by Deng Lin 1998-11-03 10:00
            // Y2K Error
            create_date.setText(d.create_time.getYear()+"-"+(d.create_time.getMonth()+1)+"-"+d.create_time.getDate()+" "+d.create_time.getHours()+":"+d.create_time.getMinutes()+":"+d.create_time.getSeconds());
            */
            //( Added by Deng Lin 1998-11-03 10:00
            create_date.setText( (d.create_time.getYear()+1900) +"-"+
                 (d.create_time.getMonth()+1)+"-"+d.create_time.getDate()+" "+
                 d.create_time.getHours()+":"+d.create_time.getMinutes()+":"+
                 d.create_time.getSeconds());
            //)
        }
        else{
            create_date.setText("");
        }

        if(d.mod_opr!=null){
            modify_opr.setText(d.mod_opr);
        }
        else{
            modify_opr.setText("");
        }
        if(d.mod_time!=null){
            /* Deleted by Deng Lin 1998-11-03 10:00
            // Y2K Error
            modify_date.setText(d.mod_time.getYear()+"-"+(d.mod_time.getMonth()+1)+"-"+d.mod_time.getDate()+" "+d.mod_time.getHours()+":"+d.mod_time.getMinutes()+":"+d.mod_time.getSeconds());
            */
            //( Added by Deng Lin 1998-11-03 10:00
            modify_date.setText( (d.mod_time.getYear()+1900) +"-"+
                    (d.mod_time.getMonth()+1)+"-"+d.mod_time.getDate()+" "+
                    d.mod_time.getHours()+":"+d.mod_time.getMinutes()+":"+
                    d.mod_time.getSeconds());
            //)
        }
        else{
            modify_date.setText("");
        }
	    return true;
	}
	boolean setData(DCustomer_Profile d){
	    d.trim();
        //business_code.getSelectedItem()).substring(0,3);
        if (d.business_code!=null) {
            //business_code.select(d.business_code.trim());
            business_code.select((String) htb_buscode.get(d.business_code.trim()));
        }
        if (d.business_desc!=null) {
            business_desc.setText(d.business_desc);
        }
        else{
            business_desc.setText("");
        }
        if (d.num_employee!=null) {
            num_employee.setText(d.num_employee);
        }
        else{
            num_employee.setText("");
        }
        if (d.revenue!=null) {
            revenue.setText(d.revenue);
        }
        else{
            revenue.setText("");
        }
        if (d.ytd_margin!=null) {
            ytd_margin.setText(d.ytd_margin);
        }
        else{
            ytd_margin.setText("");
        }
        if (d.ytd_revenue!=null) {
            ytd_revenue.setText(d.ytd_revenue);
        }
        else{
            ytd_revenue.setText("");
        }
	    return true;
	}

//(The Following two methods are replaced by Tan Qiufa.
//on 1999-04-16 10:30am.
//
/*
    //( Added by Deng Lin 1999-03-04 14:00
    // Make software_serial_no
    public String getSerialString(int i, int j)
    {
        int k, l;
        k = (i + j)%10;
        l = (k + j)%10;
        return Integer.toString(i) + Integer.toString(j) + Integer.toString(k) + Integer.toString(l);
    }

    public String genSoftwareSerialNo(){
        char c1, c2; // c1 = 'A'-'Z'
        int i, j, k, l; // i,j,k,l = '0'-'9'
        int[] sum = new int[2];
        int intTemp;
        String[] serial = new String[2];
        String text, strFirst, strSecond;
        StringBuffer strb;

        c1 = (char)( 65+(Math.random()*26)%26 );
        i = (int)( (Math.random()*10)%10 );
        j = (int)( (Math.random()*10)%10 );
        k = (int)( (Math.random()*10)%10 );
        l = (int)( (Math.random()*10)%10 );

        strFirst = getSerialString(i, j);
        sum[0] = (strFirst.charAt(0) + strFirst.charAt(1) +
                  strFirst.charAt(2) + strFirst.charAt(3))%10;
        strSecond = getSerialString(k, l);
        sum[1] = (strSecond.charAt(0) + strSecond.charAt(1) +
                  strSecond.charAt(2) + strSecond.charAt(3))%10;
        intTemp = c1 + Math.abs(sum[0] - sum[1]);
        //c2 = intTemp > 81? (char)(intTemp - 27) : (char)intTemp;
        c2 = intTemp > 90? (char)(intTemp - 26) : (char)intTemp;
        strb = new StringBuffer();
        strb.append(strSecond.charAt(3));
        strb.append(strFirst.charAt(1));
        strb.append(strSecond.charAt(1));
        strb.append(strFirst.charAt(3));
        strb.append(c1);
        strb.append(c2);
        strb.append(strSecond.charAt(0));
        strb.append(strFirst.charAt(2));
        strb.append(strSecond.charAt(2));
        strb.append(strFirst.charAt(0));
        System.out.println(strb.toString());

        return strb.toString();
    }
*/

    public int[] getSerialString(int i, int j)
    {
        int[] tempInt = new int[4];
        int k, l;
        k = (i + j)%10;
        l = (k + j)%10;
        tempInt[0] = i;
        tempInt[1] = j;
        tempInt[2] = k;
        tempInt[3] = l;
        return tempInt;
    }

    public String genSoftwareSerialNo(){
        char c1, c2; // c1 = 'A'-'Z'
        int i, j, k, l; // i,j,k,l = '0'-'9'
        int[] sum = new int[2];
        int intTemp;
        String[] serial = new String[2];
        String text;
        int[] intFirst = new int[4];
        int[] intSecond = new int[4];
        StringBuffer strb;

        c1 = (char)( 65+(Math.random()*26)%26 );
        i = (int)( (Math.random()*10)%10 );
        j = (int)( (Math.random()*10)%10 );
        k = (int)( (Math.random()*10)%10 );
        l = (int)( (Math.random()*10)%10 );

        intFirst = getSerialString(i, j);
        sum[0] = (intFirst[0] + intFirst[1] +
                  intFirst[2] + intFirst[3])%10;
        intSecond = getSerialString(k, l);
        sum[1] = (intSecond[0] + intSecond[1] +
                  intSecond[2] + intSecond[3])%10;
        intTemp = c1 + Math.abs(sum[0] - sum[1]);
        c2 = intTemp > 90? (char)(intTemp - 26) : (char)intTemp;
        strb = new StringBuffer();
        strb.append(intSecond[3]);
        strb.append(intFirst[1]);
        strb.append(intSecond[1]);
        strb.append(intFirst[3]);
        strb.append(c1);
        strb.append(c2);
        strb.append(intSecond[0]);
        strb.append(intFirst[2]);
        strb.append(intSecond[2]);
        strb.append(intFirst[0]);
        System.out.println(strb.toString());

        return strb.toString();
    }
//Replacement end)

    public String makeSoftwareSerialNo(){
        String tempStr="";
        symantec.itools.db.pro.RelationView informix_temp;
        String sql;

        try {
            while(true) {
                tempStr = genSoftwareSerialNo();
                sql = "select software_serial_no from tblCustomers "+
                      "where software_serial_no='"+tempStr+"'";
                informix_temp = FUMs.request(sql);
                if( informix_temp!=null && informix_temp.first() );
                else break;
            }
            try {if (informix_temp!=null) informix_temp.closeMultiView();}
            catch (symjava.sql.SQLException e) {}
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage(),b_sure).show();
		    return tempStr;
		}

        return tempStr;
    }

    // make inst_id
    public String makeInstID(){
        String tempStr="";
        int start_no=1;
        String acc_code="";
        String serial_no;
        String sql;
        int inst_no, len;

        if( machining_corp_id.getText().trim().equals("") )
          return tempStr;

        try {
            sql = "select MAX(inst_id) inst_no from tblCustomers "+
                  "where machining_corp_id='"+machining_corp_id.getText().trim()+"'";
            symantec.itools.db.pro.RelationView informix_temp = FUMs.request(sql);
            if( informix_temp!=null && informix_temp.first() ){
                inst_no = informix_temp.getInt("inst_no")+1;
            }
            else inst_no = start_no;
            tempStr = Integer.toString(inst_no);
            len = 4 - tempStr.length();
            for( int i=0; i<len; i++ )
                tempStr = "0"+tempStr;

            try {if (informix_temp!=null) informix_temp.closeMultiView();}
            catch (symjava.sql.SQLException e) {}
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage(),b_sure).show();
		    return tempStr;
		}

        return tempStr;
    }
    //)

    //( Modifiedd by Deng Lin 1998-12-02 10:00
    public String makeAccountCode(){
        int start_no=111;
        String acc_code="";
        String serial_no;
        String sql;
        int s_no, len;

        try {
            sql = "select MAX(serial_no) s_no from tblCustomers "+
                  "where cus_code='"+dcustomer.cus_code+"' And corp_kind='"+
                  dcustomer.corp_kind+"'";
            symantec.itools.db.pro.RelationView informix_temp = FUMs.request(sql);
            if( informix_temp!=null && informix_temp.first() ){
                s_no = informix_temp.getInt("s_no")+1;
                if( s_no<start_no )
                  s_no = start_no;
            }
            else s_no = start_no;
            serial_no = Integer.toString(s_no);
            len = 4 - serial_no.length();
            for( int i=0; i<len; i++ )
                serial_no = "0"+serial_no;
            dcustomer.serial_no = s_no;

            try {if (informix_temp!=null) informix_temp.closeMultiView();}
            catch (symjava.sql.SQLException e) {}
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage(),b_sure).show();
		    return acc_code;
		}

        acc_code = "1"+dcustomer.cus_code+dcustomer.corp_kind+serial_no;

        return acc_code;
    }
    //)

	public boolean getData(DCustomers data){
	    data.account_name=account_name.getText();
	    if(data.account_name!=null){
	        data.account_name=data.account_name.trim();
    	    if(data.account_name.equals("")){
    	        data.account_name=null;
    	    }
    	}
	    data.account_eng_name=account_eng_name.getText();
	    if(data.account_eng_name!=null){
	        data.account_eng_name=data.account_eng_name.trim();
    	    if(data.account_eng_name.equals("")) data.account_eng_name=null;
    	}
	    data.address=address.getText();
	    if(data.address!=null){
	        data.address=data.address.trim();
    	    if(data.address.equals("")) data.address=null;
    	}
	    data.com_address=com_address.getText();
	    if(data.com_address!=null){
	        data.com_address=data.com_address.trim();
    	    if(data.com_address.equals("")) data.com_address=null;

    	    //( Added by Deng Lin 1998-12-23 10:00
    	    if( data.address==null ) data.address = data.com_address;
    	    //)
    	}
	    data.postalcode=postalcode.getText();
	    if(data.postalcode!=null){
	        data.postalcode=data.postalcode.trim();
    	    if(data.postalcode.equals("")) data.postalcode=null;
    	}
	    data.legal_person=legal_person.getText();
	    if(data.legal_person!=null){
	        data.legal_person=data.legal_person.trim();
    	    if(data.legal_person.equals("")) data.legal_person=null;
    	}
	    data.legal_person_tel=legal_person_tel.getText();
	    if(data.legal_person_tel!=null){
	        data.legal_person_tel=data.legal_person_tel.trim();
    	    if(data.legal_person_tel.equals("")) data.legal_person_tel=null;
    	}
	    data.legal_person_fax=legal_person_fax.getText();
	    if(data.legal_person_fax!=null){
	        data.legal_person_fax=data.legal_person_fax.trim();
    	    if(data.legal_person_fax.equals("")) data.legal_person_fax=null;
    	}
	    data.contact_man=contact_man.getText();
	    if(data.contact_man!=null){
	        data.contact_man=data.contact_man.trim();
    	    if(data.contact_man.equals("")) data.contact_man=null;
    	}
	    data.contact_man_tel=contact_man_tel.getText();
	    if(data.contact_man_tel!=null){
	        data.contact_man_tel=data.contact_man_tel.trim();
    	    if(data.contact_man_tel.equals("")) data.contact_man_tel=null;
    	}
	    data.contact_man_fax=contact_man_fax.getText();
	    if(data.contact_man_fax!=null){
	        data.contact_man_fax=data.contact_man_fax.trim();
    	    if(data.contact_man_fax.equals("")) data.contact_man_fax=null;
    	}
	    /*data.cus_code=cus_code.getText();
	    if(data.cus_code!=null){
	        data.cus_code=data.cus_code.trim();
    	    if(data.cus_code.equals("")) data.cus_code=null;
    	}*/
    	data.cus_code=data.cus_codeArray[cus_code.getSelectedIndex()];

    	if( radioButton1.getState() ) data.declare_type="1";
    	else if( radioButton2.getState() ) data.declare_type="2";
    	else data.declare_type="3";

    	if( radioButton01.getState() ) data.corp_kind="1";
    	if( radioButton02.getState() ) data.corp_kind="2";
    	if( radioButton03.getState() ) data.corp_kind="3";
    	if( radioButton04.getState() ) data.corp_kind="4";
    	if( radioButton05.getState() ) data.corp_kind="5";
    	if( radioButton06.getState() ) data.corp_kind="6";
    	if( radioButton08.getState() ) data.corp_kind="8";
    	if( radioButton09.getState() ) data.corp_kind="9";

	    data.corp_licence_no=corp_licence_no.getText();
	    if(data.corp_licence_no!=null){
	        data.corp_licence_no=data.corp_licence_no.trim();
    	    if(data.corp_licence_no.equals("")) data.corp_licence_no=null;
    	}
	    data.corp_id=corp_id.getText();
	    if(data.corp_id!=null){
	        data.corp_id=data.corp_id.trim();
    	    if(data.corp_id.equals("")) data.corp_id=null;
    	}
	    data.machining_corp_id=machining_corp_id.getText();
	    if(data.machining_corp_id!=null){
	        data.machining_corp_id=data.machining_corp_id.trim();
    	    if(data.machining_corp_id.equals("")) data.machining_corp_id=null;
    	}
	    data.declare_corp_id=declare_corp_id.getText();
	    if(data.declare_corp_id!=null){
	        data.declare_corp_id=data.declare_corp_id.trim();
    	    if(data.declare_corp_id.equals("")) data.declare_corp_id=null;
    	}


	    /*data.service_date=service_date.getText();
	    if(data.service_date!=null){
	        data.service_date=data.service_date.trim();
    	    if(data.service_date.equals("")){
    	        data.service_date=null;
    	    }
            else if (data.service_date.indexOf('-')==-1) data.service_date += " 00:00:00";
    	}*/

        if( account_code.getText().trim().equals("") ) {
	        account_code.setText( makeAccountCode() );
	        account_code1.setText( account_code.getText() );
	    }
	    data.account_code=account_code.getText();
	    if(data.account_code!=null){
	        data.account_code=data.account_code.trim();
    	    if(data.account_code.equals("")){
    	        data.account_code=null;
    	    }
    	}

        data.record_class="c";
        data.status_code="a";
        //data.status_code=(status_code.getSelectedItem()).substring(0,1);
        /* Deleted by Deng Lin 1998-07-30 14:00
        data.city=city.getText();
        */

        data.receive_date=receive_date.getText();
        data.receive_opr =receive_opr.getText();
        data.resume_date=resume_date.getText();
        data.resume_opr =resume_opr.getText();
        data.suspend_date=suspend_date.getText();
        data.suspend_opr =suspend_opr.getText();
        data.network_id=network_id.getText();
        data.network_pwd=network_pwd.getText();
        data.email = email.getText();
        data.edi_serial_no = edi_serial_no.getText();
        data.software_serial_no = software_serial_no.getText();
        data.inst_id = inst_id.getText();

        //( Modified by Deng Lin 1998-11-27 14:00
        String errMessage;
        if( mk_netini.getState() ){
            if( FUMs.parseDate(data.receive_date+" 0:0:0.0")==null ||
                data.account_code==null ||
                data.account_name==null || data.com_address==null ||
                data.postalcode==null || data.cus_code==null ||
                data.corp_id==null || data.machining_corp_id==null ||
                data.edi_serial_no==null || data.inst_id==null){

                errMessage = "错误: 客户中文名称、通信地址、邮编、网络用户名、"+
                    "主管 海关、海关注册编号、加工企业海关编号、"+
                    "EDI序列号、软件安装编号、收表日期等不能为空!";
                new ErrorMessageBox(ECS.ecs,errMessage,account_name).show();
                account_code.setText("");
                return false;
            }
        }
        else{
            if( FUMs.parseDate(data.receive_date+" 0:0:0.0")==null ||
                data.account_code==null ||
                data.account_name==null || data.com_address==null ||
                data.postalcode==null || data.cus_code==null){

                errMessage = "错误: 客户中文名称、通信地址、邮编、网络用户名、"+
                    "主管 海关、收表日期等不能为空!";
                new ErrorMessageBox(ECS.ecs,errMessage,account_name).show();
                account_code.setText("");
                return false;
            }
        }
        if( mk_netuser.getState() )
        {
           if( data.network_id==null ){
                errMessage = "错误: 客户网络用户名不能为空!";
                new ErrorMessageBox(ECS.ecs,errMessage,account_name).show();
                return false;
           }
        }
        //)

	    return true;
	}

	boolean getData(DCustomer_Profile dp){
	    dp.account_code=account_code.getText();
        //dp.business_code=(business_code.getSelectedItem()).substring(0,3);
        for (Enumeration e=htb_buscode.keys(); e.hasMoreElements(); ) {
            String key = (String) e.nextElement();
            String t = (String) htb_buscode.get(key);
            if (t.equals(business_code.getSelectedItem())) {
                dp.business_code = key;
                break;
            }
        }
        dp.business_desc=business_desc.getText();
        if (num_employee.getText().trim().length()!=0) dp.num_employee=num_employee.getText();
        if (revenue.getText().trim().length()!=0) dp.revenue=revenue.getText();
        if (ytd_margin.getText().trim().length()!=0) dp.ytd_margin=ytd_margin.getText();
        if (ytd_revenue.getText().trim().length()!=0) dp.ytd_revenue=ytd_revenue.getText();
	    return true;
	}

    //********************Begin BillingID process******************
    protected void initAccBillingInfo(String billing_id){
        try{
            String sql = "INSERT INTO informix.tblAccBillingInfo (billing_id,method) ";
            sql += "VALUES ('" + billing_id + "',0) ";
            Request rq = FUMs.request();
            rq.setSQL(sql);
            rq.executeRequest();
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: 起始收帐记录时发生错误: " + e.getMessage()).show();
            return;
        }
    }

    protected void initInvoiceTrack(String billing_id,String service_date) {
        FUMs.GetSysSettings();
        String invoice_date = FUMs.FirstInvoiceDate(service_date);

        try {
            String due_date;
            int cur_invoice_id = -1;

            due_date = FUMs.dayOffset_a2(invoice_date,FUMs.payment_due); // payment_due is setted by getSettings

            String sql = "SELECT * FROM informix.tblinvoicetrack ";
            sql += "WHERE billing_id = '" + billing_id + "' "; // add only to reduce resultset
            RelationView rv = FUMs.request(sql);
            if (rv != null){
                if(!rv.first()){ // add only to overcome a unknown specification of dbAnywhere
                    if(!rv.getNewRecord()){
                        new ErrorMessageBox(ECS.ecs,"错误: 产生新帐单记录时发生错误.").show();
                        return;
                    }
                }

                rv.setString("billing_id",billing_id);
                int pos = rv.getCurrentRecordNumber();
                rv.saveMultiView();
                rv.goTo(pos);
                int invoice_id = rv.getInt("invoice_id");
                try{
                    sql = "UPDATE informix.tblInvoiceTrack SET (invoice_date,due_date,pre_balance,outstanding) = ('";
                    sql += invoice_date + "','" + due_date + "',0.00,0.00) WHERE invoice_id = " + invoice_id;
                    Request rq = FUMs.request();
                    rq.setSQL(sql);
                    rq.executeRequest();
                }
                catch (symjava.sql.SQLException e) {
                    new ErrorMessageBox(ECS.ecs, "错误: 起始帐单记录时发生错误: " + e.getMessage()).show();
                }
                try {
                    sql = "UPDATE informix.tblAccBillingInfo SET (next_statement,cur_invoice_id)=(\""+invoice_date+"\","+invoice_id+") WHERE billing_id=\""+billing_id+"\"";
                    Request rq1 = FUMs.request();
                    rq1.setSQL(sql);
                    rq1.executeRequest();
                }
                catch(symjava.sql.SQLException e){
                    new ErrorMessageBox(ECS.ecs,"错误: 产生新客户收帐记录时发生错误: " + e.getMessage()).show();
                }

                try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
            }
        }
        catch(SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
            return;
        }
    }

    public boolean insertCustHier(DCustomers d){
        String billing_id,sql;

        billing_id = d.account_code+FUMs.SUFFIX;
        try {
		    sql="SELECT * FROM informix.tblcusthier WHERE relationship=\"b\" AND account_a=\""+
		        d.account_code+"\" AND account_b=\""+billing_id+"\"";
		    RelationView informix_custHier=FUMs.request(sql);
            if(!informix_custHier.first()){
                if(!informix_custHier.getNewRecord()){
                    new ErrorMessageBox(ECS.ecs,"错误:  新增记录失败.").show();
                    return false;
                }
                informix_custHier.setString("relationship","b");
                if(d.account_code!=null ){
                    informix_custHier.setString("account_a",d.account_code);
                }else{
                    informix_custHier.setNull("account_a",1);
                }
                informix_custHier.setString("account_b",billing_id);
                informix_custHier.saveMultiView();
            }
            try {if (informix_custHier!=null) informix_custHier.closeMultiView();}
            catch (symjava.sql.SQLException e) {}
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage(),b_sure).show();
		    return false;
		}

		return true;
    }

    public boolean updateBillingID(DCustomers d){
        String billing_id;

        billing_id = d.account_code+FUMs.SUFFIX;
        try {
		    String sql="SELECT * FROM informix.tblcustomers WHERE account_code=\""+
		                billing_id+"\"";
            RelationView informix_billing = FUMs.request(sql);
		    if(informix_billing.first()){ //update
                if (d.account_name!=null) {
                    informix_billing.setString("account_name",d.account_name);
                }else {
                    informix_billing.setNull("account_name",1);
                }
                informix_billing.saveMultiView();
		    }
		    else{ //insert
                if(!informix_billing.getNewRecord()){
                    new ErrorMessageBox(ECS.ecs,"错误:  新增帐号记录失败.",b_sure).show();
                    return false;
                }
                if (d.account_code!=null) {
                    informix_billing.setString("account_code",billing_id);
                }else {
                    informix_billing.setNull("account_code",1);
                }
                if (d.account_name!=null) {
                    informix_billing.setString("account_name",d.account_name);
                }else {
                    informix_billing.setNull("account_name",1);
                }
                informix_billing.setString("record_class","b");
                informix_billing.setString("status_code","a");
                //( Added by Deng Lin 1999-03-24 10:00
                informix_billing.setString("corp_kind",d.corp_kind);
                //)

                if (Password.opr_name!=null) {
                    informix_billing.setString("create_opr",Password.opr_name);
                }else {
                    informix_billing.setNull("create_opr",1);
                }

                java.util.Date da=new java.util.Date();
                informix_billing.saveMultiView();

		        String service_date=(da.getYear()+1900) +"-"+
		                (da.getMonth()+1)+"-"+da.getDate()+" "+
		                da.getHours()+":"+da.getMinutes()+":"+da.getSeconds()+".0";

		        symantec.itools.db.pro.Request informix_rq =
		            new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    		    sql="update informix.tblcustomers set (create_time,service_date)=('"+
    		         service_date+"','"+service_date+"') WHERE account_code='"+billing_id+"'";
    		    informix_rq.setSQL(sql);
    		    informix_rq.executeRequest();

    		    insertCustHier(d);
    		    initAccBillingInfo(billing_id);
    		    initInvoiceTrack(billing_id, service_date);

    		    billingaddItem(billing_id);
            }
            try {if (informix_billing!=null) informix_billing.closeMultiView();}
            catch (symjava.sql.SQLException e) {}
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage(),b_sure).show();
		    return false;
		}

		return true;
    }
    //********************End BillingID process******************

    //********************Begin Network User&Ini process******************
    protected boolean makeNetUser(DCustomers data){
        if( !mk_netuser.getState() )
          return true;

        if( data.network_id==null )
            return false;

        data.network_pwd = Person.createuser(data.network_id);
        if( data.network_pwd==null ){
            new ErrorMessageBox(ECS.ecs,"网络用户产生错误！").show();
            return false;
        }

        data.email=data.network_id+"@eclink.com.cn";
        email.setText(data.email);
        network_pwd.setText(data.network_pwd);

        try{
            String sql = "INSERT INTO informix.tblusers (name, account_code, network_id, network_pwd, mod_opr) ";
            sql += "VALUES ('"+data.network_id+"','"+data.account_code+ "','"+
                   data.network_id+"','"+data.network_pwd+"','"+Password.opr_name+"')";
            Request rq = FUMs.request();
            rq.setSQL(sql);
            rq.executeRequest();
        } catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: 加入网络用户记录错误: " + e.getMessage()).show();
            return false;
        }
        new ErrorMessageBox(ECS.ecs,"网络用户产生成功！").show();
        return true;
    }
    protected boolean makeNetIni(DCustomers data){
        if( !mk_netini.getState() )
          return true;

        if( WriteIni.writeIniFile(data)==false ){
            new ErrorMessageBox(ECS.ecs,"网络初始化文件产生错误！").show();
            return false;
        }
        else {
            new ErrorMessageBox(ECS.ecs,"网络初始化文件产生成功！").show();
            return true;
        }
    }
    //********************End Network User&Ini process********************

    public void updateCust(DCustomers d)
    {
        try {
            if (d.account_code!=null) {
                informix_company.setString("account_code",d.account_code);
            }else {
                informix_company.setNull("account_code",1);
            }
            if (d.account_name!=null) {
                informix_company.setString("account_name",d.account_name);
            }else {
                informix_company.setNull("account_name",1);
            }
            if (d.account_eng_name!=null)
                informix_company.setString("account_eng_name",d.account_eng_name);
            else informix_company.setNull("account_eng_name",1);

            if (d.record_class!=null) {
                informix_company.setString("record_class",d.record_class);
            }else {
                informix_company.setNull("record_class",1);
            }
            if (d.status_code!=null) {
                informix_company.setString("status_code",d.status_code);
            }else {
                informix_company.setNull("status_code",1);
            }
            if (d.address!=null) {
                informix_company.setString("address",d.address);
            }else {
                informix_company.setNull("address",1);
            }
            if (d.address!=null) {
                informix_company.setString("address",d.address);
            }else {
                informix_company.setNull("address",1);
            }
            if (d.com_address!=null) {
                informix_company.setString("com_address",d.com_address);
            }else informix_company.setNull("com_address",1);
            if (d.postalcode!=null) {
                informix_company.setString("postalcode",d.postalcode);
            }else informix_company.setNull("postalcode",1);
            if( d.legal_person!=null){
                informix_company.setString("legal_person",d.legal_person);
            }else informix_company.setNull("legal_person",1);
            if( d.legal_person_tel!=null){
                informix_company.setString("legal_person_tel",d.legal_person_tel);
            }else informix_company.setNull("legal_person_tel",1);
            if( d.legal_person_fax!=null){
                informix_company.setString("legal_person_fax",d.legal_person_fax);
            }else informix_company.setNull("legal_person_fax",1);
            if( d.contact_man!=null){
                informix_company.setString("contact_man",d.contact_man);
            }else informix_company.setNull("contact_man",1);
            if( d.contact_man_tel!=null){
                informix_company.setString("contact_man_tel",d.contact_man_tel);
            }else informix_company.setNull("contact_man_tel",1);
            if( d.contact_man_fax!=null){
                informix_company.setString("contact_man_fax",d.contact_man_fax);
            }else informix_company.setNull("contact_man_fax",1);
            if( d.cus_code!=null){
                informix_company.setString("cus_code",d.cus_code);
            }else informix_company.setNull("cus_code",1);
            informix_company.setString("declare_type",d.declare_type);
            informix_company.setString("corp_kind",d.corp_kind);
            if( d.corp_licence_no!=null){
                informix_company.setString("corp_licence_no",d.corp_licence_no);
            }else informix_company.setNull("corp_licence_no",1);
            if( d.corp_id!=null){
                informix_company.setString("corp_id",d.corp_id);
            }else informix_company.setNull("corp_id",1);
            if( d.machining_corp_id!=null){
                informix_company.setString("machining_corp_id",d.machining_corp_id);
            }else informix_company.setNull("machining_corp_id",1);
            if( d.declare_corp_id!=null){
                informix_company.setString("declare_corp_id",d.declare_corp_id);
            }else informix_company.setNull("declare_corp_id",1);

            if( d.receive_date!=null){
                informix_company.setString("receive_date",d.receive_date+" 0:0:0.0");
            }else informix_company.setNull("receive_date",1);
            if( d.receive_opr!=null){
                informix_company.setString("receive_opr",d.receive_opr);
            }else informix_company.setNull("receive_opr",1);
            /* Deleted by Dlin 1999-01-14 10:00
            if( d.resume_date!=null){
                informix_company.setString("resume_date",d.resume_date);
            }else informix_company.setNull("resume_date",1);
            if( d.resume_opr!=null){
                informix_company.setString("resume_opr",d.resume_opr);
            }else informix_company.setNull("resume_opr",1);
            */
            if( d.suspend_date!=null){
                informix_company.setString("suspend_date",d.suspend_date);
            }else informix_company.setNull("suspend_date",1);
            if( d.suspend_opr!=null){
                informix_company.setString("suspend_opr",d.suspend_opr);
            }else informix_company.setNull("suspend_opr",1);
            if( d.network_id!=null){
                informix_company.setString("network_id",d.network_id);
            }else informix_company.setNull("network_id",1);
            if( d.network_pwd!=null){
                informix_company.setString("network_pwd",d.network_pwd);
            }else informix_company.setNull("network_pwd",1);
            if( d.email!=null){
                informix_company.setString("email",d.email);
            }else informix_company.setNull("email",1);
            if( d.edi_serial_no!=null){
                informix_company.setString("edi_serial_no",d.edi_serial_no);
            }else informix_company.setNull("edi_serial_no",1);
            if( d.software_serial_no!=null){
                informix_company.setString("software_serial_no",d.software_serial_no);
            }else informix_company.setNull("software_serial_no",1);
            if( d.inst_id!=null){
                informix_company.setString("inst_id",d.inst_id);
            }else informix_company.setNull("inst_id",1);

            informix_company.setInt("serial_no", d.serial_no);

		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage(),b_sure).show();
		    return;
		}
    }

    boolean  insert(DCustomers d){
        d.trim();
		try {
		    if( !makeNetUser(d) || !makeNetIni(d) )
		      return false;

		    /*
		    symantec.itools.db.pro.Request informix_companyRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    String sql="SELECT * FROM informix.tblcustomers WHERE account_code=\""+d.account_code+"\"";
		    informix_companyRequest.setSQL(sql);
		    informix_companyRequest.setOptimisticConcurrency("All");
		    informix_companyRequest.setInitialRecordPosition("First");
		    try {if (informix_company!=null) informix_company.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    informix_company = new symantec.itools.db.pro.RelationView(informix_companyRequest);
		    informix_company.setName("informix_company");
		    */
		    try {if (informix_company!=null) informix_company.closeMultiView();}
		    catch (symjava.sql.SQLException e) {}
		    String sql="SELECT * FROM informix.tblcustomers WHERE account_code=\""+
		                d.account_code+"\"";
		    informix_company = FUMs.request(sql);

		    if(informix_company.first()){
                new ErrorMessageBox(ECS.ecs,"错误: Account Code 重复.",account_code).show();
                return false;

		    }
		    else{
                if(!informix_company.getNewRecord()){
                    new ErrorMessageBox(ECS.ecs,"错误:  新增记录失败.",b_sure).show();

                    return false;
                }
            }
            updateCust(d);

            if (Password.opr_name!=null) {
                informix_company.setString("create_opr",Password.opr_name);
                informix_company.setString("resume_opr",Password.opr_name);
            }else {
                informix_company.setNull("create_opr",1);
                informix_company.setNull("resume_opr",1);
            }
            java.util.Date da=new java.util.Date();
            int loc;
            loc=informix_company.getCurrentRecordNumber();
            informix_company.saveMultiView();

            /* Deleted by Deng Lin 1998-07-23 14:00
            informix_company.goTo(loc);
            */

		    /* Deleted by Deng Lin 1998-11-03 10:00
		    // Y2K Error
		    sql="\""+da.getYear()+"-"+(da.getMonth()+1)+"-"+da.getDate()+" "+da.getHours()+":"+da.getMinutes()+":"+da.getSeconds()+".0\"";
		    */
		    //( Added by Deng Lin 1998-11-03 10:00
		    sql=(da.getYear()+1900) +"-"+(da.getMonth()+1)+"-"+da.getDate()+" "+
		           da.getHours()+":"+da.getMinutes()+":"+da.getSeconds()+".0";
		    //)

		    symantec.itools.db.pro.Request informix_rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    		sql="Update informix.tblcustomers set create_time='"+sql+"',resume_date='"+sql+"'";
    		sql+=" WHERE account_code='"+d.account_code+"'";
    		informix_rq.setSQL(sql);
    		informix_rq.executeRequest();

            //( Added by Deng Lin 1998-07-23 14:00
		    symantec.itools.db.pro.Request informix_companyRequest =
		            new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    sql="SELECT * FROM informix.tblcustomers WHERE account_code=\""+d.account_code+"\"";
		    informix_companyRequest.setSQL(sql);
		    informix_companyRequest.setOptimisticConcurrency("All");
		    informix_companyRequest.setInitialRecordPosition("First");
		    try {if (informix_company!=null) informix_company.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    informix_company = new symantec.itools.db.pro.RelationView(informix_companyRequest);
		    informix_company.setName("informix_company");

            informix_company.goTo(loc);
            //)

		    /* Deleted by Deng Lin 1998-11-03 10:00
		    // Y2K Error
		    create_date.setText(da.getYear()+"-"+(da.getMonth()+1)+"-"+da.getDate()+" "+da.getHours()+":"+da.getMinutes()+":"+da.getSeconds());
		    */
		    //( Added by Deng Lin 1998-11-03 10:00
		    create_date.setText( (da.getYear()+1900) +"-"+
		          (da.getMonth()+1)+"-"+da.getDate()+" "+
		          da.getHours()+":"+da.getMinutes()+":"+da.getSeconds());
		    //)

		    if(Password.opr_name!=null){
		        create_opr.setText(Password.opr_name);
		    }
		    else{
		        create_opr.setText("");
		    }

		    updateBillingID(d);
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage(),b_sure).show();
		    return false;
		}
        new ErrorMessageBox(ECS.ecs,"基本资料录入成功.",b_sure).show();

        return true;
    }

    boolean insert(DCustomer_Profile d){
        d.trim();
		try {
		    symantec.itools.db.pro.Request informix_companyProfileRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    String sql="SELECT * FROM informix.tblcustprof WHERE account_code=\""+d.account_code+"\"";
		    informix_companyProfileRequest.setSQL(sql);
		    //"SELECT * FROM informix.tblcustprof");
		    informix_companyProfileRequest.setOptimisticConcurrency("All");
		    informix_companyProfileRequest.setInitialRecordPosition("First");
		    try {if (informix_companyProfile!=null) informix_companyProfile.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    informix_companyProfile = new symantec.itools.db.pro.RelationView(informix_companyProfileRequest);
		    informix_companyProfile.setName("informix_companyProfile");
		    if(!informix_companyProfile.first()){

                if(!informix_companyProfile.getNewRecord()){
                    new ErrorMessageBox(ECS.ecs,"错误: 新增客户简介时发生错误.",b_sure).show();

                    return false;
                }
            }
            if (d.account_code!=null) {
                informix_companyProfile.setString("account_code",d.account_code);
            }else {
                informix_companyProfile.setNull("account_code",1);
            }
            if (d.business_code!=null) {
                informix_companyProfile.setString("business_code",d.business_code);
            }else {
                informix_companyProfile.setNull("business_code",1);
            }
            if (d.business_desc!=null) {
                informix_companyProfile.setString("business_desc",d.business_desc);
            }else {
                informix_companyProfile.setNull("business_desc",1);
            }
            if(d.num_employee!=null){//&&dprofile.num_employee.trim()!=null){
                informix_companyProfile.setString("num_employee",d.num_employee);
            }else {
                informix_companyProfile.setNull("num_employee",4);
            }
            if(d.revenue!=null){
                informix_companyProfile.setString("revenue",d.revenue);
            }else {
                informix_companyProfile.setNull("revenue",6);
            }
            if(d.ytd_margin!=null){
                informix_companyProfile.setString("ytd_margin",d.ytd_margin);
            }else {
                informix_companyProfile.setNull("ytd_margin",6);
            }
            if(d.ytd_revenue!=null){
                informix_companyProfile.setString("ytd_revenue",d.ytd_revenue);
            }else {
                informix_companyProfile.setNull("ytd_revenue",6);
            }
            int loc;
            loc=informix_companyProfile.getCurrentRecordNumber();
            informix_companyProfile.saveMultiView();
            informix_companyProfile.goTo(loc);
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage(),b_sure).show();
		    return false;
		}
        new ErrorMessageBox(ECS.ecs,"客户简介录入成功.",b_sure).show();

        return true;
    }

    boolean  update(DCustomers d){
        d.trim();
		try {
		    if( !makeNetUser(d) || !makeNetIni(d) )
		      return false;

            updateCust(d);

            if (Password.opr_name!=null) {
                informix_company.setString("mod_opr",Password.opr_name);
            }else {
                informix_company.setNull("mod_opr",1);
            }
            java.util.Date da=new java.util.Date();
            int loc;
            loc=informix_company.getCurrentRecordNumber();
            informix_company.saveMultiView();

		    //( Added by Deng Lin 1998-11-03 10:00
		    String sql="\""+(da.getYear()+1900)+"-"+
		         (da.getMonth()+1)+"-"+da.getDate()+" "+
		         da.getHours()+":"+da.getMinutes()+":"+da.getSeconds()+".0\"";
		    //)

		    symantec.itools.db.pro.Request informix_rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    		sql="update informix.tblcustomers set (mod_time)=("+sql+") WHERE account_code=\""+d.account_code+"\"";
    		informix_rq.setSQL(sql);
    		informix_rq.executeRequest();

            //( Added by Deng Lin 1998-05-22 10:00
		    symantec.itools.db.pro.Request informix_companyRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    sql="SELECT * FROM informix.tblcustomers WHERE account_code=\""+d.account_code+"\"";
		    informix_companyRequest.setSQL(sql);
		    informix_companyRequest.setOptimisticConcurrency("All");
		    informix_companyRequest.setInitialRecordPosition("First");
		    try {if (informix_company!=null) informix_company.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    informix_company = new symantec.itools.db.pro.RelationView(informix_companyRequest);
		    informix_company.setName("informix_company");

            informix_company.goTo(loc);
            //)

		    //( Added by Deng Lin 1998-11-03 10:00
		    modify_date.setText( (da.getYear()+1900)+"-"+
		            (da.getMonth()+1)+"-"+da.getDate()+" "+
		            da.getHours()+":"+da.getMinutes()+":"+da.getSeconds());
		    //)

		    if(Password.opr_name!=null){
		        modify_opr.setText(Password.opr_name);
		    }
		    else{
		        modify_opr.setText("");
		    }

		    updateBillingID(d);
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage(),b_sure).show();
		    return false;
		}
        new ErrorMessageBox(ECS.ecs,"基本资料录入成功.",b_sure).show();

        return true;
    }

    boolean update(DCustomer_Profile d){
        d.trim();
        try{
            if (d.business_code!=null) {
                informix_companyProfile.setString("business_code",d.business_code);
            }else {
                informix_companyProfile.setNull("business_code",1);
            }
            if (d.business_desc!=null) {
                informix_companyProfile.setString("business_desc",d.business_desc);
            }else {
                informix_companyProfile.setNull("business_desc",1);
            }
            if(d.num_employee!=null){
                informix_companyProfile.setString("num_employee",d.num_employee);
            }else {
                informix_companyProfile.setNull("num_employee",4);
            }
            if(d.revenue!=null){
                informix_companyProfile.setString("revenue",d.revenue);
            }else {
                informix_companyProfile.setNull("revenue",6);
            }
            if(d.ytd_margin!=null){
                informix_companyProfile.setString("ytd_margin",d.ytd_margin);
            }else {
                informix_companyProfile.setNull("ytd_margin",6);
            }
            if(d.ytd_revenue!=null){
                informix_companyProfile.setString("ytd_revenue",d.ytd_revenue);
            }else {
                informix_companyProfile.setNull("ytd_revenue",6);
            }
            int loc;
            loc=informix_companyProfile.getCurrentRecordNumber();
            informix_companyProfile.saveMultiView();
            informix_companyProfile.goTo(loc);
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage(),b_sure).show();
            return false;
        }
        new ErrorMessageBox(ECS.ecs,"客户简介更新成功.",b_sure).show();

        return true;
    }
    boolean setbasic(String code){
        boolean result=false;
		try {
		    symantec.itools.db.pro.Request informix_companyRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    String sql="SELECT * FROM informix.tblcustomers WHERE account_code=\""+code+"\"";
		    informix_companyRequest.setSQL(sql);
		    informix_companyRequest.setOptimisticConcurrency("All");
		    informix_companyRequest.setInitialRecordPosition("First");
		    try {if (informix_company!=null) informix_company.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    informix_company = new symantec.itools.db.pro.RelationView(informix_companyRequest);
		    informix_company.setName("informix_company");
		    if(informix_company.first()){
    		    if(fetchData(dcustomer)){
    		        if(setData(dcustomer)){
    		            account_code.setEditable(false);
    		            //account_name.setEditable(false);
    		            result=true;
    		        }
    		    }

    		}
    		else{
                new ErrorMessageBox(ECS.ecs,"错误: 找不到客户记录.",account_name).show();
    		}
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage(),account_name).show();
		}
		return result;
    }
    boolean setprofile(String code){
        boolean result=false;
		try {
		    symantec.itools.db.pro.Request informix_companyProfileRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    String sql="SELECT * FROM informix.tblcustprof WHERE account_code=\""+code+"\"";
		    informix_companyProfileRequest.setSQL(sql);
		    informix_companyProfileRequest.setOptimisticConcurrency("All");
		    informix_companyProfileRequest.setInitialRecordPosition("First");
		    try {if (informix_companyProfile!=null) informix_companyProfile.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    informix_companyProfile = new symantec.itools.db.pro.RelationView(informix_companyProfileRequest);
		    informix_companyProfile.setName("informix_companyProfile");
		    if(informix_companyProfile.first()){
		        if(fetchData(dcustomer_profile)){
		            if(setData(dcustomer_profile)){
		                result=true;
		            }
		        }
		    }
		    else{
		        result=true;
		    }
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage(),account_name).show();
		}

		return result;
    }
    boolean setbilling(String code){

        boolean result=false;
	    billing.setText("");
	    try{
		    symantec.itools.db.pro.Request informix_tempRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    String sql="SELECT a.account_code,a.account_name  FROM informix.tblCustHier b,informix.tblCustomers a WHERE b.account_a=\""+code+"\" AND b.relationship=\"b\" AND a.account_code=b.account_b";
		    informix_tempRequest.setSQL(sql);
		    informix_tempRequest.setOptimisticConcurrency("All");
		    informix_tempRequest.setInitialRecordPosition("First");
		    symantec.itools.db.pro.RelationView informix_temp = new symantec.itools.db.pro.RelationView(informix_tempRequest);
		    informix_temp.setName("informix_temp");
            if(informix_temp!=null && informix_temp.first()){
                String str1=null;
                str1=informix_temp.getString("account_code");
                //str1+=","+informix_temp.getString("account_name");
                billing.setText(str1);

                result=true;
            }
            else {
            }
            //result=true;
            try {if (informix_temp!=null) informix_temp.closeMultiView();}
            catch (symjava.sql.SQLException e) {}
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage(),account_name).show();
        }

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

		    /*symantec.itools.db.pro.Request informix_tempRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    String sql="SELECT c.user_id,a.name,a.title,a.comm_mode,a.postal_code,a.email,a.phone1,a.phone2,a.fax,"+
		        "a.beeper,b.account_name FROM informix.tblcontper c,informix.tblUsers a,informix_tblcustomers b WHERE c.account_code=\""+code+
		        "\" AND c.user_id=a.user_id AND b.account_code=a.account_code";
		    sql="SELECT * from viewContPer where account_code=\""+code+"\"";
		    informix_tempRequest.setSQL(sql);
		    informix_tempRequest.setOptimisticConcurrency("All");
		    informix_tempRequest.setInitialRecordPosition("First");
		    symantec.itools.db.pro.RelationView informix_temp = new symantec.itools.db.pro.RelationView(informix_tempRequest);
		    informix_temp.setName("informix_temp");
            */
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
                    new ErrorMessageBox(ECS.ecs,"错误: 联系人("+str1+")资料错误.",contactorAdd).show();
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
                        new ErrorMessageBox(ECS.ecs,"错误: 联系人("+str1+")资料错误.",contactorAdd).show();
                    }
                    contactorList.addItem(str1);
                    contactorHashtable.put(str1.substring(0,str1.indexOf(",")),str2);
                }
                contactorList.select(0);
			    contactorList_ListSelect(null);
            }
            else{
                //new ErrorMessageBox(ECS.ecs,"No Contactor").show();
            }

            result=true;
            try {if (informix_tblcontper!=null) informix_tblcontper.closeMultiView();} catch (symjava.sql.SQLException e) {}
            try {if (informix_tbluser!=null) informix_tbluser.closeMultiView();} catch (symjava.sql.SQLException e) {}
            try {if (informix_tblcust!=null) informix_tblcust.closeMultiView();} catch (symjava.sql.SQLException e) {}
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage(),contactorAdd).show();
        }

        return result;
    }
    boolean setnetworkuserList(String code){
        boolean result=false;
	    networkuserList.clear();
        networkuserDelete.disable();
	    try{
		    symantec.itools.db.pro.Request informix_tempRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    String sql="SELECT user_id,name  FROM informix.tblUsers WHERE account_code=\""+code+"\" AND status_flag IN(\"a\",\"s\") AND network_id IS NOT NULL" ;
		    informix_tempRequest.setSQL(sql);
		    informix_tempRequest.setOptimisticConcurrency("All");
		    informix_tempRequest.setInitialRecordPosition("First");
		    symantec.itools.db.pro.RelationView informix_temp = new symantec.itools.db.pro.RelationView(informix_tempRequest);
		    informix_temp.setName("informix_temp");
            if(informix_temp.first()){
                String str1=null;
                str1=informix_temp.getString("user_id");
                str1+=","+informix_temp.getString("name");
                networkuserList.addItem(str1);
                while(informix_temp.next()){
                    str1=informix_temp.getString("user_id");
                    str1+=","+informix_temp.getString("name");
                    networkuserList.addItem(str1);
                }
                networkuserList.select(0);
                //networkuserEdit.enable();
                networkuserDelete.enable();
            }
            try {if (informix_temp != null) informix_temp.closeMultiView();} catch (symjava.sql.SQLException e) {}
            result=true;
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage(),networkuserAdd).show();
        }

        return result;
    }
    boolean setdepartmentList(String code){
        boolean result=false;
	    departmentList.clear();
	    try{
		    symantec.itools.db.pro.Request informix_tempRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    String sql="SELECT a.account_code,a.account_name  FROM informix.tblCustHier b,informix.tblCustomers a WHERE b.account_a=\""+code+"\" AND b.relationship=\"d\" AND a.account_code=b.account_b";
		    informix_tempRequest.setSQL(sql);
		    informix_tempRequest.setOptimisticConcurrency("All");
		    informix_tempRequest.setInitialRecordPosition("First");
		    symantec.itools.db.pro.RelationView informix_temp = new symantec.itools.db.pro.RelationView(informix_tempRequest);
		    informix_temp.setName("informix_temp");
            if(informix_temp.first()){
                String str1=null;
                str1=informix_temp.getString("account_code");
                str1+=","+informix_temp.getString("account_name");
                departmentList.addItem(str1);
                while(informix_temp.next()){
                    str1=informix_temp.getString("account_code");
                    str1+=","+informix_temp.getString("account_name");
                    departmentList.addItem(str1);
                }
                departmentList.select(0);
            }
            else {
                //departmentAdd.enable();
                departmentAdd.disable();
                departmentEdit.disable();
                departmentDelete.disable();
            }
            try {if (informix_temp!=null) informix_temp.closeMultiView();} catch (symjava.sql.SQLException e) {}
            result=true;
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }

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
        networkuserList.addItem(str);
        networkuserList.select(networkuserList.countItems()-1);
		nwuserAdjust();
        return true;
    }
    public boolean departmentListaddItem(String str){
        departmentList.addItem(str);
        departmentList.select(departmentList.countItems()-1);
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
        int index=networkuserList.getSelectedIndex();
        networkuserList.delItem(index);
        if(index>=networkuserList.countItems()){
            index=index-1;
        }
        networkuserList.select(index);
		nwuserAdjust();
        return true;
    }
    public boolean networkuserListdeleteItem(String id){
        int num=networkuserList.countItems();
        for(int i=0;i<num;i++){
            String temp,str=networkuserList.getItem(i);
            str=str.substring(0,str.indexOf(","));
            temp=str;
            if(str!=null){
                temp=str.trim();
            }
            if(id!=null){
                id=id.trim();
            }
            if(id.equals(temp)){
                networkuserList.delItem(i);
        		nwuserAdjust();
                return true;
            }
        }
		nwuserAdjust();
        return false;
    }

    public boolean departmentListdeleteItem(){
        int index=departmentList.getSelectedIndex();
        departmentList.delItem(index);
        if(index>=departmentList.countItems()){
            index=index-1;
        }
        departmentList.select(index);
        return true;
    }
    public boolean departmentListdeleteItem(String id){
        int num=departmentList.countItems();
        for(int i=0;i<num;i++){
            String temp,str=departmentList.getItem(i);
            str=str.substring(0,str.indexOf(","));
            temp=str;
            if(str!=null){
                temp=str.trim();
            }
            if(id!=null){
                id=id.trim();
            }
            if(id.equals(temp)){
                departmentList.delItem(i);
                return true;
            }
        }
        return false;
    }

    public  boolean billingaddItem(String str){
        billing.setText(str);
        return true;
    }
    public  boolean billingdelete(){
        billing.setText("");
        return true;
    }
	void settopLabel(String str){
	    topLabel.setText(str);
	}
    void setparentType(int type){
        parentType=type;
    }
    boolean setECSPanel(Component comp){
        if(parentType==ADD){
            ECS.setcustomerAddPanel(comp);
        }
        else if(parentType==EDIT){
            ECS.setcustomerEditPanel(comp);
        }
        else if(parentType==DELETE){
            ECS.setcustomerDeletePanel(comp);
        }
        else{
            return false;
        }
        return true;

    }
	boolean createinformix_usersRelationView(String code){
	    boolean result=false;
	    try{
   		    symantec.itools.db.pro.Request informix_usersRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
   		    String sql="SELECT * FROM informix.tblUsers WHERE account_code=\""+code+"\" OR account_code IN (SELECT account_b FROM tblCustHier WHERE account_a=\""+code+"\")";
   		    informix_usersRequest.setSQL(sql);
   		    informix_usersRequest.setOptimisticConcurrency("All");
   		    informix_usersRequest.setInitialRecordPosition("First");
   		    try {if (informix_users!=null) informix_users.closeMultiView();} catch (symjava.sql.SQLException e) {}
   		    informix_users = new symantec.itools.db.pro.RelationView(informix_usersRequest);
   		    informix_users.setName("informix_users");
   		    result=true;
   	    }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	    return result;
	}
	public static boolean deleteCustomer(String account_code){
   	    try{
    	    symantec.itools.db.pro.Request rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    	    rq.setSQL("UPDATE tblcustomers SET status_code=\"d\" WHERE account_code=\""+account_code+"\"");
    	    rq.executeRequest();
    	    rq.setSQL("DELETE FROM tblcontPer WHERE account_code=\""+account_code+"\"");
    	    rq.executeRequest();
    	    rq.setSQL("UPDATE tblUsers SET status_flag=\"d\" WHERE account_code=\""+account_code+"\"");
    	    rq.executeRequest();

            rq.setSQL("SELECT * from tblUsers WHERE status_flag='d' AND network_id IS NOT NULL AND network_id <> '' AND account_code='" + account_code + "'");
            symantec.itools.db.pro.RelationView rv = new symantec.itools.db.pro.RelationView(rq);
            if (rv.first()) {
                String nw_id;
                int rec_pos;
                do {
                    if (rv.getString("network_id") != null) {
                        nw_id = rv.getString("network_id").trim();
                        System.out.println("Deleting user: " + nw_id);
                        Person.deleteuser(nw_id);
                        rec_pos = rv.getCurrentRecordNumber();
                        rv.setNull("network_id", 4);
                        rv.setNull("network_pwd", 4);
                        rv.saveMultiView();
                        rv.goTo(rec_pos);
                    }
                }while (rv.next());
            }
            try {if (rv!=null) rv.closeMultiView();} catch (symjava.sql.SQLException e) {}

    	    rq.setSQL("SELECT * FROM tblcusthier WHERE account_b=\""+account_code+"\" OR account_a=\""+account_code+"\"");
	        rq.setOptimisticConcurrency("All");
    	    rq.setInitialRecordPosition("First");
		    //symantec.itools.db.pro.RelationView rv = new symantec.itools.db.pro.RelationView(rq);
		    //( Added by Deng Lin 1998-05-07 11:00
		    rv = new symantec.itools.db.pro.RelationView(rq);
		    //)
		    rv.setName("rv");
   		    if(rv.first()){
   		        String type;
   		        String code;
   		        do{
   		            type=rv.getString("relationship");
   		            if(type.equals("d")){
   		                code=rv.getString("account_b");
   		                deleteDepartment(code);
   		            }
   		            else if(type.equals("b")){
   		                code=rv.getString("account_b");
   		                deleteBilling(code);
   		            }
   		            else{
                        new ErrorMessageBox(ECS.ecs,"错误: 客户联系不明.").show();
   		            }
   		        }while(rv.next());
   		    }
            try {if (rv!=null) rv.closeMultiView();} catch (symjava.sql.SQLException e) {}
       	}
       	catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
       	    return false;
       	}
       	return true;
    }
    public static boolean deleteDepartment(String account_code){
   	    try{
    	    symantec.itools.db.pro.Request rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    	    rq.setSQL("UPDATE tblcustomers set status_code=\"d\" WHERE account_code=\""+account_code+"\"");
    	    rq.executeRequest();
    	    /* Deleted by Deng Lin 1998-05-22 14:00
    	    rq.setSQL("DELETE FROM tblcusthier WHERE relationship=\"d\" AND account_a=\""+account_code+"\"");
    	    */
    	    //( Added by Deng Lin 1998-05-22 14:00
    	    rq.setSQL("DELETE FROM tblcusthier WHERE relationship=\"d\" AND account_b=\""+account_code+"\"");
    	    //)
    	    rq.executeRequest();
    	    rq.setSQL("UPDATE tblUsers SET status_flag=\"d\" WHERE account_code=\""+account_code+"\"");
    	    rq.executeRequest();
    	    rq.setSQL("DELETE FROM tblcontPer WHERE account_code=\""+account_code+"\"");
    	    rq.executeRequest();

            rq.setSQL("SELECT * from tblUsers WHERE status_flag='d' AND network_id IS NOT NULL AND network_id <> '' AND account_code='" + account_code + "'");
            symantec.itools.db.pro.RelationView rv = new symantec.itools.db.pro.RelationView(rq);
            if (rv.first()) {
                String nw_id;
                int rec_pos;
                do {
                    if (rv.getString("network_id") != null) {
                        nw_id = rv.getString("network_id").trim();
                        System.out.println("Deleting user: " + nw_id);
                        Person.deleteuser(nw_id);
                        rec_pos = rv.getCurrentRecordNumber();
                        rv.setNull("network_id", 4);
                        rv.setNull("network_pwd", 4);
                        rv.saveMultiView();
                        rv.goTo(rec_pos);
                    }
                }while (rv.next());
            }
            try {if (rv!=null) rv.closeMultiView();} catch (symjava.sql.SQLException e) {}

    	    rq.setSQL("SELECT * FROM tblcusthier WHERE relationship=\"b\" AND account_a=\""+account_code+"\"");
	        rq.setOptimisticConcurrency("All");
    	    rq.setInitialRecordPosition("First");
		    //symantec.itools.db.pro.RelationView rv = new symantec.itools.db.pro.RelationView(rq);
		    //( Added by Deng Lin 1998-05-07 11:00
		    rv = new symantec.itools.db.pro.RelationView(rq);
		    //)
		    rv.setName("rv");
		    String code=null;
       	    if(rv.first()){
       	        /* Deleted by Deng Lin 1998-05-22 14:00
   		        code=rv.getString("account_a");
   		        rv.deleteRecord();
   		        rv.saveMultiView();
   		        */
   		        //( Added by Deng Lin 1998-05-22 14:00
   		        code=rv.getString("account_b");
   		        deleteBilling(code);
   		        //)
       		}

       		/* Deleted by Deng Lin 1998-05-22 14:00
       		if(code!=null){
           	    rq.setSQL("SELECT * FROM tblcusthier WHERE relationship=\"b\" AND account_b=\""+code+"\"");
    		    rq.setOptimisticConcurrency("All");
        		rq.setInitialRecordPosition("First");
   		        rv = new symantec.itools.db.pro.RelationView(rq);
   		        rv.setName("rv");
   		        if(!rv.first()){
   		            rq.setSQL("UPDATE tblcustomers SET status_code=\"d\" WHERE account_code=\""+code+"\"");
   		            rq.executeRequest();
   		            rq.setSQL("DELETE FROM tblcontPer WHERE account_code=\""+code+"\"");
   		            rq.executeRequest();
   		            rq.setSQL("UPDATE tblUsers SET status_flag=\"d\" WHERE account_code=\""+code+"\"");
   		            rq.executeRequest();
   		        }
   		    }
   		    */
   		    try {if (rv!=null) rv.closeMultiView();} catch (symjava.sql.SQLException e) {}
   		}
   		catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
   		    return false;
   		}
        return true;
    }
    public static boolean deleteBilling(String account_code){
	    try{
   		    symantec.itools.db.pro.Request rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
	        rq.setSQL("UPDATE tblcustomers SET status_code=\"d\" WHERE account_code=\""+account_code+"\"");
   		    rq.executeRequest();
   		    rq.setSQL("DELETE FROM tblcusthier WHERE relationship=\"b\" AND account_b=\""+account_code+"\"");
	        rq.executeRequest();
	        rq.setSQL("DELETE FROM tblcontPer WHERE account_code=\""+account_code+"\"");
	        rq.executeRequest();
	        rq.setSQL("UPDATE tblUsers SET status_flag=\"d\" WHERE account_code=\""+account_code+"\"");
	        rq.executeRequest();
   		}
   		catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
   		    return false;
   		}
   		return true;
    }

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
		String sql="select account_code,account_name,com_address from tblCustomers ";
		sql+=" WHERE record_class=\"c\"";
        try{
    		    symantec.itools.db.pro.Request rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    		    rq.setSQL(sql);
    		    rq.setOptimisticConcurrency("All");
    		    rq.setInitialRecordPosition("First");
    		    symantec.itools.db.pro.RelationView rv = new symantec.itools.db.pro.RelationView(rq);
    		    rv.setName("rv");
    		    boolean found = false;
    		    if(rv.first()){
    		        String s_code,s_name,s_address;
                    Component th=this;
                    while(!(th instanceof Frame)){
                        th=th.getParent();
                    }
    		        CustomerFind cf=new CustomerFind((Frame)th,this,true);
    		        do{
        		        s_name=rv.getString("account_name").trim();
    		            if (FUMs.wildSearch(s_name, name)) {
            		        s_address=rv.getString("com_address").trim();
            		        s_code=rv.getString("account_code").trim();
        	    	        cf.addItem(s_code,s_name,s_code,s_address);
        	    	        found = true;
        	    	    }
        		    }while(rv.next());
        		    if (found) {
        		        cf.show();
        		        cf.sortCol();
        		    }
                }
                try {if (rv!=null) rv.closeMultiView();} catch (symjava.sql.SQLException e) {}
	        }
	        catch(symjava.sql.SQLException e){
                new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	        }
	}

	public void doRefresh() {
	    bRetrieve_Clicked(null);
	}

	//{{DECLARE_CONTROLS
	java.awt.Button b_sure;
	java.awt.Button b_cancel;
	java.awt.Button b_help;
	symantec.itools.awt.BorderPanel borderPanel1;
	java.awt.Label topLabel;
	java.awt.TextField create_opr;
	java.awt.Label label10;
	java.awt.TextField create_date;
	java.awt.TextField modify_date;
	java.awt.Label label9;
	java.awt.Label label11;
	java.awt.TextField modify_opr;
	java.awt.Label label12;
	java.awt.Button b_retrieve;
	symantec.itools.awt.TabPanel tabPanel1;
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.Label account_nameLabel;
	symantec.itools.db.awt.TextField account_name;
	java.awt.Label account_eng_namelabel;
	symantec.itools.db.awt.TextField account_eng_name;
	java.awt.Label addresslabel;
	symantec.itools.db.awt.TextField address;
	java.awt.Label com_addresslabel1;
	symantec.itools.db.awt.TextField com_address;
	java.awt.Label postalcodeLabel;
	symantec.itools.db.awt.TextField postalcode;
	java.awt.Label legal_personlabel;
	symantec.itools.db.awt.TextField legal_person;
	java.awt.Label legal_person_tellabel;
	symantec.itools.db.awt.TextField legal_person_tel;
	java.awt.Label legal_person_faxlabel;
	symantec.itools.db.awt.TextField legal_person_fax;
	java.awt.Label contact_manlabel;
	symantec.itools.db.awt.TextField contact_man;
	java.awt.Label contact_man_tellabel;
	symantec.itools.db.awt.TextField contact_man_tel;
	java.awt.Label contact_man_faxlabel;
	symantec.itools.db.awt.TextField contact_man_fax;
	java.awt.Label cus_codelabel;
	java.awt.Choice cus_code;
	java.awt.Label declare_typelabel;
	java.awt.Checkbox radioButton1;
	CheckboxGroup Group1;
	java.awt.Checkbox radioButton2;
	java.awt.Checkbox radioButton3;
	symantec.itools.awt.shape.Rect rect1;
	java.awt.Label corp_kindlabel;
	java.awt.Checkbox radioButton01;
	CheckboxGroup Group2;
	java.awt.Checkbox radioButton02;
	java.awt.Checkbox radioButton03;
	java.awt.Checkbox radioButton04;
	java.awt.Checkbox radioButton05;
	java.awt.Checkbox radioButton06;
	java.awt.Checkbox radioButton08;
	java.awt.Checkbox radioButton09;
	symantec.itools.awt.shape.Rect rect2;
	java.awt.Label corp_licence_nolabel;
	symantec.itools.db.awt.TextField corp_licence_no;
	java.awt.Label corp_idlabel;
	symantec.itools.db.awt.TextField corp_id;
	java.awt.Label machining_corp_idlabel;
	symantec.itools.db.awt.TextField machining_corp_id;
	java.awt.Label declare_corp_idlabel;
	symantec.itools.db.awt.TextField declare_corp_id;
	java.awt.Label account_codeLabel;
	symantec.itools.db.awt.TextField account_code;
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel2;
	java.awt.Label receive_datelabel;
	symantec.itools.db.awt.FormattedTextField receive_date;
	java.awt.Label receive_oprlabel;
	java.awt.TextField receive_opr;
	java.awt.Label resume_datelabel;
	java.awt.TextField resume_date;
	java.awt.Label resume_oprlabel;
	java.awt.TextField resume_opr;
	java.awt.Label suspend_datelabel;
	java.awt.TextField suspend_date;
	java.awt.Label suspend_oprlabel;
	java.awt.TextField suspend_opr;
	java.awt.Label network_idlabel;
	java.awt.TextField network_id;
	java.awt.Label network_pwdlabel;
	java.awt.TextField network_pwd;
	java.awt.Label emaillabel;
	java.awt.TextField email;
	java.awt.Label edi_serial_nolabel;
	java.awt.TextField edi_serial_no;
	java.awt.Label software_serial_nolabel;
	java.awt.TextField software_serial_no;
	java.awt.Label inst_idlabel;
	java.awt.TextField inst_id;
	java.awt.Label account_code1label;
	java.awt.TextField account_code1;
	java.awt.Checkbox mk_netuser;
	java.awt.Checkbox mk_netini;
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel3;
	java.awt.Label business_codeLabel;
	java.awt.Label revenueLabel;
	java.awt.Label ytd_marginLabel;
	java.awt.Label ytd_revenueLabel;
	java.awt.Label business_descLabel;
	java.awt.Choice business_code;
	symantec.itools.db.awt.TextField num_employee;
	symantec.itools.db.awt.TextField revenue;
	symantec.itools.db.awt.TextField ytd_margin;
	symantec.itools.db.awt.TextField ytd_revenue;
	symantec.itools.db.awt.TextField business_desc;
	java.awt.Label num_employeeLabel;
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel4;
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
	symantec.itools.db.awt.TextField billing;
	java.awt.Button billingEdit;
	java.awt.List networkuserList;
	java.awt.Button networkuserAdd;
	java.awt.Button networkuserEdit;
	java.awt.Button networkuserDelete;
	java.awt.List departmentList;
	java.awt.Button departmentAdd;
	java.awt.Button departmentEdit;
	java.awt.Button departmentDelete;
	java.awt.Label label6;
	java.awt.Label label7;
	java.awt.Label label8;
	//}}
	public static int ADD=10;
	public static int EDIT=20;
	public static int DELETE=30;

    CustomerEdit parent;
	int parentType;
	boolean isDelete=false;
    boolean isBasicNew;
    boolean isProfileNew;
    boolean isBasicModified;
    boolean isProfileModified;
    boolean isExistBillingAccount;
    String accountcode;
    String accountname;
    Person person;
    DCustomers dcustomer;
    DCustomer_Profile dcustomer_profile;
    Hashtable contactorHashtable;
    Hashtable htb_buscode;
    symantec.itools.db.pro.RelationView informix_company = null;
    symantec.itools.db.pro.RelationView informix_companyProfile = null;
    symantec.itools.db.pro.RelationView informix_users = null;
    symantec.itools.db.pro.RelationView informix_contpers = null;

	//{{DECLARE_MENUS
	//}}
}
