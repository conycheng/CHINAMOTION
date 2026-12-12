/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;
import java.util.Hashtable; 
public class AddServiceToServicePlan extends Panel {
	void bReturn_Clicked() {

        try {if (informix_tblServices != null) informix_tblServices.closeMultiView();} catch (symjava.sql.SQLException e) {}
		//{{CONNECTION
		// Disable the Panel
        ECS.removeservicePlanConfigurationPanel();
		//}}
	}

	void bRetrieve_Clicked() {

		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		srvc_idList.clear();
		htService=new Hashtable(10);
		try {
		    informix_tblServices.restartMultiView();
		    int i=0;
		    String key;
		    if(informix_tblServices.first()){
		        String id;
		        do{
		            id=informix_tblServices.getString("srvc_id");
		            if(id==null){
		                id="";
		            }
		            srvc_idList.addItem(id.trim());
		            //key="\""+i+"\"";
		            key=id.trim();
		            htService.put(key,informix_tblServices.getCurrentRecordNumberString());
		            i++;
		        }while(informix_tblServices.next());
		    }
		    for(int r=0;r<parent.servicerow;r++){
		        String id=parent.servicemultiList.getCellText(r,0);
		        if(id!=null){
		            int num=srvc_idList.countItems();
		            for(int j=0;j<num;j++){
		                if(id.trim().equals(srvc_idList.getItem(j).trim())){
		                    srvc_idList.delItem(j);
		                    break;
		                }
		            }
		        }
		    }

		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void srvcId_ListSelect(Event event) {
	    srvc_id.setText("");
	    descr.setText("");
	    defaultUnits.setText("");
	    maxUnits.setText("");
	    int index=srvc_idList.getSelectedIndex();
	    if(index>-1){
	        String key;//="\""+index+"\"";
	        key=(String)htService.get(srvc_idList.getItem(index).trim());
	        if(key!=null){
	            try{
    	            if(informix_tblServices.goTo(key)){
    	                key=informix_tblServices.getString("srvc_id");
    	                if(key==null){
    	                    key="";
    	                }
    	                srvc_id.setText(key);
    	                key=informix_tblServices.getString("descr");
    	                if(key==null){
    	                    key="";
    	                }
    	                descr.setText(key);
    	            }
    	            else{
                        new ErrorMessageBox(ECS.ecs,"错误: 找不到服务资料记录.").show();
    	            }
    	        }
    	        catch(symjava.sql.SQLException e){
                    new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
    	        }
	        }
	        else{
                new ErrorMessageBox(ECS.ecs,"错误: 系统哈希表错误.").show();
	        }
	        defaultUnits.requestFocus();
	    }
		//{{CONNECTION
		// Disable the Frame
		//}}
	}

	void bCancel_Clicked(Event event) {

        try {if (informix_tblServices != null) informix_tblServices.closeMultiView();} catch (symjava.sql.SQLException e) {}
        ECS.removeservicePlanConfigurationPanel();
        
		//{{CONNECTION
		// Disable the Frame
		//}}
	}

	void bApply_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
	    
	    String id,des,unit1,unit2;
	    id=srvc_id.getText();
	    if(id==null){
	        return;
	    }
	    id=id.trim();
	    if(id.length()==0){
	        return;
	    }
	    
	    des=descr.getText();
	    if(des==null){
	        des="";
	    }
	    des=des.trim();
	    
	    unit1=defaultUnits.getText();
	    if(unit1!=null){
	        unit1=unit1.trim();
	        if(unit1.equals("")){
	            unit1=null;
	        }
	    }
	    if(unit1==null){
	        unit1="*";
	    }
	    unit2=maxUnits.getText();
	    if(unit2!=null){
	        unit2=unit2.trim();
	        if(unit2.equals("")){
	            unit2=null;
	        }
	    }
	    if(unit2==null){
	        unit2="*";
	    }
	    else{
    	    unit2=unit2.trim();
    	}
	    srvc_idList.delItem(srvc_idList.getSelectedIndex());
	    srvc_id.setText("");
	    descr.setText("");
	    defaultUnits.setText("");
	    maxUnits.setText("");
        parent.addItem(id,unit1+"/"+unit2,des);

		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}


	public AddServiceToServicePlan(ServicePlan parent) {
        this.parent=parent;
		//{{INIT_CONTROLS
		setLayout(new CardLayout(0,0));
		resize(580,450);
		setBackground(new Color(12632256));
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,580,450);
		add(keyPressManagerPanel1);
		srvc_idList = new java.awt.List(0,false);
		keyPressManagerPanel1.add(srvc_idList);
		srvc_idList.reshape(24,132,120,201);
		label3D3 = new symantec.itools.awt.Label3D();
		label3D3.reshape(12,36,276,42);
		label3D3.setFont(new Font("Dialog", Font.BOLD, 18));
		keyPressManagerPanel1.add(label3D3);
		label3D3.setText("服务计划配置--服务项目");
		label3D1 = new symantec.itools.awt.Label3D();
		label3D1.reshape(24,108,119,30);
		keyPressManagerPanel1.add(label3D1);
		label3D1.setText("服务项目代码");
		label3D2 = new symantec.itools.awt.Label3D();
		label3D2.reshape(156,132,51,30);
		keyPressManagerPanel1.add(label3D2);
		label3D2.setText("》》");
		borderPanel1 = new symantec.itools.awt.BorderPanel();
		borderPanel1.setLayout(null);
		borderPanel1.reshape(216,132,341,264);
		keyPressManagerPanel1.add(borderPanel1);
		borderPanel1.setPaddingTop(1);
		borderPanel1.setPaddingBottom(1);
		borderPanel1.setPaddingLeft(1);
		borderPanel1.setPaddingRight(1);
		borderPanel1.setIPadTop(1);
		borderPanel1.setIPadBottom(1);
		borderPanel1.setIPadSides(1);
		borderPanel1.setBevelStyle(symantec.itools.awt.BorderPanel.BEVEL_LOWERED);
		label1 = new java.awt.Label("服务代码:");
		label1.reshape(12,12,82,26);
		borderPanel1.add(label1);
		label2 = new java.awt.Label("描述：");
		label2.reshape(12,48,43,18);
		borderPanel1.add(label2);
		srvc_id = new symantec.itools.awt.Label3D();
		srvc_id.reshape(96,12,97,20);
		borderPanel1.add(srvc_id);
		srvc_id.setAlignStyle(symantec.itools.awt.Label3D.ALIGN_LEFT);
		srvc_id.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		srvc_id.setText("");
		descr = new symantec.itools.awt.Label3D();
		descr.reshape(96,48,216,20);
		borderPanel1.add(descr);
		descr.setAlignStyle(symantec.itools.awt.Label3D.ALIGN_LEFT);
		descr.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		descr.setText(" ");
		borderPanel2 = new symantec.itools.awt.BorderPanel();
		borderPanel2.setLayout(null);
		borderPanel2.reshape(26,110,286,94);
		borderPanel1.add(borderPanel2);
		borderPanel2.setPaddingTop(1);
		borderPanel2.setPaddingBottom(1);
		borderPanel2.setPaddingLeft(1);
		borderPanel2.setPaddingRight(1);
		borderPanel2.setIPadTop(1);
		borderPanel2.setIPadBottom(1);
		borderPanel2.setIPadSides(1);
		borderPanel2.setBevelStyle(symantec.itools.awt.BorderPanel.BEVEL_LOWERED);
		label3 = new java.awt.Label("单位",Label.CENTER);
		label3.reshape(84,12,92,24);
		label3.setFont(new Font("Dialog", Font.BOLD, 14));
		borderPanel2.add(label3);
		label4 = new java.awt.Label("缺省值：");
		label4.reshape(0,48,68,20);
		borderPanel2.add(label4);
		defaultUnits = new java.awt.TextField();
		defaultUnits.reshape(72,48,65,20);
		borderPanel2.add(defaultUnits);
		label5 = new java.awt.Label("最大值：");
		label5.reshape(144,48,64,20);
		borderPanel2.add(label5);
		maxUnits = new java.awt.TextField();
		maxUnits.reshape(216,48,65,20);
		borderPanel2.add(maxUnits);
		b_apply = new java.awt.Button("使用");
		b_apply.reshape(120,216,98,35);
		borderPanel1.add(b_apply);
		b_retrieve = new java.awt.Button("重取数据");
		b_retrieve.reshape(24,372,72,29);
		keyPressManagerPanel1.add(b_retrieve);
		b_return = new java.awt.Button("返回");
		b_return.reshape(120,372,72,29);
		keyPressManagerPanel1.add(b_return);
		//}}
		srvc_idList.clear();
		htService=new Hashtable(10);
		try {
		    symantec.itools.db.pro.Request informix_tblServicesRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_tblServicesRequest.setSQL("SELECT srvc_id,descr FROM informix.tblServices");
		    informix_tblServicesRequest.setOptimisticConcurrency("All");
		    informix_tblServicesRequest.setInitialRecordPosition("First");
		    informix_tblServices = new symantec.itools.db.pro.RelationView(informix_tblServicesRequest);
		    informix_tblServices.setName("informix_tblServices");
		/*
		    int i=0;
		    String key;
		    if(informix_tblServices.first()){
		        String id;
		        do{
		            id=informix_tblServices.getString("srvc_id");
		            if(id==null){
		                id="";
		            }
		            srvc_idList.addItem(id);
		            key="\""+i+"\"";
		            htService.put(key,informix_tblServices.getCurrentRecordNumberString());
		            i++;
		        }while(informix_tblServices.next());
		    }
		    */
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		    return;
		}
        bRetrieve_Clicked();
		//{{INIT_MENUS
		//}}
	}
    public synchronized void show() {
    	super.show();
		srvc_idList.reshape(24,132,120,214);
    }

	public boolean handleEvent(Event event) {
		if (event.target == b_apply && event.id == Event.ACTION_EVENT) {
			bApply_Clicked(event);
			return true;
		}
		if (event.target == srvc_idList && event.id == Event.LIST_SELECT) {
			srvcId_ListSelect(event);
			return true;
		}
		if (event.target == b_retrieve && event.id == Event.ACTION_EVENT) {
			bRetrieve_Clicked();
			return true;
		}
		if (event.target == b_return && event.id == Event.ACTION_EVENT) {
			bReturn_Clicked();
			return true;
		}
		return super.handleEvent(event);
	}

	//{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.List srvc_idList;
	symantec.itools.awt.Label3D label3D3;
	symantec.itools.awt.Label3D label3D1;
	symantec.itools.awt.Label3D label3D2;
	symantec.itools.awt.BorderPanel borderPanel1;
	java.awt.Label label1;
	java.awt.Label label2;
	symantec.itools.awt.Label3D srvc_id;
	symantec.itools.awt.Label3D descr;
	symantec.itools.awt.BorderPanel borderPanel2;
	java.awt.Label label3;
	java.awt.Label label4;
	java.awt.TextField defaultUnits;
	java.awt.Label label5;
	java.awt.TextField maxUnits;
	java.awt.Button b_apply;
	java.awt.Button b_retrieve;
	java.awt.Button b_return;
	//}}
	ServicePlan parent;
    symantec.itools.db.pro.RelationView informix_tblServices;
    Hashtable htService;
	//{{DECLARE_MENUS
	//}}
}
