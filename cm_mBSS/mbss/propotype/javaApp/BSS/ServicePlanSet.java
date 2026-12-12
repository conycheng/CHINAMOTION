/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;

public class ServicePlanSet extends Panel {
	void bRetrieve_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);


		//{{CONNECTION
		// Disable the Panel
        SvrPlnList.clear();
		try {
		    String id,des;
		    symantec.itools.db.pro.Request informix_tblServicePlanRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_tblServicePlanRequest.setSQL("SELECT plan_id,plan_descr FROM informix.tblServicePlan");
		    informix_tblServicePlanRequest.setOptimisticConcurrency("All");
		    informix_tblServicePlanRequest.setInitialRecordPosition("First");
		    symantec.itools.db.pro.RelationView informix_tblServicePlan = new symantec.itools.db.pro.RelationView(informix_tblServicePlanRequest);
		    informix_tblServicePlan.setName("informix_tblServicePlan");
		    if(informix_tblServicePlan.first()){
		        do{
		            id=informix_tblServicePlan.getString("plan_id");
		            des=informix_tblServicePlan.getString("plan_descr");
		            if(id==null){
		                id="";
		            }
		            if(des==null){
		                des="";
		            }
		            addItem(id,des);
		        }while(informix_tblServicePlan.next());
		        SvrPlnList.setSelectedRow(0);
		    }
		    try {if (informix_tblServicePlan!=null) informix_tblServicePlan.closeMultiView();} catch (symjava.sql.SQLException e) {}
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

		//}}
	}


	void bDelete_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
//        String id=plan_id.getSelectedItem();
        String id = SvrPlnList.getCellText(SvrPlnList.getSelectedRow(), 0);
        if(id!=null){
            id=id.trim();
            if(id.equals("")){
		        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
                return;
            }
        }
        else{
	        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
            return;
        }
        ServicePlan servicePlan=new ServicePlan(this,ServicePlan.SERVICE_PLAN_DEL);
        if(!servicePlan.init(id)){
            new ErrorMessageBox(ECS.ecs,"错误: 起始服务计划输入界面时发生错误.").show();
		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
            return ;
        }
        if(ECS.setservicePlanConfigurationPanel(servicePlan)){
            servicePlan.repaint();
        }
        else
        {
            new ErrorMessageBox(ECS.ecs,"错误: 起始服务计划输入界面时发生错误.").show();
        }

		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void bEdit_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
//        String id=plan_id.getSelectedItem();
        String id = SvrPlnList.getCellText(SvrPlnList.getSelectedRow(), 0);
        if(id!=null){
            id=id.trim();
            if(id.equals("")){
		        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
                return;
            }
        }
        else{
		   ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
              return;
        }
        ServicePlan servicePlan=new ServicePlan(this,ServicePlan.SERVICE_PLAN_EDIT);
        if(!servicePlan.init(id)){
            new ErrorMessageBox(ECS.ecs,"错误: 起始服务计划输入界面时发生错误.").show();
		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
            return ;
        }
        if(ECS.setservicePlanConfigurationPanel(servicePlan)){
            servicePlan.repaint();
        }
        else
        {
            new ErrorMessageBox(ECS.ecs,"错误: 起始服务计划输入界面时发生错误.").show();
        }

		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void bAdd_Clicked(Event event) {

		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
        ServicePlan servicePlan=new ServicePlan(this,ServicePlan.SERVICE_PLAN_ADD);
        if(ECS.setservicePlanConfigurationPanel(servicePlan)){
        }
        else
        {
            new ErrorMessageBox(ECS.ecs,"错误: 起始服务计划输入界面时发生错误.").show();
        }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}


	public ServicePlanSet() {

		//{{INIT_CONTROLS
		setLayout(null);
//		addNotify();
		resize(580,450);
		setBackground(new Color(12632256));
		b_delete = new java.awt.Button("删除");
		b_delete.reshape(456,120,99,30);
		add(b_delete);
		b_edit = new java.awt.Button("编辑");
		b_edit.reshape(456,72,97,28);
		add(b_edit);
		b_add = new java.awt.Button("新增");
		b_add.reshape(456,24,98,29);
		add(b_add);
		b_retrieve = new java.awt.Button("重取数据");
		b_retrieve.reshape(456,336,98,29);
		add(b_retrieve);
		SvrPlnList = new symantec.itools.awt.MultiList();
		SvrPlnList.reshape(12,24,432,384);
		add(SvrPlnList);
		SvrPlnList.setCellFont(new java.awt.Font("Courier",java.awt.Font.PLAIN,12));
		{
			java.lang.String[] tempString = new java.lang.String[2];
			tempString[0] = new java.lang.String("服务计划代码");
			tempString[1] = new java.lang.String("描述");
			SvrPlnList.setHeadings(tempString);
		}
		{
			java.lang.String[] tempString = new java.lang.String[2];
			tempString[0] = new java.lang.String("150");
			SvrPlnList.setColumnSizes(tempString);
		}
		//}}
	    SvrPlnList.clear();

		try {
		    String id,des;
		    symantec.itools.db.pro.Request informix_tblServicePlanRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_tblServicePlanRequest.setSQL("SELECT plan_id,plan_descr FROM informix.tblServicePlan");
		    informix_tblServicePlanRequest.setOptimisticConcurrency("All");
		    informix_tblServicePlanRequest.setInitialRecordPosition("First");
		    symantec.itools.db.pro.RelationView informix_tblServicePlan = new symantec.itools.db.pro.RelationView(informix_tblServicePlanRequest);
		    informix_tblServicePlan.setName("informix_tblServicePlan");
		    if(informix_tblServicePlan.first()){
		        do{
		            id=informix_tblServicePlan.getString("plan_id");
		            des=informix_tblServicePlan.getString("plan_descr");
		            if(id==null){
		                id="";
		            }
		            if(des==null){
		                des="";
		            }
		            addItem(id,des);
		        }while(informix_tblServicePlan.next());
		        SvrPlnList.setSelectedRow(0);
		    }
		    try {if (informix_tblServicePlan!=null) informix_tblServicePlan.closeMultiView();} catch (symjava.sql.SQLException e) {}
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		    return;
		}

		//{{INIT_MENUS
		//}}
	}

	public ServicePlanSet(String title) {
	    this();
	    //setTitle(title);
	}

    public synchronized void show() {
    	super.show();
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
    public boolean addItem(String id,String descr){
        if(id!=null){
            id=id.trim();
            if(id.length()==0){
                id=null;
            }

        }
        if(id==null){
            return false;
        }

        if(descr==null){
            descr="";
        }
/*        
        int i=0,num=plan_id.countItems();
        boolean exist=false;
        while(!exist&&i<num){
            if(id.equals(plan_id.getItem(i).trim())){
                exist=true;
            }
            else{
                i++;
            }
        }
        if(exist){
            plan_id.replaceItem(id,i);
            plan_descr.replaceItem(descr,i);
        }
        else{
            plan_id.addItem(id);
            plan_descr.addItem(descr);
        }
*/
        int i=0, num=SvrPlnList.getNumberOfRows();
        boolean exist=false;
        while (!exist && i<num) {
            if (id.equals(SvrPlnList.getCellText(i, 0).trim())) {
                exist=true;
            }
            else {
                i++;
            }
        }
        SvrPlnList.addTextCell(i, 0, id);
        SvrPlnList.addTextCell(i, 1, descr);
        return true;
    }
	//{{DECLARE_CONTROLS
	java.awt.Button b_delete;
	java.awt.Button b_edit;
	java.awt.Button b_add;
	java.awt.Button b_retrieve;
	symantec.itools.awt.MultiList SvrPlnList;
	//}}

	//{{DECLARE_MENUS
	//}}
}
