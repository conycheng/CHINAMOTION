/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Dialog class
 */

import java.awt.*;

public class PersonFind extends Dialog {
	void button1_Clicked(Event event) {


		//{{CONNECTION
		// Hide the Dialog
		hide();
		//}}
	}

	void okButton_Clicked(Event event) {
		//{{CONNECTION
		// Hide the Dialog
		String userid=contentList.getSelectedItem();
		userid=userid.substring(0,userid.indexOf(",")).trim();
		if(userid!=null&&userid.length()>0){
    		if(!parent.init(userid)){
    		   // System.out.println("Can't create initialize");
                new ErrorMessageBox(ECS.ecs,"错误: 起始人员输入界面时发生错误.").show();
    		}
    		else{
    		    parent.setisNew(false);
    		}
        }
        else{
            //System.out.println("Name can't empty");
            new ErrorMessageBox(ECS.ecs,"错误: 人员名字不能为空.").show();

        }

		hide();
		//}}
	}

	public PersonFind(Frame par ,Panel parent, boolean modal) {

	    super(par, modal);
		this.parent=(Person)parent;
		//{{INIT_CONTROLS
		setLayout(null);
		//addNotify();
		resize(insets().left + insets().right + 459,insets().top + insets().bottom + 299);
		setBackground(new Color(12632256));
		okButton = new java.awt.Button("使用");
		okButton.reshape(insets().left + 24,insets().top + 264,66,27);
		add(okButton);
		contentList = new java.awt.List(0,false);
		add(contentList);
		contentList.reshape(insets().left + 12,insets().top + 48,432,201);
		b_cancel = new java.awt.Button("取消");
		b_cancel.reshape(insets().left + 372,insets().top + 264,72,27);
		add(b_cancel);
		label3D1 = new symantec.itools.awt.Label3D();
		label3D1.reshape(insets().left + 12,insets().top + 24,96,27);
		add(label3D1);
		label3D1.setText("User_ID ");
		label3D2 = new symantec.itools.awt.Label3D();
		label3D2.reshape(insets().left + 108,insets().top + 24,144,27);
		add(label3D2);
		label3D2.setText("User Name");
		label3D3 = new symantec.itools.awt.Label3D();
		label3D3.reshape(insets().left + 252,insets().top + 24,191,26);
		add(label3D3);
		label3D3.setText("Department");
		setTitle("Finf");
		setResizable(false);
		//}}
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
		if (event.target == okButton && event.id == Event.ACTION_EVENT) {
			okButton_Clicked(event);
		}
		if (event.target == b_cancel && event.id == Event.ACTION_EVENT) {
			button1_Clicked(event);
			return true;
		}
		return super.handleEvent(event);
	}
    void contentListaddItem(String item){
        contentList.addItem(item);
    }
	//{{DECLARE_CONTROLS
	java.awt.Button okButton;
	java.awt.List contentList;
	java.awt.Button b_cancel;
	symantec.itools.awt.Label3D label3D1;
	symantec.itools.awt.Label3D label3D2;
	symantec.itools.awt.Label3D label3D3;
	//}}
	Person parent;
}
