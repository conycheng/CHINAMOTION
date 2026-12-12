/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

import java.awt.*;
import java.util.Date;

public class Payment extends Panel {
	void cal_newbalance() {
		String s_payment=null;
		if(payment.getText()!=null)
		{
		    s_payment=payment.getText().trim();
		    if(s_payment.length()==0){
		        s_payment=null;
		    }
		}
		float f_payment=0;
		if(s_payment!=null)
		{
    		f_payment=Float.valueOf(s_payment).floatValue();
        }
        float f_old_balance=0;
        String s_oldbalance=old_balance.getText();
        if(s_oldbalance!=null){
            s_oldbalance=s_oldbalance.trim();
        }
        if(s_oldbalance.length()==0){
            s_oldbalance=null;
        }
        if(s_oldbalance!=null){
    		f_old_balance=Float.valueOf(old_balance.getText()).floatValue();
        }
        float f_new_balance=0;
        f_new_balance=f_payment-f_old_balance;
        new_balance.setText(String.valueOf(f_new_balance));
	}

	void bCancel_Clicked(Event event) {
	    clear();
	}

	//( Old (1999-01-11)
	void bOk_Clicked_old(Event event) {    
        String s_pay_date=null, s_payment=null, s_notes=null;
        int fee_id;

	    if (!acc_found) {
            new ErrorMessageBox(ECS.ecs,"注意: 请先输入有效编户.").show();
            clear();
		    return;
	    }
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

        s_pay_date = pay_date.getText();
        s_pay_date += " 0:0:0.0";
        if( FUMs.parseDate(s_pay_date)==null ) {
    		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
            new ErrorMessageBox(ECS.ecs,"错误: 日期输入错误!").show();
		    return;
        }
		
		if(payment.getText()!=null)
		{
		    s_payment=payment.getText().trim();
		    if(s_payment.length()==0){
		        s_payment=null;
		    }
		}
		if(s_payment==null)
		{
    		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
            new ErrorMessageBox(ECS.ecs,"注意: 请先输入支付银码.").show();
		    return;
		}
		s_notes=notes.getText().trim();

		float f_payment=Float.valueOf(s_payment).floatValue();
        float f_old_balance=0;
        if(old_balance.getText()!=null) 
    		f_old_balance=Float.valueOf(old_balance.getText()).floatValue();
        float f_new_balance=0;
        f_new_balance=-(f_payment-f_old_balance);
        new_balance.setText(String.valueOf(f_new_balance));
        
		try{    // update new balance into billing info
		    /*
		    symantec.itools.db.pro.Request informix_billinginfoRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_billinginfoRequest.setSQL("update informix.tblAccBillingInfo set balance="+f_new_balance+" WHERE billing_id = \""+b_code+"\"");
		    informix_billinginfoRequest.setOptimisticConcurrency("All");
		    informix_billinginfoRequest.setInitialRecordPosition("First");
		    informix_billinginfoRequest.executeRequest();
		    
		    //( Added by Deng Lin 1998-05-07 11:00
		    //修改发票余额
		    informix_billinginfoRequest.setSQL("update informix.tblinvoicetrack set outstanding="+f_new_balance+" WHERE invoice_id = "+next_inv_id);
		    informix_billinginfoRequest.setOptimisticConcurrency("All");
		    informix_billinginfoRequest.setInitialRecordPosition("First");
		    informix_billinginfoRequest.executeRequest();
		    //)
		    */

		    // record payment into billing record
		    /*
		    Date d=new Date();
		    //( Added by Deng Lin 1998-11-03 10:00
    		String sd=(d.getYear()+1900)+"-"+
    		          (d.getMonth()+1)+"-"+d.getDate()+" "+
    		          d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+".0";
		    //)
		    */
		    
		    //( Added by Deng lin 1998-12-08 14:00
		    String s_sql = "insert into informix.tblFee(billing_id,record_type,record_date,"+
                "record_qty, processed, reference_no) ";
            s_sql += "values(\""+b_code+"\",\""+getRecType()+"\",\""+s_pay_date+"\",\"";
            s_sql += s_payment+"\",\"f\",";
            if( s_notes.length()==0 )
               s_sql += "NULL)";
            else
               s_sql += "\""+s_notes+"\")";
            System.out.println(s_sql);
            
		    symantec.itools.db.pro.Request informix_billinginfoRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_billinginfoRequest.setSQL(s_sql);
		    informix_billinginfoRequest.setOptimisticConcurrency("All");
		    informix_billinginfoRequest.setInitialRecordPosition("First");
		    informix_billinginfoRequest.executeRequest();
		    //)
		    
		    /*String s_sql = "insert into informix.tblBillingRecord (billing_id, record_type, record_date, record_opr, "+
		        "amount, proc_amount, credit, processed, invoice_id, unit_descr) ";
		    s_sql = s_sql + "values (\"" + b_code + "\",\""+getRecType()+"\", \"" + sd + "\", \"";
		    s_sql = s_sql + Password.opr_name + "\", \"" + s_payment + "\", \"" + s_payment + 
		        "\", \"t\", \"t\", \"" + String.valueOf(next_inv_id) + "\",\""+s_notes+"\")";
		    
		    informix_billinginfoRequest.setSQL(s_sql);
		    informix_billinginfoRequest.setOptimisticConcurrency("All");
		    informix_billinginfoRequest.setInitialRecordPosition("First");
		    informix_billinginfoRequest.executeRequest();

            // settle old invoices.
		    //( Add By Deng Lin 1998-05-07 11:00
		    // settle 条件错误
		    if (f_new_balance <= 0) settleInvoice(b_code, f_new_balance);
		    //)
		    */

		    new ErrorMessageBox(ECS.ecs,"付款经已收妥.").show();
            clear();		    
		} catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}
	//)

	void bOk_Clicked(Event event) {    
        String s_pay_date=null, s_payment=null, s_notes=null;
        String sql;

	    if (!acc_found) {
            new ErrorMessageBox(ECS.ecs,"注意: 请先输入有效编户.").show();
            clear();
		    return;
	    }
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);

        s_pay_date = pay_date.getText();
        s_pay_date += " 0:0:0.0";
        if( FUMs.parseDate(s_pay_date)==null ) {
    		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
            new ErrorMessageBox(ECS.ecs,"错误: 日期输入错误!").show();
		    return;
        }
		
		if(payment.getText()!=null)
		{
		    s_payment=payment.getText().trim();
		    if(s_payment.length()==0){
		        s_payment=null;
		    }
		}
		if(s_payment==null)
		{
    		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
            new ErrorMessageBox(ECS.ecs,"注意: 请先输入支付银码.").show();
		    return;
		}
		s_notes=notes.getText().trim();

		float f_payment=Float.valueOf(s_payment).floatValue();
        float f_old_balance=0;
        if(old_balance.getText()!=null) 
    		f_old_balance=Float.valueOf(old_balance.getText()).floatValue();
        float f_new_balance=0;
        f_new_balance=-(f_payment-f_old_balance);
        new_balance.setText(String.valueOf(f_new_balance));
        
		try{    
		    //( Added by Deng lin 1999-01-11 14:00
		    sql = "Select * From informix.tblFee";
		    symantec.itools.db.pro.RelationView tmp_rv=FUMs.request(sql);
            if(!tmp_rv.getNewRecord()){
                new ErrorMessageBox(ECS.ecs,"错误: 产生新记录时发生错误.").show();
                return;
            }
            tmp_rv.setString("billing_id", b_code);
            tmp_rv.setString("record_type", getRecType() );
            tmp_rv.setString("record_date", s_pay_date );
            tmp_rv.setString("record_qty", s_payment );
            tmp_rv.setString("processed", "f" );
            if( s_notes.length()==0 )
                tmp_rv.setNull("reference_no", 1);
            else
                tmp_rv.setString("reference_no", s_notes);
            
            tmp_rv.saveMultiView();
	        try {if (tmp_rv != null) tmp_rv.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    //)
		    
		    new ErrorMessageBox(ECS.ecs,"付款经已收妥.").show();
            clear();		    
		} catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
        }
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}

    void settleInvoice(String b_code, float new_balance) {
        symantec.itools.db.pro.Request bi_req, it_req;
        symantec.itools.db.pro.RelationView bi_rvw, it_rvw;
        
        try {
            boolean cont = true;
		    Date d=new Date();
		    /* Deleted by Deng Lin 1998-11-03 10:00
		    // Y2K Error
    		String sd=d.getYear()+"-"+(d.getMonth()+1)+"-"+d.getDate()+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+".0";
            */ 
            //( Added by Deng Lin 1998-11-03 10:00
    		String sd=(d.getYear()+1900) +"-"+
    		          (d.getMonth()+1)+"-"+d.getDate()+" "+
    		          d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+".0";
            //)
            
            bi_req = new symantec.itools.db.pro.Request(Password.ecs, Password.customer);    		
            it_req = new symantec.itools.db.pro.Request(Password.ecs, Password.customer);
            do {
                it_req.setSQL("select last_invoice_id, settled from informix.tblInvoiceTrack where invoice_id = "+String.valueOf(inv_id) + " and settled = \"f\"");
                it_req.setInitialRecordPosition("First");
                it_rvw = new symantec.itools.db.pro.RelationView(it_req);
                it_rvw.setName("it_rvw");
                if (it_rvw.first()) {
                    bi_req.setSQL("update informix.tblInvoiceTrack set settled = \"t\", settle_date = \""+sd+"\" where invoice_id="+String.valueOf(inv_id));
                    bi_req.executeRequest();
                    inv_id = it_rvw.getInt("last_invoice_id");
                }
                else {
                    cont = false;
                }
                try {if (it_rvw!=null) it_rvw.closeMultiView();} catch (symjava.sql.SQLException e) {}
            } while (cont);
        }
        catch (symjava.sql.SQLException e) {
            new ErrorMessageBox(ECS.ecs, "错误: " + e.getMessage()).show();
        }
    }

    boolean fillCustomerInfo(String com_code) {
        symantec.itools.db.pro.Request ci_req, ch_req;
		symantec.itools.db.pro.RelationView ci_rvw, ch_rvw;

        try {
        	ci_req = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);    	
	    	ci_req.setOptimisticConcurrency("All");
		    ci_req.setInitialRecordPosition("First");
		        
    		ci_req.setSQL("SELECT * FROM informix.tblcustomers WHERE account_code = \""+com_code+"\"");
	    	ci_rvw = new symantec.itools.db.pro.RelationView(ci_req);
		    ci_rvw.setName("ci_rvw");
    		if(!ci_rvw.first()) {
                new ErrorMessageBox(ECS.ecs,"注意: 找不到客户.").show();
            	return false;
        	}

        	/* Delete by Deng Lin 1998-07-21 9:00
        	if (!ci_rvw.getString("record_class").trim().equals("c")) {    // Is NOT a company! Find its holding company!
    	        ch_req = new symantec.itools.db.pro.Request(Password.ecs, Password.customer);
    	        ch_req.setOptimisticConcurrency("All");
    	        ch_req.setInitialRecordPosition("First");
    	        
    	        ch_req.setSQL("SELECT * from informix.tblcusthier where relationship=\"d\" and account_b=\""+com_code+"\"");
        	    ch_rvw = new symantec.itools.db.pro.RelationView(ch_req);
        	    ch_rvw.setName("ch_rvw");
        	    if (!ch_rvw.first()) {
        	        new ErrorMessageBox(ECS.ecs, "错误: 分部门失去主公司资料.").show();
        	        return false;
        	    }
    	        com_code = ch_rvw.getString("account_a").trim();
    	        
    		    ci_req.setSQL("SELECT * FROM informix.tblcustomers WHERE account_code = \""+com_code+"\"");
	    	    ci_rvw = new symantec.itools.db.pro.RelationView(ci_req);
    		    ci_rvw.setName("ci_rvw");
        		if(!ci_rvw.first()) {
                    new ErrorMessageBox(ECS.ecs,"错误: 找不到公司编户.").show();
                	return false;
            	}
            }
            */

            if (ci_rvw.getString("account_name") != null)
                billingname.setText(ci_rvw.getString("account_name"));
            if (ci_rvw.getString("com_address") != null)
                com_address.setText(ci_rvw.getString("com_address"));

            /*if (ci_rvw.getString("account_name") != null)
                companyname.setText(ci_rvw.getString("account_name"));
            if (ci_rvw.getString("account_code") != null)
                companycode.setText(ci_rvw.getString("account_code"));
            if (ci_rvw.getString("city") != null)
                city.setText(ci_rvw.getString("city"));  
            if (ci_rvw.getString("province") != null)
                province.setText(ci_rvw.getString("province"));
            if (ci_rvw.getString("country") != null)
                country.setText(ci_rvw.getString("country"));
            */
        }
	    catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
            return false;
	    }
	    return true;
    }
    
    String build_br_line(String sd, int record_type, float record_unit, float amount, String rec_descr, String credit, String unit) {
        String str;
        String blank_line="";
        for (int i = 0; i < 80; i++) blank_line += " ";
        
        str = sd + " " + rec_descr;
        str = str + blank_line.substring(0, 42 - str.length());
        if (record_type != -1) {
            /*
            if (unit != null)
                str = str + " " + String.valueOf(record_unit) + unit;
            else   */
                str = str + " " + String.valueOf(record_unit);
        }
        str = str + blank_line.substring(0, 50 - str.length());
        if (amount < 0 || credit.trim().equals("t"))
            str = str + " -" + String.valueOf(java.lang.Math.abs(amount));
        else
            str = str + "  " + String.valueOf(java.lang.Math.abs(amount));
        return str;
    }

    String ext_date(Date d) {
        /* Deleted by Deng Lin 1998-11-03 10:00
        // Y2K Error
        int yr = d.getYear();
        int mn = d.getMonth()+1;
        int dt = d.getDate();
        return (yr>9?String.valueOf(yr):"0"+String.valueOf(yr))+"/"+(mn>9?String.valueOf(mn):"0"+String.valueOf(mn))+"/"+(dt>9?String.valueOf(dt):"0"+String.valueOf(dt));
        */
        //( Added by Deng Lin 1998-11-03 10:00
        int yr = d.getYear()+1900;
        int mn = d.getMonth()+1;
        int dt = d.getDate();
        return  String.valueOf(yr)+"/"+
                (mn>9?String.valueOf(mn):"0"+String.valueOf(mn))+"/"+
                (dt>9?String.valueOf(dt):"0"+String.valueOf(dt));
        //)
    }
    
	void bFind_Clicked(Event event) {
	    String service_date = "";
		
	    acc_found = false;
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		b_code=billingcode.getText();
		if(b_code==null || b_code.trim().length()<=0)
		{
		    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);                    
            new ErrorMessageBox(ECS.ecs,"注意: 请输入编号.").show();
		    return;
		}
		
        //( Added by Deng Lin 1998-07-21 9:00
		b_code += FUMs.SUFFIX;
		//)

		try {	            
    		symantec.itools.db.pro.Request informix_custRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
    		String sql="SELECT account_a, service_date FROM informix.tblCustHier, informix.tblCustomers WHERE relationship=\"b\" and account_b=\""+b_code+"\" AND account_b = account_code";
    		informix_custRequest.setSQL(sql);
    		informix_custRequest.setOptimisticConcurrency("All");
    		informix_custRequest.setInitialRecordPosition("First");
    		symantec.itools.db.pro.RelationView informix_cust = new symantec.itools.db.pro.RelationView(informix_custRequest);
    		informix_cust.setName("informix_cust");
    		    
    		if(!informix_cust.first()){
		        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);                    
                new ErrorMessageBox(ECS.ecs,"错误: 找不到编号.").show();
                clear();
    		    return;
    		}    		    
    		    
    		int loc_cust=0,loc_r=0;
    		String com_code;
    		com_code=informix_cust.getString("account_a").trim();
    		if (!informix_cust.isNull("service_date")) {
        		java.util.Date dd = informix_cust.getDate("service_date");
            	service_date = ext_date(dd);
            }
            else {
                new ErrorMessageBox(ECS.ecs,"错误: 找不到服务日期.").show();
            }
        	if (informix_cust!=null) informix_cust.closeMultiView();
            
            /*String sql="SELECT * FROM informix.tblCustHier WHERE relationship=\"b\" and account_b=\""+b_code+"\"";
    		informix_custRequest.setSQL(sql);
    		informix_custRequest.setOptimisticConcurrency("All");
    		informix_custRequest.setInitialRecordPosition("First");
    		symantec.itools.db.pro.RelationView informix_cust = new symantec.itools.db.pro.RelationView(informix_custRequest);
    		informix_cust.setName("informix_cust");
    		    
    		if(!informix_cust.first()){
		        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);                    
                new ErrorMessageBox(ECS.ecs,"No billing account found!").show();
                clear();
    		    return;
    		}    		    
    		    
    		int loc_cust=0,loc_r=0;
    		String com_code;
    		com_code=informix_cust.getString("account_a").trim();
            informix_cust.closeMultiView();
            informix_custRequest.setSQL("SELECT service_date FROM tblCustomers WHERE account_code = '" + b_code + "'");
            informix_cust = new symantec.itools.db.pro.RelationView(informix_custRequest);
    		if (informix_cust!=null && informix_cust.first()) {
    		    java.util.Date dd = informix_cust.getDate("service_date");
        		service_date = FUMs.dateToString(dd);
        	}
        	else
                new ErrorMessageBox(ECS.ecs,"No Service Date!").show();
        	if (informix_cust!=null) informix_cust.closeMultiView();
            */
            
    		if (!fillCustomerInfo(com_code)) {
		        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);                        		    
    		    return;
    		}
		        
		    symantec.itools.db.pro.Request informix_billinginfoRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_billinginfoRequest.setOptimisticConcurrency("All");
		    informix_billinginfoRequest.setInitialRecordPosition("First");		    
		    informix_billinginfoRequest.setSQL("SELECT billing_id,method,balance,last_invoice_id,cur_invoice_id " +
		                                       "FROM informix.tblAccBillingInfo WHERE billing_id = \""+b_code+"\"");
    		symantec.itools.db.pro.RelationView informix_billinginfo = new symantec.itools.db.pro.RelationView(informix_billinginfoRequest);
		    informix_billinginfo.setName("informix_billinginfo");
		    if (informix_billinginfo.first()) {
                if(informix_billinginfo.getString("balance")!=null) {
    		        old_balance.setText(informix_billinginfo.getString("balance"));
    		    }
                else {
                    old_balance.setText("0.000");
                }
    		    inv_id = informix_billinginfo.getInt("last_invoice_id");
    		    next_inv_id = informix_billinginfo.getInt("cur_invoice_id");
    		}
    		else {    		            
		        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);                    
                //new ErrorMessageBox(ECS.ecs,"错误: 找不到收帐户口资料.").show();
                new ErrorMessageBox(ECS.ecs,"错误: 找不到编号资料.").show();
                return;
    		}
		        
            symantec.itools.db.pro.Request bi_req, it_req;
            symantec.itools.db.pro.RelationView bi_rvw, it_rvw;
            float p_bal = 0, outstd = 0;
            boolean settled = false;
            String inv_d = "", l_inv_d = "";
            long l_inv_id;
            if (inv_id != 0) {
                try {
                    it_req = new symantec.itools.db.pro.Request(Password.ecs, Password.customer);
                    it_req.setSQL("select last_invoice_id, invoice_date, pre_balance, outstanding, settled from informix.tblInvoiceTrack where invoice_id = "+String.valueOf(inv_id));
                    it_req.setInitialRecordPosition("First");
                    it_rvw = new symantec.itools.db.pro.RelationView(it_req);
                    it_rvw.setName("it_rvw");
                    if (it_rvw.first()) {
                        inv_d = ext_date(it_rvw.getDate("invoice_date"));
                        p_bal = it_rvw.getFloat("pre_balance");
                        outstd = it_rvw.getFloat("outstanding");
                        settled = it_rvw.getString("settled").trim().equals("t");
                        
                        l_inv_id = it_rvw.getLong("last_invoice_id");
                        
                        it_req.setSQL("select invoice_date from informix.tblInvoiceTrack where invoice_id = "+String.valueOf(l_inv_id));
                        it_req.setInitialRecordPosition("First");
                        it_rvw = new symantec.itools.db.pro.RelationView(it_req);
                        it_rvw.setName("it_rvw");
                        if (it_rvw.first()) {
                            l_inv_d = ext_date(it_rvw.getDate("invoice_date"));
                        }
                        else l_inv_d = service_date;
                        try {if (it_rvw!=null) it_rvw.closeMultiView();} catch (symjava.sql.SQLException e) {}
                    }
                }
                catch (symjava.sql.SQLException e) {
                    new ErrorMessageBox(ECS.ecs, "错误: " + e.getMessage()).show();
                }
            }
            
    		symantec.itools.db.pro.Request br_req = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    br_req.setOptimisticConcurrency("All");
		    br_req.setInitialRecordPosition("First");
		    br_req.setSQL("SELECT br.record_type,record_unit,record_date,proc_amount,unit_descr,br.credit,processed,record_descr " +
		                  "FROM informix.tblBillingRecord br, informix.tblBillingRecType brt WHERE billing_id = \"" +
		                  b_code + "\" and invoice_id= \"" + String.valueOf(inv_id) + "\" and br.record_type = brt.record_type");
		    symantec.itools.db.pro.RelationView br_rvw = new symantec.itools.db.pro.RelationView(br_req);
		    br_rvw.setName("br_rvw");
		    
    		billingrecordList.clear();
            // billingrecordList.addItem("0123456789012345678901234567890123456789012345678901234567890123456789"); // Use it as a ruler
            // billingrecordList.addItem(l_inv_d + " Balance B/F:                   " + String.valueOf(p_bal));
    		billingrecordList.addItem(build_br_line(l_inv_d, -1, 0, p_bal, "--- Balance B/F -------", "f", ""));

    		String str;
    		if (br_rvw.first()) {
    		    do {
    		        java.util.Date d = br_rvw.getDate("record_date");
    		        int rt = br_rvw.getInt("record_type");
    		        float ru = br_rvw.getFloat("record_unit");
    		        float a = br_rvw.getFloat("proc_amount");
    		        String rd = br_rvw.getString("record_descr");
    		        String c = br_rvw.getString("credit");
    		        String ud = br_rvw.getString("unit_descr");
                    //System.out.println("Credit: [" + c + "]");
    		        str = build_br_line(ext_date(d), rt, ru, a, rd, c, ud);
    		        billingrecordList.addItem(str);
    		    }while(br_rvw.next());
    		}
    		try {if (br_rvw!=null) br_rvw.closeMultiView();} catch (symjava.sql.SQLException e) {}
    		billingrecordList.addItem(build_br_line(inv_d, -1, 0, outstd, "--- Outstanding -------", "f", ""));
            //billingrecordList.addItem(inv_d + " Outstanding:                   " + String.valueOf(outstd));
            if (settled) {
        		billingrecordList.addItem("---------------             Settled               ---------------");
            }
            
		    br_req.setSQL("SELECT br.record_type,record_unit,record_date,proc_amount,unit_descr,br.credit,processed,record_descr " +
		                  "FROM informix.tblBillingRecord br, informix.tblBillingRecType brt WHERE billing_id = \"" +
		                  b_code + "\" and invoice_id= \"" + String.valueOf(next_inv_id) + "\" and br.credit = \"t\" and br.record_type = brt.record_type");
		    br_rvw = new symantec.itools.db.pro.RelationView(br_req);
		    br_rvw.setName("br_rvw");   // Get payment made after last invoice.
		    
    		if (br_rvw.first()) {
    		    do {
    		        //str = build_br_line(ext_date(br_rvw.getDate("record_date")), br_rvw.getInt("record_type"), br_rvw.getFloat("record_unit"), br_rvw.getFloat("amount"), br_rvw.getString("record_descr"), br_rvw.getString("credit"), br_rvw.getString("unit_descr"));
    		        java.util.Date d = br_rvw.getDate("record_date");
    		        int rt = br_rvw.getInt("record_type");
    		        float ru = br_rvw.getFloat("record_unit");
    		        float a = br_rvw.getFloat("proc_amount");
    		        String rd = br_rvw.getString("record_descr");
    		        String c = br_rvw.getString("credit");
    		        String ud = br_rvw.getString("unit_descr");
                    //System.out.println("Credit: " + c + "]");    		        
    		        str = build_br_line(ext_date(d), rt, ru, a, rd, c, ud);
    		        billingrecordList.addItem(str);
    		    }while(br_rvw.next());
    		}

    		try {if (br_rvw!=null) br_rvw.closeMultiView();} catch (symjava.sql.SQLException e) {}
    	    try {if (informix_billinginfo!=null) informix_billinginfo.closeMultiView();} catch (symjava.sql.SQLException e) {}
    	    acc_found = true;
	    }
	    catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"错误: " + e.getMessage()).show();
	    }
	    ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
	}


	public Payment() {

		//{{INIT_CONTROLS
		setLayout(new CardLayout(0,0));
		//addNotify();
		resize(577,450);
		setBackground(new Color(12632256));
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,577,450);
		add(keyPressManagerPanel1);
		label3D1 = new symantec.itools.awt.Label3D();
		label3D1.reshape(12,12,540,42);
		label3D1.setFont(new Font("Dialog", Font.BOLD, 20));
		keyPressManagerPanel1.add(label3D1);
		label3D1.setText("收费处理");
		label1 = new java.awt.Label("编号");
		label1.reshape(12,72,60,20);
		keyPressManagerPanel1.add(label1);
		billingcode = new java.awt.TextField(10);
		billingcode.reshape(72,72,104,20);
		keyPressManagerPanel1.add(billingcode);
		b_find = new java.awt.Button("寻找");
		b_find.reshape(384,72,50,24);
		keyPressManagerPanel1.add(b_find);
		label8 = new java.awt.Label("帐单项目");
		label8.reshape(12,124,69,20);
		keyPressManagerPanel1.add(label8);
		billingrecordList = new java.awt.List(0,false);
		keyPressManagerPanel1.add(billingrecordList);
		billingrecordList.reshape(12,148,406,123);
		billingrecordList.setFont(new Font("Courier", Font.BOLD, 10));
		label9 = new java.awt.Label("应付额");
		label9.reshape(24,288,53,21);
		keyPressManagerPanel1.add(label9);
		old_balance = new symantec.itools.awt.Label3D();
		old_balance.reshape(88,288,128,20);
		keyPressManagerPanel1.add(old_balance);
		old_balance.setAlignStyle(symantec.itools.awt.Label3D.ALIGN_LEFT);
		old_balance.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		old_balance.setText("");
		label10 = new java.awt.Label("付款额");
		label10.reshape(24,340,54,20);
		keyPressManagerPanel1.add(label10);
		pay_date = new symantec.itools.db.awt.FormattedTextField();
		pay_date.reshape(88,316,128,20);
		keyPressManagerPanel1.add(pay_date);
		payment = new java.awt.TextField(14);
		payment.reshape(88,340,128,20);
		keyPressManagerPanel1.add(payment);
		label11 = new java.awt.Label("余额");
		label11.reshape(24,424,41,20);
		keyPressManagerPanel1.add(label11);
		new_balance = new symantec.itools.awt.Label3D();
		new_balance.reshape(88,424,128,20);
		keyPressManagerPanel1.add(new_balance);
		new_balance.setAlignStyle(symantec.itools.awt.Label3D.ALIGN_LEFT);
		new_balance.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		new_balance.setText("");
		noteslabel = new java.awt.Label("备注");
		noteslabel.reshape(24,400,40,16);
		keyPressManagerPanel1.add(noteslabel);
		notes = new java.awt.TextField();
		notes.reshape(88,396,328,24);
		keyPressManagerPanel1.add(notes);
		billingname = new symantec.itools.awt.Label3D();
		billingname.reshape(180,72,184,20);
		keyPressManagerPanel1.add(billingname);
		billingname.setAlignStyle(symantec.itools.awt.Label3D.ALIGN_LEFT);
		billingname.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		billingname.setText("");
		borderPanel2 = new symantec.itools.awt.BorderPanel();
		borderPanel2.setLayout(null);
		borderPanel2.reshape(444,60,104,376);
		keyPressManagerPanel1.add(borderPanel2);
		borderPanel2.setPaddingTop(1);
		borderPanel2.setPaddingBottom(1);
		borderPanel2.setPaddingLeft(1);
		borderPanel2.setPaddingRight(1);
		borderPanel2.setIPadTop(1);
		borderPanel2.setIPadBottom(1);
		borderPanel2.setIPadSides(1);
		borderPanel2.setBevelStyle(symantec.itools.awt.BorderPanel.BEVEL_LOWERED);
		b_ok = new java.awt.Button("确定");
		b_ok.reshape(12,12,82,30);
		borderPanel2.add(b_ok);
		b_cancel = new java.awt.Button("取消");
		b_cancel.reshape(12,60,82,30);
		borderPanel2.add(b_cancel);
		pay_methodlabel = new java.awt.Label("付款方式");
		pay_methodlabel.reshape(24,372,56,20);
		keyPressManagerPanel1.add(pay_methodlabel);
		Group1 = new CheckboxGroup();
		radioButton1 = new java.awt.Checkbox("已付费用", Group1, true);
		radioButton1.reshape(108,372,68,16);
		keyPressManagerPanel1.add(radioButton1);
		radioButton2 = new java.awt.Checkbox("费用调整", Group1, false);
		radioButton2.reshape(184,372,80,16);
		keyPressManagerPanel1.add(radioButton2);
		com_addresslabel = new java.awt.Label("地址");
		com_addresslabel.reshape(12,100,40,16);
		keyPressManagerPanel1.add(com_addresslabel);
		com_address = new symantec.itools.awt.Label3D();
		com_address.reshape(72,100,292,20);
		keyPressManagerPanel1.add(com_address);
		com_address.setAlignStyle(symantec.itools.awt.Label3D.ALIGN_LEFT);
		com_address.setBevelStyle(symantec.itools.awt.Label3D.BEVEL_LOWERED);
		com_address.setText("");
		rect1 = new symantec.itools.awt.shape.Rect();
		rect1.reshape(88,368,188,24);
		keyPressManagerPanel1.add(rect1);
		label2 = new java.awt.Label("日期");
		label2.reshape(24,316,40,16);
		keyPressManagerPanel1.add(label2);
		//}}
        pay_date.setMask("9999/-99/-99");

		//{{INIT_MENUS
		//}}
	}
    public synchronized void show() {
    	super.show();    	
		//billingrecordList.reshape(12,236,406,149);
        billingrecordList.reshape(12,148,406,123);
    }

	public boolean handleEvent(Event event) {
    	if (event.id == Event.WINDOW_DESTROY) {
            hide();         // hide the Frame
            return true;
    	}
		if (event.target == b_find && event.id == Event.ACTION_EVENT) {
			bFind_Clicked(event);
			return true;
		}
		if (event.target == b_ok && event.id == Event.ACTION_EVENT) {
			cal_newbalance();
            bOk_Clicked(event);
			return true;
		}
		if (event.target == b_cancel && event.id == Event.ACTION_EVENT) {
			bCancel_Clicked(event);
			return true;
		}
		if (event.target==billingcode && event.id==Event.KEY_PRESS){
		    Password.charTxtProc(event);
		    return false;
		}
		if (event.target==payment && event.id==Event.KEY_PRESS){
		    Password.floatTxtProc(event);
		    return false;
		}
        
        /*if (event.target == billingcode && event.id == Event.ACTION_EVENT) {
            billingcode_EnterHit(event);
            return true;
        }
        if (event.target == billingcode && event.id == Event.LOST_FOCUS) {
            billingcode_LostFocus(event);
        return true;
        }*/
		
		if (event.target == payment && event.id == Event.ACTION_EVENT) {
			cal_newbalance();
			return true;
		}
		if (event.target == payment && event.id == Event.LOST_FOCUS) {
			cal_newbalance();
			return true;
		}
		return super.handleEvent(event);
	}
    void clear(){
        radioButton1.setState(true);
        billingcode.setText("");
        billingname.setText("");
        new_balance.setText("");
        old_balance.setText("");
        billingrecordList.clear();
        payment.setText("");
        pay_date.setText("");
        com_address.setText("");
        notes.setText("");

        /*country.setText("");
        province.setText("");
        city.setText("");
        */
    }
    String getRecType() {
        String recType="5001";
        if( radioButton1.getState() )
            recType = "5001";
        else if( radioButton2.getState() )
            recType = "5101";

        return recType;
    }

	//{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	symantec.itools.awt.Label3D label3D1;
	java.awt.Label label1;
	java.awt.TextField billingcode;
	java.awt.Button b_find;
	java.awt.Label label8;
	java.awt.List billingrecordList;
	java.awt.Label label9;
	symantec.itools.awt.Label3D old_balance;
	java.awt.Label label10;
	symantec.itools.db.awt.FormattedTextField pay_date;
	java.awt.TextField payment;
	java.awt.Label label11;
	symantec.itools.awt.Label3D new_balance;
	java.awt.Label noteslabel;
	java.awt.TextField notes;
	symantec.itools.awt.Label3D billingname;
	symantec.itools.awt.BorderPanel borderPanel2;
	java.awt.Button b_ok;
	java.awt.Button b_cancel;
	java.awt.Label pay_methodlabel;
	java.awt.Checkbox radioButton1;
	CheckboxGroup Group1;
	java.awt.Checkbox radioButton2;
	java.awt.Label com_addresslabel;
	symantec.itools.awt.Label3D com_address;
	symantec.itools.awt.shape.Rect rect1;
	java.awt.Label label2;
	//}}
	String b_code;
	int inv_id = 0, next_inv_id = 0;
    //static symantec.itools.db.pro.Request rt_req;
    //static symantec.itools.db.pro.RelationView rt_rvw;
    static boolean acc_found = false;
    
    //symantec.itools.db.pro.Request informix_billinginfoRequest;
    //symantec.itools.db.pro.RelationView ss;
	//{{DECLARE_MENUS
	//}}
}
