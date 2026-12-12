/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;
import java.io.*;
import symantec.itools.awt.*;
import symantec.itools.db.pro.*;
import symjava.sql.*;

import FUMs; // Frequently used methods

public class ServiceList extends Panel
{
	protected int account_row = 0;
	protected int service_row = 0;
	public String b_code=null;

	protected void clearCustomerInfo()
	{
        account_name.setText("");
	    address.setText("");
	}

	protected void clearServiceInfo()
	{
	    //mlt_service_info.clear();
	    String[] strTmp = new String[1];
	    strTmp[0] = "";
	    xmlt_service_info.setListItems(strTmp);
	    service_row = 0;
	}

	/*
	protected void addAccountInfo(String code,String name)
	{
	    mlt_account_info.addTextCell(account_row,0,code.trim());
	    mlt_account_info.addTextCell(account_row,1,name.trim());
	    account_row++;
	}
	*/

	protected void addServiceInfo(String service,String descr,int num)
	{
	    service = service.trim();
	    descr = descr.trim();
	    String snum = "";
	    if(num >= 0){ // service info
	        service = "- "+service;
	        descr = "- "+descr;
	        snum = String.valueOf(num);
	    }
	    xmlt_service_info.addTextCell(service_row,0,service);
	    xmlt_service_info.addTextCell(service_row,1,descr);
	    xmlt_service_info.addTextCell(service_row,2,snum);
	    service_row++;
	}

	protected void queryCustomerInfo(String account_code)
	{
	    clearCustomerInfo();

	    RelationView rv = null;
	    try{
	        String sql = "SELECT account_name,com_address ";
	        sql += "FROM informix.tblcustomers ";
	        sql += "WHERE account_code = '"+account_code.trim()+"'";
	        rv = FUMs.request(sql);
	        if(rv != null && rv.first()){
	            account_name.setText(FUMs.getString(rv,"account_name"));
	            address.setText(FUMs.getString(rv,"com_address"));
	        }

	        try {if(rv != null) rv.closeMultiView();} catch (SQLException e) {}
	    }
	    catch(SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	    catch(Exception e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	}

	protected void queryServiceInfo(String billing_id)
	{
	    clearServiceInfo();

	    RelationView rv = null;
	    try{
	        String sql = "SELECT sp.plan_id plan_id,sp.plan_descr plan_descr,s.srvc_id srvc_id,s.descr descr,cs.units unit ";
	        sql += "FROM informix.tblcustservice cs,informix.tblcustplan cp,informix.tblservices s,informix.tblserviceplan sp ";
	        sql += "WHERE cs.billing_id = '"+billing_id+"' AND cs.custplan_id = cp.custplan_id AND sp.plan_id = cp.plan_id AND s.srvc_id = cs.srvc_id ";
	        sql += "ORDER BY 1 ";
	        rv = FUMs.request(sql);

	        if(rv != null && rv.first()){
	            String plan_id,pid;
	            plan_id = FUMs.getString(rv,"plan_id");
	            addServiceInfo(plan_id,FUMs.getString(rv,"plan_descr"),-1);
                addServiceInfo(FUMs.getString(rv,"srvc_id"),FUMs.getString(rv,"descr"),rv.getInt("unit"));

	            while(rv.next()){
	                pid = FUMs.getString(rv,"plan_id");
	                if(!pid.equals(plan_id)){
	                    addServiceInfo("","",-1); /// add a blank line in MultiList
	                    plan_id = pid;
	                    addServiceInfo(plan_id,FUMs.getString(rv,"plan_descr"),-1);
	                }
	                addServiceInfo(FUMs.getString(rv,"srvc_id"),FUMs.getString(rv,"descr"),rv.getInt("unit"));
	            }

	            xmlt_service_info.setSelectedRow(0);
	        }
    	    try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
	    }
	    catch(SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	    catch(Exception e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	}

	protected void multilistSelect(MultiList mlt,int i)
	{
	    mlt.setSelectedRow(i+1);
	    mlt.requestFocus();
	    mlt.keyDown(new Event(mlt,Event.KEY_PRESS,null),Event.UP); // MultiList
	}

	protected void queryBillingAccount(String account_code)
	{
	    //clearAccountInfo();

	    RelationView rv = null;
	    try{
            //String sql = "SELECT account_code,account_name ";
            //sql += "FROM informix.tblcustomers c,informix.tblcusthier h ";
            //sql += "WHERE h.account_a = '" + account_code.trim() + "' AND h.relationship = 'b' AND h.account_b = c.account_code";
		    
		    String sql = "SELECT DISTINCT a.account_code,a.account_name FROM informix.tblcusthier b,informix.tblcustomers a ";
		    if(!account_code.equals("")){
		        sql += "WHERE b.relationship='b' AND (b.account_a = '" + account_code + "' OR b.account_a IN (SELECT account_b FROM informix.tblcusthier ";
		        sql += "WHERE relationship = 'd' AND account_a = '"+account_code + "')) AND b.account_b = a.account_code";
		    }
	        rv = FUMs.request(sql);
	        //( Modified by Deng Lin 1998-07-20 11:00
	        if(rv != null && rv.first()){
	            String code = FUMs.getString(rv,"account_code");
	            queryServiceInfo(code);
	            code = code.substring(0,code.lastIndexOf(FUMs.SUFFIX));

	            /*
	            addAccountInfo(code,FUMs.getString(rv,"account_name"));
	            */

	            while(rv.next()){
	                code = FUMs.getString(rv,"account_code");
	                code = code.substring(0,code.lastIndexOf(FUMs.SUFFIX));
	                //addAccountInfo(code,FUMs.getString(rv,"account_name"));
	            }

                //multilistSelect(mlt_account_info,0); // highlight the first billing account
	        }
	        //)
	        try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
	    }
	    catch(SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	    catch(Exception e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	}

	String righttrim(String str) {
	    int i, slen = str.length();
	    for (i=slen-1; i>=0; i--) {
	        if (str.charAt(i)!=' ') break;
	    }
	    return str.substring(0, i+1);
	}

    void PrintToFile()
    {
        /*
        String blankString = "                               ";
        try {
            PrintStream BillFile=new PrintStream( new FileOutputStream("ServiceList.txt"));
            BillFile.print("------------------------------ 服务清单 ----------------------------\r\n");
            BillFile.print("★ 客户资料\r\n");
            BillFile.print("编号:"+account_code.getText()+"                  名称:"+account_name.getText()+"\r\n");
            BillFile.print("地址:"+address.getText()+"\r\n");
            BillFile.print("城市:"+city.getText()+"       省份:"+province.getText()+"       国家:"+country.getText()+"\r\n\r\n");
            BillFile.print("★ 帐户资料\r\n");
            BillFile.print("编号:"+mlt_account_info.getCellText(mlt_account_info.getSelectedRow(),0)+"      "+"名称:"+mlt_account_info.getCellText(mlt_account_info.getSelectedRow(),1)+"\r\n");
            BillFile.print("--------------------------------------------------------------------\r\n");
            BillFile.print(" 服务计划             描述                               数量\r\n");
            String s1, s2, s3;
            for(int i=0;i<service_row;i++){
                s1 = righttrim(xmlt_service_info.getCellText(i,0));
                s2 = righttrim(xmlt_service_info.getCellText(i,1));
                s3 = xmlt_service_info.getCellText(i,2).trim();
                BillFile.print(s1+blankString.substring(0,16-(s1.length())));
                int s2l = s2.length();
                BillFile.print(s2+blankString.substring(0,35-(s2.length())));
                BillFile.print(blankString.substring(0,10-(s3.length()))+s3+"\r\n");
            }
            BillFile.print("--------------------------------------------------------------------\r\n");
            BillFile.close();
    		Runtime rt=Runtime.getRuntime();
    	    try {rt.exec("ecs_prn.bat ServiceList.txt");}
    	    catch (Exception e) {
    	        new ErrorMessageBox(ECS.ecs, "错误: " + e.getMessage()).show();
    	    }
        }
        catch(java.io.IOException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
	    catch(Exception e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	    */
    }

	void bPrint_Clicked(Event event)
	{
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
	    PrintToFile();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

    void mltAccountInfo_Action(Event event)
    {
		if(account_row > 0){
		    ECS.ecs.setCursor(Frame.WAIT_CURSOR);
            clearServiceInfo();
            //queryServiceInfo(mlt_account_info.getCellText(mlt_account_info.getSelectedRow(),0)+FUMs.SUFFIX);
		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
		}
	}

	void bClear_Clicked(Event event)
	{
        account_code.setText("");
        clearCustomerInfo();
	    //clearAccountInfo();
	    clearServiceInfo();
	}

	void queryOnName(){
	    if(b_code!=null){
	        ECS.ecs.setCursor(Frame.WAIT_CURSOR);
	        System.out.println("b_code: "+b_code);
	        account_code.setText(b_code);
	        queryCustomerInfo(b_code);
	        queryBillingAccount(b_code);
	        b_code=null;
	        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	   }
    }
	void bFind_Clicked(Event event)
	{
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
	    String str = account_code.getText().trim();
	    String name=account_name.getText().trim();
	    if(!str.equals("")){
	        queryCustomerInfo(str);
	        queryBillingAccount(str);
	    }else{
	        if(!name.equals(""))
	        {
	            String sql="select count(*) countnum from tblcustomers where account_name='"+name+"'";
	            int countnum=0;
	            try{
	                RelationView rv=FUMs.request(sql);
	                countnum=rv.getInt("countnum");
	                try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
	            }catch(SQLException e){
	                (new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage())).show();
	            }
	            if(countnum>1)
	                (new AcctName(ECS.ecs,name,this,true)).show();
	            else
	            {
	                if(countnum==1)
	                {
	                    sql="select account_code from tblcustomers where account_name='"+name+"'";
	                    try{
	                        RelationView rv=FUMs.request(sql);
	                        b_code=rv.getString("account_code");
	                        try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
	                    }catch(SQLException e){
	                        new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage());
	                    }
	                    queryOnName();
	                }
	                else
	                    (new ErrorMessageBox(ECS.ecs,"注意: 找到不到客户")).show();
	            }
	        }else{
	            clearCustomerInfo();
	            //clearAccountInfo();
	            clearServiceInfo();
	        }
	    }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	public boolean handleEvent(Event event) {
		if (event.target == b_find && event.id == Event.ACTION_EVENT) {
			bFind_Clicked(event);
			return true;
		}
		if (event.target == b_clear && event.id == Event.ACTION_EVENT) {
			bClear_Clicked(event);
			return true;
		}
		if (event.target == b_print && event.id == Event.ACTION_EVENT) {
			bPrint_Clicked(event);
			return true;
		}

		/* Deleted by Deng Lin 1998-12-14 16:00
		if (event.target == mlt_account_info && (event.id == Event.MOUSE_DOWN || event.id == Event.KEY_PRESS)){
			mltAccountInfo_Action(event);
			return true;
		}
		*/
		
		if ((event.target == account_code||event.target == account_name) && event.id == Event.KEY_PRESS) {
			Password.charTxtProc(event);
			return false;
		}
		return super.handleEvent(event);
	}

	public ServiceList(Container p) { //postEvent
        p.add(this);

		//{{INIT_CONTROLS
		setLayout(null);
		//addNotify();
		resize(565,430);
		setFont(new Font("Dialog", Font.BOLD, 12));
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,580,430);
		keyPressManagerPanel1.setBackground(new Color(12632256));
		add(keyPressManagerPanel1);
		account_name = new java.awt.TextField(60);
		account_name.reshape(192,36,228,20);
		keyPressManagerPanel1.add(account_name);
		b_print = new java.awt.Button("打印");
		b_print.hide();
		b_print.reshape(36,396,85,25);
		keyPressManagerPanel1.add(b_print);
		b_clear = new java.awt.Button("清除");
		b_clear.reshape(132,396,85,25);
		keyPressManagerPanel1.add(b_clear);
		account_code = new java.awt.TextField(10);
		account_code.reshape(84,36,102,20);
		keyPressManagerPanel1.add(account_code);
		b_find = new java.awt.Button("寻找");
		b_find.reshape(432,36,85,22);
		keyPressManagerPanel1.add(b_find);
		address = new symantec.itools.awt.Label3D();
		address.reshape(84,60,417,20);
		keyPressManagerPanel1.add(address);
		address.setAlignStyle(symantec.itools.awt.Label3D.ALIGN_LEFT);
		address.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		address.setText("");
		label4 = new java.awt.Label("帐号");
		label4.reshape(24,36,40,18);
		keyPressManagerPanel1.add(label4);
		label5 = new java.awt.Label("地址");
		label5.reshape(24,60,42,20);
		keyPressManagerPanel1.add(label5);
		xmlt_service_info = new symantec.itools.awt.xMultiList();
		xmlt_service_info.reshape(12,104,540,283);
		xmlt_service_info.setFont(new Font("Dialog", Font.PLAIN, 12));
		keyPressManagerPanel1.add(xmlt_service_info);
		xmlt_service_info.setCellFont(new java.awt.Font("Courier",java.awt.Font.PLAIN,12));
		{
			java.lang.String[] tempString = new java.lang.String[3];
			tempString[0] = new java.lang.String("        服务计划");
			tempString[1] = new java.lang.String("                                          描    述");
			tempString[2] = new java.lang.String("  数    量");
			xmlt_service_info.setHeadings(tempString);
		}
		{
			java.lang.String[] tempString = new java.lang.String[2];
			tempString[0] = new java.lang.String("120");
			tempString[1] = new java.lang.String("340");
			xmlt_service_info.setColumnSizes(tempString);
		}
		label2 = new java.awt.Label("客户资料");
		label2.reshape(24,12,48,22);
		keyPressManagerPanel1.add(label2);
		rect1 = new symantec.itools.awt.shape.Rect();
		rect1.reshape(12,24,539,68);
		keyPressManagerPanel1.add(rect1);
		rect1.setBevelStyle(symantec.itools.awt.shape.Rect.BEVEL_LOWERED);
		//}}

        /*
        Font f = new Font("Dialog",Font.PLAIN,12);

        mlt_service_info.setHeadingFont(f);
        mlt_service_info.setColumns(3);
        mlt_service_info.setHeading("        服务计划",0,120);
        mlt_service_info.setColumnAlignment(0,MultiList.LEFT);
        mlt_service_info.setHeading("                                          描    述",1,460);
        mlt_service_info.setColumnAlignment(1,MultiList.LEFT);
        mlt_service_info.setHeading("  数    量",2,530);
        mlt_service_info.setColumnAlignment(2,MultiList.LEFT);
		mlt_service_info.setCellFont(new Font("Dialog", Font.PLAIN, 12));

        mlt_account_info.setHeadingFont(f);
        mlt_account_info.setColumns(2);
        mlt_account_info.setHeading("  帐户代码",0,80);
        mlt_account_info.setColumnAlignment(0,MultiList.LEFT);
        mlt_account_info.setHeading("                                                     帐户名称",1,550);
        mlt_account_info.setColumnAlignment(1,MultiList.LEFT);
		mlt_account_info.setFont(new Font("Dialog", Font.PLAIN, 12));
        */
		//{{INIT_MENUS
		//}}
	}

    public synchronized void show() {
    	super.show();
    }

	//{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.TextField account_name;
	java.awt.Button b_print;
	java.awt.Button b_clear;
	java.awt.TextField account_code;
	java.awt.Button b_find;
	symantec.itools.awt.Label3D address;
	java.awt.Label label4;
	java.awt.Label label5;
	symantec.itools.awt.xMultiList xmlt_service_info;
	java.awt.Label label2;
	symantec.itools.awt.shape.Rect rect1;
	//}}

	//{{DECLARE_MENUS
	//}}
}
