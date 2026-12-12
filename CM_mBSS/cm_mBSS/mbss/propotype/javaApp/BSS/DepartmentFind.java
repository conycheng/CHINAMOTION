/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Dialog class
 */

import java.awt.*;
import java.util.Hashtable;

public class DepartmentFind extends Dialog {
	void bCancel_Clicked(Event event) {


		//{{CONNECTION
		// Disable the Dialog
        hide();
 		//}}
	}

	void bApply_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

        int index=nameList.getSelectedIndex();
        if(index>-1){
            String key="\""+index+"\"";
            String accountcode=(String)code.get(key);
            if(parent.init(accountcode)){
                parent.setisBasicNew(false);
                parent.setisProfileNew(false);
                parent.show();
                hide();
            }
            else{
                new ErrorMessageBox(ECS.ecs,"错误: 起始部门表格时发生错误.").show();
            }


        }
        else{
            new ErrorMessageBox(ECS.ecs,"注意: 请先选择部门.").show();
        }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

	}

	void addressList_ListSelect(Event event) {


		//{{CONNECTION
		// Disable the Dialog
        int index=addressList.getSelectedIndex();
        if(index>-1){
            nameList.select(index);
            cityList.select(index);
        }
		//}}
	}

	void cityList_ListSelect(Event event) {


		//{{CONNECTION
		// Disable the Dialog
        int index=cityList.getSelectedIndex();
        if(index>-1){
            nameList.select(index);
            addressList.select(index);
        }
		//}}
	}

	void nameList_ListSelect(Event event) {


		//{{CONNECTION
		// Disable the Dialog
        int index=nameList.getSelectedIndex();
        if(index>-1){
            cityList.select(index);
            addressList.select(index);
        }
		//}}
	}


	public DepartmentFind(Frame parent,Department p, boolean modal) {

	    super(parent, modal);
        this.parent=p;
		//{{INIT_CONTROLS
		setLayout(null);
		//addNotify();
		resize(insets().left + insets().right + 481,insets().top + insets().bottom + 239);
		setBackground(new Color(12632256));
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(insets().left + 0,insets().top + 0,580,430);
		add(keyPressManagerPanel1);
		label3D1 = new symantec.itools.awt.Label3D();
		label3D1.reshape(24,60,144,20);
		keyPressManagerPanel1.add(label3D1);
		label3D1.setText("客户");
		label3D2 = new symantec.itools.awt.Label3D();
		label3D2.reshape(168,60,84,20);
		keyPressManagerPanel1.add(label3D2);
		label3D2.setText("城市");
		label3D3 = new symantec.itools.awt.Label3D();
		label3D3.reshape(252,60,204,20);
		keyPressManagerPanel1.add(label3D3);
		label3D3.setText("地址");
		cityList = new java.awt.List(0,false);
		keyPressManagerPanel1.add(cityList);
		cityList.reshape(168,84,84,58);
		addressList = new java.awt.List(0,false);
		keyPressManagerPanel1.add(addressList);
		addressList.reshape(252,84,202,58);
		b_apply = new java.awt.Button("使用");
		b_apply.reshape(24,204,75,25);
		keyPressManagerPanel1.add(b_apply);
		b_cancel = new java.awt.Button("取消");
		b_cancel.reshape(372,204,75,25);
		keyPressManagerPanel1.add(b_cancel);
		nameList = new java.awt.List(0,false);
		keyPressManagerPanel1.add(nameList);
		nameList.reshape(24,84,144,58);
		setTitle("");
		//}}
		code=new Hashtable(10);
	}

	public DepartmentFind(Frame parent, Department p,String title, boolean modal) {
	    this(parent,p, modal);
	    setTitle(title);
	}

    public synchronized void show() {
    	Rectangle bounds = getParent().bounds();
    	Rectangle abounds = bounds();

    	move(bounds.x + (bounds.width - abounds.width)/ 2,
    	     bounds.y + (bounds.height - abounds.height)/2);

    	super.show();
    }

	public boolean handleEvent(Event event) {
	    if(event.id == Event.WINDOW_DESTROY) {
	        hide();
	        return true;
	    }
		if (event.target == nameList && event.id == Event.LIST_SELECT) {
			nameList_ListSelect(event);
			return true;
		}
		if (event.target == cityList && event.id == Event.LIST_SELECT) {
			cityList_ListSelect(event);
			return true;
		}
		if (event.target == addressList && event.id == Event.LIST_SELECT) {
			addressList_ListSelect(event);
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
		return super.handleEvent(event);
	}
    public void addItem(String account_code,String account_name,String city,String address){
        if(account_code!=null){
            account_code=account_code.trim();
            if(account_code.length()==0){
                return;
            }
        }
        else{
            return;
        }
        account_code+="";
        city+="";
        address+="";
        nameList.addItem(account_name);
        cityList.addItem(city);
        addressList.addItem(address);
        String key="\""+row+"\"";
        code.put(key,account_code);
        row++;
    }
	//{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	symantec.itools.awt.Label3D label3D1;
	symantec.itools.awt.Label3D label3D2;
	symantec.itools.awt.Label3D label3D3;
	java.awt.List cityList;
	java.awt.List addressList;
	java.awt.Button b_apply;
	java.awt.Button b_cancel;
	java.awt.List nameList;
	//}}
	Department parent;
	Hashtable code;
	int row=0;
}
