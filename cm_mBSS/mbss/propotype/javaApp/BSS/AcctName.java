/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Dialog class
 */

import java.awt.*;
import symantec.itools.awt.MultiList;
import symantec.itools.db.pro.*;
import symjava.sql.*;

public class AcctName extends Dialog {
	void bUse_Clicked(Event event) {
		// to do: place event handler code here.
		int row_s=mlt1.getSelectedRow();

		if(panel instanceof ServiceList){
		    ((ServiceList)panel).b_code=code[row_s];
		    ((ServiceList)panel).queryOnName();
		}
		if(panel instanceof AccountEnquiry){
		    ((AccountEnquiry)panel).b_code=code[row_s];
		    ((AccountEnquiry)panel).queryOnName();
		}
		if(panel instanceof BillingLog){
		    ((BillingLog)panel).b_code=code[row_s];
		    ((BillingLog)panel).queryOnName();
		}
		hide();
	    dispose();
	    //bCancel_Clicked(null);
	}

	void bCancel_Clicked(Event event) {
		// to do: place event handler code here.
		hide();
		//dispose();
	}


	public AcctName(Frame parent, boolean modal) {

	    super(parent, modal);

		//{{INIT_CONTROLS
		setLayout(null);
		//addNotify();
		resize(insets().left + insets().right + 466,insets().top + insets().bottom + 257);
		setBackground(new Color(12632256));
		mlt1 = new symantec.itools.awt.MultiList();
		mlt1.reshape(insets().left + 12,insets().top + 20,432,181);
		add(mlt1);
		b_use = new java.awt.Button("使用");
		b_use.reshape(insets().left + 36,insets().top + 216,75,30);
		add(b_use);
		b_help = new java.awt.Button("帮助");
		b_help.reshape(insets().left + 168,insets().top + 216,75,30);
		add(b_help);
		b_cancel = new java.awt.Button("取消");
		b_cancel.reshape(insets().left + 300,insets().top + 216,75,30);
		add(b_cancel);
		setTitle("选择客户");
		//}}
		Font f = new Font("Dialog",Font.PLAIN,12);

        mlt1.setHeadingFont(f);
        mlt1.setColumns(3);
        mlt1.setHeading("客户",0,110);
        mlt1.setColumnAlignment(0,MultiList.CENTER);
        mlt1.setHeading("城市",1,220);
        mlt1.setColumnAlignment(1,MultiList.CENTER);
        mlt1.setHeading("地址",2,432);
        mlt1.setColumnAlignment(2,MultiList.CENTER);
	}

	public AcctName(Frame parent, String title, boolean modal) {
	    this(parent, modal);
	    setTitle(title);
	}

	public AcctName(Frame parent,String name,Panel panel,boolean modal){
	    this(parent,modal);
	    this.panel=panel;
	    this.name=name;
	    init();
	}

    public void init()
    {
        String sql="select account_code,account_name,city,address from tblcustomers where account_name='"+name+"' and record_class <> 'b'";
        RelationView rv;

        try{
            rv=FUMs.request(sql);
            if(rv!=null&&rv.first()){
                mlt1.addTextCell(row,0,FUMs.getString(rv,"account_name"));
                mlt1.addTextCell(row,1,FUMs.getString(rv,"city"));
                mlt1.addTextCell(row,2,FUMs.getString(rv,"address"));
                code[row]=FUMs.getString(rv,"account_code");
                row++;
            }
            while(rv.next()){
                mlt1.addTextCell(row,0,FUMs.getString(rv,"account_name"));
                mlt1.addTextCell(row,1,FUMs.getString(rv,"city"));
                mlt1.addTextCell(row,2,FUMs.getString(rv,"address"));
                code[row]=FUMs.getString(rv,"account_code");
                row++;
            }
            try {if(rv != null) rv.closeMultiView();} catch (symjava.sql.SQLException e) {}
        }catch(SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	    multilistSelect(mlt1,0); // highlight the first billing account
    }

    protected void multilistSelect(MultiList mlt,int i)
	{
	    mlt.setSelectedRow(i+1);
	    mlt.requestFocus();
	    mlt.keyDown(new Event(mlt,Event.KEY_PRESS,null),Event.UP); // MultiList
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
		if (event.target == b_cancel && event.id == Event.ACTION_EVENT) {
			bCancel_Clicked(event);
			return true;
		}
		if (event.target == b_use && event.id == Event.ACTION_EVENT) {
			bUse_Clicked(event);
			return true;
		}
		return super.handleEvent(event);
	}

	//{{DECLARE_CONTROLS
	symantec.itools.awt.MultiList mlt1;
	java.awt.Button b_use;
	java.awt.Button b_help;
	java.awt.Button b_cancel;
	//}}
	String name;
	Panel panel;
	int row=0;
	String code[]=new String[50];
}
