/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;
import java.util.Hashtable;

public class CustomerEdit extends Panel {
	void mtlCustinfo_MouseDown(Event event) {
		// to do: place event handler code here.
		//bApply_Clicked(event);
	}

	void bCancel_Clicked(Event event) {

		//{{CONNECTION
		// Disable the Frame
		//}}
		name.setText("");
		account_code.setText("");
		com_address.setText("");
		mtl_custinfo.clear();
	}
    public void deleteItem(){
        bFind_Clicked(null);
    }

    void bApply_Clicked(Event event) {
        ECS.ecs.setCursor(Frame.WAIT_CURSOR);
        int index = mtl_custinfo.getSelectedRow();
        if(index>-1){
            String accountcode=mtl_custinfo.getCellText(index, 1);
            if(isEdit){
                Company customeredit=new Company(null);
    	        if(customeredit.init(accountcode)){
    	            customeredit.settopLabel("编辑客户表格");
    	            customeredit.setparentType(parentType);
    	            setECSPanel(customeredit);
    	        }
    	        else{
                    new ErrorMessageBox(ECS.ecs,"错误: 起始客户表格时发生错误.").show();
     	        }
     	    }
     	    else{
                Company customeredit=new Company(this);
    	        if(customeredit.init(accountcode)){
    	            customeredit.settopLabel("删除客户表格");
    	            customeredit.setparentType(parentType);
    	            customeredit.setisDelete(true);
    	            setECSPanel(customeredit);
    	        }
    	        else{
                    new ErrorMessageBox(ECS.ecs,"错误: 起始客户表格时发生错误.").show();
     	        }
     	    }
        }
        else{
            new ErrorMessageBox(ECS.ecs,"错误: 没有客户.").show();
        }
        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
		//{{CONNECTION
		// Disable the Frame
		//}}
	}

	void bHelp_Clicked(Event event) {

		//{{CONNECTION
		// Disable the Frame
		//}}
	}

	void bFind_Clicked(Event event) {
		//{{CONNECTION
		// Disable the Frame
		//}}
        ECS.ecs.setCursor(Frame.WAIT_CURSOR);

        mtl_custinfo.clear();

        String  tname = name.getText().trim(),
                taccount_code = account_code.getText().trim(),
                taddress = com_address.getText().trim();
                
        if(tname.equals("") && taccount_code.equals("") && taddress.equals("")){
            ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
            new ErrorMessageBox(ECS.ecs,"错误: 没有提供寻找资料.").show();
            return;
        }
        
        try{
    	    	String sql="select account_code, account_name, com_address from tblCustomers where record_class LIKE \"c\" AND status_code IN (\"a\",\"s\")";
    		    symantec.itools.db.pro.Request informix_custRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    		    informix_custRequest.setSQL(sql);
    		    informix_custRequest.setOptimisticConcurrency("All");
    		    informix_custRequest.setInitialRecordPosition("First");
    		    symantec.itools.db.pro.RelationView informix_cust = new symantec.itools.db.pro.RelationView(informix_custRequest);
    		    informix_cust.setName("informix_cust");
    		    if(informix_cust!=null && informix_cust.first()){
    		        String s_code,s_name,s_address,key;
    		        int i=0;
    		        boolean found=false;
    		        do{
        		        s_name=informix_cust.getString("account_name").trim();
                        if (s_name==null) s_name = "";
        	    	    
        	    	    s_code=informix_cust.getString("account_code").trim();
                        
        		        s_address=informix_cust.getString("com_address").trim();
                        if (s_address==null) s_address = "";                        
                        
                        if ((tname.equals("") || FUMs.wildSearch(s_name, tname)) &&
                            (taccount_code.equals("") || FUMs.wildSearch(s_code, taccount_code)) &&
                            (taddress.equals("") || FUMs.wildSearch(s_address, taddress))) {
        	    	        s_code=informix_cust.getString("account_code").trim();
                            mtl_custinfo.addTextCell(i, 0, s_name);
                            mtl_custinfo.addTextCell(i, 1, s_code);
                            mtl_custinfo.addTextCell(i, 2, s_address);
                        
            		        i++;
        		            found = true;
        		        }
        		    }while(informix_cust.next());
        		    if (!found) {
                        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
        		        new ErrorMessageBox(ECS.ecs,"错误: 寻找不到记录.").show();
        		    }
        		    else {
        		        mtl_custinfo.mouseDown(new Event(mtl_custinfo, 0, null), 1, 1);  // Sort by first column
        		        mtl_custinfo.mouseUp(new Event(mtl_custinfo, 0, null), 1, 1);  // Sort by first column
        		    }
                }
                else{
                    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
                    new ErrorMessageBox(ECS.ecs,"错误: 寻找不到记录.").show();
                }
                try {if (informix_cust!=null) informix_cust.closeMultiView();} catch (symjava.sql.SQLException e) {}
	        }
	        catch(symjava.sql.SQLException e){
                ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
                new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	        }
            ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	public CustomerEdit() {

		//{{INIT_CONTROLS
		setLayout(new CardLayout(0,0));
		//addNotify();
		resize(570,430);
		setBackground(new Color(12632256));
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,570,430);
		add(keyPressManagerPanel1);
		label3 = new java.awt.Label("地址：",Label.RIGHT);
		label3.reshape(48,72,50,20);
		keyPressManagerPanel1.add(label3);
		label2 = new java.awt.Label("客户编号：");
		label2.reshape(264,36,60,20);
		keyPressManagerPanel1.add(label2);
		name = new java.awt.TextField(30);
		name.reshape(108,36,154,20);
		keyPressManagerPanel1.add(name);
		label1 = new java.awt.Label("客户：",Label.RIGHT);
		label1.reshape(48,36,60,20);
		keyPressManagerPanel1.add(label1);
		account_code = new java.awt.TextField(10);
		account_code.reshape(324,36,94,20);
		keyPressManagerPanel1.add(account_code);
		com_address = new java.awt.TextField(40);
		com_address.reshape(108,72,312,20);
		keyPressManagerPanel1.add(com_address);
		b_find = new java.awt.Button("寻找");
		b_find.reshape(480,48,76,25);
		keyPressManagerPanel1.add(b_find);
		b_apply = new java.awt.Button("使用");
		b_apply.reshape(480,156,75,25);
		keyPressManagerPanel1.add(b_apply);
		b_help = new java.awt.Button("帮助");
		b_help.reshape(480,204,75,25);
		keyPressManagerPanel1.add(b_help);
		b_cancel = new java.awt.Button("取消");
		b_cancel.reshape(480,264,75,25);
		keyPressManagerPanel1.add(b_cancel);
		mtl_custinfo = new symantec.itools.awt.MultiList();
		mtl_custinfo.reshape(24,132,432,264);
		keyPressManagerPanel1.add(mtl_custinfo);
		{
			java.lang.String[] tempString = new java.lang.String[3];
			tempString[0] = new java.lang.String("客户");
			tempString[1] = new java.lang.String("客户编号");
			tempString[2] = new java.lang.String("地址");
			mtl_custinfo.setHeadings(tempString);
		}
		{
			java.lang.String[] tempString = new java.lang.String[3];
			tempString[0] = new java.lang.String("284");
			tempString[1] = new java.lang.String("84");
			tempString[2] = new java.lang.String("263");
			mtl_custinfo.setColumnSizes(tempString);
		}
		rect1 = new symantec.itools.awt.shape.Rect();
		rect1.reshape(24,24,426,96);
		keyPressManagerPanel1.add(rect1);
		rect1.setBevelStyle(symantec.itools.awt.shape.Rect.BEVEL_LOWERED);
		//}}
		name.requestFocus();
		//{{INIT_MENUS
		//}}
	}

	public boolean handleEvent(Event event) {
    	if (event.id == Event.WINDOW_DESTROY) {
            hide();         // hide the Frame
            return true;
    	}
		if (event.target == b_find && event.id == Event.ACTION_EVENT) {
			bFind_Clicked(event);
			return true;
		}
		if (event.target == b_help && event.id == Event.ACTION_EVENT) {
			bHelp_Clicked(event);
			return true;
		}
		if (event.target == b_apply && event.id == Event.ACTION_EVENT) {
			bApply_Clicked(event);
			return true;
		}
		if (event.target == b_cancel && event.id == Event.ACTION_EVENT) {
			bCancel_Clicked(event);
			return true;
		}
		if (event.target == name && event.id == Event.KEY_PRESS) {
			Password.charTxtProc(event);
			return false;
		}
		if (event.target == account_code && event.id == Event.KEY_PRESS) {
			Password.charTxtProc(event);
			return false;
		}
		if (event.target == com_address && event.id == Event.KEY_PRESS) {
			Password.charTxtProc(event);
			return false;
		}
		if (event.target == mtl_custinfo && event.id == Event.MOUSE_DOWN) {
			mtlCustinfo_MouseDown(event);
			return true;
		}
		return super.handleEvent(event);
	}
    void setisEdit(boolean is){
        isEdit=is;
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
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.Label label3;
	java.awt.Label label2;
	java.awt.TextField name;
	java.awt.Label label1;
	java.awt.TextField account_code;
	java.awt.TextField com_address;
	java.awt.Button b_find;
	java.awt.Button b_apply;
	java.awt.Button b_help;
	java.awt.Button b_cancel;
	symantec.itools.awt.MultiList mtl_custinfo;
	symantec.itools.awt.shape.Rect rect1;
	//}}
	int parentType;
    boolean isEdit;
    int First=0;
	//{{DECLARE_MENUS
	//}}
}
