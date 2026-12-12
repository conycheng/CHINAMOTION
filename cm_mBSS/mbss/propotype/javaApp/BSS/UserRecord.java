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

public class UserRecord extends Panel
{
	void bPrint_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

	    PrintToFile();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}


    void PrintToFile()
    {
        /*
        String blankString="                                                   ";
        try {
            PrintStream BillFile=new PrintStream( new FileOutputStream("UserRecord.txt"));
            BillFile.print("------------------------------ 用户记录 -----------------------------\r\n");
            BillFile.print("网络用户:"+user_id.getText()+"\r\n");
            BillFile.print("★ 客户资料\r\n");
            BillFile.print("编号:"+account_code.getText()+"                  名称:"+account_name.getText()+"\r\n");
            BillFile.print("地址:"+address.getText()+"\r\n");
            BillFile.print("城市:"+city.getText()+"       省份:"+province.getText()+"       国家:"+country.getText()+"\r\n\r\n");

            //( Deleted by Deng Lin 1998-07-21 9:00
            //BillFile.print("帐户:"+billingAccount.getText()+"    名称:"+billingAccountName.getText()+"\r\n");
            //)   
       
            BillFile.print("---------------------------------------------------------------------\r\n");
            BillFile.print("★ 详细记录\r\n");
            if(bAccountUsage)
                BillFile.print("       开始时间               结束时间             使用时间\r\n");
            else
                BillFile.print("   事务                         时间              注释\r\n");
            String s1, s2, s3;   
            for(int i=0;i<info_row;i++){
                s1 = mlt_info.getCellText(i,0);
                s2 = mlt_info.getCellText(i,1);
                s3 = mlt_info.getCellText(i,2);
                BillFile.print(s1+blankString.substring(0,20-(s1.trim().length()))+"     ");
                BillFile.print(s2+blankString.substring(0,20-(s2.trim().length()))+"      ");
                BillFile.print(s3+"     \r\n");
            }
            BillFile.print("---------------------------------------------------------------------\r\n");
            BillFile.close();
		    Runtime rt=Runtime.getRuntime();
    	    try {rt.exec("ecs_prn.bat UserRecord.txt");}
    	    catch (Exception e) {
    	        new ErrorMessageBox(ECS.ecs, "错误: 起动打印服务时发生错误." + e.getMessage()).show();
    	    }
        }
        catch(java.io.IOException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
        */
    }

	protected int info_row = 0;

	protected void clearCustomerInfo()
	{
	    account_code.setText("");
	    account_name.setText("");
	    address.setText("");
	}

	protected void clearInfo()
	{
	    //mlt_info.clear();
	    String[] strTmp = new String[1];
	    strTmp[0] = "";
	    mlt_info.setListItems(strTmp);
	    info_row = 0;
	}

	protected void addFeeInfo(String recDate,String recType,String recQty)
	{
	    mlt_info.addTextCell(info_row,0,recDate.trim());
	    mlt_info.addTextCell(info_row,1,recType.trim());
	    mlt_info.addTextCell(info_row,2,recQty.trim());
	    info_row++;
	}

	protected void setInfoHead()
	{
        mlt_info.setColumns(3);

        String[] heads = new String[3];
        {
            heads[0] = "时间";
            heads[1] = "项目";
            heads[2] = "数量";
            mlt_info.setHeadings(heads);
        }
        /* Deleted by Deng Lin 1999-01-04 10:00
        int width = mlt_info.size().width / (heads[0].length() + heads[1].length() + heads[2].length());
        {
            String[] hd_sizes = new String[2];
            hd_sizes[0] = new String(String.valueOf(width * heads[0].length()));
            hd_sizes[1] = new String(String.valueOf(width * heads[1].length()));
            //hd_sizes[2] = new String(String.valueOf(mlt_info.size().width - width * (heads[0].length() + heads[1].length())));
            mlt_info.setColumnSizes(hd_sizes);
        }
        */
        //( Added by Deng Lin 1999-01-04 10:00
            String[] hd_sizes = new String[3];
            hd_sizes[0] = new String("240");
            hd_sizes[1] = new String("160");
            hd_sizes[2] = new String("125");
            mlt_info.setColumnSizes(hd_sizes);
        //)
	    {
		   	java.lang.String[] tempString = new java.lang.String[3];
			tempString[0] = new java.lang.String("LEFT");
			tempString[1] = new java.lang.String("LEFT");
			tempString[2] = new java.lang.String("RIGHT");
			mlt_info.setColumnAlignments(tempString);
		}
	}

	protected void queryCustomerInfo(String acc_code)
	{
	    clearCustomerInfo();

	    RelationView rv = null;
	    try{
	        String sql = "SELECT account_name,com_address ";
	        sql += "FROM informix.tblcustomers ";
	        sql += "WHERE account_code = '"+acc_code+"'";
	        rv = FUMs.request(sql);
	        if(rv != null && rv.first()){
	            account_code.setText(acc_code);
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

	protected void queryFeeInfo(String code)
	{
	    String billId= code + FUMs.SUFFIX;

	    clearInfo(); //component getFocus

	    RelationView rv = null;
	    try{
	        String sql = "SELECT record_date, record_descr, record_qty ";
	        sql += " FROM informix.tblFee a, informix.tblBillingRecType b ";
	        sql += " WHERE billing_id = '"+billId+"' And a.record_type=b.record_type ";
	        sql += " And processed='f'";
	        sql += "ORDER BY record_date ";
	        rv = FUMs.request(sql);
	        if(rv != null && rv.first()){
                addFeeInfo( FUMs.getString(rv,"record_date"),
                            FUMs.getString(rv,"record_descr"),
                            FUMs.getString(rv,"record_qty") );
                while(rv.next()){
                    addFeeInfo( FUMs.getString(rv,"record_date"),
                                FUMs.getString(rv,"record_descr"),
                                FUMs.getString(rv,"record_qty") );
                }
	        }
	        try {if(rv != null) rv.closeMultiView();} catch (SQLException e) {}
            setInfoHead();
	        mlt_info.setSelectedRow(0);
	    }
	    catch(SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	    catch(Exception e){
	        new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	}

	void rBInfoGroup_Action(Event event)
	{
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

        mlt_info.clear();
        setInfoHead();
        String acc_code = account_code.getText().trim();
        if(!acc_code.equals("")){
            queryFeeInfo(acc_code);
        }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	

	void bLocate_Clicked(Event event)
	{
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

        String acc_code = account_code.getText().trim();
        if(!acc_code.equals("")){
            queryCustomerInfo(acc_code);

            queryFeeInfo(acc_code);
        }
        else{
            clearCustomerInfo();
            clearInfo();
        }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

    void mltInfo_Action(Event event) 
    {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

	    PrintToFile();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void bCancel_Clicked(Event event)
	{
        account_code.setText("");
        clearCustomerInfo();
        clearInfo();
	}

	public boolean handleEvent(Event event)
	{
		if (event.target == b_locate && event.id == Event.ACTION_EVENT) {
			bLocate_Clicked(event);
			return true;
		}
		if (event.target == mlt_info && event.id == Event.ACTION_EVENT) {
			mltInfo_Action(event);
			return true;
		}
		if (event.target == b_print && event.id == Event.ACTION_EVENT) {
			bPrint_Clicked(event);
			return true;
		}
		if (event.target == account_code && event.id == Event.KEY_PRESS) {
			Password.charTxtProc(event);
			return false;
		}
		if (event.target == b_cancel && event.id == Event.ACTION_EVENT) {
			bCancel_Clicked(event);
			return true;
		}
		return super.handleEvent(event);
	}

	public UserRecord(Container p)
	{
        p.add(this);

		//{{INIT_CONTROLS
		setLayout(new CardLayout(0,0));
		//addNotify();
		resize(565,430);
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,565,430);
		keyPressManagerPanel1.setBackground(new Color(12632256));
		add(keyPressManagerPanel1);
		b_locate = new java.awt.Button("寻找");
		b_locate.reshape(456,24,68,20);
		b_locate.setBackground(new Color(12632256));
		keyPressManagerPanel1.add(b_locate);
		label7 = new java.awt.Label("详细记录");
		label7.reshape(12,100,60,20);
		label7.setBackground(new Color(12632256));
		keyPressManagerPanel1.add(label7);
		b_print = new java.awt.Button("打印");
		b_print.hide();
		b_print.reshape(24,396,70,25);
		keyPressManagerPanel1.add(b_print);
		b_cancel = new java.awt.Button("清除");
		b_cancel.reshape(108,396,70,25);
		keyPressManagerPanel1.add(b_cancel);
		mlt_info = new symantec.itools.awt.MultiList();
		mlt_info.reshape(12,124,540,260);
		keyPressManagerPanel1.add(mlt_info);
		mlt_info.setCellFont(new java.awt.Font("Courier",java.awt.Font.PLAIN,12));
		label2 = new java.awt.Label("编号");
		label2.reshape(24,28,42,20);
		keyPressManagerPanel1.add(label2);
		address = new symantec.itools.awt.Label3D();
		address.reshape(80,56,432,20);
		keyPressManagerPanel1.add(address);
		address.setAlignStyle(symantec.itools.awt.Label3D.ALIGN_LEFT);
		address.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		address.setText("");
		label3 = new java.awt.Label("客户资料");
		label3.reshape(24,8,52,17);
		keyPressManagerPanel1.add(label3);
		account_code = new java.awt.TextField(10);
		account_code.reshape(80,24,112,20);
		keyPressManagerPanel1.add(account_code);
		account_name = new java.awt.TextField();
		account_name.reshape(208,24,240,20);
		keyPressManagerPanel1.add(account_name);
		label5 = new java.awt.Label("地址");
		label5.reshape(24,56,42,20);
		keyPressManagerPanel1.add(label5);
		rect1 = new symantec.itools.awt.shape.Rect();
		rect1.reshape(12,16,528,76);
		keyPressManagerPanel1.add(rect1);
		rect1.setBevelStyle(symantec.itools.awt.shape.Rect.BEVEL_LOWERED);
		//}}

        mlt_info.clear();
        setInfoHead();

		//{{INIT_MENUS
		//}}
	}

    public synchronized void show()
    {
    	super.show();
    }

	//{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.Button b_locate;
	java.awt.Label label7;
	java.awt.Button b_print;
	java.awt.Button b_cancel;
	symantec.itools.awt.MultiList mlt_info;
	java.awt.Label label2;
	symantec.itools.awt.Label3D address;
	java.awt.Label label3;
	java.awt.TextField account_code;
	java.awt.TextField account_name;
	java.awt.Label label5;
	symantec.itools.awt.shape.Rect rect1;
	//}}
	//{{DECLARE_MENUS
	//}}
}
