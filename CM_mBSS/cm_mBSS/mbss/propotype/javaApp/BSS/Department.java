/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;
import java.util.*;
public class Department extends Panel implements Basic {
	void tabPanel1_Action(Event event) {
		// to do: place event handler code here.
		show();
	}

	void accountName_EnterHit(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

        find(account_name.getText());

		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void accountName_LostFocus(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

        find(account_name.getText());

		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void billingDelete_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
	    Billing billingedit;

		    String code=billing.getText().trim();
		    if(code.length()>0){
    	        billingedit=new Billing(this,informix_users);
    	        if(billingedit.init(code)){
    	            billingedit.setparent(this,accountcode);
    	            billingedit.settopLabel("删除部门帐号");
    	            billingedit.setparentType(parentType);
    	            billingedit.setisDelete(true);
    	            if(setECSPanel(billingedit)){

    	            }
    	            else{

    	            }
    	        }
    	    }
    	    else{
    	        billingAdd.enable();
    	        billingEdit.disable();
    	        billingDelete.disable();
    	    }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void billingEdit_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

	    Billing billingedit;

		    String code=billing.getText().trim();
		    if(code.length()>0){
    	        billingedit= new Billing(this,informix_users);
    	        if(billingedit.init(code)){
    	            billingedit.setparent(this,accountcode);
    	            billingedit.settopLabel("编辑部门帐号");
    	            billingedit.setparentType(parentType);
    	            if(setECSPanel(billingedit)){

    	            }
    	            else{

    	            }
    	        }
    	    }
    	    else{
    	        billingAdd.enable();
    	        billingEdit.disable();
    	        billingDelete.disable();
    	    }

		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void billingAdd_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

	    Billing billingadd;
	    String str;
	    str=billing.getText();
	    str=str.trim();

	    if(str.length()>0){
	        billingAdd.disable();
	        billingEdit.enable();
	        billingDelete.enable();
	    }
	    else
	    {
            billingadd=new Billing(this,informix_users);
            billingadd.setparent(this,accountcode);
	        billingadd.setisBasicNew(true);
	        billingadd.settopLabel("增加部门帐号");
	        billingadd.setparentType(parentType);
	        billingadd.setDefault();
	        if(setECSPanel(billingadd)){

	        }
	        else{

	        }
	    }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}
	
    void nwuserAdjust() {
        if (networkuserList.countItems()<=0) {
            networkuserDelete.disable();
            networkuserEdit.disable();
        }
        else {
            networkuserDelete.enable();
            networkuserEdit.enable();
        }
    }

	void networkDelete_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		person=new Person(informix_users);
		person.setparent(this,accountcode,accountname);
		person.setisContactor(false);
		person.setisNew(false);
		person.setisAdd(false);
		person.setisDelete(true);
		String userid=networkuserList.getSelectedItem();
		userid=userid.substring(0,userid.indexOf(","));
		if(person.init(userid)){
		    person.settopLabel("删除部门网络用户");
    	    person.setparentType(parentType);
    	    if(setECSPanel(person)){

    	    }
    	    else{

    	    }
		}
		else{
            new ErrorMessageBox(ECS.ecs,"错误: 打开用户时发生错误.").show();
		}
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
		    person.settopLabel("编辑部门网络用户");
		    person.setparentType(parentType);
		    if(setECSPanel(person)){

		    }
		    else{


		    }
		}
		else{
            new ErrorMessageBox(ECS.ecs,"错误: 打开用户时发生错误.").show();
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
		person.settopLabel("增加部门网络用户");
		person.setparentType(parentType);
		if(setECSPanel(person)){

		}
		else{

		}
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
		    person.settopLabel("删除部门联络人");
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
		    person.settopLabel("编辑部门联络人");
		    person.setparentType(parentType);
		    if(setECSPanel(person)){

		    }
		    else{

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
		person.settopLabel("增加部门联络人");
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

		try {
		    informix_department.restartMultiView();
		    if(informix_department.first()){
    		    if(fetchData(dcustomer)){
    		        if(setData(dcustomer)){
    		        }
    		    }

    		}
    		else{
                new ErrorMessageBox(ECS.ecs,"注意: 没有客户.").show();
		        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
                return;
    		}
		    informix_users.restartMultiView();
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}

		if(setcontactorList(accountcode)){

		}
		if(setbilling(accountcode)){

		}
		if(setnetworkuserList(accountcode)){

		}
//        new ErrorMessageBox(ECS.ecs,"Successful").show();
        contactorAdjust();
        nwuserAdjust();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}


	void bSure_Clicked(Event event) {

        if(!getData(dcustomer)){
//            new ErrorMessageBox(ECS.ecs,"Can't get data ").show();

            return;
        }
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

        if(isDelete){
   		    try{
       		    symantec.itools.db.pro.Request rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
       		    rq.setSQL("UPDATE tblcustomers set status_code=\"d\" WHERE account_code=\""+accountcode+"\"");
       		    rq.executeRequest();
       		    rq.setSQL("DELETE FROM tblcusthier WHERE relationship=\"d\" AND account_a=\""+parent_accountcode+"\" AND account_b=\""+accountcode+"\"");
       		    rq.executeRequest();
       		    
       		    rq.setSQL("UPDATE tblUsers SET status_flag=\"d\" WHERE account_code=\""+accountcode+"\"");
       		    rq.executeRequest();
       		    
                rq.setSQL("SELECT * from tblUsers WHERE status_flag='d' AND network_id IS NOT NULL AND network_id <> '' AND account_code='" + account_code + "'");
                symantec.itools.db.pro.RelationView rv = new symantec.itools.db.pro.RelationView(rq);
                if (rv.first()) {
                    String nw_id;
                    int rec_pos;
                    do {
                        if (rv.getString("network_id") != null) {
                            nw_id = rv.getString("network_id").trim();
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
            
       		    rq.setSQL("DELETE FROM tblcontPer WHERE account_code=\""+accountcode+"\"");
       		    rq.executeRequest();

       		    rq.setSQL("SELECT * FROM tblcusthier WHERE relationship=\"b\" AND account_a=\""+accountcode+"\"");
		        rq.setOptimisticConcurrency("All");
    		    rq.setInitialRecordPosition("First");
		        //symantec.itools.db.pro.RelationView rv = new symantec.itools.db.pro.RelationView(rq);
		        rv.setName("rv");
		        String code=null;
       		    if(rv!=null && rv.first()){
   		            code=rv.getString("account_b");
   		            rv.deleteRecord();
   		            rv.saveMultiView();
       		    }
       		    try {if (rv!=null) rv.closeMultiView();} catch (symjava.sql.SQLException e) {}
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
    		    try {if (rv!=null) rv.closeMultiView();} catch (symjava.sql.SQLException e) {}
       		    parent.departmentListdeleteItem(accountcode);
                new ErrorMessageBox(ECS.ecs,"成功删除.").show();

       		    bCancel_Clicked(null);
       		}
       		catch(symjava.sql.SQLException e){
                new ErrorMessageBox(ECS.ecs,"错误: 删除失败. " + e.getMessage()).show();
       		}
		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

            return;
        }

		if(isBasicNew){
		    if(insert(dcustomer)){
		        accountcode=dcustomer.account_code;
		        accountname=dcustomer.account_name;
		        b_retrieve.enable();
		        parent.departmentListaddItem(accountcode+","+accountname);
		        int index=tabPanel1.getCurrentPanelNdx();
		        tabPanel1.add(keyPressManagerPanel3);
        		contactorList.reshape(12,27,144,84);
        		networkuserList.reshape(180,135,156,110);
		        tabPanel1.showTabPanel(index);
		        setisBasicNew(false);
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
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}



	public Department() {
        ECS.ecs.add(this);

		//{{INIT_CONTROLS
 		setLayout(null);
		resize(insets().left + insets().right + 576,insets().top + insets().bottom + 424);
		setBackground(new Color(12632256));
		tabPanel1 = new symantec.itools.awt.TabPanel();
		tabPanel1.setLayout(null);
		tabPanel1.reshape(insets().left + 12,insets().top + 60,552,336);
		add(tabPanel1);
		{
			java.lang.String[] tempString = new java.lang.String[3];
			tempString[0] = new java.lang.String("基本资料");
			tempString[1] = new java.lang.String("附属资料");
			tabPanel1.setPanelLabels(tempString);
		}
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(12,33,528,292);
		tabPanel1.add(keyPressManagerPanel1);
		account_nameLabel = new java.awt.Label("名称:",Label.RIGHT);
		account_nameLabel.reshape(12,3,72,24);
		account_nameLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(account_nameLabel);
		account_codeLabel = new java.awt.Label("编号:",Label.RIGHT);
		account_codeLabel.reshape(276,3,56,20);
		account_codeLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(account_codeLabel);
		phone1Label = new java.awt.Label("电话一:",Label.RIGHT);
		phone1Label.reshape(12,27,68,20);
		phone1Label.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(phone1Label);
		faxLabel = new java.awt.Label("传真机:",Label.RIGHT);
		faxLabel.reshape(264,27,68,20);
		faxLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(faxLabel);
		phone2Label = new java.awt.Label("电话二:",Label.RIGHT);
		phone2Label.reshape(12,51,68,20);
		phone2Label.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(phone2Label);
		status_codeLabel = new java.awt.Label("状态:",Label.RIGHT);
		status_codeLabel.reshape(276,51,56,20);
		status_codeLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(status_codeLabel);
		addressLabel = new java.awt.Label("地址:",Label.RIGHT);
		addressLabel.reshape(24,75,56,20);
		addressLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(addressLabel);
		cityLabel = new java.awt.Label("城市:",Label.RIGHT);
		cityLabel.reshape(36,135,44,20);
		cityLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(cityLabel);
		provincelabel = new java.awt.Label("省市：");
		provincelabel.reshape(192,135,50,18);
		keyPressManagerPanel1.add(provincelabel);
		countryLabel = new java.awt.Label("国家:",Label.RIGHT);
		countryLabel.reshape(348,135,56,20);
		countryLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(countryLabel);
		postalcodeLabel = new java.awt.Label("邮政号码:");
		postalcodeLabel.reshape(7,159,72,24);
		postalcodeLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(postalcodeLabel);
		service_dateLabel = new java.awt.Label("服务日期:",Label.RIGHT);
		service_dateLabel.reshape(252,159,104,20);
		service_dateLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(service_dateLabel);
		notesLabel = new java.awt.Label("备忘:",Label.RIGHT);
		notesLabel.reshape(0,183,60,20);
		notesLabel.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(notesLabel);
		account_name = new symantec.itools.db.awt.TextField();
		account_name.reshape(84,3,168,20);
		account_name.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(account_name);
		account_code = new symantec.itools.db.awt.TextField();
		account_code.reshape(336,3,168,20);
		account_code.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(account_code);
		phone1 = new symantec.itools.db.awt.TextField();
		phone1.reshape(84,27,168,20);
		phone1.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(phone1);
		fax = new symantec.itools.db.awt.TextField();
		fax.reshape(336,27,168,20);
		fax.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(fax);
		phone2 = new symantec.itools.db.awt.TextField();
		phone2.reshape(84,51,168,20);
		phone2.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(phone2);
		status_code = new java.awt.Choice();
		status_code.addItem("active");
		status_code.addItem("suspend");
		status_code.addItem("delete");
		keyPressManagerPanel1.add(status_code);
		status_code.reshape(336,51,168,21);
		status_code.setFont(new Font("Dialog", Font.BOLD, 12));
		address = new java.awt.TextArea();
		address.reshape(84,75,419,53);
		keyPressManagerPanel1.add(address);
		city = new symantec.itools.db.awt.TextField();
		city.reshape(84,135,96,20);
		city.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(city);
		province = new java.awt.TextField();
		province.reshape(240,135,103,20);
		keyPressManagerPanel1.add(province);
		country = new symantec.itools.db.awt.TextField();
		country.reshape(408,135,96,20);
		country.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(country);
		postalcode = new symantec.itools.db.awt.TextField();
		postalcode.reshape(84,159,94,20);
		postalcode.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(postalcode);
		service_date = new symantec.itools.awt.FormattedTextField();
		service_date.reshape(360,159,143,20);
		service_date.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1.add(service_date);
		notes = new java.awt.TextArea();
		notes.reshape(24,207,480,69);
		keyPressManagerPanel1.add(notes);

		keyPressManagerPanel3 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel3.setLayout(null);
		keyPressManagerPanel3.reshape(12,33,528,292);
		tabPanel1.add(keyPressManagerPanel3);
		contactorList = new java.awt.List(0,false);
		keyPressManagerPanel3.add(contactorList);
		contactorList.reshape(12,27,144,84);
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
		label5.reshape(0,3,60,24);
		label5.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(label5);
		department = new symantec.itools.db.awt.TextField();
		department.setEditable(false);
		department.disable();
		department.reshape(204,87,108,20);
		department.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(department);
		title = new symantec.itools.db.awt.TextField();
		title.setEditable(false);
		title.disable();
		title.reshape(204,63,108,20);
		title.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(title);
		comm_content = new symantec.itools.db.awt.TextField();
		comm_content.setEditable(false);
		comm_content.disable();
		comm_content.reshape(336,87,180,20);
		comm_content.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(comm_content);
		comm_mode = new symantec.itools.db.awt.TextField();
		comm_mode.setEditable(false);
		comm_mode.disable();
		comm_mode.reshape(396,63,120,20);
		keyPressManagerPanel3.add(comm_mode);
		billing = new symantec.itools.db.awt.TextField();
		billing.setEditable(false);
		billing.disable();
		billing.reshape(12,135,144,20);
		billing.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(billing);
		billingAdd = new java.awt.Button("新增");
		billingAdd.reshape(12,255,36,24);
		billingAdd.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(billingAdd);
		billingEdit = new java.awt.Button("编辑");
		billingEdit.reshape(60,255,36,24);
		billingEdit.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(billingEdit);
		billingDelete = new java.awt.Button("删除");
		billingDelete.reshape(108,255,36,24);
		billingDelete.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(billingDelete);
		networkuserList = new java.awt.List(0,false);
		keyPressManagerPanel3.add(networkuserList);
		networkuserList.reshape(180,135,156,110);
		networkuserList.setFont(new Font("Dialog", Font.BOLD, 12));
		networkuserAdd = new java.awt.Button("新增 ");
		networkuserAdd.reshape(192,255,36,24);
		networkuserAdd.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(networkuserAdd);
		networkuserEdit = new java.awt.Button("编辑");
		networkuserEdit.reshape(240,255,36,24);
		networkuserEdit.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(networkuserEdit);
		networkuserDelete = new java.awt.Button("删除");
		networkuserDelete.reshape(288,255,36,24);
		networkuserDelete.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(networkuserDelete);
		label6 = new java.awt.Label("帐号");
		label6.reshape(12,111,108,25);
		label6.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(label6);
		label7 = new java.awt.Label("网络用户");
		label7.reshape(168,111,72,24);
		label7.setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel3.add(label7);
		b_sure = new java.awt.Button("确认");
		b_sure.reshape(insets().left + 24,insets().top + 396,72,24);
		b_sure.setFont(new Font("Dialog", Font.BOLD, 12));
		add(b_sure);
		b_cancel = new java.awt.Button("返回");
		b_cancel.reshape(insets().left + 108,insets().top + 396,72,24);
		b_cancel.setFont(new Font("Dialog", Font.BOLD, 12));
		add(b_cancel);
		b_help = new java.awt.Button("帮助");
		b_help.reshape(insets().left + 480,insets().top + 396,72,24);
		b_help.setFont(new Font("Dialog", Font.BOLD, 12));
		add(b_help);
		borderPanel1 = new symantec.itools.awt.BorderPanel();
		borderPanel1.setLayout(null);
		borderPanel1.reshape(insets().left + 24,insets().top + 12,533,48);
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
		create_opr.disable();
		create_opr.reshape(228,2,96,20);
		create_opr.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(create_opr);
		label10 = new java.awt.Label("加入日期:");
		label10.reshape(336,2,72,22);
		label10.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(label10);
		create_date = new java.awt.TextField();
		create_date.setEditable(false);
		create_date.disable();
		create_date.reshape(408,2,108,20);
		create_date.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(create_date);
		modify_date = new java.awt.TextField();
		modify_date.setEditable(false);
		modify_date.disable();
		modify_date.reshape(408,20,108,20);
		modify_date.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(modify_date);
		label9 = new java.awt.Label("加入人员:");
		label9.reshape(156,2,72,22);
		label9.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(label9);
		label11 = new java.awt.Label("修改人员:");
		label11.reshape(156,20,72,22);
		label11.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(label11);
		modify_opr = new java.awt.TextField();
		modify_opr.setEditable(false);
		modify_opr.disable();
		modify_opr.reshape(228,20,96,20);
		modify_opr.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(modify_opr);
		label12 = new java.awt.Label("修改日期:");
		label12.reshape(336,20,72,22);
		label12.setFont(new Font("Dialog", Font.BOLD, 12));
		borderPanel1.add(label12);
		b_retrieve = new java.awt.Button("重取数据");
		b_retrieve.reshape(372,396,72,24);
		b_retrieve.disable();
		add(b_retrieve);

		//}}
		disableNetworkuser();
// Patrick 06.12
//		service_date.setMask("99/-99/-99/ 99/:99/:99");
		service_date.setMask("99/-99/-99");
		service_date.setText("");
// Patrick 06/17
        service_date.setEditable(false);

		tabPanel1.showTabPanel(0);
		tabPanel1.removeTabPanel(1);
        dcustomer=new DCustomers();
        contactorHashtable=new Hashtable(5);
        ECS.ecs.remove(this);
        account_name.requestFocus();
		//{{INIT_MENUS
		//}}
	}
    public synchronized void show() {
    	super.show();
		if (status_code!=null) status_code.reshape(336,51,168,21);
		if (contactorList!=null) contactorList.reshape(12,27,144,84);
		if (networkuserList!=null) networkuserList.reshape(180,135,156,110);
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
		if (event.target == billingAdd && event.id == Event.ACTION_EVENT) {
			billingAdd_Clicked(event);
			return true;
		}
		if (event.target == billingEdit && event.id == Event.ACTION_EVENT) {
			billingEdit_Clicked(event);
			return true;
		}
		if (event.target == billingDelete && event.id == Event.ACTION_EVENT) {
			billingDelete_Clicked(event);
			return true;
		}
		if (event.target == account_code && event.id == Event.KEY_PRESS) {
			/* Deleted by Deng Lin 1998-07-17 15:00
			Password.charTxtProc(event,9);
			*/
			//( Added by Deng Lin 1998-07-17 15:00
			// Update 9 to 10
			Password.charTxtProc(event,10);
			//)
		}
		if (event.target==account_name && event.id==Event.KEY_PRESS){
			//( Added by Deng Lin 1998-09-14 15:00
			// Update 30 to 60
			Password.charTxtProc(event,60);
			//
		}
		if (event.target==address && event.id==Event.KEY_PRESS){
			Password.charTxtAreaProc(event,40);
		}
		if (event.target==city && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,10);
		}
		if (event.target==country && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,10);
		}
		if (event.target==postalcode && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,10);
		}
		if (event.target==fax && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,15);
		}
		if (event.target==phone1 && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,15);
		}
		if (event.target==phone2 && event.id==Event.KEY_PRESS){
			Password.charTxtProc(event,15);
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
		return super.handleEvent(event);
	}
    public void disableNetworkuser(){
        networkuserAdd.disable();
        networkuserEdit.disable();
        networkuserDelete.disable();
    }
    public void enableNetworkuser(){
        networkuserAdd.enable();
    }

	boolean init(String code){
 	    boolean result=false;
	    if(setbasic(code)){
	        b_retrieve.enable();
            accountcode=dcustomer.account_code;
            account_code.setEditable(false);
	        accountname=dcustomer.account_name;
 		    int index=tabPanel1.getCurrentPanelNdx();
		    tabPanel1.add(keyPressManagerPanel3);
		    contactorList.reshape(12,39,168,66);
		    networkuserList.reshape(252,195,204,126);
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
	void setparent(Basic p,String p_code){
	    parent=p;
	    parent_accountcode=p_code;
	}
	void setisBasicNew(boolean isnew){
	    isBasicNew=isnew;
	    if(isBasicNew){
            account_name.setEditable(true);
            account_code.setEditable(true);
	    }
	    else{
//            account_name.setEditable(false);
            account_code.setEditable(false);
	    }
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
	    isExistBillingAccount=is;
	    if(is){
	        billingAdd.disable();
	        billingEdit.enable();
	        billingDelete.enable();
	    }
	    else{
	        billingAdd.enable();
	        billingEdit.disable();
	        billingDelete.disable();
	    }
	}
	void setisDelete(boolean is){
	    isDelete=is;
	}

// Patrick 06/18
    public void setSvcDate() {
        dcustomer.service_date = getSvcDate();
        if (dcustomer.service_date != null && dcustomer.service_date.indexOf(':')==-1) dcustomer.service_date += " 00:00:00";
        if(dcustomer.service_date!=null){
            service_date.setText(dcustomer.service_date.substring(2,10));
        }
        else{
            service_date.setText("");
        }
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
            d.account_code=informix_department.getString("account_code");
            d.account_name=informix_department.getString("account_name");
            d.record_class=informix_department.getString("record_class");
            d.status_code=informix_department.getString("status_code");
            d.address=informix_department.getString("address");
            d.city=informix_department.getString("city");
            d.province=informix_department.getString("province");
            d.country=informix_department.getString("country");
            d.postalcode=informix_department.getString("postalcode");
            d.fax=informix_department.getString("fax");
            d.phone1=informix_department.getString("phone1");
            d.phone2=informix_department.getString("phone2");
// Patrick 06/18
//            d.service_date=informix_department.getString("service_date");
            d.service_date = getSvcDate();
            if (d.service_date != null && d.service_date.indexOf(':')==-1) d.service_date += " 00:00:00";
            d.create_opr=informix_department.getString("create_opr");
            d.create_time=informix_department.getTimestamp("create_time");
            d.mod_opr=informix_department.getString("mod_opr");
            d.mod_time=informix_department.getTimestamp("mod_time");
            //d.notes=informix_department.getString("notes");
            d.trim();
            result=true;
		} catch (symjava.sql.SQLException e) {
             new ErrorMessageBox(ECS.ecs, "错误: " + e.getMessage()).show();
		}
 		return result;
	}
	boolean fetchData(DCustomer_Profile d){
	    boolean result=false;
        return result;
	}
	boolean setData(DCustomers d){
        d.trim();
        account_code.setText(d.account_code);
        account_name.setText(d.account_name);
        String str;
        if(d.status_code.equals("a")){
            str="active";
        }
        else if(d.status_code.equals("s")){
            str="suspend";
        }
        else{
            str="delete";
        }

        status_code.select(str);
        if(d.address!=null){
            address.setText(d.address);
        }
        else{
            address.setText("");
        }
        if(d.city!=null)
            city.setText(d.city);
        else
            city.setText("");
        if(d.province!=null)
            province.setText(d.province);
        else
            province.setText("");
        if(d.country!=null)
            country.setText(d.country);
        else
            country.setText("");
        if(d.postalcode!=null)
            postalcode.setText(d.postalcode);
        else
            postalcode.setText("");

        if(d.fax!=null)
            fax.setText(d.fax);
        else
            fax.setText("");

        if(phone1!=null)
            phone1.setText(d.phone1);
        else
            phone1.setText("");

        if(phone2!=null)
            phone2.setText(d.phone2);
        else
            phone2.setText("");

        if(d.service_date!=null){
// Patrick 06/12
//            service_date.setText(d.service_date.substring(2,19));
            service_date.setText(d.service_date.substring(2,10));
        }
        else{
            service_date.setText("");
        }
        if(d.notes!=null)
            notes.setText(d.notes);
        else
            notes.setText("");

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
            create_date.setText( (d.create_time.getYear()+1900)+"-"+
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
	    return true;
	}

	public boolean getData(DCustomers data){
	    data.account_code=account_code.getText();
	    if(data.account_code!=null){
	        data.account_code=data.account_code.trim();
    	    if(data.account_code.equals("")){
    	        data.account_code=null;
    	    }
    	}
	    data.account_name=account_name.getText();
	    if(data.account_name!=null){
	        data.account_name=data.account_name.trim();
    	    if(data.account_name.equals("")){
    	        data.account_name=null;
    	    }
    	}
	    data.address=address.getText();
	    if(data.address!=null){
	        data.address=data.address.trim();
    	    if(data.address.equals("")){
    	        data.address=null;
    	    }
    	}
	    data.postalcode=postalcode.getText();
	    if(data.postalcode!=null){
	        data.postalcode=data.postalcode.trim();
    	    if(data.postalcode.equals("")){
    	        data.postalcode=null;
    	    }
    	}
	    data.service_date=service_date.getText();
	    if(data.service_date!=null){
	        data.service_date=data.service_date.trim();
    	    if(data.service_date.equals("")){
    	        data.service_date=null;
    	    }
// Patrick 06/12
            else {
                if (data.service_date.indexOf('-') == -1) data.service_date += " 00:00:00";
            }
    	}
// Patick 06/18
//        if (data.account_code==null||data.account_name==null||data.address==null|data.postalcode==null||data.service_date==null){
//            new ErrorMessageBox(ECS.ecs,"*** SQLException caught ***\n客户名称、帐号、地址、邮政编码和开始服务日期不能为空！").show();
//            return false;
//        }
//        if(data.service_date!=null){
//            data.service_date =DateVerify.verify(data.service_date);
//        }
//        if(data.service_date==null){
//            new ErrorMessageBox(ECS.ecs,"Invalid start date").show();
//                return false;
//        }
        if (data.account_code==null||data.account_name==null||data.address==null|data.postalcode==null){
            new ErrorMessageBox(ECS.ecs,"错误: 客户名称、编号、地址、邮政编码和开始服务日期不能为空！").show();
            return false;
        }

        data.record_class="d";
        data.status_code=(status_code.getSelectedItem()).substring(0,1);
        data.city=city.getText();
        data.province=province.getText();
        data.country=country.getText();
        data.fax=fax.getText();
        data.phone1=phone1.getText();
        data.phone2=phone2.getText();
        data.notes=notes.getText();
	    return true;
	}
	boolean getData(DCustomer_Profile dp){
	    return true;
	}
    boolean  insert(DCustomers d){
        d.trim();
		try {
		    symantec.itools.db.pro.Request informix_departmentRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    String sql="SELECT * FROM informix.tblcustomers WHERE account_code=\""+d.account_code+"\"";
		    informix_departmentRequest.setSQL(sql);
		    informix_departmentRequest.setOptimisticConcurrency("All");
		    informix_departmentRequest.setInitialRecordPosition("First");
		    try {if (informix_department!=null) informix_department.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    informix_department = new symantec.itools.db.pro.RelationView(informix_departmentRequest);
		    informix_department.setName("informix_department");

		    symantec.itools.db.pro.Request informix_custHierRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    sql="SELECT * FROM informix.tblcusthier WHERE account_a=\""+parent_accountcode+"\" AND account_b=\""+d.account_code+"\"";
		    informix_custHierRequest.setSQL(sql);
		    informix_custHierRequest.setOptimisticConcurrency("All");
		    informix_custHierRequest.setInitialRecordPosition("First");
		    try {if (informix_custHier!=null) informix_custHier.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    informix_custHier = new symantec.itools.db.pro.RelationView(informix_custHierRequest);
		    informix_custHier.setName("informix_custHier");


		    if(informix_department.first()){

                    new ErrorMessageBox(ECS.ecs,"错误: Account Code 重复.").show();
                    return false;
		    }
		    else{

                if(!informix_department.getNewRecord()){
                    new ErrorMessageBox(ECS.ecs,"错误:  新增记录失败.").show();
                    return false;
                }
            }
            if(!informix_custHier.first()){
                if(!informix_custHier.getNewRecord()){
                    new ErrorMessageBox(ECS.ecs,"错误:  新增关系记录失败.").show();
                    return false;
                }
            }

            informix_department.setString("account_code",d.account_code);
            informix_department.setString("account_name",d.account_name);
            if(d.record_class!=null)
                informix_department.setString("record_class",d.record_class);
            else
                informix_department.setNull("record_class",1);
            if(d.status_code!=null)
                informix_department.setString("status_code",d.status_code);
            else
                informix_department.setNull("status_code",1);
            if(d.address!=null)
                informix_department.setString("address",d.address);
            else
                informix_department.setNull("address",1);
            if(d.city!=null)
                informix_department.setString("city",d.city);
            else
                informix_department.setNull("city",1);
            if(d.province!=null){
                informix_department.setString("province",d.province);
            }
            else{
                informix_department.setNull("province",1);
            }
            if(d.country!=null)
                informix_department.setString("country",d.country);
            else
                informix_department.setNull("country",1);
            if(d.postalcode!=null)
                informix_department.setString("postalcode",d.postalcode);
            else
                informix_department.setNull("postalcode",1);
            if(d.fax!=null)
                informix_department.setString("fax",d.fax);
            else
                informix_department.setNull("fax",1);
            if(d.phone1!=null)
                informix_department.setString("phone1",d.phone1);
            else
                informix_department.setNull("phone1",1);
            if(d.phone2!=null)
                informix_department.setString("phone2",d.phone2);
            else
                informix_department.setNull("phone2",1);
            if(Password.opr_name!=null)
                informix_department.setString("create_opr",Password.opr_name);
            else
                informix_department.setNull("create_opr",1);
            informix_custHier.setString("relationship","d");
            informix_custHier.setString("account_b",d.account_code);
            informix_custHier.setString("account_a",parent_accountcode);
            int loc;
            loc=informix_department.getCurrentRecordNumber();
            informix_department.saveMultiView();
            
            /* Deleted by Deng Lin 1998-07-23 14:00
            informix_department.goTo(loc);
            */
            
            Date da=new Date();
            /* Deleted by Deng Lin 1998-11-03 10:00
            // Y2K Error
		    sql="\""+da.getYear()+"-"+(da.getMonth()+1)+"-"+da.getDate()+" "+da.getHours()+":"+da.getMinutes()+":"+da.getSeconds()+".0\"";
		    */
		    //( Added by Deng Lin 1998-11-03 10:00
		    sql="\""+ (da.getYear()+1900) +"-"+
		        (da.getMonth()+1)+"-"+da.getDate()+" "+
		        da.getHours()+":"+da.getMinutes()+":"+da.getSeconds()+".0\"";
		    //)
		    
		    symantec.itools.db.pro.Request informix_rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
// Patrick 06/18
//    		if(d.service_date==null){
//    		    sql+=",NULL)";
//    		}
//    		else{
//    		    sql+=",\""+d.service_date+"\")";
//    		}
//    		sql="update informix.tblcustomers set (create_time,service_date)=("+sql+" WHERE account_code=\""+dcustomer.account_code+"\"";
    		sql="update informix.tblcustomers set (create_time)=("+sql+") WHERE account_code=\""+dcustomer.account_code+"\"";
    		informix_rq.setSQL(sql);
		    informix_rq.executeRequest();

            //( Added by Deng Lin 1998-07-23 14:00
		    informix_departmentRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    sql="SELECT * FROM informix.tblcustomers WHERE account_code=\""+d.account_code+"\"";
		    informix_departmentRequest.setSQL(sql);
		    informix_departmentRequest.setOptimisticConcurrency("All");
		    informix_departmentRequest.setInitialRecordPosition("First");
		    try {if (informix_department!=null) informix_department.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    informix_department = new symantec.itools.db.pro.RelationView(informix_departmentRequest);
		    informix_department.setName("informix_department");

            informix_department.goTo(loc);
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


            loc=informix_custHier.getCurrentRecordNumber();
            informix_custHier.saveMultiView();
            informix_custHier.goTo(loc);

		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		    return false;
		}
        new ErrorMessageBox(ECS.ecs,"基本资料录入成功.").show();

         return true;
    }
    boolean insert(DCustomer_Profile d){
        boolean result=false;
        return result;
    }
    boolean  update(DCustomers d){
        d.trim();
		try {
            informix_department.setString("account_code",d.account_code);
            informix_department.setString("account_name",d.account_name);
            if(d.record_class!=null)
                informix_department.setString("record_class",d.record_class);
            else
                informix_department.setNull("record_class",1);
            if(d.status_code!=null)
                informix_department.setString("status_code",d.status_code);
            else
                informix_department.setNull("status_code",1);
            if(d.address!=null)
                informix_department.setString("address",d.address);
            else
                informix_department.setNull("address",1);
            if(d.city!=null)
                informix_department.setString("city",d.city);
            else
                informix_department.setNull("city",1);
            if(d.province!=null){
                informix_department.setString("province",d.province);
            }
            else{
                informix_department.setNull("province",1);
            }
            if(d.country!=null)
                informix_department.setString("country",d.country);
            else
                informix_department.setNull("country",1);
            if(d.postalcode!=null)
                informix_department.setString("postalcode",d.postalcode);
            else
                informix_department.setNull("postalcode",1);
            if(d.fax!=null)
                informix_department.setString("fax",d.fax);
            else
                informix_department.setNull("fax",1);
            if(d.phone1!=null)
                informix_department.setString("phone1",d.phone1);
            else
                informix_department.setNull("phone1",1);
            if(d.phone2!=null)
                informix_department.setString("phone2",d.phone2);
            else
                informix_department.setNull("phone2",1);
            if(Password.opr_name!=null)
                informix_department.setString("mod_opr",Password.opr_name);
            else
                informix_department.setNull("mod_opr",1);
            int loc;
            loc=informix_department.getCurrentRecordNumber();
            informix_department.saveMultiView();

            /* Deleted by Deng Lin 1998-05-22 10:00
            informix_department.goTo(loc);
            */

            Date da=new Date();
            /* Deleted by Deng Lin 1998-11-03 10:00
            // Y2K Error
		    String sql="\""+da.getYear()+"-"+(da.getMonth()+1)+"-"+da.getDate()+" "+da.getHours()+":"+da.getMinutes()+":"+da.getSeconds()+".0\"";
		    */
		    //( Added by Deng Lin 1998-11-03 10:00
		    String sql="\""+ (da.getYear()+1900) +"-"+
		              (da.getMonth()+1)+"-"+da.getDate()+" "+
		              da.getHours()+":"+da.getMinutes()+":"+da.getSeconds()+".0\"";
		    //)
		    
		    symantec.itools.db.pro.Request informix_rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    		sql="update informix.tblcustomers set (mod_time)=("+sql+") WHERE account_code=\""+dcustomer.account_code+"\"";
    		informix_rq.setSQL(sql);
		    informix_rq.executeRequest();

            //( Added by Deng Lin 1998-05-22 10:00
		    symantec.itools.db.pro.Request informix_departmentRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    sql="SELECT * FROM informix.tblcustomers WHERE account_code=\""+d.account_code+"\"";
		    informix_departmentRequest.setSQL(sql);
		    informix_departmentRequest.setOptimisticConcurrency("All");
		    informix_departmentRequest.setInitialRecordPosition("First");
		    try {if (informix_department!=null) informix_department.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    informix_department = new symantec.itools.db.pro.RelationView(informix_departmentRequest);
		    informix_department.setName("informix_department");

            informix_department.goTo(loc);
            //)

		    /* Deleted by Deng Lin 1998-11-03 10:00
		    // Y2K Error
		    modify_date.setText(da.getYear()+"-"+(da.getMonth()+1)+"-"+da.getDate()+" "+da.getHours()+":"+da.getMinutes()+":"+da.getSeconds());
		    */
		    //( Added by Deng Lin 1998-11-03 10:00
		    modify_date.setText( (da.getYear()+1900) +"-"+
		           (da.getMonth()+1)+"-"+da.getDate()+" "+
		           da.getHours()+":"+da.getMinutes()+":"+da.getSeconds());
		    //)
		    
		    if(Password.opr_name!=null){
		        modify_opr.setText(Password.opr_name);
		    }
		    else{
		        modify_opr.setText("");
		    }
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		    return false;
		}
        new ErrorMessageBox(ECS.ecs,"基本资料录入成功.").show();

        return true;
    }
/*    boolean update(DCustomers d){
        d.trim();
         try{
            String sql;
            if (d.record_class!=null) {
                //informix_department.setString("record_class",d.record_class);
                sql="(\""+d.record_class+"\"";
            }else {
                //informix_department.setNull("record_class",1);
                sql="(NULL";
            }
            if (d.status_code!=null) {
                //informix_department.setString("status_code",d.status_code);
                sql+=",\""+d.status_code+"\"";
            }else {
                //informix_department.setNull("status_code",1);
                sql+=",NULL";
            }
            /*
            if (d.address!=null) {
                //informix_department.setString("address",d.address);
                sql+=",\""+d.address+"\"";
            }else {
                //informix_department.setNull("address",1);
                sql+=",NULL";
            }
            if (d.city!=null) {
                //informix_department.setString("city",d.city);
                sql+=",\""+d.city+"\"";
            }else{
                //informix_department.setNull("city",1);
                sql+=",NULL";
            }
            if(d.province!=null){
                sql+=",\""+d.province+"\"";
            }
            else{
                sql+=",NULL";
            }
            if (d.country!=null) {
                //informix_department.setString("country",d.country);
                sql+=",\""+d.country+"\"";
            }else {
                //informix_department.setNull("country",1);
                sql+=",NULL";
            }
            */
/*            if (d.postalcode!=null) {
                //informix_department.setString("postalcode",d.postalcode);
                sql+=",\""+d.postalcode+"\"";
            }else {
                //informix_department.setNull("postalcode",1);
                sql+=",NULL";
            }
            if (d.fax!=null) {
                //informix_department.setString("fax",d.fax);
                sql+=",\""+d.fax+"\"";
            }else {
                //informix_department.setNull("fax",1);
                sql+=",NULL";
            }
            if (d.phone1!=null) {
                //informix_department.setString("phone1",d.phone1);
                sql+=",\""+d.phone1+"\"";
            }else {
                //informix_department.setNull("phone1",1);
                sql+=",NULL";
            }
            if (d.phone2!=null) {
                //informix_department.setString("phone2",d.phone2);
                sql+=",\""+d.phone2+"\"";
            }else {
                //informix_department.setNull("phone2",1);
                sql+=",NULL";
            }
// Patrick 06/18
//    		if(d.service_date==null){
//    		    sql+=",NULL";
//    		}
//    		else{
//    		    sql+=",\""+d.service_date+"\"";
//    		}
            if (Password.opr_name!=null) {
                //informix_department.setString("mod_opr",Password.opr_name);
                sql+=",\""+Password.opr_name+"\"";
            }else {
                //informix_department.setNull("mod_opr",1);
                sql+=",NULL";
            }
            Date da=new Date();
		    sql+=",\""+da.getYear()+"-"+(da.getMonth()+1)+"-"+da.getDate()+" "+da.getHours()+":"+da.getMinutes()+":"+da.getSeconds()+".0\"";
            if(d.notes==null){
                sql+=",NULL)";
            }
            else{
                sql+=",\""+d.notes+"\")";
            }
           // sql="UPDATE informix.tblcustomers SET (record_class,status_code,address,city,province,country,postalcode,fax,phone1,phone2,service_date,mod_opr,mod_time,notes)="+sql;
// Patrick 06/18
//            sql="UPDATE informix.tblcustomers SET (record_class,status_code,postalcode,fax,phone1,phone2,service_date,mod_opr,mod_time,notes)="+sql;
            sql="UPDATE informix.tblcustomers SET (record_class,status_code,postalcode,fax,phone1,phone2,mod_opr,mod_time,notes)="+sql;
            sql+=" WHERE account_code=\""+d.account_code+"\"";
		    symantec.itools.db.pro.Request informix_rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);

    		informix_rq.setSQL(sql);
    		informix_rq.executeRequest();
    		if(d.address==null){
    		    sql="UPDATE informix.tblcustomers SET address=NULL WHERE account_code=\""+d.account_code+"\"";
    		}
    		else{
    		    sql="UPDATE informix.tblcustomers SET address=\""+d.address+"\" WHERE account_code=\""+d.account_code+"\"";
    		}
    		informix_rq.setSQL(sql);
    		informix_rq.executeRequest();

    		if(d.city==null){
    		    sql="UPDATE informix.tblcustomers SET city=NULL WHERE account_code=\""+d.account_code+"\"";
    		}
    		else{
    		    sql="UPDATE informix.tblcustomers SET city=\""+d.city+"\" WHERE account_code=\""+d.account_code+"\"";
    		}
    		informix_rq.setSQL(sql);
    		informix_rq.executeRequest();

    		if(d.province==null){
    		    sql="UPDATE informix.tblcustomers SET province=NULL WHERE account_code=\""+d.account_code+"\"";
    		}
    		else{
    		    sql="UPDATE informix.tblcustomers SET province=\""+d.province+"\" WHERE account_code=\""+d.account_code+"\"";
    		}
    		informix_rq.setSQL(sql);
    		informix_rq.executeRequest();

    		if(d.country==null){
    		    sql="UPDATE informix.tblcustomers SET country=NULL WHERE account_code=\""+d.account_code+"\"";
    		}
    		else{
    		    sql="UPDATE informix.tblcustomers SET country=\""+d.country+"\" WHERE account_code=\""+d.account_code+"\"";
    		}
    		informix_rq.setSQL(sql);
    		informix_rq.executeRequest();

    		boolean find=false;
    		informix_department.restartMultiView();
    		informix_department.first();
    		do{
    		    if(d.account_code.equals(informix_department.getString("account_code").trim())){
    		        find=true;
    		    }
    		}while(!find&&informix_department.next());

		    modify_date.setText(da.getYear()+"-"+(da.getMonth()+1)+"-"+da.getDate()+" "+da.getHours()+":"+da.getMinutes()+":"+da.getSeconds());
		    if(Password.opr_name!=null){
		        modify_opr.setText(Password.opr_name);
		    }
		    else{
		        modify_opr.setText("");
		    }
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
            return false;
        }
        new ErrorMessageBox(ECS.ecs,"客户资料录入成功.").show();

        return true;
    }*/
    boolean update(DCustomer_Profile d){
        boolean result=false;
        return result;
    }
    boolean setbasic(String code){
        boolean result=false;
		try {
		    symantec.itools.db.pro.Request informix_departmentRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    String sql="SELECT * FROM informix.tblcustomers WHERE account_code=\""+code+"\"";
		    informix_departmentRequest.setSQL(sql);
		    informix_departmentRequest.setOptimisticConcurrency("All");
		    informix_departmentRequest.setInitialRecordPosition("First");
		    try {if (informix_department!=null) informix_department.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    informix_department = new symantec.itools.db.pro.RelationView(informix_departmentRequest);
		    informix_department.setName("informix_department");
		    if(informix_department.first()){
    		    if(fetchData(dcustomer)){
    		        if(setData(dcustomer)){
    		            account_code.setEditable(false);
//    		            account_name.setEditable(false);
    		            result=true;
    		        }
    		    }
    		}
    		else{
                new ErrorMessageBox(ECS.ecs,"错误: 找不到客户记录.").show();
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
	    billing.setText("");
	    try{
		    symantec.itools.db.pro.Request informix_tempRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    String sql="SELECT a.account_code,a.account_name  FROM informix.tblCustHier b,informix.tblCustomers a WHERE b.account_a=\""+code+"\" AND b.relationship=\"b\" AND a.account_code=b.account_b";
		    informix_tempRequest.setSQL(sql);
		    informix_tempRequest.setOptimisticConcurrency("All");
		    informix_tempRequest.setInitialRecordPosition("First");
		    symantec.itools.db.pro.RelationView informix_temp = new symantec.itools.db.pro.RelationView(informix_tempRequest);
		    informix_temp.setName("informix_temp");
            if (informix_temp!=null && informix_temp.first()){
                String str1=null;
                
                str1=informix_temp.getString("account_code");
                billing.setText(str1);
                billingAdd.disable();
                billingEdit.enable();
                billingDelete.enable();
                result=true;
            }
            else {
                billingAdd.enable();
                billingEdit.disable();
                billingDelete.disable();
            }
            //result=true;
            try {if (informix_temp!=null) informix_temp.closeMultiView();} catch (symjava.sql.SQLException e) {}
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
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
//                new ErrorMessageBox(ECS.ecs,"No contactor").show();
            }

            result=true;
            try {if (informix_tblcontper!=null) informix_tblcontper.closeMultiView();} catch (symjava.sql.SQLException e) {}
            try {if (informix_tbluser!=null) informix_tbluser.closeMultiView();} catch (symjava.sql.SQLException e) {}
            try {if (informix_tblcust!=null) informix_tblcust.closeMultiView();} catch (symjava.sql.SQLException e) {}
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
        return result;
    }
    boolean setnetworkuserList(String code){
        boolean result=false;
	    networkuserList.clear();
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
                networkuserEdit.enable();
                networkuserDelete.enable();
            }

            result=true;
            try {if (informix_temp!=null) informix_temp.closeMultiView();} catch (symjava.sql.SQLException e) {}
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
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
        networkuserList.addItem(str);
        networkuserList.select(networkuserList.countItems()-1);
        nwuserAdjust();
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

        return true;
    }
    public boolean departmentListdeleteItem(String id){

        return true;
    }

    public  boolean billingaddItem(String str){
        billing.setText(str);
        billingAdd.disable();
        billingEdit.enable();
        billingDelete.enable();
        return true;
    }
    public  boolean billingdelete(){
        billing.setText("");
        billingAdd.enable();
        billingEdit.disable();
        billingDelete.disable();
        return true;
    }
    void setparentType(int type){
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
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.Label account_nameLabel;
	symantec.itools.db.awt.TextField account_name;
	symantec.itools.db.awt.TextField account_code;
	symantec.itools.db.awt.TextField phone1;
	symantec.itools.db.awt.TextField fax;
	symantec.itools.db.awt.TextField phone2;
	java.awt.Choice status_code;
	java.awt.TextArea address;
	symantec.itools.db.awt.TextField city;
	symantec.itools.db.awt.TextField country;
	symantec.itools.db.awt.TextField postalcode;
	symantec.itools.awt.FormattedTextField service_date;
	java.awt.TextArea notes;
	java.awt.Label phone1Label;
	java.awt.Label faxLabel;
	java.awt.Label postalcodeLabel;
	java.awt.Label service_dateLabel;
	java.awt.Label notesLabel;
	java.awt.Label account_codeLabel;
	java.awt.Label status_codeLabel;
	java.awt.Label addressLabel;
	java.awt.Label cityLabel;
	java.awt.Label phone2Label;
	java.awt.Label countryLabel;
	java.awt.Label provincelabel;
	java.awt.TextField province;
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel3;
	java.awt.List contactorList;
	java.awt.Button contactorEdit;
	symantec.itools.db.awt.TextField billing;
	java.awt.Button billingAdd;
	java.awt.Button billingEdit;
	java.awt.Button billingDelete;
	java.awt.Button networkuserAdd;
	java.awt.Button networkuserEdit;
	java.awt.Button networkuserDelete;
	java.awt.Label label4;
	java.awt.Label label3;
	java.awt.Label label2;
	java.awt.Label label5;
	java.awt.Label label6;
	java.awt.Label label7;
	java.awt.List networkuserList;
	java.awt.Button contactorAdd;
	java.awt.Button contactorDelete;
	symantec.itools.db.awt.TextField department;
	symantec.itools.db.awt.TextField title;
	symantec.itools.db.awt.TextField comm_content;
	symantec.itools.db.awt.TextField comm_mode;
	java.awt.Button b_sure;
	java.awt.Button b_cancel;
	java.awt.Button b_help;
	java.awt.Button b_retrieve;
	symantec.itools.awt.BorderPanel borderPanel1;
	java.awt.Label topLabel;
	java.awt.TextField create_opr;
	java.awt.TextField modify_opr;
	java.awt.Label label10;
	java.awt.Label label12;
	java.awt.TextField create_date;
	java.awt.TextField modify_date;
	java.awt.Label label11;
	java.awt.Label label9;
	//}}
    int parentType;
    boolean isDelete=false;
    boolean isBasicNew;
    boolean isProfileNew;
    boolean isBasicModified;
    boolean isProfileModified;
    boolean isExistBillingAccount;
    String accountcode;
    String accountname;
    Basic parent=null;
    String parent_accountcode;
    String parent_accountname;
    Person person;
    DCustomers dcustomer;
    Hashtable contactorHashtable;
    symantec.itools.db.pro.RelationView informix_department = null;
    symantec.itools.db.pro.RelationView informix_users = null;
    symantec.itools.db.pro.RelationView informix_contpers = null;
    symantec.itools.db.pro.RelationView informix_custHier = null;
	//{{DECLARE_MENUS
	//}}
	boolean createinformix_usersRelationView(String code){
	    boolean result=false;
	    try{
   		    symantec.itools.db.pro.Request informix_usersRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
   		    /* Deleted by Deng Lin 1998-05-12 10:00
   		    String sql="SELECT * FROM informix.tblUsers WHERE account_code=\""+parent_accountcode+"\" OR account_code IN (SELECT account_b FROM tblCustHier WHERE account_a=\""+parent_accountcode+"\")";
   		    */
   		    //( Added by Deng Lin 1998-05-12 10:00
   		    //选择该部门下的网络用户
   		    String sql="SELECT * FROM informix.tblUsers WHERE account_code=\""+code+"\"";
   		    //)
   		    
   		    informix_usersRequest.setSQL(sql);
   		    informix_usersRequest.setOptimisticConcurrency("All");
   		    informix_usersRequest.setInitialRecordPosition("First");
   		    try {if (informix_users!=null) informix_users.closeMultiView();} catch (symjava.sql.SQLException e) {}
   		    informix_users = new symantec.itools.db.pro.RelationView(informix_usersRequest);
   		    informix_users.setName("informix_users");
   		    result=true;
   	    }
        catch(symjava.sql.SQLException e){
            Component th=this;
            while(!(th instanceof Frame)){
                th=th.getParent();
            }
            new ErrorMessageBox((Frame)(th),"错误: " + e.getMessage()).show();
	    }
	    return result;
	}


    void settopLabel(String str){
	    topLabel.setText(str);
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
		String sql="select account_code,account_name,city,address from tblCustomers ";
		sql+=" WHERE account_name LIKE \""+name+"\" AND record_class=\"d\"";
        try{
    		    symantec.itools.db.pro.Request rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    		    rq.setSQL(sql);
    		    rq.setOptimisticConcurrency("All");
    		    rq.setInitialRecordPosition("First");
    		    symantec.itools.db.pro.RelationView rv = new symantec.itools.db.pro.RelationView(rq);
    		    rv.setName("rv");
    		    if(rv.first()){
    		        String s_code,s_name,s_city,s_address;
                    Component th=this;
                    while(!(th instanceof Frame)){
                        th=th.getParent();
                    }
    		        DepartmentFind df=new DepartmentFind((Frame)th,this,true);
    		        do{
        		        s_name=rv.getString("account_name");
           		        s_city=rv.getString("city");
        		        s_address=rv.getString("address");
        		        s_code=rv.getString("account_code");
        		        df.addItem(s_code,s_name,s_city,s_address);
        		    }while(rv.next());
        		    df.show();
                }
                try {rv.closeMultiView();} catch (symjava.sql.SQLException e) {}
	        }
	        catch(symjava.sql.SQLException e){
                new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	        }

	}
    public void doRefresh() {
        bRetrieve_Clicked(null);
    }
}