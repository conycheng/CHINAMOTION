/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;

public class ServiceSet extends Panel {
	void bRetrieve_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
//		srvc_id.clear();
//		descr.clear();
		SvcList.clear();
		try {
		    symantec.itools.db.pro.Request informix_tblServicesRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_tblServicesRequest.setSQL("SELECT srvc_id,descr FROM informix.tblServices");
		    informix_tblServicesRequest.setOptimisticConcurrency("All");
		    informix_tblServicesRequest.setInitialRecordPosition("First");
		    symantec.itools.db.pro.RelationView informix_tblServices = new symantec.itools.db.pro.RelationView(informix_tblServicesRequest);
		    informix_tblServices.setName("informix_tblServices");
		    if(informix_tblServices.first()){
		        String id,des;
		        do{
		            id=informix_tblServices.getString("srvc_id");
		            des=informix_tblServices.getString("descr");
		            if(id==null){
		                id="";
		            }
		            if(des==null){
		                des="";
		            }
		            addItem(id,des);
		        }while(informix_tblServices.next());
		    }
		    try {if (informix_tblServices!=null) informix_tblServices.closeMultiView();} catch (symjava.sql.SQLException e) {}
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

/*	void srvcId_ListSelect(Event event) {
        int index=srvc_id.getSelectedIndex();
        if(index>-1){
            descr.select(index);
        }
	}

	void descr_ListSelect(Event event) {

        int index=descr.getSelectedIndex();
        if(index>-1){
            srvc_id.select(index);
        }
	}
*/	
	void bDelete_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

//        String id=srvc_id.getSelectedItem();
        String id = SvcList.getCellText(SvcList.getSelectedRow(), 0);
        if(id!=null){
            Services services=new Services(this,Services.SERVICE_DEL);
            if(services.init(id)){
                if(ECS.setserviceConfigurationPanel(services)){
                }
                else{
                    new ErrorMessageBox(ECS.ecs,"错误: 产生服务显示界面时发生错误.").show();
                }
            }
            else{
                new ErrorMessageBox(ECS.ecs,"错误: 产生服务显示界面时发生错误.").show();
            }
        }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void bEdit_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

//        String id=srvc_id.getSelectedItem();
        String id = SvcList.getCellText(SvcList.getSelectedRow(), 0);
        if(id!=null){
            Services services=new Services(this,Services.SERVICE_EDIT);
            if(services.init(id)){
                if(ECS.setserviceConfigurationPanel(services)){
                }
                else{
                    new ErrorMessageBox(ECS.ecs,"错误: 产生服务输入界面时发生错误.").show();
                }
            }
            else{
                new ErrorMessageBox(ECS.ecs,"错误: 产生服务输入界面时发生错误.").show();
            }
        }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void bAdd_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
	    
        Services services=new Services(this,Services.SERVICE_ADD);
        if(ECS.setserviceConfigurationPanel(services)){
        }
        else{
            new ErrorMessageBox(ECS.ecs,"错误: 产生服务输入界面时发生错误.").show();
        }

		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}


	public ServiceSet() {

		//{{INIT_CONTROLS
		setLayout(null);
//		addNotify();
		resize(580,450);
		setBackground(new Color(12632256));
		b_add = new java.awt.Button("新增");
		b_add.reshape(456,24,98,29);
		add(b_add);
		b_delete = new java.awt.Button("删除");
		b_delete.reshape(456,120,98,29);
		add(b_delete);
		b_edit = new java.awt.Button("编辑");
		b_edit.reshape(456,72,98,29);
		add(b_edit);
		b_retrieve = new java.awt.Button("重取数据");
		b_retrieve.reshape(456,336,98,29);
		add(b_retrieve);
		SvcList = new symantec.itools.awt.MultiList();
		SvcList.reshape(12,24,432,384);
		add(SvcList);
		SvcList.setCellFont(new java.awt.Font("Courier",java.awt.Font.PLAIN,12));
		{
			java.lang.String[] tempString = new java.lang.String[2];
			tempString[0] = new java.lang.String("服务代码");
			tempString[1] = new java.lang.String("描述");
			SvcList.setHeadings(tempString);
		}
		{
			java.lang.String[] tempString = new java.lang.String[1];
			tempString[0] = new java.lang.String("150");
			SvcList.setColumnSizes(tempString);
		}
		//}}
//		srvc_id.clear();
//		descr.clear();

		SvcList.clear();
		try {
		    symantec.itools.db.pro.Request informix_tblServicesRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_tblServicesRequest.setSQL("SELECT srvc_id,descr FROM informix.tblServices");
		    informix_tblServicesRequest.setOptimisticConcurrency("All");
		    informix_tblServicesRequest.setInitialRecordPosition("First");
		    symantec.itools.db.pro.RelationView informix_tblServices = new symantec.itools.db.pro.RelationView(informix_tblServicesRequest);
		    informix_tblServices.setName("informix_tblServices");
		    if(informix_tblServices.first()){
		        String id,des;
		        do{
		            id=informix_tblServices.getString("srvc_id");
		            des=informix_tblServices.getString("descr");
		            if(id==null){
		                id="";
		            }
		            if(des==null){
		                des="";
		            }
		            addItem(id,des);
		        }while(informix_tblServices.next());
		    }
		    try {if (informix_tblServices!=null) informix_tblServices.closeMultiView();} catch (symjava.sql.SQLException e) {}
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		    return;
		}
	}
	
    public synchronized void show() {
    	super.show();    	
//		descr.reshape(144,48,276,357);
//		srvc_id.reshape(36,48,108,357);
    }

	public boolean handleEvent(Event event) {
    	if (event.id == Event.WINDOW_DESTROY) {
            hide();         // hide the Frame
            return true;
    	}
		if (event.target == b_add && event.id == Event.ACTION_EVENT) {
			bAdd_Clicked(event);
			return true;
		}
		if (event.target == b_edit && event.id == Event.ACTION_EVENT) {
			bEdit_Clicked(event);
			return true;
		}
		if (event.target == b_delete && event.id == Event.ACTION_EVENT) {
			bDelete_Clicked(event);
			return true;
		}
		if (event.target == b_retrieve && event.id == Event.ACTION_EVENT) {
			bRetrieve_Clicked(event);
			return true;
		}
		return super.handleEvent(event);
	}
	
    public void addItem(String service_id,String description){
        boolean isExist=false;
//        int num=srvc_id.countItems();
        int num=SvcList.getNumberOfRows();
        int i=0;
        String id;
        while(!isExist&&i<num){
//            id=srvc_id.getItem(i);
            id = SvcList.getCellText(i, 0);
            if(id!=null){
                id=id.trim();
                if(id.equals(service_id)){
                    isExist=true;
                }
                else{
                    i++;
                }
            }
            else{
                i++;
            }
        }
/*        if(isExist){
            srvc_id.replaceItem(service_id,i);
            descr.replaceItem(description,i);
        }
        else{
            srvc_id.addItem(service_id);
            descr.addItem(description);
        }
*/
        SvcList.addTextCell(i, 0, service_id);
        SvcList.addTextCell(i, 1, description);
    }
	//{{DECLARE_CONTROLS
	java.awt.Button b_add;
	java.awt.Button b_delete;
	java.awt.Button b_edit;
	java.awt.Button b_retrieve;
	symantec.itools.awt.MultiList SvcList;
	//}}

	//{{DECLARE_MENUS
	//}}
}
