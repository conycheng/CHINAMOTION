/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;
import java.io.*;
import symantec.itools.db.pro.*;
import symjava.sql.*;
 public class BillingLog extends Panel {

        public String account_code1;
        public String account_name1;
        public String account_name2;
        public String address1;
        public String city1;
        public String province1;
        public String country1;
        public String account_a1;
        public String account_b1;
        public String record_date1;
        public String record_desc1;
        public int record_type1;
        public boolean credit1;
        public float amount1;
        public float record_unit1;
        public float discount_rate1;
        public float total;
        public int MList2Rows;
        public int MList1Rows;
 symantec.itools.db.pro.RelationView informix_tblCustomers = null;
 symantec.itools.db.pro.RelationView informix_tblCust = null;
 symantec.itools.db.pro.RelationView informix_tblBill = null;

 protected boolean querytblCustomers(String code)
    {
        //query from table "tblCustomers" and "tblCustHier"
        boolean retv = false;
        account_code1=code;
		try{
		    String sql = "SELECT c.account_name,c.address,c.city,c.province,c.country,h.account_b FROM informix.tblCustomers c,informix.tblCustHier h ";
		    if(!code.equals("")){
		        sql += "Where c.account_code = '"+code+"' and h.account_a=c.account_code";
		    }
		    symantec.itools.db.pro.Request informix_tblCustomersRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_tblCustomersRequest.setSQL(sql);
		    informix_tblCustomersRequest.setOptimisticConcurrency("All");
		    informix_tblCustomersRequest.setInitialRecordPosition("First");
		    informix_tblCustomers = new symantec.itools.db.pro.RelationView(informix_tblCustomersRequest);
		    informix_tblCustomers.setName("informix_tblCustomers");
		    if(informix_tblCustomers.first()){
                account_name1=informix_tblCustomers.getString("account_name");
               address1=informix_tblCustomers.getString("address");
               city1=informix_tblCustomers.getString("city");
               province1=informix_tblCustomers.getString("province");
               country1=informix_tblCustomers.getString("country");
               account_b1=informix_tblCustomers.getString("account_b");
            }
            try {if (informix_tblCustomers != null) informix_tblCustomers.closeMultiView();} catch (SQLException e) {}
		    retv = true;
		    setData();
            querytblCust(code);
        }
		catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
		catch(Exception e){
		    new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
		return retv;
    }

	protected void multilistSelect(symantec.itools.awt.MultiList mlt,int i)
	{
	    mlt.setSelectedRow(i+1);
	    mlt.requestFocus();
	    mlt.keyDown(new Event(mlt,Event.KEY_PRESS,null),Event.UP); // MultiList
	}

    protected boolean querytblCust(String code)
    {
        //( Modified by Deng Lin 1998-07-21 9:00
        //query from table "tblCustHier" and "tblCustomers"
        boolean retv = false;
		try{
		    String sql = "SELECT distinct a.account_code,a.account_name FROM informix.tblcusthier b,informix.tblcustomers a ";
		    if(!code.equals("")){
		        sql += "Where b.relationship = 'b' and (b.account_a = '" + code + "' OR b.account_a IN (SELECT account_b FROM tblcusthier ";
		        sql += "WHERE relationship = 'd' and account_a = '" + code + "')) and b.account_b = a.account_code";
		    }
		    symantec.itools.db.pro.Request informix_tblCustRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_tblCustRequest.setSQL(sql);
		    informix_tblCustRequest.setOptimisticConcurrency("All");
		    informix_tblCustRequest.setInitialRecordPosition("First");
		    informix_tblCust = new symantec.itools.db.pro.RelationView(informix_tblCustRequest);
		    informix_tblCust.setName("informix_tblCust");
		    if (informix_tblCust.first()){
                account_b1=informix_tblCust.getString("account_code");
                querytblBillingRec(account_b1);
	            account_b1 = account_b1.substring(0,account_b1.lastIndexOf(FUMs.SUFFIX));

                account_name2=informix_tblCust.getString("account_name");
                trim2();
                String TMS=account_b1+";"+account_name2;
			    java.lang.String[] tempString = new java.lang.String[1];
		    	tempString[0] = new java.lang.String(TMS);
      			mtl_custinfo.setListItems(tempString);
                mtl_custinfo.setSelectedRow(0);
                try{
                    MList2Rows=0;
                    while(informix_tblCust.next()){
                        MList2Rows+=1;
                        account_b1=informix_tblCust.getString("account_code");
	                    account_b1 = account_b1.substring(0,account_b1.lastIndexOf(FUMs.SUFFIX));

                        account_name2=informix_tblCust.getString("account_name");
                        trim2();
                        mtl_custinfo.addTextCell(MList2Rows,0,account_b1);
                        mtl_custinfo.addTextCell(MList2Rows,1,account_name2);
                   }
                    ///multiList2.setSelectedRow(0);
                   multilistSelect(mtl_custinfo,0);
                }
                catch(symjava.sql.SQLException e){
                    new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	            }
            }
	    	retv = true;
	    	try {if (informix_tblCust!=null) informix_tblCust.closeMultiView();} catch (SQLException e) {}
		}
		catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
		catch(Exception e){
		    new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
		return retv;
		//) End modified
    }

    public void trim2(){
        if (account_b1!=null){
            account_b1=account_b1.trim();
        }
        else account_b1="";
        if (account_name2!=null){
            account_name2=account_name2.trim();
        }
        else account_name2="";
    }

    protected boolean querytblBillingRec(String BillId)
    {
        boolean retv = false;
        total=0;
		try{
		    String sql = "SELECT record_date,a.record_type,record_unit,record_descr,a.credit,proc_amount FROM informix.tblbillingrecord a , informix.tblbillingrectype b ";
		    if(!BillId.equals("")){
		        sql += "Where billing_id = \""+BillId+"\"";
		    }
		    sql += " AND a.record_type = b.record_type ";
		    symantec.itools.db.pro.Request informix_tblBillRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_tblBillRequest.setSQL(sql);
		    informix_tblBillRequest.setOptimisticConcurrency("All");
		    informix_tblBillRequest.setInitialRecordPosition("First");
		    informix_tblBill = new symantec.itools.db.pro.RelationView(informix_tblBillRequest);
		    informix_tblBill.setName("informix_tblBill");
		    if(informix_tblBill.first()){
                record_date1=informix_tblBill.getString("record_date");
                record_type1=informix_tblBill.getInt("record_type");
                record_unit1=informix_tblBill.getFloat("record_unit");
                record_desc1 = informix_tblBill.getString("record_descr");
                xmtl_blog.addTextCell(0,0,record_date1);
                xmtl_blog.addTextCell(0,1,record_desc1);
                xmtl_blog.addTextCell(0,2,String.valueOf(record_unit1));

                credit1=FUMs.getBoolean(informix_tblBill, "credit");
                if(informix_tblBill.isNull("proc_amount")){
                    amount1 = 0;
                    xmtl_blog.addTextCell(0,3,"*");
                }
                else{
                    amount1 = informix_tblBill.getFloat("proc_amount");
                    if (credit1) amount1 = -amount1;
                    xmtl_blog.addTextCell(0,3,FUMs.toDecimal(amount1,2));
                }
                total+=amount1;
    	        retv = true;
                try{
                    MList1Rows=0;
                    while(informix_tblBill.next()){
                        MList1Rows+=1;
                        record_date1=informix_tblBill.getString("record_date");
                        record_type1=informix_tblBill.getInt("record_type");
                        record_unit1=informix_tblBill.getFloat("record_unit");
//                          amount1=informix_tblBill.getFloat("amount");
                        credit1=FUMs.getBoolean(informix_tblBill, "credit");
                        record_desc1 = informix_tblBill.getString("record_descr");

                        xmtl_blog.addTextCell(MList1Rows,0,record_date1);
                        xmtl_blog.addTextCell(MList1Rows,1,record_desc1);
                        xmtl_blog.addTextCell(MList1Rows,2,String.valueOf(record_unit1));
                        if(informix_tblBill.isNull("proc_amount")){
                            amount1 = 0;
                            xmtl_blog.addTextCell(MList1Rows,3,"*");
                        }
                        else{
                            amount1 = informix_tblBill.getFloat("proc_amount");
                            if (credit1) amount1=-amount1;
                            xmtl_blog.addTextCell(MList1Rows,3,FUMs.toDecimal(amount1,2));
                        }

//                          total += amount1;
                    }
                }
                catch(symjava.sql.SQLException e){
                    new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
                }
                try {if (informix_tblBill != null) informix_tblBill.closeMultiView();} catch (SQLException e) {}
                informix_tblBill = FUMs.request("SELECT balance FROM tblaccbillinginfo WHERE billing_id = '" + BillId + "'");
                if (informix_tblBill!=null && informix_tblBill.first()) {
                    total = informix_tblBill.getFloat("balance");
       		        total1.setText(String.valueOf(total));
                }
                else {
                    total1.setText("*");
                }
                try {if (informix_tblBill != null) informix_tblBill.closeMultiView();} catch (symjava.sql.SQLException e) {}
                xmtl_blog.setSelectedRow(0);
            }      //if
        }
		catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
		catch(Exception e){
		    new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
		}
		return retv;
    }

public void trim(){
        if (account_code1!=null){
            account_code1=account_code1.trim();
        }
        else account_code1="";
       if (account_name1!=null){
            account_name1=account_name1.trim();
        }
        else account_name1="";
        if (address1!=null) {
            address1=address1.trim();
        }
        else address1="";
        if (city1!=null ) {
            city1=city1.trim();
        }
        else city1="";
        if (province1!=null ) {
            province1=province1.trim();
        }
        else province1="";
        if (country1!=null ) {
            country1=country1.trim();
        }
        else country1="";
        if (account_b1!=null ) {
            account_b1=account_b1.trim();
        }
        else account_b1="";
    }

 void setData()
    {
        trim();
        account_name.setText(account_name1);
        address.setText(address1);
        city.setText(city1);
        province.setText(province1);
        country.setText(country1);
    }


  void PrintToFile()
  {
    String blankString="                                                   ";
   try {
       PrintStream BillFile=new PrintStream( new FileOutputStream("BillingLog.txt"));
       BillFile.print("------------------------------- 帐务记录 ----------------------------\r\n");
       BillFile.print("★ 客户资料\r\n");
       BillFile.print("编号:"+account_code.getText()+"                  名称:"+account_name.getText()+"\r\n");
       BillFile.print("地址:"+address.getText()+"\r\n");
       BillFile.print("城市:"+city.getText()+"       省份:"+province.getText()+"       国家:"+country.getText()+"\r\n\r\n");
       BillFile.print("★ 帐户资料\r\n");
       BillFile.print("编号:"+mtl_custinfo.getCellText(mtl_custinfo.getSelectedRow(),0)+"      "+"名称:"+mtl_custinfo.getCellText(mtl_custinfo.getSelectedRow(),1)+"\r\n");
       BillFile.print("---------------------------------------------------------------------\r\n");
       BillFile.print("      日期                        项目                 总数  费用\r\n");
       String s1, s2, s3, s4;
       for(int i=0;i<=MList1Rows;i++){
         s1 = xmtl_blog.getCellText(i,0).trim();
         s2 = xmtl_blog.getCellText(i,1).trim();
         s3 = xmtl_blog.getCellText(i,2).trim();
         s4 = xmtl_blog.getCellText(i,3).trim();
         BillFile.print(s1+blankString.substring(0,20-(s1.length()))+" ");
         BillFile.print(s2+blankString.substring(0,31-(s2.length())));
         BillFile.print(blankString.substring(0,7-(s3.length()))+s3+" ");
         BillFile.print(s4+"\r\n");
       }
       BillFile.print("---------------------------------------------------------------------\r\n");
       BillFile.print("                                                      合计: "+total1.getText());
       BillFile.close();
	   Runtime rt=Runtime.getRuntime();
       try {rt.exec("ecs_prn.bat BillingLog.txt");}
       catch (Exception e) {
    	    new ErrorMessageBox(ECS.ecs, "错误: 打印服务起动时发生错误." + e.getMessage()).show();
       }
    }
     catch(java.io.IOException e){
            Component th=this;
            while(!(th instanceof Frame)){
                th=th.getParent();
            }
            new ErrorMessageBox((Frame)(th),"错误: " + e.getMessage()).show();
     }
  }

  void clear(){
    //clear the table_data
       account_code.setText("");
       account_name.setText("");
       address.setText("");
       city.setText("");
       province.setText("");
       country.setText("");
       String[] temp=new String[1];
       temp[0]="";
       xmtl_blog.setListItems(temp);
       mtl_custinfo.setListItems(temp);
       total1.setText("");
       repaint();

    }

    void multiList2_MouseDown(Event event) {
		if(MList2Rows > 0){
		    ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		    {
		        String[] temp=new String[1];
                temp[0]="";
                xmtl_blog.setListItems(temp);
                total1.setText("0");
                //( Modified by Deng Lin 1998-07-21 9:00
		        querytblBillingRec(mtl_custinfo.getCellText(mtl_custinfo.getSelectedRow(),0)+FUMs.SUFFIX);
		        //)
		    }
		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
		}
	}

	void bClear_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

        clear();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void bPrint_Clicked(Event event) {
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

	   PrintToFile();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

	void queryOnName()
	{
	    if(b_code!=null){
	        ECS.ecs.setCursor(Frame.WAIT_CURSOR);
	        System.out.println("b_code: "+b_code);
	        account_code.setText(b_code);
	        querytblCustomers(b_code);
	        b_code=null;
	        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	   }
	}

	void bSeek_Clicked(Event event) {
	    String code;
        code = account_code.getText().trim();
        String name=account_name.getText().trim();
        //clear();
        //account_code.setText(code);
        if(!code.equals("")){
            ECS.ecs.setCursor(Frame.WAIT_CURSOR);
            querytblCustomers(code);
		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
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
	                        try {if (rv != null) rv.closeMultiView();} catch (SQLException e) {}
	                    }catch(SQLException e){
	                        new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage());
	                    }
	                    queryOnName();
	                }
	                else
	                    (new ErrorMessageBox(ECS.ecs,"注意: 无此客户!")).show();
	            }
	        }else{clear();}
	    }
	}

	public BillingLog(Container p) {
        p.add(this);
		//{{INIT_CONTROLS
		setLayout(new CardLayout(0,0));
//		addNotify();
		resize(565,434);
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,565,415);
		keyPressManagerPanel1.setBackground(new Color(12632256));
		add(keyPressManagerPanel1);
		label1 = new java.awt.Label("帐户资料");
		label1.reshape(12,120,72,18);
		keyPressManagerPanel1.add(label1);
		account_code = new java.awt.TextField(10);
		account_code.reshape(84,36,102,20);
		keyPressManagerPanel1.add(account_code);
		account_name = new java.awt.TextField(30);
		account_name.reshape(192,36,228,20);
		keyPressManagerPanel1.add(account_name);
		b_seek = new java.awt.Button("寻找");
		b_seek.reshape(432,36,85,22);
		keyPressManagerPanel1.add(b_seek);
		address = new symantec.itools.awt.Label3D();
		address.reshape(84,60,417,20);
		keyPressManagerPanel1.add(address);
		address.setAlignStyle(symantec.itools.awt.Label3D.ALIGN_LEFT);
		address.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		address.setText("");
		city = new symantec.itools.awt.Label3D();
		city.reshape(84,84,80,20);
		keyPressManagerPanel1.add(city);
		city.setAlignStyle(symantec.itools.awt.Label3D.ALIGN_LEFT);
		city.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		city.setText("");
		province = new symantec.itools.awt.Label3D();
		province.reshape(180,84,80,20);
		keyPressManagerPanel1.add(province);
		province.setAlignStyle(symantec.itools.awt.Label3D.ALIGN_LEFT);
		province.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		province.setText("");
		country = new symantec.itools.awt.Label3D();
		country.reshape(264,84,80,20);
		keyPressManagerPanel1.add(country);
		country.setAlignStyle(symantec.itools.awt.Label3D.ALIGN_LEFT);
		country.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		country.setText("");
		label4 = new java.awt.Label("编号");
		label4.reshape(24,36,40,18);
		keyPressManagerPanel1.add(label4);
		label5 = new java.awt.Label("地址");
		label5.reshape(24,60,42,20);
		keyPressManagerPanel1.add(label5);
		mtl_custinfo = new symantec.itools.awt.MultiList();
		mtl_custinfo.reshape(12,144,540,74);
		keyPressManagerPanel1.add(mtl_custinfo);
		mtl_custinfo.setCellFont(new java.awt.Font("Courier",java.awt.Font.PLAIN,12));
		{
			java.lang.String[] tempString = new java.lang.String[2];
			tempString[0] = new java.lang.String("      编号");
			tempString[1] = new java.lang.String("                                              用户");
			mtl_custinfo.setHeadings(tempString);
		}
		{
			java.lang.String[] tempString = new java.lang.String[1];
			tempString[0] = new java.lang.String("80");
			mtl_custinfo.setColumnSizes(tempString);
		}
		b_print = new java.awt.Button("打印");
		b_print.reshape(36,396,85,25);
		keyPressManagerPanel1.add(b_print);
		b_clear = new java.awt.Button("清除");
		b_clear.reshape(132,396,85,25);
		keyPressManagerPanel1.add(b_clear);
		xmtl_blog = new symantec.itools.awt.xMultiList();
		xmtl_blog.reshape(12,228,540,156);
		keyPressManagerPanel1.add(xmtl_blog);
		xmtl_blog.setCellFont(new java.awt.Font("Courier",java.awt.Font.PLAIN,12));
		{
			java.lang.String[] tempString = new java.lang.String[4];
			tempString[0] = new java.lang.String("       日期");
			tempString[1] = new java.lang.String("                                     项目");
			tempString[2] = new java.lang.String("       总数");
			tempString[3] = new java.lang.String("       费用");
			xmtl_blog.setHeadings(tempString);
		}
		{
			java.lang.String[] tempString = new java.lang.String[3];
			tempString[0] = new java.lang.String("120");
			tempString[1] = new java.lang.String("260");
			tempString[2] = new java.lang.String("80");
			xmtl_blog.setColumnSizes(tempString);
		}
		label2 = new java.awt.Label("合计");
		label2.reshape(372,396,42,24);
		keyPressManagerPanel1.add(label2);
		total1 = new symantec.itools.awt.Label3D();
		total1.reshape(420,396,132,20);
		keyPressManagerPanel1.add(total1);
		total1.setAlignStyle(symantec.itools.awt.Label3D.ALIGN_LEFT);
		total1.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		total1.setText("");
		label3 = new java.awt.Label("客户资料");
		label3.reshape(24,12,72,18);
		keyPressManagerPanel1.add(label3);
		rect1 = new symantec.itools.awt.shape.Rect();
		rect1.reshape(12,24,539,95);
		keyPressManagerPanel1.add(rect1);
		rect1.setBevelStyle(symantec.itools.awt.shape.Rect.BEVEL_LOWERED);
		//}}
/*         {
           multiList2.setColumns(2);
           multiList2.setHeadingFont(new Font("Dialog",java.awt.Font.PLAIN,12));
           multiList2.setCellFont(new Font("Dialog",java.awt.Font.PLAIN,12));
           multiList2.setHeading("      帐号 ",0,80);
           multiList2.setHeading("                                              用户",1,380);
         }
         {
           multiList1.setColumns(4);
           multiList1.setHeadingFont(new Font("Dialog",java.awt.Font.PLAIN,12));
           multiList1.setCellFont(new Font("Dialog",java.awt.Font.PLAIN,12));
           multiList1.setHeading("       日期",0,120);
           multiList1.setHeading("                                     项目",1,380);
           multiList1.setHeading("       总数",2,460);
           multiList1.setHeading("       费用",3,520);

         }
*/
		//{{INIT_MENUS
		//}}
	}
    public synchronized void show() {
    	super.show();
    }

	public boolean handleEvent(Event event) {
      	if (event.id == Event.WINDOW_DESTROY) {
            hide();         // hide the Frame
            return true;
    	}
        if(event.target == account_code&&event.id==Event.KEY_PRESS){
            Password.charTxtProc(event);
            return false;
        }
        if(event.target==account_name&&event.id==Event.KEY_PRESS){
            Password.charTxtProc(event);
            return false;
        }
		if (event.target == b_seek && event.id == Event.ACTION_EVENT) {
			bSeek_Clicked(event);
			return true;
		}

		if (event.target == b_print && event.id == Event.ACTION_EVENT) {
			bPrint_Clicked(event);
			return true;
		}
		if (event.target == b_clear && event.id == Event.ACTION_EVENT) {
			bClear_Clicked(event);
			return true;
		}
		if (event.target == mtl_custinfo && event.id == Event.MOUSE_DOWN) {
			multiList2_MouseDown(event);
			return true;
		}
		return super.handleEvent(event);
	}

	//{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.Label label1;
	java.awt.TextField account_code;
	java.awt.TextField account_name;
	java.awt.Button b_seek;
	symantec.itools.awt.Label3D address;
	symantec.itools.awt.Label3D city;
	symantec.itools.awt.Label3D province;
	symantec.itools.awt.Label3D country;
	java.awt.Label label4;
	java.awt.Label label5;
	symantec.itools.awt.MultiList mtl_custinfo;
	java.awt.Button b_print;
	java.awt.Button b_clear;
	symantec.itools.awt.xMultiList xmtl_blog;
	java.awt.Label label2;
	symantec.itools.awt.Label3D total1;
	java.awt.Label label3;
	symantec.itools.awt.shape.Rect rect1;
	//}}
	String b_code=null;
     //{{DECLARE_MENUS
	//}}

public String Trans(int IntCode){

    // record_type(integer) -> String...

    String RecdType="";
    switch(IntCode){
        case 0:
           RecdType="genral debit amount:explanation in 'notes' field";
           break;
        case 1:
           RecdType="open account";
           break;
        case 2:
           RecdType="change account";
           break;
        case 3:
           RecdType="add user";
           break;
        case 4:
           RecdType="training fee";
           break;
        case 1001:
           RecdType="account time usage";
           break;
        case 1002:
           RecdType="import/export declaration";
           break;
        case 1003:
           RecdType="contract registration";
           break;
        case 1004:
           RecdType="contract registration succeed";
           break;
        case 1005:
           RecdType="contract registration fail";
           break;
        case 1006:
           RecdType="electronic advertising";
           break;
        case 1007:
           RecdType="statistic forms";
           break;
        case 5000:
           RecdType="general credit:explanation in 'notes' field";
           break;
        case 5001:
           RecdType="customer deposit";
           break;
    }
   return RecdType;
}
}