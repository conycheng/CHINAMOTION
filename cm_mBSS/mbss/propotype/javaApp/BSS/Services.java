/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*; //FormattedTextField

public class Services extends Panel {
    public final static int SERVICE_ADD = 0;
    public final static int SERVICE_EDIT = 1;
    public final static int SERVICE_DEL = 2;

    boolean bFirst = true;
    DServices ds = null;
    int op_mode = SERVICE_ADD;

    ///get data from interface
    boolean init(String service_id)
    {
        return init(service_id,false);
    }

    boolean init(String service_id,boolean bFirst)
    {
        this.bFirst = bFirst;
        if(ds == null){
            ds = new DServices();
        }
        if(ds.fetchData(service_id)){
            setData(ds);
            srvc_id.setEditable(bFirst);
            return true;
        }
        return false;
    }

    void getData(DServices dsvc)
    {
        dsvc.srvc_id = srvc_id.getText();
        dsvc.descr = descr.getText();
        dsvc.var_charge_type = var_charge_type.getSelectedIndex();
        ///dsvc.recurrent = recurrent.getState(); //Checkbox
        dsvc.cal_interval = recurrent.getSelectedIndex();
        if (dsvc.cal_interval > 1) dsvc.cal_interval = -1;
        dsvc.price_waived = price_waived.getState();
        dsvc.unit_price = unit_price.getText();
        dsvc.unit_block = unit_block.getText();
        dsvc.round_up = (rnd_choice.getSelectedIndex()==0);
        dsvc.unit_prorated = unit_prorated.getState();
        dsvc.base_rate = base_rate.getText();
        Checkbox cb = gp_base_type.getCurrent();
        if(cb == base_type_unit){
            dsvc.base_type = 0;
        }
        else if(cb == base_type_price){
            dsvc.base_type = 1;
        }
        cb = gp_base_usage.getCurrent();
        if(cb == base_usage_0){
            dsvc.base_usage = 0;
        }
        else if(cb == base_usage_1){
            dsvc.base_usage = 1;
        }
        cb = gp_ceiling_type.getCurrent();
        if(cb == ceiling_type_unit){
            dsvc.ceiling_type = 0;
        }
        else if(cb == ceiling_type_price){
            dsvc.ceiling_type = 1;
        }
        dsvc.ceiling = ceiling.getText();
        dsvc.note = note.getText();
    }

    ///set data to interface
    void setData(DServices dsvc)
    {
        srvc_id.setText(dsvc.srvc_id);
        descr.setText(dsvc.descr);
        var_charge_type.select(dsvc.var_charge_type);
        ///recurrent.setState(dsvc.recurrent); //Checkbox
        //recurrent.select(dsvc.cal_interval);
        if (dsvc.cal_interval < 0) recurrent.select(2);
        else recurrent.select(dsvc.cal_interval);
        price_waived.setState(dsvc.price_waived);
        unit_price.setText(dsvc.unit_price);
        unit_block.setText(dsvc.unit_block);
        if (dsvc.round_up) rnd_choice.select(0);
        else rnd_choice.select(1);
        unit_prorated.setState(dsvc.unit_prorated);
        if (unit_prorated.getState() == true) {
            /* Deleted by Deng Lin 1998-05-22 14:00
            unit_block.disable();
            */
            rnd_choice.disable();
        }
        else {
            /* Deleted by Deng Lin 1998-05-22 14:00
            unit_block.enable();
            */
            rnd_choice.enable();
        }
        base_rate.setText(dsvc.base_rate);
        switch(dsvc.base_type){
            case 0:
                gp_base_type.setCurrent(base_type_unit);
                break;
            case 1:
                gp_base_type.setCurrent(base_type_price);
                break;
        }
        switch(dsvc.base_usage){
            case 0:
                gp_base_usage.setCurrent(base_usage_0);
                wrappingLabel2.setText(base_usage_0.getLabel().trim());
                wrappingLabel2.resize(wrappingLabel1.size().width,wrappingLabel1.size().height);
                break;
            case 1:
                gp_base_usage.setCurrent(base_usage_1);
                wrappingLabel2.setText(base_usage_1.getLabel().trim());
                wrappingLabel2.resize(wrappingLabel3.size().width,wrappingLabel3.size().height);
                break;
        }
        switch(dsvc.ceiling_type){
            case 0:
                gp_ceiling_type.setCurrent(ceiling_type_unit);
                break;
            case 1:
                gp_ceiling_type.setCurrent(ceiling_type_price);
                break;
        }
        ceiling.setText(dsvc.ceiling);
        note.setText(dsvc.note);
    }

	void unitProrated_Action(Event event) {
	    if (unit_prorated.getState() == true) {
            /* Deleted by Deng Lin 1998-05-22 14:00
            unit_block.disable();
            */
            rnd_choice.disable();
        }
        else {
            /* Deleted by Deng Lin 1998-05-22 14:00
            unit_block.enable();
            */
            rnd_choice.enable();
        }
	}

	void baseUsage_Action(Event event)
	{
	    Checkbox cb = gp_base_usage.getCurrent();
	    wrappingLabel2.setText(cb.getLabel().trim());
	    if(cb == base_usage_0){
	        wrappingLabel2.resize(wrappingLabel1.size().width,wrappingLabel1.size().height);
	    }
	    else{
	        wrappingLabel2.resize(wrappingLabel3.size().width,wrappingLabel3.size().height);
	    }
	}

	void Services_KeyPress(Event event) {
		// to do: place event handler code here.
		if(event.target == srvc_id || event.target == descr){
		    Password.charTxtProc(event);
		}
		else if(event.target == unit_price){
		    Password.floatTxtProc(event);
		}
		else if(event.target == unit_block || event.target == base_rate || event.target == ceiling){
		    Password.floatTxtProc(event);
		}
	}

	void cancel_Clicked(Event event) {
		// to do: place event handler code here.
	    ECS.removeserviceConfigurationPanel();
	}

	void ok_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		if(op_mode == SERVICE_DEL){
		    if(ds.delData()){
    		    parent.bRetrieve_Clicked(null);
                new ErrorMessageBox(ECS.ecs,"记录删除成功.").show();

    		}
    		else{
                new ErrorMessageBox(ECS.ecs,"错误: 记录删除失败.").show();
    		}
    		cancel_Clicked(null);
		}
		else{
		    getData(ds);
		    if(ds.putData(bFirst)){
		        parent.addItem(ds.srvc_id,ds.descr);
		        if(bFirst){
		            bFirst = false;
		            srvc_id.setEditable(false);
		        }
                new ErrorMessageBox(ECS.ecs,"成功录入记录.").show();


		    }
		    else{
                new ErrorMessageBox(ECS.ecs,"记录录入失败.").show();

		    }
		}
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	public Services(ServiceSet parent,int mode)
	{
	    ECS.ecs.add(this);
        //Init Data
        op_mode = mode;
        this.parent=parent;
        ds = new DServices();

		//{{INIT_CONTROLS
		setLayout(null);
//		addNotify();
		resize(580,430);
		setFont(new Font("Dialog", Font.BOLD, 12));
		setBackground(new Color(12632256));
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,580,430);
		add(keyPressManagerPanel1);
		wrappingLabel1 = new symantec.itools.awt.WrappingLabel();
		wrappingLabel1.reshape(36,182,75,14);
		keyPressManagerPanel1.add(wrappingLabel1);
		wrappingLabel1.setText("基本收费模式");
		wrappingLabel3 = new symantec.itools.awt.WrappingLabel();
		wrappingLabel3.reshape(36,280,50,15);
		keyPressManagerPanel1.add(wrappingLabel3);
		wrappingLabel3.setText("最高收费");
		srvc_id = new java.awt.TextField(10);
		srvc_id.reshape(108,12,141,20);
		keyPressManagerPanel1.add(srvc_id);
		descr = new java.awt.TextField(30);
		descr.reshape(108,48,336,20);
		keyPressManagerPanel1.add(descr);
		var_charge_type = new java.awt.Choice();
		keyPressManagerPanel1.add(var_charge_type);
		var_charge_type.reshape(108,84,190,21);
		recurrent = new java.awt.Choice();
		recurrent.addItem("一次性");
		recurrent.addItem("定期");
		recurrent.addItem("其它");
		keyPressManagerPanel1.add(recurrent);
		recurrent.reshape(324,84,114,21);
		unit_price = new java.awt.TextField(18);
		unit_price.reshape(108,120,128,20);
		keyPressManagerPanel1.add(unit_price);
		price_waived = new java.awt.Checkbox("费用免除");
		price_waived.reshape(324,120,84,20);
		keyPressManagerPanel1.add(price_waived);
		unit_prorated = new java.awt.Checkbox("单位比例计算");
		unit_prorated.reshape(324,156,108,20);
		keyPressManagerPanel1.add(unit_prorated);
		gp_base_usage = new CheckboxGroup();
		base_usage_1 = new java.awt.Checkbox("  最低收费", gp_base_usage, true);
		base_usage_1.reshape(144,192,135,18);
		keyPressManagerPanel1.add(base_usage_1);
		base_usage_0 = new java.awt.Checkbox("免除最初收费", gp_base_usage, false);
		base_usage_0.reshape(324,192,120,18);
		keyPressManagerPanel1.add(base_usage_0);
		base_rate = new java.awt.TextField();
		base_rate.reshape(168,240,132,20);
		keyPressManagerPanel1.add(base_rate);
		gp_base_type = new CheckboxGroup();
		base_type_price = new java.awt.Checkbox("以价格算", gp_base_type, true);
		base_type_price.reshape(324,230,101,18);
		keyPressManagerPanel1.add(base_type_price);
		base_type_unit = new java.awt.Checkbox("以单位算", gp_base_type, false);
		base_type_unit.reshape(324,250,101,18);
		keyPressManagerPanel1.add(base_type_unit);
		ceiling = new java.awt.TextField();
		ceiling.reshape(168,300,132,20);
		keyPressManagerPanel1.add(ceiling);
		gp_ceiling_type = new CheckboxGroup();
		ceiling_type_price = new java.awt.Checkbox("以价格算", gp_ceiling_type, true);
		ceiling_type_price.reshape(324,290,101,18);
		keyPressManagerPanel1.add(ceiling_type_price);
		ceiling_type_unit = new java.awt.Checkbox("以单位算", gp_ceiling_type, false);
		ceiling_type_unit.reshape(324,310,101,18);
		keyPressManagerPanel1.add(ceiling_type_unit);
		note = new java.awt.TextArea(80,4);
		note.reshape(24,360,427,60);
		keyPressManagerPanel1.add(note);
		ok = new java.awt.Button("确定");
		ok.reshape(480,24,70,24);
		keyPressManagerPanel1.add(ok);
		cancel = new java.awt.Button("返回");
		cancel.reshape(480,72,70,24);
		keyPressManagerPanel1.add(cancel);
		l_srvc_id = new java.awt.Label("服务代码");
		l_srvc_id.reshape(24,12,82,20);
		keyPressManagerPanel1.add(l_srvc_id);
		l_descr = new java.awt.Label("描   述");
		l_descr.reshape(24,48,82,20);
		keyPressManagerPanel1.add(l_descr);
		l_var_charge_type = new java.awt.Label("收费类型");
		l_var_charge_type.reshape(24,84,82,20);
		keyPressManagerPanel1.add(l_var_charge_type);
		l_unit_price = new java.awt.Label("单位价格");
		l_unit_price.reshape(24,120,82,20);
		keyPressManagerPanel1.add(l_unit_price);
		l_unit_block = new java.awt.Label("单位集成");
		l_unit_block.reshape(24,156,82,20);
		keyPressManagerPanel1.add(l_unit_block);
		label4 = new java.awt.Label("备 注");
		label4.reshape(24,336,65,20);
		keyPressManagerPanel1.add(label4);
		l_base_rate = new java.awt.Label("基本量");
		l_base_rate.reshape(96,240,60,20);
		keyPressManagerPanel1.add(l_base_rate);
		l_ceiling = new java.awt.Label("最高量");
		l_ceiling.reshape(96,300,60,20);
		keyPressManagerPanel1.add(l_ceiling);
		wrappingLabel2 = new symantec.itools.awt.WrappingLabel();
		wrappingLabel2.reshape(36,220,50,15);
		keyPressManagerPanel1.add(wrappingLabel2);
		wrappingLabel2.setText("最低收费");
		label3D1 = new symantec.itools.awt.Label3D();
		label3D1.reshape(24,190,425,25);
		keyPressManagerPanel1.add(label3D1);
		label3D1.setText("");
		label3D3 = new symantec.itools.awt.Label3D();
		label3D3.reshape(24,288,425,42);
		keyPressManagerPanel1.add(label3D3);
		label3D3.setText("");
		unit_block = new java.awt.TextField();
		unit_block.reshape(108,156,108,20);
		keyPressManagerPanel1.add(unit_block);
		rnd_choice = new java.awt.Choice();
		rnd_choice.addItem("上取整");
		rnd_choice.addItem("下取整");
		keyPressManagerPanel1.add(rnd_choice);
		rnd_choice.reshape(228,156,76,21);
		label3D7 = new symantec.itools.awt.Label3D();
		label3D7.reshape(468,12,93,403);
		keyPressManagerPanel1.add(label3D7);
		label3D7.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		label3D7.setText("");
		label3D2 = new symantec.itools.awt.Label3D();
		label3D2.reshape(24,228,425,42);
		keyPressManagerPanel1.add(label3D2);
		label3D2.setText("");
		//}}

		for(int i = 0 ; ds.ChargeTypeTxt != null && i < ds.ChargeTypeTxt.length ; i++){
		    var_charge_type.addItem(ds.ChargeTypeTxt[i]);
		}
		if (ds.cal_interval < 0) recurrent.select(2);
		else recurrent.select(ds.cal_interval);
		//recurrent.select(ds.cal_interval);
        ECS.ecs.remove(this);
		//{{INIT_MENUS
		//}}
	}

    public synchronized void show() {
    	super.show();
		var_charge_type.reshape(108,84,190,21);
		recurrent.reshape(323,84,114,21);
		if (rnd_choice.getSelectedIndex()==-1) rnd_choice.select(0);
		rnd_choice.reshape(224,156,76,21);
    }

	public boolean handleEvent(Event event) {
    	if (event.id == Event.WINDOW_DESTROY) {
            hide();         // hide the Frame
            return true;
    	}
		if (event.target == ok && event.id == Event.ACTION_EVENT) {
			ok_Clicked(event);
			return true;
		}
		if (event.target == cancel && event.id == Event.ACTION_EVENT) {
			cancel_Clicked(event);
			return true;
		}
		if (event.id == Event.KEY_PRESS) {
			Services_KeyPress(event);
		}
		if (event.id == Event.ACTION_EVENT && (event.target == base_usage_1 || event.target == base_usage_0)){
            baseUsage_Action(event);
		}
		if (event.target == unit_prorated && event.id == Event.ACTION_EVENT) {
			unitProrated_Action(event);
			return true;
		}
		return super.handleEvent(event);
	}

	//{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	symantec.itools.awt.WrappingLabel wrappingLabel1;
	symantec.itools.awt.WrappingLabel wrappingLabel3;
	java.awt.TextField srvc_id;
	java.awt.TextField descr;
	java.awt.Choice var_charge_type;
	java.awt.Choice recurrent;
	java.awt.TextField unit_price;
	java.awt.Checkbox price_waived;
	java.awt.Checkbox unit_prorated;
	java.awt.Checkbox base_usage_1;
	CheckboxGroup gp_base_usage;
	java.awt.Checkbox base_usage_0;
	java.awt.TextField base_rate;
	java.awt.Checkbox base_type_price;
	CheckboxGroup gp_base_type;
	java.awt.Checkbox base_type_unit;
	java.awt.TextField ceiling;
	java.awt.Checkbox ceiling_type_price;
	CheckboxGroup gp_ceiling_type;
	java.awt.Checkbox ceiling_type_unit;
	java.awt.TextArea note;
	java.awt.Button ok;
	java.awt.Button cancel;
	java.awt.Label l_srvc_id;
	java.awt.Label l_descr;
	java.awt.Label l_var_charge_type;
	java.awt.Label l_unit_price;
	java.awt.Label l_unit_block;
	java.awt.Label label4;
	java.awt.Label l_base_rate;
	java.awt.Label l_ceiling;
	symantec.itools.awt.WrappingLabel wrappingLabel2;
	symantec.itools.awt.Label3D label3D1;
	symantec.itools.awt.Label3D label3D3;
	java.awt.TextField unit_block;
	java.awt.Choice rnd_choice;
	symantec.itools.awt.Label3D label3D7;
	symantec.itools.awt.Label3D label3D2;
	//}}
    ServiceSet parent;
	//{{DECLARE_MENUS
	//}}
}
