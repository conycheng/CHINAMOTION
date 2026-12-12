/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;
import symantec.itools.awt.*;
import java.io.IOException;

public class ServicePlan extends Panel {
	void bCancel_Clicked(Event event) {
        // to do: place event handler code here.
        ECS.removeservicePlanConfigurationPanel();
	}

	void bSure_Clicked(Event event) {
	    if(op_mode == SERVICE_PLAN_DEL){
	        try{
		        symantec.itools.db.pro.Request informix_rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		        informix_rq.setSQL("DELETE FROM informix.tblserviceplancomp WHERE plan_id=\""+Dt.plan_id+"\"");
		        informix_rq.executeRequest();
		        informix_rq.setSQL("DELETE FROM informix.tblserviceplan WHERE plan_id = '" + Dt.plan_id + "' ");
		        informix_rq.executeRequest();
		    }
		    catch(symjava.sql.SQLException e){
                new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		    }
		    
		    parent.bRetrieve_Clicked(null);
		    bCancel_Clicked(null);
            new ErrorMessageBox(ECS.ecs,"注意: 服务计划成功录入.").show();
		    
		    return;
	    }
	    
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		getData(Dt);
		Dt.trim();
		if(Dt.plan_id==null){
		    
		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
		    return;
		}
		if (bFirst){
		    if(Dt.insert()){
    		    plan_id.setEditable(false);
    		    parent.addItem(Dt.plan_id,Dt.plan_descr);
    		    bFirst = false;
    		    
    		}
    		else{
                new ErrorMessageBox(ECS.ecs,"错误: 服务计划增加失败.").show();
		        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
    		    return;
    		}
		}
		else{
		    if(!Dt.update()){
                new ErrorMessageBox(ECS.ecs,"错误: 服务计划更改失败.").show();
		        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
		        return;
		    }
		}
		int i=0;
		try{
		    String str=null,unit1=null,unit2=null,sql = null;
		    symantec.itools.db.pro.Request informix_rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_rq.setSQL("DELETE FROM informix.tblserviceplancomp WHERE plan_id=\""+Dt.plan_id+"\"");
		    informix_rq.executeRequest();
		    while(i<servicerow){
		        sql=null;
		        unit1=null;
		        unit2=null;
		        str=servicemultiList.getCellText(i,0);
		        if(str!=null){
		            str=str.trim();
		            sql="(\""+Dt.plan_id+"\",\""+str+"\"";
		            str=servicemultiList.getCellText(i,1);
		            if(str!=null){
		                unit1=str.substring(0,str.indexOf("/"));
		                unit2=str.substring(str.indexOf("/")+1);
		                if(unit1!=null){
		                    unit1=unit1.trim();
		                    if(unit1.equals("*")){
		                        unit1=null;
		                    }
		                }
		                if(unit2!=null){
		                    unit2=unit2.trim();
		                    if(unit2.equals("*")){
		                        unit2=null;
		                    }
		                }
		            }
		            if(unit1==null){
		                sql+=",NULL";
		            }
		            else{
		                sql+=","+unit1;
		            }
		            if(unit2==null){
		                sql+=",NULL)";
		            }
		            else{
		                sql+=","+unit2+")";
		            }
		            informix_rq.setSQL("INSERT INTO informix.tblserviceplancomp Values "+sql);
		            informix_rq.executeRequest();
		        }
		        i++;

		    }
		}
		catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
        new ErrorMessageBox(ECS.ecs,"记录成功录入.").show();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
		
	}

	void bDelete_Clicked(Event event) {
	    int r;
	    r=servicemultiList.getSelectedRow();
	    if(r>-1){
	        /* Deleted by Deng Lin 1998-07-29 10:00
    	    for(int i=r;i<servicerow;i++){
    	    */
    	    //( Added by Deng Lin 1998-07-29 10:00
    	    for(int i=r;i<(servicerow-1);i++){
    	    //)
    	        servicemultiList.addTextCell(i,0,servicemultiList.getCellText(i+1,0));
    	        servicemultiList.addTextCell(i,1,servicemultiList.getCellText(i+1,1));
    	        servicemultiList.addTextCell(i,2,servicemultiList.getCellText(i+1,2));
    	    }
    	    servicerow--;
    	    servicemultiList.addTextCell(servicerow,0,"");
    	    servicemultiList.addTextCell(servicerow,1,"");
    	    servicemultiList.addTextCell(servicerow,2,"");

    	    //( Added by Deng Lin 1998-07-29 10:00
    	    currentrow = r;
    	    //)
    	    
    	    if(currentrow>=servicerow){
    	        currentrow=servicerow-1;
    	    }
            multilistSelect(servicemultiList,currentrow);
            
    	}    	
	    
	}

	void bAdd_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
	    
	    CompAdd=true;
		AddServiceToServicePlan instance=new AddServiceToServicePlan(this);
		ECS.setservicePlanConfigurationPanel(instance);
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
		
	}

    public ServicePlan(ServicePlanSet parent,int mode) {
        op_mode = mode;
	    ECS.ecs.add(this);
	    this.parent=parent;
	    //Init Data
	    Dt=new DServicePlan();
	    Dc=new DServicePlanComp();
		//{{INIT_CONTROLS
		setLayout(null);
//		addNotify();
		resize(580,430);
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,580,430);
		keyPressManagerPanel1.setForeground(new Color(0));
		keyPressManagerPanel1.setBackground(new Color(12632256));
		add(keyPressManagerPanel1);
		label1 = new java.awt.Label("服务计划代码");
		label1.reshape(12,12,96,24);
		keyPressManagerPanel1.add(label1);
		label7 = new java.awt.Label("备忘");
		label7.reshape(12,156,48,24);
		keyPressManagerPanel1.add(label7);
		label4 = new java.awt.Label("折扣量");
		label4.reshape(12,120,60,24);
		keyPressManagerPanel1.add(label4);
		label3 = new java.awt.Label("开始日期");
		label3.reshape(12,84,72,24);
		keyPressManagerPanel1.add(label3);
		label2 = new java.awt.Label("描述");
		label2.reshape(12,48,48,25);
		keyPressManagerPanel1.add(label2);
		label5 = new java.awt.Label("结束日期");
		label5.reshape(252,84,72,24);
		keyPressManagerPanel1.add(label5);
		plan_id = new java.awt.TextField(10);
		plan_id.reshape(108,12,100,20);
		keyPressManagerPanel1.add(plan_id);
		plan_descr = new java.awt.TextField(30);
		plan_descr.reshape(108,48,348,20);
		keyPressManagerPanel1.add(plan_descr);
		start_date = new symantec.itools.awt.FormattedTextField();
		start_date.reshape(108,84,120,20);
		keyPressManagerPanel1.add(start_date);
		start_date.setMask("99/-99/-99/ 99/:99/:99");
		stop_date = new symantec.itools.awt.FormattedTextField();
		stop_date.reshape(336,84,120,20);
		keyPressManagerPanel1.add(stop_date);
		stop_date.setMask("99/-99/-99/ 99/:99/:99");
		Group1 = new CheckboxGroup();
		discount_type0 = new java.awt.Checkbox("固定折扣", Group1, true);
		discount_type0.reshape(264,132,84,20);
		keyPressManagerPanel1.add(discount_type0);
		discount_type1 = new java.awt.Checkbox("折扣率", Group1, false);
		discount_type1.reshape(360,132,72,24);
		keyPressManagerPanel1.add(discount_type1);
		b_add = new java.awt.Button("新增");
		b_add.reshape(384,276,72,24);
		keyPressManagerPanel1.add(b_add);
		b_delete = new java.awt.Button("删除");
		b_delete.reshape(384,312,72,24);
		keyPressManagerPanel1.add(b_delete);
		servicemultiList = new symantec.itools.awt.xMultiList();
		servicemultiList.reshape(12,276,367,120);
		keyPressManagerPanel1.add(servicemultiList);
		servicemultiList.setCellFont(new java.awt.Font("Courier",java.awt.Font.PLAIN,12));
		{
			java.lang.String[] tempString = new java.lang.String[3];
			tempString[0] = new java.lang.String("服务项目");
			tempString[1] = new java.lang.String("单 位");
			tempString[2] = new java.lang.String("描    述");
			servicemultiList.setHeadings(tempString);
		}
		{
			java.lang.String[] tempString = new java.lang.String[2];
			tempString[0] = new java.lang.String("90");
			tempString[1] = new java.lang.String("50");
			servicemultiList.setColumnSizes(tempString);
		}
		b_sure = new java.awt.Button("确定");
		b_sure.reshape(480,24,74,30);
		keyPressManagerPanel1.add(b_sure);
		b_cancel = new java.awt.Button("返回");
		b_cancel.reshape(480,60,74,30);
		keyPressManagerPanel1.add(b_cancel);
		borderPanel1 = new symantec.itools.awt.BorderPanel();
		borderPanel1.setLayout(null);
		borderPanel1.reshape(468,12,110,408);
		keyPressManagerPanel1.add(borderPanel1);
		borderPanel1.setPaddingTop(1);
		borderPanel1.setPaddingBottom(1);
		borderPanel1.setPaddingLeft(1);
		borderPanel1.setIPadBottom(1);
		borderPanel1.setIPadSides(5);
		borderPanel1.setBevelStyle(symantec.itools.awt.BorderPanel.BEVEL_RAISED);
		discount_rate = new java.awt.TextField(8);
		discount_rate.reshape(108,120,120,20);
		keyPressManagerPanel1.add(discount_rate);
		notes = new java.awt.TextArea();
		notes.reshape(12,180,444,84);
		keyPressManagerPanel1.add(notes);
		//}}
        start_date.setText("");
        stop_date.setText("");
        new DateVerify();
/*        servicemultiList.setColumns(4);
        servicemultiList.setHeading("服务项目",0,90);
        servicemultiList.setColumnAlignment(1,MultiList.CENTER);
        servicemultiList.setHeading("单 位",1,160);
        servicemultiList.setColumnAlignment(2,MultiList.CENTER);
        servicemultiList.setHeading("描    述",2,367);
        servicemultiList.setColumnAlignment(3,MultiList.CENTER);
*/
		ECS.ecs.remove(this);
		plan_id.requestFocus();
		//{{INIT_MENUS
		//}}
    }

    public synchronized void show() {
    	super.show();
    }

    public synchronized void repaint() {
        super.repaint();
        servicemultiList.redraw();
    }
    
	public boolean handleEvent(Event event) {
		if (event.target == b_add && event.id == Event.ACTION_EVENT) {
			bAdd_Clicked(event);
			return true;
		}
		if (event.target == b_delete && event.id == Event.ACTION_EVENT) {
			bDelete_Clicked(event);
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
		if (event.target == plan_id && event.id == Event.KEY_PRESS) {
			Password.charTxtProc(event);
		}
		if (event.target == plan_descr && event.id == Event.KEY_PRESS) {
			Password.charTxtProc(event);
		}
		if (event.target == discount_rate && event.id == Event.KEY_PRESS) {
			Password.floatTxtProc(event);
		}
	    return super.handleEvent(event);
	}
	
    void ServicePlan_KeyPress(Event event) {
         // to do: place event handler code here.
		if(event.target == plan_id || event.target == plan_descr){
		    Password.charTxtProc(event);
		}
		else if(event.target == discount_rate){
		    Password.floatTxtProc(event);
		}
	}


    public boolean init(String Plan_id)
    {
        boolean success=false;
        if(Dt == null) Dt = new DServicePlan();
        if(Dt.fetchData(Plan_id)){
            setData(Dt);
            plan_id.setEditable(false);
            bFirst = false;
            if(querytblServ(Plan_id)){
            }
            success=true;
        }
        return success;
    }

     //read data from frame
     void getData(DServicePlan dtblsvc)
     {
        dtblsvc.plan_id = plan_id.getText();
        dtblsvc.plan_descr = plan_descr.getText();
        dtblsvc.start_date=start_date.getText();
        if(dtblsvc.start_date!=null){
            dtblsvc.start_date=dtblsvc.start_date.trim();
            if(dtblsvc.start_date.length()==0){
                dtblsvc.start_date=null;
            }
        }
        if(dtblsvc.start_date!=null){
            dtblsvc.start_date =DateVerify.verify(dtblsvc.start_date);
            if(dtblsvc.start_date==null){
                new ErrorMessageBox(ECS.ecs,"错误: 开始日期不合理.").show();
                dtblsvc.plan_id=null;
                return;
            }
        }
        dtblsvc.stop_date=stop_date.getText();
        if(dtblsvc.stop_date!=null){
            dtblsvc.stop_date=dtblsvc.stop_date.trim();
            if(dtblsvc.stop_date.length()==0){
                dtblsvc.stop_date=null;
            }
        }
        if(dtblsvc.stop_date!=null){
            dtblsvc.stop_date =DateVerify.verify(dtblsvc.stop_date);
            if(dtblsvc.stop_date==null){
                new ErrorMessageBox(ECS.ecs,"错误: 停止日期不合理.").show();
                dtblsvc.plan_id=null;
                return;
            }
        }
        dtblsvc.discount_rate = discount_rate.getText();
        Checkbox cb = Group1.getCurrent();
        if(cb == discount_type0){
            dtblsvc.discount_type = 0;
        }
        else if(cb == discount_type1){
            dtblsvc.discount_type = 1;
        }
        dtblsvc.notes = notes.getText();
    }


   //put base_data to Frame
    void setData(DServicePlan dtblsvc)
    {
        dtblsvc.trim();
        if(dtblsvc.plan_id==null){
            plan_id.setText("");
        }
        else{
            plan_id.setText(dtblsvc.plan_id);
        }
        if(dtblsvc.plan_descr==null){
            plan_descr.setText("");
        }
        else{
            plan_descr.setText(dtblsvc.plan_descr);
        }
        if(dtblsvc.start_date==null){
            start_date.setText("");
        }
        else{
            start_date.setText(dtblsvc.start_date);
        }
        if(dtblsvc.stop_date==null){
            stop_date.setText("");
        }
        else{
            stop_date.setText(dtblsvc.stop_date);
        }
        if(dtblsvc.discount_rate==null){
            discount_rate.setText("");
        }
        else{
            discount_rate.setText(dtblsvc.discount_rate);
        }
        switch(dtblsvc.discount_type){
            case 0:
                Group1.setCurrent(discount_type0);
                break;
            case 1:
                Group1.setCurrent(discount_type1);
                break;
        }
        if(notes==null){
            notes.setText("");
        }
        else{
            notes.setText(dtblsvc.notes);
        }
        show();
    }

    protected boolean querytblServ(String Plan_id)
    {
		boolean retv = true;
		try{
		    String sql = "SELECT p.srvc_id,p.units,p.max_units,s.descr FROM informix.tblServices s,informix.tblServicePlanComp p ";

		    if(!Plan_id.equals("")){
		        sql += "Where p.plan_id = '"+Plan_id+"' AND s.srvc_id = p.srvc_id ";
		    }
		    symantec.itools.db.pro.Request informix_tblServicePlanRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_tblServicePlanRequest.setSQL(sql);
		    informix_tblServicePlanRequest.setOptimisticConcurrency("All");
		    informix_tblServicePlanRequest.setInitialRecordPosition("First");
		    symantec.itools.db.pro.RelationView informix_tblServ = new symantec.itools.db.pro.RelationView(informix_tblServicePlanRequest);
		    informix_tblServ.setName("informix_tblServ");
		    if(informix_tblServ.first()){
	           String Aunits=String.valueOf(informix_tblServ.getInt("units"))+"/"+String.valueOf(informix_tblServ.getInt("max_units"));
               addItem(informix_tblServ.getString("srvc_id"),Aunits,informix_tblServ.getString("descr"));
               while(informix_tblServ.next()){
                  Aunits=String.valueOf(informix_tblServ.getInt("units"))+"/"+String.valueOf(informix_tblServ.getInt("max_units"));
                  addItem(informix_tblServ.getString("srvc_id"),Aunits,informix_tblServ.getString("descr"));
               }
            }
            try {if (informix_tblServ!=null) informix_tblServ.closeMultiView();} catch (symjava.sql.SQLException e) {}
		}
		catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
    		retv=false;
		}
		return retv;
    }

    public void addItem(String Tsrvc_id,String Tunits,String Tdescr)
    {
        if(Tsrvc_id==null)
            return;
        else
            Tsrvc_id=Tsrvc_id.trim();
        if(Tsrvc_id.length()==0){
            return;
        }
        if(Tdescr==null)
            Tdescr=" ";
        else
            Tdescr=Tdescr.trim();
        int r=0;
        boolean find=false;
        while(!find&&r<servicerow){
            if(Tsrvc_id.equals(servicemultiList.getCellText(r,0).trim())){
                find=true;
            }
            else{
                r++;
            }
        }
        if(find){
            servicemultiList.addTextCell(r,0,Tsrvc_id);
            servicemultiList.addTextCell(r,1,Tunits);
            servicemultiList.addTextCell(r,2,Tdescr);
            
         }
        else{
	        servicemultiList.addTextCell(servicerow,0,Tsrvc_id);
    	    servicemultiList.addTextCell(servicerow,1,Tunits);
    	    servicemultiList.addTextCell(servicerow,2,Tdescr);
    	    servicerow++;
    	    currentrow=servicerow-1;  
        }
       // Event e=new Event(servicemultiList,Event.MOUSE_DOWN,null);
       // servicemultiList.handleEvent(e);
        multilistSelect(servicemultiList,currentrow);
    }
	protected void multilistSelect(MultiList mlt,int i)
	{
//Patrick Sep 1	    
/*	    if(currentrow<0){
	        return;
	    }
	    mlt.setSelectedRow(i+1);
	    mlt.redraw();
	    //mlt.requestFocus();
	    //mlt.keyDown(new Event(mlt,Event.KEY_PRESS,null),Event.UP); // MultiList
*/
        if (i>=0) mlt.changeSelection(i, 0);
	}
    
    //{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.Label label1;
	java.awt.Label label7;
	java.awt.Label label4;
	java.awt.Label label3;
	java.awt.Label label2;
	java.awt.Label label5;
	java.awt.TextField plan_id;
	java.awt.TextField plan_descr;
	symantec.itools.awt.FormattedTextField start_date;
	symantec.itools.awt.FormattedTextField stop_date;
	java.awt.Checkbox discount_type0;
	CheckboxGroup Group1;
	java.awt.Checkbox discount_type1;
	java.awt.Button b_add;
	java.awt.Button b_delete;
	symantec.itools.awt.xMultiList servicemultiList;
	java.awt.Button b_sure;
	java.awt.Button b_cancel;
	symantec.itools.awt.BorderPanel borderPanel1;
	java.awt.TextField discount_rate;
	java.awt.TextArea notes;
	//}}
	
	public final static int SERVICE_PLAN_ADD = 0;
	public final static int SERVICE_PLAN_EDIT = 1;
	public final static int SERVICE_PLAN_DEL = 2;
	
	int op_mode = SERVICE_PLAN_ADD;
	boolean bFirst=true;
	boolean CompAdd=false;
    DServicePlan Dt = null;
    DServicePlanComp Dc=null;
    int servicerow=0;
    int currentrow=-1;
	//{{DECLARE_MENUS
	//}}
	ServicePlanSet parent;
}
//	keyPressManagerPanel1.setTabStop(plan_id);