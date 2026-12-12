/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;

public class CoffInfo extends Panel {
	void bRetrieve_Clicked(Event event) {
        ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		grid1.restart();
        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

	}

    static int OLD=0;
    static int NEW=10;
    static int EDIT=20;
    static int DELETE=30;
	void bCancel_Clicked(Event event) {
		grid1.reshape(24,60,384,348);
        ECS.ecs.setCursor(Frame.WAIT_CURSOR);
	    try{
            if(status==NEW){
                grid1.deleteRow(row);
            }
            else if(status==DELETE){
                grid1.undeleteRow(row);
            }
            else if(status==EDIT){

            }
            status=OLD;
        }catch(symantec.itools.db.awt.TypeNotSupported e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void bDelete_Clicked(Event event) {

        ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		try{
//		    row=(grid1.getCurrentCell().row())+1;
		    row=grid1.getFirstSelectedRow();
    		if(row>-1){
    		    grid1.deleteRow(row);
        		grid1.save();
    		    status=OLD;
    		}
        }catch(symantec.itools.db.awt.TypeNotSupported e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void bSave_Clicked(Event event) {

        ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		try{
    		grid1.save();
    		status=OLD;
        }catch(symantec.itools.db.awt.TypeNotSupported e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

	}

	void bAdd_Clicked(Event event) {
        ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		try{
    		row=grid1.appendRow();
    		grid1.gotoRow(row);
    		status=NEW;
    	}catch(symantec.itools.db.awt.TypeNotSupported e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
    	}
        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

	}

	void informixTblcoffinfoRestartMultiView_Clicked(Event event) {


        ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		try {
		    informix_tblcoffinfo.restartMultiView();
		} catch (symjava.sql.SQLException e) {
		    new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void informixTblcoffinfoSaveMultiView_Clicked(Event event) {


        ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		try {
		    informix_tblcoffinfo.saveMultiView();
		} catch (symjava.sql.SQLException e) {
		    new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void informixTblcoffinfoUndoRecord_Clicked(Event event) {


        ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		try {
		    informix_tblcoffinfo.undoRecord();
		} catch (symjava.sql.SQLException e) {
		    new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void informixTblcoffinfoDeleteRecord_Clicked(Event event) {


        ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		try {
		    informix_tblcoffinfo.deleteRecord();
		} catch (symjava.sql.SQLException e) {
		    new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void informixTblcoffinfoGetNewRecord_Clicked(Event event) {


        ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		try {
		    informix_tblcoffinfo.getNewRecord();
		} catch (symjava.sql.SQLException e) {
		    new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}


	public CoffInfo(Container p) {
        p.add(this);
		try {
		    symantec.itools.db.pro.Request informix_tblcoffinfoRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_tblcoffinfoRequest.setSQL("SELECT corp_id,coff_id,user_id,email FROM informix.tblcoffinfo");
		    informix_tblcoffinfoRequest.setOptimisticConcurrency("All");
		    informix_tblcoffinfoRequest.setInitialRecordPosition("First");
		    try {if (informix_tblcoffinfo != null) informix_tblcoffinfo.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    informix_tblcoffinfo = new symantec.itools.db.pro.RelationView(informix_tblcoffinfoRequest);
		    informix_tblcoffinfo.setName("informix_tblcoffinfo");
		} catch (symjava.sql.SQLException e) {
		    new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		    return;
		}
		//{{INIT_CONTROLS
		setLayout(new CardLayout(0,0));
//		addNotify();
		resize(565,450);
		setBackground(new Color(12632256));
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,565,450);
		add(keyPressManagerPanel1);
		label3D1 = new symantec.itools.awt.Label3D();
		label3D1.reshape(24,12,522,39);
		label3D1.setFont(new Font("Dialog", Font.BOLD, 24));
		keyPressManagerPanel1.add(label3D1);
		label3D1.setText("报关员资料配置表");
		borderPanel1 = new symantec.itools.awt.BorderPanel();
		borderPanel1.setLayout(null);
		borderPanel1.reshape(420,60,120,348);
		keyPressManagerPanel1.add(borderPanel1);
		borderPanel1.setPaddingTop(1);
		borderPanel1.setPaddingBottom(1);
		borderPanel1.setPaddingLeft(1);
		borderPanel1.setPaddingRight(1);
		borderPanel1.setIPadTop(1);
		borderPanel1.setIPadBottom(1);
		borderPanel1.setIPadSides(1);
		borderPanel1.setBevelStyle(symantec.itools.awt.BorderPanel.BEVEL_LOWERED);
		b_add = new java.awt.Button("新增");
		b_add.reshape(12,24,91,31);
		borderPanel1.add(b_add);
		b_save = new java.awt.Button("贮存");
		b_save.reshape(12,120,91,31);
		borderPanel1.add(b_save);
		b_delete = new java.awt.Button("删除");
		b_delete.reshape(12,72,91,31);
		borderPanel1.add(b_delete);
		b_cancel = new java.awt.Button("取消");
		b_cancel.reshape(12,168,91,31);
		borderPanel1.add(b_cancel);
		b_retrieve = new java.awt.Button("重取数据");
		b_retrieve.reshape(12,300,91,31);
		borderPanel1.add(b_retrieve);
		try {
    		grid1 = new symantec.itools.db.awt.Grid(informix_tblcoffinfo,0);
		} catch (symjava.sql.SQLException e) {
		    System.out.println(e.getMessage());
		    new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		    return;
		}
		grid1.reshape(24,60,384,360);
		keyPressManagerPanel1.add(grid1);
		//}}

        //grid1.setupAutonumbering(0,0);
		grid1.setHeading("海关代码",1,7);
		grid1.setHeading("报关员代码",2,7);
		grid1.setHeading("网络用户",3,6);
        grid1.setHeading("EMail地址",4,30);
        //grid1.useRowHeadings(false);
        //grid1.setRowHeadingWidth(1);
        //grid1.setCurrentCell(1,1);
        //grid1.requestFocus();
        //grid1.keyDown(new Event(grid1,Event.KEY_PRESS,null),Event.UP);

		//{{INIT_MENUS
		//}}
	}

    public synchronized void show() {
    	super.show();
		grid1.reshape(24,60,384,348);
		grid1.repaint();
	}

	public boolean handleEvent(Event event) {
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
		if (event.target == b_cancel && event.id == Event.ACTION_EVENT) {
			bCancel_Clicked(event);
			return true;
		}
		if (event.target == b_retrieve && event.id == Event.ACTION_EVENT) {
			bRetrieve_Clicked(event);
			return true;
		}
		return super.handleEvent(event);
	}

	//{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	symantec.itools.awt.Label3D label3D1;
	symantec.itools.awt.BorderPanel borderPanel1;
	java.awt.Button b_add;
	java.awt.Button b_save;
	java.awt.Button b_delete;
	java.awt.Button b_cancel;
	java.awt.Button b_retrieve;
	symantec.itools.db.awt.Grid grid1;
	//}}
    int row=0;
    int status=OLD;
    symantec.itools.db.pro.RelationView informix_tblcoffinfo;
//{{DECLARE_MENUS
	//}}
}
