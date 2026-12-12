/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;
import java.util.*;
import symantec.itools.awt.*;
import symantec.itools.db.pro.*;
import symjava.sql.*;

public class RegService extends Panel
{
	public static String getIntString(RelationView rv,String field) throws SQLException
	{
	    String str = "N/A";
	    if(!rv.isNull(field)){
	        str = String.valueOf(rv.getInt(field));
	    }

	    return str;
	}

	protected String billing_id;
	protected String start_date;
	protected boolean bUpdate = false; // if update custservice or add new service_plan | service to custservice
	protected boolean bService = false;
	protected int service_row = 0;
	protected ServiceData sd = null;
	///protected RelationView rvPlans = null;
	///protected RelationView rvServices = null;
	///protected RelationView rvCustService = null;

	protected void getData()
	{
	    //sd.discount_type is set in rbDiscountFix_Action(Event event) & rbDiscountPercent_Action(Event event)
        try{
	        sd.discount_rate = (Float.valueOf(discount_rate.getText().trim())).floatValue();
	    }
	    catch(NumberFormatException e){
	        sd.discount_rate = 0;
	    }

	    try{
	        sd.units = Integer.parseInt(units.getText().trim());
	    }
	    catch(NumberFormatException e){
	        sd.units = 1;
	    }
	}

	protected void setData()
	{
	    //sd.discount_type is set in rbDiscountFix_Action(Event event) & rbDiscountPercent_Action(Event event)
	    if(sd.discount_type == ServiceData.DISCOUNT_TYPE_FIX){
	        gp_discount.setCurrent(rb_discount_fix);
	    }
	    else{
	        gp_discount.setCurrent(rb_discount_percent);
	    }
	    units.setText(String.valueOf(sd.units));
	    discount_rate.setText(String.valueOf(sd.discount_rate));
	}

	protected void clearServiceInfo()
	{
	    //mlt_service_info.clear();
	    String[] strTmp = new String[1];
	    strTmp[0] = "";
	    mlt_cust_service.setListItems(strTmp);
	    service_row = 0;
	}

	protected void addServiceInfo(String service,String descr,String snum)
	{
	    service = service.trim();
	    descr = descr.trim();
	    if(snum != null){ // service info
	        service = "  "+service;
	        descr = "  "+descr;
	    }
	    else snum = "";
	    mlt_cust_service.addTextCell(service_row,0,service);
	    mlt_cust_service.addTextCell(service_row,1,descr);
	    mlt_cust_service.addTextCell(service_row,2,snum);
	    service_row++;
	}

	protected void queryServices()
	{
	    lt_service.clear();
	    htservice.clear();
	    RelationView rv = null;
	    try{
	        String sql;
	        ///if(rvServices == null){
	        ///    sql = "SELECT srvc_id FROM informix.tblservices ";
	        ///    rvServices = FUMs.request(sql);
	        ///}
	        ///rv = rvServices;
	        sql = "SELECT srvc_id,descr FROM informix.tblservices ";
	        rv = FUMs.request(sql);
	        if(rv != null && rv.first()){
	            String ds;
	            do{
	                lt_service.addItem(rv.getString("srvc_id").trim());
	                ds=rv.getString("descr");
	                if(ds==null){
	                    ds="";
	                }
	                htservice.put(rv.getString("srvc_id").trim(),ds);

	            }while(rv.next());
	            try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
	            sql="SELECT srvc_id FROM informix.tblCustService WHERE billing_id LIKE \""+billing_id+"\"";
	            rv=FUMs.request(sql);
	            if(rv!=null&&rv.first()){
	                int num=0;
	                String id=null;
	                do{
    	                id=rv.getString("srvc_id").trim();
    	                num=lt_service.countItems();
    	                for(int i=0;i<num;i++){
    	                    if(id.equals(lt_service.getItem(i).trim())){
    	                        lt_service.delItem(i);
    	                        break;
	                        }
	                    }
	                }while(rv.next());
	            }

	        }
	        try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
	    }
	    catch(SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	}

	protected void queryPlans()
	{
	    lt_service.clear();
	    htservice.clear();
	    RelationView rv = null;
	    try{
	        String sql;
	        ///if(rvPlans == null){
	        ///    sql = "SELECT plan_id FROM informix.tblserviceplan ";
	        ///    rvPlans = FUMs.request(sql);
	        ///}
	        ///rv = rvPlans;
            sql = "SELECT plan_id,plan_descr FROM informix.tblserviceplan ";
            rv = FUMs.request(sql);
	        if(rv != null && rv.first()){
	            String ds;
	            do{
	                lt_service.addItem(rv.getString("plan_id").trim());
	                ds=rv.getString("plan_descr");
	                if(ds==null){
	                    ds="";
	                }
	                htservice.put(rv.getString("plan_id").trim(),ds);
	            }while(rv.next());
	            try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
	        }
	    }
	    catch(SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	}

	protected void queryCustService()
	{
	    clearServiceInfo();

	    RelationView rv = null;
	    try{
	        String sql;
	        ///if(rvCustService == null){
	        ///    sql = "SELECT sp.plan_id plan_id,sp.plan_descr plan_descr,s.srvc_id srvc_id,s.descr descr,cs.units unit ";
	        ///    sql += "FROM informix.tblcustservice cs,informix.tblcustplan cp,informix.tblservices s,informix.tblserviceplan sp ";
	        ///    sql += "WHERE cs.billing_id = '" + billing_id + "' AND cs.custplan_id = cp.custplan_id AND sp.plan_id = cp.plan_id AND s.srvc_id = cs.srvc_id ";
	        ///    sql += "ORDER BY 1 ";
	        ///    rvCustService = FUMs.request(sql);
	        ///}
	        ///rv = rvCustService;
	        sql = "SELECT sp.plan_id plan_id,sp.plan_descr plan_descr,s.srvc_id srvc_id,s.descr descr,cs.units unit ";
	        sql += "FROM informix.tblcustservice cs,informix.tblcustplan cp,informix.tblservices s,informix.tblserviceplan sp ";
	        sql += "WHERE cs.billing_id = '" + billing_id + "' AND cs.custplan_id = cp.custplan_id AND sp.plan_id = cp.plan_id AND s.srvc_id = cs.srvc_id ";
	        sql += "ORDER BY 1 ";
	        rv = FUMs.request(sql);
	        if(rv != null && rv.first()){
	            String plan_id,pid;
	            plan_id = FUMs.getString(rv,"plan_id");
	            addServiceInfo(plan_id,FUMs.getString(rv,"plan_descr"),null);
                addServiceInfo(FUMs.getString(rv,"srvc_id"),FUMs.getString(rv,"descr"),getIntString(rv,"unit"));

	            while(rv.next()){
	                pid = FUMs.getString(rv,"plan_id");
	                if(!pid.equals(plan_id)){
	                    addServiceInfo("","",null); /// add a blank line in MultiList
	                    plan_id = pid;
	                    addServiceInfo(plan_id,FUMs.getString(rv,"plan_descr"),null);
	                }
	                addServiceInfo(FUMs.getString(rv,"srvc_id"),FUMs.getString(rv,"descr"),getIntString(rv,"unit"));
	            }
	        }
	        try {if(rv != null) rv.closeMultiView();} catch (SQLException e) {}

	        mlt_cust_service.setSelectedRow(0);
	    }
	    catch(SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	}

	protected void queryBilling()
	{
        try{
            String sql;

            /*
            sql = "SELECT DISTINCT account_b FROM informix.tblcusthier ";
            sql += "WHERE relationship = 'b' ";
            RelationView rv = FUMs.request(sql);
            if(rv != null && rv.first()){
                lt_billing.addItem(FUMs.getString(rv,"account_b"));
                while(rv.next()){
                    lt_billing.addItem(FUMs.getString(rv,"account_b"));
                }
            }
            if(rv != null) rv.closeMultiView();
            */
            sql = "SELECT * FROM informix.tblAccBillingInfo WHERE billing_id like \""+billing_id+"\"";
            RelationView rv = FUMs.request(sql);
            if (rv != null && rv.first()){
            }
            else{
                sql = "INSERT INTO informix.tblAccBillingInfo (billing_id,method) ";
                sql += "VALUES ('" + billing_id + "',0) ";
                Request rq = FUMs.request();
                rq.setSQL(sql);
        		rq.setOptimisticConcurrency("All");
                rq.executeRequest();
            }
            try {if (rv != null) rv.closeMultiView();} catch (SQLException e) {}
        }
        catch(SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
            return;
        }
	}

	protected String getPlanID(int row)
	{
	    String id = mlt_cust_service.getCellText(row,0);
	    if(id != null){
	        if(!id.trim().equals("")){
	            if(id.startsWith(" ")){ // service_id
	                int i;
                    for(i = row ; i >= 0 ; i--){
                        id = mlt_cust_service.getCellText(i,0);
                        if(!id.startsWith(" ")){ // plan_id that this service_id belong to
                            break;
                        }
                    }

                    id = id.trim();
                    if(i < 0 || id.equals("")) id = null;
                }
                else id = id.trim();
            }
            else id = null; // blank line
	    }

	    return id;
	}

	protected String getServiceID(int row)
	{
	    String id = mlt_cust_service.getCellText(row,0);
	    if(id != null){
	        if(!id.trim().equals("")){
	            if(!id.startsWith(" ")){ // plan_id
	                id = null;
	            }
                else id = id.trim(); // service_id
	        }
	        else id = null; // blank line
	    }

	    return id;
	}

	protected void initCustService()
	{
        mlt_cust_service.setColumns(3);
        mlt_cust_service.setHeading("服务计划",0,80);
        mlt_cust_service.setColumnAlignment(0,MultiList.LEFT);
        mlt_cust_service.setHeading("                                描    述",1,320);
        mlt_cust_service.setColumnAlignment(1,MultiList.LEFT);
        mlt_cust_service.setHeading("数    量",2,430);
        mlt_cust_service.setColumnAlignment(2,MultiList.LEFT);

        Font f = new Font("Dialog",Font.PLAIN,12);
        mlt_cust_service.setHeadingFont(f);

        lt_service.reshape(103,161,95,110);

        queryBilling();

        queryCustService();
		if(gp_service.getCurrent() == rb_plan){
		    bService = false;
		    queryPlans();
		    units.setEditable(false);
		}
		else{
		    bService = true;
		    queryServices();
		    units.setEditable(true);
		}
	}

	protected void deselectAll(xMultiList mlt)
	{
	    if(mlt.getSelectedRow() >= 0){
	        ///String[] lst = mlt.getListItems();
	        ///mlt.setListItems(lst);
	        ///mlt.repaint();
	    }
	}

	void bDel_Clicked(Event event)
	{
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

	    bUpdate = true;
	    int row = mlt_cust_service.getSelectedRow();
	    if(row >= 0){
	        String id = getPlanID(row);
	        String service = getServiceID(row);

	        if(id != null){ // id == null if blank line
	            sd.deleteService(id,service);
	            queryCustService();
	            if(rb_service.getState()){
	                queryServices();
	            }
	        }
	    }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

	}

	void bApply_Clicked(Event event)
	{
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

	    if(bUpdate){ // update selected item of cust_service
	        int row = mlt_cust_service.getSelectedRow();
	        if(row >= 0){
	            getData();

	            String id = getPlanID(row);
	            String service = getServiceID(row);

	            if(id != null){ // id == null if blank line
	                sd.updateService(id,service,start_date);
	                queryCustService();
	            }
	        }
	    }
	    else{ // add new plan or service to cust_service
	        String id = lt_service.getSelectedItem();
	        if(id != null && !id.trim().equals("")){
	            getData();

                boolean bSuc = false;
                if(gp_service.getCurrent() == rb_plan){ // add plan
                    bSuc = sd.insertPlan(id, start_date);
                }
                else{ // add service
                    bSuc = sd.insertService(id, start_date);
                    if(bSuc){
                        queryServices();                    }
                }

                if(bSuc) queryCustService();
            }
	    }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

	}

	void mltCustService_MouseDown(Event event)
	{
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		mltCustService_Action(null);
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

	}

	void mltCustService_KeyPress(Event event)
	{
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		mltCustService_Action(null);
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

	}

	void mltCustService_Action(Event event)
	{
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

	    bUpdate = true;
	    units.setEditable(true);
	    lt_service.deselect(lt_service.getSelectedIndex());

        int row = mlt_cust_service.getSelectedRow();
	    if(row >= 0){
	        String plan = getPlanID(row);
	        String service = getServiceID(row);

	        if(plan != null){ // plan == null if blank line
	            if(service == null){ // if select the plan then get its first service
	                service = getServiceID(row+1);
	            }

	            if(service != null){
	                sd.queryData(plan,service);
	                setData();
	            }
	        }
	    }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

	}

	void rbService_GotFocus(Event event)
	{
        bUpdate = false;
        deselectAll(mlt_cust_service);
	}

	void rbPlan_GotFocus(Event event)
	{
	    bUpdate = false;
	    deselectAll(mlt_cust_service);
	}

	void rbService_Action(Event event)
	{
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

	    bUpdate = false;
	    deselectAll(mlt_cust_service);
	    if(!bService){
	        queryServices();
	        descr.setText("");
	        discount_rate.setText("");
    	    units.setText("");

	    }
	    bService = true;
	    units.setEditable(true);
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void rbPlan_Action(Event event)
	{
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

	    bUpdate = false;
	    deselectAll(mlt_cust_service);
	    if(bService){
	        queryPlans();
	        descr.setText("");
	        discount_rate.setText("");
    	    units.setText("");

	    }
	    bService = false;
	    units.setEditable(false);
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void ltService_DblClicked(Event event)
	{
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

	    bUpdate = false;
	    deselectAll(mlt_cust_service);
	    bApply_Clicked(null);
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

	}

	void ltService_GotFocus(Event event)
	{
	    bUpdate = false;
	    deselectAll(mlt_cust_service);
	}

	void ltService_ListSelect(Event event)
	{
		bUpdate = false;
		deselectAll(mlt_cust_service);
	    String id = lt_service.getSelectedItem();
	    if(id != null && !id.trim().equals("")){
            descr.setText((String)htservice.get(id.trim()));
            discount_rate.setText("");
            units.setText("");
        }
        units.setEditable(bService);
	}

	void rbDiscountFix_Action(Event event)
	{
	    //units.setEditable(true);
	    //discount_rate.setEditable(false);
	    sd.discount_type = ServiceData.DISCOUNT_TYPE_FIX;
	}

	void rbDiscountPercent_Action(Event event)
	{
	    //units.setEditable(false);
	    //discount_rate.setEditable(true);
	    sd.discount_type = ServiceData.DISCOUNT_TYPE_PERCENT;
	}

	void timer1_TimerEvent(Event event)
	{
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

		if(getParent() != null){
		    timer1.stop();
		    initCustService();
		}
		else{
		}
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);

	}

//    public RegService(Container p,String billing_id)	{
    public RegService(Container p,String billing_id, String start_date)	{
	    p.add(this);
        sd = new ServiceData(billing_id);
        this.billing_id = billing_id;
        this.start_date = start_date;

		//{{INIT_CONTROLS
		setLayout(null);
//		addNotify();
		resize(530,290);
		setBackground(new Color(12632256));
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,564,311);
		add(keyPressManagerPanel1);
		button1 = new java.awt.Button(">>");
		button1.disable();
		button1.reshape(204,168,38,22);
		keyPressManagerPanel1.add(button1);
		descr = new symantec.itools.awt.Label3D();
		descr.reshape(252,168,246,22);
		keyPressManagerPanel1.add(descr);
		descr.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		descr.setText("");
		label1 = new java.awt.Label("折扣额");
		label1.reshape(348,204,62,16);
		keyPressManagerPanel1.add(label1);
		label2 = new java.awt.Label("数量");
		label2.reshape(240,252,47,16);
		keyPressManagerPanel1.add(label2);
		mlt_cust_service = new symantec.itools.awt.xMultiList();
		mlt_cust_service.reshape(12,12,426,135);
		keyPressManagerPanel1.add(mlt_cust_service);
		b_del = new java.awt.Button("删除");
		b_del.reshape(444,12,73,24);
		keyPressManagerPanel1.add(b_del);
		gp_service = new CheckboxGroup();
		rb_plan = new java.awt.Checkbox("服务计划", gp_service, true);
		rb_plan.reshape(24,168,79,16);
		keyPressManagerPanel1.add(rb_plan);
		rb_service = new java.awt.Checkbox("服务项目", gp_service, false);
		rb_service.reshape(24,192,79,16);
		keyPressManagerPanel1.add(rb_service);
		lt_service = new java.awt.List(0,false);
		keyPressManagerPanel1.add(lt_service);
                lt_service.reshape(103,161,95,110);
		lt_service.setBackground(new Color(16777215));
		gp_discount = new CheckboxGroup();
		rb_discount_percent = new java.awt.Checkbox("百分比折扣", gp_discount, true);
		rb_discount_percent.reshape(252,204,93,16);
		keyPressManagerPanel1.add(rb_discount_percent);
		rb_discount_fix = new java.awt.Checkbox("定 额 折 扣", gp_discount, false);
		rb_discount_fix.reshape(252,216,93,16);
		keyPressManagerPanel1.add(rb_discount_fix);
		discount_rate = new java.awt.TextField(6);
		discount_rate.reshape(420,192,83,22);
		keyPressManagerPanel1.add(discount_rate);
		units = new java.awt.TextField(6);
		units.reshape(300,252,83,22);
		keyPressManagerPanel1.add(units);
		b_apply = new java.awt.Button("使用");
		b_apply.reshape(420,240,73,24);
		keyPressManagerPanel1.add(b_apply);
		rect1 = new symantec.itools.awt.shape.Rect();
		rect1.reshape(12,156,507,133);
		keyPressManagerPanel1.add(rect1);
		rect1.setBevelStyle(symantec.itools.awt.shape.Rect.BEVEL_LOWERED);
		//}}
        htservice=new Hashtable(10);
		//{{INIT_MENUS
		//}}
		    //initCustService();
		initCustService();

		//timer1 = new symantec.itools.util.Timer(this,30000,true);
		//timer1.start();
		p.remove(this);
	}

    public synchronized void show()
    {
    	super.show();
    	lt_service.reshape(103,161,95,110);
    }

	public boolean handleEvent(Event event)
	{
    	if (event.id == Event.WINDOW_DESTROY) {
            hide();         // hide the Frame
            return true;
    	}
		if (event.target == mlt_cust_service && event.id == Event.ACTION_EVENT) {
			mltCustService_Action(event);
			return true;
		}
		if (event.target == rb_discount_percent && event.id == Event.ACTION_EVENT) {
			rbDiscountPercent_Action(event);
			return true;
		}
		if (event.target == rb_discount_fix && event.id == Event.ACTION_EVENT) {
			rbDiscountFix_Action(event);
			return true;
		}
		if (event.target == lt_service && event.id == Event.GOT_FOCUS) {
			ltService_GotFocus(event);
			return true;
		}
		if (event.target == lt_service && event.id == Event.ACTION_EVENT) {
			ltService_DblClicked(event);
			return true;
		}
		if (event.target == rb_plan && event.id == Event.ACTION_EVENT) {
			rbPlan_Action(event);
			return true;
		}
		if (event.target == rb_service && event.id == Event.ACTION_EVENT) {
			rbService_Action(event);
			return true;
		}
		if (event.target == rb_plan && event.id == Event.GOT_FOCUS) {
			rbPlan_GotFocus(event);
			return true;
		}
		if (event.target == rb_service && event.id == Event.GOT_FOCUS) {
			rbService_GotFocus(event);
			return true;
		}
		if (event.target == b_apply && event.id == Event.ACTION_EVENT) {
			bApply_Clicked(event);
			return true;
		}
		if (event.target == b_del && event.id == Event.ACTION_EVENT) {
			bDel_Clicked(event);
			return true;
		}
		if ((event.target == discount_rate || event.target == units) && event.id == Event.KEY_PRESS) {
		    Password.floatTxtProc(event);
		}
		if (event.target == mlt_cust_service && event.id == Event.MOUSE_DOWN) {
			mltCustService_MouseDown(event);
			return true;
		}
		if (event.target == mlt_cust_service && event.id == Event.KEY_PRESS) {
			mltCustService_KeyPress(event);
			return true;
		}
		if (event.target == timer1 && event.id == Event.ACTION_EVENT) {
			timer1_TimerEvent(event);
			return true;
		}
		if (event.target == lt_service && event.id == Event.LIST_SELECT) {
			ltService_ListSelect(event);
			return true;
		}
		return super.handleEvent(event);
	}

	//{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.Button button1;
	symantec.itools.awt.Label3D descr;
	java.awt.Label label1;
	java.awt.Label label2;
	symantec.itools.awt.xMultiList mlt_cust_service;
	java.awt.Button b_del;
	java.awt.Checkbox rb_plan;
	CheckboxGroup gp_service;
	java.awt.Checkbox rb_service;
	java.awt.List lt_service;
	java.awt.Checkbox rb_discount_percent;
	CheckboxGroup gp_discount;
	java.awt.Checkbox rb_discount_fix;
	java.awt.TextField discount_rate;
	java.awt.TextField units;
	java.awt.Button b_apply;
	symantec.itools.awt.shape.Rect rect1;
	//}}
    symantec.itools.util.Timer timer1;
    Hashtable htservice;
	//{{DECLARE_MENUS
	//}}
}

class ServiceData
{
 	final static int DISCOUNT_TYPE_FIX = 0;
	final static int DISCOUNT_TYPE_PERCENT = 1;
	final static String PLAN_ID_MSC = "MSC0000000";

    String billing_id;
    int units;
    int discount_type;
    float discount_rate;
    ///RelationView rvQuery = null;

    ServiceData(String billing_id)
    {
        this.billing_id = billing_id; // billing_id must not be "" or null
        //units = 0;
        units = 1;
        discount_type = DISCOUNT_TYPE_PERCENT;
        discount_rate = 0;
    }

    boolean insertService(String service, String start_date)
    {

        /// belong to PLAN--MSC0000000
        try{
            RelationView rv = null;
            int custplan_id;
            int charge_type;
            String sql;

            sql = "SELECT srvc_id,var_charge_type FROM informix.tblservices ";
            sql += "WHERE srvc_id = '" + service + "' ";
            rv = FUMs.request(sql);
            if(rv != null && rv.first()){
                charge_type = rv.getInt("var_charge_type");
                try {if(rv != null) rv.closeMultiView();} catch (SQLException e) {}
            }
            else return false;

            sql = "SELECT * FROM informix.tblcustplan ";
            sql += "WHERE billing_id = '" + billing_id + "' AND plan_id = '" + PLAN_ID_MSC + "' ";
            rv = FUMs.request(sql);
            if(rv != null){
                if(rv.first()){
                    custplan_id = rv.getInt("custplan_id");
                }
                else{ // insert a new custplan(PLAN_ID_MSC must in tblServicePlan)
                    rv.getNewRecord();
                    int loc = rv.getCurrentRecordNumber();
                    rv.setString("billing_id",billing_id);
                    rv.setString("plan_id",PLAN_ID_MSC);
                    rv.saveMultiView();
                    rv.goTo(loc);
                    custplan_id = rv.getInt("custplan_id");
                }
                try {rv.closeMultiView();} catch (SQLException e) {}
            }
            else return false;

            Request rq = FUMs.request();
            sql = "INSERT INTO informix.tblCustService ";
            sql += "(billing_id,custplan_id,srvc_id,charge_type,units,discount_rate,discount_type) ";
            sql += "VALUES('" + billing_id + "'," + custplan_id + ",'" + service + "'," + charge_type + "," + units + "," + discount_rate + "," + discount_type +") ";
            rq.setSQL(sql);
        	rq.setOptimisticConcurrency("All");
            rq.executeRequest();

            rv = FUMs.request("SELECT custsvc_id FROM tblCustService WHERE billing_id='"+billing_id+"' AND custplan_id='"+custplan_id+"' AND srvc_id='"+service+"'");
            if (rv != null && rv.first()) {
                int cs_id = rv.getInt("custsvc_id");
                String svcday = FUMs.getSystemDate();
                if (FUMs.parseDate(start_date).after(FUMs.parseDate(svcday))) svcday = start_date;
                for (int i=0; i<units; i++) {
                    rq.setSQL("INSERT INTO informix.tblCustSvcUnit (custsvc_id, start_date) values ('" + cs_id + "', '" + svcday + "')");
                	rq.setOptimisticConcurrency("All");
                    rq.executeRequest();
                }
            }
            try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
        }
        catch(SQLException e){
            new ErrorMessageBox("错误: " + e.getMessage()).show();
            return false;
        }

        return true;
    }

    boolean insertPlan(String plan, String start_date)
    {
        boolean result = true;

        try{
            RelationView rv = null;
            int custplan_id;
            String sql;

            sql = "SELECT * ";
            sql += "FROM informix.tblcustplan ";
            sql += "WHERE plan_id = '" + plan + "' AND billing_id = '" + billing_id + "' ";
            rv = FUMs.request(sql);

            if(rv != null && rv.first()){
                try {if (rv != null) rv.closeMultiView();} catch (SQLException e) {}
                result = false;
            }
            else if(rv != null){
                rv.getNewRecord();
                int loc = rv.getCurrentRecordNumber();
                rv.setString("billing_id",billing_id);
                rv.setString("plan_id",plan);
                rv.saveMultiView();
                rv.goTo(loc);
                custplan_id = rv.getInt("custplan_id");
                try {rv.closeMultiView();} catch (SQLException e) {}

// Cannot use the following SQL due to a harmless error leading to a meaningless exception!
                Request rq = FUMs.request();
                sql = "INSERT INTO informix.tblCustService ";
                sql += "(billing_id,custplan_id,srvc_id,charge_type,units,discount_rate,discount_type) ";
                sql += "SELECT '" + billing_id + "'," + custplan_id + ",spc.srvc_id,s.var_charge_type,spc.units," + discount_rate + "," + discount_type + " ";
                sql += "FROM informix.tblserviceplancomp spc,informix.tblservices s ";
                sql += "WHERE spc.plan_id = '" + plan + "' AND spc.srvc_id = s.srvc_id ";
                rq.setSQL(sql);
            	rq.setOptimisticConcurrency("All");
                rq.executeRequest();

/*                sql = "SELECT spc.srvc_id,s.var_charge_type,spc.units ";
                sql += "FROM informix.tblserviceplancomp spc, informix.tblservices s ";
                sql += "WHERE spc.plan_id = '" + plan + "' AND spc.srvc_id = s.srvc_id";                
                rv = FUMs.request(sql);
                int 
                if (rv != null && rv.first()) {
                    do {
                        String srvc_id = rv.getString("srvc_id");
                        int var_chg_type = rv.getInt("var_charge_type");
                        int s_units= rv.getInt("units");
                        sql = "INSERT INTO informix.tblCustService ";
                        sql += "(billing_id,custplan_id,srvc_id,charge_type,units,discount_rate,discount_type) ";
                        sql += "VALUES ('" + billing_id + "', " + custplan_id + ", '" + srvc_id + "', " + var_chg_type + ", ";
                        if (s_units == null) s_units = 1;
                        sql +=  s_units + ", " + discount_rate + "," + discount_type + " ";
                    } while (rv.next());
                }
*/                
                rv = FUMs.request("SELECT custsvc_id, srvc_id, units from informix.tblcustservice WHERE billing_id = '" + billing_id + "' and custplan_id = " + custplan_id);
                rq = FUMs.request();
                if (rv != null && rv.first()) {
                    do {
                        int cs_id = rv.getInt("custsvc_id");
                        int units;
                        if (!rv.isNull("units")) units = rv.getInt("units");
                        else units = 1;
                        String svcday = FUMs.getSystemDate();
                        if (FUMs.parseDate(start_date).after(FUMs.parseDate(svcday))) svcday = start_date;
                        for (int i=0; i<units; i++) {
                            rq.setSQL("INSERT INTO informix.tblCustSvcUnit (custsvc_id, start_date) values ('" + cs_id + "', '" + svcday + "')");
                        	rq.setOptimisticConcurrency("All");
                            rq.executeRequest();
                        }
                    } while (rv.next());
                }
                try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
            }
        }
        catch(SQLException e){
            new ErrorMessageBox("错误: " + e.getMessage()).show();
            result = false;
        }

        return result;
    }

    void updateService(String plan,String service, String start_date)
    {
        if(service == null){
            service = "%";
        }

        try{
            int custplan_id;
            String sql;

            sql = "SELECT custplan_id FROM informix.tblcustplan ";
            sql += "WHERE billing_id = '" + billing_id + "' AND plan_id = '" + plan + "' ";
            RelationView rv = FUMs.request(sql);
            if(rv != null && rv.first()){
                custplan_id = rv.getInt("custplan_id");
                try {rv.closeMultiView();} catch (SQLException e) {}
            }
            else{
                try {if(rv != null) rv.closeMultiView();} catch (SQLException e) {}
                return;
            }

            sql = "UPDATE informix.tblCustService ";
            /* Deleted by Deng Lin 1998-05-26 14:00
            sql += "SET discount_type = " + discount_type + ",discount_rate = " + discount_rate + " ";
            */
            //( Added by Deng Lin 1998-05-26 14:00
            sql += "SET units = " + units + ",discount_type = " + discount_type + ",discount_rate = " + discount_rate + " ";
            //)

            sql += "WHERE billing_id='" + billing_id + "'AND custplan_id = '" + custplan_id + "' AND srvc_id LIKE '" + service + "' ";
            Request rq = FUMs.request();
            rq.setSQL(sql);
        	rq.setOptimisticConcurrency("All");
            rq.executeRequest();
            
            if (service != "%") {
                sql = "SELECT COUNT(*) as count FROM informix.tblCustService cs, informix.tblCustSvcUnit csu ";
                sql += "where billing_id = '" + billing_id + "' and srvc_id = '" + service + "' and cs.custsvc_id=csu.custsvc_id";
                rv = FUMs.request(sql);
                if (rv!=null && rv.first()) {
                    int count = rv.getInt("count");
                    try {rv.closeMultiView();} catch (SQLException e) {}
                    if (count > units) {
                        sql = "SELECT * FROM informix.tblCustService cs, informix.tblCustSvcUnit csu ";
                        sql += "WHERE billing_id = '" + billing_id +"' and srvc_id = '" + service + "' and cs.custsvc_id=csu.custsvc_id ";
                        sql += "order by start_date";
                        rv = FUMs.request(sql);
                        if (rv != null && rv.first()) {     //Don't need so many!
                            for (int i=0; i<(count-units); i++) {
                                int su_id=rv.getInt("svcunit_id");
                                rq.setSQL("Delete from tblCustSvcUnit where svcunit_id='" + su_id + "'");
                            	rq.setOptimisticConcurrency("All");
                                rq.executeRequest();
                                if (!rv.next()) break;
                            }
                        }
                        else {
                            new ErrorMessageBox("错误: 找不到服务项目资料.").show();
                        }
                        try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
                    }
                    else if (count < units) {
                        sql = "SELECT custsvc_id FROM tblCustService WHERE billing_id='" + billing_id + "' and srvc_id='" + service + "'";
                        rv = FUMs.request(sql);
                        if (rv != null && rv.first()) {
                            int cs_id = rv.getInt("custsvc_id");
                            String svcday = FUMs.getSystemDate();
                            if (FUMs.parseDate(start_date).after(FUMs.parseDate(svcday))) svcday = start_date;
                            /* Deleted by Deng Lin 1998-05-26 14:00
                            for (int i=0; i<(count-units); i++) {
                            */
                            //( Added by Deng Lin 1998-05-26 14:00
                            for (int i=0; i<(units-count); i++) {
                            //)
                                rq.setSQL("INSERT INTO informix.tblCustSvcUnit (custsvc_id, start_date) values ('" + cs_id + "', '" + svcday + "')");
                            	rq.setOptimisticConcurrency("All");
                                rq.executeRequest();
                            }
                        }
                        try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
                    }
                }
            }
        }
        catch(SQLException e){
            new ErrorMessageBox("错误: " + e.getMessage()).show();
        }
    }

    void deleteService(String plan,String service) {
        if(service == null){
            service = "%";
        }
        try{
            int custplan_id;
            String sql;

            sql = "SELECT custplan_id FROM informix.tblcustplan ";
            sql += "WHERE billing_id = '" + billing_id + "' AND plan_id = '" + plan + "' ";
            RelationView rv = FUMs.request(sql);
            if (rv != null && rv.first()){
                custplan_id = rv.getInt("custplan_id");
            }
            else{
                try {if (rv != null) rv.closeMultiView();} catch (SQLException e) {}
                return;
            }

//            sql = "DELETE FROM informix.tblCustService ";
//            sql += "WHERE custplan_id = '" + custplan_id + "' AND srvc_id LIKE '" + service + "' ";
//            Request rq = FUMs.request();
//            rq.setSQL(sql);
//            rq.executeRequest();

//            if(service.equals("%")){
//                sql = "DELETE FROM informix.tblCustPlan ";
//                sql += "WHERE billing_id = '" + billing_id + "' AND plan_id = '" + plan + "' ";
//                rq.setSQL(sql);
//                rq.executeRequest();
//            }

            if (!service.equals("%")) {     // Is a single service
                sql = "SELECT custsvc_id from informix.tblCustService WHERE billing_id='" + billing_id + "' AND srvc_id='" + service + "'";
                rv = FUMs.request(sql);
                if (rv != null && rv.first()) { //Got the custservice record id!
                    int cs_id = rv.getInt("custsvc_id");
                    rv.closeMultiView();
                    Request tmp_rq = FUMs.request();
                    tmp_rq.setSQL("DELETE FROM informix.tblCustSvcUnit WHERE custsvc_id='" + cs_id + "'");
                	tmp_rq.setOptimisticConcurrency("All");
                    tmp_rq.executeRequest();
                    tmp_rq.setSQL("DELETE FROM informix.tblCustService WHERE billing_id = '" + billing_id + "' AND custplan_id = '" + custplan_id + "' AND srvc_id = '" + service + "'");
                    tmp_rq.setOptimisticConcurrency("All");
                    tmp_rq.executeRequest();
                }
                else {
                    try {rv.closeMultiView();} catch (SQLException e) {}
                    new ErrorMessageBox("错误: 删除时找不到服务项目" + service).show();
                }
            }
            else {  // Delete plan
                sql = "SELECT custsvc_id from informix.tblCustService WHERE billing_id='" + billing_id + "' AND custplan_id='" + custplan_id + "'";
                rv = FUMs.request(sql);
                if (rv != null && rv.first()) {
                    do {
                        int cs_id = rv.getInt("custsvc_id");
                        Request tmp_rq = FUMs.request();
                        tmp_rq.setSQL("DELETE FROM informix.tblCustSvcUnit WHERE custsvc_id='" + cs_id + "'");
                    	tmp_rq.setOptimisticConcurrency("All");
                        tmp_rq.executeRequest();
                    } while (rv.next());
                    Request tmp_rq = FUMs.request();
                    tmp_rq.setSQL("DELETE FROM informix.tblCustService WHERE billing_id = '" + billing_id + "' AND custplan_id = '" + custplan_id + "'");
                    tmp_rq.setOptimisticConcurrency("All");
                    tmp_rq.executeRequest();
                    tmp_rq.setSQL("DELETE FROM informix.tblCustPlan WHERE billing_id = '" + billing_id + "' AND plan_id = '" + plan + "'");
                    tmp_rq.setOptimisticConcurrency("All");
                    tmp_rq.executeRequest();
                }
                else {
                    new ErrorMessageBox("错误: 删除时找不到用户计划资料." + plan).show();
                }
                try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
            }
        }
        catch(SQLException e){
            new ErrorMessageBox("错误: " + e.getMessage()).show();
        }
    }

	void queryData(String plan,String service)
	{
	    RelationView rv = null;
	    try{
	        String sql;
	        ///if(rvQuery == null){
	        ///    sql = "SELECT units,discount_type,discount_rate ";
	        ///    sql += "FROM informix.tblcustservice cs,informix.tblcustplan cp ";
	        ///    sql += "WHERE cp.billing_id = '" + billing_id + "' AND cp.plan_id = '" + plan + "' AND cp.custplan_id = cs.custplan_id AND cs.srvc_id = '" + service + "' ";
	        ///    rvQuery = FUMs.request(sql);
	        ///}
	        ///rv = rvQuery;
	        sql = "SELECT units,discount_type,discount_rate ";
	        sql += "FROM informix.tblcustservice cs,informix.tblcustplan cp ";
	        sql += "WHERE cp.billing_id = '" + billing_id + "' AND cp.plan_id = '" + plan + "' AND cp.custplan_id = cs.custplan_id AND cs.srvc_id = '" + service + "' ";
	        rv = FUMs.request(sql);
	        if(rv != null && rv.first()){
	            if (!rv.isNull("units")) units = rv.getInt("units");
	            else units = 1;
		        discount_type = rv.getInt("discount_type");
	            discount_rate = rv.getFloat("discount_rate");
	        }
	        try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
	    }
	    catch(SQLException e){
            new ErrorMessageBox("错误: " + e.getMessage()).show();
	    }
	}
}
