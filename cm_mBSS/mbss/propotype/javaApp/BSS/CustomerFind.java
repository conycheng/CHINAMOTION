/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Dialog class
 */

import java.awt.*;
import java.util.Hashtable;

public class CustomerFind extends Dialog {
	void bCancel_Clicked(Event event) {


		//{{CONNECTION
		// Disable the Dialog
        hide();
 		//}}
	}

	void bApply_Clicked(Event event) {
        int index = mtl_cust.getSelectedRow();
        if(index>-1){
//            String key="\""+index+"\"";
//            String accountcode=(String)code.get(key);
            String accountcode=mtl_cust.getCellText(index, 3);
            hide();            
    		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
    		ECS.ecs.repaint();
            if(parent.init(accountcode)){
                parent.setisBasicNew(false);
                parent.setisProfileNew(false);
                parent.show();
            }
            else{
                show();
                new ErrorMessageBox(ECS.ecs,"Can't read the data").show();
            }
        }
        else{
            new ErrorMessageBox(ECS.ecs,"No selected item").show();
        }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

	}

	public CustomerFind(Frame parent,Company p, boolean modal) {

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
		b_apply = new java.awt.Button("使用");
		b_apply.reshape(24,204,75,25);
		keyPressManagerPanel1.add(b_apply);
		b_cancel = new java.awt.Button("取消");
		b_cancel.reshape(372,204,75,25);
		keyPressManagerPanel1.add(b_cancel);
		mtl_cust = new symantec.itools.awt.MultiList();
		mtl_cust.reshape(24,12,430,175);
		keyPressManagerPanel1.add(mtl_cust);
		{
			java.lang.String[] tempString = new java.lang.String[4];
			tempString[0] = new java.lang.String("         客户");
			tempString[1] = new java.lang.String("     城市");
			tempString[2] = new java.lang.String("           地址");
			tempString[3] = new java.lang.String("");
			mtl_cust.setHeadings(tempString);
		}
		{
			java.lang.String[] tempString = new java.lang.String[4];
			tempString[0] = new java.lang.String("144");
			tempString[1] = new java.lang.String("84");
			tempString[2] = new java.lang.String("200");
			tempString[3] = new java.lang.String("0");
			mtl_cust.setColumnSizes(tempString);
		}
		setTitle("");
		//}}
//		code=new Hashtable(10);
	}

	public CustomerFind(Frame parent, Company p,String title, boolean modal) {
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
        mtl_cust.addTextCell(row, 0, account_name);
        mtl_cust.addTextCell(row, 1, city);
        mtl_cust.addTextCell(row, 2, address);
        mtl_cust.addTextCell(row, 3, account_code);
//        String key="\""+row+"\"";
//        code.put(key,account_code);
        row++;
    }
    public void sortCol() {
        mtl_cust.redraw();
   	    mtl_cust.mouseDown(new Event(mtl_cust, 0, null), 1, 1);
       	mtl_cust.mouseUp(new Event(mtl_cust, 0, null), 1, 1);
    }
    
	//{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.Button b_apply;
	java.awt.Button b_cancel;
	symantec.itools.awt.MultiList mtl_cust;
	//}}
	Company parent;
//	Hashtable code;
	int row=0;
}
